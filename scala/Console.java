// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Console.scala

package scala;

import java.io.*;
import scala.collection.Seq;
import scala.collection.immutable.List;

// Referenced classes of package scala:
//            Console$, Tuple3, Tuple2, Function0

public final class Console
{

    public static Tuple3 readf3(String s)
    {
        return Console$.MODULE$.readf3(s);
    }

    public static Tuple2 readf2(String s)
    {
        return Console$.MODULE$.readf2(s);
    }

    public static Object readf1(String s)
    {
        return Console$.MODULE$.readf1(s);
    }

    public static List readf(String s)
    {
        return Console$.MODULE$.readf(s);
    }

    public static double readDouble()
    {
        return Console$.MODULE$.readDouble();
    }

    public static float readFloat()
    {
        return Console$.MODULE$.readFloat();
    }

    public static long readLong()
    {
        return Console$.MODULE$.readLong();
    }

    public static int readInt()
    {
        return Console$.MODULE$.readInt();
    }

    public static char readChar()
    {
        return Console$.MODULE$.readChar();
    }

    public static short readShort()
    {
        return Console$.MODULE$.readShort();
    }

    public static byte readByte()
    {
        return Console$.MODULE$.readByte();
    }

    public static boolean readBoolean()
    {
        return Console$.MODULE$.readBoolean();
    }

    public static String readLine(String s, Seq seq)
    {
        return Console$.MODULE$.readLine(s, seq);
    }

    public static String readLine()
    {
        return Console$.MODULE$.readLine();
    }

    public static void printf(String s, Seq seq)
    {
        Console$.MODULE$.printf(s, seq);
    }

    public static void println(Object obj)
    {
        Console$.MODULE$.println(obj);
    }

    public static void println()
    {
        Console$.MODULE$.println();
    }

    public static void flush()
    {
        Console$.MODULE$.flush();
    }

    public static void print(Object obj)
    {
        Console$.MODULE$.print(obj);
    }

    public static Object withIn(InputStream inputstream, Function0 function0)
    {
        return Console$.MODULE$.withIn(inputstream, function0);
    }

    public static void setIn(InputStream inputstream)
    {
        Console$.MODULE$.setIn(inputstream);
    }

    public static Object withIn(Reader reader, Function0 function0)
    {
        return Console$.MODULE$.withIn(reader, function0);
    }

    public static void setIn(Reader reader)
    {
        Console$.MODULE$.setIn(reader);
    }

    public static Object withErr(OutputStream outputstream, Function0 function0)
    {
        return Console$.MODULE$.withErr(outputstream, function0);
    }

    public static void setErr(OutputStream outputstream)
    {
        Console$.MODULE$.setErr(outputstream);
    }

    public static Object withErr(PrintStream printstream, Function0 function0)
    {
        return Console$.MODULE$.withErr(printstream, function0);
    }

    public static void setErr(PrintStream printstream)
    {
        Console$.MODULE$.setErr(printstream);
    }

    public static Object withOut(OutputStream outputstream, Function0 function0)
    {
        return Console$.MODULE$.withOut(outputstream, function0);
    }

    public static void setOut(OutputStream outputstream)
    {
        Console$.MODULE$.setOut(outputstream);
    }

    public static Object withOut(PrintStream printstream, Function0 function0)
    {
        return Console$.MODULE$.withOut(printstream, function0);
    }

    public static void setOut(PrintStream printstream)
    {
        Console$.MODULE$.setOut(printstream);
    }

    public static BufferedReader in()
    {
        return Console$.MODULE$.in();
    }

    public static PrintStream err()
    {
        return Console$.MODULE$.err();
    }

    public static PrintStream out()
    {
        return Console$.MODULE$.out();
    }

    public static String INVISIBLE()
    {
        return Console$.MODULE$.INVISIBLE();
    }

    public static String REVERSED()
    {
        return Console$.MODULE$.REVERSED();
    }

    public static String BLINK()
    {
        return Console$.MODULE$.BLINK();
    }

    public static String UNDERLINED()
    {
        return Console$.MODULE$.UNDERLINED();
    }

    public static String BOLD()
    {
        return Console$.MODULE$.BOLD();
    }

    public static String RESET()
    {
        return Console$.MODULE$.RESET();
    }

    public static String WHITE_B()
    {
        return Console$.MODULE$.WHITE_B();
    }

    public static String CYAN_B()
    {
        return Console$.MODULE$.CYAN_B();
    }

    public static String MAGENTA_B()
    {
        return Console$.MODULE$.MAGENTA_B();
    }

    public static String BLUE_B()
    {
        return Console$.MODULE$.BLUE_B();
    }

    public static String YELLOW_B()
    {
        return Console$.MODULE$.YELLOW_B();
    }

    public static String GREEN_B()
    {
        return Console$.MODULE$.GREEN_B();
    }

    public static String RED_B()
    {
        return Console$.MODULE$.RED_B();
    }

    public static String BLACK_B()
    {
        return Console$.MODULE$.BLACK_B();
    }

    public static String WHITE()
    {
        return Console$.MODULE$.WHITE();
    }

    public static String CYAN()
    {
        return Console$.MODULE$.CYAN();
    }

    public static String MAGENTA()
    {
        return Console$.MODULE$.MAGENTA();
    }

    public static String BLUE()
    {
        return Console$.MODULE$.BLUE();
    }

    public static String YELLOW()
    {
        return Console$.MODULE$.YELLOW();
    }

    public static String GREEN()
    {
        return Console$.MODULE$.GREEN();
    }

    public static String RED()
    {
        return Console$.MODULE$.RED();
    }

    public static String BLACK()
    {
        return Console$.MODULE$.BLACK();
    }
}
