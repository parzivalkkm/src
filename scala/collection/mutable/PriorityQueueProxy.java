// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PriorityQueueProxy.scala

package scala.collection.mutable;

import scala.Proxy;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.math.Ordering;

// Referenced classes of package scala.collection.mutable:
//            PriorityQueue, Queue, Builder

public abstract class PriorityQueueProxy extends PriorityQueue
    implements Proxy
{

    public int hashCode()
    {
        return scala.Proxy.class.hashCode(this);
    }

    public boolean equals(Object that)
    {
        return scala.Proxy.class.equals(this, that);
    }

    public String toString()
    {
        return scala.Proxy.class.toString(this);
    }

    public Ordering scala$collection$mutable$PriorityQueueProxy$$super$ord()
    {
        return super.ord();
    }

    public abstract PriorityQueue self();

    public Iterator iterator()
    {
        return self().iterator();
    }

    public int length()
    {
        return self().length();
    }

    public boolean isEmpty()
    {
        return self().isEmpty();
    }

    public PriorityQueueProxy $plus$eq(Object elem)
    {
        self().$plus$eq(elem);
        return this;
    }

    public PriorityQueueProxy $plus$plus$eq(TraversableOnce it)
    {
        self().$plus$plus$eq(it);
        return this;
    }

    public void enqueue(Seq elems)
    {
        self().$plus$plus$eq(elems);
    }

    public Object dequeue()
    {
        return self().dequeue();
    }

    public Object head()
    {
        return self().head();
    }

    /**
     * @deprecated Method max is deprecated
     */

    public Object max()
    {
        return self().max();
    }

    public void clear()
    {
        self().clear();
    }

    public Queue toQueue()
    {
        return self().toQueue();
    }

    public PriorityQueue clone()
    {
        return new PriorityQueueProxy() {

            public PriorityQueue self()
            {
                return $outer.self().clone();
            }

            public volatile Object self()
            {
                return self();
            }

            private final PriorityQueueProxy $outer;

            public 
            {
                if(PriorityQueueProxy.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PriorityQueueProxy.this;
                    super(scala$collection$mutable$PriorityQueueProxy$$super$ord());
                    return;
                }
            }
        }
;
    }

    public volatile Object clone()
    {
        return clone();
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

    public PriorityQueueProxy(Ordering ord)
    {
        super(ord);
        scala.Proxy.class.$init$(this);
    }
}
