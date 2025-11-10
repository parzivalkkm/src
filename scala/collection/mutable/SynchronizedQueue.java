// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedQueue.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Option;
import scala.collection.Seq;
import scala.collection.TraversableOnce;
import scala.collection.generic.Growable;

// Referenced classes of package scala.collection.mutable:
//            Queue, MutableList, Seq, Builder

public class SynchronizedQueue extends Queue
{

    public synchronized boolean isEmpty()
    {
        return super.isEmpty();
    }

    public synchronized SynchronizedQueue $plus$eq(Object elem)
    {
        return (SynchronizedQueue)super.$plus$eq(elem);
    }

    public synchronized SynchronizedQueue $plus$plus$eq(TraversableOnce xs)
    {
        return (SynchronizedQueue)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public void enqueue(Seq elems)
    {
        SynchronizedQueue synchronizedqueue = this;
        JVM INSTR monitorenter ;
        scala.collection.generic.Growable.class.$plus$plus$eq(this, elems);
        this;
        JVM INSTR monitorexit ;
        return;
        synchronizedqueue;
        JVM INSTR monitorexit ;
        throw ;
    }

    public synchronized Object dequeue()
    {
        return super.dequeue();
    }

    public synchronized Option dequeueFirst(Function1 p)
    {
        return super.dequeueFirst(p);
    }

    public synchronized scala.collection.mutable.Seq dequeueAll(Function1 p)
    {
        return super.dequeueAll(p);
    }

    public synchronized Object front()
    {
        return super.front();
    }

    public synchronized void clear()
    {
        super.clear();
    }

    public synchronized boolean equals(Object that)
    {
        return scala.collection.GenSeqLike.class.equals(this, that);
    }

    public synchronized String toString()
    {
        return scala.collection.SeqLike.class.toString(this);
    }

    public synchronized volatile Growable $plus$plus$eq(TraversableOnce xs)
    {
        return $plus$plus$eq(xs);
    }

    public synchronized volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public synchronized volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public synchronized volatile MutableList $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public SynchronizedQueue()
    {
    }
}
