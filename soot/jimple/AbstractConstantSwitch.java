// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractConstantSwitch.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            ConstantSwitch, DoubleConstant, FloatConstant, IntConstant, 
//            LongConstant, NullConstant, StringConstant, ClassConstant, 
//            MethodHandle, MethodType

public abstract class AbstractConstantSwitch
    implements ConstantSwitch
{

    public AbstractConstantSwitch()
    {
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

    public void defaultCase(Object obj)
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
