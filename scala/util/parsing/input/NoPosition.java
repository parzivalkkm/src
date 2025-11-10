// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoPosition.scala

package scala.util.parsing.input;


// Referenced classes of package scala.util.parsing.input:
//            NoPosition$, Position

public final class NoPosition
{

    public static boolean $less(Position position)
    {
        return NoPosition$.MODULE$.$less(position);
    }

    public static String lineContents()
    {
        return NoPosition$.MODULE$.lineContents();
    }

    public static String longString()
    {
        return NoPosition$.MODULE$.longString();
    }

    public static String toString()
    {
        return NoPosition$.MODULE$.toString();
    }

    public static int column()
    {
        return NoPosition$.MODULE$.column();
    }

    public static int line()
    {
        return NoPosition$.MODULE$.line();
    }
}
