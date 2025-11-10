// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Char.scala

package scala;


// Referenced classes of package scala:
//            Char$

public abstract class Char
{

    public static double char2double(char c)
    {
        return Char$.MODULE$.char2double(c);
    }

    public static float char2float(char c)
    {
        return Char$.MODULE$.char2float(c);
    }

    public static long char2long(char c)
    {
        return Char$.MODULE$.char2long(c);
    }

    public static int char2int(char c)
    {
        return Char$.MODULE$.char2int(c);
    }

    public static String toString()
    {
        return Char$.MODULE$.toString();
    }

    public static char unbox(Object obj)
    {
        return Char$.MODULE$.unbox(obj);
    }

    public static Character box(char c)
    {
        return Char$.MODULE$.box(c);
    }

    public static char MaxValue()
    {
        return Char$.MODULE$.MaxValue();
    }

    public static char MinValue()
    {
        return Char$.MODULE$.MinValue();
    }

    public Char()
    {
    }

    public abstract byte toByte();

    public abstract short toShort();

    public abstract char toChar();

    public abstract int toInt();

    public abstract long toLong();

    public abstract float toFloat();

    public abstract double toDouble();

    public abstract int unary_$tilde();

    public abstract int unary_$plus();

    public abstract int unary_$minus();

    public abstract String $plus(String s);

    public abstract int $less$less(int i);

    public abstract int $less$less(long l);

    public abstract int $greater$greater$greater(int i);

    public abstract int $greater$greater$greater(long l);

    public abstract int $greater$greater(int i);

    public abstract int $greater$greater(long l);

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

    public abstract int $bar(byte byte0);

    public abstract int $bar(short word0);

    public abstract int $bar(char c);

    public abstract int $bar(int i);

    public abstract long $bar(long l);

    public abstract int $amp(byte byte0);

    public abstract int $amp(short word0);

    public abstract int $amp(char c);

    public abstract int $amp(int i);

    public abstract long $amp(long l);

    public abstract int $up(byte byte0);

    public abstract int $up(short word0);

    public abstract int $up(char c);

    public abstract int $up(int i);

    public abstract long $up(long l);

    public abstract int $plus(byte byte0);

    public abstract int $plus(short word0);

    public abstract int $plus(char c);

    public abstract int $plus(int i);

    public abstract long $plus(long l);

    public abstract float $plus(float f);

    public abstract double $plus(double d);

    public abstract int $minus(byte byte0);

    public abstract int $minus(short word0);

    public abstract int $minus(char c);

    public abstract int $minus(int i);

    public abstract long $minus(long l);

    public abstract float $minus(float f);

    public abstract double $minus(double d);

    public abstract int $times(byte byte0);

    public abstract int $times(short word0);

    public abstract int $times(char c);

    public abstract int $times(int i);

    public abstract long $times(long l);

    public abstract float $times(float f);

    public abstract double $times(double d);

    public abstract int $div(byte byte0);

    public abstract int $div(short word0);

    public abstract int $div(char c);

    public abstract int $div(int i);

    public abstract long $div(long l);

    public abstract float $div(float f);

    public abstract double $div(double d);

    public abstract int $percent(byte byte0);

    public abstract int $percent(short word0);

    public abstract int $percent(char c);

    public abstract int $percent(int i);

    public abstract long $percent(long l);

    public abstract float $percent(float f);

    public abstract double $percent(double d);
}
