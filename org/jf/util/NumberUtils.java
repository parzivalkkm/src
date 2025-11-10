// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberUtils.java

package org.jf.util;

import java.text.DecimalFormat;

public class NumberUtils
{

    public NumberUtils()
    {
    }

    public static boolean isLikelyFloat(int value)
    {
        if(value == canonicalFloatNaN || value == maxFloat || value == piFloat || value == eFloat)
            return true;
        if(value == 0x7fffffff || value == 0x80000000)
            return false;
        int packageId = value >> 24;
        int resourceType = value >> 16 & 0xff;
        int resourceId = value & 0xffff;
        if((packageId == 127 || packageId == 1) && resourceType < 31 && resourceId < 4095)
            return false;
        float floatValue = Float.intBitsToFloat(value);
        if(Float.isNaN(floatValue))
            return false;
        String asInt = format.format(value);
        String asFloat = format.format(floatValue);
        int decimalPoint = asFloat.indexOf('.');
        int exponent = asFloat.indexOf("E");
        int zeros = asFloat.indexOf("000");
        if(zeros > decimalPoint && zeros < exponent)
        {
            asFloat = (new StringBuilder()).append(asFloat.substring(0, zeros)).append(asFloat.substring(exponent)).toString();
        } else
        {
            int nines = asFloat.indexOf("999");
            if(nines > decimalPoint && nines < exponent)
                asFloat = (new StringBuilder()).append(asFloat.substring(0, nines)).append(asFloat.substring(exponent)).toString();
        }
        return asFloat.length() < asInt.length();
    }

    public static boolean isLikelyDouble(long value)
    {
        if(value == canonicalDoubleNaN || value == maxDouble || value == piDouble || value == eDouble)
            return true;
        if(value == 0x7fffffffffffffffL || value == 0x8000000000000000L)
            return false;
        double doubleValue = Double.longBitsToDouble(value);
        if(Double.isNaN(doubleValue))
            return false;
        String asLong = format.format(value);
        String asDouble = format.format(doubleValue);
        int decimalPoint = asDouble.indexOf('.');
        int exponent = asDouble.indexOf("E");
        int zeros = asDouble.indexOf("000");
        if(zeros > decimalPoint && zeros < exponent)
        {
            asDouble = (new StringBuilder()).append(asDouble.substring(0, zeros)).append(asDouble.substring(exponent)).toString();
        } else
        {
            int nines = asDouble.indexOf("999");
            if(nines > decimalPoint && nines < exponent)
                asDouble = (new StringBuilder()).append(asDouble.substring(0, nines)).append(asDouble.substring(exponent)).toString();
        }
        return asDouble.length() < asLong.length();
    }

    private static final int canonicalFloatNaN = Float.floatToRawIntBits((0.0F / 0.0F));
    private static final int maxFloat = Float.floatToRawIntBits(3.402823E+038F);
    private static final int piFloat = Float.floatToRawIntBits(3.141593F);
    private static final int eFloat = Float.floatToRawIntBits(2.718282F);
    private static final long canonicalDoubleNaN = Double.doubleToRawLongBits((0.0D / 0.0D));
    private static final long maxDouble = Double.doubleToLongBits(1.7976931348623157E+308D);
    private static final long piDouble = Double.doubleToLongBits(3.1415926535897931D);
    private static final long eDouble = Double.doubleToLongBits(2.7182818284590451D);
    private static final DecimalFormat format = new DecimalFormat("0.####################E0");

}
