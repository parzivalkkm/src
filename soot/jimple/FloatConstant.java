// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatConstant.java

package soot.jimple;

import soot.FloatType;
import soot.Type;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            RealConstant, ConstantSwitch, IntConstant, NumericConstant

public class FloatConstant extends RealConstant
{

    protected FloatConstant(float value)
    {
        this.value = value;
    }

    public static FloatConstant v(float value)
    {
        if(Float.compare(value, 0.0F) == 0)
            return ZERO;
        if(Float.compare(value, 1.0F) == 0)
            return ONE;
        else
            return new FloatConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof FloatConstant) && Float.compare(((FloatConstant)c).value, value) == 0;
    }

    public int hashCode()
    {
        return Float.floatToIntBits(value);
    }

    public NumericConstant add(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value + ((FloatConstant)c).value);
    }

    public NumericConstant subtract(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value - ((FloatConstant)c).value);
    }

    public NumericConstant multiply(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value * ((FloatConstant)c).value);
    }

    public NumericConstant divide(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value / ((FloatConstant)c).value);
    }

    public NumericConstant remainder(NumericConstant c)
    {
        assertInstanceOf(c);
        return v(value % ((FloatConstant)c).value);
    }

    public NumericConstant equalEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Float.compare(value, ((FloatConstant)c).value) != 0 ? 0 : 1);
    }

    public NumericConstant notEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Float.compare(value, ((FloatConstant)c).value) == 0 ? 0 : 1);
    }

    public boolean isLessThan(NumericConstant c)
    {
        assertInstanceOf(c);
        return Float.compare(value, ((FloatConstant)c).value) < 0;
    }

    public NumericConstant lessThan(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Float.compare(value, ((FloatConstant)c).value) >= 0 ? 0 : 1);
    }

    public NumericConstant lessThanOrEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Float.compare(value, ((FloatConstant)c).value) > 0 ? 0 : 1);
    }

    public NumericConstant greaterThan(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Float.compare(value, ((FloatConstant)c).value) <= 0 ? 0 : 1);
    }

    public NumericConstant greaterThanOrEqual(NumericConstant c)
    {
        assertInstanceOf(c);
        return IntConstant.v(Float.compare(value, ((FloatConstant)c).value) < 0 ? 0 : 1);
    }

    public IntConstant cmpg(RealConstant constant)
    {
        assertInstanceOf(constant);
        float cValue = ((FloatConstant)constant).value;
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
        float cValue = ((FloatConstant)constant).value;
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
        String floatString = Float.toString(value);
        String s = floatString;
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
            return (new StringBuilder()).append("#").append(floatString).append("F").toString();
        }
        return (new StringBuilder()).append(floatString).append("F").toString();
    }

    public Type getType()
    {
        return FloatType.v();
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseFloatConstant(this);
    }

    private void assertInstanceOf(NumericConstant constant)
    {
        if(!(constant instanceof FloatConstant))
            throw new IllegalArgumentException("FloatConstant expected");
        else
            return;
    }

    private static final long serialVersionUID = 0x7853cf69ee4b11a5L;
    public static final FloatConstant ZERO = new FloatConstant(0.0F);
    public static final FloatConstant ONE = new FloatConstant(1.0F);
    public final float value;

}
