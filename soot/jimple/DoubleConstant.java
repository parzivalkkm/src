// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleConstant.java

package soot.jimple;

import soot.DoubleType;
import soot.Type;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            RealConstant, ConstantSwitch, IntConstant, NumericConstant

public class DoubleConstant extends RealConstant
{

    private DoubleConstant(double value)
    {
        this.value = value;
    }

    public static DoubleConstant v(double value)
    {
        if(Double.compare(value, 0.0D) == 0)
            return ZERO;
        if(Double.compare(value, 1.0D) == 0)
            return ONE;
        else
            return new DoubleConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof DoubleConstant) && Double.compare(((DoubleConstant)c).value, value) == 0;
    }

    public int hashCode()
    {
        long v = Double.doubleToLongBits(value);
        return (int)(v ^ v >>> 32);
    }

    public NumericConstant add(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value + ((DoubleConstant)c).value);
    }

    public NumericConstant subtract(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value - ((DoubleConstant)c).value);
    }

    public NumericConstant multiply(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value * ((DoubleConstant)c).value);
    }

    public NumericConstant divide(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value / ((DoubleConstant)c).value);
    }

    public NumericConstant remainder(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value % ((DoubleConstant)c).value);
    }

    public NumericConstant equalEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Double.compare(value, ((DoubleConstant)c).value) != 0 ? 0 : 1);
    }

    public NumericConstant notEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Double.compare(value, ((DoubleConstant)c).value) == 0 ? 0 : 1);
    }

    public boolean isLessThan(NumericConstant c)
    {
        assertInstanceOf(c);
        return Double.compare(value, ((DoubleConstant)c).value) < 0;
    }

    public NumericConstant lessThan(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Double.compare(value, ((DoubleConstant)c).value) >= 0 ? 0 : 1);
    }

    public NumericConstant lessThanOrEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Double.compare(value, ((DoubleConstant)c).value) > 0 ? 0 : 1);
    }

    public NumericConstant greaterThan(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Double.compare(value, ((DoubleConstant)c).value) <= 0 ? 0 : 1);
    }

    public NumericConstant greaterThanOrEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Double.compare(value, ((DoubleConstant)c).value) < 0 ? 0 : 1);
    }

    public IntConstant cmpg(RealConstant constant)
    {
        assertInstanceOf(constant);
        double cValue = ((DoubleConstant)constant).value;
        if(value < cValue)
            return IntConstant.v(-1);
        if(value == cValue)
            return IntConstant.v(0);
        else
            return IntConstant.v(1);
    }

    public IntConstant cmpl(RealConstant constant)
    {
        assertInstanceOf(constant);
        double cValue = ((DoubleConstant)constant).value;
        if(value > cValue)
            return IntConstant.v(1);
        if(value == cValue)
            return IntConstant.v(0);
        else
            return IntConstant.v(-1);
    }

    public NumericConstant negate()
    {
        return v(-value);
    }

    public String toString()
    {
        String doubleString = Double.toString(value);
        String s = doubleString;
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 78043: 
            if(s.equals("NaN"))
                byte0 = 0;
            break;

        case 237817416: 
            if(s.equals("Infinity"))
                byte0 = 1;
            break;

        case 506745205: 
            if(s.equals("-Infinity"))
                byte0 = 2;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
            return (new StringBuilder()).append("#").append(doubleString).toString();
        }
        return doubleString;
    }

    public Type getType()
    {
        return DoubleType.v();
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseDoubleConstant(this);
    }

    private void assertInstanceOf(NumericConstant constant)
    {
        if(!(constant instanceof DoubleConstant))
            throw new IllegalArgumentException("DoubleConstant expected");
        else
            return;
    }

    private static final long serialVersionUID = 0xa05fa7fdeff981a1L;
    public final double value;
    public static final DoubleConstant ZERO = new DoubleConstant(0.0D);
    public static final DoubleConstant ONE = new DoubleConstant(1.0D);

}
