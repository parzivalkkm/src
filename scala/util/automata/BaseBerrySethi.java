// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseBerrySethi.scala

package scala.util.automata;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.immutable.*;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.util.regexp.Base;

/**
 * @deprecated Class BaseBerrySethi is deprecated
 */

public abstract class BaseBerrySethi
{

    public abstract Base lang();

    public int pos()
    {
        return pos;
    }

    public void pos_$eq(int x$1)
    {
        pos = x$1;
    }

    public HashMap follow()
    {
        return follow;
    }

    public void follow_$eq(HashMap x$1)
    {
        follow = x$1;
    }

    public int finalTag()
    {
        return finalTag;
    }

    public void finalTag_$eq(int x$1)
    {
        finalTag = x$1;
    }

    public Map finals()
    {
        return finals;
    }

    public void finals_$eq(Map x$1)
    {
        finals = x$1;
    }

    public final Set emptySet()
    {
        return emptySet;
    }

    private Set doComp(scala.util.regexp.Base.RegExp r, Function1 compFunction)
    {
        Set set;
        scala.util.regexp.Base.Eps. 1;
        if(r instanceof scala.util.regexp.Base.Alt)
        {
            scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)r;
            set = (Set)((TraversableOnce)alt.rs().map(new Serializable() {

                public final Set apply(scala.util.regexp.Base.RegExp r)
                {
                    return $outer.compFirst(r);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((scala.util.regexp.Base.RegExp)v1);
                }

                public static final long serialVersionUID = 0L;
                private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
            }
, Seq$.MODULE$.canBuildFrom())).foldLeft(emptySet(), new Serializable() {

                public final Set apply(Set x$1, Set x$2)
                {
                    return (Set)x$1.$plus$plus(x$2);
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return apply((Set)v1, (Set)v2);
                }

                public static final long serialVersionUID = 0L;

            }
);
            break MISSING_BLOCK_LABEL_313;
        }
        1 = lang().Eps();
        1;
        if(1 != null)
            break MISSING_BLOCK_LABEL_82;
        JVM INSTR pop ;
        if(r != null)
            break MISSING_BLOCK_LABEL_98;
        break MISSING_BLOCK_LABEL_89;
        r;
        equals();
        JVM INSTR ifeq 98;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_89;
_L2:
        break MISSING_BLOCK_LABEL_98;
        set = emptySet();
        break MISSING_BLOCK_LABEL_313;
        if(r instanceof scala.util.regexp.Base.Meta)
        {
            scala.util.regexp.Base.Meta meta = (scala.util.regexp.Base.Meta)r;
            set = (Set)compFunction.apply(meta.r());
        } else
        if(r instanceof scala.util.regexp.Base.Sequ)
        {
            scala.util.regexp.Base.Sequ sequ = (scala.util.regexp.Base.Sequ)r;
            Tuple2 tuple2_1 = sequ.rs().span(new Serializable() {

                public final boolean apply(scala.util.regexp.Base.RegExp x$3)
                {
                    return x$3.isNullable();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((scala.util.regexp.Base.RegExp)v1));
                }

                public static final long serialVersionUID = 0L;

            }
);
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                Seq l1 = (Seq)tuple2._1();
                Seq l2 = (Seq)tuple2._2();
                set = (Set)((TraversableOnce)((TraversableLike)l1.$plus$plus((GenTraversableOnce)l2.take(1), Seq$.MODULE$.canBuildFrom())).map(compFunction, Seq$.MODULE$.canBuildFrom())).foldLeft(emptySet(), new Serializable() {

                    public final Set apply(Set x$5, Set x$6)
                    {
                        return (Set)x$5.$plus$plus(x$6);
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply((Set)v1, (Set)v2);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            } else
            {
                throw new MatchError(tuple2_1);
            }
        } else
        {
            if(!(r instanceof scala.util.regexp.Base.Star))
                break MISSING_BLOCK_LABEL_316;
            scala.util.regexp.Base.Star star = (scala.util.regexp.Base.Star)r;
            set = (Set)compFunction.apply(star.r());
        }
        return set;
        throw new IllegalArgumentException((new StringBuilder()).append("unexpected pattern ").append(r.getClass()).toString());
    }

