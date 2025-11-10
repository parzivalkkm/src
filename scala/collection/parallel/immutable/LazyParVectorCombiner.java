// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParVector.scala

package scala.collection.parallel.immutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.immutable.VectorBuilder;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.TaskSupport;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParVector

public class LazyParVectorCombiner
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

    public int sz()
    {
        return sz;
    }

    public void sz_$eq(int x$1)
    {
        sz = x$1;
    }

    public ArrayBuffer vectors()
    {
        return vectors;
    }

    public int size()
    {
        return sz();
    }

    public LazyParVectorCombiner $plus$eq(Object elem)
    {
        ((VectorBuilder)vectors().last()).$plus$eq(elem);
        sz_$eq(sz() + 1);
        return this;
    }

    public void clear()
    {
        vectors().clear();
        vectors().$plus$eq(new VectorBuilder());
        sz_$eq(0);
    }

    public ParVector result()
    {
        VectorBuilder rvb = new VectorBuilder();
        vectors().foreach(new Serializable(rvb) {

            public final VectorBuilder apply(VectorBuilder vb)
            {
                return rvb$1.$plus$plus$eq(vb.result());
            }

            public final volatile Object apply(Object v1)
            {
                return apply((VectorBuilder)v1);
            }

            public static final long serialVersionUID = 0L;
            private final VectorBuilder rvb$1;

            public 
            {
                this.rvb$1 = rvb$1;
                super();
            }
        }
);
        return new ParVector(rvb.result());
    }

    public LazyParVectorCombiner combine(Combiner other)
    {
        if(other != this) goto _L2; else goto _L1
_L1:
        this;
          goto _L3
_L2:
        LazyParVectorCombiner that = (LazyParVectorCombiner)other;
        sz_$eq(sz() + that.sz());
        vectors().$plus$plus$eq(that.vectors());
        this;
_L3:
        return;
    }

    public volatile Combiner combine(Combiner other)
    {
        return combine(other);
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

    public LazyParVectorCombiner()
    {
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.mutable.Builder.class.$init$(this);
        scala.collection.parallel.Combiner.class.$init$(this);
        sz = 0;
    }

    private int sz;
    private final ArrayBuffer vectors = (new ArrayBuffer()).$plus$eq(new VectorBuilder());
    private volatile transient TaskSupport _combinerTaskSupport;
}
