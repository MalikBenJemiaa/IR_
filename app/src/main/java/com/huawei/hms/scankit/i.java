package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.appevents.codeless.internal.Constants;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.network.embedded.c1;
import com.huawei.hms.scankit.p.c7;
import com.huawei.hms.scankit.p.h7;
import com.huawei.hms.scankit.p.y3;
import java.util.Locale;

/* JADX INFO: compiled from: IRemoteViewDelegateImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends e {
    protected ViewfinderView A;
    protected ImageView B;
    private ImageView C;
    private TextView D;
    private IObjectWrapper E;
    private RelativeLayout F;
    private int G;
    private int H;

    /* JADX INFO: compiled from: IRemoteViewDelegateImpl.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ RelativeLayout a;

        a(RelativeLayout relativeLayout) {
            this.a = relativeLayout;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (i.this.G == this.a.getHeight() || i.this.H == this.a.getWidth()) {
                return;
            }
            i.this.G = this.a.getHeight();
            i.this.H = this.a.getWidth();
            i.this.p();
        }
    }

    /* JADX INFO: compiled from: IRemoteViewDelegateImpl.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = i.this.i;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: IRemoteViewDelegateImpl.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.isSelected()) {
                i.this.f();
                i.this.o();
                i.this.C.setContentDescription(i.this.C.getResources().getString(R.string.scankit_light));
            } else {
                i.this.g();
                view.setSelected(true);
                i.this.D.setText(R.string.scankit_light_off);
                i.this.C.setContentDescription(i.this.C.getResources().getString(R.string.scankit_light_off));
            }
        }
    }

    public i(Context context, int i, IObjectWrapper iObjectWrapper, boolean z, boolean z2) {
        super(context, i, null, iObjectWrapper, z, false, z2);
        this.G = 0;
        this.H = 0;
        this.E = iObjectWrapper;
        this.c = context;
        this.b = i;
        this.p = z;
        this.n = new Rect(-1, -1, -1, -1);
        this.s = z2;
    }

    private boolean n() {
        return this.c.getResources().getDisplayMetrics().widthPixels > 1990 && this.c.getResources().getDisplayMetrics().widthPixels < 2300 && this.c.getResources().getDisplayMetrics().heightPixels > 2190 && this.c.getResources().getDisplayMetrics().heightPixels < 2600;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setSelected(false);
        }
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(R.string.scankit_light);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if ((c7.f(this.c) && c7.b((Activity) this.c)) || this.F == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.F.getLayoutParams().width, this.F.getLayoutParams().height);
        layoutParams.setMargins(0, m(), 0, 0);
        this.F.setLayoutParams(layoutParams);
    }

    @Override // com.huawei.hms.scankit.e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public IObjectWrapper getView() {
        return ObjectWrapper.wrap(this.d);
    }

    protected void i() {
        RelativeLayout relativeLayout = (RelativeLayout) this.d.findViewById(R.id.scan_parent_view);
        this.w = new LinearLayout(this.c);
        y3.d("Scankit", "initlight adJustLightLayout open");
        this.w.setVisibility(0);
        this.w.setOrientation(1);
        ViewGroup viewGroup = (ViewGroup) this.C.getParent();
        viewGroup.removeView(this.C);
        viewGroup.removeView(this.D);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = h7.a(this.c, 6);
        this.w.setGravity(16);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(h7.a(this.c, 214), -1);
        layoutParams2.addRule(11);
        layoutParams2.addRule(15);
        LinearLayout linearLayout = new LinearLayout(this.c);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(h7.a(this.c, 24), 0, h7.a(this.c, 24), 0);
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        ((LinearLayout.LayoutParams) this.C.getLayoutParams()).setMargins(0, 0, 0, 0);
        linearLayout.addView(this.C);
        linearLayout.addView(this.D, layoutParams);
        this.w.addView(linearLayout);
        relativeLayout.addView(this.w, layoutParams2);
    }

    protected void j() {
        if (Locale.getDefault() == null || !c7.d()) {
            return;
        }
        TextView textView = (TextView) this.d.findViewById(R.id.title_scan);
        ImageView imageView = (ImageView) this.d.findViewById(R.id.back_img_in);
        if (imageView != null) {
            imageView.setRotation(180.0f);
        }
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(1, R.id.img_btn);
                layoutParams2.rightMargin = 200;
                textView.setLayoutParams(layoutParams);
            }
        }
        k();
    }

    protected void k() {
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        Context context = this.c;
        if (context == null || context.getResources() == null || this.c.getResources().getDisplayMetrics() == null || !n() || !(layoutParams instanceof FrameLayout.LayoutParams)) {
            return;
        }
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = c1.s;
        this.w.setLayoutParams(layoutParams);
    }

    protected int l() {
        int iM = m();
        Context context = this.c;
        if (context != null && context.getResources() != null) {
            try {
                int identifier = this.c.getResources().getIdentifier("hw_multiwindow_height_of_drag_bar", "dimen", "androidhwext");
                if (identifier > 0) {
                    return this.c.getResources().getDimensionPixelSize(identifier);
                }
            } catch (Exception e) {
                Log.e("IRemoteViewDelegateImpl", "getMultiWindowDragBarHeight exception: " + e.getMessage());
            }
        }
        return iM;
    }

    protected int m() {
        int identifier;
        Context context = this.c;
        if (context == null || context.getResources() == null || (identifier = this.c.getResources().getIdentifier("status_bar_height", "dimen", Constants.PLATFORM)) <= 0) {
            return 0;
        }
        return this.c.getResources().getDimensionPixelSize(identifier);
    }

    @Override // com.huawei.hms.scankit.e, android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.huawei.hms.scankit.e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.huawei.hms.scankit.e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onResume() {
        com.huawei.hms.scankit.b bVar = this.f;
        if (bVar.i == null) {
            bVar.i = this.e;
        }
        bVar.f();
        o();
        SensorManager sensorManager = this.h;
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(5), 2);
    }

    @Override // com.huawei.hms.scankit.e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnClickListener(IObjectWrapper iObjectWrapper) {
        this.i = (View.OnClickListener) ObjectWrapper.unwrap(iObjectWrapper);
    }

    @Override // com.huawei.hms.scankit.e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOffLight() throws RemoteException {
    }

    @Override // com.huawei.hms.scankit.e, com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOnLight() throws RemoteException {
    }

    @Override // com.huawei.hms.scankit.e
    protected void c() {
        super.c();
        y3.d("Scankit", "initlight mIsContains " + this.j);
        if (!this.j && this.t && c7.a(this.c)) {
            y3.d("Scankit", "initlight open");
            this.w.setVisibility(0);
        }
    }

    @Override // com.huawei.hms.scankit.e
    protected ProviderRemoteView d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.c : DynamicModuleInitializer.getContext(), false);
    }

    @Override // com.huawei.hms.scankit.e
    protected void e() {
        ProviderRemoteView providerRemoteViewD = d();
        this.d = providerRemoteViewD;
        this.F = (RelativeLayout) providerRemoteViewD.findViewById(R.id.scan_title);
        p();
        RelativeLayout relativeLayout = (RelativeLayout) this.d.findViewById(R.id.scan_parent_view);
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().addOnGlobalLayoutListener(new a(relativeLayout));
        }
        this.e = (TextureView) this.d.findViewById(R.id.surfaceView);
        this.A = (ViewfinderView) this.d.findViewById(R.id.viewfinderView);
        com.huawei.hms.scankit.b bVar = new com.huawei.hms.scankit.b(this.c, this.e, this.A, this.n, this.b, this.E, this.p, "DefaultView", false);
        this.f = bVar;
        bVar.b(this.s);
        ImageView imageView = (ImageView) this.d.findViewById(R.id.img_btn);
        this.B = imageView;
        imageView.setOnClickListener(new b());
        this.w = (LinearLayout) this.d.findViewById(R.id.flash_light_ll);
        this.C = (ImageView) this.d.findViewById(R.id.ivFlash);
        c();
        this.C.setOnClickListener(new c());
        this.D = (TextView) this.d.findViewById(R.id.flash_light_text);
        a((Point) null, true);
        j();
        k();
    }
}
