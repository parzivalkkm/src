// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WordBerrySethi.scala

package scala.util.automata;

import scala.Array$;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.GenMap;
import scala.collection.IterableLike;
import scala.collection.MapLike;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.BitSetFactory;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.BitSet;
import scala.collection.immutable.BitSet$;
import scala.collection.immutable.IndexedSeq$;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Map$;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.immutable.Set;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Builder;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.HashMap$;
import scala.collection.mutable.HashSet;
import scala.collection.mutable.HashSet$;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichInt$;
import scala.util.regexp.Base;
import scala.util.regexp.WordExp;

// Referenced classes of package scala.util.automata:
//            BaseBerrySethi, NondetWordAutom

/**
 * @deprecated Class WordBerrySethi is deprecated
 */

public abstract class WordBerrySethi extends BaseBerrySethi
{

    public abstract WordExp lang();

    public HashSet labels()
    {
        return labels;
    }

    public void labels_$eq(HashSet x$1)
    {
        labels = x$1;
    }

    public Map labelAt()
    {
        return labelAt;
    }

    public void labelAt_$eq(Map x$1)
    {
        labelAt = x$1;
    }

    public HashMap[] deltaq()
    {
        return deltaq;
    }

    public void deltaq_$eq(HashMap x$1[])
    {
        deltaq = x$1;
    }

    public List[] defaultq()
    {
        return defaultq;
    }

    public void defaultq_$eq(List x$1[])
    {
        defaultq = x$1;
    }

    public Set initials()
    {
        return initials;
    }

    public void initials_$eq(Set x$1)
    {
        initials = x$1;
    }

    public Set compFirst(scala.util.regexp.Base.RegExp r)
    {
        Set set;
        if(r instanceof scala.util.regexp.WordExp.Letter)
        {
            scala.util.regexp.WordExp.Letter letter = (scala.util.regexp.WordExp.Letter)r;
            set = (Set)Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapIntArray(new int[] {
                letter.pos()
            }));
        } else
        {
            set = super.compFirst(r);
        }
        return set;
    }

    public Set compLast(scala.util.regexp.Base.RegExp r)
    {
        Set set;
        if(r instanceof scala.util.regexp.WordExp.Letter)
        {
            scala.util.regexp.WordExp.Letter letter = (scala.util.regexp.WordExp.Letter)r;
            set = (Set)Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapIntArray(new int[] {
                letter.pos()
            }));
        } else
        {
            set = super.compLast(r);
        }
        return set;
    }

    public Set compFollow1(Set fol1, scala.util.regexp.Base.RegExp r)
    {
        Set set;
        scala.util.regexp.Base.Eps. 1;
        if(r instanceof scala.util.regexp.WordExp.Letter)
        {
            scala.util.regexp.WordExp.Letter letter = (scala.util.regexp.WordExp.Letter)r;
            follow().update(BoxesRunTime.boxToInteger(letter.pos()), fol1);
            set = (Set)Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapIntArray(new int[] {
                letter.pos()
            }));
            break MISSING_BLOCK_LABEL_103;
        }
        1 = lang().Eps();
        1;
        if(1 != null)
            break MISSING_BLOCK_LABEL_79;
        JVM INSTR pop ;
        if(r != null)
            break MISSING_BLOCK_LABEL_95;
        break MISSING_BLOCK_LABEL_86;
        r;
        equals();
        JVM INSTR ifeq 95;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_86;
