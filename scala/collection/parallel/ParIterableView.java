// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterableView.scala

package scala.collection.parallel;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.Growable;
import scala.collection.mutable.Builder;
import scala.runtime.Nothing$;

// Referenced classes of package scala.collection.parallel:
//            ParIterableViewLike, Combiner, TaskSupport, ParIterableView$

public interface ParIterableView
    extends ParIterableViewLike
{
    public static abstract class NoCombiner
        implements Combiner
    {

        public TaskSupport _combinerTaskSupport()
        {
            return _combinerTaskSupport;
        }

        public void _combinerTaskSupport_$eq(TaskSupport x$1)
        {
            _combinerTaskSupport = x$1;
        }

        public TaskSupport combinerTaskSupport()
        {
            return Combiner.class.combinerTaskSupport(this);
        }

        public void combinerTaskSupport_$eq(TaskSupport cts)
        {
            Combiner.class.combinerTaskSupport_$eq(this, cts);
        }

        public boolean canBeShared()
        {
            return Combiner.class.canBeShared(this);
        }

        public Object resultWithTaskSupport()
        {
            return Combiner.class.resultWithTaskSupport(this);
        }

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

        public NoCombiner $plus$eq(Object elem)
        {
            return this;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.empty();
        }

        public Nothing$ result()
        {
            throw new UnsupportedOperationException("ParIterableView.Combiner.result");
        }

        public Nothing$ size()
        {
            throw new UnsupportedOperationException("ParIterableView.Combiner.size");
        }

        public void clear()
        {
        }

        public Nothing$ combine(Combiner other)
        {
            throw new UnsupportedOperationException("ParIterableView.Combiner.result");
        }

        public volatile Combiner combine(Combiner other)
        {
            throw combine(other);
        }

        public volatile int size()
        {
            throw size();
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

        private volatile transient TaskSupport _combinerTaskSupport;

        public NoCombiner()
        {
            scala.collection.generic.Growable.class.$init$(this);
            scala.collection.mutable.Builder.class.$init$(this);
            Combiner.class.$init$(this);
        }
    }


    // Unreferenced inner class scala/collection/parallel/ParIterableView$$anon$3

/* anonymous class */
    public static class .anon._cls3
        implements CanCombineFrom
    {

        public NoCombiner apply(ParIterableView from)
        {
            return new NoCombiner() {

            }
;
        }

        public NoCombiner apply()
        {
            return new NoCombiner() {

            }
;
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Combiner apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((ParIterableView)from);
        }

        public volatile Combiner apply(Object from)
        {
            return apply((ParIterableView)from);
        }

    }

}
