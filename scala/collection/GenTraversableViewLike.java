// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenTraversableViewLike.scala

package scala.collection;

import scala.Function1;
import scala.Serializable;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.SliceInterval;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            GenTraversable, GenSeq, GenTraversableView, GenTraversableOnce, 
//            TraversableOnce

public interface GenTraversableViewLike
    extends GenTraversable
{
    public interface Forced
        extends Transformed
    {

        public abstract GenSeq forced();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer();
    }

    public interface Sliced
        extends Transformed
    {

        public abstract SliceInterval endpoints();

        public abstract int from();

        public abstract int until();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer();

        // Unreferenced inner class scala/collection/GenTraversableViewLike$Sliced$$anonfun$foreach$1

/* anonymous class */
        public class .anonfun.foreach._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object x)
            {
                if($outer.from() > index$1.elem) goto _L2; else goto _L1
_L1:
                if($outer.until() <= index$1.elem)
                    throw new scala.runtime.NonLocalReturnControl.mcV.sp(nonLocalReturnKey1$1, BoxedUnit.UNIT);
                f$1.apply(x);
                  goto _L3
_L2:
                BoxedUnit.UNIT;
_L3:
                JVM INSTR pop ;
                index$1.elem = index$1.elem + 1;
                return;
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Sliced $outer;
            private final IntRef index$1;
            private final Object nonLocalReturnKey1$1;
            private final Function1 f$1;

                public 
                {
                    if(Sliced.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Sliced.this;
                        this.index$1 = index$1;
                        this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                        this.f$1 = f$1;
                        super();
                        return;
                    }
                }
        }

    }

    public interface Mapped
        extends Transformed
    {

        public abstract Function1 mapping();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$Mapped$$$outer();

        // Unreferenced inner class scala/collection/GenTraversableViewLike$Mapped$$anonfun$foreach$2

/* anonymous class */
        public class .anonfun.foreach._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                return f$2.apply($outer.mapping().apply(x));
            }

            public static final long serialVersionUID = 0L;
            private final Mapped $outer;
            private final Function1 f$2;

                public 
                {
                    if(Mapped.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Mapped.this;
                        this.f$2 = f$2;
                        super();
                        return;
                    }
                }
        }

    }

    public interface Appended
        extends Transformed
    {

        public abstract GenTraversable rest();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$Appended$$$outer();
    }

    public interface Filtered
        extends Transformed
    {

        public abstract Function1 pred();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$Filtered$$$outer();

        // Unreferenced inner class scala/collection/GenTraversableViewLike$Filtered$$anonfun$foreach$4

/* anonymous class */
        public class .anonfun.foreach._cls4 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                return BoxesRunTime.unboxToBoolean($outer.pred().apply(x)) ? f$4.apply(x) : BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Filtered $outer;
            private final Function1 f$4;

                public 
                {
                    if(Filtered.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Filtered.this;
                        this.f$4 = f$4;
                        super();
                        return;
                    }
                }
        }

    }

    public interface EmptyView
        extends Transformed
    {

        public abstract boolean isEmpty();

        public abstract void foreach(Function1 function1);

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$EmptyView$$$outer();
    }

    public interface FlatMapped
        extends Transformed
    {

        public abstract Function1 mapping();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$FlatMapped$$$outer();

        // Unreferenced inner class scala/collection/GenTraversableViewLike$FlatMapped$$anonfun$foreach$3

/* anonymous class */
        public class .anonfun.foreach._cls3 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object x)
            {
                ((GenTraversableOnce)$outer.mapping().apply(x)).seq().foreach(new Serializable() {

                    public final Object apply(Object y)
                    {
        public class .anonfun.foreach._cls3 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object x)
            {
                ((GenTraversableOnce)$outer.mapping().apply(x)).seq().foreach(new Serializable()                         return $outer._fld3.apply(y);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.foreach._cls3 $outer;

                        public 
                        {
                            if(.anonfun.foreach._cls3.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.foreach._cls3.this;
                                super();
                                return;
                            }
                        }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final FlatMapped $outer;
            public final Function1 f$3;

                public 
                {
                    if(FlatMapped.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FlatMapped.this;
                        this.f$3 = f$3;
                        super();
                        return;
                    }
                }
        }

    }

    public interface TakenWhile
        extends Transformed
    {

        public abstract Function1 pred();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$TakenWhile$$$outer();

        // Unreferenced inner class scala/collection/GenTraversableViewLike$TakenWhile$$anonfun$foreach$5

/* anonymous class */
        public class .anonfun.foreach._cls5 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                if(BoxesRunTime.unboxToBoolean($outer.pred().apply(x)))
                    return f$5.apply(x);
                else
                    throw new scala.runtime.NonLocalReturnControl.mcV.sp(nonLocalReturnKey2$1, BoxedUnit.UNIT);
            }

            public static final long serialVersionUID = 0L;
            private final TakenWhile $outer;
            private final Object nonLocalReturnKey2$1;
            private final Function1 f$5;

                public 
                {
                    if(TakenWhile.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = TakenWhile.this;
                        this.nonLocalReturnKey2$1 = nonLocalReturnKey2$1;
                        this.f$5 = f$5;
                        super();
                        return;
                    }
                }
        }

    }

    public interface Transformed
        extends GenTraversableView
    {

        public abstract void foreach(Function1 function1);

        public abstract Object underlying();

        public abstract String viewIdString();

        public abstract String stringPrefix();

        public abstract String toString();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer();
    }

    public interface DroppedWhile
        extends Transformed
    {

        public abstract Function1 pred();

        public abstract void foreach(Function1 function1);

        public abstract String viewIdentifier();

        public abstract GenTraversableViewLike scala$collection$GenTraversableViewLike$DroppedWhile$$$outer();

        // Unreferenced inner class scala/collection/GenTraversableViewLike$DroppedWhile$$anonfun$foreach$6

/* anonymous class */
        public class .anonfun.foreach._cls6 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                if(!go$1.elem && !BoxesRunTime.unboxToBoolean($outer.pred().apply(x)))
                    go$1.elem = true;
                return go$1.elem ? f$6.apply(x) : BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final DroppedWhile $outer;
            private final BooleanRef go$1;
            private final Function1 f$6;

                public 
                {
                    if(DroppedWhile.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = DroppedWhile.this;
                        this.go$1 = go$1;
                        this.f$6 = f$6;
                        super();
                        return;
                    }
                }
        }

    }

    public abstract class Forced.class
    {

        public static void foreach(Forced $this, Function1 f)
        {
            $this.forced().foreach(f);
        }

        public static final String viewIdentifier(Forced $this)
        {
            return "C";
        }

        public static void $init$(Forced forced)
        {
        }
    }

    public abstract class Sliced.class
    {

        public static int from(Sliced $this)
        {
            return $this.endpoints().from();
        }

        public static int until(Sliced $this)
        {
            return $this.endpoints().until();
        }

        public static void foreach(Sliced $this, Function1 f)
        {
            Object obj = new Object();
            IntRef index = new IntRef(0);
            $this.outer().foreach($this. new Serializable(index, obj, f)         public class .anonfun.foreach._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(Object x)
            {
                if($outer.from() > index$1.elem) goto _L2; else goto _L1
_L1:
                if($outer.until() <= index$1.elem)
                    throw new scala.runtime.NonLocalReturnControl.mcV.sp(nonLocalReturnKey1$1, BoxedUnit.UNIT);
                f$1.apply(x);
                  goto _L3
_L2:
                BoxedUnit.UNIT;
_L3:
                JVM INSTR pop ;
                index$1.elem = index$1.elem + 1;
                return;
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Sliced $outer;
            private final IntRef index$1;
            private final Object nonLocalReturnKey1$1;
            private final Function1 f$1;

                public 
                {
                    if(Sliced.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Sliced.this;
                        this.index$1 = index$1;
                        this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                        this.f$1 = f$1;
                        super();
                        return;
                    }
                }
        }
);
            break MISSING_BLOCK_LABEL_57;
            JVM INSTR dup ;
            NonLocalReturnControl nonlocalreturncontrol;
            nonlocalreturncontrol;
            key();
            obj;
            JVM INSTR if_acmpne 58;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_53;
_L2:
            break MISSING_BLOCK_LABEL_58;
            nonlocalreturncontrol.value$mcV$sp();
            return;
            throw nonlocalreturncontrol;
        }

        public static final String viewIdentifier(Sliced $this)
        {
            return "S";
        }

        public static void $init$(Sliced sliced)
        {
        }
    }

    public abstract class Mapped.class
    {

        public static void foreach(Mapped $this, Function1 f)
        {
            $this.outer().foreach($this. new Serializable(f)         public class .anonfun.foreach._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                return f$2.apply($outer.mapping().apply(x));
            }

            public static final long serialVersionUID = 0L;
            private final Mapped $outer;
            private final Function1 f$2;

                public 
                {
                    if(Mapped.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Mapped.this;
                        this.f$2 = f$2;
                        super();
                        return;
                    }
                }
        }
);
        }

        public static final String viewIdentifier(Mapped $this)
        {
            return "M";
        }

        public static void $init$(Mapped mapped)
        {
        }
    }

    public abstract class Appended.class
    {

        public static void foreach(Appended $this, Function1 f)
        {
            $this.outer().foreach(f);
            $this.rest().foreach(f);
        }

        public static final String viewIdentifier(Appended $this)
        {
            return "A";
        }

        public static void $init$(Appended appended)
        {
        }
    }

    public abstract class Filtered.class
    {

        public static void foreach(Filtered $this, Function1 f)
        {
            $this.outer().foreach($this. new Serializable(f)         public class .anonfun.foreach._cls4 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                return BoxesRunTime.unboxToBoolean($outer.pred().apply(x)) ? f$4.apply(x) : BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Filtered $outer;
            private final Function1 f$4;

                public 
                {
                    if(Filtered.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Filtered.this;
                        this.f$4 = f$4;
                        super();
                        return;
                    }
                }
        }
);
        }

        public static final String viewIdentifier(Filtered $this)
        {
            return "F";
        }

        public static void $init$(Filtered filtered)
        {
        }
    }

    public abstract class EmptyView.class
    {

        public static final boolean isEmpty(EmptyView $this)
        {
            return true;
        }

        public static final void foreach(EmptyView emptyview, Function1 function1)
        {
        }

        public static void $init$(EmptyView emptyview)
        {
        }
    }

    public abstract class FlatMapped.class
    {

        public static void foreach(FlatMapped $this, Function1 f)
        {
            $this.outer().foreach($this. new FlatMapped..anonfun.foreach._cls3(f));
        }

        public static final String viewIdentifier(FlatMapped $this)
        {
            return "N";
        }

        public static void $init$(FlatMapped flatmapped)
        {
        }
    }

    public abstract class TakenWhile.class
    {

        public static void foreach(TakenWhile $this, Function1 f)
        {
            Object obj = new Object();
            $this.outer().foreach($this. new Serializable(obj, f)         public class .anonfun.foreach._cls5 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                if(BoxesRunTime.unboxToBoolean($outer.pred().apply(x)))
                    return f$5.apply(x);
                else
                    throw new scala.runtime.NonLocalReturnControl.mcV.sp(nonLocalReturnKey2$1, BoxedUnit.UNIT);
            }

            public static final long serialVersionUID = 0L;
            private final TakenWhile $outer;
            private final Object nonLocalReturnKey2$1;
            private final Function1 f$5;

                public 
                {
                    if(TakenWhile.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = TakenWhile.this;
                        this.nonLocalReturnKey2$1 = nonLocalReturnKey2$1;
                        this.f$5 = f$5;
                        super();
                        return;
                    }
                }
        }
);
            break MISSING_BLOCK_LABEL_45;
            JVM INSTR dup ;
            NonLocalReturnControl nonlocalreturncontrol;
            nonlocalreturncontrol;
            key();
            obj;
            JVM INSTR if_acmpne 46;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_41;
