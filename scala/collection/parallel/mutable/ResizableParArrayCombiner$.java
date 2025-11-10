// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResizableParArrayCombiner.scala

package scala.collection.parallel.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.TaskSupport;

// Referenced classes of package scala.collection.parallel.mutable:
//            ExposedArrayBuffer, ResizableParArrayCombiner, LazyCombiner, ParArray

public final class ResizableParArrayCombiner$
{

    public ResizableParArrayCombiner apply(ArrayBuffer c)
    {
        return new ResizableParArrayCombiner(c) {

            public void sizeHint(int sz)
            {
                ResizableParArrayCombiner.class.sizeHint(this, sz);
            }

            public ResizableParArrayCombiner newLazyCombiner(ArrayBuffer c)
            {
                return ResizableParArrayCombiner.class.newLazyCombiner(this, c);
            }

            public ParArray allocateAndCopy()
            {
                return ResizableParArrayCombiner.class.allocateAndCopy(this);
            }

            public String toString()
            {
                return ResizableParArrayCombiner.class.toString(this);
            }

            public Growable lastbuff()
            {
                return lastbuff;
            }

            public void scala$collection$parallel$mutable$LazyCombiner$_setter_$lastbuff_$eq(Growable x$1)
            {
                lastbuff = x$1;
            }

            public LazyCombiner $plus$eq(Object elem)
            {
                return LazyCombiner.class.$plus$eq(this, elem);
            }

            public Object result()
            {
                return LazyCombiner.class.result(this);
            }

            public void clear()
            {
                LazyCombiner.class.clear(this);
            }

            public Combiner combine(Combiner other)
            {
                return LazyCombiner.class.combine(this, other);
            }

            public int size()
            {
                return LazyCombiner.class.size(this);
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

            public ArrayBuffer chain()
            {
                return chain;
            }

            public volatile Growable $plus$eq(Object elem)
            {
                return $plus$eq(elem);
            }

            public volatile Builder $plus$eq(Object elem)
            {
                return $plus$eq(elem);
            }

            public volatile Object allocateAndCopy()
            {
                return allocateAndCopy();
            }

            public volatile LazyCombiner newLazyCombiner(ArrayBuffer buffchain)
            {
                return newLazyCombiner(buffchain);
            }

            private final ArrayBuffer chain;
            private final Growable lastbuff;
            private volatile transient TaskSupport _combinerTaskSupport;

            public 
            {
                chain = c$1;
                super();
                scala.collection.generic.Growable.class.$init$(this);
                scala.collection.mutable.Builder.class.$init$(this);
                scala.collection.parallel.Combiner.class.$init$(this);
                LazyCombiner.class.$init$(this);
                ResizableParArrayCombiner.class.$init$(this);
            }
        }
;
    }

    public ResizableParArrayCombiner apply()
    {
        return apply((new ArrayBuffer()).$plus$eq(new ExposedArrayBuffer()));
    }

    private ResizableParArrayCombiner$()
    {
    }

    public static final ResizableParArrayCombiner$ MODULE$ = this;

    static 
    {
        new ResizableParArrayCombiner$();
    }
}
