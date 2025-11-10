// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenIterableViewLike.scala

package scala.collection;

import scala.Function1;
import scala.Serializable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection:
//            GenIterable, GenTraversableView, GenTraversableViewLike, Iterator, 
//            GenIterableView, GenTraversable, GenSeq, Iterator$

public interface GenIterableViewLike
    extends GenIterable, GenTraversableView
{
    public interface Forced
        extends GenTraversableViewLike.Forced, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Forced$$$outer();
    }

    public interface Sliced
        extends GenTraversableViewLike.Sliced, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Sliced$$$outer();
    }

    public interface Mapped
        extends GenTraversableViewLike.Mapped, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Mapped$$$outer();
    }

    public interface Zipped
        extends Transformed
    {

        public abstract GenIterable other();

        public abstract Iterator iterator();

        public abstract String viewIdentifier();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Zipped$$$outer();
    }

    public interface Appended
        extends GenTraversableViewLike.Appended, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Appended$$$outer();

        // Unreferenced inner class scala/collection/GenIterableViewLike$Appended$$anonfun$iterator$1

/* anonymous class */
        public class .anonfun.iterator._cls1 extends AbstractFunction0
            implements Serializable
        {

            public final GenTraversable apply()
            {
                return $outer.rest();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Appended $outer;

                public 
                {
                    if(Appended.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Appended.this;
                        super();
                        return;
                    }
                }
        }

    }

    public interface Filtered
        extends GenTraversableViewLike.Filtered, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Filtered$$$outer();
    }

    public interface EmptyView
        extends Transformed, GenTraversableViewLike.EmptyView
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$EmptyView$$$outer();
    }

    public interface ZippedAll
        extends Transformed
    {

        public abstract GenIterable other();

        public abstract Object thisElem();

        public abstract Object thatElem();

        public abstract String viewIdentifier();

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$ZippedAll$$$outer();
    }

    public interface FlatMapped
        extends GenTraversableViewLike.FlatMapped, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$FlatMapped$$$outer();
    }

    public interface TakenWhile
        extends GenTraversableViewLike.TakenWhile, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$TakenWhile$$$outer();
    }

    public interface Transformed
        extends GenIterableView, GenTraversableViewLike.Transformed
    {

        public abstract Iterator iterator();

        public abstract void foreach(Function1 function1);

        public abstract String toString();

        public abstract boolean isEmpty();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer();
    }

    public interface DroppedWhile
        extends GenTraversableViewLike.DroppedWhile, Transformed
    {

        public abstract Iterator iterator();

        public abstract GenIterableViewLike scala$collection$GenIterableViewLike$DroppedWhile$$$outer();
    }

    public abstract class Forced.class
    {

        public static Iterator iterator(Forced $this)
        {
            return $this.forced().iterator();
        }

        public static void $init$(Forced forced)
        {
        }
    }

    public abstract class Sliced.class
    {

        public static Iterator iterator(Sliced $this)
        {
            return $this.outer().iterator().slice($this.from(), $this.until());
        }

        public static void $init$(Sliced sliced)
        {
        }
    }

    public abstract class Mapped.class
    {

        public static Iterator iterator(Mapped $this)
        {
            return $this.outer().iterator().map($this.mapping());
        }

        public static void $init$(Mapped mapped)
        {
        }
    }

    public abstract class Zipped.class
    {

        public static Iterator iterator(Zipped $this)
        {
            return $this.outer().iterator().zip($this.other().iterator());
        }

        public static final String viewIdentifier(Zipped $this)
        {
            return "Z";
        }

        public static void $init$(Zipped zipped)
        {
        }
    }

    public abstract class Appended.class
    {

        public static Iterator iterator(Appended $this)
        {
            return $this.outer().iterator().$plus$plus($this. new Serializable()         public class .anonfun.iterator._cls1 extends AbstractFunction0
            implements Serializable
        {

            public final GenTraversable apply()
            {
                return $outer.rest();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Appended $outer;

                public 
                {
                    if(Appended.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Appended.this;
                        super();
                        return;
                    }
                }
        }
);
        }

        public static void $init$(Appended appended)
        {
        }
    }

    public abstract class Filtered.class
    {

        public static Iterator iterator(Filtered $this)
        {
            return $this.outer().iterator().filter($this.pred());
        }

        public static void $init$(Filtered filtered)
        {
        }
    }

    public abstract class EmptyView.class
    {

        public static final Iterator iterator(EmptyView $this)
        {
            return Iterator$.MODULE$.empty();
        }

        public static void $init$(EmptyView emptyview)
        {
        }
    }

    public abstract class ZippedAll.class
    {

        public static final String viewIdentifier(ZippedAll $this)
        {
            return "Z";
        }

        public static Iterator iterator(ZippedAll $this)
        {
            return $this.outer().iterator().zipAll($this.other().iterator(), $this.thisElem(), $this.thatElem());
        }

        public static void $init$(ZippedAll zippedall)
        {
        }
    }

    public abstract class FlatMapped.class
    {

        public static Iterator iterator(FlatMapped $this)
        {
            return $this.outer().iterator().flatMap($this.mapping());
        }

        public static void $init$(FlatMapped flatmapped)
        {
        }
    }

    public abstract class TakenWhile.class
    {

        public static Iterator iterator(TakenWhile $this)
        {
            return $this.outer().iterator().takeWhile($this.pred());
        }

        public static void $init$(TakenWhile takenwhile)
        {
        }
    }

    public abstract class Transformed.class
    {

        public static void foreach(Transformed $this, Function1 f)
        {
            $this.iterator().foreach(f);
        }

        public static String toString(Transformed $this)
        {
            return $this.viewToString();
        }

        public static boolean isEmpty(Transformed $this)
        {
            return !$this.iterator().hasNext();
        }

        public static void $init$(Transformed transformed)
        {
        }
    }

    public abstract class DroppedWhile.class
    {

        public static Iterator iterator(DroppedWhile $this)
        {
            return $this.outer().iterator().dropWhile($this.pred());
        }

        public static void $init$(DroppedWhile droppedwhile)
        {
        }
    }

}
