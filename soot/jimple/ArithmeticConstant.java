// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArithmeticConstant.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            NumericConstant

public abstract class ArithmeticConstant extends NumericConstant
{

    public ArithmeticConstant()
    {
    }

    public abstract ArithmeticConstant and(ArithmeticConstant arithmeticconstant);

    public abstract ArithmeticConstant or(ArithmeticConstant arithmeticconstant);

    public abstract ArithmeticConstant xor(ArithmeticConstant arithmeticconstant);

    public abstract ArithmeticConstant shiftLeft(ArithmeticConstant arithmeticconstant);

    public abstract ArithmeticConstant shiftRight(ArithmeticConstant arithmeticconstant);

    public abstract ArithmeticConstant unsignedShiftRight(ArithmeticConstant arithmeticconstant);
}
