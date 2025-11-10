// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple2Zipped.scala

package scala.runtime;

import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.runtime:
//            ZippedTraversable2, Tuple2Zipped$, AbstractFunction1, NonLocalReturnControl, 
//            BoxesRunTime, BoxedUnit, AbstractFunction2

public final class Tuple2Zipped
    implements ZippedTraversable2
{
    public static class Ops
    {

        public Tuple2 x()
        {
            return x;
        }

        public Object invert(scala.Predef..less.colon.less w1, scala.Predef..less.colon.less w2, CanBuildFrom bf)
        {
            return .MODULE..extension(x(), w1, w2, bf);
        }

        public Tuple2 zipped(Function1 w1, Function1 w2)
        {
            return .MODULE..extension(x(), w1, w2);
        }

        public int hashCode()
        {
            return .MODULE..extension(x());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(x(), x$1);
        }

        private final Tuple2 x;

        public Ops(Tuple2 x)
        {
            this.x = x;
            super();
        }
    }

    public static class Ops.
    {

        public final Object invert$extension(Tuple2 $this, scala.Predef..less.colon.less w1, scala.Predef..less.colon.less w2, CanBuildFrom bf)
        {
            Builder buf = bf.apply(w1.apply($this._1()));
            Iterator it1 = ((GenTraversableOnce)w1.apply($this._1())).toIterator();
            for(Iterator it2 = ((GenTraversableOnce)w2.apply($this._2())).toIterator(); it1.hasNext() && it2.hasNext(); buf.$plus$eq(new Tuple2(it1.next(), it2.next())));
            return buf.result();
        }

        public final Tuple2 zipped$extension(Tuple2 $this, Function1 w1, Function1 w2)
        {
            return new Tuple2(w1.apply($this._1()), w2.apply($this._2()));
        }

        public final int hashCode$extension(Tuple2 $this)
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(Tuple2 $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof Ops)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            Tuple2 tuple2 = x$1 != null ? ((Ops)x$1).x() : null;
            $this;
            if($this != null) goto _L4; else goto _L3
_L3:
            JVM INSTR pop ;
            if(tuple2 == null) goto _L6; else goto _L5
_L4:
            tuple2;
            equals();
            JVM INSTR ifeq 61;
               goto _L6 _L5
_L6:
            if(true) goto _L7; else goto _L2
_L5:
            if(true) goto _L2; else goto _L7
_L7:
            true;
              goto _L8
_L2:
            false;
_L8:
            return;
        }

        public static final Ops. MODULE$ = this;

        static 
        {
            new Ops.();
        }

        public Ops.()
        {
        }
    }


    public static boolean equals$extension(Tuple2 tuple2, Object obj)
    {
        return Tuple2Zipped$.MODULE$.equals$extension(tuple2, obj);
    }

    public static int hashCode$extension(Tuple2 tuple2)
    {
        return Tuple2Zipped$.MODULE$.hashCode$extension(tuple2);
    }

    public static void foreach$extension(Tuple2 tuple2, Function2 function2)
    {
        Tuple2Zipped$.MODULE$.foreach$extension(tuple2, function2);
    }

    public static boolean forall$extension(Tuple2 tuple2, Function2 function2)
    {
        return Tuple2Zipped$.MODULE$.forall$extension(tuple2, function2);
    }

    public static boolean exists$extension(Tuple2 tuple2, Function2 function2)
    {
        return Tuple2Zipped$.MODULE$.exists$extension(tuple2, function2);
    }

    public static Tuple2 filter$extension(Tuple2 tuple2, Function2 function2, CanBuildFrom canbuildfrom, CanBuildFrom canbuildfrom1)
    {
        return Tuple2Zipped$.MODULE$.filter$extension(tuple2, function2, canbuildfrom, canbuildfrom1);
    }

    public static Object flatMap$extension(Tuple2 tuple2, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Tuple2Zipped$.MODULE$.flatMap$extension(tuple2, function2, canbuildfrom);
    }

    public static Object map$extension(Tuple2 tuple2, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Tuple2Zipped$.MODULE$.map$extension(tuple2, function2, canbuildfrom);
    }

    public Tuple2 colls()
    {
        return colls;
    }

    public Object map(Function2 f, CanBuildFrom cbf)
    {
        return Tuple2Zipped$.MODULE$.map$extension(colls(), f, cbf);
    }

    public Object flatMap(Function2 f, CanBuildFrom cbf)
    {
        return Tuple2Zipped$.MODULE$.flatMap$extension(colls(), f, cbf);
    }

    public Tuple2 filter(Function2 f, CanBuildFrom cbf1, CanBuildFrom cbf2)
    {
        return Tuple2Zipped$.MODULE$.filter$extension(colls(), f, cbf1, cbf2);
    }

    public boolean exists(Function2 f)
    {
        return Tuple2Zipped$.MODULE$.exists$extension(colls(), f);
    }

    public boolean forall(Function2 f)
    {
        return Tuple2Zipped$.MODULE$.forall$extension(colls(), f);
    }

    public void foreach(Function2 f)
    {
        Tuple2Zipped$.MODULE$.foreach$extension(colls(), f);
    }

    public int hashCode()
    {
        return Tuple2Zipped$.MODULE$.hashCode$extension(colls());
    }

    public boolean equals(Object x$1)
    {
        return Tuple2Zipped$.MODULE$.equals$extension(colls(), x$1);
    }

    public Tuple2Zipped(Tuple2 colls)
    {
        this.colls = colls;
        super();
    }

    private final Tuple2 colls;

    // Unreferenced inner class scala/runtime/Tuple2Zipped$$anonfun$map$extension$1

