// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Long.scala

package scala;


// Referenced classes of package scala:
//            Long$

public abstract class Long
{

    public static double long2double(long l)
    {
        return Long$.MODULE$.long2double(l);
    }

    public static float long2float(long l)
    {
        return Long$.MODULE$.long2float(l);
    }

    public static String toString()
    {
        return Long$.MODULE$.toString();
    }

    public static long unbox(Object obj)
    {
        return Long$.MODULE$.unbox(obj);
    }

    public static Long box(long l)
    {
        return Long$.MODULE$.box(l);
    }

    public static long MaxValue()
    {
        return Long$.MODULE$.MaxValue();
    }

    public static long MinValue()
    {
        return Long$.MODULE$.MinValue();
    }

    public Long()
    {
    }

    public abstract byte toByte();

    public abstract short toShort();

    public abstract char toChar();

    public abstract int toInt();

    public abstract long toLong();

    public abstract float toFloat();

    public abstract double toDouble();

    public abstract long unary_$tilde();

    public abstract long unary_$plus();

    public abstract long unary_$minus();

    public abstract String $plus(String s);

    public abstract long $less$less(int i);

    public abstract long $less$less(long l);

    public abstract long $greater$greater$greater(int i);

    public abstract long $greater$greater$greater(long l);

    public abstract long $greater$greater(int i);

    public abstract long $greater$greater(long l);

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

    public abstract long $bar(byte byte0);

    public abstract long $bar(short word0);

    public abstract long $bar(char c);

    public abstract long $bar(int i);

    public abstract long $bar(long l);

    public abstract long $amp(byte byte0);

    public abstract long $amp(short word0);

    public abstract long $amp(char c);

    public abstract long $amp(int i);

    public abstract long $amp(long l);

    public abstract long $up(byte byte0);

    public abstract long $up(short word0);

    public abstract long $up(char c);

    public abstract long $up(int i);

    public abstract long $up(long l);

    public abstract long $plus(byte byte0);

    public abstract long $plus(short word0);

    public abstract long $plus(char c);

    public abstract long $plus(int i);

    public abstract long $plus(long l);

    public abstract float $plus(float f);

    public abstract double $plus(double d);

    public abstract long $minus(byte byte0);

    public abstract long $minus(short word0);

    public abstract long $minus(char c);

    public abstract long $minus(int i);

    public abstract long $minus(long l);

    public abstract float $minus(float f);

    public abstract double $minus(double d);

    public abstract long $times(byte byte0);

    public abstract long $times(short word0);

    public abstract long $times(char c);

    public abstract long $times(int i);

    public abstract long $times(long l);

    public abstract float $times(float f);

    public abstract double $times(double d);

    public abstract long $div(byte byte0);

    public abstract long $div(short word0);

    public abstract long $div(char c);

    public abstract long $div(int i);

    public abstract long $div(long l);

    public abstract float $div(float f);

    public abstract double $div(double d);

    public abstract long $percent(byte byte0);

    public abstract long $percent(short word0);

    public abstract long $percent(char c);

    public abstract long $percent(int i);

    public abstract long $percent(long l);

    public abstract float $percent(float f);

    public abstract double $percent(double d);
}
