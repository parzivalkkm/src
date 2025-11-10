// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import java.io.PrintStream;
import java.io.PrintWriter;

// Referenced classes of package scala.collection.concurrent:
//            RestartException$

public final class RestartException
{

    public static Throwable fillInStackTrace()
    {
        return RestartException$.MODULE$.fillInStackTrace();
    }

    public static void setStackTrace(StackTraceElement astacktraceelement[])
    {
        RestartException$.MODULE$.setStackTrace(astacktraceelement);
    }

    public static StackTraceElement[] getStackTrace()
    {
        return RestartException$.MODULE$.getStackTrace();
    }

    public static void printStackTrace(PrintWriter printwriter)
    {
        RestartException$.MODULE$.printStackTrace(printwriter);
    }

    public static void printStackTrace(PrintStream printstream)
    {
        RestartException$.MODULE$.printStackTrace(printstream);
    }

    public static void printStackTrace()
    {
        RestartException$.MODULE$.printStackTrace();
    }

    public static String toString()
    {
        return RestartException$.MODULE$.toString();
    }

    public static Throwable initCause(Throwable throwable)
    {
        return RestartException$.MODULE$.initCause(throwable);
    }

    public static Throwable getCause()
    {
        return RestartException$.MODULE$.getCause();
    }

    public static String getLocalizedMessage()
    {
        return RestartException$.MODULE$.getLocalizedMessage();
    }

    public static String getMessage()
    {
        return RestartException$.MODULE$.getMessage();
    }
}