/* anonymous class */
    public static class .anonfun.map.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object el1)
        {
            if(elems2$1.hasNext())
                return b$1.$plus$eq(f$1.apply(el1, elems2$1.next()));
            else
                throw new NonLocalReturnControl(nonLocalReturnKey1$1, b$1.result());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$1;
        private final Iterator elems2$1;
        private final Function2 f$1;
        private final Object nonLocalReturnKey1$1;

            public 
            {
                this.b$1 = b$1;
                this.elems2$1 = elems2$1;
                this.f$1 = f$1;
                this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple2Zipped$$anonfun$filter$extension$1

/* anonymous class */
    public static class .anonfun.filter.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object el1)
        {
            if(!elems2$3.hasNext()) goto _L2; else goto _L1
_L1:
            Object el2 = elems2$3.next();
            if(!BoxesRunTime.unboxToBoolean(f$3.apply(el1, el2))) goto _L4; else goto _L3
_L3:
            b1$1.$plus$eq(el1);
            b2$1.$plus$eq(el2);
              goto _L5
_L4:
            BoxedUnit.UNIT;
_L5:
            return;
_L2:
            throw new NonLocalReturnControl(nonLocalReturnKey3$1, new Tuple2(b1$1.result(), b2$1.result()));
        }

        public static final long serialVersionUID = 0L;
        private final Builder b1$1;
        private final Builder b2$1;
        private final Iterator elems2$3;
        private final Function2 f$3;
        private final Object nonLocalReturnKey3$1;

            public 
            {
                this.b1$1 = b1$1;
                this.b2$1 = b2$1;
                this.elems2$3 = elems2$3;
                this.f$3 = f$3;
                this.nonLocalReturnKey3$1 = nonLocalReturnKey3$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple2Zipped$$anonfun$exists$extension$1

/* anonymous class */
    public static class .anonfun.exists.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object el1)
        {
            if(elems2$4.hasNext())
            {
                if(BoxesRunTime.unboxToBoolean(f$4.apply(el1, elems2$4.next())))
                    throw new NonLocalReturnControl.mcZ.sp(nonLocalReturnKey4$1, true);
                else
                    return;
            } else
            {
                throw new NonLocalReturnControl.mcZ.sp(nonLocalReturnKey4$1, false);
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Iterator elems2$4;
        private final Function2 f$4;
        private final Object nonLocalReturnKey4$1;

            public 
            {
                this.elems2$4 = elems2$4;
                this.f$4 = f$4;
                this.nonLocalReturnKey4$1 = nonLocalReturnKey4$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple2Zipped$$anonfun$forall$extension$1

/* anonymous class */
    public static class .anonfun.forall.extension._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final boolean apply(Object x, Object y)
        {
            return !BoxesRunTime.unboxToBoolean(f$5.apply(x, y));
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToBoolean(apply(v1, v2));
        }

        public static final long serialVersionUID = 0L;
        private final Function2 f$5;

            public 
            {
                this.f$5 = f$5;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple2Zipped$$anonfun$flatMap$extension$1

/* anonymous class */
    public static class .anonfun.flatMap.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object el1)
        {
            if(elems2$2.hasNext())
                return (Builder)b$2.$plus$plus$eq((TraversableOnce)f$2.apply(el1, elems2$2.next()));
            else
                throw new NonLocalReturnControl(nonLocalReturnKey2$1, b$2.result());
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$2;
        private final Iterator elems2$2;
        private final Function2 f$2;
        private final Object nonLocalReturnKey2$1;

            public 
            {
                this.b$2 = b$2;
                this.elems2$2 = elems2$2;
                this.f$2 = f$2;
                this.nonLocalReturnKey2$1 = nonLocalReturnKey2$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple2Zipped$$anonfun$foreach$extension$1

/* anonymous class */
    public static class .anonfun.foreach.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object el1)
        {
            if(elems2$5.hasNext())
                return f$6.apply(el1, elems2$5.next());
            else
                throw new NonLocalReturnControl.mcV.sp(nonLocalReturnKey5$1, BoxedUnit.UNIT);
        }

        public static final long serialVersionUID = 0L;
        private final Iterator elems2$5;
        private final Function2 f$6;
        private final Object nonLocalReturnKey5$1;

            public 
            {
                this.elems2$5 = elems2$5;
                this.f$6 = f$6;
                this.nonLocalReturnKey5$1 = nonLocalReturnKey5$1;
                super();
            }
    }

}
