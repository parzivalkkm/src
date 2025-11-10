// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import java.io.PrintStream;
import java.util.concurrent.ConcurrentLinkedQueue;
import scala.Console$;
import scala.Serializable;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.collection.concurrent:
//            Debug$

public final class Debug
{

    public static void clear()
    {
        Debug$.MODULE$.clear();
    }

    public static void flush()
    {
        Debug$.MODULE$.flush();
    }

    public static boolean log(Object obj)
    {
        return Debug$.MODULE$.log(obj);
    }

    public static ConcurrentLinkedQueue logbuffer()
    {
        return Debug$.MODULE$.logbuffer();
    }

    // Unreferenced inner class scala/collection/concurrent/Debug$$anonfun$flush$1

/* anonymous class */
    public static class .anonfun.flush._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object s)
        {
            Console$.MODULE$.out().println(s.toString());
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }

}
