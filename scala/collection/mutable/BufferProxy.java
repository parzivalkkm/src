// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BufferProxy.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Proxy;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSeqLike;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.SeqView;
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
import scala.collection.immutable.Map;
import scala.collection.immutable.Range;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.parallel.Combiner;
import scala.collection.script.Message;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            Buffer, Seq, BufferLike, SeqLike, 
//            Builder, StringBuilder, Traversable, Iterable

public interface BufferProxy
    extends Buffer, Proxy
{

    public abstract Buffer self();

    public abstract int length();

    public abstract Iterator iterator();

    public abstract Object apply(int i);

    public abstract BufferProxy $plus$eq(Object obj);

    public abstract Seq readOnly();

    public abstract BufferProxy $plus$plus$eq(TraversableOnce traversableonce);

    public abstract void append(Seq seq);

    public abstract void appendAll(TraversableOnce traversableonce);

    public abstract BufferProxy $plus$eq$colon(Object obj);

    public abstract BufferProxy $plus$plus$eq$colon(TraversableOnce traversableonce);

    public abstract void prepend(Seq seq);

    public abstract void prependAll(TraversableOnce traversableonce);

    public abstract void insert(int i, Seq seq);

    public abstract void insertAll(int i, Iterable iterable);

    public abstract void insertAll(int i, Traversable traversable);

    public abstract void update(int i, Object obj);

    public abstract Object remove(int i);

    public abstract void clear();

    public abstract void $less$less(Message message);

    public abstract Buffer clone();

    // Unreferenced inner class scala/collection/mutable/BufferProxy$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements BufferProxy
    {
            private class class
            {

                public static int length(BufferProxy $this)
                {
                    return $this.self().length();
                }

                public static Iterator iterator(BufferProxy $this)
                {
                    return $this.self().iterator();
                }

                public static Object apply(BufferProxy $this, int n)
                {
                    return $this.self().apply(n);
                }

                public static BufferProxy $plus$eq(BufferProxy $this, Object elem)
                {
                    $this.self().$plus$eq(elem);
                    return $this;
                }

                public static Seq readOnly(BufferProxy $this)
                {
                    return $this.self().readOnly();
                }

                public static BufferProxy $plus$plus$eq(BufferProxy $this, TraversableOnce xs)
                {
                    $this.self().$plus$plus$eq(xs);
                    return $this;
                }

                public static void append(BufferProxy $this, Seq elems)
                {
                    $this.self().$plus$plus$eq(elems);
                }

                public static void appendAll(BufferProxy $this, TraversableOnce xs)
                {
                    $this.self().appendAll(xs);
                }

                public static BufferProxy $plus$eq$colon(BufferProxy $this, Object elem)
                {
                    $this.self().$plus$eq$colon(elem);
                    return $this;
                }

                public static BufferProxy $plus$plus$eq$colon(BufferProxy $this, TraversableOnce xs)
                {
                    $this.self().$plus$plus$eq$colon(xs);
                    return $this;
                }

                public static void prepend(BufferProxy $this, Seq elems)
                {
                    $this.self().prependAll(elems);
                }

                public static void prependAll(BufferProxy $this, TraversableOnce xs)
                {
                    $this.self().prependAll(xs);
                }

                public static void insert(BufferProxy $this, int n, Seq elems)
                {
                    $this.self().insertAll(n, elems);
                }

                public static void insertAll(BufferProxy $this, int n, Iterable iter)
                {
                    $this.self().insertAll(n, iter);
                }

                public static void insertAll(BufferProxy $this, int n, Traversable iter)
                {
                    $this.self().insertAll(n, iter);
                }

                public static void update(BufferProxy $this, int n, Object newelem)
                {
                    $this.self().update(n, newelem);
                }

                public static Object remove(BufferProxy $this, int n)
                {
                    return $this.self().remove(n);
                }

                public static void clear(BufferProxy $this)
                {
                    $this.self().clear();
                }

                public static void $less$less(BufferProxy $this, Message cmd)
                {
                    $this.self().$less$less(cmd);
                }

                public static Buffer clone(BufferProxy $this)
                {
                    return $this. new BufferProxy()     public class .anon._cls1
        implements BufferProxy
    {;
                }

                public static void $init$(BufferProxy bufferproxy)
                {
                }
            }


        public int length()
        {
            return class.length(this);
        }

        public Iterator iterator()
        {
            return class.iterator(this);
        }

        public Object apply(int n)
        {
            return class.apply(this, n);
        }

        public BufferProxy $plus$eq(Object elem)
        {
            return class..plus.eq(this, elem);
        }

        public Seq readOnly()
        {
            return class.readOnly(this);
        }

        public BufferProxy $plus$plus$eq(TraversableOnce xs)
        {
            return class..plus.plus.eq(this, xs);
        }

        public void append(Seq elems)
        {
            class.append(this, elems);
        }

        public void appendAll(TraversableOnce xs)
        {
            class.appendAll(this, xs);
        }

        public BufferProxy $plus$eq$colon(Object elem)
        {
            return class..plus.eq.colon(this, elem);
        }

        public BufferProxy $plus$plus$eq$colon(TraversableOnce xs)
        {
            return class..plus.plus.eq.colon(this, xs);
        }

        public void prepend(Seq elems)
        {
            class.prepend(this, elems);
        }

        public void prependAll(TraversableOnce xs)
        {
            class.prependAll(this, xs);
        }

        public void insert(int n, Seq elems)
        {
            class.insert(this, n, elems);
        }

        public void insertAll(int n, Iterable iter)
        {
            class.insertAll(this, n, iter);
        }

        public void insertAll(int n, Traversable iter)
        {
            class.insertAll(this, n, iter);
        }

        public void update(int n, Object newelem)
        {
            class.update(this, n, newelem);
        }

        public Object remove(int n)
        {
            return class.remove(this, n);
        }

        public void clear()
        {
            class.clear(this);
        }

        public void $less$less(Message cmd)
        {
            class..less.less(this, cmd);
        }

        public Buffer clone()
        {
            return class.clone(this);
        }

        public int hashCode()
        {
            return scala.Proxy.class.hashCode(this);
        }

        public boolean equals(Object that)
        {
            return scala.Proxy.class.equals(this, that);
        }

        public String toString()
        {
            return scala.Proxy.class.toString(this);
        }

        public GenericCompanion companion()
        {
            return Buffer.class.companion(this);
        }

        public void remove(int n, int count)
        {
            BufferLike.class.remove(this, n, count);
        }

        public Buffer $minus$eq(Object x)
        {
            return BufferLike.class.$minus$eq(this, x);
        }

        public void trimStart(int n)
        {
            BufferLike.class.trimStart(this, n);
        }

        public void trimEnd(int n)
        {
            BufferLike.class.trimEnd(this, n);
        }

        public String stringPrefix()
        {
            return BufferLike.class.stringPrefix(this);
        }

        public Buffer $plus$plus(GenTraversableOnce xs)
        {
            return BufferLike.class.$plus$plus(this, xs);
        }

        public Buffer $minus(Object elem)
        {
            return BufferLike.class.$minus(this, elem);
        }

        public Buffer $minus(Object elem1, Object elem2, Seq elems)
        {
            return BufferLike.class.$minus(this, elem1, elem2, elems);
        }

        public Buffer $minus$minus(GenTraversableOnce xs)
        {
            return BufferLike.class.$minus$minus(this, xs);
        }

        public Shrinkable $minus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Shrinkable.class.$minus$eq(this, elem1, elem2, elems);
        }

        public Shrinkable $minus$minus$eq(TraversableOnce xs)
        {
            return scala.collection.generic.Shrinkable.class.$minus$minus$eq(this, xs);
        }

        public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
        }

        public scala.collection.mutable.Seq seq()
        {
            return Seq.class.seq(this);
        }

        public Combiner parCombiner()
        {
            return SeqLike.class.parCombiner(this);
        }

        public scala.collection.mutable.SeqLike transform(Function1 f)
        {
            return SeqLike.class.transform(this, f);
        }

        public Object scala$collection$mutable$Cloneable$$super$clone()
        {
            return super.clone();
        }

        public Seq thisCollection()
        {
            return scala.collection.SeqLike.class.thisCollection(this);
        }

        public Seq toCollection(Object repr)
        {
            return scala.collection.SeqLike.class.toCollection(this, repr);
        }

        public int lengthCompare(int len)
        {
            return scala.collection.SeqLike.class.lengthCompare(this, len);
        }

        public boolean isEmpty()
        {
            return scala.collection.SeqLike.class.isEmpty(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public int segmentLength(Function1 p, int from)
        {
            return scala.collection.SeqLike.class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return scala.collection.SeqLike.class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return scala.collection.SeqLike.class.lastIndexWhere(this, p, end);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public Object reverse()
        {
            return scala.collection.SeqLike.class.reverse(this);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.reverseMap(this, f, bf);
        }

        public Iterator reverseIterator()
        {
            return scala.collection.SeqLike.class.reverseIterator(this);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return scala.collection.SeqLike.class.startsWith(this, that, offset);
        }

        public boolean endsWith(GenSeq that)
        {
            return scala.collection.SeqLike.class.endsWith(this, that);
        }

        public int indexOfSlice(GenSeq that)
        {
            return scala.collection.SeqLike.class.indexOfSlice(this, that);
        }

        public int indexOfSlice(GenSeq that, int from)
        {
            return scala.collection.SeqLike.class.indexOfSlice(this, that, from);
        }

        public int lastIndexOfSlice(GenSeq that)
        {
            return scala.collection.SeqLike.class.lastIndexOfSlice(this, that);
        }

        public int lastIndexOfSlice(GenSeq that, int end)
        {
            return scala.collection.SeqLike.class.lastIndexOfSlice(this, that, end);
        }

        public boolean containsSlice(GenSeq that)
        {
            return scala.collection.SeqLike.class.containsSlice(this, that);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.SeqLike.class.contains(this, elem);
        }

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.union(this, that, bf);
        }

        public Object diff(GenSeq that)
        {
            return scala.collection.SeqLike.class.diff(this, that);
        }

        public Object intersect(GenSeq that)
        {
            return scala.collection.SeqLike.class.intersect(this, that);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.$colon$plus(this, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqLike.class.padTo(this, len, elem, bf);
        }

        public boolean corresponds(GenSeq that, Function2 p)
        {
            return scala.collection.SeqLike.class.corresponds(this, that, p);
        }

        public Object sortWith(Function2 lt)
        {
            return scala.collection.SeqLike.class.sortWith(this, lt);
        }

        public Object sortBy(Function1 f, Ordering ord)
        {
            return scala.collection.SeqLike.class.sortBy(this, f, ord);
        }

        public Object sorted(Ordering ord)
        {
            return scala.collection.SeqLike.class.sorted(this, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public SeqView view()
        {
            return scala.collection.SeqLike.class.view(this);
        }

        public SeqView view(int from, int until)
        {
            return scala.collection.SeqLike.class.view(this, from, until);
        }

        public boolean isDefinedAt(int idx)
        {
            return scala.collection.GenSeqLike.class.isDefinedAt(this, idx);
        }

        public int prefixLength(Function1 p)
        {
            return scala.collection.GenSeqLike.class.prefixLength(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.GenSeqLike.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.GenSeqLike.class.indexOf(this, elem);
        }

        public int indexOf(Object elem, int from)
        {
            return scala.collection.GenSeqLike.class.indexOf(this, elem, from);
        }

        public int lastIndexOf(Object elem)
        {
            return scala.collection.GenSeqLike.class.lastIndexOf(this, elem);
        }

        public int lastIndexOf(Object elem, int end)
        {
            return scala.collection.GenSeqLike.class.lastIndexOf(this, elem, end);
        }

        public int lastIndexWhere(Function1 p)
        {
            return scala.collection.GenSeqLike.class.lastIndexWhere(this, p);
        }

        public boolean startsWith(GenSeq that)
        {
            return scala.collection.GenSeqLike.class.startsWith(this, that);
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

        public Builder newBuilder()
        {
            return scala.collection.generic.GenericTraversableTemplate.class.newBuilder(this);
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

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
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

        public Parallel par()
        {
            return scala.collection.Parallelizable.class.par(this);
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

        public Buffer toBuffer()
        {
            return scala.collection.TraversableOnce.class.toBuffer(this);
        }

        public Set toSet()
        {
            return scala.collection.TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        public Map toMap(scala.Predef..less.colon.less ev)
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

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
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

        public Buffer self()
        {
            return $outer.self().clone();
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

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile Function1 andThen(Function1 g)
        {
            return andThen(g);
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

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Iterable toCollection(Object repr)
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

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile Subtractable $minus$minus(GenTraversableOnce xs)
        {
            return $minus$minus(xs);
        }

        public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
        {
            return $minus(elem1, elem2, elems);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Shrinkable $minus$eq(Object elem)
        {
            return $minus$eq(elem);
        }

        public volatile Object clone()
        {
            return clone();
        }

        public volatile Buffer $plus$plus$eq$colon(TraversableOnce xs)
        {
            return $plus$plus$eq$colon(xs);
        }

        public volatile Buffer $plus$eq$colon(Object elem)
        {
            return $plus$eq$colon(elem);
        }

        public volatile Growable $plus$plus$eq(TraversableOnce xs)
        {
            return $plus$plus$eq(xs);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Buffer $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public volatile Object self()
        {
            return self();
        }

        private final BufferProxy $outer;

            public 
            {
                if(BufferProxy.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BufferProxy.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.TraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.TraversableLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.Traversable.class.$init$(this);
                    Traversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.IterableLike.class.$init$(this);
                    scala.collection.Iterable.class.$init$(this);
                    Iterable.class.$init$(this);
                    scala.Function1.class.$init$(this);
                    scala.PartialFunction.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.SeqLike.class.$init$(this);
                    scala.collection.Seq.class.$init$(this);
                    Cloneable.class.$init$(this);
                    SeqLike.class.$init$(this);
                    Seq.class.$init$(this);
                    scala.collection.generic.Growable.class.$init$(this);
                    scala.collection.generic.Shrinkable.class.$init$(this);
                    scala.collection.generic.Subtractable.class.$init$(this);
                    BufferLike.class.$init$(this);
                    Buffer.class.$init$(this);
                    scala.Proxy.class.$init$(this);
                    class..init.(this);
                    return;
                }
            }
    }

}
