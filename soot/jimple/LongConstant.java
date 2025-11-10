// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongConstant.java

package soot.jimple;

import soot.LongType;
import soot.Type;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            ArithmeticConstant, IntConstant, ConstantSwitch, NumericConstant

public class LongConstant extends ArithmeticConstant
{

    private LongConstant(long value)
    {
        this.value = value;
    }

    public static LongConstant v(long value)
    {
        if(value == 0L)
            return ZERO;
        if(value == 1L)
            return ONE;
        else
            return new LongConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof LongConstant) && ((LongConstant)c).value == value;
    }

    public int hashCode()
    {
        return (int)(value ^ value >>> 32);
    }

    public NumericConstant add(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value + ((LongConstant)c).value);
    }

    public NumericConstant subtract(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value - ((LongConstant)c).value);
    }

    public NumericConstant multiply(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value * ((LongConstant)c).value);
    }

    public NumericConstant divide(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value / ((LongConstant)c).value);
    }

    public NumericConstant remainder(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value % ((LongConstant)c).value);
    }

    public NumericConstant equalEqual(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return IntConstant.v(value != ((LongConstant)c).value ? 0 : 1);
    }

    public NumericConstant notEqual(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return IntConstant.v(value == ((LongConstant)c).value ? 0 : 1);
    }

    public boolean isLessThan(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return value < ((LongConstant)c).value;
    }

    public NumericConstant lessThan(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return IntConstant.v(value >= ((LongConstant)c).value ? 0 : 1);
    }

    public NumericConstant lessThanOrEqual(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return IntConstant.v(value > ((LongConstant)c).value ? 0 : 1);
    }

    public NumericConstant greaterThan(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return IntConstant.v(value <= ((LongConstant)c).value ? 0 : 1);
    }

    public NumericConstant greaterThanOrEqual(NumericConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return IntConstant.v(value < ((LongConstant)c).value ? 0 : 1);
    }

    public IntConstant cmp(LongConstant c)
    {
        if(value > c.value)
            return IntConstant.v(1);
        if(value == c.value)
            return IntConstant.v(0);
        else
            return IntConstant.v(-1);
    }

    public NumericConstant negate()
    {
        return v(-value);
    }

    public ArithmeticConstant and(ArithmeticConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value & ((LongConstant)c).value);
    }

    public ArithmeticConstant or(ArithmeticConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value | ((LongConstant)c).value);
    }

    public ArithmeticConstant xor(ArithmeticConstant c)
    {
        if(!(c instanceof LongConstant))
            throw new IllegalArgumentException("LongConstant expected");
        else
            return v(value ^ ((LongConstant)c).value);
    }

    public ArithmeticConstant shiftLeft(ArithmeticConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value << ((IntConstant)c).value);
    }

    public ArithmeticConstant shiftRight(ArithmeticConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value >> ((IntConstant)c).value);
    }

    public ArithmeticConstant unsignedShiftRight(ArithmeticConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value >>> ((IntConstant)c).value);
    }

    public String toString()
    {
        return (new StringBuilder()).append(Long.toString(value)).append("L").toString();
    }

    public Type getType()
    {
        return LongType.v();
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseLongConstant(this);
    }

    private static final long serialVersionUID = 0xdfeeac80b0c7b48L;
    public final long value;
    public static final LongConstant ZERO = new LongConstant(0L);
    public static final LongConstant ONE = new LongConstant(1L);

}
