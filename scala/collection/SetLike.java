// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            IterableLike, GenSetLike, Set, Seq, 
//            GenTraversableOnce, GenSet, Iterator, AbstractIterator, 
//            Iterator$, IndexedSeq

public interface SetLike
    extends IterableLike, GenSetLike, Subtractable
{
    public class SubsetsItr extends AbstractIterator
    {

        public int[] scala$collection$SetLike$SubsetsItr$$idxs()
        {
            return scala$collection$SetLike$SubsetsItr$$idxs;
        }

        private boolean _hasNext()
        {
            return _hasNext;
        }

        private void _hasNext_$eq(boolean x$1)
        {
            _hasNext = x$1;
        }

        public boolean hasNext()
        {
            return _hasNext();
        }

        public Set next()
        {
            Object _tmp = hasNext() ? BoxedUnit.UNIT : Iterator$.MODULE$.empty().next();
            Builder buf = scala$collection$SetLike$SubsetsItr$$$outer().newBuilder();
            int ai[] = scala$collection$SetLike$SubsetsItr$$idxs();
            Predef$ predef$ = Predef$.MODULE$;
            int j = len;
            int ai1[] = (int[])IndexedSeqOptimized.class.slice(new scala.collection.mutable.ArrayOps.ofInt(ai), 0, j);
            Predef$ predef$1 = Predef$.MODULE$;
            IndexedSeqOptimized.class.foreach(new scala.collection.mutable.ArrayOps.ofInt(ai1), new Serializable(buf) {

                public final Builder apply(int idx)
                {
                    return buf$1.$plus$eq($outer.elms.apply(idx));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                private final SubsetsItr $outer;
                private final Builder buf$1;

                public 
                {
                    if(SubsetsItr.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SubsetsItr.this;
                        this.buf$1 = buf$1;
                        super();
                        return;
                    }
                }
            }
);
            Set result = (Set)buf.result();
            int i;
            for(i = len - 1; i >= 0 && scala$collection$SetLike$SubsetsItr$$idxs()[i] == scala$collection$SetLike$SubsetsItr$$idxs()[i + 1] - 1; i--);
            Range range1;
            if(i < 0)
            {
                _hasNext_$eq(false);
            } else
            {
                scala$collection$SetLike$SubsetsItr$$idxs()[i] = scala$collection$SetLike$SubsetsItr$$idxs()[i] + 1;
                int k = i + 1;
                Predef$ predef$2 = Predef$.MODULE$;
                int l = len;
                Range$ range$ = Range$.MODULE$;
                Serializable serializable;
                Range range;
                range1 = new Range(k, l, 1);
                serializable = new Serializable() {

                    public final void apply(int j)
                    {
                        apply$mcVI$sp(j);
                    }

                    public void apply$mcVI$sp(int j)
                    {
                        $outer.idxs()[j] = $outer.idxs()[j - 1] + 1;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply(BoxesRunTime.unboxToInt(v1));
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final SubsetsItr $outer;

                public 
                {
                    if(SubsetsItr.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SubsetsItr.this;
                        super();
                        return;
                    }
                }
                }
;
                range = range1;
                if(range1.validateRangeBoundaries(serializable))
                {
                    int i1 = range.start();
                    int terminal1 = range.terminalElement();
                    int step1 = range.step();
                    for(; i1 != terminal1; i1 += step1)
                        scala$collection$SetLike$SubsetsItr$$idxs()[i1] = scala$collection$SetLike$SubsetsItr$$idxs()[i1 - 1] + 1;

                }
            }
            return result;
        }

        public SetLike scala$collection$SetLike$SubsetsItr$$$outer()
        {
            return $outer;
        }

        public volatile Object next()
        {
            return next();
        }

        public final scala.collection.IndexedSeq scala$collection$SetLike$SubsetsItr$$elms;
        private final int len;
        private final int scala$collection$SetLike$SubsetsItr$$idxs[];
        private boolean _hasNext;
        public final SetLike $outer;

        public SubsetsItr(IndexedSeq elms, int len)
        {
            scala$collection$SetLike$SubsetsItr$$elms = elms;
            this.len = len;
            if(SetLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = SetLike.this;
                super();
                scala$collection$SetLike$SubsetsItr$$idxs = Array$.MODULE$.range(0, len + 1);
                _hasNext = true;
                scala$collection$SetLike$SubsetsItr$$idxs()[len] = elms.size();
                return;
            }
        }
    }


    public abstract Object scala$collection$SetLike$$super$map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Set empty();

    public abstract Builder newBuilder();

    public abstract Combiner parCombiner();

    public abstract Seq toSeq();

    public abstract Buffer toBuffer();

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract boolean contains(Object obj);

    public abstract Set $plus(Object obj);

    public abstract Set $plus(Object obj, Object obj1, Seq seq);

    public abstract Set $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract Set $minus(Object obj);

    public abstract boolean isEmpty();

    public abstract Set union(GenSet genset);

    public abstract Set diff(GenSet genset);

    public abstract Iterator subsets(int i);

    public abstract Iterator subsets();

    public abstract String stringPrefix();

    public abstract String toString();

    // Unreferenced inner class scala/collection/SetLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private IndexedSeq elms()
        {
            return elms;
        }

        private int len()
        {
            return len;
        }

        private void len_$eq(int x$1)
        {
            len = x$1;
        }

        private Iterator itr()
        {
            return itr;
        }

        private void itr_$eq(Iterator x$1)
        {
            itr = x$1;
        }

        public boolean hasNext()
        {
            return len() <= elms().size() || itr().hasNext();
        }

        public Set next()
        {
            if(!itr().hasNext()) goto _L2; else goto _L1
_L1:
            BoxedUnit.UNIT;
              goto _L3
_L2:
            if(len() <= elms().size()) goto _L5; else goto _L4
_L4:
            Iterator$.MODULE$.empty().next();
              goto _L3
_L5:
            itr_$eq($outer. new SubsetsItr(elms(), len()));
            len_$eq(len() + 1);
            BoxedUnit.UNIT;
_L3:
            JVM INSTR pop ;
            return (Set)itr().next();
        }

        public volatile Object next()
        {
            return next();
        }

        private final IndexedSeq elms;
        private int len;
        private Iterator itr;
        private final SetLike $outer;

            public 
            {
                if(SetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SetLike.this;
                    super();
                    elms = toIndexedSeq();
                    len = 0;
                    itr = Iterator$.MODULE$.empty();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/SetLike$$anonfun$$plus$plus$1

/* anonymous class */
    public class .anonfun..plus.plus._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Set apply(Set x$2, Object x$3)
        {
            return x$2.$plus(x$3);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Set)v1, v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
