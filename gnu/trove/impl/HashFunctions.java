// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashFunctions.java

package gnu.trove.impl;


public final class HashFunctions
{

    public HashFunctions()
    {
    }

    public static int hash(double value)
    {
        if(!$assertionsDisabled && Double.isNaN(value))
        {
            throw new AssertionError("Values of NaN are not supported.");
        } else
        {
            long bits = Double.doubleToLongBits(value);
            return (int)(bits ^ bits >>> 32);
        }
    }

    public static int hash(float value)
    {
        if(!$assertionsDisabled && Float.isNaN(value))
            throw new AssertionError("Values of NaN are not supported.");
        else
            return Float.floatToIntBits(value * 6.63609E+008F);
    }

    public static int hash(int value)
    {
        return value;
    }

    public static int hash(long value)
    {
        return (int)(value ^ value >>> 32);
    }

    public static int hash(Object object)
    {
        return object != null ? object.hashCode() : 0;
    }

    public static int fastCeil(float v)
    {
        int possible_result = (int)v;
        if(v - (float)possible_result > 0.0F)
            possible_result++;
        return possible_result;
    }

    static final boolean $assertionsDisabled = !gnu/trove/impl/HashFunctions.desiredAssertionStatus();

}
