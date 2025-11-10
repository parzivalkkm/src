// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitSetLike.scala

package scala.collection;

import scala.*;
import scala.collection.immutable.Range;
import scala.collection.mutable.StringBuilder;
import scala.math.Ordering;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            SortedSetLike, Iterator, BitSet, AbstractIterator, 
//            Iterator$, BitSetLike$

public interface BitSetLike
    extends SortedSetLike
{

    public abstract BitSetLike empty();

    public abstract int nwords();

    public abstract long word(int i);

    public abstract BitSetLike fromBitMaskNoCopy(long al[]);

    public abstract long[] toBitMask();

    public abstract int size();

    public abstract Ordering ordering();

    public abstract BitSetLike rangeImpl(Option option, Option option1);

    public abstract Iterator iterator();

    public abstract void foreach(Function1 function1);

    public abstract BitSetLike $bar(BitSet bitset);

    public abstract BitSetLike $amp(BitSet bitset);

    public abstract BitSetLike $amp$tilde(BitSet bitset);

    public abstract BitSetLike $up(BitSet bitset);

    public abstract boolean contains(int i);

    public abstract boolean subsetOf(BitSet bitset);

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2);

    public abstract String stringPrefix();

    // Unreferenced inner class scala/collection/BitSetLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private int current()
        {
            return current;
        }

        private void current_$eq(int x$1)
        {
            current = x$1;
        }

        private int end()
        {
            return end;
        }

        public boolean hasNext()
        {
            for(; current() < end() && !$outer.contains(current()); current_$eq(current() + 1));
            return current() < end();
        }

        public int next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            int r;
            r = current();
            current_$eq(current() + 1);
            r;
              goto _L3
_L2:
            BoxesRunTime.unboxToInt(Iterator$.MODULE$.empty().next());
_L3:
            return;
        }

        public volatile Object next()
        {
            return BoxesRunTime.boxToInteger(next());
        }

        private int current;
        private final int end;
        private final BitSetLike $outer;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    super();
                    current = 0;
                    end = nwords() * BitSetLike$.MODULE$.scala$collection$BitSetLike$$WordLength();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$$up$1

/* anonymous class */
    public class .anonfun..up._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int idx)
        {
            apply$mcVI$sp(idx);
        }

        public void apply$mcVI$sp(int idx)
        {
            words$4[idx] = $outer.word(idx) ^ other$4.word(idx);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final BitSetLike $outer;
        public final long words$4[];
        public final BitSet other$4;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.words$4 = words$4;
                    this.other$4 = other$4;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$$bar$1

/* anonymous class */
    public class .anonfun..bar._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int idx)
        {
            apply$mcVI$sp(idx);
        }

        public void apply$mcVI$sp(int idx)
        {
            words$1[idx] = $outer.word(idx) | other$1.word(idx);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final BitSetLike $outer;
        public final long words$1[];
        public final BitSet other$1;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.words$1 = words$1;
                    this.other$1 = other$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$$amp$1

/* anonymous class */
    public class .anonfun..amp._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int idx)
        {
            apply$mcVI$sp(idx);
        }

        public void apply$mcVI$sp(int idx)
        {
            words$2[idx] = $outer.word(idx) & other$2.word(idx);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final BitSetLike $outer;
        public final long words$2[];
        public final BitSet other$2;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.words$2 = words$2;
                    this.other$2 = other$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$foreach$1

/* anonymous class */
    public class .anonfun.foreach._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            long w = $outer.word(i);
            int j = i * BitSetLike$.MODULE$.scala$collection$BitSetLike$$WordLength();
            Predef$ predef$ = Predef$.MODULE$;
            Range range;
            Serializable serializable;
            Range range1 = RichInt$.MODULE$.until$extension0(j, (i + 1) * BitSetLike$.MODULE$.scala$collection$BitSetLike$$WordLength());
            serializable = new Serializable(w) {

                public final Object apply(int j)
                {
    public class .anonfun.foreach._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            long w = $outer.word(i);
            int j = i * BitSetLike$.MODULE$.scala$collection$BitSetLike$$WordLength();
            Predef$ predef$ = Predef$.MODULE$;
            Range range;
            Serializable serializable;
            Range range1 = RichInt$.MODULE$.until$extension0(j, (i + 1) * BitSetLike$.MODULE$.scala$collection$BitSetLike$$WordLength());
            serializable = new Serializable(w)                     return (w$1 & 1L << j) == 0L ? BoxedUnit.UNIT : $outer._fld1.apply(BoxesRunTime.boxToInteger(j));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                public final .anonfun.foreach._cls1 $outer;
                public final long w$1;

                    public 
                    {
                        if(.anonfun.foreach._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.foreach._cls1.this;
                            this.w$1 = w$1;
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
                {
                    int k = i1;
                    serializable.apply(k);
                }

            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final BitSetLike $outer;
        public final Function1 f$1;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$subsetOf$1

/* anonymous class */
    public class .anonfun.subsetOf._cls1 extends scala.runtime.AbstractFunction1.mcZI.sp
        implements Serializable
    {

        public final boolean apply(int idx)
        {
            return apply$mcZI$sp(idx);
        }

        public boolean apply$mcZI$sp(int idx)
        {
            return ($outer.word(idx) & ~other$5.word(idx)) == 0L;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final BitSetLike $outer;
        private final BitSet other$5;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.other$5 = other$5;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$addString$1

/* anonymous class */
    public class .anonfun.addString._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            if($outer.contains(i))
            {
                sb$1.append((String)pre$1.elem).append(i);
                pre$1.elem = sep$1;
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final BitSetLike $outer;
        public final ObjectRef pre$1;
        public final StringBuilder sb$1;
        public final String sep$1;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.pre$1 = pre$1;
                    this.sb$1 = sb$1;
                    this.sep$1 = sep$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/BitSetLike$$anonfun$$amp$tilde$1

/* anonymous class */
    public class .anonfun..amp.tilde._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int idx)
        {
            apply$mcVI$sp(idx);
        }

        public void apply$mcVI$sp(int idx)
        {
            words$3[idx] = $outer.word(idx) & ~other$3.word(idx);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final BitSetLike $outer;
        public final long words$3[];
        public final BitSet other$3;

            public 
            {
                if(BitSetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BitSetLike.this;
                    this.words$3 = words$3;
                    this.other$3 = other$3;
                    super();
                    return;
                }
            }
    }

}
