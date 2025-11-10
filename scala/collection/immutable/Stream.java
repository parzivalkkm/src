// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stream.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            LinearSeq, Stream$, StreamIterator, Set$, 
//            Nil$, Set, Seq, StreamView, 
//            Traversable, Iterable, StreamViewLike, Map, 
//            Range, List, IndexedSeq, Vector

public abstract class Stream extends AbstractSeq
    implements scala.collection.immutable.LinearSeq, LinearSeqOptimized
{
    public static class cons.
    {

        public Cons apply(Object hd, Function0 tl)
        {
            return new Cons(hd, tl);
        }

        public Option unapply(Stream xs)
        {
            public static class .hash.colon.colon.
            {

                public Option unapply(Stream xs)
                {
                    return ((Option) (xs.isEmpty() ? None$.MODULE$ : new Some(new Tuple2(xs.head(), xs.tail()))));
                }

                public static final .hash.colon.colon. MODULE$ = this;

                static 
                {
                    new .hash.colon.colon.();
                }

            public .hash.colon.colon.()
            {
            }
            }

            return .hash.colon.colon..MODULE..unapply(xs);
        }

        public static final cons. MODULE$ = this;

        static 
        {
            new cons.();
        }

        public cons.()
        {
        }
    }

    public static class Cons extends Stream
        implements Serializable
    {

        public boolean isEmpty()
        {
            return false;
        }

        public Object head()
        {
            return hd;
        }

        public boolean tailDefined()
        {
            return tlVal != null;
        }

        public Stream tail()
        {
            if(tailDefined()) goto _L2; else goto _L1
_L1:
            Cons cons = this;
            JVM INSTR monitorenter ;
            if(!tailDefined())
                tlVal = (Stream)tl.apply();
            this;
            JVM INSTR monitorexit ;
_L2:
            return tlVal;
            cons;
            JVM INSTR monitorexit ;
            throw ;
        }

        public volatile LinearSeqOptimized tail()
        {
            return tail();
        }

        public volatile Object tail()
        {
            return tail();
        }

        public static final long serialVersionUID = 0xf7a48c15ccdd3945L;
        private final Object hd;
        private final Function0 tl;
        private volatile Stream tlVal;

        public Cons(Object hd, Function0 tl)
        {
            this.hd = hd;
            this.tl = tl;
            super();
        }
    }

    public static class Empty. extends Stream
        implements Serializable
    {

        public boolean isEmpty()
        {
            return true;
        }

        public Nothing$ head()
        {
            throw new NoSuchElementException("head of empty stream");
        }

        public Nothing$ tail()
        {
            throw new UnsupportedOperationException("tail of empty stream");
        }

        public boolean tailDefined()
        {
            return false;
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile LinearSeqOptimized tail()
        {
            throw tail();
        }

        public volatile Object tail()
        {
            throw tail();
        }

        public volatile Object head()
        {
            throw head();
        }

        public static final Empty. MODULE$ = this;

        static 
        {
            new Empty.();
        }

        public Empty.()
        {
        }
    }

    public static class ConsWrapper
    {

        public Stream $hash$colon$colon(Object hd)
        {
            Function0 function0 = tl;
            cons. 1 = cons..MODULE.;
            return new Cons(hd, function0);
        }

        public Stream $hash$colon$colon$colon(Stream prefix)
        {
            return prefix.append(tl);
        }

        private final Function0 tl;

        public ConsWrapper(Function0 tl)
        {
            this.tl = tl;
            super();
        }
    }

    public static class StreamBuilder extends LazyBuilder
    {

        public Stream result()
        {
            Stream stream;
            Serializable serializable;
            StreamCanBuildFrom streamcanbuildfrom;
            Stream$ stream$ = Stream$.MODULE$;
            streamcanbuildfrom = new StreamCanBuildFrom();
            serializable = new .anonfun.result._cls1();
            stream = scala.collection.generic.TraversableForwarder.class.toStream(parts());
            if(!(streamcanbuildfrom.apply(stream.repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
            if(!stream.isEmpty()) goto _L4; else goto _L3
_L3:
            Empty..MODULE.;
              goto _L5
_L4:
            Stream prefix1;
            ObjectRef nonEmptyPrefix1;
            nonEmptyPrefix1 = new ObjectRef(stream);
            prefix1 = ((GenTraversableOnce)((TraversableOnce)((Stream)nonEmptyPrefix1.elem).head()).toStream()).toStream();
            do
            {
                if(((Stream)nonEmptyPrefix1.elem).isEmpty() || !prefix1.isEmpty())
                    break;
                nonEmptyPrefix1.elem = (Stream)((Stream)nonEmptyPrefix1.elem).tail();
                if(!((Stream)nonEmptyPrefix1.elem).isEmpty())
                    prefix1 = ((GenTraversableOnce)((TraversableOnce)((Stream)nonEmptyPrefix1.elem).head()).toStream()).toStream();
            } while(true);
            if(!((Stream)nonEmptyPrefix1.elem).isEmpty()) goto _L7; else goto _L6
_L6:
            Stream$ stream$1 = Stream$.MODULE$;
            Empty..MODULE.;
              goto _L5
_L7:
            prefix1.append(stream. new Serializable(serializable, nonEmptyPrefix1) {

                public final Stream apply()
                {
                    Stream stream;
                    Function1 function1;
                    CanBuildFrom canbuildfrom;
                    canbuildfrom = Stream$.MODULE$.canBuildFrom();
                    function1 = f$2;
                    stream = (Stream)((Stream)nonEmptyPrefix$1.elem).tail();
                    if(!(canbuildfrom.apply(stream.repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
                    if(!stream.isEmpty()) goto _L4; else goto _L3
_L3:
                    Empty..MODULE.;
                      goto _L5
_L4:
                    Stream prefix1;
                    ObjectRef nonEmptyPrefix1;
                    nonEmptyPrefix1 = new ObjectRef(stream);
                    prefix1 = ((GenTraversableOnce)function1.apply(((Stream)nonEmptyPrefix1.elem).head())).toStream();
                    do
                    {
                        if(((Stream)nonEmptyPrefix1.elem).isEmpty() || !prefix1.isEmpty())
                            break;
                        nonEmptyPrefix1.elem = (Stream)((Stream)nonEmptyPrefix1.elem).tail();
                        if(!((Stream)nonEmptyPrefix1.elem).isEmpty())
                            prefix1 = ((GenTraversableOnce)function1.apply(((Stream)nonEmptyPrefix1.elem).head())).toStream();
                    } while(true);
                    ((Stream)nonEmptyPrefix1.elem).isEmpty() ? Stream$.MODULE$.empty() : prefix1.append(stream. new .anonfun.flatMap._cls1(function1, nonEmptyPrefix1));
                      goto _L5
_L2:
                    scala.collection.TraversableLike.class.flatMap(stream, function1, canbuildfrom);
_L5:
                    (Stream);
                    return;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Stream $outer;
                private final Function1 f$2;
                private final ObjectRef nonEmptyPrefix$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.f$2 = f$2;
                    this.nonEmptyPrefix$1 = nonEmptyPrefix$1;
                    super();
                    return;
                }
            }
            }
);
              goto _L5
_L2:
            scala.collection.TraversableLike.class.flatMap(stream, serializable, streamcanbuildfrom);
_L5:
            (Stream);
            return;
        }

        public volatile Object result()
        {
            return result();
        }

        public StreamBuilder()
        {
        }

        // Unreferenced inner class scala/collection/immutable/Stream$StreamBuilder$$anonfun$result$1

/* anonymous class */
        public class .anonfun.result._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final Stream apply(TraversableOnce x$3)
            {
                return x$3.toStream();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((TraversableOnce)v1);
            }

            public static final long serialVersionUID = 0L;

        }

    }

    public class StreamWithFilter extends scala.collection.TraversableLike.WithFilter
    {

        public Object map(Function1 f, CanBuildFrom bf)
        {
            Stream stream = scala$collection$immutable$Stream$StreamWithFilter$$$outer();
            if(!(bf.apply(stream.repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
            scala$collection$immutable$Stream$StreamWithFilter$$$outer();
            scala$collection$immutable$Stream$StreamWithFilter$$tailMap$1(scala$collection$immutable$Stream$StreamWithFilter$$$outer(), f);
              goto _L3
_L2:
            super.map(f, bf);
_L3:
            return;
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            Stream stream = scala$collection$immutable$Stream$StreamWithFilter$$$outer();
            if(!(bf.apply(stream.repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
            scala$collection$immutable$Stream$StreamWithFilter$$$outer();
            scala$collection$immutable$Stream$StreamWithFilter$$tailFlatMap$1(scala$collection$immutable$Stream$StreamWithFilter$$$outer(), f);
              goto _L3
_L2:
            super.flatMap(f, bf);
_L3:
            return;
        }

        public void foreach(Function1 f)
        {
            Stream stream = (Stream)$outer;
            do
            {
                if(stream.isEmpty())
                    return;
                Object obj = stream.head();
                Object _tmp = BoxesRunTime.unboxToBoolean(scala$collection$immutable$Stream$StreamWithFilter$$p.apply(obj)) ? f.apply(obj) : BoxedUnit.UNIT;
                stream = (Stream)stream.tail();
            } while(true);
        }

        public StreamWithFilter withFilter(Function1 q)
        {
            return scala$collection$immutable$Stream$StreamWithFilter$$$outer(). new StreamWithFilter(new Serializable(q) {

                public final boolean apply(Object x)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(x)) && BoxesRunTime.unboxToBoolean(q$1.apply(x));
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(v1));
                }

                public static final long serialVersionUID = 0L;
                private final StreamWithFilter $outer;
                private final Function1 q$1;

                public 
                {
                    if(StreamWithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = StreamWithFilter.this;
                        this.q$1 = q$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Stream scala$collection$immutable$Stream$StreamWithFilter$$$outer()
        {
            return (Stream)$outer;
        }

        public volatile FilterMonadic withFilter(Function1 p)
        {
            return withFilter(p);
        }

        public volatile scala.collection.TraversableLike.WithFilter withFilter(Function1 q)
        {
            return withFilter(q);
        }

        public final Stream scala$collection$immutable$Stream$StreamWithFilter$$tailMap$1(Stream coll, Function1 f$3)
        {
            ObjectRef tail = new ObjectRef(coll);
            Object head;
            do
            {
                if(((Stream)tail.elem).isEmpty())
                    return Empty..MODULE.;
                head = ((Stream)tail.elem).head();
                tail.elem = (Stream)((Stream)tail.elem).tail();
            } while(!BoxesRunTime.unboxToBoolean(scala$collection$immutable$Stream$StreamWithFilter$$p.apply(head)));
            Serializable serializable = new Serializable(f$3, tail) {

                public final Stream apply()
                {
                    return $outer._mth1((Stream)tail$1.elem, f$3);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final StreamWithFilter $outer;
                private final Function1 f$3;
                private final ObjectRef tail$1;

                public 
                {
                    if(StreamWithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = StreamWithFilter.this;
                        this.f$3 = f$3;
                        this.tail$1 = tail$1;
                        super();
                        return;
                    }
                }
            }
;
            Object obj = f$3.apply(head);
            cons. 1 = cons..MODULE.;
            return new Cons(obj, serializable);
        }

        public final Stream scala$collection$immutable$Stream$StreamWithFilter$$tailFlatMap$1(Stream coll, Function1 f$4)
        {
            ObjectRef tail = new ObjectRef(coll);
            Object head;
            do
            {
                if(((Stream)tail.elem).isEmpty())
                    return Empty..MODULE.;
                head = ((Stream)tail.elem).head();
                tail.elem = (Stream)((Stream)tail.elem).tail();
            } while(!BoxesRunTime.unboxToBoolean(scala$collection$immutable$Stream$StreamWithFilter$$p.apply(head)));
            return ((GenTraversableOnce)f$4.apply(head)).toStream().append(new Serializable(f$4, tail) {

                public final Stream apply()
                {
                    return $outer._mth1((Stream)tail$2.elem, f$4);
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final StreamWithFilter $outer;
                private final Function1 f$4;
                private final ObjectRef tail$2;

                public 
                {
                    if(StreamWithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = StreamWithFilter.this;
                        this.f$4 = f$4;
                        this.tail$2 = tail$2;
                        super();
                        return;
                    }
                }
            }
);
        }

        public final Function1 scala$collection$immutable$Stream$StreamWithFilter$$p;

        public StreamWithFilter(Function1 p)
        {
            scala$collection$immutable$Stream$StreamWithFilter$$p = p;
            super(Stream.this, p);
        }
    }

    public static class StreamCanBuildFrom extends scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom
    {

        public StreamCanBuildFrom()
        {
            super(Stream$.MODULE$);
        }
    }


    public static Stream range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return Stream$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static Stream tabulate(int i, Function1 function1)
    {
        return Stream$.MODULE$.tabulate(i, function1);
    }

    public static Stream fill(int i, Function0 function0)
    {
        return Stream$.MODULE$.fill(i, function0);
    }

    public static Stream continually(Function0 function0)
    {
        return Stream$.MODULE$.continually(function0);
    }

    public static Stream from(int i)
    {
        return Stream$.MODULE$.from(i);
    }

    public static Stream from(int i, int j)
    {
        return Stream$.MODULE$.from(i, j);
    }

    public static Stream iterate(Object obj, int i, Function1 function1)
    {
        return Stream$.MODULE$.iterate(obj, i, function1);
    }

    public static Stream iterate(Object obj, Function1 function1)
    {
        return Stream$.MODULE$.iterate(obj, function1);
    }

    public static ConsWrapper consWrapper(Function0 function0)
    {
        return Stream$.MODULE$.consWrapper(function0);
    }

    public static Stream empty()
    {
        return Stream$.MODULE$.empty();
    }

    public static CanBuildFrom canBuildFrom()
    {
        return Stream$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return Stream$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return Stream$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return Stream$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return Stream$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return Stream$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return Stream$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return Stream$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return Stream$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return Stream$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return Stream$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return Stream$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return Stream$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return Stream$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return Stream$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return Stream$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return Stream$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return Stream$.MODULE$.empty();
    }

    public boolean scala$collection$LinearSeqOptimized$$super$sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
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

    public Object foldRight(Object z, Function2 f)
    {
        return scala.collection.LinearSeqOptimized.class.foldRight(this, z, f);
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

    public Tuple2 span(Function1 p)
    {
        return scala.collection.LinearSeqOptimized.class.span(this, p);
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
        return Stream$.MODULE$;
    }

    public abstract boolean isEmpty();

    public abstract Object head();

    public abstract boolean tailDefined();

    public Stream append(Function0 rest)
    {
        if(!isEmpty()) goto _L2; else goto _L1
_L1:
        ((GenTraversableOnce)rest.apply()).toStream();
          goto _L3
_L2:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(rest) {

            public final Stream apply()
            {
                return ((Stream)$outer.tail()).append(rest$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Function0 rest$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.rest$1 = rest$1;
                    super();
                    return;
                }
            }
        }
;
        obj = head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
_L3:
        return;
    }

    public Stream force()
    {
        Stream these = this;
        do
        {
            if(these.isEmpty())
                return this;
            these = (Stream)these.tail();
        } while(true);
    }

    public void print()
    {
        print(", ");
    }

    public void print(String sep)
    {
        loop$1(this, "", sep);
    }

    public int length()
    {
        int len = 0;
        Stream left = this;
        do
        {
            if(left.isEmpty())
                return len;
            len++;
            left = (Stream)left.tail();
        } while(true);
    }

    public Object scala$collection$immutable$Stream$$asThat(Object x)
    {
        return x;
    }

    public Stream scala$collection$immutable$Stream$$asStream(Object x)
    {
        return (Stream)x;
    }

    public boolean scala$collection$immutable$Stream$$isStreamBuilder(CanBuildFrom bf)
    {
        return bf.apply(repr()) instanceof StreamBuilder;
    }

    public Stream toStream()
    {
        return this;
    }

    public boolean hasDefiniteSize()
    {
        return loop$2(this);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        if(!isEmpty()) goto _L4; else goto _L3
_L3:
        that.toStream();
          goto _L5
_L4:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(that) {

            public final Stream apply()
            {
                return (Stream)((Stream)$outer.tail()).$plus$plus(that$1, Stream$.MODULE$.canBuildFrom());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final GenTraversableOnce that$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.that$1 = that$1;
                    super();
                    return;
                }
            }
        }
;
        obj = head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
          goto _L5
_L2:
        scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
_L5:
        return;
    }

    public Object $plus$colon(Object elem, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        Serializable serializable;
        serializable = new Serializable() {

            public final Stream apply()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    super();
                    return;
                }
            }
        }
;
        cons. 1 = cons..MODULE.;
        new Cons(elem, serializable);
          goto _L3
_L2:
        scala.collection.SeqLike.class.$plus$colon(this, elem, bf);
_L3:
        return;
    }

    public final Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        if(!isEmpty()) goto _L4; else goto _L3
_L3:
        scala.collection.mutable.WrappedArray wrappedarray;
        wrappedarray = Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            z
        })));
        Stream$ stream$ = Stream$.MODULE$;
        wrappedarray.toStream();
          goto _L5
_L4:
        Serializable serializable;
        serializable = new Serializable(z, op) {

            public final Stream apply()
            {
                return (Stream)((Stream)$outer.tail()).scanLeft(op$1.apply(z$1, $outer.head()), op$1, Stream$.MODULE$.canBuildFrom());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Object z$1;
            private final Function2 op$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    super();
                    return;
                }
            }
        }
;
        cons. 1 = cons..MODULE.;
        new Cons(z, serializable);
          goto _L5
_L2:
        scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
_L5:
        return;
    }

    public final Object map(Function1 f, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        if(!isEmpty()) goto _L4; else goto _L3
_L3:
        Empty..MODULE.;
          goto _L5
_L4:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(f) {

            public final Stream apply()
            {
                Stream stream;
                Function1 function1;
                CanBuildFrom canbuildfrom;
                canbuildfrom = Stream$.MODULE$.canBuildFrom();
                function1 = f$1;
                stream = (Stream)$outer.tail();
                if(!(canbuildfrom.apply(stream.repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
                if(!stream.isEmpty()) goto _L4; else goto _L3
_L3:
                Empty..MODULE.;
                  goto _L5
_L4:
                Object obj1;
                Serializable serializable1;
                serializable1 = stream. new .anonfun.map._cls1(function1);
                obj1 = function1.apply(stream.head());
                cons. 2 = cons..MODULE.;
                new Cons(obj1, serializable1);
                  goto _L5
_L2:
                scala.collection.TraversableLike.class.map(stream, function1, canbuildfrom);
_L5:
                (Stream);
                return;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Function1 f$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
        }
;
        obj = f.apply(head());
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
          goto _L5
_L2:
        scala.collection.TraversableLike.class.map(this, f, bf);
_L5:
        return;
    }

    public final Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        Stream rest;
        for(rest = this; rest.nonEmpty() && !pf.isDefinedAt(rest.head()); rest = (Stream)rest.tail());
        rest.isEmpty() ? Empty..MODULE. : Stream$.MODULE$.collectedTail(rest, pf, bf);
          goto _L3
_L2:
        scala.collection.TraversableLike.class.collect(this, pf, bf);
_L3:
        return;
    }

    public final Object flatMap(Function1 f, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        if(!isEmpty()) goto _L4; else goto _L3
_L3:
        Empty..MODULE.;
          goto _L5
_L4:
        Stream prefix;
        ObjectRef nonEmptyPrefix;
        nonEmptyPrefix = new ObjectRef(this);
        prefix = ((GenTraversableOnce)f.apply(((Stream)nonEmptyPrefix.elem).head())).toStream();
        do
        {
            if(((Stream)nonEmptyPrefix.elem).isEmpty() || !prefix.isEmpty())
                break;
            nonEmptyPrefix.elem = (Stream)((Stream)nonEmptyPrefix.elem).tail();
            if(!((Stream)nonEmptyPrefix.elem).isEmpty())
                prefix = ((GenTraversableOnce)f.apply(((Stream)nonEmptyPrefix.elem).head())).toStream();
        } while(true);
        ((Stream)nonEmptyPrefix.elem).isEmpty() ? Stream$.MODULE$.empty() : prefix.append(new .anonfun.flatMap._cls1(f, nonEmptyPrefix));
          goto _L5
_L2:
        scala.collection.TraversableLike.class.flatMap(this, f, bf);
_L5:
        return;
    }

    public Stream filter(Function1 p)
    {
        Stream rest = this;
        do
        {
            if(rest.isEmpty() || BoxesRunTime.unboxToBoolean(p.apply(rest.head())))
                return ((Stream) (rest.nonEmpty() ? Stream$.MODULE$.filteredTail(rest, p) : Empty..MODULE.));
            rest = (Stream)rest.tail();
        } while(true);
    }

    public final StreamWithFilter withFilter(Function1 p)
    {
        return new StreamWithFilter(p);
    }

    public Iterator iterator()
    {
        return new StreamIterator(this);
    }

    public final void foreach(Function1 f)
    {
        do
        {
            if(isEmpty())
                return;
            f.apply(head());
            this = (Stream)tail();
        } while(true);
    }

    public final Object foldLeft(Object z, Function2 op)
    {
        do
        {
            if(isEmpty())
                return z;
            z = op.apply(z, head());
            this = (Stream)tail();
        } while(true);
    }

    public final Object reduceLeft(Function2 f)
    {
        if(isEmpty())
            throw new UnsupportedOperationException("empty.reduceLeft");
        Object reducedRes = head();
        Stream left = (Stream)tail();
        do
        {
            if(left.isEmpty())
                return reducedRes;
            reducedRes = f.apply(reducedRes, left.head());
            left = (Stream)left.tail();
        } while(true);
    }

    public Tuple2 partition(Function1 p)
    {
        return new Tuple2(filter(new Serializable(p) {

            public final boolean apply(Object x$1)
            {
                return BoxesRunTime.unboxToBoolean(p$2.apply(x$1));
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(v1));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 p$2;

            public 
            {
                this.p$2 = p$2;
                super();
            }
        }
), filterNot(new Serializable(p) {

            public final boolean apply(Object x$2)
            {
                return BoxesRunTime.unboxToBoolean(p$2.apply(x$2));
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(v1));
            }

            public static final long serialVersionUID = 0L;
            private final Function1 p$2;

            public 
            {
                this.p$2 = p$2;
                super();
            }
        }
));
    }

    public final Object zip(GenIterable that, CanBuildFrom bf)
    {
        if(!(bf.apply(repr()) instanceof StreamBuilder)) goto _L2; else goto _L1
_L1:
        if(!isEmpty() && !that.isEmpty()) goto _L4; else goto _L3
_L3:
        Empty..MODULE.;
          goto _L5
_L4:
        Tuple2 tuple2;
        Serializable serializable;
        serializable = new Serializable(that) {

            public final Stream apply()
            {
                return (Stream)((Stream)$outer.tail()).zip((GenIterable)that$2.tail(), Stream$.MODULE$.canBuildFrom());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final GenIterable that$2;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.that$2 = that$2;
                    super();
                    return;
                }
            }
        }
;
        tuple2 = new Tuple2(head(), that.head());
        cons. 1 = cons..MODULE.;
        new Cons(tuple2, serializable);
          goto _L5
_L2:
        scala.collection.IterableLike.class.zip(this, that, bf);
_L5:
        return;
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return zip(Stream$.MODULE$.from(0), bf);
    }

    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
    {
        b.append(start);
        loop$3("", this, b, sep, end);
        return b;
    }

    public String mkString(String sep)
    {
        return mkString("", sep, "");
    }

    public String mkString()
    {
        return mkString("");
    }

    public String mkString(String start, String sep, String end)
    {
        force();
        return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
    }

    public String toString()
    {
        return scala.collection.TraversableOnce.class.mkString(this, (new StringBuilder()).append(stringPrefix()).append("(").toString(), ", ", ")");
    }

    public Tuple2 splitAt(int n)
    {
        return new Tuple2(take(n), drop(n));
    }

    public Stream take(int n)
    {
        if(n > 0 && !isEmpty()) goto _L2; else goto _L1
_L1:
        Stream$ stream$ = Stream$.MODULE$;
        Empty..MODULE.;
          goto _L3
_L2:
        if(n != 1) goto _L5; else goto _L4
_L4:
        Object obj;
        Serializable serializable;
        serializable = new Serializable() {

            public final Stream apply()
            {
                return Stream$.MODULE$.empty();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
;
        obj = head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
          goto _L3
_L5:
        Object obj1;
        Serializable serializable1;
        serializable1 = new Serializable(n) {

            public final Stream apply()
            {
                return ((Stream)$outer.tail()).take(n$1 - 1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final int n$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }
        }
;
        obj1 = head();
        cons. 2 = cons..MODULE.;
        new Cons(obj1, serializable1);
_L3:
        return;
    }

    public final Stream drop(int n)
    {
        do
        {
            if(n <= 0 || isEmpty())
                return this;
            n--;
            this = (Stream)tail();
        } while(true);
    }

    public Stream slice(int from, int until)
    {
        Predef$ predef$ = Predef$.MODULE$;
        int lo = RichInt$.MODULE$.max$extension(from, 0);
        return until > lo && !isEmpty() ? drop(lo).take(until - lo) : Stream$.MODULE$.empty();
    }

    public Stream init()
    {
        if(!isEmpty()) goto _L2; else goto _L1
_L1:
        (Stream)scala.collection.TraversableLike.class.init(this);
          goto _L3
_L2:
        if(!((SeqLike)tail()).isEmpty()) goto _L5; else goto _L4
_L4:
        Empty..MODULE.;
          goto _L3
_L5:
        Object obj;
        Serializable serializable;
        serializable = new Serializable() {

            public final Stream apply()
            {
                return ((Stream)$outer.tail()).init();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    super();
                    return;
                }
            }
        }
;
        obj = head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
_L3:
        return;
    }

    public Stream takeRight(int n)
    {
        Stream these = this;
        Stream lead = drop(n);
        do
        {
            if(lead.isEmpty())
                return these;
            these = (Stream)these.tail();
            lead = (Stream)lead.tail();
        } while(true);
    }

    public Stream takeWhile(Function1 p)
    {
        if(isEmpty() || !BoxesRunTime.unboxToBoolean(p.apply(head()))) goto _L2; else goto _L1
_L1:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(p) {

            public final Stream apply()
            {
                return ((Stream)$outer.tail()).takeWhile(p$3);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Function1 p$3;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.p$3 = p$3;
                    super();
                    return;
                }
            }
        }
;
        obj = head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
          goto _L3
_L2:
        Empty..MODULE.;
_L3:
        return;
    }

    public Stream dropWhile(Function1 p)
    {
        Stream these;
        for(these = this; !these.isEmpty() && BoxesRunTime.unboxToBoolean(p.apply(these.head())); these = (Stream)these.tail());
        return these;
    }

    public Stream distinct()
    {
        return scala$collection$immutable$Stream$$loop$4((Set)Set$.MODULE$.apply(Nil$.MODULE$), this);
    }

    public Object padTo(int len, Object elem, CanBuildFrom bf)
    {
        return (bf.apply(repr()) instanceof StreamBuilder) ? scala$collection$immutable$Stream$$loop$5(len, this, elem) : scala.collection.SeqLike.class.padTo(this, len, elem, bf);
    }

    public Stream reverse()
    {
        ObjectRef result = new ObjectRef(Empty..MODULE.);
        Stream these = this;
        do
        {
            if(these.isEmpty())
                return (Stream)result.elem;
            Serializable serializable = new Serializable(result) {

                public final Stream apply()
                {
                    return (Stream)result$1.elem;
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final ObjectRef result$1;

            public 
            {
                this.result$1 = result$1;
                super();
            }
            }
;
            Stream$ stream$ = Stream$.MODULE$;
            Stream r = (new ConsWrapper(serializable)).colon(these.head());
            r.tail();
            result.elem = r;
            these = (Stream)these.tail();
        } while(true);
    }

    public Stream flatten(Function1 asTraversable)
    {
        return isEmpty() ? Stream$.MODULE$.empty() : scala$collection$immutable$Stream$$flatten1$1(((GenTraversableOnce)asTraversable.apply(head())).seq().toTraversable(), asTraversable);
    }

    public StreamView view()
    {
        return new StreamView() {

            private Stream underlying$lzycompute()
            {
                .anon._cls1 _lcls1 = this;
                JVM INSTR monitorenter ;
                if(!bitmap$0)
                {
                    underlying = (Stream)$outer.repr();
                    bitmap$0 = true;
                }
                this;
                JVM INSTR monitorexit ;
                return underlying;
                _lcls1;
                JVM INSTR monitorexit ;
                throw ;
            }

            public Object force(CanBuildFrom bf)
            {
                return StreamViewLike.class.force(this, bf);
            }

            public StreamViewLike.Transformed newForced(Function0 xs)
            {
                return StreamViewLike.class.newForced(this, xs);
            }

            public StreamViewLike.Transformed newAppended(GenTraversable that)
            {
                return StreamViewLike.class.newAppended(this, that);
            }

            public StreamViewLike.Transformed newMapped(Function1 f)
            {
                return StreamViewLike.class.newMapped(this, f);
            }

            public StreamViewLike.Transformed newFlatMapped(Function1 f)
            {
                return StreamViewLike.class.newFlatMapped(this, f);
            }

            public StreamViewLike.Transformed newFiltered(Function1 p)
            {
                return StreamViewLike.class.newFiltered(this, p);
            }

            public StreamViewLike.Transformed newSliced(SliceInterval _endpoints)
            {
                return StreamViewLike.class.newSliced(this, _endpoints);
            }

            public StreamViewLike.Transformed newDroppedWhile(Function1 p)
            {
                return StreamViewLike.class.newDroppedWhile(this, p);
            }

            public StreamViewLike.Transformed newTakenWhile(Function1 p)
            {
                return StreamViewLike.class.newTakenWhile(this, p);
            }

            public StreamViewLike.Transformed newZipped(GenIterable that)
            {
                return StreamViewLike.class.newZipped(this, that);
            }

            public StreamViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
            {
                return StreamViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
            }

            public StreamViewLike.Transformed newReversed()
            {
                return StreamViewLike.class.newReversed(this);
            }

            public StreamViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
            {
                return StreamViewLike.class.newPatched(this, _from, _patch, _replaced);
            }

            public StreamViewLike.Transformed newPrepended(Object elem)
            {
                return StreamViewLike.class.newPrepended(this, elem);
            }

            public String stringPrefix()
            {
                return StreamViewLike.class.stringPrefix(this);
            }

            public scala.collection.SeqViewLike.Transformed newTaken(int n)
            {
                return scala.collection.SeqViewLike.class.newTaken(this, n);
            }

            public scala.collection.SeqViewLike.Transformed newDropped(int n)
            {
                return scala.collection.SeqViewLike.class.newDropped(this, n);
            }

            public SeqView reverse()
            {
                return scala.collection.SeqViewLike.class.reverse(this);
            }

            public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.patch(this, from, patch, replaced, bf);
            }

            public Object padTo(int len, Object elem, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.padTo(this, len, elem, bf);
            }

            public Object reverseMap(Function1 f, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.reverseMap(this, f, bf);
            }

            public Object updated(int index, Object elem, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.updated(this, index, elem, bf);
            }

            public Object $plus$colon(Object elem, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.$plus$colon(this, elem, bf);
            }

            public Object $colon$plus(Object elem, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.$colon$plus(this, elem, bf);
            }

            public Object union(GenSeq that, CanBuildFrom bf)
            {
                return scala.collection.SeqViewLike.class.union(this, that, bf);
            }

            public SeqView diff(GenSeq that)
            {
                return scala.collection.SeqViewLike.class.diff(this, that);
            }

            public SeqView intersect(GenSeq that)
            {
                return scala.collection.SeqViewLike.class.intersect(this, that);
            }

            public SeqView sorted(Ordering ord)
            {
                return scala.collection.SeqViewLike.class.sorted(this, ord);
            }

            public IterableView drop(int n)
            {
                return scala.collection.IterableViewLike.class.drop(this, n);
            }

            public IterableView take(int n)
            {
                return scala.collection.IterableViewLike.class.take(this, n);
            }

            public Object zip(GenIterable that, CanBuildFrom bf)
            {
                return scala.collection.IterableViewLike.class.zip(this, that, bf);
            }

            public Object zipWithIndex(CanBuildFrom bf)
            {
                return scala.collection.IterableViewLike.class.zipWithIndex(this, bf);
            }

            public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
            {
                return scala.collection.IterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
            }

            public Iterator grouped(int size)
            {
                return scala.collection.IterableViewLike.class.grouped(this, size);
            }

            public Iterator sliding(int size, int step)
            {
                return scala.collection.IterableViewLike.class.sliding(this, size, step);
            }

            public Builder newBuilder()
            {
                return scala.collection.TraversableViewLike.class.newBuilder(this);
            }

            public String viewIdentifier()
            {
                return scala.collection.TraversableViewLike.class.viewIdentifier(this);
            }

            public String viewIdString()
            {
                return scala.collection.TraversableViewLike.class.viewIdString(this);
            }

            public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
            {
                return scala.collection.TraversableViewLike.class.$plus$plus(this, xs, bf);
            }

            public Object map(Function1 f, CanBuildFrom bf)
            {
                return scala.collection.TraversableViewLike.class.map(this, f, bf);
            }

            public Object collect(PartialFunction pf, CanBuildFrom bf)
            {
                return scala.collection.TraversableViewLike.class.collect(this, pf, bf);
            }

            public Object flatMap(Function1 f, CanBuildFrom bf)
            {
                return scala.collection.TraversableViewLike.class.flatMap(this, f, bf);
            }

            public scala.collection.TraversableViewLike.Transformed flatten(Function1 asTraversable)
            {
                return scala.collection.TraversableViewLike.class.flatten(this, asTraversable);
            }

            public TraversableView filter(Function1 p)
            {
                return scala.collection.TraversableViewLike.class.filter(this, p);
            }

            public TraversableView withFilter(Function1 p)
            {
                return scala.collection.TraversableViewLike.class.withFilter(this, p);
            }

            public Tuple2 partition(Function1 p)
            {
                return scala.collection.TraversableViewLike.class.partition(this, p);
            }

            public TraversableView init()
            {
                return scala.collection.TraversableViewLike.class.init(this);
            }

            public TraversableView slice(int from, int until)
            {
                return scala.collection.TraversableViewLike.class.slice(this, from, until);
            }

            public TraversableView dropWhile(Function1 p)
            {
                return scala.collection.TraversableViewLike.class.dropWhile(this, p);
            }

            public TraversableView takeWhile(Function1 p)
            {
                return scala.collection.TraversableViewLike.class.takeWhile(this, p);
            }

            public Tuple2 span(Function1 p)
            {
                return scala.collection.TraversableViewLike.class.span(this, p);
            }

            public Tuple2 splitAt(int n)
            {
                return scala.collection.TraversableViewLike.class.splitAt(this, n);
            }

            public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
            {
                return scala.collection.TraversableViewLike.class.scanLeft(this, z, op, bf);
            }

            public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
            {
                return scala.collection.TraversableViewLike.class.scanRight(this, z, op, bf);
            }

            public Map groupBy(Function1 f)
            {
                return scala.collection.TraversableViewLike.class.groupBy(this, f);
            }

            public Tuple2 unzip(Function1 asPair)
            {
                return scala.collection.TraversableViewLike.class.unzip(this, asPair);
            }

            public Tuple3 unzip3(Function1 asTriple)
            {
                return scala.collection.TraversableViewLike.class.unzip3(this, asTriple);
            }

            public String toString()
            {
                return scala.collection.TraversableViewLike.class.toString(this);
            }

            public String viewToString()
            {
                return scala.collection.GenTraversableViewLike.class.viewToString(this);
            }

            public Seq thisSeq()
            {
                return scala.collection.ViewMkString.class.thisSeq(this);
            }

            public String mkString()
            {
                return scala.collection.ViewMkString.class.mkString(this);
            }

            public String mkString(String sep)
            {
                return scala.collection.ViewMkString.class.mkString(this, sep);
            }

            public String mkString(String start, String sep, String end)
            {
                return scala.collection.ViewMkString.class.mkString(this, start, sep, end);
            }

            public StringBuilder addString(StringBuilder b, String start, String sep, String end)
            {
                return scala.collection.ViewMkString.class.addString(this, b, start, sep, end);
            }

            public GenericCompanion companion()
            {
                return scala.collection.Seq.class.companion(this);
            }

            public Seq seq()
            {
                return scala.collection.Seq.class.seq(this);
            }

            public Seq thisCollection()
            {
                return scala.collection.SeqLike.class.thisCollection(this);
            }

            public Seq toCollection(Object repr)
            {
                return scala.collection.SeqLike.class.toCollection(this, repr);
            }

            public Combiner parCombiner()
            {
                return scala.collection.SeqLike.class.parCombiner(this);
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

            public Object distinct()
            {
                return scala.collection.SeqLike.class.distinct(this);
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

            public int hashCode()
            {
                return scala.collection.GenSeqLike.class.hashCode(this);
            }

            public boolean equals(Object that)
            {
                return scala.collection.GenSeqLike.class.equals(this, that);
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

            public Iterator sliding(int size)
            {
                return scala.collection.IterableLike.class.sliding(this, size);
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

            public Builder genericBuilder()
            {
                return scala.collection.generic.GenericTraversableTemplate.class.genericBuilder(this);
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

            public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
            {
                return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
            }

            public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
            {
                return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
            }

            public Object filterNot(Function1 p)
            {
                return scala.collection.TraversableLike.class.filterNot(this, p);
            }

            public Object scan(Object z, Function2 op, CanBuildFrom cbf)
            {
                return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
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

            public Object sliceWithKnownDelta(int from, int until, int delta)
            {
                return scala.collection.TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
            }

            public Object sliceWithKnownBound(int from, int until)
            {
                return scala.collection.TraversableLike.class.sliceWithKnownBound(this, from, until);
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

            public Stream underlying()
            {
                return bitmap$0 ? underlying : underlying$lzycompute();
            }

            public Iterator iterator()
            {
                return $outer.iterator();
            }

            public int length()
            {
                return $outer.length();
            }

            public Object apply(int idx)
            {
                return $outer.apply(idx);
            }

            public volatile Function1 andThen(Function1 g)
            {
                return andThen(g);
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

            public volatile GenIterable toIterable()
            {
                return toIterable();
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

            public volatile Iterable seq()
            {
                return seq();
            }

            public volatile GenMap groupBy(Function1 f)
            {
                return groupBy(f);
            }

            public volatile Object takeWhile(Function1 p)
            {
                return takeWhile(p);
            }

            public volatile Object dropWhile(Function1 p)
            {
                return dropWhile(p);
            }

            public volatile Object slice(int from, int until)
            {
                return slice(from, until);
            }

            public volatile Object init()
            {
                return init();
            }

            public volatile FilterMonadic withFilter(Function1 p)
            {
                return withFilter(p);
            }

            public volatile Object filter(Function1 p)
            {
                return filter(p);
            }

            public volatile GenTraversable flatten(Function1 asTraversable)
            {
                return flatten(asTraversable);
            }

            public volatile Object take(int n)
            {
                return take(n);
            }

            public volatile TraversableView take(int n)
            {
                return take(n);
            }

            public volatile Object drop(int n)
            {
                return drop(n);
            }

            public volatile TraversableView drop(int n)
            {
                return drop(n);
            }

            public volatile Object sorted(Ordering ord)
            {
                return sorted(ord);
            }

            public volatile Object intersect(GenSeq that)
            {
                return intersect(that);
            }

            public volatile Object diff(GenSeq that)
            {
                return diff(that);
            }

            public volatile Object reverse()
            {
                return reverse();
            }

            public volatile scala.collection.TraversableViewLike.Transformed newDropped(int n)
            {
                return newDropped(n);
            }

            public volatile scala.collection.IterableViewLike.Transformed newDropped(int n)
            {
                return newDropped(n);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newTaken(int n)
            {
                return newTaken(n);
            }

            public volatile scala.collection.IterableViewLike.Transformed newTaken(int n)
            {
                return newTaken(n);
            }

            public volatile scala.collection.SeqViewLike.Transformed newPrepended(Object elem)
            {
                return newPrepended(elem);
            }

            public volatile scala.collection.SeqViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
            {
                return newPatched(_from, _patch, _replaced);
            }

            public volatile scala.collection.SeqViewLike.Transformed newReversed()
            {
                return newReversed();
            }

            public volatile scala.collection.IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
            {
                return newZippedAll(that, _thisElem, _thatElem);
            }

            public volatile scala.collection.SeqViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
            {
                return newZippedAll(that, _thisElem, _thatElem);
            }

            public volatile scala.collection.IterableViewLike.Transformed newZipped(GenIterable that)
            {
                return newZipped(that);
            }

            public volatile scala.collection.SeqViewLike.Transformed newZipped(GenIterable that)
            {
                return newZipped(that);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newTakenWhile(Function1 p)
            {
                return newTakenWhile(p);
            }

            public volatile scala.collection.IterableViewLike.Transformed newTakenWhile(Function1 p)
            {
                return newTakenWhile(p);
            }

            public volatile scala.collection.SeqViewLike.Transformed newTakenWhile(Function1 p)
            {
                return newTakenWhile(p);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newDroppedWhile(Function1 p)
            {
                return newDroppedWhile(p);
            }

            public volatile scala.collection.IterableViewLike.Transformed newDroppedWhile(Function1 p)
            {
                return newDroppedWhile(p);
            }

            public volatile scala.collection.SeqViewLike.Transformed newDroppedWhile(Function1 p)
            {
                return newDroppedWhile(p);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newSliced(SliceInterval _endpoints)
            {
                return newSliced(_endpoints);
            }

            public volatile scala.collection.IterableViewLike.Transformed newSliced(SliceInterval _endpoints)
            {
                return newSliced(_endpoints);
            }

            public volatile scala.collection.SeqViewLike.Transformed newSliced(SliceInterval _endpoints)
            {
                return newSliced(_endpoints);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newFiltered(Function1 p)
            {
                return newFiltered(p);
            }

            public volatile scala.collection.IterableViewLike.Transformed newFiltered(Function1 p)
            {
                return newFiltered(p);
            }

            public volatile scala.collection.SeqViewLike.Transformed newFiltered(Function1 p)
            {
                return newFiltered(p);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newFlatMapped(Function1 f)
            {
                return newFlatMapped(f);
            }

            public volatile scala.collection.IterableViewLike.Transformed newFlatMapped(Function1 f)
            {
                return newFlatMapped(f);
            }

            public volatile scala.collection.SeqViewLike.Transformed newFlatMapped(Function1 f)
            {
                return newFlatMapped(f);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newMapped(Function1 f)
            {
                return newMapped(f);
            }

            public volatile scala.collection.IterableViewLike.Transformed newMapped(Function1 f)
            {
                return newMapped(f);
            }

            public volatile scala.collection.SeqViewLike.Transformed newMapped(Function1 f)
            {
                return newMapped(f);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newAppended(GenTraversable that)
            {
                return newAppended(that);
            }

            public volatile scala.collection.IterableViewLike.Transformed newAppended(GenTraversable that)
            {
                return newAppended(that);
            }

            public volatile scala.collection.SeqViewLike.Transformed newAppended(GenTraversable that)
            {
                return newAppended(that);
            }

            public volatile scala.collection.TraversableViewLike.Transformed newForced(Function0 xs)
            {
                return newForced(xs);
            }

            public volatile scala.collection.IterableViewLike.Transformed newForced(Function0 xs)
            {
                return newForced(xs);
            }

            public volatile scala.collection.SeqViewLike.Transformed newForced(Function0 xs)
            {
                return newForced(xs);
            }

            public volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public volatile Object underlying()
            {
                return underlying();
            }

            private Stream underlying;
            private final Stream $outer;
            private volatile boolean bitmap$0;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    super();
                    scala.Function1.class.$init$(this);
                    scala.PartialFunction.class.$init$(this);
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.TraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.TraversableLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.Traversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.IterableLike.class.$init$(this);
                    scala.collection.Iterable.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.SeqLike.class.$init$(this);
                    scala.collection.Seq.class.$init$(this);
                    scala.collection.ViewMkString.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.TraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.IterableViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.SeqViewLike.class.$init$(this);
                    StreamViewLike.class.$init$(this);
                    return;
                }
            }
        }
;
    }

    public String stringPrefix()
    {
        return "Stream";
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile LinearSeqOptimized tail()
    {
        return (LinearSeqOptimized)tail();
    }

    public volatile Stream tail()
    {
        return (Stream)tail();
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

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile SeqView view()
    {
        return view();
    }

    public volatile GenTraversable flatten(Function1 asTraversable)
    {
        return flatten(asTraversable);
    }

    public volatile Object reverse()
    {
        return reverse();
    }

    public volatile Object distinct()
    {
        return distinct();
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

    public volatile Object init()
    {
        return init();
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile LinearSeqOptimized slice(int from, int until)
    {
        return slice(from, until);
    }

    public final volatile Object drop(int n)
    {
        return drop(n);
    }

    public final volatile LinearSeqOptimized drop(int n)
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

    public final volatile FilterMonadic withFilter(Function1 p)
    {
        return withFilter(p);
    }

    public volatile Object filter(Function1 p)
    {
        return filter(p);
    }

    private final void loop$1(Stream these, String start, String sep$1)
    {
        do
        {
            Console$.MODULE$.print(start);
            if(these.isEmpty())
            {
                Console$.MODULE$.print("empty");
                return;
            }
            Console$.MODULE$.print(these.head());
            start = sep$1;
            these = (Stream)these.tail();
        } while(true);
    }

    private final boolean loop$2(Stream s)
    {
_L5:
        if(!s.isEmpty()) goto _L2; else goto _L1
_L1:
        true;
          goto _L3
_L2:
        if(!s.tailDefined())
            break; /* Loop/switch isn't completed */
        s = (Stream)s.tail();
        if(true) goto _L5; else goto _L4
_L4:
        false;
_L3:
        return;
    }

    private final void loop$3(String pre, Stream these, StringBuilder b$1, String sep$2, String end$1)
    {
label0:
        {
            do
            {
                if(these.isEmpty())
                {
                    b$1.append(end$1);
                    break label0;
                }
                b$1.append(pre).append(these.head());
                if(!these.tailDefined())
                    break;
                these = (Stream)these.tail();
                pre = sep$2;
            } while(true);
            b$1.append(sep$2).append("?").append(end$1);
        }
    }

    public final Stream scala$collection$immutable$Stream$$loop$4(Set seen, Stream rest)
    {
_L5:
        if(!rest.isEmpty()) goto _L2; else goto _L1
_L1:
        rest;
          goto _L3
_L2:
        if(!seen.apply(rest.head()))
            break; /* Loop/switch isn't completed */
        rest = (Stream)rest.tail();
        if(true) goto _L5; else goto _L4
_L4:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(seen, rest) {

            public final Stream apply()
            {
                return $outer.scala$collection$immutable$Stream$$loop$4((Set)seen$1.$plus(rest$2.head()), (Stream)rest$2.tail());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Set seen$1;
            private final Stream rest$2;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.seen$1 = seen$1;
                    this.rest$2 = rest$2;
                    super();
                    return;
                }
            }
        }
;
        obj = rest.head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
_L3:
        return;
    }

    public final Stream scala$collection$immutable$Stream$$loop$5(int len, Stream these, Object elem$1)
    {
        if(!these.isEmpty()) goto _L2; else goto _L1
_L1:
        Serializable serializable;
        serializable = new Serializable(elem$1) {

            public final Object apply()
            {
                return elem$1;
            }

            public static final long serialVersionUID = 0L;
            public final Object elem$1;

            public 
            {
                this.elem$1 = elem$1;
                super();
            }
        }
;
        Stream$ stream$ = Stream$.MODULE$;
        if(len > 0) goto _L4; else goto _L3
_L3:
        Empty..MODULE.;
          goto _L5
_L4:
        Object obj;
        Serializable serializable1;
        serializable1 = new Serializable(len, serializable) {

            public final Stream apply()
            {
                return Stream$.MODULE$.fill(n$2 - 1, elem$2);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final int n$2;
            private final Function0 elem$2;

            public 
            {
                this.n$2 = n$2;
                this.elem$2 = elem$2;
                super();
            }
        }
;
        obj = elem$1;
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable1);
          goto _L5
_L2:
        Object obj1;
        Serializable serializable2;
        serializable2 = new Serializable(elem$1, len, these) {

            public final Stream apply()
            {
                return $outer.scala$collection$immutable$Stream$$loop$5(len$1 - 1, (Stream)these$1.tail(), elem$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Object elem$1;
            private final int len$1;
            private final Stream these$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.elem$1 = elem$1;
                    this.len$1 = len$1;
                    this.these$1 = these$1;
                    super();
                    return;
                }
            }
        }
;
        obj1 = these.head();
        cons. 2 = cons..MODULE.;
        new Cons(obj1, serializable2);
_L5:
        return;
    }

    public final Stream scala$collection$immutable$Stream$$flatten1$1(Traversable t, Function1 asTraversable$1)
    {
        if(!t.isEmpty()) goto _L2; else goto _L1
_L1:
        ((Stream)tail()).flatten(asTraversable$1);
          goto _L3
_L2:
        Object obj;
        Serializable serializable;
        serializable = new Serializable(asTraversable$1, t) {

            public final Stream apply()
            {
                return $outer.scala$collection$immutable$Stream$$flatten1$1((Traversable)t$1.tail(), asTraversable$1);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Stream $outer;
            private final Function1 asTraversable$1;
            private final Traversable t$1;

            public 
            {
                if(Stream.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Stream.this;
                    this.asTraversable$1 = asTraversable$1;
                    this.t$1 = t$1;
                    super();
                    return;
                }
            }
        }
;
        obj = t.head();
        cons. 1 = cons..MODULE.;
        new Cons(obj, serializable);
_L3:
        return;
    }

    public Stream()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
        scala.collection.LinearSeqOptimized.class.$init$(this);
    }

    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$from$1

/* anonymous class */
    public static class .anonfun.from._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return Stream$.MODULE$.from(start$1 + step$1, step$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final int start$1;
        private final int step$1;

            public 
            {
                this.start$1 = start$1;
                this.step$1 = step$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$range$1

/* anonymous class */
    public static class .anonfun.range._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return Stream$.MODULE$.range(num$1.mkNumericOps(start$3).$plus(step$2), end$2, step$2, evidence$1$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Object start$3;
        private final Object end$2;
        private final Object step$2;
        private final Integral evidence$1$1;
        private final Integral num$1;

            public 
            {
                this.start$3 = start$3;
                this.end$2 = end$2;
                this.step$2 = step$2;
                this.evidence$1$1 = evidence$1$1;
                this.num$1 = num$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$iterate$1

/* anonymous class */
    public static class .anonfun.iterate._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return Stream$.MODULE$.iterate(f$6.apply(start$2), f$6);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Object start$2;
        private final Function1 f$6;

            public 
            {
                this.start$2 = start$2;
                this.f$6 = f$6;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$continually$1

/* anonymous class */
    public static class .anonfun.continually._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return Stream$.MODULE$.continually(elem$3);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Function0 elem$3;

            public 
            {
                this.elem$3 = elem$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$filteredTail$1

/* anonymous class */
    public static class .anonfun.filteredTail._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return ((Stream)stream$2.tail()).filter(p$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream stream$2;
        private final Function1 p$1;

            public 
            {
                this.stream$2 = stream$2;
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$collectedTail$1

/* anonymous class */
    public static class .anonfun.collectedTail._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return (Stream)((Stream)stream$1.tail()).collect(pf$1, bf$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Stream stream$1;
        private final PartialFunction pf$1;
        private final CanBuildFrom bf$1;

            public 
            {
                this.stream$1 = stream$1;
                this.pf$1 = pf$1;
                this.bf$1 = bf$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/immutable/Stream$$anonfun$scala$collection$immutable$Stream$$loop$6$1

/* anonymous class */
    public static class .anonfun.scala.collection.immutable.Stream..loop._cls6._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return Stream$.MODULE$.scala$collection$immutable$Stream$$loop$6(i$1 + 1, n$3, f$7);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final int n$3;
        private final Function1 f$7;
        private final int i$1;

            public 
            {
                this.n$3 = n$3;
                this.f$7 = f$7;
                this.i$1 = i$1;
                super();
            }
    }

}
