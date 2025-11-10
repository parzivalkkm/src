// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubsetConstruction.scala

package scala.util.automata;

import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.Map;
import scala.collection.Map$;
import scala.collection.Seq;
import scala.collection.SetLike;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.BitSetFactory;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.BitSet;
import scala.collection.immutable.BitSet$;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Set;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.Stack;
import scala.math.Ordering;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.ObjectRef;

// Referenced classes of package scala.util.automata:
//            NondetWordAutom, DetWordAutom

/**
 * @deprecated Class SubsetConstruction is deprecated
 */

public class SubsetConstruction
{

    public NondetWordAutom nfa()
    {
        return nfa;
    }

    public int selectTag(BitSet Q, int finals[])
    {
        return BoxesRunTime.unboxToInt(((TraversableOnce)((TraversableLike)Q.map(Predef$.MODULE$.wrapIntArray(finals), BitSet$.MODULE$.canBuildFrom())).filter(new Serializable() {

            public final boolean apply(int x$1)
            {
                return apply$mcZI$sp(x$1);
            }

            public boolean apply$mcZI$sp(int x$1)
            {
                return x$1 > 0;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
)).min(scala.math.Ordering.Int..MODULE$));
    }

    public DetWordAutom determinize()
    {
        BitSet sink;
        BitSet q0;
        ObjectRef indexMap;
        Map invIndexMap;
        int ix;
        HashMap delta;
        ObjectRef states;
        indexMap = new ObjectRef((Map)Map$.MODULE$.apply(Nil$.MODULE$));
        invIndexMap = (Map)Map$.MODULE$.apply(Nil$.MODULE$);
        ix = 0;
        q0 = (BitSet)BitSet$.MODULE$.apply(Predef$.MODULE$.wrapIntArray(new int[] {
            0
        }));
        sink = BitSet$.MODULE$.empty();
        states = new ObjectRef((Set)Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapRefArray((Object[])(new BitSet[] {
            q0, sink
        }))));
        delta = new HashMap();
        JVM INSTR new #83  <Class ObjectRef>;
        JVM INSTR dup ;
        scala.collection.mutable.Map$.MODULE$;
        Predef$.MODULE$;
        Tuple2 atuple2[] = new Tuple2[2];
        atuple2;
        Predef$ predef$ = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2(q0, sink);
        atuple2;
_L3:
        1;
        if(false) goto _L2; else goto _L1
_L1:
        break MISSING_BLOCK_LABEL_172;
_L2:
        Predef$ predef$1 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 2 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L3
        new Tuple2(sink, sink);
        JVM INSTR aastore ;
        (Object[]);
        wrapRefArray();
        apply();
        (scala.collection.mutable.Map);
        ObjectRef();
        ObjectRef deftrans;
        deftrans;
        ObjectRef finals = new ObjectRef((scala.collection.mutable.Map)scala.collection.mutable.Map$.MODULE$.apply(Nil$.MODULE$));
        Stack rest = new Stack();
        rest.push(sink, q0, Predef$.MODULE$.wrapRefArray((Object[])new BitSet[0]));
        addFinal$1(q0, finals);
        do
        {
            if(rest.isEmpty())
            {
                final int nstatesR = ((Set)states.elem).size();
                final scala.collection.mutable.Map deltaR[] = new scala.collection.mutable.Map[nstatesR];
                final int defaultR[] = new int[nstatesR];
                final int finalsR[] = new int[nstatesR];
                ((Set)states.elem).foreach(new Serializable(indexMap, delta, deftrans, deltaR, defaultR) {

                    public final void apply(BitSet Q)
                    {
                        int q = BoxesRunTime.unboxToInt(((Map)indexMap$1.elem).apply(Q));
                        HashMap trans = (HashMap)delta$1.apply(Q);
                        BitSet transDef = (BitSet)((scala.collection.mutable.Map)deftrans$1.elem).apply(Q);
                        int qDef = BoxesRunTime.unboxToInt(((Map)indexMap$1.elem).apply(transDef));
                        HashMap ntrans = new HashMap();
                        trans.withFilter(new Serializable() {

                            public final boolean apply(Tuple2 check$ifrefutable$1)
                            {
                                boolean flag;
                                if(check$ifrefutable$1 != null)
                                    flag = true;
                                else
                                    flag = false;
                                return flag;
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                            }

                            public static final long serialVersionUID = 0L;

                        }
).foreach(new Serializable(qDef, ntrans) {

                            public final void apply(Tuple2 x$2)
                            {
                                if(x$2 != null)
                                {
                                    int p = BoxesRunTime.unboxToInt(((Map)$outer._fld1.elem).apply(x$2._2()));
                                    if(p != qDef$1)
                                        ntrans$1.update(x$2._1(), BoxesRunTime.boxToInteger(p));
                                    return;
                                } else
                                {
                                    throw new MatchError(x$2);
                                }
                            }

                            public final volatile Object apply(Object v1)
                            {
                                apply((Tuple2)v1);
                                return BoxedUnit.UNIT;
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.determinize._cls2 $outer;
                            private final int qDef$1;
                            private final HashMap ntrans$1;

                    public 
                    {
                        if(.anonfun.determinize._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.determinize._cls2.this;
                            this.qDef$1 = qDef$1;
                            this.ntrans$1 = ntrans$1;
                            super();
                            return;
                        }
                    }
                        }
);
                        deltaR$1[q] = ntrans;
                        defaultR$1[q] = qDef;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((BitSet)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final ObjectRef indexMap$1;
                    private final HashMap delta$1;
                    private final ObjectRef deftrans$1;
                    private final scala.collection.mutable.Map deltaR$1[];
                    private final int defaultR$1[];

            public 
            {
                this.indexMap$1 = indexMap$1;
                this.delta$1 = delta$1;
                this.deftrans$1 = deftrans$1;
                this.deltaR$1 = deltaR$1;
                this.defaultR$1 = defaultR$1;
                super();
            }
                }
);
                ((scala.collection.mutable.Map)finals.elem).foreach(new Serializable(indexMap, finalsR) {

                    public final void apply(Tuple2 x0$1)
                    {
                        if(x0$1 != null)
                        {
                            finalsR$1[BoxesRunTime.unboxToInt(((Map)indexMap$1.elem).apply(x0$1._1()))] = x0$1._2$mcI$sp();
                            return;
                        } else
                        {
                            throw new MatchError(x0$1);
                        }
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((Tuple2)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final ObjectRef indexMap$1;
                    private final int finalsR$1[];

            public 
            {
                this.indexMap$1 = indexMap$1;
                this.finalsR$1 = finalsR$1;
                super();
            }
                }
);
                return new DetWordAutom() {

                    public int nstates()
                    {
                        return nstates;
                    }

                    public scala.collection.mutable.Map[] delta()
                    {
                        return delta;
                    }

                    public int[] _mthdefault()
                    {
                        return _flddefault;
                    }

                    public int[] finals()
                    {
                        return finals;
                    }

                    private final int nstates;
                    private final scala.collection.mutable.Map delta[];
                    private final int _flddefault[];
                    private final int finals[];

            public 
            {
                nstates = nstatesR$1;
                delta = deltaR$1;
                _flddefault = defaultR$1;
                finals = finalsR$1;
            }
                }
;
            }
            BitSet P = (BitSet)rest.pop();
            indexMap.elem = ((Map)indexMap.elem).updated(P, BoxesRunTime.boxToInteger(ix));
            invIndexMap = invIndexMap.updated(BoxesRunTime.boxToInteger(ix), P);
            ix++;
            HashMap Pdelta = new HashMap();
            delta.update(P, Pdelta);
            nfa().labels().foreach(new Serializable(states, finals, rest, P, Pdelta) {

                public final void apply(Object label)
                {
                    BitSet Q = $outer.nfa().next(P$1, label);
                    Pdelta$1.update(label, Q);
                    $outer.scala$util$automata$SubsetConstruction$$add$1(Q, states$1, finals$1, rest$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final SubsetConstruction $outer;
                private final ObjectRef states$1;
                private final ObjectRef finals$1;
                private final Stack rest$1;
                private final BitSet P$1;
                private final HashMap Pdelta$1;

            public 
            {
                if(SubsetConstruction.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SubsetConstruction.this;
                    this.states$1 = states$1;
                    this.finals$1 = finals$1;
                    this.rest$1 = rest$1;
                    this.P$1 = P$1;
                    this.Pdelta$1 = Pdelta$1;
                    super();
                    return;
                }
            }
            }
);
            BitSet Pdef = nfa().nextDefault(P);
            deftrans.elem = ((scala.collection.mutable.Map)deftrans.elem).updated(P, Pdef);
            scala$util$automata$SubsetConstruction$$add$1(Pdef, states, finals, rest);
        } while(true);
    }

    private final void addFinal$1(BitSet q, ObjectRef finals$1)
    {
        if(nfa().containsFinal(q))
            finals$1.elem = ((scala.collection.mutable.Map)finals$1.elem).updated(q, BoxesRunTime.boxToInteger(selectTag(q, nfa().finals())));
    }

    public final void scala$util$automata$SubsetConstruction$$add$1(BitSet Q, ObjectRef states$1, ObjectRef finals$1, Stack rest$1)
    {
        if(!((Set)states$1.elem).apply(Q))
        {
            states$1.elem = (Set)((Set)states$1.elem).$plus(Q);
            rest$1.push(Q);
            addFinal$1(Q, finals$1);
        }
    }

    public SubsetConstruction(NondetWordAutom nfa)
    {
        this.nfa = nfa;
        super();
    }

    private final NondetWordAutom nfa;
}
