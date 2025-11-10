// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenSeqViewLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.SliceInterval;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.mutable.ArrayOps;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            GenSeq, GenIterableView, GenIterableViewLike, GenSeqView, 
//            Iterator, Seq, LinearSeqLike, GenTraversableOnce, 
//            TraversableOnce, GenIterable, Iterable, GenTraversable, 
//            LinearSeqOptimized, Iterator$

public interface GenSeqViewLike
    extends GenSeq, GenIterableView
{
    public interface Forced
        extends GenIterableViewLike.Forced, Transformed
    {

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Forced$$$outer();
    }

    public interface Sliced
        extends GenIterableViewLike.Sliced, Transformed
    {

        public abstract int length();

        public abstract Object apply(int i);

        public abstract void foreach(Function1 function1);

        public abstract Iterator iterator();

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Sliced$$$outer();
    }

    public interface Mapped
        extends GenIterableViewLike.Mapped, Transformed
    {

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Mapped$$$outer();
    }

    public interface Zipped
        extends GenIterableViewLike.Zipped, Transformed
    {

        public abstract Seq thatSeq();

        public abstract int length();

        public abstract Tuple2 apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Zipped$$$outer();
    }

    public interface Patched
        extends Transformed
    {

        public abstract int from();

        public abstract GenSeq patch();

        public abstract int replaced();

        public abstract int scala$collection$GenSeqViewLike$Patched$$plen();

        public abstract Iterator iterator();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract String viewIdentifier();

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Patched$$$outer();
    }

    public interface Appended
        extends GenIterableViewLike.Appended, Transformed
    {

        public abstract GenSeq restSeq();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Appended$$$outer();
    }

    public interface Filtered
        extends GenIterableViewLike.Filtered, Transformed
    {

        public abstract int[] index();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Filtered$$$outer();

        // Unreferenced inner class scala/collection/GenSeqViewLike$Filtered$$anonfun$index$2

/* anonymous class */
        public class .anonfun.index._cls2 extends scala.runtime.AbstractFunction1.mcVI.sp
            implements Serializable
        {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                if(BoxesRunTime.unboxToBoolean($outer.pred().apply($outer.outer().apply(i))))
                {
                    arr$1[len$1.elem] = i;
                    len$1.elem = len$1.elem + 1;
                }
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final Filtered $outer;
            public final IntRef len$1;
            public final int arr$1[];

                public 
                {
                    if(Filtered.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Filtered.this;
                        this.len$1 = len$1;
                        this.arr$1 = arr$1;
                        super();
                        return;
                    }
                }
        }

    }

    public interface Reversed
        extends Transformed
    {

        public abstract Iterator iterator();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract String viewIdentifier();

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Reversed$$$outer();

        // Unreferenced inner class scala/collection/GenSeqViewLike$Reversed$$anonfun$createReversedIterator$1

/* anonymous class */
        public class .anonfun.createReversedIterator._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object elem)
            {
                lst$1.elem = ((List)lst$1.elem).$colon$colon(elem);
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectRef lst$1;

                public 
                {
                    this.lst$1 = lst$1;
                    super();
                }
        }

    }

    public interface EmptyView
        extends Transformed, GenIterableViewLike.EmptyView
    {

        public abstract int length();

        public abstract Nothing$ apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$EmptyView$$$outer();
    }

    public interface ZippedAll
        extends GenIterableViewLike.ZippedAll, Transformed
    {

        public abstract Seq thatSeq();

        public abstract int length();

        public abstract Tuple2 apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$ZippedAll$$$outer();
    }

    public interface Prepended
        extends Transformed
    {

        public abstract Object fst();

        public abstract Iterator iterator();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract String viewIdentifier();

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Prepended$$$outer();

        // Unreferenced inner class scala/collection/GenSeqViewLike$Prepended$$anonfun$iterator$1

/* anonymous class */
        public class .anonfun.iterator._cls1 extends AbstractFunction0
            implements Serializable
        {

            public final Iterator apply()
            {
                return $outer.outer().iterator();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Prepended $outer;

                public 
                {
                    if(Prepended.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Prepended.this;
                        super();
                        return;
                    }
                }
        }

    }

    public interface FlatMapped
        extends GenIterableViewLike.FlatMapped, Transformed
    {

        public abstract int[] index();

        public abstract int findRow(int i, int j, int k);

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$FlatMapped$$$outer();

        // Unreferenced inner class scala/collection/GenSeqViewLike$FlatMapped$$anonfun$index$1

/* anonymous class */
        public class .anonfun.index._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
            implements Serializable
        {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                index$1[i + 1] = index$1[i] + ((GenTraversableOnce)$outer.mapping().apply($outer.outer().apply(i))).seq().size();
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final FlatMapped $outer;
            public final int index$1[];

                public 
                {
                    if(FlatMapped.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FlatMapped.this;
                        this.index$1 = index$1;
                        super();
                        return;
                    }
                }
        }

    }

    public interface TakenWhile
        extends GenIterableViewLike.TakenWhile, Transformed
    {

        public abstract int len();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$TakenWhile$$$outer();
    }

    public interface Transformed
        extends GenSeqView, GenIterableViewLike.Transformed
    {

        public abstract int length();

        public abstract Object apply(int i);

        public abstract String toString();

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer();
    }

    public interface DroppedWhile
        extends GenIterableViewLike.DroppedWhile, Transformed
    {

        public abstract int start();

        public abstract int length();

        public abstract Object apply(int i);

        public abstract GenSeqViewLike scala$collection$GenSeqViewLike$DroppedWhile$$$outer();
    }

    public abstract class Forced.class
    {

        public static int length(Forced $this)
        {
            return $this.forced().length();
        }

        public static Object apply(Forced $this, int idx)
        {
            return $this.forced().apply(idx);
        }

        public static void $init$(Forced forced)
        {
        }
    }

    public abstract class Sliced.class
    {

        public static int length(Sliced $this)
        {
            return $this.iterator().size();
        }

        public static Object apply(Sliced $this, int idx)
        {
            if(idx + $this.from() < $this.until())
                return $this.outer().apply(idx + $this.from());
            else
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        }

        public static void foreach(Sliced $this, Function1 f)
        {
            $this.iterator().foreach(f);
        }

        public static Iterator iterator(Sliced $this)
        {
            return $this.outer().iterator().drop($this.from()).take($this.endpoints().width());
        }

        public static void $init$(Sliced sliced)
        {
        }
    }

    public abstract class Mapped.class
    {

        public static int length(Mapped $this)
        {
            return $this.outer().length();
        }

        public static Object apply(Mapped $this, int idx)
        {
            return $this.mapping().apply($this.outer().apply(idx));
        }

        public static void $init$(Mapped mapped)
        {
        }
    }

    public abstract class Zipped.class
    {

        public static Seq thatSeq(Zipped $this)
        {
            return $this.other().seq().toSeq();
        }

        public static int length(Zipped $this)
        {
            return $this.thatSeq().lengthCompare($this.outer().length()) > 0 ? $this.outer().length() : $this.thatSeq().length();
        }

        public static Tuple2 apply(Zipped $this, int idx)
        {
            return new Tuple2($this.outer().apply(idx), $this.thatSeq().apply(idx));
        }

        public static void $init$(Zipped zipped)
        {
        }
    }

    public abstract class Patched.class
    {

        public static int scala$collection$GenSeqViewLike$Patched$$plen(Patched $this)
        {
            return $this.patch().length();
        }

        public static Iterator iterator(Patched $this)
        {
            return $this.outer().iterator().patch($this.from(), $this.patch().iterator(), $this.replaced());
        }

        public static int length(Patched $this)
        {
            return ($this.outer().length() + $this.plen()) - $this.replaced();
        }

        public static Object apply(Patched $this, int idx)
        {
            return idx >= $this.from() ? idx >= $this.from() + $this.plen() ? $this.outer().apply((idx - $this.plen()) + $this.replaced()) : $this.patch().apply(idx - $this.from()) : $this.outer().apply(idx);
        }

        public static final String viewIdentifier(Patched $this)
        {
            return "P";
        }

        public static void $init$(Patched patched)
        {
        }
    }

    public abstract class Appended.class
    {

        public static GenSeq restSeq(Appended $this)
        {
            return $this.rest().toSeq();
        }

        public static int length(Appended $this)
        {
            return $this.outer().length() + $this.restSeq().length();
        }

        public static Object apply(Appended $this, int idx)
        {
            return idx >= $this.outer().length() ? $this.restSeq().apply(idx - $this.outer().length()) : $this.outer().apply(idx);
        }

        public static void $init$(Appended appended)
        {
        }
    }

    public abstract class Filtered.class
    {

        public static int[] index(Filtered $this)
        {
            IntRef len = new IntRef(0);
            int arr[] = new int[$this.outer().length()];
            Predef$ predef$ = Predef$.MODULE$;
            int i = $this.outer().length();
            Range$ range$ = Range$.MODULE$;
            Filtered..anonfun.index._cls2 _lcls2;
            Range range;
            Range range1 = new Range(0, i, 1);
            _lcls2 = $this. new Serializable(len, arr)         public class .anonfun.index._cls2 extends scala.runtime.AbstractFunction1.mcVI.sp
            implements Serializable
        {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                if(BoxesRunTime.unboxToBoolean($outer.pred().apply($outer.outer().apply(i))))
                {
                    arr$1[len$1.elem] = i;
                    len$1.elem = len$1.elem + 1;
                }
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final Filtered $outer;
            public final IntRef len$1;
            public final int arr$1[];

                public 
                {
                    if(Filtered.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Filtered.this;
                        this.len$1 = len$1;
                        this.arr$1 = arr$1;
                        super();
                        return;
                    }
                }
        }
;
            range = range1;
            if(range1.validateRangeBoundaries(_lcls2))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                    if(BoxesRunTime.unboxToBoolean($this.pred().apply($this.outer().apply(i1))))
                    {
                        arr[len.elem] = i1;
                        len.elem = len.elem + 1;
                    }

            }
            Predef$ predef$1 = Predef$.MODULE$;
            return (int[])IndexedSeqOptimized.class.take(new scala.collection.mutable.ArrayOps.ofInt(arr), len.elem);
        }

        public static int length(Filtered $this)
        {
            return $this.index().length;
        }

        public static Object apply(Filtered $this, int idx)
        {
            return $this.outer().apply($this.index()[idx]);
        }

        public static void $init$(Filtered filtered)
        {
        }
    }

    public abstract class Reversed.class
    {

        public static Iterator iterator(Reversed $this)
        {
            return createReversedIterator($this);
        }

        public static int length(Reversed $this)
        {
            return $this.outer().length();
        }

        public static Object apply(Reversed $this, int idx)
        {
            return $this.outer().apply($this.length() - 1 - idx);
        }

        public static final String viewIdentifier(Reversed $this)
        {
            return "R";
        }

        private static Iterator createReversedIterator(Reversed $this)
        {
            ObjectRef lst = new ObjectRef(Nil$.MODULE$);
            $this.outer().foreach($this. new Serializable(lst)         public class .anonfun.createReversedIterator._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object elem)
            {
                lst$1.elem = ((List)lst$1.elem).$colon$colon(elem);
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectRef lst$1;

                public 
                {
                    this.lst$1 = lst$1;
                    super();
                }
        }
);
            return ((List)lst.elem).iterator();
        }

        public static void $init$(Reversed reversed)
        {
        }
    }

    public abstract class EmptyView.class
    {

        public static final int length(EmptyView $this)
        {
            return 0;
        }

        public static final Nothing$ apply(EmptyView $this, int n)
        {
            return (Nothing$)Nil$.MODULE$.apply(n);
        }

        public static void $init$(EmptyView emptyview)
        {
        }
    }

    public abstract class ZippedAll.class
    {

        public static Seq thatSeq(ZippedAll $this)
        {
            return $this.other().seq().toSeq();
        }

        public static int length(ZippedAll $this)
        {
            int i = $this.outer().length();
            Predef$ predef$ = Predef$.MODULE$;
            return RichInt$.MODULE$.max$extension(i, $this.thatSeq().length());
        }

        public static Tuple2 apply(ZippedAll $this, int idx)
        {
            return new Tuple2(idx >= $this.outer().length() ? $this.thisElem() : $this.outer().apply(idx), idx >= $this.thatSeq().length() ? $this.thatElem() : $this.thatSeq().apply(idx));
        }

        public static void $init$(ZippedAll zippedall)
        {
        }
    }

    public abstract class Prepended.class
    {

        public static Iterator iterator(Prepended $this)
        {
            return Iterator$.MODULE$.single($this.fst()).$plus$plus($this. new Serializable()         public class .anonfun.iterator._cls1 extends AbstractFunction0
            implements Serializable
        {

            public final Iterator apply()
            {
                return $outer.outer().iterator();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Prepended $outer;

                public 
                {
                    if(Prepended.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Prepended.this;
                        super();
                        return;
                    }
                }
        }
);
        }

        public static int length(Prepended $this)
        {
            return 1 + $this.outer().length();
        }

        public static Object apply(Prepended $this, int idx)
        {
            return idx != 0 ? $this.outer().apply(idx - 1) : $this.fst();
        }

        public static final String viewIdentifier(Prepended $this)
        {
            return "A";
        }

        public static void $init$(Prepended prepended)
        {
        }
    }

    public abstract class FlatMapped.class
    {

        public static int[] index(FlatMapped $this)
        {
            int index[] = new int[$this.outer().length() + 1];
            index[0] = 0;
            Predef$ predef$ = Predef$.MODULE$;
            int i = $this.outer().length();
            Range$ range$ = Range$.MODULE$;
            FlatMapped..anonfun.index._cls1 _lcls1;
            Range range;
            Range range1 = new Range(0, i, 1);
            _lcls1 = $this. new Serializable(index)         public class .anonfun.index._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
            implements Serializable
        {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                index$1[i + 1] = index$1[i] + ((GenTraversableOnce)$outer.mapping().apply($outer.outer().apply(i))).seq().size();
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final FlatMapped $outer;
            public final int index$1[];

                public 
                {
                    if(FlatMapped.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FlatMapped.this;
                        this.index$1 = index$1;
                        super();
                        return;
                    }
                }
        }
;
            range = range1;
            if(range1.validateRangeBoundaries(_lcls1))
            {
                int i1 = range.start();
                int terminal1 = range.terminalElement();
                int step1 = range.step();
                for(; i1 != terminal1; i1 += step1)
                    index[i1 + 1] = index[i1] + ((GenTraversableOnce)$this.mapping().apply($this.outer().apply(i1))).seq().size();

            }
            return index;
        }

        public static int findRow(FlatMapped $this, int idx, int lo, int hi)
        {
            int mid = (lo + hi) / 2;
            return idx >= $this.index()[mid] ? idx < $this.index()[mid + 1] ? mid : $this.findRow(idx, mid + 1, hi) : $this.findRow(idx, lo, mid - 1);
        }

        public static int length(FlatMapped $this)
        {
            return $this.index()[$this.outer().length()];
        }

        public static Object apply(FlatMapped $this, int idx)
        {
            int row = $this.findRow(idx, 0, $this.outer().length() - 1);
            return ((GenTraversableOnce)$this.mapping().apply($this.outer().apply(row))).seq().toSeq().apply(idx - $this.index()[row]);
        }

        public static void $init$(FlatMapped flatmapped)
        {
        }
    }

    public abstract class TakenWhile.class
    {

        public static int len(TakenWhile $this)
        {
            return $this.outer().prefixLength($this.pred());
        }

        public static int length(TakenWhile $this)
        {
            return $this.len();
        }

        public static Object apply(TakenWhile $this, int idx)
        {
            if(idx < $this.len())
                return $this.outer().apply(idx);
            else
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        }

        public static void $init$(TakenWhile takenwhile)
        {
        }
    }

    public abstract class Transformed.class
    {

        public static String toString(Transformed $this)
        {
            return $this.viewToString();
        }

        public static void $init$(Transformed transformed)
        {
        }
    }

    public abstract class DroppedWhile.class
    {

        public static int start(DroppedWhile $this)
        {
            return $this.outer().prefixLength($this.pred());
        }

        public static int length(DroppedWhile $this)
        {
            return $this.outer().length() - $this.start();
        }

        public static Object apply(DroppedWhile $this, int idx)
        {
            if(idx >= 0)
                return $this.outer().apply(idx + $this.start());
            else
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        }

        public static void $init$(DroppedWhile droppedwhile)
        {
        }
    }

}
