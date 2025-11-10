// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Char.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Char$
    implements AnyValCompanion
{

    public final char MinValue()
    {
        return '\0';
    }

    public final char MaxValue()
    {
        return '\uFFFF';
    }

    public Character box(char x)
    {
        return Character.valueOf(x);
    }

    public char unbox(Object x)
    {
        return ((Character)x).charValue();
    }

    public String toString()
    {
        return "object scala.Char";
    }

    public int char2int(char x)
    {
        return x;
    }

    public long char2long(char x)
    {
        return (long)x;
    }

    public float char2float(char x)
    {
        return (float)x;
    }

    public double char2double(char x)
    {
        return (double)x;
    }

    private Char$()
    {
    }

    public static final Char$ MODULE$ = this;
    private final char MinValue;
    private final char MaxValue;

    static 
    {
        new Char$();
    }
}
