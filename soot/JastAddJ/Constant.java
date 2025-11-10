// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constant.java

package soot.JastAddJ;


public class Constant
{
    static class ConstantString extends Constant
    {

        String stringValue()
        {
            return value;
        }

        private String value;

        public ConstantString(String s)
        {
            value = s;
        }
    }

    static class ConstantBoolean extends Constant
    {

        boolean booleanValue()
        {
            return value;
        }

        String stringValue()
        {
            return (new Boolean(value)).toString();
        }

        private boolean value;

        public ConstantBoolean(boolean b)
        {
            value = b;
        }
    }

    static class ConstantChar extends Constant
    {

        int intValue()
        {
            return value;
        }

        long longValue()
        {
            return (long)value;
        }

        float floatValue()
        {
            return (float)value;
        }

        double doubleValue()
        {
            return (double)value;
        }

        String stringValue()
        {
            return (new Character(value)).toString();
        }

        private char value;

        public ConstantChar(char c)
        {
            value = c;
        }
    }

    static class ConstantDouble extends Constant
    {

        int intValue()
        {
            return (int)value;
        }

        long longValue()
        {
            return (long)value;
        }

        float floatValue()
        {
            return (float)value;
        }

        double doubleValue()
        {
            return value;
        }

        String stringValue()
        {
            return (new Double(value)).toString();
        }

        private double value;

        public ConstantDouble(double d)
        {
            value = d;
        }
    }

    static class ConstantFloat extends Constant
    {

        int intValue()
        {
            return (int)value;
        }

        long longValue()
        {
            return (long)value;
        }

        float floatValue()
        {
            return value;
        }

        double doubleValue()
        {
            return (double)value;
        }

        String stringValue()
        {
            return (new Float(value)).toString();
        }

        private float value;

        public ConstantFloat(float f)
        {
            value = f;
        }
    }

    static class ConstantLong extends Constant
    {

        int intValue()
        {
            return (int)value;
        }

        long longValue()
        {
            return value;
        }

        float floatValue()
        {
            return (float)value;
        }

        double doubleValue()
        {
            return (double)value;
        }

        String stringValue()
        {
            return (new Long(value)).toString();
        }

        private long value;

        public ConstantLong(long l)
        {
            value = l;
        }
    }

    static class ConstantInt extends Constant
    {

        int intValue()
        {
            return value;
        }

        long longValue()
        {
            return (long)value;
        }

        float floatValue()
        {
            return (float)value;
        }

        double doubleValue()
        {
            return (double)value;
        }

        String stringValue()
        {
            return (new Integer(value)).toString();
        }

        private int value;

        public ConstantInt(int i)
        {
            value = i;
        }
    }


    int intValue()
    {
        throw new UnsupportedOperationException();
    }

    long longValue()
    {
        throw new UnsupportedOperationException();
    }

    float floatValue()
    {
        throw new UnsupportedOperationException();
    }

    double doubleValue()
    {
        throw new UnsupportedOperationException();
    }

    boolean booleanValue()
    {
        throw new UnsupportedOperationException(getClass().getName());
    }

    String stringValue()
    {
        throw new UnsupportedOperationException();
    }

    protected Constant()
    {
        error = false;
    }

    static Constant create(int i)
    {
        return new ConstantInt(i);
    }

    static Constant create(long l)
    {
        return new ConstantLong(l);
    }

    static Constant create(float f)
    {
        return new ConstantFloat(f);
    }

    static Constant create(double d)
    {
        return new ConstantDouble(d);
    }

    static Constant create(boolean b)
    {
        return new ConstantBoolean(b);
    }

    static Constant create(char c)
    {
        return new ConstantChar(c);
    }

    static Constant create(String s)
    {
        return new ConstantString(s);
    }

    public boolean error;
}
