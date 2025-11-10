// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrowingBuilder.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.Growable;

// Referenced classes of package scala.collection.mutable:
//            Builder

public class GrowingBuilder
    implements Builder
{

    public void sizeHint(int size)
    {
        Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public Growable elems()
    {
        return elems;
    }

    public void elems_$eq(Growable x$1)
    {
        elems = x$1;
    }

    public GrowingBuilder $plus$eq(Object x)
    {
        elems().$plus$eq(x);
        return this;
    }

    public void clear()
    {
        elems_$eq(empty);
    }

    public Growable result()
    {
        return elems();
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

    public GrowingBuilder(Growable empty)
    {
        this.empty = empty;
        super();
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        elems = empty;
    }

    private final Growable empty;
    private Growable elems;
}
