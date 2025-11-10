// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntConstant.java

package soot.jimple;

import soot.IntType;
import soot.Type;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            ArithmeticConstant, ConstantSwitch, NumericConstant

public class IntConstant extends ArithmeticConstant
{

    protected IntConstant(int value)
    {
        this.value = value;
    }

    public static IntConstant v(int value)
    {
        if(value > -127 && value < 128)
        {
            int idx = value + ABS_MIN_CACHE;
            IntConstant c = CACHED[idx];
            if(c != null)
            {
                return c;
            } else
            {
                c = new IntConstant(value);
                CACHED[idx] = c;
                return c;
            }
        } else
        {
            return new IntConstant(value);
        }
    }

    public boolean equals(Object c)
    {
        return (c instanceof IntConstant) && ((IntConstant)c).value == value;
    }

    public int hashCode()
    {
        return value;
    }

    public NumericConstant add(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value + ((IntConstant)c).value);
    }

    public NumericConstant subtract(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value - ((IntConstant)c).value);
    }

    public NumericConstant multiply(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value * ((IntConstant)c).value);
    }

    public NumericConstant divide(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value / ((IntConstant)c).value);
    }

    public NumericConstant remainder(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value % ((IntConstant)c).value);
    }

    public NumericConstant equalEqual(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value != ((IntConstant)c).value ? 0 : 1);
    }

    public NumericConstant notEqual(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value == ((IntConstant)c).value ? 0 : 1);
    }

    public boolean isLessThan(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return value < ((IntConstant)c).value;
    }

    public NumericConstant lessThan(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value >= ((IntConstant)c).value ? 0 : 1);
    }

    public NumericConstant lessThanOrEqual(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value > ((IntConstant)c).value ? 0 : 1);
    }

    public NumericConstant greaterThan(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value <= ((IntConstant)c).value ? 0 : 1);
    }

    public NumericConstant greaterThanOrEqual(NumericConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value < ((IntConstant)c).value ? 0 : 1);
    }

    public NumericConstant negate()
    {
        return v(-value);
    }

    public ArithmeticConstant and(ArithmeticConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value & ((IntConstant)c).value);
    }

    public ArithmeticConstant or(ArithmeticConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value | ((IntConstant)c).value);
    }

    public ArithmeticConstant xor(ArithmeticConstant c)
    {
        if(!(c instanceof IntConstant))
            throw new IllegalArgumentException("IntConstant expected");
        else
            return v(value ^ ((IntConstant)c).value);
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
        return Integer.toString(value);
    }

    public Type getType()
    {
        return IntType.v();
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseIntConstant(this);
    }

    private static final long serialVersionUID = 0x77a8174920ece3d8L;
    public final int value;
    private static final int MAX_CACHE = 128;
    private static final int MIN_CACHE = -127;
    private static final int ABS_MIN_CACHE;
    private static final IntConstant CACHED[];

    static 
    {
        ABS_MIN_CACHE = Math.abs(-127);
        CACHED = new IntConstant[128 + ABS_MIN_CACHE];
    }
}
