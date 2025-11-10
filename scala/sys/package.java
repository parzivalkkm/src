// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.sys;

import scala.Function0;
import scala.collection.IndexedSeq;
import scala.collection.immutable.Map;
import scala.runtime.Nothing$;

// Referenced classes of package scala.sys:
//            package$, ShutdownHookThread, SystemProperties

public final class package
{

    public static IndexedSeq allThreads()
    {
        return package$.MODULE$.allThreads();
    }

    public static ShutdownHookThread addShutdownHook(Function0 function0)
    {
        return package$.MODULE$.addShutdownHook(function0);
    }

    public static Map env()
    {
        return package$.MODULE$.env();
    }

    public static SystemProperties props()
    {
        return package$.MODULE$.props();
    }

    public static Runtime runtime()
    {
        return package$.MODULE$.runtime();
    }

    public static Nothing$ exit(int i)
    {
        return package$.MODULE$.exit(i);
    }

    public static Nothing$ exit()
    {
        return package$.MODULE$.exit();
    }

    public static Nothing$ error(String s)
    {
        return package$.MODULE$.error(s);
    }
}
