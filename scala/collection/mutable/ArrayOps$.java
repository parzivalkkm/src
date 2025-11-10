// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayOps.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            ArrayOps, ArrayBuilder, Builder

public final class ArrayOps$
{

    private ArrayOps$()
    {
    }

    public static final ArrayOps$ MODULE$ = this;

    static 
    {
        new ArrayOps$();
    }

    // Unreferenced inner class scala/collection/mutable/ArrayOps$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ArrayBuilder apply(Object x$1)
        {
            return ArrayOps.class.mkRowBuilder$1($outer);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final ArrayOps $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ArrayOps$$anonfun$flatten$1

/* anonymous class */
    public class anonfun.flatten._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(Object x0$1)
        {
            int i;
            if(x0$1 instanceof IndexedSeq)
                i = ((SeqLike)x0$1).size();
            else
                i = 0;
            return i;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply(v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/mutable/ArrayOps$$anonfun$flatten$2

/* anonymous class */
    public class anonfun.flatten._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final ArrayBuilder apply(Object xs)
        {
            return (ArrayBuilder)b$1.$plus$plus$eq((TraversableOnce)asTrav$1.apply(xs));
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final ArrayBuilder b$1;
        private final Function1 asTrav$1;

            public 
            {
                this.b$1 = b$1;
                this.asTrav$1 = asTrav$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/ArrayOps$$anonfun$transpose$1

/* anonymous class */
    public class anonfun.transpose._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object xs)
        {
            IntRef i = new IntRef(0);
            Predef$.MODULE$.genericArrayOps(asArray$1.apply(xs)).foreach(new Serializable(i) {

                public final void apply(Object x)
                {
    public class anonfun.transpose._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object xs)
        {
            IntRef i = new IntRef(0);
            Predef$.MODULE$.genericArrayOps(asArray$1.apply(xs)).foreach(new Serializable(i)                     $outer._fld1[i$1.elem].$plus$eq(x);
                    i$1.elem = i$1.elem + 1;
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final anonfun.transpose._cls1 $outer;
                private final IntRef i$1;

                    public 
                    {
                        if(anonfun.transpose._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.transpose._cls1.this;
                            this.i$1 = i$1;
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
        public final ArrayBuilder bs$1[];
        private final Function1 asArray$1;

            public 
            {
                this.bs$1 = bs$1;
                this.asArray$1 = asArray$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/ArrayOps$$anonfun$transpose$2

/* anonymous class */
    public class anonfun.transpose._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(ArrayBuilder b)
        {
            return bb$1.$plus$eq(b.result());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((ArrayBuilder)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder bb$1;

            public 
            {
                this.bb$1 = bb$1;
                super();
            }
    }

}
