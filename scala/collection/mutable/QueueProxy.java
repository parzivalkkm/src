// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QueueProxy.scala

package scala.collection.mutable;

import scala.Proxy;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            Queue, Builder, MutableList

public interface QueueProxy
    extends Proxy
{

    public abstract Queue self();

    public abstract Object apply(int i);

    public abstract int length();

    public abstract boolean isEmpty();

    public abstract QueueProxy $plus$eq(Object obj);

    public abstract QueueProxy $plus$plus$eq(TraversableOnce traversableonce);

    public abstract void enqueue(Seq seq);

    public abstract Object dequeue();

    public abstract Object front();

    public abstract void clear();

    public abstract Iterator iterator();

    public abstract Queue clone();

    // Unreferenced inner class scala/collection/mutable/QueueProxy$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Queue
        implements QueueProxy
    {
            private class class
            {

                public static Object apply(QueueProxy $this, int n)
                {
                    return $this.self().apply(n);
                }

                public static int length(QueueProxy $this)
                {
                    return $this.self().length();
                }

                public static boolean isEmpty(QueueProxy $this)
                {
                    return $this.self().isEmpty();
                }

                public static QueueProxy $plus$eq(QueueProxy $this, Object elem)
                {
                    $this.self().$plus$eq(elem);
                    return $this;
                }

                public static QueueProxy $plus$plus$eq(QueueProxy $this, TraversableOnce it)
                {
                    $this.self().$plus$plus$eq(it);
                    return $this;
                }

                public static void enqueue(QueueProxy $this, Seq elems)
                {
                    $this.self().$plus$plus$eq(elems);
                }

                public static Object dequeue(QueueProxy $this)
                {
                    return $this.self().dequeue();
                }

                public static Object front(QueueProxy $this)
                {
                    return $this.self().front();
                }

                public static void clear(QueueProxy $this)
                {
                    $this.self().clear();
                }

                public static Iterator iterator(QueueProxy $this)
                {
                    return $this.self().iterator();
                }

                public static Queue clone(QueueProxy $this)
                {
                    return $this. new QueueProxy()     public class .anon._cls1 extends Queue
        implements QueueProxy
    {;
                }

                public static void $init$(QueueProxy queueproxy)
                {
                }
            }


        public Object apply(int n)
        {
            return class.apply(this, n);
        }

        public int length()
        {
            return class.length(this);
        }

        public boolean isEmpty()
        {
            return class.isEmpty(this);
        }

        public QueueProxy $plus$eq(Object elem)
        {
            return class..plus.eq(this, elem);
        }

        public QueueProxy $plus$plus$eq(TraversableOnce it)
        {
            return class..plus.plus.eq(this, it);
        }

        public void enqueue(Seq elems)
        {
            class.enqueue(this, elems);
        }

        public Object dequeue()
        {
            return class.dequeue(this);
        }

        public Object front()
        {
            return class.front(this);
        }

        public void clear()
        {
            class.clear(this);
        }

        public Iterator iterator()
        {
            return class.iterator(this);
        }

        public Queue clone()
        {
            return class.clone(this);
        }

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

        public Queue self()
        {
            return $outer.self().clone();
        }

        public volatile Object clone()
        {
            return clone();
        }

        public volatile MutableList clone()
        {
            return clone();
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return (Growable)$plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return (Growable)$plus$eq(elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return (Builder)$plus$eq(elem);
        }

        public volatile MutableList $plus$eq(Object elem)
        {
            return (MutableList)$plus$eq(elem);
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public volatile Object self()
        {
            return self();
        }

        private final QueueProxy $outer;

            public 
            {
                if(QueueProxy.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = QueueProxy.this;
                    super();
                    scala.Proxy.class.$init$(this);
                    class..init.(this);
                    return;
                }
            }
    }

}
