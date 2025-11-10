// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeqOptimized.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection:
//            IndexedSeqLike, GenIterable, GenSeq, Iterator, 
//            AbstractIterator, Iterator$

public interface IndexedSeqOptimized
    extends IndexedSeqLike
{

    public abstract Object scala$collection$IndexedSeqOptimized$$super$reduceLeft(Function2 function2);

    public abstract Object scala$collection$IndexedSeqOptimized$$super$reduceRight(Function2 function2);

    public abstract Object scala$collection$IndexedSeqOptimized$$super$zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object scala$collection$IndexedSeqOptimized$$super$head();

    public abstract Object scala$collection$IndexedSeqOptimized$$super$tail();

    public abstract Object scala$collection$IndexedSeqOptimized$$super$last();

    public abstract Object scala$collection$IndexedSeqOptimized$$super$init();

    public abstract boolean scala$collection$IndexedSeqOptimized$$super$sameElements(GenIterable geniterable);

    public abstract boolean scala$collection$IndexedSeqOptimized$$super$endsWith(GenSeq genseq);

    public abstract boolean isEmpty();

    public abstract void foreach(Function1 function1);

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract Object foldLeft(Object obj, Function2 function2);

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object reduceLeft(Function2 function2);

    public abstract Object reduceRight(Function2 function2);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract Object slice(int i, int j);

    public abstract Object head();

    public abstract Object tail();

    public abstract Object last();

    public abstract Object init();

    public abstract Object take(int i);

    public abstract Object drop(int i);

    public abstract Object takeRight(int i);

    public abstract Object dropRight(int i);

    public abstract Tuple2 splitAt(int i);

    public abstract Object takeWhile(Function1 function1);

    public abstract Object dropWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract int lengthCompare(int i);

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int lastIndexWhere(Function1 function1, int i);

    public abstract Object reverse();

    public abstract Iterator reverseIterator();

    public abstract boolean startsWith(GenSeq genseq, int i);

    public abstract boolean endsWith(GenSeq genseq);

    // Unreferenced inner class scala/collection/IndexedSeqOptimized$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            return 0 < i();
        }

        public Object next()
        {
            if(0 >= i()) goto _L2; else goto _L1
_L1:
            i_$eq(i() - 1);
            $outer.apply(i());
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private int i;
        private final IndexedSeqOptimized $outer;

            public 
            {
                if(IndexedSeqOptimized.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqOptimized.this;
                    super();
                    i = length();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/IndexedSeqOptimized$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$3)
        {
            return !BoxesRunTime.unboxToBoolean(p$3.apply(x$3));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 p$3;

            public 
            {
                this.p$3 = p$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/IndexedSeqOptimized$$anonfun$forall$1

/* anonymous class */
    public class .anonfun.forall._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$1)
        {
            return BoxesRunTime.unboxToBoolean(p$1.apply(x$1));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 p$1;

            public 
            {
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/IndexedSeqOptimized$$anonfun$exists$1

/* anonymous class */
    public class .anonfun.exists._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$2)
        {
            return !BoxesRunTime.unboxToBoolean(p$2.apply(x$2));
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


    // Unreferenced inner class scala/collection/IndexedSeqOptimized$$anonfun$indexWhere$1

/* anonymous class */
    public class .anonfun.indexWhere._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$4)
        {
            return !BoxesRunTime.unboxToBoolean(p$4.apply(x$4));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 p$4;

            public 
            {
                this.p$4 = p$4;
                super();
            }
    }

}
