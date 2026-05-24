package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: DetectionResultRowIndicatorColumn.java */
/* JADX INFO: loaded from: classes4.dex */
final class u1 extends t1 {
    private final boolean c;

    u1(z zVar, boolean z) {
        super(zVar);
        this.c = z;
    }

    private void b(k kVar) {
        z zVarA = a();
        b6 b6VarG = this.c ? zVarA.g() : zVarA.h();
        b6 b6VarA = this.c ? zVarA.a() : zVarA.b();
        int iC = c((int) b6VarA.c());
        v0[] v0VarArrB = b();
        int iC2 = -1;
        int i = 0;
        int iMax = 1;
        for (int iC3 = c((int) b6VarG.c()); iC3 < iC; iC3++) {
            v0 v0Var = v0VarArrB[iC3];
            if (v0Var != null) {
                v0Var.h();
                int iC4 = v0Var.c() - iC2;
                if (iC4 == 0) {
                    i++;
                } else {
                    if (iC4 == 1) {
                        iMax = Math.max(iMax, i);
                        iC2 = v0Var.c();
                    } else if (v0Var.c() >= kVar.c()) {
                        v0VarArrB[iC3] = null;
                    } else {
                        iC2 = v0Var.c();
                    }
                    i = 1;
                }
            }
        }
    }

    private void f() {
        for (v0 v0Var : b()) {
            if (v0Var != null) {
                v0Var.h();
            }
        }
    }

    void a(k kVar) throws a {
        v0[] v0VarArrB = b();
        f();
        a(v0VarArrB, kVar);
        z zVarA = a();
        b6 b6VarG = this.c ? zVarA.g() : zVarA.h();
        b6 b6VarA = this.c ? zVarA.a() : zVarA.b();
        int iC = c((int) b6VarG.c());
        int iC2 = c((int) b6VarA.c());
        int iC3 = -1;
        int i = 0;
        int iMax = 1;
        while (iC < iC2) {
            v0 v0Var = v0VarArrB[iC];
            if (v0Var != null) {
                int iC4 = v0Var.c() - iC3;
                if (iC4 == 0) {
                    i++;
                } else {
                    if (iC4 == 1) {
                        iMax = Math.max(iMax, i);
                        iC3 = v0Var.c();
                    } else if (iC4 < 0 || v0Var.c() >= kVar.c() || iC4 > iC) {
                        v0VarArrB[iC] = null;
                    } else {
                        if (iMax > 2) {
                            iC4 *= iMax - 2;
                        }
                        boolean z = iC4 >= iC;
                        for (int i2 = 1; i2 <= iC4 && !z; i2++) {
                            z = v0VarArrB[iC - i2] != null;
                        }
                        if (z) {
                            v0VarArrB[iC] = null;
                        } else {
                            iC3 = v0Var.c();
                        }
                    }
                    i = 1;
                }
            }
            iC++;
        }
    }

    k c() throws a {
        v0[] v0VarArrB = b();
        m mVar = new m();
        m mVar2 = new m();
        m mVar3 = new m();
        m mVar4 = new m();
        for (v0 v0Var : v0VarArrB) {
            if (v0Var != null) {
                v0Var.h();
                int iE = v0Var.e() % 30;
                int iC = v0Var.c();
                if (!this.c) {
                    iC += 2;
                }
                int i = iC % 3;
                if (i == 0) {
                    mVar2.a((iE * 3) + 1);
                } else if (i == 1) {
                    mVar4.a(iE / 3);
                    mVar3.a(iE % 3);
                } else {
                    if (i != 2) {
                        throw a.a();
                    }
                    mVar.a(iE + 1);
                }
            }
        }
        if (mVar.a().length == 0 || mVar2.a().length == 0 || mVar3.a().length == 0 || mVar4.a().length == 0 || mVar.a()[0] < 1 || mVar2.a()[0] + mVar3.a()[0] < 3 || mVar2.a()[0] + mVar3.a()[0] > 90) {
            return null;
        }
        k kVar = new k(mVar.a()[0], mVar2.a()[0], mVar3.a()[0], mVar4.a()[0]);
        a(v0VarArrB, kVar);
        return kVar;
    }

    int[] d() throws a {
        int iC;
        k kVarC = c();
        if (kVarC == null) {
            return null;
        }
        b(kVarC);
        int iC2 = kVarC.c();
        int[] iArr = new int[iC2];
        for (v0 v0Var : b()) {
            if (v0Var != null && (iC = v0Var.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    boolean e() {
        return this.c;
    }

    @Override // com.huawei.hms.scankit.p.t1
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }

    private void a(v0[] v0VarArr, k kVar) throws a {
        for (int i = 0; i < v0VarArr.length; i++) {
            v0 v0Var = v0VarArr[i];
            if (v0Var != null) {
                int iE = v0Var.e() % 30;
                int iC = v0Var.c();
                if (iC > kVar.c()) {
                    v0VarArr[i] = null;
                } else {
                    if (!this.c) {
                        iC += 2;
                    }
                    int i2 = iC % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                if (iE + 1 != kVar.a()) {
                                    v0VarArr[i] = null;
                                }
                            } else {
                                throw a.a();
                            }
                        } else if (iE / 3 != kVar.b() || iE % 3 != kVar.d()) {
                            v0VarArr[i] = null;
                        }
                    } else if ((iE * 3) + 1 != kVar.e()) {
                        v0VarArr[i] = null;
                    }
                }
            }
        }
    }
}
