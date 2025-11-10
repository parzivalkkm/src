// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.MatchError;
import scala.Option;
import scala.Option$;
import scala.PartialFunction;
import scala.Predef;
import scala.Serializable;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.CustomParallelizable;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Map;
import scala.collection.MapLike;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.mutable.ParTrieMap;
import scala.math.Equiv;
import scala.math.Equiv$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.package$;
import scala.reflect.ClassTag;
import scala.runtime.ScalaRunTime$;
import scala.util.hashing.Hashing;
import scala.util.hashing.Hashing$;

// Referenced classes of package scala.collection.concurrent:
//            Map, TrieMap$, TrieMapSerializationEnd$, INode$, 
//            INode, RDCSS_Descriptor, MainNode, INodeBase, 
//            Gen, TrieMapIterator, TrieMapIterator$

public final class TrieMap
    implements scala.collection.concurrent.Map, CustomParallelizable, Serializable
{
    public static class MangledHashing
        implements Hashing
    {

        public int hash(Object k)
        {
            return scala.util.hashing.package$.MODULE$.byteswap32(ScalaRunTime$.MODULE$.hash(k));
        }

        public MangledHashing()
        {
        }
    }


    public static CanBuildFrom canBuildFrom()
    {
        return TrieMap$.MODULE$.canBuildFrom();
    }

    public static AtomicReferenceFieldUpdater inodeupdater()
    {
        return TrieMap$.MODULE$.inodeupdater();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public scala.collection.mutable.Map withDefault(Function1 d)
    {
        return scala.collection.mutable.Map.class.withDefault(this, d);
    }

    public scala.collection.mutable.Map withDefaultValue(Object d)
    {
        return scala.collection.mutable.Map.class.withDefaultValue(this, d);
    }

    public Builder newBuilder()
    {
        return scala.collection.mutable.MapLike.class.newBuilder(this);
    }

    public scala.collection.mutable.Map updated(Object key, Object value)
    {
        return scala.collection.mutable.MapLike.class.updated(this, key, value);
    }

    public scala.collection.mutable.Map $plus(Tuple2 kv)
    {
        return scala.collection.mutable.MapLike.class.$plus(this, kv);
    }

    public scala.collection.mutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return scala.collection.mutable.MapLike.class.$plus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Map $plus$plus(GenTraversableOnce xs)
    {
        return scala.collection.mutable.MapLike.class.$plus$plus(this, xs);
    }

    public scala.collection.mutable.Map $minus(Object key)
    {
        return scala.collection.mutable.MapLike.class.$minus(this, key);
    }

    public Object getOrElseUpdate(Object key, Function0 op)
    {
        return scala.collection.mutable.MapLike.class.getOrElseUpdate(this, key, op);
    }

    public scala.collection.mutable.MapLike transform(Function2 f)
    {
        return scala.collection.mutable.MapLike.class.transform(this, f);
    }

    public scala.collection.mutable.MapLike retain(Function2 p)
    {
        return scala.collection.mutable.MapLike.class.retain(this, p);
    }

    public scala.collection.mutable.Map clone()
    {
        return scala.collection.mutable.MapLike.class.clone(this);
    }

    public scala.collection.mutable.Map result()
    {
        return scala.collection.mutable.MapLike.class.result(this);
    }

    public scala.collection.mutable.Map $minus(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.mutable.MapLike.class.$minus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Map $minus$minus(GenTraversableOnce xs)
    {
        return scala.collection.mutable.MapLike.class.$minus$minus(this, xs);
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

    public boolean isEmpty()
    {
        return scala.collection.MapLike.class.isEmpty(this);
    }

    public Object getOrElse(Object key, Function0 default)
    {
        return scala.collection.MapLike.class.getOrElse(this, key, default);
    }

    public boolean contains(Object key)
    {
        return scala.collection.MapLike.class.contains(this, key);
    }

    public boolean isDefinedAt(Object key)
    {
        return scala.collection.MapLike.class.isDefinedAt(this, key);
    }

    public Set keySet()
    {
        return scala.collection.MapLike.class.keySet(this);
    }

    public Iterator keysIterator()
    {
        return scala.collection.MapLike.class.keysIterator(this);
    }

    public Iterable keys()
    {
        return scala.collection.MapLike.class.keys(this);
    }

    public Iterable values()
    {
        return scala.collection.MapLike.class.values(this);
    }

    public Iterator valuesIterator()
    {
        return scala.collection.MapLike.class.valuesIterator(this);
    }

    public Object _mthdefault(Object key)
    {
        return scala.collection.MapLike.class._mthdefault(this, key);
    }

    public Map filterKeys(Function1 p)
    {
        return scala.collection.MapLike.class.filterKeys(this, p);
    }

    public Map mapValues(Function1 f)
    {
        return scala.collection.MapLike.class.mapValues(this, f);
    }

    public Map filterNot(Function1 p)
    {
        return scala.collection.MapLike.class.filterNot(this, p);
    }

    public Seq toSeq()
    {
        return scala.collection.MapLike.class.toSeq(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.MapLike.class.toBuffer(this);
    }

    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
    {
        return scala.collection.MapLike.class.addString(this, b, start, sep, end);
    }

    public String toString()
    {
        return scala.collection.MapLike.class.toString(this);
    }

    public PartialFunction orElse(PartialFunction that)
    {
        return scala.PartialFunction.class.orElse(this, that);
    }

    public PartialFunction andThen(Function1 k)
    {
        return scala.PartialFunction.class.andThen(this, k);
    }

    public Function1 lift()
    {
        return scala.PartialFunction.class.lift(this);
    }

    public Object applyOrElse(Object x, Function1 default)
    {
        return scala.PartialFunction.class.applyOrElse(this, x, default);
    }

    public Function1 runWith(Function1 action)
    {
        return scala.PartialFunction.class.runWith(this, action);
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

    public int hashCode()
    {
        return scala.collection.GenMapLike.class.hashCode(this);
    }

    public boolean equals(Object that)
    {
        return scala.collection.GenMapLike.class.equals(this, that);
    }

    public GenericCompanion companion()
    {
        return scala.collection.mutable.Iterable.class.companion(this);
    }

    public Iterable thisCollection()
    {
        return scala.collection.IterableLike.class.thisCollection(this);
    }

    public Iterable toCollection(Object repr)
    {
        return scala.collection.IterableLike.class.toCollection(this, repr);
    }

    public void foreach(Function1 f)
    {
        scala.collection.IterableLike.class.foreach(this, f);
    }

    public boolean forall(Function1 p)
    {
        return scala.collection.IterableLike.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return scala.collection.IterableLike.class.exists(this, p);
    }

    public Option find(Function1 p)
    {
        return scala.collection.IterableLike.class.find(this, p);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.IterableLike.class.foldRight(this, z, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.IterableLike.class.reduceRight(this, op);
    }

    public Iterable toIterable()
    {
        return scala.collection.IterableLike.class.toIterable(this);
    }

    public Iterator toIterator()
    {
        return scala.collection.IterableLike.class.toIterator(this);
    }

    public Object head()
    {
        return scala.collection.IterableLike.class.head(this);
    }

    public Object slice(int from, int until)
    {
        return scala.collection.IterableLike.class.slice(this, from, until);
    }

    public Object take(int n)
    {
        return scala.collection.IterableLike.class.take(this, n);
    }

    public Object drop(int n)
    {
        return scala.collection.IterableLike.class.drop(this, n);
    }

    public Object takeWhile(Function1 p)
    {
        return scala.collection.IterableLike.class.takeWhile(this, p);
    }

    public Iterator grouped(int size)
    {
        return scala.collection.IterableLike.class.grouped(this, size);
    }

    public Iterator sliding(int size)
    {
        return scala.collection.IterableLike.class.sliding(this, size);
    }

    public Iterator sliding(int size, int step)
    {
        return scala.collection.IterableLike.class.sliding(this, size, step);
    }

    public Object takeRight(int n)
    {
        return scala.collection.IterableLike.class.takeRight(this, n);
    }

    public Object dropRight(int n)
    {
        return scala.collection.IterableLike.class.dropRight(this, n);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.IterableLike.class.copyToArray(this, xs, start, len);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zip(this, that, bf);
    }

    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zipWithIndex(this, bf);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
    }

    public Stream toStream()
    {
        return scala.collection.IterableLike.class.toStream(this);
    }

    public boolean canEqual(Object that)
    {
        return scala.collection.IterableLike.class.canEqual(this, that);
    }

    public IterableView view()
    {
        return scala.collection.IterableLike.class.view(this);
    }

    public IterableView view(int from, int until)
    {
        return scala.collection.IterableLike.class.view(this, from, until);
    }

    public Builder genericBuilder()
    {
        return scala.collection.generic.GenericTraversableTemplate.class.genericBuilder(this);
    }

    public Tuple2 unzip(Function1 asPair)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
    }

    public Tuple3 unzip3(Function1 asTriple)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
    }

    public GenTraversable flatten(Function1 asTraversable)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
    }

    public GenTraversable transpose(Function1 asTraversable)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
    }

    public Object repr()
    {
        return scala.collection.TraversableLike.class.repr(this);
    }

    public final boolean isTraversableAgain()
    {
        return scala.collection.TraversableLike.class.isTraversableAgain(this);
    }

    public boolean hasDefiniteSize()
    {
        return scala.collection.TraversableLike.class.hasDefiniteSize(this);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
    }

    public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
    }

    public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.map(this, f, bf);
    }

    public Object flatMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.flatMap(this, f, bf);
    }

    public Object filter(Function1 p)
    {
        return scala.collection.TraversableLike.class.filter(this, p);
    }

    public Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.collect(this, pf, bf);
    }

    public Tuple2 partition(Function1 p)
    {
        return scala.collection.TraversableLike.class.partition(this, p);
    }

    public scala.collection.immutable.Map groupBy(Function1 f)
    {
        return scala.collection.TraversableLike.class.groupBy(this, f);
    }

    public Object scan(Object z, Function2 op, CanBuildFrom cbf)
    {
        return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
    }

    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
    }

    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
    }

    public Option headOption()
    {
        return scala.collection.TraversableLike.class.headOption(this);
    }

    public Object tail()
    {
        return scala.collection.TraversableLike.class.tail(this);
    }

    public Object last()
    {
        return scala.collection.TraversableLike.class.last(this);
    }

    public Option lastOption()
    {
        return scala.collection.TraversableLike.class.lastOption(this);
    }

    public Object init()
    {
        return scala.collection.TraversableLike.class.init(this);
    }

    public Object sliceWithKnownDelta(int from, int until, int delta)
    {
        return scala.collection.TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
    }

    public Object sliceWithKnownBound(int from, int until)
    {
        return scala.collection.TraversableLike.class.sliceWithKnownBound(this, from, until);
    }

    public Object dropWhile(Function1 p)
    {
        return scala.collection.TraversableLike.class.dropWhile(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        return scala.collection.TraversableLike.class.span(this, p);
    }

    public Tuple2 splitAt(int n)
    {
        return scala.collection.TraversableLike.class.splitAt(this, n);
    }

    public Iterator tails()
    {
        return scala.collection.TraversableLike.class.tails(this);
    }

    public Iterator inits()
    {
        return scala.collection.TraversableLike.class.inits(this);
    }

    public Traversable toTraversable()
    {
        return scala.collection.TraversableLike.class.toTraversable(this);
    }

    public Object to(CanBuildFrom cbf)
    {
        return scala.collection.TraversableLike.class.to(this, cbf);
    }

    public FilterMonadic withFilter(Function1 p)
    {
        return scala.collection.TraversableLike.class.withFilter(this, p);
    }

    public List reversed()
    {
        return scala.collection.TraversableOnce.class.reversed(this);
    }

    public boolean nonEmpty()
    {
        return scala.collection.TraversableOnce.class.nonEmpty(this);
    }

    public int count(Function1 p)
    {
        return scala.collection.TraversableOnce.class.count(this, p);
    }

    public Option collectFirst(PartialFunction pf)
    {
        return scala.collection.TraversableOnce.class.collectFirst(this, pf);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.$div$colon(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.$colon$bslash(this, z, op);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.foldLeft(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceLeft(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
    }

    public Object reduce(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduce(this, op);
    }

    public Option reduceOption(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceOption(this, op);
    }

    public Object fold(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.fold(this, z, op);
    }

    public Object aggregate(Object z, Function2 seqop, Function2 combop)
    {
        return scala.collection.TraversableOnce.class.aggregate(this, z, seqop, combop);
    }

    public Object sum(Numeric num)
    {
        return scala.collection.TraversableOnce.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return scala.collection.TraversableOnce.class.product(this, num);
    }

    public Object min(Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.min(this, cmp);
    }

    public Object max(Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.max(this, cmp);
    }

    public Object maxBy(Function1 f, Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.maxBy(this, f, cmp);
    }

    public Object minBy(Function1 f, Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.minBy(this, f, cmp);
    }

    public void copyToBuffer(Buffer dest)
    {
        scala.collection.TraversableOnce.class.copyToBuffer(this, dest);
    }

    public void copyToArray(Object xs, int start)
    {
        scala.collection.TraversableOnce.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs)
    {
        scala.collection.TraversableOnce.class.copyToArray(this, xs);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
    }

    public List toList()
    {
        return scala.collection.TraversableOnce.class.toList(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return scala.collection.TraversableOnce.class.toIndexedSeq(this);
    }

    public scala.collection.immutable.Set toSet()
    {
        return scala.collection.TraversableOnce.class.toSet(this);
    }

    public Vector toVector()
    {
        return scala.collection.TraversableOnce.class.toVector(this);
    }

    public scala.collection.immutable.Map toMap(scala.Predef..less.colon.less ev)
    {
        return scala.collection.TraversableOnce.class.toMap(this, ev);
    }

    public String mkString(String start, String sep, String end)
    {
        return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return scala.collection.TraversableOnce.class.mkString(this, sep);
    }

    public String mkString()
    {
        return scala.collection.TraversableOnce.class.mkString(this);
    }

    public StringBuilder addString(StringBuilder b, String sep)
    {
        return scala.collection.TraversableOnce.class.addString(this, b, sep);
    }

    public StringBuilder addString(StringBuilder b)
    {
        return scala.collection.TraversableOnce.class.addString(this, b);
    }

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public Object $div$colon$bslash(Object z, Function2 op)
    {
        return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
    }

    private Hashing hashingobj()
    {
        return hashingobj;
    }

    private void hashingobj_$eq(Hashing x$1)
    {
        hashingobj = x$1;
    }

    private Equiv equalityobj()
    {
        return equalityobj;
    }

    private void equalityobj_$eq(Equiv x$1)
    {
        equalityobj = x$1;
    }

    private AtomicReferenceFieldUpdater rootupdater()
    {
        return rootupdater;
    }

    private void rootupdater_$eq(AtomicReferenceFieldUpdater x$1)
    {
        rootupdater = x$1;
    }

    public Hashing hashing()
    {
        return hashingobj();
    }

    public Equiv equality()
    {
        return equalityobj();
    }

    public Object root()
    {
        return root;
    }

    public void root_$eq(Object x$1)
    {
        root = x$1;
    }

    private void writeObject(ObjectOutputStream out)
    {
        out.writeObject(hashf);
        out.writeObject(ef);
        for(Iterator it = iterator(); it.hasNext();)
        {
            Tuple2 tuple2_1 = (Tuple2)it.next();
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                Object k = tuple2._1();
                Object v = tuple2._2();
                out.writeObject(k);
                out.writeObject(v);
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        out.writeObject(TrieMapSerializationEnd$.MODULE$);
    }

    private void readObject(ObjectInputStream in)
    {
        root_$eq(INode$.MODULE$.newRootNode());
        rootupdater_$eq(AtomicReferenceFieldUpdater.newUpdater(scala/collection/concurrent/TrieMap, java/lang/Object, "root"));
        hashingobj_$eq((Hashing)in.readObject());
        equalityobj_$eq((Equiv)in.readObject());
_L7:
        TrieMapSerializationEnd$ triemapserializationend$;
        Object obj;
        Object obj1 = obj = in.readObject();
        obj1;
        obj1;
        triemapserializationend$ = TrieMapSerializationEnd$.MODULE$;
        JVM INSTR ifnonnull 69;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_61;
_L2:
        break MISSING_BLOCK_LABEL_69;
        JVM INSTR pop ;
        if(triemapserializationend$ == null)
            break MISSING_BLOCK_LABEL_88;
        break MISSING_BLOCK_LABEL_76;
        triemapserializationend$;
        equals();
        JVM INSTR ifne 88;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_76;
_L4:
        break MISSING_BLOCK_LABEL_88;
        Object v = in.readObject();
        update(obj, v);
        obj;
        TrieMapSerializationEnd$ triemapserializationend$1 = TrieMapSerializationEnd$.MODULE$;
        if(obj != null) goto _L6; else goto _L5
_L5:
        JVM INSTR pop ;
        if(triemapserializationend$1 == null) goto _L8; else goto _L7
_L6:
        triemapserializationend$1;
        equals();
        JVM INSTR ifeq 46;
           goto _L8 _L7
_L8:
    }

    public boolean CAS_ROOT(Object ov, Object nv)
    {
        return rootupdater().compareAndSet(this, ov, nv);
    }

    public INode readRoot(boolean abort)
    {
        return RDCSS_READ_ROOT(abort);
    }

    public boolean readRoot$default$1()
    {
        return false;
    }

    public INode RDCSS_READ_ROOT(boolean abort)
    {
        Object r;
label0:
        {
            r = root();
            INode inode1;
            if(r instanceof INode)
            {
                INode inode = (INode)r;
                inode1 = inode;
            } else
            {
                if(!(r instanceof RDCSS_Descriptor))
                    break label0;
                inode1 = RDCSS_Complete(abort);
            }
            return inode1;
        }
        throw new MatchError(r);
    }

    public boolean RDCSS_READ_ROOT$default$1()
    {
        return false;
    }

    private INode RDCSS_Complete(boolean abort)
    {
_L5:
        Object v = root();
        if(!(v instanceof INode)) goto _L2; else goto _L1
_L1:
        INode inode1;
        INode inode = (INode)v;
        inode1 = inode;
          goto _L3
_L2:
        MainNode exp;
        INode nv;
        INode ov;
        RDCSS_Descriptor rdcss_descriptor;
        if(!(v instanceof RDCSS_Descriptor))
            break MISSING_BLOCK_LABEL_181;
        rdcss_descriptor = (RDCSS_Descriptor)v;
        if(rdcss_descriptor == null)
            break MISSING_BLOCK_LABEL_171;
        Tuple3 tuple3 = new Tuple3(rdcss_descriptor.old(), rdcss_descriptor.expectedmain(), rdcss_descriptor.nv());
        ov = (INode)tuple3._1();
        exp = (MainNode)tuple3._2();
        nv = (INode)tuple3._3();
        if(!abort)
            break MISSING_BLOCK_LABEL_116;
        if(!CAS_ROOT(rdcss_descriptor, ov))
            continue; /* Loop/switch isn't completed */
        ov;
        break; /* Loop/switch isn't completed */
        MainNode oldmain = ov.gcasRead(this);
        if(oldmain != exp)
            break MISSING_BLOCK_LABEL_153;
        if(!CAS_ROOT(rdcss_descriptor, nv))
            continue; /* Loop/switch isn't completed */
        rdcss_descriptor.committed_$eq(true);
        nv;
        break; /* Loop/switch isn't completed */
        if(!CAS_ROOT(rdcss_descriptor, ov))
            continue; /* Loop/switch isn't completed */
        ov;
        break; /* Loop/switch isn't completed */
        if(true) goto _L5; else goto _L4
_L4:
        inode1;
_L3:
        return inode1;
        throw new MatchError(rdcss_descriptor);
        throw new MatchError(v);
    }

    private boolean RDCSS_ROOT(INode ov, MainNode expectedmain, INode nv)
    {
        RDCSS_Descriptor desc = new RDCSS_Descriptor(ov, expectedmain, nv);
        if(!CAS_ROOT(ov, desc)) goto _L2; else goto _L1
_L1:
        RDCSS_Complete(false);
        desc.committed();
          goto _L3
_L2:
        false;
_L3:
        return;
    }

    private void inserthc(Object k, int hc, Object v)
    {
        INode r;
        do
            r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
        while(!r.rec_insert(k, v, hc, 0, null, r.gen, this));
    }

    private Option insertifhc(Object k, int hc, Object v, Object cond)
    {
        Option ret;
        do
        {
            INode r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
            ret = r.rec_insertif(k, v, hc, cond, 0, null, r.gen, this);
        } while(ret == null);
        return ret;
    }

    private Object lookuphc(Object k, int hc)
    {
        Object res;
        do
        {
            INode r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
            res = r.rec_lookup(k, hc, 0, null, r.gen, this);
        } while(res == INodeBase.RESTART);
        return res;
    }

    private Option removehc(Object k, Object v, int hc)
    {
        Option res;
        do
        {
            INode r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
            res = r.rec_remove(k, v, hc, 0, null, r.gen, this);
        } while(res == null);
        return res;
    }

    public String string()
    {
        return RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1()).string(0);
    }

    public TrieMap seq()
    {
        return this;
    }

    public ParTrieMap par()
    {
        return new ParTrieMap(this);
    }

    public TrieMap empty()
    {
        return new TrieMap();
    }

    public boolean isReadOnly()
    {
        return rootupdater() == null;
    }

    public boolean nonReadOnly()
    {
        return rootupdater() != null;
    }

    public TrieMap snapshot()
    {
        MainNode expmain;
        INode r;
        do
        {
            r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
            expmain = r.gcasRead(this);
        } while(!RDCSS_ROOT(r, expmain, r.copyToGen(new Gen(), this)));
        return new TrieMap(r.copyToGen(new Gen(), this), rootupdater(), hashing(), equality());
    }

    public Map readOnlySnapshot()
    {
        MainNode expmain;
        INode r;
        do
        {
            r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
            expmain = r.gcasRead(this);
        } while(!RDCSS_ROOT(r, expmain, r.copyToGen(new Gen(), this)));
        return new TrieMap(r, null, hashing(), equality());
    }

    public void clear()
    {
        INode r;
        do
            r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
        while(!RDCSS_ROOT(r, r.gcasRead(this), INode$.MODULE$.newRootNode()));
    }

    public int computeHash(Object k)
    {
        return hashingobj().hash(k);
    }

    public Object lookup(Object k)
    {
        int hc = computeHash(k);
        return lookuphc(k, hc);
    }

    public Object apply(Object k)
    {
        int hc = computeHash(k);
        Object res = lookuphc(k, hc);
        if(res == null)
            throw new NoSuchElementException();
        else
            return res;
    }

    public Option get(Object k)
    {
        int hc = computeHash(k);
        return Option$.MODULE$.apply(lookuphc(k, hc));
    }

    public Option put(Object key, Object value)
    {
        int hc = computeHash(key);
        return insertifhc(key, hc, value, null);
    }

    public void update(Object k, Object v)
    {
        int hc = computeHash(k);
        inserthc(k, hc, v);
    }

    public TrieMap $plus$eq(Tuple2 kv)
    {
        update(kv._1(), kv._2());
        return this;
    }

    public Option remove(Object k)
    {
        int hc = computeHash(k);
        return removehc(k, null, hc);
    }

    public TrieMap $minus$eq(Object k)
    {
        remove(k);
        return this;
    }

    public Option putIfAbsent(Object k, Object v)
    {
        int hc = computeHash(k);
        return insertifhc(k, hc, v, INode$.MODULE$.KEY_ABSENT());
    }

    public boolean remove(Object k, Object v)
    {
        int hc = computeHash(k);
        return removehc(k, v, hc).nonEmpty();
    }

    public boolean replace(Object k, Object oldvalue, Object newvalue)
    {
        int hc = computeHash(k);
        return insertifhc(k, hc, newvalue, oldvalue).nonEmpty();
    }

    public Option replace(Object k, Object v)
    {
        int hc = computeHash(k);
        return insertifhc(k, hc, v, INode$.MODULE$.KEY_PRESENT());
    }

    public Iterator iterator()
    {
        return ((Iterator) (nonReadOnly() ? readOnlySnapshot().iterator() : new TrieMapIterator(0, this, TrieMapIterator$.MODULE$.$lessinit$greater$default$3())));
    }

    private int cachedSize()
    {
        INode r = RDCSS_READ_ROOT(RDCSS_READ_ROOT$default$1());
        return r.cachedSize(this);
    }

    public int size()
    {
        return nonReadOnly() ? readOnlySnapshot().size() : cachedSize();
    }

    public String stringPrefix()
    {
        return "TrieMap";
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
    }

    public volatile GenSet toSet()
    {
        return toSet();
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

    public volatile Function1 andThen(Function1 g)
    {
        return andThen(g);
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Object filterNot(Function1 p)
    {
        return filterNot(p);
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Map $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
    {
        return $minus$eq(key);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.mutable.Map empty()
    {
        return empty();
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
    {
        return seq();
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Map seq()
    {
        return seq();
    }

    private TrieMap(Object r, AtomicReferenceFieldUpdater rtupd, Hashing hashf, Equiv ef)
    {
        this.hashf = hashf;
        this.ef = ef;
        super();
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.TraversableOnce.class.$init$(this);
        scala.collection.Parallelizable.class.$init$(this);
        scala.collection.TraversableLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        scala.collection.GenTraversable.class.$init$(this);
        scala.collection.Traversable.class.$init$(this);
        scala.collection.mutable.Traversable.class.$init$(this);
        scala.collection.GenIterable.class.$init$(this);
        scala.collection.IterableLike.class.$init$(this);
        scala.collection.Iterable.class.$init$(this);
        scala.collection.mutable.Iterable.class.$init$(this);
        scala.collection.GenMapLike.class.$init$(this);
        scala.Function1.class.$init$(this);
        scala.PartialFunction.class.$init$(this);
        scala.collection.generic.Subtractable.class.$init$(this);
        scala.collection.MapLike.class.$init$(this);
        scala.collection.Map.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.mutable.Builder.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        scala.collection.mutable.Cloneable.class.$init$(this);
        scala.collection.mutable.MapLike.class.$init$(this);
        scala.collection.mutable.Map.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        hashingobj = ((Hashing) ((hashf instanceof scala.util.hashing.Hashing.Default) ? ((Hashing) (new MangledHashing())) : hashf));
        equalityobj = ef;
        rootupdater = rtupd;
        root = r;
    }

    public TrieMap(Hashing hashf, Equiv ef)
    {
        this(INode$.MODULE$.newRootNode(), AtomicReferenceFieldUpdater.newUpdater(scala/collection/concurrent/TrieMap, java/lang/Object, "root"), hashf, ef);
    }

    public TrieMap()
    {
        this(((Hashing) (Hashing$.MODULE$._mthdefault())), package$.MODULE$.Equiv().universal());
    }

    public static final long serialVersionUID = 0xa724c6980e2181cfL;
    private final Hashing hashf;
    private final Equiv ef;
    private Hashing hashingobj;
    private Equiv equalityobj;
    private AtomicReferenceFieldUpdater rootupdater;
    private volatile Object root;
}
