// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constants.java

package gnu.trove.impl;

import java.io.PrintStream;

public class Constants
{

    public Constants()
    {
    }

    private static final boolean VERBOSE;
    public static final int DEFAULT_CAPACITY = 10;
    public static final float DEFAULT_LOAD_FACTOR = 0.5F;
    public static final byte DEFAULT_BYTE_NO_ENTRY_VALUE;
    public static final short DEFAULT_SHORT_NO_ENTRY_VALUE;
    public static final char DEFAULT_CHAR_NO_ENTRY_VALUE;
    public static final int DEFAULT_INT_NO_ENTRY_VALUE;
    public static final long DEFAULT_LONG_NO_ENTRY_VALUE;
    public static final float DEFAULT_FLOAT_NO_ENTRY_VALUE;
    public static final double DEFAULT_DOUBLE_NO_ENTRY_VALUE;

    static 
    {
        VERBOSE = System.getProperty("gnu.trove.verbose", null) != null;
        String property = System.getProperty("gnu.trove.no_entry.byte", "0");
        byte value;
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 127;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = -128;
        else
            value = Byte.valueOf(property).byteValue();
        if(value > 127)
            value = 127;
        else
        if(value < -128)
            value = -128;
        DEFAULT_BYTE_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_BYTE_NO_ENTRY_VALUE: ").append(DEFAULT_BYTE_NO_ENTRY_VALUE).toString());
        property = System.getProperty("gnu.trove.no_entry.short", "0");
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 32767;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = -32768;
        else
            value = Short.valueOf(property).shortValue();
        if(value > 32767)
            value = 32767;
        else
        if(value < -32768)
            value = -32768;
        DEFAULT_SHORT_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_SHORT_NO_ENTRY_VALUE: ").append(DEFAULT_SHORT_NO_ENTRY_VALUE).toString());
        property = System.getProperty("gnu.trove.no_entry.char", "\0");
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 65535;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = 0;
        else
            value = property.toCharArray()[0];
        if(value > '\uFFFF')
            value = 65535;
        else
        if(value < 0)
            value = 0;
        DEFAULT_CHAR_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_CHAR_NO_ENTRY_VALUE: ").append(Integer.valueOf(value)).toString());
        property = System.getProperty("gnu.trove.no_entry.int", "0");
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 0x7fffffff;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = 0x80000000;
        else
            value = Integer.valueOf(property).intValue();
        DEFAULT_INT_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_INT_NO_ENTRY_VALUE: ").append(DEFAULT_INT_NO_ENTRY_VALUE).toString());
        String property = System.getProperty("gnu.trove.no_entry.long", "0");
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 0x7fffffffffffffffL;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = 0x8000000000000000L;
        else
            value = Long.valueOf(property).longValue();
        DEFAULT_LONG_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_LONG_NO_ENTRY_VALUE: ").append(DEFAULT_LONG_NO_ENTRY_VALUE).toString());
        property = System.getProperty("gnu.trove.no_entry.float", "0");
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 3.402823E+038F;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = 1.401298E-045F;
        else
        if("MIN_NORMAL".equalsIgnoreCase(property))
            value = 1.175494E-038F;
        else
        if("NEGATIVE_INFINITY".equalsIgnoreCase(property))
            value = (-1.0F / 0.0F);
        else
        if("POSITIVE_INFINITY".equalsIgnoreCase(property))
            value = (1.0F / 0.0F);
        else
            value = Float.valueOf(property).floatValue();
        DEFAULT_FLOAT_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_FLOAT_NO_ENTRY_VALUE: ").append(DEFAULT_FLOAT_NO_ENTRY_VALUE).toString());
        property = System.getProperty("gnu.trove.no_entry.double", "0");
        if("MAX_VALUE".equalsIgnoreCase(property))
            value = 1.7976931348623157E+308D;
        else
        if("MIN_VALUE".equalsIgnoreCase(property))
            value = 4.9406564584124654E-324D;
        else
        if("MIN_NORMAL".equalsIgnoreCase(property))
            value = 2.2250738585072014E-308D;
        else
        if("NEGATIVE_INFINITY".equalsIgnoreCase(property))
            value = (-1.0D / 0.0D);
        else
        if("POSITIVE_INFINITY".equalsIgnoreCase(property))
            value = (1.0D / 0.0D);
        else
            value = Double.valueOf(property).doubleValue();
        DEFAULT_DOUBLE_NO_ENTRY_VALUE = value;
        if(VERBOSE)
            System.out.println((new StringBuilder()).append("DEFAULT_DOUBLE_NO_ENTRY_VALUE: ").append(DEFAULT_DOUBLE_NO_ENTRY_VALUE).toString());
    }
}
