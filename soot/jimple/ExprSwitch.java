// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExprSwitch.java

package soot.jimple;

import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            AddExpr, AndExpr, CmpExpr, CmpgExpr, 
//            CmplExpr, DivExpr, EqExpr, NeExpr, 
//            GeExpr, GtExpr, LeExpr, LtExpr, 
//            MulExpr, OrExpr, RemExpr, ShlExpr, 
//            ShrExpr, UshrExpr, SubExpr, XorExpr, 
//            InterfaceInvokeExpr, SpecialInvokeExpr, StaticInvokeExpr, VirtualInvokeExpr, 
//            DynamicInvokeExpr, CastExpr, InstanceOfExpr, NewArrayExpr, 
//            NewMultiArrayExpr, NewExpr, LengthExpr, NegExpr

public interface ExprSwitch
    extends Switch
{

    public abstract void caseAddExpr(AddExpr addexpr);

    public abstract void caseAndExpr(AndExpr andexpr);

    public abstract void caseCmpExpr(CmpExpr cmpexpr);

    public abstract void caseCmpgExpr(CmpgExpr cmpgexpr);

    public abstract void caseCmplExpr(CmplExpr cmplexpr);

    public abstract void caseDivExpr(DivExpr divexpr);

    public abstract void caseEqExpr(EqExpr eqexpr);

    public abstract void caseNeExpr(NeExpr neexpr);

    public abstract void caseGeExpr(GeExpr geexpr);

    public abstract void caseGtExpr(GtExpr gtexpr);

    public abstract void caseLeExpr(LeExpr leexpr);

    public abstract void caseLtExpr(LtExpr ltexpr);

    public abstract void caseMulExpr(MulExpr mulexpr);

    public abstract void caseOrExpr(OrExpr orexpr);

    public abstract void caseRemExpr(RemExpr remexpr);

    public abstract void caseShlExpr(ShlExpr shlexpr);

    public abstract void caseShrExpr(ShrExpr shrexpr);

    public abstract void caseUshrExpr(UshrExpr ushrexpr);

    public abstract void caseSubExpr(SubExpr subexpr);

    public abstract void caseXorExpr(XorExpr xorexpr);

    public abstract void caseInterfaceInvokeExpr(InterfaceInvokeExpr interfaceinvokeexpr);

    public abstract void caseSpecialInvokeExpr(SpecialInvokeExpr specialinvokeexpr);

    public abstract void caseStaticInvokeExpr(StaticInvokeExpr staticinvokeexpr);

    public abstract void caseVirtualInvokeExpr(VirtualInvokeExpr virtualinvokeexpr);

    public abstract void caseDynamicInvokeExpr(DynamicInvokeExpr dynamicinvokeexpr);

    public abstract void caseCastExpr(CastExpr castexpr);

    public abstract void caseInstanceOfExpr(InstanceOfExpr instanceofexpr);

    public abstract void caseNewArrayExpr(NewArrayExpr newarrayexpr);

    public abstract void caseNewMultiArrayExpr(NewMultiArrayExpr newmultiarrayexpr);

    public abstract void caseNewExpr(NewExpr newexpr);

    public abstract void caseLengthExpr(LengthExpr lengthexpr);

    public abstract void caseNegExpr(NegExpr negexpr);

    public abstract void defaultCase(Object obj);
}