_L2:
            break MISSING_BLOCK_LABEL_46;
            nonlocalreturncontrol.value$mcV$sp();
            return;
            throw nonlocalreturncontrol;
        }

        public static final String viewIdentifier(TakenWhile $this)
        {
            return "T";
        }

        public static void $init$(TakenWhile takenwhile)
        {
        }
    }

    public abstract class Transformed.class
    {

        public static Object underlying(Transformed $this)
        {
            return $this.outer().underlying();
        }

        public static final String viewIdString(Transformed $this)
        {
            return (new StringBuilder()).append($this.outer().viewIdString()).append($this.viewIdentifier()).toString();
        }

        public static String stringPrefix(Transformed $this)
        {
            return $this.outer().stringPrefix();
        }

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

        public static void foreach(DroppedWhile $this, Function1 f)
        {
            BooleanRef go = new BooleanRef(false);
            $this.outer().foreach($this. new Serializable(go, f)         public class .anonfun.foreach._cls6 extends AbstractFunction1
            implements Serializable
        {

            public final Object apply(Object x)
            {
                if(!go$1.elem && !BoxesRunTime.unboxToBoolean($outer.pred().apply(x)))
                    go$1.elem = true;
                return go$1.elem ? f$6.apply(x) : BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final DroppedWhile $outer;
            private final BooleanRef go$1;
            private final Function1 f$6;

                public 
                {
                    if(DroppedWhile.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = DroppedWhile.this;
                        this.go$1 = go$1;
                        this.f$6 = f$6;
                        super();
                        return;
                    }
                }
        }
);
        }

        public static final String viewIdentifier(DroppedWhile $this)
        {
            return "D";
        }

        public static void $init$(DroppedWhile droppedwhile)
        {
        }
    }


    public abstract Object force(CanBuildFrom canbuildfrom);

    public abstract Object underlying();

    public abstract String viewIdentifier();

    public abstract String viewIdString();

    public abstract String viewToString();
}
