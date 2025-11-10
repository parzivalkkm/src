// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceQueue.scala

package scala.ref;

import java.lang.ref.Reference;
import scala.None$;
import scala.Option;
import scala.Some;

// Referenced classes of package scala.ref:
//            ReferenceWithWrapper

public class ReferenceQueue
{

    public java.lang.ref.ReferenceQueue underlying()
    {
        return underlying;
    }

    public String toString()
    {
        return underlying().toString();
    }

    public Option Wrapper(Reference jref)
    {
        Object obj;
        if(jref == null)
            obj = None$.MODULE$;
        else
            obj = new Some(((ReferenceWithWrapper)jref).wrapper());
        return ((Option) (obj));
    }

    public Option poll()
    {
        return Wrapper(underlying().poll());
    }

    public Option remove()
    {
        return Wrapper(underlying().remove());
    }

    public Option remove(long timeout)
    {
        return Wrapper(underlying().remove(timeout));
    }

    public ReferenceQueue()
    {
    }

    private final java.lang.ref.ReferenceQueue underlying = new java.lang.ref.ReferenceQueue();
}
