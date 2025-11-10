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
//            NonLocalReturnControl, Tuple3Zipped, AbstractFunction1, BoxesRunTime, 
//            BoxedUnit, AbstractFunction3

public final class Tuple3Zipped$
{

    public final Object map$extension(Tuple3 $this, Function3 f, CanBuildFrom cbf)
    {
        Object obj = new Object();
        Builder b;
        b = cbf.apply(((TraversableLike)$this._1()).repr());
        Iterator elems2 = ((IterableLike)$this._2()).iterator();
        Iterator elems3 = ((IterableLike)$this._3()).iterator();
        ((TraversableLike)$this._1()).foreach(new Serializable(b, elems2, elems3, f, obj) {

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
);
        b.result();
          goto _L1
        JVM INSTR dup ;
        NonLocalReturnControl nonlocalreturncontrol;
        nonlocalreturncontrol;
        key();
        obj;
        JVM INSTR if_acmpne 112;
           goto _L2 _L3
_L2:
        nonlocalreturncontrol.value();
_L1:
        return;
_L3:
        throw nonlocalreturncontrol;
    }

    public final Object flatMap$extension(Tuple3 $this, Function3 f, CanBuildFrom cbf)
    {
        Object obj = new Object();
        Builder b;
        b = cbf.apply(((TraversableLike)$this._1()).repr());
        Iterator elems2 = ((IterableLike)$this._2()).iterator();
        Iterator elems3 = ((IterableLike)$this._3()).iterator();
        ((TraversableLike)$this._1()).foreach(new Serializable(b, elems2, elems3, f, obj) {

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
);
        b.result();
          goto _L1
        JVM INSTR dup ;
        NonLocalReturnControl nonlocalreturncontrol;
        nonlocalreturncontrol;
        key();
        obj;
        JVM INSTR if_acmpne 112;
           goto _L2 _L3
_L2:
        nonlocalreturncontrol.value();
_L1:
        return;
_L3:
        throw nonlocalreturncontrol;
    }

    public final Tuple3 filter$extension(Tuple3 $this, Function3 f, CanBuildFrom cbf1, CanBuildFrom cbf2, CanBuildFrom cbf3)
    {
        Object obj = new Object();
        Builder b1;
        Builder b2;
        Builder b3;
        b1 = cbf1.apply(((TraversableLike)$this._1()).repr());
        b2 = cbf2.apply(((TraversableLike)$this._2()).repr());
        b3 = cbf3.apply(((TraversableLike)$this._3()).repr());
        Iterator elems2 = ((IterableLike)$this._2()).iterator();
        Iterator elems3 = ((IterableLike)$this._3()).iterator();
        ((TraversableLike)$this._1()).foreach(new Serializable(b1, b2, b3, elems2, elems3, f, obj) {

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
);
        scala$runtime$Tuple3Zipped$$result$1(b1, b2, b3);
          goto _L1
        JVM INSTR dup ;
        NonLocalReturnControl nonlocalreturncontrol;
        nonlocalreturncontrol;
        key();
        obj;
        JVM INSTR if_acmpne 164;
           goto _L2 _L3
_L2:
        (Tuple3)nonlocalreturncontrol.value();
_L1:
        return;
_L3:
        throw nonlocalreturncontrol;
    }

    public final boolean exists$extension(Tuple3 $this, Function3 f)
    {
        Object obj = new Object();
        Iterator elems2 = ((IterableLike)$this._2()).iterator();
        Iterator elems3 = ((IterableLike)$this._3()).iterator();
        ((TraversableLike)$this._1()).foreach(new Serializable(elems2, elems3, f, obj) {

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
);
        false;
          goto _L1
        JVM INSTR dup ;
        NonLocalReturnControl nonlocalreturncontrol;
        nonlocalreturncontrol;
        key();
        obj;
        JVM INSTR if_acmpne 81;
           goto _L2 _L3
_L2:
        nonlocalreturncontrol.value$mcZ$sp();
_L1:
        return;
_L3:
        throw nonlocalreturncontrol;
    }

    public final boolean forall$extension(Tuple3 $this, Function3 f)
    {
        return !exists$extension($this, new Serializable(f) {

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
);
    }

    public final void foreach$extension(Tuple3 $this, Function3 f)
    {
        Object obj = new Object();
        Iterator elems2 = ((IterableLike)$this._2()).iterator();
        Iterator elems3 = ((IterableLike)$this._3()).iterator();
        ((TraversableLike)$this._1()).foreach(new Serializable(elems2, elems3, f, obj) {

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
);
        break MISSING_BLOCK_LABEL_79;
        JVM INSTR dup ;
        NonLocalReturnControl nonlocalreturncontrol;
        nonlocalreturncontrol;
        key();
        obj;
        JVM INSTR if_acmpne 80;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_74;
_L2:
        break MISSING_BLOCK_LABEL_80;
        nonlocalreturncontrol.value$mcV$sp();
        return;
        throw nonlocalreturncontrol;
    }

    public final int hashCode$extension(Tuple3 $this)
    {
        return $this.hashCode();
    }

    public final boolean equals$extension(Tuple3 $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof Tuple3Zipped)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        Tuple3 tuple3 = x$1 != null ? ((Tuple3Zipped)x$1).colls() : null;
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

    public final Tuple3 scala$runtime$Tuple3Zipped$$result$1(Builder b1$1, Builder b2$1, Builder b3$1)
    {
        return new Tuple3(b1$1.result(), b2$1.result(), b3$1.result());
    }

    private Tuple3Zipped$()
    {
    }

    public static final Tuple3Zipped$ MODULE$ = this;

    static 
    {
        new Tuple3Zipped$();
    }
}
