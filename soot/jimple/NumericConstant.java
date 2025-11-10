// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumericConstant.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            Constant

public abstract class NumericConstant extends Constant
{

    public NumericConstant()
    {
    }

    public abstract NumericConstant add(NumericConstant numericconstant);

    public abstract NumericConstant subtract(NumericConstant numericconstant);

    public abstract NumericConstant multiply(NumericConstant numericconstant);

    public abstract NumericConstant divide(NumericConstant numericconstant);

    public abstract NumericConstant remainder(NumericConstant numericconstant);

    public abstract NumericConstant equalEqual(NumericConstant numericconstant);

    public abstract NumericConstant notEqual(NumericConstant numericconstant);

    public abstract boolean isLessThan(NumericConstant numericconstant);

    public abstract NumericConstant lessThan(NumericConstant numericconstant);

    public abstract NumericConstant lessThanOrEqual(NumericConstant numericconstant);

    public abstract NumericConstant greaterThan(NumericConstant numericconstant);

    public abstract NumericConstant greaterThanOrEqual(NumericConstant numericconstant);

    public abstract NumericConstant negate();

    private static final long serialVersionUID = 0xd9bb9cc886365f7dL;
}
