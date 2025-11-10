// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NondetWordAutom.scala

package scala.util.automata;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.*;
import scala.collection.mutable.Map;
import scala.runtime.*;

/**
 * @deprecated Class NondetWordAutom is deprecated
 */

public abstract class NondetWordAutom
{

    public abstract int nstates();

    public abstract Seq labels();

    public abstract int[] finals();

    public abstract Map[] delta();

    public abstract BitSet[] _mthdefault();

    public final boolean isFinal(int state)
    {
        return finals()[state] > 0;
    }

    public final int finalTag(int state)
    {
        return finals()[state];
    }

    public final boolean containsFinal(BitSet Q)
    {
        return Q.exists(new Serializable() {

            public final boolean apply(int state)
            {
                return $outer.isFinal(state);
            }

            public boolean apply$mcZI$sp(int state)
            {
                return $outer.isFinal(state);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
            }

            public static final long serialVersionUID = 0L;
            public final NondetWordAutom $outer;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public final boolean isEmpty()
    {
        Predef$ predef$ = Predef$.MODULE$;
        return RichInt$.MODULE$.until$extension0(0, nstates()).forall(new Serializable() {

            public final boolean apply(int x)
            {
                return apply$mcZI$sp(x);
            }

            public boolean apply$mcZI$sp(int x)
            {
                return !$outer.isFinal(x);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
            }

            public static final long serialVersionUID = 0L;
            private final NondetWordAutom $outer;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public BitSet next(int q, Object a)
    {
        return (BitSet)delta()[q].getOrElse(a, new Serializable(q) {

            public final BitSet apply()
            {
                return $outer._mthdefault()[q$1];
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final NondetWordAutom $outer;
            private final int q$1;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    this.q$1 = q$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public BitSet next(BitSet Q, Object a)
    {
        return next(Q, ((Function1) (new Serializable(a) {

            public final BitSet apply(int x$1)
            {
                return $outer.next(x$1, a$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final NondetWordAutom $outer;
            private final Object a$1;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    this.a$1 = a$1;
                    super();
                    return;
                }
            }
        }
)));
    }

    public BitSet nextDefault(BitSet Q)
    {
        return next(Q, Predef$.MODULE$.wrapRefArray((Object[])_mthdefault()));
    }

    private BitSet next(BitSet Q, Function1 f)
    {
        return (BitSet)((TraversableOnce)Q.map(f, Set$.MODULE$.canBuildFrom())).foldLeft(BitSet$.MODULE$.empty(), new Serializable() {

            public final BitSet apply(BitSet x$2, BitSet x$3)
            {
                return (BitSet)x$2.$plus$plus(x$3);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((BitSet)v1, (BitSet)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    private IndexedSeq finalStates()
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (IndexedSeq)RichInt$.MODULE$.until$extension0(0, nstates()).filter(new Serializable() {

            public final boolean apply(int state)
            {
                return $outer.isFinal(state);
            }

            public boolean apply$mcZI$sp(int state)
            {
                return $outer.isFinal(state);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
            }

            public static final long serialVersionUID = 0L;
            public final NondetWordAutom $outer;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public String toString()
    {
        String finalString = ((MapLike)Predef$.MODULE$.Map().apply((Seq)finalStates().map(new Serializable() {

            public final Tuple2 apply(int j)
            {
                Integer integer = BoxesRunTime.boxToInteger(j);
                Predef$ predef$2 = Predef$.MODULE$;
                Integer integer1 = BoxesRunTime.boxToInteger($outer.finals()[j]);
                scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
                return new Tuple2(integer, integer1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final NondetWordAutom $outer;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    super();
                    return;
                }
            }
        }
, IndexedSeq$.MODULE$.canBuildFrom()))).toString();
        Predef$ predef$ = Predef$.MODULE$;
        String deltaString = ((TraversableOnce)RichInt$.MODULE$.until$extension0(0, nstates()).map(new Serializable() {

            public final String apply(int i)
            {
                Predef$ predef$2 = Predef$.MODULE$;
                return (new StringOps("   %d->%s\n    _>%s\n")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                    BoxesRunTime.boxToInteger(i), $outer.delta()[i], $outer._mthdefault()[i]
                }))));
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final NondetWordAutom $outer;

            public 
            {
                if(NondetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NondetWordAutom.this;
                    super();
                    return;
                }
            }
        }
, IndexedSeq$.MODULE$.canBuildFrom())).mkString();
        Predef$ predef$1 = Predef$.MODULE$;
        return (new StringOps("[NondetWordAutom  nstates=%d  finals=%s  delta=\n%s")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(nstates()), finalString, deltaString
        }))));
    }

    public NondetWordAutom()
    {
    }
}
