// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple3Zipped.scala

package scala.runtime;

import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.runtime:
//            ZippedTraversable3, Tuple3Zipped$, AbstractFunction1, NonLocalReturnControl, 
//            BoxesRunTime, BoxedUnit, AbstractFunction3

public final class Tuple3Zipped
    implements ZippedTraversable3
{
    public static class Ops
    {

        public Tuple3 x()
        {
            return x;
        }

        public Object invert(scala.Predef..less.colon.less w1, scala.Predef..less.colon.less w2, scala.Predef..less.colon.less w3, CanBuildFrom bf)
        {
            return .MODULE..extension(x(), w1, w2, w3, bf);
        }

        public Tuple3 zipped(Function1 w1, Function1 w2, Function1 w3)
        {
            return .MODULE..extension(x(), w1, w2, w3);
        }

        public int hashCode()
        {
            return .MODULE..extension(x());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(x(), x$1);
        }

        private final Tuple3 x;

        public Ops(Tuple3 x)
        {
            this.x = x;
            super();
        }
    }

    public static class Ops.
    {

        public final Object invert$extension(Tuple3 $this, scala.Predef..less.colon.less w1, scala.Predef..less.colon.less w2, scala.Predef..less.colon.less w3, CanBuildFrom bf)
        {
            Builder buf = bf.apply(w1.apply($this._1()));
            Iterator it1 = ((GenTraversableOnce)w1.apply($this._1())).toIterator();
            Iterator it2 = ((GenTraversableOnce)w2.apply($this._2())).toIterator();
            for(Iterator it3 = ((GenTraversableOnce)w3.apply($this._3())).toIterator(); it1.hasNext() && it2.hasNext() && it3.hasNext(); buf.$plus$eq(new Tuple3(it1.next(), it2.next(), it3.next())));
            return buf.result();
        }

        public final Tuple3 zipped$extension(Tuple3 $this, Function1 w1, Function1 w2, Function1 w3)
        {
            return new Tuple3(w1.apply($this._1()), w2.apply($this._2()), w3.apply($this._3()));
        }

        public final int hashCode$extension(Tuple3 $this)
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(Tuple3 $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof Ops)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            Tuple3 tuple3 = x$1 != null ? ((Ops)x$1).x() : null;
            $this;
            if($this != null) goto _L4; else goto _L3
_L3:
            JVM INSTR pop ;
            if(tuple3 == null) goto _L6; else goto _L5
_L4:
            tuple3;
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


    public static boolean equals$extension(Tuple3 tuple3, Object obj)
    {
        return Tuple3Zipped$.MODULE$.equals$extension(tuple3, obj);
    }

    public static int hashCode$extension(Tuple3 tuple3)
    {
        return Tuple3Zipped$.MODULE$.hashCode$extension(tuple3);
    }

    public static void foreach$extension(Tuple3 tuple3, Function3 function3)
    {
        Tuple3Zipped$.MODULE$.foreach$extension(tuple3, function3);
    }

    public static boolean forall$extension(Tuple3 tuple3, Function3 function3)
    {
        return Tuple3Zipped$.MODULE$.forall$extension(tuple3, function3);
    }

    public static boolean exists$extension(Tuple3 tuple3, Function3 function3)
    {
        return Tuple3Zipped$.MODULE$.exists$extension(tuple3, function3);
    }

    public static Tuple3 filter$extension(Tuple3 tuple3, Function3 function3, CanBuildFrom canbuildfrom, CanBuildFrom canbuildfrom1, CanBuildFrom canbuildfrom2)
    {
        return Tuple3Zipped$.MODULE$.filter$extension(tuple3, function3, canbuildfrom, canbuildfrom1, canbuildfrom2);
    }

    public static Object flatMap$extension(Tuple3 tuple3, Function3 function3, CanBuildFrom canbuildfrom)
    {
        return Tuple3Zipped$.MODULE$.flatMap$extension(tuple3, function3, canbuildfrom);
    }

    public static Object map$extension(Tuple3 tuple3, Function3 function3, CanBuildFrom canbuildfrom)
    {
        return Tuple3Zipped$.MODULE$.map$extension(tuple3, function3, canbuildfrom);
    }

    public Tuple3 colls()
    {
        return colls;
    }

    public Object map(Function3 f, CanBuildFrom cbf)
    {
        return Tuple3Zipped$.MODULE$.map$extension(colls(), f, cbf);
    }

    public Object flatMap(Function3 f, CanBuildFrom cbf)
    {
        return Tuple3Zipped$.MODULE$.flatMap$extension(colls(), f, cbf);
    }

    public Tuple3 filter(Function3 f, CanBuildFrom cbf1, CanBuildFrom cbf2, CanBuildFrom cbf3)
    {
        return Tuple3Zipped$.MODULE$.filter$extension(colls(), f, cbf1, cbf2, cbf3);
    }

    public boolean exists(Function3 f)
    {
        return Tuple3Zipped$.MODULE$.exists$extension(colls(), f);
    }

    public boolean forall(Function3 f)
    {
        return Tuple3Zipped$.MODULE$.forall$extension(colls(), f);
    }

    public void foreach(Function3 f)
    {
        Tuple3Zipped$.MODULE$.foreach$extension(colls(), f);
    }

    public int hashCode()
    {
        return Tuple3Zipped$.MODULE$.hashCode$extension(colls());
    }

    public boolean equals(Object x$1)
    {
        return Tuple3Zipped$.MODULE$.equals$extension(colls(), x$1);
    }

    public Tuple3Zipped(Tuple3 colls)
    {
        this.colls = colls;
        super();
    }

    private final Tuple3 colls;

    // Unreferenced inner class scala/runtime/Tuple3Zipped$$anonfun$map$extension$1

/* anonymous class */
    public static class .anonfun.map.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object el1)
        {
            if(elems2$1.hasNext() && elems3$1.hasNext())
                return b$1.$plus$eq(f$1.apply(el1, elems2$1.next(), elems3$1.next()));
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
        private final Iterator elems3$1;
        private final Function3 f$1;
        private final Object nonLocalReturnKey1$1;

            public 
            {
                this.b$1 = b$1;
                this.elems2$1 = elems2$1;
                this.elems3$1 = elems3$1;
                this.f$1 = f$1;
                this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple3Zipped$$anonfun$filter$extension$1

/* anonymous class */
    public static class .anonfun.filter.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object el1)
        {
            if(!elems2$3.hasNext() || !elems3$3.hasNext()) goto _L2; else goto _L1
_L1:
            Object el2;
            Object el3;
            el2 = elems2$3.next();
            el3 = elems3$3.next();
            if(!BoxesRunTime.unboxToBoolean(f$3.apply(el1, el2, el3))) goto _L4; else goto _L3
_L3:
            b1$1.$plus$eq(el1);
            b2$1.$plus$eq(el2);
            b3$1.$plus$eq(el3);
              goto _L5
_L4:
            BoxedUnit.UNIT;
_L5:
            return;
_L2:
            throw new NonLocalReturnControl(nonLocalReturnKey3$1, Tuple3Zipped$.MODULE$.scala$runtime$Tuple3Zipped$$result$1(b1$1, b2$1, b3$1));
        }

        public static final long serialVersionUID = 0L;
        private final Builder b1$1;
        private final Builder b2$1;
        private final Builder b3$1;
        private final Iterator elems2$3;
        private final Iterator elems3$3;
        private final Function3 f$3;
        private final Object nonLocalReturnKey3$1;

            public 
            {
                this.b1$1 = b1$1;
                this.b2$1 = b2$1;
                this.b3$1 = b3$1;
                this.elems2$3 = elems2$3;
                this.elems3$3 = elems3$3;
                this.f$3 = f$3;
                this.nonLocalReturnKey3$1 = nonLocalReturnKey3$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple3Zipped$$anonfun$exists$extension$1

/* anonymous class */
    public static class .anonfun.exists.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object el1)
        {
            if(elems2$4.hasNext() && elems3$4.hasNext())
            {
                if(BoxesRunTime.unboxToBoolean(f$4.apply(el1, elems2$4.next(), elems3$4.next())))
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
        private final Iterator elems3$4;
        private final Function3 f$4;
        private final Object nonLocalReturnKey4$1;

            public 
            {
                this.elems2$4 = elems2$4;
                this.elems3$4 = elems3$4;
                this.f$4 = f$4;
                this.nonLocalReturnKey4$1 = nonLocalReturnKey4$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple3Zipped$$anonfun$forall$extension$1

/* anonymous class */
    public static class .anonfun.forall.extension._cls1 extends AbstractFunction3
        implements Serializable
    {

        public final boolean apply(Object x, Object y, Object z)
        {
            return !BoxesRunTime.unboxToBoolean(f$5.apply(x, y, z));
        }

        public final volatile Object apply(Object v1, Object v2, Object v3)
        {
            return BoxesRunTime.boxToBoolean(apply(v1, v2, v3));
        }

        public static final long serialVersionUID = 0L;
        private final Function3 f$5;

            public 
            {
                this.f$5 = f$5;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple3Zipped$$anonfun$flatMap$extension$1

/* anonymous class */
    public static class .anonfun.flatMap.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Object el1)
        {
            if(elems2$2.hasNext() && elems3$2.hasNext())
                return (Builder)b$2.$plus$plus$eq((TraversableOnce)f$2.apply(el1, elems2$2.next(), elems3$2.next()));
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
        private final Iterator elems3$2;
        private final Function3 f$2;
        private final Object nonLocalReturnKey2$1;

            public 
            {
                this.b$2 = b$2;
                this.elems2$2 = elems2$2;
                this.elems3$2 = elems3$2;
                this.f$2 = f$2;
                this.nonLocalReturnKey2$1 = nonLocalReturnKey2$1;
                super();
            }
    }


    // Unreferenced inner class scala/runtime/Tuple3Zipped$$anonfun$foreach$extension$1

/* anonymous class */
    public static class .anonfun.foreach.extension._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object el1)
        {
            if(elems2$5.hasNext() && elems3$5.hasNext())
                return f$6.apply(el1, elems2$5.next(), elems3$5.next());
            else
                throw new NonLocalReturnControl.mcV.sp(nonLocalReturnKey5$1, BoxedUnit.UNIT);
        }

        public static final long serialVersionUID = 0L;
        private final Iterator elems2$5;
        private final Iterator elems3$5;
        private final Function3 f$6;
        private final Object nonLocalReturnKey5$1;

            public 
            {
                this.elems2$5 = elems2$5;
                this.elems3$5 = elems3$5;
                this.f$6 = f$6;
                this.nonLocalReturnKey5$1 = nonLocalReturnKey5$1;
                super();
            }
    }

}
