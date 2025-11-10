// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableView.scala

package scala.collection;

import scala.Function1;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.Growable;
import scala.collection.mutable.Builder;
import scala.runtime.Nothing$;

// Referenced classes of package scala.collection:
//            TraversableViewLike, GenTraversableView, Iterator$, TraversableLike, 
//            Seq, TraversableOnce, Iterator, TraversableView$

public interface TraversableView
    extends TraversableViewLike, GenTraversableView
{
    public static class NoBuilder
        implements Builder
    {

        public void sizeHint(int size)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, size);
        }

        public void sizeHint(TraversableLike coll)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, coll);
        }

        public void sizeHint(TraversableLike coll, int delta)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, coll, delta);
        }

        public void sizeHintBounded(int size, TraversableLike boundingColl)
        {
            scala.collection.mutable.Builder.class.sizeHintBounded(this, size, boundingColl);
        }

        public Builder mapResult(Function1 f)
        {
            return scala.collection.mutable.Builder.class.mapResult(this, f);
        }

        public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
        }

        public Growable $plus$plus$eq(TraversableOnce xs)
        {
            return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
        }

        public NoBuilder $plus$eq(Object elem)
        {
            return this;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.empty();
        }

        public Nothing$ result()
        {
            throw new UnsupportedOperationException("TraversableView.Builder.result");
        }

        public void clear()
        {
        }

        public volatile Object result()
        {
            throw result();
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public NoBuilder()
        {
            scala.collection.generic.Growable.class.$init$(this);
            scala.collection.mutable.Builder.class.$init$(this);
        }
    }


    // Unreferenced inner class scala/collection/TraversableView$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements CanBuildFrom
    {

        public NoBuilder apply(TraversableView from)
        {
            return new NoBuilder();
        }

        public NoBuilder apply()
        {
            return new NoBuilder();
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((TraversableView)from);
        }

    }

}
