package com.it_nomads.fluttersecurestorage;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.stats.CodePackage;
import com.it_nomads.fluttersecurestorage.ciphers.StorageCipher;
import com.it_nomads.fluttersecurestorage.ciphers.StorageCipherFactory;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FlutterSecureStorage {
    private final Context applicationContext;
    protected Map<String, Object> options;
    private SharedPreferences preferences;
    private StorageCipher storageCipher;
    private StorageCipherFactory storageCipherFactory;
    private final String TAG = "SecureStorageAndroid";
    protected String ELEMENT_PREFERENCES_KEY_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIHNlY3VyZSBzdG9yYWdlCg";
    private String SHARED_PREFERENCES_NAME = "FlutterSecureStorage";
    private Boolean failedToUseEncryptedSharedPreferences = false;
    private final Charset charset = StandardCharsets.UTF_8;

    public FlutterSecureStorage(Context context, Map<String, Object> map) {
        this.options = map;
        this.applicationContext = context.getApplicationContext();
    }

    boolean getResetOnError() {
        return this.options.containsKey("resetOnError") && this.options.get("resetOnError").equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
    }

    private boolean getUseEncryptedSharedPreferences() {
        return !this.failedToUseEncryptedSharedPreferences.booleanValue() && this.options.containsKey("encryptedSharedPreferences") && this.options.get("encryptedSharedPreferences").equals(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
    }

    public boolean containsKey(String str) {
        ensureInitialized();
        return this.preferences.contains(str);
    }

    public String addPrefixToKey(String str) {
        return this.ELEMENT_PREFERENCES_KEY_PREFIX + "_" + str;
    }

    public String read(String str) throws Exception {
        ensureInitialized();
        String string = this.preferences.getString(str, null);
        return getUseEncryptedSharedPreferences() ? string : decodeRawValue(string);
    }

    public Map<String, String> readAll() throws Exception {
        ensureInitialized();
        Map<String, ?> all = this.preferences.getAll();
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().contains(this.ELEMENT_PREFERENCES_KEY_PREFIX)) {
                String strReplaceFirst = entry.getKey().replaceFirst(this.ELEMENT_PREFERENCES_KEY_PREFIX + '_', "");
                if (getUseEncryptedSharedPreferences()) {
                    map.put(strReplaceFirst, (String) entry.getValue());
                } else {
                    map.put(strReplaceFirst, decodeRawValue((String) entry.getValue()));
                }
            }
        }
        return map;
    }

    public void write(String str, String str2) throws Exception {
        ensureInitialized();
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        if (getUseEncryptedSharedPreferences()) {
            editorEdit.putString(str, str2);
        } else {
            editorEdit.putString(str, Base64.encodeToString(this.storageCipher.encrypt(str2.getBytes(this.charset)), 0));
        }
        editorEdit.apply();
    }

    public void delete(String str) {
        ensureInitialized();
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public void deleteAll() {
        ensureInitialized();
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.clear();
        if (!getUseEncryptedSharedPreferences()) {
            this.storageCipherFactory.storeCurrentAlgorithms(editorEdit);
        }
        editorEdit.apply();
    }

    protected void ensureOptions() {
        if (this.options.containsKey("sharedPreferencesName") && !((String) this.options.get("sharedPreferencesName")).isEmpty()) {
            this.SHARED_PREFERENCES_NAME = (String) this.options.get("sharedPreferencesName");
        }
        if (!this.options.containsKey("preferencesKeyPrefix") || ((String) this.options.get("preferencesKeyPrefix")).isEmpty()) {
            return;
        }
        this.ELEMENT_PREFERENCES_KEY_PREFIX = (String) this.options.get("preferencesKeyPrefix");
    }

    private void ensureInitialized() {
        ensureOptions();
        SharedPreferences sharedPreferences = this.applicationContext.getSharedPreferences(this.SHARED_PREFERENCES_NAME, 0);
        if (this.storageCipher == null) {
            try {
                initStorageCipher(sharedPreferences);
            } catch (Exception e) {
                Log.e("SecureStorageAndroid", "StorageCipher initialization failed", e);
            }
        }
        if (getUseEncryptedSharedPreferences()) {
            try {
                SharedPreferences sharedPreferencesInitializeEncryptedSharedPreferencesManager = initializeEncryptedSharedPreferencesManager(this.applicationContext);
                this.preferences = sharedPreferencesInitializeEncryptedSharedPreferencesManager;
                checkAndMigrateToEncrypted(sharedPreferences, sharedPreferencesInitializeEncryptedSharedPreferencesManager);
                return;
            } catch (Exception e2) {
                Log.e("SecureStorageAndroid", "EncryptedSharedPreferences initialization failed", e2);
                this.preferences = sharedPreferences;
                this.failedToUseEncryptedSharedPreferences = true;
                return;
            }
        }
        this.preferences = sharedPreferences;
    }

    private void initStorageCipher(SharedPreferences sharedPreferences) throws Exception {
        this.storageCipherFactory = new StorageCipherFactory(sharedPreferences, this.options);
        if (getUseEncryptedSharedPreferences()) {
            this.storageCipher = this.storageCipherFactory.getSavedStorageCipher(this.applicationContext);
        } else if (this.storageCipherFactory.requiresReEncryption()) {
            reEncryptPreferences(this.storageCipherFactory, sharedPreferences);
        } else {
            this.storageCipher = this.storageCipherFactory.getCurrentStorageCipher(this.applicationContext);
        }
    }

    private void reEncryptPreferences(StorageCipherFactory storageCipherFactory, SharedPreferences sharedPreferences) throws Exception {
        try {
            this.storageCipher = storageCipherFactory.getSavedStorageCipher(this.applicationContext);
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.ELEMENT_PREFERENCES_KEY_PREFIX)) {
                    map.put(key, decodeRawValue((String) value));
                }
            }
            this.storageCipher = storageCipherFactory.getCurrentStorageCipher(this.applicationContext);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Map.Entry entry2 : map.entrySet()) {
                editorEdit.putString((String) entry2.getKey(), Base64.encodeToString(this.storageCipher.encrypt(((String) entry2.getValue()).getBytes(this.charset)), 0));
            }
            storageCipherFactory.storeCurrentAlgorithms(editorEdit);
            editorEdit.apply();
        } catch (Exception e) {
            Log.e("SecureStorageAndroid", "re-encryption failed", e);
            this.storageCipher = storageCipherFactory.getSavedStorageCipher(this.applicationContext);
        }
    }

    private void checkAndMigrateToEncrypted(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        try {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                if ((value instanceof String) && key.contains(this.ELEMENT_PREFERENCES_KEY_PREFIX)) {
                    sharedPreferences2.edit().putString(key, decodeRawValue((String) value)).apply();
                    sharedPreferences.edit().remove(key).apply();
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            this.storageCipherFactory.removeCurrentAlgorithms(editorEdit);
            editorEdit.apply();
        } catch (Exception e) {
            Log.e("SecureStorageAndroid", "Data migration failed", e);
        }
    }

    private SharedPreferences initializeEncryptedSharedPreferencesManager(Context context) throws GeneralSecurityException, IOException {
        return EncryptedSharedPreferences.create(context, this.SHARED_PREFERENCES_NAME, new MasterKey.Builder(context).setKeyGenParameterSpec(new KeyGenParameterSpec.Builder(MasterKey.DEFAULT_MASTER_KEY_ALIAS, 3).setEncryptionPaddings("NoPadding").setBlockModes(CodePackage.GCM).setKeySize(256).build()).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    private String decodeRawValue(String str) throws Exception {
        if (str == null) {
            return null;
        }
        return new String(this.storageCipher.decrypt(Base64.decode(str, 0)), this.charset);
    }
}
