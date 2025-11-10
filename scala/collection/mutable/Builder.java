// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Builder.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.runtime.RichInt$;

public interface Builder
    extends Growable
{

    public abstract Builder $plus$eq(Object obj);

    public abstract void clear();

    public abstract Object result();

    public abstract void sizeHint(int i);

    public abstract void sizeHint(TraversableLike traversablelike);

    public abstract void sizeHint(TraversableLike traversablelike, int i);

    public abstract void sizeHintBounded(int i, TraversableLike traversablelike);

    public abstract Builder mapResult(Function1 function1);

    // Unreferenced inner class scala/collection/mutable/Builder$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements Builder, Proxy
    {
            private class class
            {

                public static void sizeHint(Builder builder, int i)
                {
                }

                public static void sizeHint(Builder $this, TraversableLike coll)
                {
                    if(coll instanceof IndexedSeqLike)
                        $this.sizeHint(coll.size());
                }

                public static void sizeHint(Builder $this, TraversableLike coll, int delta)
                {
                    if(coll instanceof IndexedSeqLike)
                        $this.sizeHint(coll.size() + delta);
                }

                public static void sizeHintBounded(Builder $this, int size, TraversableLike boundingColl)
                {
                    if(boundingColl instanceof IndexedSeqLike)
                    {
                        Predef$ predef$ = Predef$.MODULE$;
                        $this.sizeHint(RichInt$.MODULE$.min$extension(size, boundingColl.size()));
                    }
                }

                public static Builder mapResult(Builder $this, Function1 f)
                {
                    return $this. new Builder(f)     public class .anon._cls1
        implements Builder, Proxy
    {;
                }

                public static void $init$(Builder builder)
                {
                }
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

        public void sizeHint(TraversableLike coll)
        {
            class.sizeHint(this, coll);
        }

        public void sizeHint(TraversableLike coll, int delta)
        {
            class.sizeHint(this, coll, delta);
        }

        public Builder mapResult(Function1 f)
        {
            return class.mapResult(this, f);
        }

        public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
        }

        public Builder self()
        {
            return self;
        }

        public .anon._cls1 $plus$eq(Object x)
        {
            self().$plus$eq(x);
            return this;
        }

        public void clear()
        {
            self().clear();
        }

        public .anon._cls1 $plus$plus$eq(TraversableOnce xs)
        {
            self().$plus$plus$eq(xs);
            return this;
        }

        public void sizeHint(int size)
        {
            self().sizeHint(size);
        }

        public void sizeHintBounded(int size, TraversableLike boundColl)
        {
            self().sizeHintBounded(size, boundColl);
        }

        public Object result()
        {
            return f$1.apply(self().result());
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

        public volatile Object self()
        {
            return self();
        }

        private final Builder self;
        private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
                scala.collection.generic.Growable.class.$init$(this);
                class..init.(this);
                scala.Proxy.class.$init$(this);
                self = Builder.this;
            }
    }

}
