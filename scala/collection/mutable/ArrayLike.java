// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayLike.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            IndexedSeqOptimized, WrappedArray$, Buffer

public interface ArrayLike
    extends IndexedSeqOptimized
{

    public abstract IndexedSeq deep();

    // Unreferenced inner class scala/collection/mutable/ArrayLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractSeq
        implements IndexedSeq
    {

        public GenericCompanion companion()
        {
            return scala.collection.IndexedSeq.class.companion(this);
        }

        public IndexedSeq seq()
        {
            return scala.collection.IndexedSeq.class.seq(this);
        }

        public int hashCode()
        {
            return scala.collection.IndexedSeqLike.class.hashCode(this);
        }

        public IndexedSeq thisCollection()
        {
            return scala.collection.IndexedSeqLike.class.thisCollection(this);
        }

        public IndexedSeq toCollection(Object repr)
        {
            return scala.collection.IndexedSeqLike.class.toCollection(this, repr);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int length()
        {
            return $outer.length();
        }

        public Object apply(int idx)
        {
            Object obj = $outer.apply(idx);
            Object obj1;
            if((obj instanceof Object) && obj.getClass().isArray())
                obj1 = WrappedArray$.MODULE$.make(obj).deep();
            else
                obj1 = obj;
            return obj1;
        }

        public String stringPrefix()
        {
            return "Array";
        }

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile boolean isDefinedAt(Object x)
        {
            return isDefinedAt(BoxesRunTime.unboxToInt(x));
        }

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile IterableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile TraversableView view()
        {
            return view();
        }

        public volatile IterableView view()
        {
            return view();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Traversable thisCollection()
        {
            return thisCollection();
        }

        public volatile Iterable thisCollection()
        {
            return thisCollection();
        }

        public volatile Seq thisCollection()
        {
            return thisCollection();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public volatile Iterable seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final ArrayLike $outer;

            public 
            {
                if(ArrayLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ArrayLike.this;
                    super();
                    scala.collection.IndexedSeqLike.class.$init$(this);
                    scala.collection.IndexedSeq.class.$init$(this);
                    return;
                }
            }
    }

}
