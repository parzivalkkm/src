// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJimpleValueSwitch.java

package soot.jimple;

import soot.Local;

// Referenced classes of package soot.jimple:
//            AbstractExprSwitch, JimpleValueSwitch, DoubleConstant, FloatConstant, 
//            IntConstant, LongConstant, NullConstant, StringConstant, 
//            ClassConstant, MethodHandle, MethodType, ArrayRef, 
//            StaticFieldRef, InstanceFieldRef, ParameterRef, CaughtExceptionRef, 
//            ThisRef

public abstract class AbstractJimpleValueSwitch extends AbstractExprSwitch
    implements JimpleValueSwitch
{

    public AbstractJimpleValueSwitch()
    {
    }

    public void caseLocal(Local v)
    {
        defaultCase(v);
    }

    public void caseDoubleConstant(DoubleConstant v)
    {
        defaultCase(v);
    }

    public void caseFloatConstant(FloatConstant v)
    {
        defaultCase(v);
    }

    public void caseIntConstant(IntConstant v)
    {
        defaultCase(v);
    }

    public void caseLongConstant(LongConstant v)
    {
        defaultCase(v);
    }

    public void caseNullConstant(NullConstant v)
    {
        defaultCase(v);
    }

    public void caseStringConstant(StringConstant v)
    {
        defaultCase(v);
    }

    public void caseClassConstant(ClassConstant v)
    {
        defaultCase(v);
    }

    public void caseMethodHandle(MethodHandle v)
    {
        defaultCase(v);
    }

    public void caseMethodType(MethodType v)
    {
        defaultCase(v);
    }

    public void caseArrayRef(ArrayRef v)
    {
        defaultCase(v);
    }

    public void caseStaticFieldRef(StaticFieldRef v)
    {
        defaultCase(v);
    }

    public void caseInstanceFieldRef(InstanceFieldRef v)
    {
        defaultCase(v);
    }

    public void caseParameterRef(ParameterRef v)
    {
        defaultCase(v);
    }

    public void caseCaughtExceptionRef(CaughtExceptionRef v)
    {
        defaultCase(v);
    }

    public void caseThisRef(ThisRef v)
    {
        defaultCase(v);
    }
}
