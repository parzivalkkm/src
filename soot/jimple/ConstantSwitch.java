// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantSwitch.java

package soot.jimple;

import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            DoubleConstant, FloatConstant, IntConstant, LongConstant, 
//            NullConstant, StringConstant, ClassConstant, MethodHandle, 
//            MethodType

public interface ConstantSwitch
    extends Switch
{

    public abstract void caseDoubleConstant(DoubleConstant doubleconstant);

    public abstract void caseFloatConstant(FloatConstant floatconstant);

    public abstract void caseIntConstant(IntConstant intconstant);

    public abstract void caseLongConstant(LongConstant longconstant);

    public abstract void caseNullConstant(NullConstant nullconstant);

    public abstract void caseStringConstant(StringConstant stringconstant);

    public abstract void caseClassConstant(ClassConstant classconstant);

    public abstract void caseMethodHandle(MethodHandle methodhandle);

    public abstract void caseMethodType(MethodType methodtype);

    public abstract void defaultCase(Object obj);
}
