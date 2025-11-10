// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericTraversableTemplate.scala

package scala.collection.generic;

import scala.*;
import scala.collection.*;
import scala.collection.mutable.Builder;
import scala.runtime.*;

// Referenced classes of package scala.collection.generic:
//            HasNewBuilder, GenericCompanion

public interface GenericTraversableTemplate
    extends HasNewBuilder
{

    public abstract void foreach(Function1 function1);

    public abstract Object head();

    public abstract boolean isEmpty();

    public abstract GenericCompanion companion();

    public abstract Builder newBuilder();

    public abstract Builder genericBuilder();

    public abstract Tuple2 unzip(Function1 function1);

    public abstract Tuple3 unzip3(Function1 function1);

    public abstract GenTraversable flatten(Function1 function1);

    public abstract GenTraversable transpose(Function1 function1);

    // Unreferenced inner class scala/collection/generic/GenericTraversableTemplate$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Builder apply()
        {
            return $outer.genericBuilder();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final GenericTraversableTemplate $outer;

            public 
            {
                if(GenericTraversableTemplate.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenericTraversableTemplate.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/generic/GenericTraversableTemplate$$anonfun$unzip$1

/* anonymous class */
    public class .anonfun.unzip._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object xy)
        {
            Tuple2 tuple2_1 = (Tuple2)asPair$1.apply(xy);
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                Object x = tuple2._1();
                Object y = tuple2._2();
                b1$1.$plus$eq(x);
                return b2$1.$plus$eq(y);
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b1$1;
        private final Builder b2$1;
        private final Function1 asPair$1;

            public 
            {
                this.b1$1 = b1$1;
                this.b2$1 = b2$1;
                this.asPair$1 = asPair$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/generic/GenericTraversableTemplate$$anonfun$unzip3$1

/* anonymous class */
    public class .anonfun.unzip3._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object xyz)
        {
            Tuple3 tuple3_1 = (Tuple3)asTriple$1.apply(xyz);
            if(tuple3_1 != null)
            {
                Tuple3 tuple3 = new Tuple3(tuple3_1._1(), tuple3_1._2(), tuple3_1._3());
                Object x = tuple3._1();
                Object y = tuple3._2();
                Object z = tuple3._3();
                b1$2.$plus$eq(x);
                b2$2.$plus$eq(y);
                return b3$1.$plus$eq(z);
            } else
            {
                throw new MatchError(tuple3_1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b1$2;
        private final Builder b2$2;
        private final Builder b3$1;
        private final Function1 asTriple$1;

            public 
            {
                this.b1$2 = b1$2;
                this.b2$2 = b2$2;
                this.b3$1 = b3$1;
                this.asTriple$1 = asTriple$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/generic/GenericTraversableTemplate$$anonfun$flatten$1

/* anonymous class */
    public class .anonfun.flatten._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object xs)
        {
            return (Builder)b$1.$plus$plus$eq(((GenTraversableOnce)asTraversable$1.apply(xs)).seq());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$1;
        private final Function1 asTraversable$1;

            public 
            {
                this.b$1 = b$1;
                this.asTraversable$1 = asTraversable$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/generic/GenericTraversableTemplate$$anonfun$transpose$1

/* anonymous class */
    public class .anonfun.transpose._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object xs)
        {
            IntRef i = new IntRef(0);
            ((GenTraversableOnce)asTraversable$2.apply(xs)).foreach(new Serializable(i) {

                public final void apply(Object x)
                {
    public class .anonfun.transpose._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object xs)
        {
            IntRef i = new IntRef(0);
            ((GenTraversableOnce)asTraversable$2.apply(xs)).foreach(new Serializable(i)                     if(i$1.elem >= $outer._fld1)
                    {
                        throw class.fail._mth1($outer.outer);
                    } else
                    {
                        ((Builder)$outer._fld1.apply(i$1.elem)).$plus$eq(x);
                        i$1.elem = i$1.elem + 1;
                        return;
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final .anonfun.transpose._cls1 $outer;
                private final IntRef i$1;

                    public 
                    {
                        if(.anonfun.transpose._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.transpose._cls1.this;
                            this.i$1 = i$1;
                            super();
                            return;
                        }
                    }
            }
);
            if(i.elem != headSize$1)
                throw class.fail._mth1($outer);
            else
                return;
        }

        public GenericTraversableTemplate scala$collection$generic$GenericTraversableTemplate$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final GenericTraversableTemplate $outer;
        public final int headSize$1;
        public final IndexedSeq bs$1;
        private final Function1 asTraversable$2;

            public 
            {
                if(GenericTraversableTemplate.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenericTraversableTemplate.this;
                    this.headSize$1 = headSize$1;
                    this.bs$1 = bs$1;
                    this.asTraversable$2 = asTraversable$2;
                    super();
                    return;
                }
            }

        private class class
        {

            public static Builder newBuilder(GenericTraversableTemplate $this)
            {
                return $this.companion().newBuilder();
            }

            public static Builder genericBuilder(GenericTraversableTemplate $this)
            {
                return $this.companion().newBuilder();
            }

            private static TraversableOnce sequential(GenericTraversableTemplate $this)
            {
                return ((GenTraversableOnce)$this).seq();
            }

            public static Tuple2 unzip(GenericTraversableTemplate $this, Function1 asPair)
            {
                Builder b1 = $this.genericBuilder();
                Builder b2 = $this.genericBuilder();
                sequential($this).foreach($this. new Serializable(b1, b2, asPair)     public class .anonfun.unzip._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object xy)
        {
            Tuple2 tuple2_1 = (Tuple2)asPair$1.apply(xy);
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                Object x = tuple2._1();
                Object y = tuple2._2();
                b1$1.$plus$eq(x);
                return b2$1.$plus$eq(y);
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b1$1;
        private final Builder b2$1;
        private final Function1 asPair$1;

            public 
            {
                this.b1$1 = b1$1;
                this.b2$1 = b2$1;
                this.asPair$1 = asPair$1;
                super();
            }
    }
);
                return new Tuple2(b1.result(), b2.result());
            }

            public static Tuple3 unzip3(GenericTraversableTemplate $this, Function1 asTriple)
            {
                Builder b1 = $this.genericBuilder();
                Builder b2 = $this.genericBuilder();
                Builder b3 = $this.genericBuilder();
                sequential($this).foreach($this. new Serializable(b1, b2, b3, asTriple)     public class .anonfun.unzip3._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object xyz)
        {
            Tuple3 tuple3_1 = (Tuple3)asTriple$1.apply(xyz);
            if(tuple3_1 != null)
            {
                Tuple3 tuple3 = new Tuple3(tuple3_1._1(), tuple3_1._2(), tuple3_1._3());
                Object x = tuple3._1();
                Object y = tuple3._2();
                Object z = tuple3._3();
                b1$2.$plus$eq(x);
                b2$2.$plus$eq(y);
                return b3$1.$plus$eq(z);
            } else
            {
                throw new MatchError(tuple3_1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b1$2;
        private final Builder b2$2;
        private final Builder b3$1;
        private final Function1 asTriple$1;

            public 
            {
                this.b1$2 = b1$2;
                this.b2$2 = b2$2;
                this.b3$1 = b3$1;
                this.asTriple$1 = asTriple$1;
                super();
            }
    }
);
                return new Tuple3(b1.result(), b2.result(), b3.result());
            }

            public static GenTraversable flatten(GenericTraversableTemplate $this, Function1 asTraversable)
            {
                Builder b = $this.genericBuilder();
                sequential($this).foreach($this. new Serializable(b, asTraversable)     public class .anonfun.flatten._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object xs)
        {
            return (Builder)b$1.$plus$plus$eq(((GenTraversableOnce)asTraversable$1.apply(xs)).seq());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$1;
        private final Function1 asTraversable$1;

            public 
            {
                this.b$1 = b$1;
                this.asTraversable$1 = asTraversable$1;
                super();
            }
    }
);
                return (GenTraversable)b.result();
            }

            public static GenTraversable transpose(GenericTraversableTemplate $this, Function1 asTraversable)
            {
                if($this.isEmpty())
                {
                    return (GenTraversable)$this.genericBuilder().result();
                } else
                {
                    int headSize = ((GenTraversableOnce)asTraversable.apply($this.head())).size();
                    IndexedSeq bs = (IndexedSeq)IndexedSeq$.MODULE$.fill(headSize, $this. new Serializable()     public class .anonfun._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Builder apply()
        {
            return $outer.genericBuilder();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final GenericTraversableTemplate $outer;

            public 
            {
                if(GenericTraversableTemplate.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenericTraversableTemplate.this;
                    super();
                    return;
                }
            }
    }
);
                    sequential($this).foreach($this. new .anonfun.transpose._cls1(headSize, bs, asTraversable));
                    Builder bb = $this.genericBuilder();
                    bs.foreach($this. new Serializable(bb) {

                        public final Builder apply(Builder b)
                        {
                            return bb$1.$plus$eq(b.result());
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Builder)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder bb$1;

            public 
            {
                this.bb$1 = bb$1;
                super();
            }
                    }
);
                    return (GenTraversable)bb.result();
                }
            }

            public static final Nothing$ fail$1(GenericTraversableTemplate $this)
            {
                throw new IllegalArgumentException("transpose requires all collections have the same size");
            }

            public static void $init$(GenericTraversableTemplate generictraversabletemplate)
            {
            }
        }

    }

}
