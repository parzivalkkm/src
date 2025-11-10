// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.sys;

import scala.*;
import scala.collection.*;
import scala.collection.convert.DecorateAsScala;
import scala.collection.convert.Decorators;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.Map;
import scala.collection.immutable.Map$;
import scala.collection.mutable.ArrayOps;
import scala.runtime.Nothing$;

// Referenced classes of package scala.sys:
//            SystemProperties, ShutdownHookThread$, ShutdownHookThread

public final class package$
{

    public Nothing$ error(String message)
    {
        throw new RuntimeException(message);
    }

    public Nothing$ exit()
    {
        return exit(0);
    }

    public Nothing$ exit(int status)
    {
        System.exit(status);
        throw new Throwable();
    }

    public Runtime runtime()
    {
        return Runtime.getRuntime();
    }

    public SystemProperties props()
    {
        return new SystemProperties();
    }

    public Map env()
    {
        return (Map)Map$.MODULE$.apply(((MapLike)JavaConverters$.MODULE$.mapAsScalaMapConverter(System.getenv()).asScala()).toSeq());
    }

    public ShutdownHookThread addShutdownHook(Function0 body)
    {
        return ShutdownHookThread$.MODULE$.apply(body);
    }

    public IndexedSeq allThreads()
    {
        int num = Thread.activeCount();
        Thread tarray[] = new Thread[num];
        int got = Thread.enumerate(tarray);
        return Predef$.MODULE$.wrapRefArray((Object[])Predef$.MODULE$.refArrayOps((Object[])tarray).take(got));
    }

    private package$()
    {
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }
}
