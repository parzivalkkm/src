// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.parallel.Combiner;
import scala.collection.script.Message;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractIterable, Set, SetLike, Builder, 
//            Buffer, Traversable, Iterable

public abstract class AbstractSet extends AbstractIterable
    implements scala.collection.mutable.Set
{

    public GenericCompanion companion()
    {
        return Set.class.companion(this);
    }

    public scala.collection.mutable.Set seq()
    {
        return Set.class.seq(this);
    }

    public Builder newBuilder()
    {
        return SetLike.class.newBuilder(this);
    }

    public Combiner parCombiner()
    {
        return SetLike.class.parCombiner(this);
    }

    public boolean add(Object elem)
    {
        return SetLike.class.add(this, elem);
    }

    public boolean remove(Object elem)
    {
        return SetLike.class.remove(this, elem);
    }

    public void update(Object elem, boolean included)
    {
        SetLike.class.update(this, elem, included);
    }

    public void retain(Function1 p)
    {
        SetLike.class.retain(this, p);
    }

    public void clear()
    {
        SetLike.class.clear(this);
    }

    public scala.collection.mutable.Set clone()
    {
        return SetLike.class.clone(this);
    }

    public scala.collection.mutable.Set result()
    {
        return SetLike.class.result(this);
    }

    public scala.collection.mutable.Set $plus(Object elem)
    {
        return SetLike.class.$plus(this, elem);
    }

    public scala.collection.mutable.Set $plus(Object elem1, Object elem2, Seq elems)
    {
        return SetLike.class.$plus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Set $plus$plus(GenTraversableOnce xs)
    {
        return SetLike.class.$plus$plus(this, xs);
    }

    public scala.collection.mutable.Set $minus(Object elem)
    {
        return SetLike.class.$minus(this, elem);
    }

    public scala.collection.mutable.Set $minus(Object elem1, Object elem2, Seq elems)
    {
        return SetLike.class.$minus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Set $minus$minus(GenTraversableOnce xs)
    {
        return SetLike.class.$minus$minus(this, xs);
    }

    public void $less$less(Message cmd)
    {
        SetLike.class.$less$less(this, cmd);
    }

    public Object scala$collection$mutable$Cloneable$$super$clone()
    {
        return super.clone();
    }

    public Shrinkable $minus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Shrinkable.class.$minus$eq(this, elem1, elem2, elems);
    }

    public Shrinkable $minus$minus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Shrinkable.class.$minus$minus$eq(this, xs);
    }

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

    public Object scala$collection$SetLike$$super$map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.map(this, f, bf);
    }

    public Seq toSeq()
    {
        return scala.collection.SetLike.class.toSeq(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.SetLike.class.toBuffer(this);
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.SetLike.class.map(this, f, bf);
    }

    public boolean isEmpty()
    {
        return scala.collection.SetLike.class.isEmpty(this);
    }

    public Set union(GenSet that)
    {
        return scala.collection.SetLike.class.union(this, that);
    }

    public Set diff(GenSet that)
    {
        return scala.collection.SetLike.class.diff(this, that);
    }

    public Iterator subsets(int len)
    {
        return scala.collection.SetLike.class.subsets(this, len);
    }

    public Iterator subsets()
    {
        return scala.collection.SetLike.class.subsets(this);
    }

    public String stringPrefix()
    {
        return scala.collection.SetLike.class.stringPrefix(this);
    }

    public String toString()
    {
        return scala.collection.SetLike.class.toString(this);
    }

    public GenSet empty()
    {
        return scala.collection.generic.GenericSetTemplate.class.empty(this);
    }

    public boolean apply(Object elem)
    {
        return scala.collection.GenSetLike.class.apply(this, elem);
    }

    public Object intersect(GenSet that)
    {
        return scala.collection.GenSetLike.class.intersect(this, that);
    }

    public Object $amp(GenSet that)
    {
        return scala.collection.GenSetLike.class.$amp(this, that);
    }

    public Object $bar(GenSet that)
    {
        return scala.collection.GenSetLike.class.$bar(this, that);
    }

    public Object $amp$tilde(GenSet that)
    {
        return scala.collection.GenSetLike.class.$amp$tilde(this, that);
    }

    public boolean subsetOf(GenSet that)
    {
        return scala.collection.GenSetLike.class.subsetOf(this, that);
    }

    public boolean equals(Object that)
    {
        return scala.collection.GenSetLike.class.equals(this, that);
    }

    public int hashCode()
    {
        return scala.collection.GenSetLike.class.hashCode(this);
    }

    public boolean apply$mcZD$sp(double v1)
    {
        return scala.Function1.class.apply$mcZD$sp(this, v1);
    }

    public double apply$mcDD$sp(double v1)
    {
        return scala.Function1.class.apply$mcDD$sp(this, v1);
    }

    public float apply$mcFD$sp(double v1)
    {
        return scala.Function1.class.apply$mcFD$sp(this, v1);
    }

    public int apply$mcID$sp(double v1)
    {
        return scala.Function1.class.apply$mcID$sp(this, v1);
    }

    public long apply$mcJD$sp(double v1)
    {
        return scala.Function1.class.apply$mcJD$sp(this, v1);
    }

    public void apply$mcVD$sp(double v1)
    {
        scala.Function1.class.apply$mcVD$sp(this, v1);
    }

    public boolean apply$mcZF$sp(float v1)
    {
        return scala.Function1.class.apply$mcZF$sp(this, v1);
    }

    public double apply$mcDF$sp(float v1)
    {
        return scala.Function1.class.apply$mcDF$sp(this, v1);
    }

    public float apply$mcFF$sp(float v1)
    {
        return scala.Function1.class.apply$mcFF$sp(this, v1);
    }

    public int apply$mcIF$sp(float v1)
    {
        return scala.Function1.class.apply$mcIF$sp(this, v1);
    }

    public long apply$mcJF$sp(float v1)
    {
        return scala.Function1.class.apply$mcJF$sp(this, v1);
    }

    public void apply$mcVF$sp(float v1)
    {
        scala.Function1.class.apply$mcVF$sp(this, v1);
    }

    public boolean apply$mcZI$sp(int v1)
    {
        return scala.Function1.class.apply$mcZI$sp(this, v1);
    }

    public double apply$mcDI$sp(int v1)
    {
        return scala.Function1.class.apply$mcDI$sp(this, v1);
    }

    public float apply$mcFI$sp(int v1)
    {
        return scala.Function1.class.apply$mcFI$sp(this, v1);
    }

    public int apply$mcII$sp(int v1)
    {
        return scala.Function1.class.apply$mcII$sp(this, v1);
    }

    public long apply$mcJI$sp(int v1)
    {
        return scala.Function1.class.apply$mcJI$sp(this, v1);
    }

    public void apply$mcVI$sp(int v1)
    {
        scala.Function1.class.apply$mcVI$sp(this, v1);
    }

    public boolean apply$mcZJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcZJ$sp(this, v1);
    }

    public double apply$mcDJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcDJ$sp(this, v1);
    }

    public float apply$mcFJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcFJ$sp(this, v1);
    }

    public int apply$mcIJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcIJ$sp(this, v1);
    }

    public long apply$mcJJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcJJ$sp(this, v1);
    }

    public void apply$mcVJ$sp(long v1)
    {
        scala.Function1.class.apply$mcVJ$sp(this, v1);
    }

    public Function1 compose(Function1 g)
    {
        return scala.Function1.class.compose(this, g);
    }

    public Function1 compose$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZD$sp(this, g);
    }

    public Function1 compose$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDD$sp(this, g);
    }

    public Function1 compose$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFD$sp(this, g);
    }

    public Function1 compose$mcID$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcID$sp(this, g);
    }

    public Function1 compose$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJD$sp(this, g);
    }

    public Function1 compose$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVD$sp(this, g);
    }

    public Function1 compose$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZF$sp(this, g);
    }

    public Function1 compose$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDF$sp(this, g);
    }

    public Function1 compose$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFF$sp(this, g);
    }

    public Function1 compose$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIF$sp(this, g);
    }

    public Function1 compose$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJF$sp(this, g);
    }

    public Function1 compose$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVF$sp(this, g);
    }

    public Function1 compose$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZI$sp(this, g);
    }

    public Function1 compose$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDI$sp(this, g);
    }

    public Function1 compose$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFI$sp(this, g);
    }

    public Function1 compose$mcII$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcII$sp(this, g);
    }

    public Function1 compose$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJI$sp(this, g);
    }

    public Function1 compose$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVI$sp(this, g);
    }

    public Function1 compose$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZJ$sp(this, g);
    }

    public Function1 compose$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDJ$sp(this, g);
    }

    public Function1 compose$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFJ$sp(this, g);
    }

    public Function1 compose$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIJ$sp(this, g);
    }

    public Function1 compose$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJJ$sp(this, g);
    }

    public Function1 compose$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVJ$sp(this, g);
    }

    public Function1 andThen(Function1 g)
    {
        return scala.Function1.class.andThen(this, g);
    }

    public Function1 andThen$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZD$sp(this, g);
    }

    public Function1 andThen$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDD$sp(this, g);
    }

    public Function1 andThen$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFD$sp(this, g);
    }

    public Function1 andThen$mcID$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcID$sp(this, g);
    }

    public Function1 andThen$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJD$sp(this, g);
    }

    public Function1 andThen$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVD$sp(this, g);
    }

    public Function1 andThen$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZF$sp(this, g);
    }

    public Function1 andThen$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDF$sp(this, g);
    }

    public Function1 andThen$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFF$sp(this, g);
    }

    public Function1 andThen$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIF$sp(this, g);
    }

    public Function1 andThen$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJF$sp(this, g);
    }

    public Function1 andThen$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVF$sp(this, g);
    }

    public Function1 andThen$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZI$sp(this, g);
    }

    public Function1 andThen$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDI$sp(this, g);
    }

    public Function1 andThen$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFI$sp(this, g);
    }

    public Function1 andThen$mcII$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcII$sp(this, g);
    }

    public Function1 andThen$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJI$sp(this, g);
    }

    public Function1 andThen$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVI$sp(this, g);
    }

    public Function1 andThen$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZJ$sp(this, g);
    }

    public Function1 andThen$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDJ$sp(this, g);
    }

    public Function1 andThen$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFJ$sp(this, g);
    }

    public Function1 andThen$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIJ$sp(this, g);
    }

    public Function1 andThen$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJJ$sp(this, g);
    }

    public Function1 andThen$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVJ$sp(this, g);
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToBoolean(apply(v1));
    }

    public volatile Set empty()
    {
        return (Set)empty();
    }

    public volatile Object diff(GenSet that)
    {
        return diff(that);
    }

    public volatile Object union(GenSet that)
    {
        return union(that);
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Object $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Set $plus$plus(GenTraversableOnce elems)
    {
        return $plus$plus(elems);
    }

    public volatile Set $plus(Object elem1, Object elem2, Seq elems)
    {
        return $plus(elem1, elem2, elems);
    }

    public volatile Object $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Set $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Object clone()
    {
        return clone();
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

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
    {
        return seq();
    }

    public volatile Set seq()
    {
        return seq();
    }

    public AbstractSet()
    {
        scala.Function1.class.$init$(this);
        scala.collection.GenSetLike.class.$init$(this);
        scala.collection.generic.GenericSetTemplate.class.$init$(this);
        scala.collection.GenSet.class.$init$(this);
        scala.collection.generic.Subtractable.class.$init$(this);
        scala.collection.SetLike.class.$init$(this);
        scala.collection.Set.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        Cloneable.class.$init$(this);
        SetLike.class.$init$(this);
        Set.class.$init$(this);
    }
}
