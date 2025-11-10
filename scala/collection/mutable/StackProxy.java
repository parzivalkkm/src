// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackProxy.scala

package scala.collection.mutable;

import scala.Proxy;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            Stack

public interface StackProxy
    extends Proxy
{

    public abstract Stack self();

    public abstract Object apply(int i);

    public abstract int length();

    public abstract boolean isEmpty();

    public abstract StackProxy $plus$eq(Object obj);

    public abstract StackProxy pushAll(TraversableOnce traversableonce);

    public abstract StackProxy push(Object obj, Object obj1, Seq seq);

    public abstract StackProxy push(Object obj);

    public abstract Object top();

    public abstract Object pop();

    public abstract void clear();

    public abstract Iterator iterator();

    public abstract List toList();

    public abstract Stack clone();

    // Unreferenced inner class scala/collection/mutable/StackProxy$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Stack
        implements StackProxy
    {
            private class class
            {

                public static Object apply(StackProxy $this, int n)
                {
                    return $this.self().apply(n);
                }

                public static int length(StackProxy $this)
                {
                    return $this.self().length();
                }

                public static boolean isEmpty(StackProxy $this)
                {
                    return $this.self().isEmpty();
                }

                public static StackProxy $plus$eq(StackProxy $this, Object elem)
                {
                    $this.self().push(elem);
                    return $this;
                }

                public static StackProxy pushAll(StackProxy $this, TraversableOnce xs)
                {
                    $this.self().pushAll(xs);
                    return $this;
                }

                public static StackProxy push(StackProxy $this, Object elem1, Object elem2, Seq elems)
                {
                    $this.self().push(elem1).push(elem2).pushAll(elems);
                    return $this;
                }

                public static StackProxy push(StackProxy $this, Object elem)
                {
                    $this.self().push(elem);
                    return $this;
                }

                public static Object top(StackProxy $this)
                {
                    return $this.self().top();
                }

                public static Object pop(StackProxy $this)
                {
                    return $this.self().pop();
                }

                public static void clear(StackProxy $this)
                {
                    $this.self().clear();
                }

                public static Iterator iterator(StackProxy $this)
                {
                    return $this.self().iterator();
                }

                public static List toList(StackProxy $this)
                {
                    return $this.self().toList();
                }

                public static Stack clone(StackProxy $this)
                {
                    return $this. new StackProxy()     public class .anon._cls1 extends Stack
        implements StackProxy
    {;
                }

                public static void $init$(StackProxy stackproxy)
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

        public StackProxy $plus$eq(Object elem)
        {
            return class..plus.eq(this, elem);
        }

        public StackProxy pushAll(TraversableOnce xs)
        {
            return class.pushAll(this, xs);
        }

        public StackProxy push(Object elem1, Object elem2, Seq elems)
        {
            return class.push(this, elem1, elem2, elems);
        }

        public StackProxy push(Object elem)
        {
            return class.push(this, elem);
        }

        public Object top()
        {
            return class.top(this);
        }

        public Object pop()
        {
            return class.pop(this);
        }

        public void clear()
        {
            class.clear(this);
        }

        public Iterator iterator()
        {
            return class.iterator(this);
        }

        public List toList()
        {
            return class.toList(this);
        }

        public Stack clone()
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

        public Stack self()
        {
            return $outer.self().clone();
        }

        public volatile Object clone()
        {
            return clone();
        }

        public volatile Stack push(Object elem)
        {
            return (Stack)push(elem);
        }

        public volatile Stack push(Object elem1, Object elem2, Seq elems)
        {
            return (Stack)push(elem1, elem2, elems);
        }

        public volatile Stack pushAll(TraversableOnce xs)
        {
            return (Stack)pushAll(xs);
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public volatile Object self()
        {
            return self();
        }

        private final StackProxy $outer;

            public 
            {
                if(StackProxy.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = StackProxy.this;
                    super();
                    scala.Proxy.class.$init$(this);
                    class..init.(this);
                    return;
                }
            }
    }

}
