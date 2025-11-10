// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeq.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.AbstractSeq;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSeqLike;
import scala.collection.GenTraversable;
import scala.collection.IndexedSeqLike;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.ResizableArray;
import scala.collection.parallel.Combiner;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Seq, Traversable, Iterable, IndexedSeq$

public interface IndexedSeq
    extends scala.collection.immutable.Seq, scala.collection.IndexedSeq
{
    public static class Impl extends AbstractSeq
        implements IndexedSeq, Serializable
    {
        private class class
        {

            public static GenericCompanion companion(IndexedSeq $this)
            {
                return IndexedSeq$.MODULE$;
            }

            public static IndexedSeq toIndexedSeq(IndexedSeq $this)
            {
                return $this;
            }

            public static IndexedSeq seq(IndexedSeq $this)
            {
                return $this;
            }

            public static void $init$(IndexedSeq indexedseq)
            {
            }
        }


        public GenericCompanion companion()
        {
            return class.companion(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return class.toIndexedSeq(this);
        }

        public IndexedSeq seq()
        {
            return class.seq(this);
        }

        public int hashCode()
        {
            return scala.collection.IndexedSeqLike.class.hashCode(this);
        }

        public scala.collection.IndexedSeq thisCollection()
        {
            return scala.collection.IndexedSeqLike.class.thisCollection(this);
        }

        public scala.collection.IndexedSeq toCollection(Object repr)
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

        public scala.collection.immutable.Seq toSeq()
        {
            return Seq.class.toSeq(this);
        }

        public Combiner parCombiner()
        {
            return Seq.class.parCombiner(this);
        }

        public int length()
        {
            return buf.length();
        }

        public Object apply(int idx)
        {
            return buf.apply(idx);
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

        public volatile Seq toSeq()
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

        public volatile scala.collection.immutable.Traversable seq()
        {
            return seq();
        }

        public volatile scala.collection.immutable.Iterable seq()
        {
            return seq();
        }

        public volatile scala.collection.immutable.Seq seq()
        {
            return seq();
        }

        public volatile scala.collection.IndexedSeq seq()
        {
            return seq();
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final ArrayBuffer buf;

        public Impl(ArrayBuffer buf)
        {
            this.buf = buf;
            super();
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            Seq.class.$init$(this);
            scala.collection.IndexedSeqLike.class.$init$(this);
            scala.collection.class..init.(this);
            class..init.(this);
        }
    }


    public abstract GenericCompanion companion();

    public abstract IndexedSeq toIndexedSeq();

    public abstract IndexedSeq seq();
}
