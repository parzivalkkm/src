// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractExprSwitch.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            ExprSwitch, AddExpr, AndExpr, CmpExpr, 
//            CmpgExpr, CmplExpr, DivExpr, EqExpr, 
//            NeExpr, GeExpr, GtExpr, LeExpr, 
//            LtExpr, MulExpr, OrExpr, RemExpr, 
//            ShlExpr, ShrExpr, UshrExpr, SubExpr, 
//            XorExpr, InterfaceInvokeExpr, SpecialInvokeExpr, StaticInvokeExpr, 
//            VirtualInvokeExpr, DynamicInvokeExpr, CastExpr, InstanceOfExpr, 
//            NewArrayExpr, NewMultiArrayExpr, NewExpr, LengthExpr, 
//            NegExpr

public abstract class AbstractExprSwitch
    implements ExprSwitch
{

    public AbstractExprSwitch()
    {
    }

    public void caseAddExpr(AddExpr v)
    {
        defaultCase(v);
    }

    public void caseAndExpr(AndExpr v)
    {
        defaultCase(v);
    }

    public void caseCmpExpr(CmpExpr v)
    {
        defaultCase(v);
    }

    public void caseCmpgExpr(CmpgExpr v)
    {
        defaultCase(v);
    }

    public void caseCmplExpr(CmplExpr v)
    {
        defaultCase(v);
    }

    public void caseDivExpr(DivExpr v)
    {
        defaultCase(v);
    }

    public void caseEqExpr(EqExpr v)
    {
        defaultCase(v);
    }

    public void caseNeExpr(NeExpr v)
    {
        defaultCase(v);
    }

    public void caseGeExpr(GeExpr v)
    {
        defaultCase(v);
    }

    public void caseGtExpr(GtExpr v)
    {
        defaultCase(v);
    }

    public void caseLeExpr(LeExpr v)
    {
        defaultCase(v);
    }

    public void caseLtExpr(LtExpr v)
    {
        defaultCase(v);
    }

    public void caseMulExpr(MulExpr v)
    {
        defaultCase(v);
    }

    public void caseOrExpr(OrExpr v)
    {
        defaultCase(v);
    }

    public void caseRemExpr(RemExpr v)
    {
        defaultCase(v);
    }

    public void caseShlExpr(ShlExpr v)
    {
        defaultCase(v);
    }

    public void caseShrExpr(ShrExpr v)
    {
        defaultCase(v);
    }

    public void caseUshrExpr(UshrExpr v)
    {
        defaultCase(v);
    }

    public void caseSubExpr(SubExpr v)
    {
        defaultCase(v);
    }

    public void caseXorExpr(XorExpr v)
    {
        defaultCase(v);
    }

    public void caseInterfaceInvokeExpr(InterfaceInvokeExpr v)
    {
        defaultCase(v);
    }

    public void caseSpecialInvokeExpr(SpecialInvokeExpr v)
    {
        defaultCase(v);
    }

    public void caseStaticInvokeExpr(StaticInvokeExpr v)
    {
        defaultCase(v);
    }

    public void caseVirtualInvokeExpr(VirtualInvokeExpr v)
    {
        defaultCase(v);
    }

    public void caseDynamicInvokeExpr(DynamicInvokeExpr v)
    {
        defaultCase(v);
    }

    public void caseCastExpr(CastExpr v)
    {
        defaultCase(v);
    }

    public void caseInstanceOfExpr(InstanceOfExpr v)
    {
        defaultCase(v);
    }

    public void caseNewArrayExpr(NewArrayExpr v)
    {
        defaultCase(v);
    }

    public void caseNewMultiArrayExpr(NewMultiArrayExpr v)
    {
        defaultCase(v);
    }

    public void caseNewExpr(NewExpr v)
    {
        defaultCase(v);
    }

    public void caseLengthExpr(LengthExpr v)
    {
        defaultCase(v);
    }

    public void caseNegExpr(NegExpr v)
    {
        defaultCase(v);
    }

    public void defaultCase(Object obj1)
    {
    }

    public void setResult(Object result)
    {
        this.result = result;
    }

    public Object getResult()
    {
        return result;
    }

    Object result;
}
