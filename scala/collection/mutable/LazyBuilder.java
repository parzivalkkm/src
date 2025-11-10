// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyBuilder.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.immutable.List$;

// Referenced classes of package scala.collection.mutable:
//            Builder, ListBuffer

public abstract class LazyBuilder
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

    public ListBuffer parts()
    {
        return parts;
    }

    public void parts_$eq(ListBuffer x$1)
    {
        parts = x$1;
    }

    public LazyBuilder $plus$eq(Object x)
    {
        parts().$plus$eq(List$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            x
        })))));
        return this;
    }

    public LazyBuilder $plus$plus$eq(TraversableOnce xs)
    {
        parts().$plus$eq(xs);
        return this;
    }

    public abstract Object result();

    public void clear()
    {
        parts().clear();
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

    public LazyBuilder()
    {
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        parts = new ListBuffer();
    }

    private ListBuffer parts;
}
