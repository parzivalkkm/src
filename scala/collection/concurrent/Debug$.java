// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import java.io.PrintStream;
import java.util.AbstractQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import scala.Console$;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.JavaConversions$;
import scala.collection.convert.WrapAsScala;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

public final class Debug$
{

    private ConcurrentLinkedQueue logbuffer$lzycompute()
    {
        Debug$ debug$ = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            logbuffer = new ConcurrentLinkedQueue();
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return logbuffer;
        debug$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public ConcurrentLinkedQueue logbuffer()
    {
        return bitmap$0 ? logbuffer : logbuffer$lzycompute();
    }

    public boolean log(Object s)
    {
        return logbuffer().add(s);
    }

    public void flush()
    {
        JavaConversions$.MODULE$.asScalaIterator(logbuffer().iterator()).foreach(new Serializable() {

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
);
        logbuffer().clear();
    }

    public void clear()
    {
        logbuffer().clear();
    }

    private Debug$()
    {
    }

    public static final Debug$ MODULE$ = this;
    private ConcurrentLinkedQueue logbuffer;
    private volatile boolean bitmap$0;

    static 
    {
        new Debug$();
    }
}
