// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ListBuffer;
import scala.collection.parallel.Combiner;
import scala.math.Integral;
import scala.math.package$;
import scala.runtime.*;
import scala.util.*;

// Referenced classes of package scala.collection.immutable:
//            LinearSeq, List$, Nil$, Stream, 
//            Seq, Traversable, Iterable

public abstract class List extends AbstractSeq
    implements scala.collection.immutable.LinearSeq, Product, LinearSeqOptimized
{

    public static boolean exists2(List list, List list1, Function2 function2)
    {
        return List$.MODULE$.exists2(list, list1, function2);
    }

    public static boolean forall2(List list, List list1, Function2 function2)
    {
        return List$.MODULE$.forall2(list, list1, function2);
    }

    public static List map2(List list, List list1, Function2 function2)
    {
        return List$.MODULE$.map2(list, list1, function2);
    }

    public static List fromArray(Object obj, int i, int j)
    {
        return List$.MODULE$.fromArray(obj, i, j);
    }

    public static List fromArray(Object obj)
    {
        return List$.MODULE$.fromArray(obj);
    }

    public static List fromIterator(Iterator iterator1)
    {
        return List$.MODULE$.fromIterator(iterator1);
    }

    public static Tuple2 separate(Iterable iterable)
    {
        return List$.MODULE$.separate(iterable);
    }

    public static List rights(Iterable iterable)
    {
        return List$.MODULE$.rights(iterable);
    }

    public static List lefts(Iterable iterable)
    {
        return List$.MODULE$.lefts(iterable);
    }

    public static List make(int i, Object obj)
    {
        return List$.MODULE$.make(i, obj);
    }

    public static List range(int i, int j, Function1 function1)
    {
        return List$.MODULE$.range(i, j, function1);
    }

    public static List empty()
    {
        return List$.MODULE$.empty();
    }

    public static CanBuildFrom canBuildFrom()
    {
        return List$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return List$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return List$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return List$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return List$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return List$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return List$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return List$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return List$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return List$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return List$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return List$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return List$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return List$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return List$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return List$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return List$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return List$.MODULE$.empty();
    }

    public boolean scala$collection$LinearSeqOptimized$$super$sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
    }

    public int length()
    {
        return scala.collection.LinearSeqOptimized.class.length(this);
    }

    public Object apply(int n)
    {
        return scala.collection.LinearSeqOptimized.class.apply(this, n);
    }

    public boolean forall(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.exists(this, p);
    }

    public boolean contains(Object elem)
    {
        return scala.collection.LinearSeqOptimized.class.contains(this, elem);
    }

    public Option find(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.find(this, p);
    }

    public Object foldLeft(Object z, Function2 f)
    {
        return scala.collection.LinearSeqOptimized.class.foldLeft(this, z, f);
    }

    public Object reduceLeft(Function2 f)
    {
        return scala.collection.LinearSeqOptimized.class.reduceLeft(this, f);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.LinearSeqOptimized.class.reduceRight(this, op);
    }

    public Object last()
    {
        return scala.collection.LinearSeqOptimized.class.last(this);
    }

    public LinearSeqOptimized dropRight(int n)
    {
        return scala.collection.LinearSeqOptimized.class.dropRight(this, n);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.LinearSeqOptimized.class.sameElements(this, that);
    }

    public int lengthCompare(int len)
    {
        return scala.collection.LinearSeqOptimized.class.lengthCompare(this, len);
    }

    public boolean isDefinedAt(int x)
    {
        return scala.collection.LinearSeqOptimized.class.isDefinedAt(this, x);
    }

    public int segmentLength(Function1 p, int from)
    {
        return scala.collection.LinearSeqOptimized.class.segmentLength(this, p, from);
    }

    public int indexWhere(Function1 p, int from)
    {
        return scala.collection.LinearSeqOptimized.class.indexWhere(this, p, from);
    }

    public int lastIndexWhere(Function1 p, int end)
    {
        return scala.collection.LinearSeqOptimized.class.lastIndexWhere(this, p, end);
    }

    public Iterator productIterator()
    {
        return scala.Product.class.productIterator(this);
    }

    public String productPrefix()
    {
        return scala.Product.class.productPrefix(this);
    }

    public scala.collection.immutable.LinearSeq seq()
    {
        return LinearSeq.class.seq(this);
    }

    public LinearSeq thisCollection()
    {
        return scala.collection.LinearSeqLike.class.thisCollection(this);
    }

    public LinearSeq toCollection(LinearSeqLike repr)
    {
        return scala.collection.LinearSeqLike.class.toCollection(this, repr);
    }

    public int hashCode()
    {
        return scala.collection.LinearSeqLike.class.hashCode(this);
    }

    public Iterator iterator()
    {
        return scala.collection.LinearSeqLike.class.iterator(this);
    }

    public final boolean corresponds(GenSeq that, Function2 p)
    {
        return scala.collection.LinearSeqLike.class.corresponds(this, that, p);
    }

    public scala.collection.immutable.Seq toSeq()
    {
        return Seq.class.toSeq(this);
    }

    public Combiner parCombiner()
    {
        return Seq.class.parCombiner(this);
    }

    public GenericCompanion companion()
    {
        return List$.MODULE$;
    }

    public abstract boolean isEmpty();

    public abstract Object head();

    public List $colon$colon(Object x)
    {
        return new .colon.colon(x, this);
    }

    public List $colon$colon$colon(List prefix)
    {
        return isEmpty() ? prefix : prefix.isEmpty() ? this : (new ListBuffer()).$plus$plus$eq(prefix).prependToList(this);
    }

    public List reverse_$colon$colon$colon(List prefix)
    {
        List these = this;
        List pres = prefix;
        do
        {
            if(pres.isEmpty())
                return these;
            Object obj = pres.head();
            these = these.$colon$colon(obj);
            pres = (List)pres.tail();
        } while(true);
    }

    public List mapConserve(Function1 f)
    {
        return loop$1(null, this, this, f);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        Builder b = bf.apply(this);
        return (b instanceof ListBuffer) ? that.seq().toList().$colon$colon$colon(this) : scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
    }

    public Object $plus$colon(Object elem, CanBuildFrom bf)
    {
        Object obj;
        if(bf instanceof scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom)
            obj = $colon$colon(elem);
        else
            obj = scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
        return obj;
    }

    public List toList()
    {
        return this;
    }

    public List take(int n)
    {
        ListBuffer b = new ListBuffer();
        int i = 0;
        List these;
        for(these = this; !these.isEmpty() && i < n; these = (List)these.tail())
        {
            i++;
            b.$plus$eq(these.head());
        }

        return these.isEmpty() ? this : b.toList();
    }

    public List drop(int n)
    {
        List these = this;
        for(int count = n; !these.isEmpty() && count > 0; count--)
            these = (List)these.tail();

        return these;
    }

    public List slice(int from, int until)
    {
        int lo = package$.MODULE$.max(from, 0);
        return ((List) (until > lo && !isEmpty() ? drop(lo).take(until - lo) : Nil$.MODULE$));
    }

    public List takeRight(int n)
    {
        return loop$2(drop(n), this);
    }

    public Tuple2 splitAt(int n)
    {
        ListBuffer b = new ListBuffer();
        int i = 0;
        List these;
        for(these = this; !these.isEmpty() && i < n; these = (List)these.tail())
        {
            i++;
            b.$plus$eq(these.head());
        }

        return new Tuple2(b.toList(), these);
    }

    public List takeWhile(Function1 p)
    {
        ListBuffer b = new ListBuffer();
        for(List these = this; !these.isEmpty() && BoxesRunTime.unboxToBoolean(p.apply(these.head())); these = (List)these.tail())
            b.$plus$eq(these.head());

        return b.toList();
    }

    public List dropWhile(Function1 p)
    {
        return loop$3(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        ListBuffer b = new ListBuffer();
        List these;
        for(these = this; !these.isEmpty() && BoxesRunTime.unboxToBoolean(p.apply(these.head())); these = (List)these.tail())
            b.$plus$eq(these.head());

        return new Tuple2(b.toList(), these);
    }

    public List reverse()
    {
        List result = Nil$.MODULE$;
        List these = this;
        do
        {
            if(these.isEmpty())
                return result;
            Object obj = these.head();
            result = result.$colon$colon(obj);
            these = (List)these.tail();
        } while(true);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return reverse().foldLeft(z, new Serializable(op) {

            public final Object apply(Object right, Object left)
            {
                return op$1.apply(left, right);
            }

            public static final long serialVersionUID = 0L;
            private final Function2 op$1;

            public 
            {
                this.op$1 = op$1;
                super();
            }
        }
);
    }

    public String stringPrefix()
    {
        return "List";
    }

    public Stream toStream()
    {
        return ((Stream) (isEmpty() ? Stream.Empty..MODULE$ : new Stream.Cons(head(), new Serializable() {

            public final Stream apply()
            {
                return ((List)$outer.tail()).toStream();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final List $outer;

            public 
            {
                if(List.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = List.this;
                    super();
                    return;
                }
            }
        }
)));
    }

    public final void foreach(Function1 f)
    {
        List these = this;
        do
        {
            if(these.isEmpty())
                return;
            f.apply(these.head());
            these = (List)these.tail();
        } while(true);
    }

    /**
     * @deprecated Method removeDuplicates is deprecated
     */

    public List removeDuplicates()
    {
        return (List)distinct();
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile LinearSeqOptimized tail()
    {
        return (LinearSeqOptimized)tail();
    }

    public volatile List tail()
    {
        return (List)tail();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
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

    public volatile Seq toSeq()
    {
        return toSeq();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq thisCollection()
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

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Seq seq()
    {
        return seq();
    }

    public volatile LinearSeq seq()
    {
        return seq();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile Object dropRight(int n)
    {
        return dropRight(n);
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object reverse()
    {
        return reverse();
    }

    public volatile Object dropWhile(Function1 p)
    {
        return dropWhile(p);
    }

    public volatile Object takeWhile(Function1 p)
    {
        return takeWhile(p);
    }

    public volatile LinearSeqOptimized takeWhile(Function1 p)
    {
        return takeWhile(p);
    }

    public volatile Object takeRight(int n)
    {
        return takeRight(n);
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile LinearSeqOptimized slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile LinearSeqOptimized drop(int n)
    {
        return drop(n);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile LinearSeqOptimized take(int n)
    {
        return take(n);
    }

    private final List loop$1(ListBuffer mapped, List unchanged, List pending, Function1 f$1)
    {
        do
        {
            if(pending.isEmpty())
                return mapped != null ? mapped.prependToList(unchanged) : unchanged;
            Object head0 = pending.head();
            Object head1 = f$1.apply(head0);
            if(head1 == head0)
            {
                pending = (List)pending.tail();
            } else
            {
                ListBuffer b = mapped != null ? mapped : new ListBuffer();
                for(List xc = unchanged; xc != pending; xc = (List)xc.tail())
                    b.$plus$eq(xc.head());

                b.$plus$eq(head1);
                List tail0 = (List)pending.tail();
                pending = tail0;
                unchanged = tail0;
                mapped = b;
            }
        } while(true);
    }

    private final List loop$2(List lead, List lag)
    {
_L4:
        Nil$.MODULE$;
        if(Nil$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(lead != null)
            break MISSING_BLOCK_LABEL_24;
        break MISSING_BLOCK_LABEL_22;
        lead;
        equals();
        JVM INSTR ifeq 24;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_24;
        return lag;
        if(lead instanceof .colon.colon)
        {
            .colon.colon colon = (.colon.colon)lead;
            lag = (List)lag.tail();
            lead = colon.tl$1();
        } else
        {
            throw new MatchError(lead);
        }
        if(true) goto _L4; else goto _L3
_L3:
    }

    private final List loop$3(List xs, Function1 p$1)
    {
        for(; !xs.isEmpty() && BoxesRunTime.unboxToBoolean(p$1.apply(xs.head())); xs = (List)xs.tail());
        return xs;
    }

    public List()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
        scala.Product.class.$init$(this);
        scala.collection.LinearSeqOptimized.class.$init$(this);
    }

    // Unreferenced inner class scala/collection/immutable/List$$anonfun$unzip$1

/* anonymous class */
    public static class .anonfun.unzip._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Tuple2 apply(Tuple2 x0$1, Tuple2 x1$1)
        {
            Tuple2 tuple2 = new Tuple2(x0$1, x1$1);
            if(tuple2 != null && tuple2._1() != null && tuple2._2() != null)
            {
                Object obj = ((Tuple2)tuple2._1())._1();
                Object obj1;
                return new Tuple2(((List)((Tuple2)tuple2._2())._1()).$colon$colon(obj), ((List)((Tuple2)tuple2._2())._2()).$colon$colon(obj1 = ((Tuple2)tuple2._1())._2()));
            } else
            {
                throw new MatchError(tuple2);
            }
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Tuple2)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/List$$anonfun$lefts$1

/* anonymous class */
    public static class .anonfun.lefts._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final List apply(Either e, List as)
        {
label0:
            {
                List list;
                if(e instanceof Left)
                {
                    Left left = (Left)e;
                    Object obj = left.a();
                    list = as.$colon$colon(obj);
                } else
                {
                    if(!(e instanceof Right))
                        break label0;
                    list = as;
                }
                return list;
            }
            throw new MatchError(e);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Either)v1, (List)v2);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/List$$anonfun$rights$1

/* anonymous class */
    public static class .anonfun.rights._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final List apply(Either e, List bs)
        {
label0:
            {
                List list;
                if(e instanceof Left)
                {
                    list = bs;
                } else
                {
                    if(!(e instanceof Right))
                        break label0;
                    Right right = (Right)e;
                    Object obj = right.b();
                    list = bs.$colon$colon(obj);
                }
                return list;
            }
            throw new MatchError(e);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Either)v1, (List)v2);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/List$$anonfun$separate$1

/* anonymous class */
    public static class .anonfun.separate._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Tuple2 apply(Either x0$2, Tuple2 x1$2)
        {
            Tuple2 tuple2;
label0:
            {
                Tuple2 tuple2_1;
label1:
                {
                    tuple2 = new Tuple2(x0$2, x1$2);
                    if(tuple2 != null && (tuple2._1() instanceof Left))
                    {
                        Left left = (Left)tuple2._1();
                        if(tuple2._2() != null)
                        {
                            Object obj = left.a();
                            tuple2_1 = new Tuple2(((List)((Tuple2)tuple2._2())._1()).$colon$colon(obj), ((Tuple2)tuple2._2())._2());
                            break label1;
                        }
                    }
                    if(tuple2 == null || !(tuple2._1() instanceof Right))
                        break label0;
                    Right right = (Right)tuple2._1();
                    if(tuple2._2() == null)
                        break label0;
                    Object obj1;
                    tuple2_1 = new Tuple2(((Tuple2)tuple2._2())._1(), ((List)((Tuple2)tuple2._2())._2()).$colon$colon(obj1 = right.b()));
                }
                return tuple2_1;
            }
            throw new MatchError(tuple2);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Either)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/List$$anonfun$transpose$1

/* anonymous class */
    public static class .anonfun.transpose._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(List x$12)
        {
            return x$12.head();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/immutable/List$$anonfun$transpose$2

/* anonymous class */
    public static class .anonfun.transpose._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(List x$13)
        {
            return (List)x$13.tail();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
