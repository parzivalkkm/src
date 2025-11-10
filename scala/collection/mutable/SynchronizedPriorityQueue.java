// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedPriorityQueue.scala

package scala.collection.mutable;

import scala.collection.*;
import scala.collection.generic.Growable;
import scala.math.Ordering;

// Referenced classes of package scala.collection.mutable:
//            PriorityQueue, Builder

public class SynchronizedPriorityQueue extends PriorityQueue
{

    public synchronized boolean isEmpty()
    {
        return super.isEmpty();
    }

    public SynchronizedPriorityQueue $plus$eq(Object elem)
    {
        SynchronizedPriorityQueue synchronizedpriorityqueue = this;
        JVM INSTR monitorenter ;
        super.$plus$eq(elem);
        this;
        JVM INSTR monitorexit ;
        return this;
        synchronizedpriorityqueue;
        JVM INSTR monitorexit ;
        throw ;
    }

    public SynchronizedPriorityQueue $plus$plus$eq(TraversableOnce xs)
    {
        SynchronizedPriorityQueue synchronizedpriorityqueue = this;
        JVM INSTR monitorenter ;
        scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
        this;
        JVM INSTR monitorexit ;
        return this;
        synchronizedpriorityqueue;
        JVM INSTR monitorexit ;
        throw ;
    }

    public void enqueue(Seq elems)
    {
        SynchronizedPriorityQueue synchronizedpriorityqueue = this;
        JVM INSTR monitorenter ;
        scala.collection.generic.Growable.class.$plus$plus$eq(this, elems);
        this;
        JVM INSTR monitorexit ;
        return;
        synchronizedpriorityqueue;
        JVM INSTR monitorexit ;
        throw ;
    }

    public synchronized Object dequeue()
    {
        return super.dequeue();
    }

    public synchronized Object head()
    {
        return super.head();
    }

    /**
     * @deprecated Method max is deprecated
     */

    public synchronized Object max()
    {
        return super.max();
    }

    public synchronized void clear()
    {
        super.clear();
    }

    public synchronized Iterator iterator()
    {
        return super.iterator();
    }

    public synchronized boolean equals(Object that)
    {
        return super.equals(that);
    }

    public synchronized String toString()
    {
        return super.toString();
    }

    public volatile Growable $plus$plus$eq(TraversableOnce xs)
    {
        return $plus$plus$eq(xs);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile PriorityQueue $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public SynchronizedPriorityQueue(Ordering ord)
    {
        super(ord);
    }
}
