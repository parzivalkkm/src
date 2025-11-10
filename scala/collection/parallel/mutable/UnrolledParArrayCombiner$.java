// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnrolledParArrayCombiner.scala

package scala.collection.parallel.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.TaskSupport;

// Referenced classes of package scala.collection.parallel.mutable:
//            UnrolledParArrayCombiner, DoublingUnrolledBuffer, ParArray

public final class UnrolledParArrayCombiner$
{

    public UnrolledParArrayCombiner apply()
    {
        return new UnrolledParArrayCombiner() {

            public DoublingUnrolledBuffer buff()
            {
                return buff;
            }

            public void scala$collection$parallel$mutable$UnrolledParArrayCombiner$_setter_$buff_$eq(DoublingUnrolledBuffer x$1)
            {
                buff = x$1;
            }

            public UnrolledParArrayCombiner $plus$eq(Object elem)
            {
                return UnrolledParArrayCombiner.class.$plus$eq(this, elem);
            }

            public ParArray result()
            {
                return UnrolledParArrayCombiner.class.result(this);
            }

            public void clear()
            {
                UnrolledParArrayCombiner.class.clear(this);
            }

            public void sizeHint(int sz)
            {
                UnrolledParArrayCombiner.class.sizeHint(this, sz);
            }

            public Combiner combine(Combiner other)
            {
                return UnrolledParArrayCombiner.class.combine(this, other);
            }

            public int size()
            {
                return UnrolledParArrayCombiner.class.size(this);
            }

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
                return scala.collection.parallel.Combiner.class.combinerTaskSupport(this);
            }

            public void combinerTaskSupport_$eq(TaskSupport cts)
            {
                scala.collection.parallel.Combiner.class.combinerTaskSupport_$eq(this, cts);
            }

            public boolean canBeShared()
            {
                return scala.collection.parallel.Combiner.class.canBeShared(this);
            }

            public Object resultWithTaskSupport()
            {
                return scala.collection.parallel.Combiner.class.resultWithTaskSupport(this);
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

            public volatile Object result()
            {
                return result();
            }

            public volatile Growable $plus$eq(Object elem)
            {
                return $plus$eq(elem);
            }

            public volatile Builder $plus$eq(Object elem)
            {
                return $plus$eq(elem);
            }

            private final DoublingUnrolledBuffer buff;
            private volatile transient TaskSupport _combinerTaskSupport;

            public 
            {
                scala.collection.generic.Growable.class.$init$(this);
                scala.collection.mutable.Builder.class.$init$(this);
                scala.collection.parallel.Combiner.class.$init$(this);
                UnrolledParArrayCombiner.class.$init$(this);
            }
        }
;
    }

    private UnrolledParArrayCombiner$()
    {
    }

    public static final UnrolledParArrayCombiner$ MODULE$ = this;

    static 
    {
        new UnrolledParArrayCombiner$();
    }
}