    public Set compFirst(scala.util.regexp.Base.RegExp r)
    {
        return doComp(r, new Serializable() {

            public final Set apply(scala.util.regexp.Base.RegExp r)
            {
                return $outer.compFirst(r);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.regexp.Base.RegExp)v1);
            }

            public static final long serialVersionUID = 0L;
            private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public Set compLast(scala.util.regexp.Base.RegExp r)
    {
        return doComp(r, new Serializable() {

            public final Set apply(scala.util.regexp.Base.RegExp r)
            {
                return $outer.compLast(r);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.regexp.Base.RegExp)v1);
            }

            public static final long serialVersionUID = 0L;
            private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public Set compFollow(Seq rs)
    {
        follow().update(BoxesRunTime.boxToInteger(0), rs.isEmpty() ? ((Object) (emptySet())) : rs.foldRight(Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapIntArray(new int[] {
            pos()
        })), new Serializable() {

            public final Set apply(scala.util.regexp.Base.RegExp p, Set fol)
            {
                Set first = $outer.compFollow1(fol, p);
                return p.isNullable() ? (Set)fol.$plus$plus(first) : first;
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((scala.util.regexp.Base.RegExp)v1, (Set)v2);
            }

            public static final long serialVersionUID = 0L;
            private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
        }
));
        return (Set)follow().apply(BoxesRunTime.boxToInteger(0));
    }

    public Set compFollow1(Set fol1, scala.util.regexp.Base.RegExp r)
    {
label0:
        {
            Set set;
            if(r instanceof scala.util.regexp.Base.Alt)
            {
                scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)r;
                set = (Set)Predef$.MODULE$.Set().apply((Seq)((GenericTraversableTemplate)alt.rs().reverseMap(new Serializable(fol1) {

                    public final Set apply(scala.util.regexp.Base.RegExp x$7)
                    {
                        return $outer.compFollow1(fol1$1, x$7);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.regexp.Base.RegExp)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final BaseBerrySethi $outer;
                    private final Set fol1$1;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    this.fol1$1 = fol1$1;
                    super();
                    return;
                }
            }
                }
, Seq$.MODULE$.canBuildFrom())).flatten(Predef$.MODULE$.conforms()));
            } else
            if(r instanceof scala.util.regexp.Base.Meta)
            {
                scala.util.regexp.Base.Meta meta = (scala.util.regexp.Base.Meta)r;
                set = compFollow1(fol1, meta.r());
            } else
            if(r instanceof scala.util.regexp.Base.Star)
            {
                scala.util.regexp.Base.Star star = (scala.util.regexp.Base.Star)r;
                set = compFollow1((Set)fol1.$plus$plus(compFirst(star.r())), star.r());
            } else
            {
                if(!(r instanceof scala.util.regexp.Base.Sequ))
                    break label0;
                scala.util.regexp.Base.Sequ sequ = (scala.util.regexp.Base.Sequ)r;
                set = (Set)sequ.rs().foldRight(fol1, new Serializable() {

                    public final Set apply(scala.util.regexp.Base.RegExp p, Set fol)
                    {
                        Set first = $outer.compFollow1(fol, p);
                        return p.isNullable() ? (Set)fol.$plus$plus(first) : first;
                    }

                    public final volatile Object apply(Object v1, Object v2)
                    {
                        return apply((scala.util.regexp.Base.RegExp)v1, (Set)v2);
                    }

                    public static final long serialVersionUID = 0L;
                    private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
                }
);
            }
            return set;
        }
        throw new IllegalArgumentException((new StringBuilder()).append("unexpected pattern: ").append(r.getClass()).toString());
    }

    public void traverse(scala.util.regexp.Base.RegExp r)
    {
label0:
        {
            if(r instanceof scala.util.regexp.Base.Alt)
            {
                scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)r;
                alt.rs().foreach(new Serializable() {

                    public final void apply(scala.util.regexp.Base.RegExp r)
                    {
                        $outer.traverse(r);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((scala.util.regexp.Base.RegExp)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
                }
);
            } else
            if(r instanceof scala.util.regexp.Base.Sequ)
            {
                scala.util.regexp.Base.Sequ sequ = (scala.util.regexp.Base.Sequ)r;
                sequ.rs().foreach(new Serializable() {

                    public final void apply(scala.util.regexp.Base.RegExp r)
                    {
                        $outer.traverse(r);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((scala.util.regexp.Base.RegExp)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final BaseBerrySethi $outer;

            public 
            {
                if(BaseBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BaseBerrySethi.this;
                    super();
                    return;
                }
            }
                }
);
            } else
            if(r instanceof scala.util.regexp.Base.Meta)
            {
                scala.util.regexp.Base.Meta meta = (scala.util.regexp.Base.Meta)r;
                traverse(meta.r());
            } else
            {
                if(!(r instanceof scala.util.regexp.Base.Star))
                    break label0;
                scala.util.regexp.Base.Star star = (scala.util.regexp.Base.Star)r;
                traverse(star.r());
            }
            return;
        }
        throw new IllegalArgumentException((new StringBuilder()).append("unexp pattern ").append(r.getClass()).toString());
    }

    public BaseBerrySethi()
    {
        pos = 0;
        emptySet = (Set)Predef$.MODULE$.Set().apply(Nil$.MODULE$);
    }

    private int pos;
    private HashMap follow;
    private int finalTag;
    private Map finals;
    private final Set emptySet;
}
