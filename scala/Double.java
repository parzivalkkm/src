// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Double.scala

package scala;


// Referenced classes of package scala:
//            Double$

public abstract class Double
{

    public static String toString()
    {
        return Double$.MODULE$.toString();
    }

    public static double unbox(Object obj)
    {
        return Double$.MODULE$.unbox(obj);
    }

    public static Double box(double d)
    {
        return Double$.MODULE$.box(d);
    }

    public static double MaxValue()
    {
        return Double$.MODULE$.MaxValue();
    }

    public static double MinValue()
    {
        return Double$.MODULE$.MinValue();
    }

    public static double NegativeInfinity()
    {
        return Double$.MODULE$.NegativeInfinity();
    }

    public static double PositiveInfinity()
    {
        return Double$.MODULE$.PositiveInfinity();
    }

    public static double NaN()
    {
        return Double$.MODULE$.NaN();
    }

    public static double MinPositiveValue()
    {
        return Double$.MODULE$.MinPositiveValue();
    }

    public Double()
    {
    }

    public abstract byte toByte();

    public abstract short toShort();

    public abstract char toChar();

    public abstract int toInt();

    public abstract long toLong();

    public abstract float toFloat();

    public abstract double toDouble();

    public abstract double unary_$plus();

    public abstract double unary_$minus();

    public abstract String $plus(String s);

    public abstract boolean $eq$eq(byte byte0);

    public abstract boolean $eq$eq(short word0);

    public abstract boolean $eq$eq(char c);

    public abstract boolean $eq$eq(int i);

    public abstract boolean $eq$eq(long l);

    public abstract boolean $eq$eq(float f);

    public abstract boolean $eq$eq(double d);

    public abstract boolean $bang$eq(byte byte0);

    public abstract boolean $bang$eq(short word0);

    public abstract boolean $bang$eq(char c);

    public abstract boolean $bang$eq(int i);

    public abstract boolean $bang$eq(long l);

    public abstract boolean $bang$eq(float f);

    public abstract boolean $bang$eq(double d);

    public abstract boolean $less(byte byte0);

    public abstract boolean $less(short word0);

    public abstract boolean $less(char c);

    public abstract boolean $less(int i);

    public abstract boolean $less(long l);

    public abstract boolean $less(float f);

    public abstract boolean $less(double d);

    public abstract boolean $less$eq(byte byte0);

    public abstract boolean $less$eq(short word0);

    public abstract boolean $less$eq(char c);

    public abstract boolean $less$eq(int i);

    public abstract boolean $less$eq(long l);

    public abstract boolean $less$eq(float f);

    public abstract boolean $less$eq(double d);

    public abstract boolean $greater(byte byte0);

    public abstract boolean $greater(short word0);

    public abstract boolean $greater(char c);

    public abstract boolean $greater(int i);

    public abstract boolean $greater(long l);

    public abstract boolean $greater(float f);

    public abstract boolean $greater(double d);

    public abstract boolean $greater$eq(byte byte0);

    public abstract boolean $greater$eq(short word0);

    public abstract boolean $greater$eq(char c);

    public abstract boolean $greater$eq(int i);

    public abstract boolean $greater$eq(long l);

    public abstract boolean $greater$eq(float f);

    public abstract boolean $greater$eq(double d);

    public abstract double $plus(byte byte0);

    public abstract double $plus(short word0);

    public abstract double $plus(char c);

    public abstract double $plus(int i);

    public abstract double $plus(long l);

    public abstract double $plus(float f);

    public abstract double $plus(double d);

    public abstract double $minus(byte byte0);

    public abstract double $minus(short word0);

    public abstract double $minus(char c);

    public abstract double $minus(int i);

    public abstract double $minus(long l);

    public abstract double $minus(float f);

    public abstract double $minus(double d);

    public abstract double $times(byte byte0);

    public abstract double $times(short word0);

    public abstract double $times(char c);

    public abstract double $times(int i);

    public abstract double $times(long l);

    public abstract double $times(float f);

    public abstract double $times(double d);

    public abstract double $div(byte byte0);

    public abstract double $div(short word0);

    public abstract double $div(char c);

    public abstract double $div(int i);

    public abstract double $div(long l);

    public abstract double $div(float f);

    public abstract double $div(double d);

    public abstract double $percent(byte byte0);

    public abstract double $percent(short word0);

    public abstract double $percent(char c);

    public abstract double $percent(int i);

    public abstract double $percent(long l);

    public abstract double $percent(float f);

    public abstract double $percent(double d);
}
