// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableOnce.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Set;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            GenTraversableOnce, Traversable, Iterable, Seq, 
//            Iterator, AbstractIterator, Iterator$, IndexedSeqLike, 
//            GenTraversable

public interface TraversableOnce
    extends GenTraversableOnce
{
    public static class MonadOps
    {

        public TraversableOnce map(Function1 f)
        {
            return trav.toIterator().map(f);
        }

        public TraversableOnce flatMap(Function1 f)
        {
            return trav.toIterator().flatMap(f);
        }

        public Iterator withFilter(Function1 p)
        {
            return trav.toIterator().filter(p);
        }

        public TraversableOnce filter(Function1 p)
        {
            return withFilter(p);
        }

        private final TraversableOnce trav;

        public MonadOps(TraversableOnce trav)
        {
            this.trav = trav;
            super();
        }
    }

    public static class FlattenOps
    {

        public Iterator flatten()
        {
            return new AbstractIterator() {

                private Iterator its()
                {
                    return its;
                }

                private Iterator it()
                {
                    return it;
                }

                private void it_$eq(Iterator x$1)
                {
                    it = x$1;
                }

                public boolean hasNext()
                {
_L5:
                    if(!it().hasNext()) goto _L2; else goto _L1
_L1:
                    true;
                      goto _L3
_L2:
                    if(!its().hasNext())
                        break; /* Loop/switch isn't completed */
                    it_$eq(((GenTraversableOnce)its().next()).toIterator());
                    if(true) goto _L5; else goto _L4
_L4:
                    false;
_L3:
                    return;
                }

                public Object next()
                {
                    return hasNext() ? it().next() : Iterator$.MODULE$.empty().next();
                }

                private final Iterator its;
                private Iterator it;

                public 
                {
                    its = travs.toIterator();
                    it = Iterator$.MODULE$.empty();
                }
            }
;
        }

        public final TraversableOnce scala$collection$TraversableOnce$FlattenOps$$travs;

        public FlattenOps(TraversableOnce travs)
        {
            scala$collection$TraversableOnce$FlattenOps$$travs = travs;
            super();
        }
    }

    public static class OnceCanBuildFrom extends BufferedCanBuildFrom
    {

        public Iterator bufferToColl(ArrayBuffer buff)
        {
            return buff.iterator();
        }

        public Traversable traversableToColl(GenTraversable t)
        {
            return t.seq();
        }

        public volatile TraversableOnce traversableToColl(GenTraversable t)
        {
            return traversableToColl(t);
        }

        public volatile TraversableOnce bufferToColl(ArrayBuffer buff)
        {
            return bufferToColl(buff);
        }

        public OnceCanBuildFrom()
        {
        }
    }

    public static abstract class BufferedCanBuildFrom
        implements CanBuildFrom
    {

        public abstract TraversableOnce bufferToColl(ArrayBuffer arraybuffer);

        public abstract TraversableOnce traversableToColl(GenTraversable gentraversable);

        public Builder newIterator()
        {
            return (new ArrayBuffer()).mapResult(new Serializable() {

                public final TraversableOnce apply(ArrayBuffer buff)
                {
                    return $outer.bufferToColl(buff);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((ArrayBuffer)v1);
                }

                public static final long serialVersionUID = 0L;
                private final BufferedCanBuildFrom $outer;

                public 
                {
                    if(BufferedCanBuildFrom.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = BufferedCanBuildFrom.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Builder apply(TraversableOnce from)
        {
            Builder builder;
            if(from instanceof GenericTraversableTemplate)
                builder = ((GenericTraversableTemplate)from).genericBuilder().mapResult(new Serializable() {

                    public final TraversableOnce apply(Traversable x0$1)
                    {
                        return $outer.traversableToColl(x0$1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Traversable)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final BufferedCanBuildFrom $outer;

                public 
                {
                    if(BufferedCanBuildFrom.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = BufferedCanBuildFrom.this;
                        super();
                        return;
                    }
                }
                }
);
            else
                builder = newIterator();
            return builder;
        }

        public Builder apply()
        {
            return newIterator();
        }

        public volatile Builder apply(Object from)
        {
            return apply((TraversableOnce)from);
        }

        public BufferedCanBuildFrom()
        {
        }
    }

    public static class ForceImplicitAmbiguity
    {

        public ForceImplicitAmbiguity()
        {
        }
    }


    public abstract void foreach(Function1 function1);

    public abstract boolean isEmpty();

    public abstract boolean hasDefiniteSize();

    public abstract TraversableOnce seq();

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract List reversed();

    public abstract int size();

    public abstract boolean nonEmpty();

    public abstract int count(Function1 function1);

    public abstract Option collectFirst(PartialFunction partialfunction);

    public abstract Object $div$colon(Object obj, Function2 function2);

    public abstract Object $colon$bslash(Object obj, Function2 function2);

    public abstract Object foldLeft(Object obj, Function2 function2);

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object reduceLeft(Function2 function2);

    public abstract Object reduceRight(Function2 function2);

    public abstract Option reduceLeftOption(Function2 function2);

    public abstract Option reduceRightOption(Function2 function2);

    public abstract Object reduce(Function2 function2);

    public abstract Option reduceOption(Function2 function2);

    public abstract Object fold(Object obj, Function2 function2);

    public abstract Object aggregate(Object obj, Function2 function2, Function2 function2_1);

    public abstract Object sum(Numeric numeric);

    public abstract Object product(Numeric numeric);

    public abstract Object min(Ordering ordering);

    public abstract Object max(Ordering ordering);

    public abstract Object maxBy(Function1 function1, Ordering ordering);

    public abstract Object minBy(Function1 function1, Ordering ordering);

    public abstract void copyToBuffer(Buffer buffer);

    public abstract void copyToArray(Object obj, int i);

    public abstract void copyToArray(Object obj);

    public abstract Object toArray(ClassTag classtag);

    public abstract Traversable toTraversable();

    public abstract List toList();

    public abstract Iterable toIterable();

    public abstract Seq toSeq();

    public abstract IndexedSeq toIndexedSeq();

    public abstract Buffer toBuffer();

    public abstract Set toSet();

    public abstract Vector toVector();

    public abstract Object to(CanBuildFrom canbuildfrom);

    public abstract Map toMap(scala.Predef..less.colon.less less1);

    public abstract String mkString(String s, String s1, String s2);

    public abstract String mkString(String s);

    public abstract String mkString();

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2);

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s);

    public abstract StringBuilder addString(StringBuilder stringbuilder);

    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$sum$1

/* anonymous class */
    public class .anonfun.sum._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return num$1.plus(x, y);
        }

        public static final long serialVersionUID = 0L;
        private final Numeric num$1;

            public 
            {
                this.num$1 = num$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$min$1

/* anonymous class */
    public class .anonfun.min._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$1.lteq(x, y) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Ordering cmp$1;

            public 
            {
                this.cmp$1 = cmp$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$max$1

/* anonymous class */
    public class .anonfun.max._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$2.gteq(x, y) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Ordering cmp$2;

            public 
            {
                this.cmp$2 = cmp$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$size$1

/* anonymous class */
    public class .anonfun.size._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            result$1.elem = result$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final IntRef result$1;

            public 
            {
                this.result$1 = result$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$count$1

/* anonymous class */
    public class .anonfun.count._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            if(BoxesRunTime.unboxToBoolean(p$1.apply(x)))
                cnt$1.elem = cnt$1.elem + 1;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final IntRef cnt$1;
        private final Function1 p$1;

            public 
            {
                this.cnt$1 = cnt$1;
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$maxBy$1

/* anonymous class */
    public class .anonfun.maxBy._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$3.gteq(f$1.apply(x), f$1.apply(y)) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;
        private final Ordering cmp$3;

            public 
            {
                this.f$1 = f$1;
                this.cmp$3 = cmp$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$minBy$1

/* anonymous class */
    public class .anonfun.minBy._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return cmp$4.lteq(f$2.apply(x), f$2.apply(y)) ? x : y;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$2;
        private final Ordering cmp$4;

            public 
            {
                this.f$2 = f$2;
                this.cmp$4 = cmp$4;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$toMap$1

/* anonymous class */
    public class .anonfun.toMap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object x)
        {
            return b$1.$plus$eq(ev$1.apply(x));
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$1;
        private final scala.Predef..less.colon.less ev$1;

            public 
            {
                this.b$1 = b$1;
                this.ev$1 = ev$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$product$1

/* anonymous class */
    public class .anonfun.product._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return num$2.times(x, y);
        }

        public static final long serialVersionUID = 0L;
        private final Numeric num$2;

            public 
            {
                this.num$2 = num$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$reversed$1

/* anonymous class */
    public class .anonfun.reversed._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x$1)
        {
            elems$1.elem = ((List)elems$1.elem).$colon$colon(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef elems$1;

            public 
            {
                this.elems$1 = elems$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$foldLeft$1

/* anonymous class */
    public class .anonfun.foldLeft._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            result$2.elem = op$1.apply(result$2.elem, x);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef result$2;
        private final Function2 op$1;

            public 
            {
                this.result$2 = result$2;
                this.op$1 = op$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$foldRight$1

/* anonymous class */
    public class .anonfun.foldRight._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return op$2.apply(y, x);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 op$2;

            public 
            {
                this.op$2 = op$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$addString$1

/* anonymous class */
    public class .anonfun.addString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            if(!first$2.elem) goto _L2; else goto _L1
_L1:
            b$2.append(x);
            first$2.elem = false;
            BoxedUnit.UNIT;
              goto _L3
_L2:
            b$2.append(sep$1);
            b$2.append(x);
_L3:
            return;
        }

        public static final long serialVersionUID = 0L;
        private final BooleanRef first$2;
        private final StringBuilder b$2;
        private final String sep$1;

            public 
            {
                this.first$2 = first$2;
                this.b$2 = b$2;
                this.sep$1 = sep$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$reduceLeft$1

/* anonymous class */
    public class .anonfun.reduceLeft._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            if(first$1.elem)
            {
                acc$1.elem = x;
                first$1.elem = false;
            } else
            {
                acc$1.elem = op$3.apply(acc$1.elem, x);
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final BooleanRef first$1;
        private final ObjectRef acc$1;
        private final Function2 op$3;

            public 
            {
                this.first$1 = first$1;
                this.acc$1 = acc$1;
                this.op$3 = op$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$reduceRight$1

/* anonymous class */
    public class .anonfun.reduceRight._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x, Object y)
        {
            return op$4.apply(y, x);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 op$4;

            public 
            {
                this.op$4 = op$4;
                super();
            }
    }


    // Unreferenced inner class scala/collection/TraversableOnce$$anonfun$collectFirst$1

/* anonymous class */
    public class .anonfun.collectFirst._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x)
        {
            if(pf$1.isDefinedAt(x))
                throw new NonLocalReturnControl(nonLocalReturnKey1$1, new Some(pf$1.apply(x)));
            else
                return;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Object nonLocalReturnKey1$1;
        private final PartialFunction pf$1;

            public 
            {
                this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                this.pf$1 = pf$1;
                super();
            }
    }

}