_L2:
        break MISSING_BLOCK_LABEL_95;
        set = emptySet();
        break MISSING_BLOCK_LABEL_103;
        set = super.compFollow1(fol1, r);
        return set;
    }

    public void seenLabel(scala.util.regexp.Base.RegExp r, int i, scala.util.regexp.WordExp.Label label)
    {
        labelAt_$eq(labelAt().updated(BoxesRunTime.boxToInteger(i), label));
        labels().$plus$eq(label);
    }

    public int seenLabel(scala.util.regexp.Base.RegExp r, scala.util.regexp.WordExp.Label label)
    {
        pos_$eq(pos() + 1);
        seenLabel(r, pos(), label);
        return pos();
    }

    public void traverse(scala.util.regexp.Base.RegExp r)
    {
        scala.util.regexp.Base.Eps. 1;
        if(r instanceof scala.util.regexp.WordExp.Letter)
        {
            scala.util.regexp.WordExp.Letter letter = (scala.util.regexp.WordExp.Letter)r;
            letter.pos_$eq(seenLabel(r, letter.a()));
            break MISSING_BLOCK_LABEL_59;
        }
        1 = lang().Eps();
        1;
        if(1 != null)
            break MISSING_BLOCK_LABEL_47;
        JVM INSTR pop ;
        if(r == null)
            break MISSING_BLOCK_LABEL_59;
        break MISSING_BLOCK_LABEL_54;
        r;
        equals();
        JVM INSTR ifne 59;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_54;
_L2:
        break MISSING_BLOCK_LABEL_59;
        super.traverse(r);
    }

    public void makeTransition(int src, int dest, scala.util.regexp.WordExp.Label label)
    {
        HashMap q = deltaq()[src];
        q.update(label, ((List)q.getOrElse(label, new Serializable() {

            public final Nil$ apply()
            {
                return Nil$.MODULE$;
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
)).$colon$colon(BoxesRunTime.boxToInteger(dest)));
    }

    public void initialize(Seq subexpr)
    {
        labelAt_$eq((Map)Map$.MODULE$.apply(Nil$.MODULE$));
        follow_$eq((HashMap)HashMap$.MODULE$.apply(Nil$.MODULE$));
        labels_$eq((HashSet)HashSet$.MODULE$.apply(Nil$.MODULE$));
        pos_$eq(0);
        subexpr.foreach(new Serializable() {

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
            private final WordBerrySethi $outer;

            public 
            {
                if(WordBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = WordBerrySethi.this;
                    super();
                    return;
                }
            }
        }
);
        initials_$eq((Set)Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapIntArray(new int[] {
            0
        })));
    }

    public void initializeAutom()
    {
        Map$ map$ = Map$.MODULE$;
        finals_$eq(scala.collection.immutable.Map.EmptyMap..MODULE$);
        deltaq_$eq(new HashMap[pos()]);
        defaultq_$eq(new List[pos()]);
        Predef$ predef$ = Predef$.MODULE$;
        int i = pos();
        Range$ range$ = Range$.MODULE$;
        Serializable serializable;
        Range range;
        Range range1 = new Range(0, i, 1);
        serializable = new Serializable() {

            public final void apply(int j)
            {
                apply$mcVI$sp(j);
            }

            public void apply$mcVI$sp(int j)
            {
                $outer.deltaq()[j] = (HashMap)HashMap$.MODULE$.apply(Nil$.MODULE$);
                $outer.defaultq()[j] = Nil$.MODULE$;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final WordBerrySethi $outer;

            public 
            {
                if(WordBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = WordBerrySethi.this;
                    super();
                    return;
                }
            }
        }
;
        range = range1;
        if(range1.validateRangeBoundaries(serializable))
        {
            int i1 = range.start();
            int terminal1 = range.terminalElement();
            int step1 = range.step();
            for(; i1 != terminal1; i1 += step1)
            {
                Nil$ nil$ = Nil$.MODULE$;
                HashMap$ hashmap$ = HashMap$.MODULE$;
                deltaq()[i1] = (HashMap)(GenMap)((Builder)((Builder)new HashMap()).$plus$plus$eq(nil$)).result();
                defaultq()[i1] = Nil$.MODULE$;
            }

        }
    }

    public void collectTransitions()
    {
        Predef$ predef$ = Predef$.MODULE$;
        ((IterableLike)RichInt$.MODULE$.until$extension0(0, pos()).map(new Serializable() {

            public final Tuple2 apply(int j)
            {
                Set fol = (Set)$outer.follow().apply(BoxesRunTime.boxToInteger(j));
                return new Tuple2(BoxesRunTime.boxToInteger(j), fol);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final WordBerrySethi $outer;

            public 
            {
                if(WordBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = WordBerrySethi.this;
                    super();
                    return;
                }
            }
        }
, IndexedSeq$.MODULE$.canBuildFrom())).foreach(new Serializable() {

            public final void apply(Tuple2 x$2)
            {
                if(x$2 != null)
                {
                    ((IterableLike)x$2._2()).foreach(new Serializable(x$2) {

                        public final void apply(int k)
                        {
                            apply$mcVI$sp(k);
                        }

                        public void apply$mcVI$sp(int k)
                        {
                            if($outer.outer.pos() == k)
                                $outer.outer.finals_$eq($outer.outer().finals().updated(BoxesRunTime.boxToInteger(x1$1._1$mcI$sp()), BoxesRunTime.boxToInteger($outer.outer().finalTag())));
                            else
                                $outer.outer.makeTransition(x1$1._1$mcI$sp(), k, (scala.util.regexp.WordExp.Label)$outer.outer().labelAt().apply(BoxesRunTime.boxToInteger(k)));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(BoxesRunTime.unboxToInt(v1));
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final .anonfun.collectTransitions._cls2 $outer;
                        private final Tuple2 x1$1;

                    public 
                    {
                        if(.anonfun.collectTransitions._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.collectTransitions._cls2.this;
                            this.x1$1 = x1$1;
                            super();
                            return;
                        }
                    }
                    }
);
                    return;
                } else
                {
                    throw new MatchError(x$2);
                }
            }

            public WordBerrySethi scala$util$automata$WordBerrySethi$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply(Object v1)
            {
                apply((Tuple2)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final WordBerrySethi $outer;

            public 
            {
                if(WordBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = WordBerrySethi.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public NondetWordAutom automatonFrom(scala.util.regexp.Base.RegExp pat, int finalTag)
    {
        finalTag_$eq(finalTag);
        Object obj;
        if(pat instanceof scala.util.regexp.Base.Sequ)
        {
            scala.util.regexp.Base.Sequ sequ = (scala.util.regexp.Base.Sequ)pat;
            initialize(sequ.rs());
            pos_$eq(pos() + 1);
            compFollow(sequ.rs());
            initializeAutom();
            collectTransitions();
            if(sequ.isNullable())
                finals_$eq(finals().updated(BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(finalTag)));
            Map delta1 = (Map)Map$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])deltaq()).zipWithIndex(Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/Tuple2)))).map(new Serializable() {

                public final Tuple2 apply(Tuple2 x$3)
                {
                    return x$3.swap();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/Tuple2)))));
            Predef$ predef$ = Predef$.MODULE$;
            final int finalsArr[] = (int[])((TraversableOnce)RichInt$.MODULE$.until$extension0(0, pos()).map(new Serializable() {

                public final int apply(int k)
                {
                    return apply$mcII$sp(k);
                }

                public int apply$mcII$sp(int k)
                {
                    return BoxesRunTime.unboxToInt($outer.finals().getOrElse(BoxesRunTime.boxToInteger(k), new Serializable() {

                        public final int apply()
                        {
                            return 0;
                        }

                        public int apply$mcI$sp()
                        {
                            return 0;
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToInteger(apply());
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
                }

                public static final long serialVersionUID = 0L;
                private final WordBerrySethi $outer;

            public 
            {
                if(WordBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = WordBerrySethi.this;
                    super();
                    return;
                }
            }
            }
, IndexedSeq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.Int());
            final int initialsArr[] = (int[])initials().toArray(ClassTag$.MODULE$.Int());
            Predef$ predef$1 = Predef$.MODULE$;
            final scala.collection.mutable.Map deltaArr[] = (scala.collection.mutable.Map[])((TraversableOnce)RichInt$.MODULE$.until$extension0(0, pos()).map(new Serializable(delta1) {

                public final HashMap apply(int x)
                {
                    return (HashMap)HashMap$.MODULE$.apply((Seq)((MapLike)delta1$1.apply(BoxesRunTime.boxToInteger(x))).toSeq().map(new Serializable() {

                        public final Tuple2 apply(Tuple2 x0$1)
                        {
                            if(x0$1 != null)
                            {
                                Object obj1 = x0$1._1();
                                Predef$ predef$3 = Predef$.MODULE$;
                                scala.collection.BitSet bitset = BitSet$.MODULE$.apply((Seq)x0$1._2());
                                scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
                                return new Tuple2(obj1, bitset);
                            } else
                            {
                                throw new MatchError(x0$1);
                            }
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
, Seq$.MODULE$.canBuildFrom()));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                private final Map delta1$1;

            public 
            {
                this.delta1$1 = delta1$1;
                super();
            }
            }
, IndexedSeq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.apply(scala/collection/mutable/Map));
            Predef$ predef$2 = Predef$.MODULE$;
            final BitSet defaultArr[] = (BitSet[])((TraversableOnce)RichInt$.MODULE$.until$extension0(0, pos()).map(new Serializable() {

                public final BitSet apply(int k)
                {
                    return (BitSet)BitSet$.MODULE$.apply($outer.defaultq()[k]);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                private final WordBerrySethi $outer;

            public 
            {
                if(WordBerrySethi.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = WordBerrySethi.this;
                    super();
                    return;
                }
            }
            }
, IndexedSeq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.apply(scala/collection/immutable/BitSet));
            obj = new NondetWordAutom() {

                public int nstates()
                {
                    return nstates;
                }

                public List labels()
                {
                    return labels;
                }

                private int[] initials()
                {
                    return initials;
                }

                public int[] finals()
                {
                    return finals;
                }

                public scala.collection.mutable.Map[] delta()
                {
                    return delta;
                }

                public BitSet[] _mthdefault()
                {
                    return _flddefault;
                }

                public volatile Seq labels()
                {
                    return labels();
                }

                private final int nstates;
                private final List labels;
                private final int initials[];
                private final int finals[];
                private final scala.collection.mutable.Map delta[];
                private final BitSet _flddefault[];

            public 
            {
                nstates = pos();
                labels = WordBerrySethi.this.labels().toList();
                initials = initialsArr$1;
                finals = finalsArr$1;
                delta = deltaArr$1;
                _flddefault = defaultArr$1;
            }
            }
;
        } else
        {
            obj = automatonFrom(lang().Sequ().apply(Predef$.MODULE$.wrapRefArray((Object[])(new scala.util.regexp.Base.RegExp[] {
                pat
            }))), finalTag);
        }
        return ((NondetWordAutom) (obj));
    }

    public WordBerrySethi()
    {
    }

    private HashSet labels;
    private Map labelAt;
    private HashMap deltaq[];
    private List defaultq[];
    private Set initials;
}
