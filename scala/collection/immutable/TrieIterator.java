// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieIterator.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Buffer;
import scala.math.Numeric;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            Iterable$, HashMap, ListSet$, HashSet, 
//            Iterable, Range$, Range, HashMap$, 
//            HashSet$

public abstract class TrieIterator extends AbstractIterator
{
    public class DupIterator extends TrieIterator
    {

        public int initDepth()
        {
            return initDepth;
        }

        public Iterable[][] initArrayStack()
        {
            return initArrayStack;
        }

        public int[] initPosStack()
        {
            return initPosStack;
        }

        public Iterable[] initArrayD()
        {
            return initArrayD;
        }

        public int initPosD()
        {
            return initPosD;
        }

        public Iterator initSubIter()
        {
            return initSubIter;
        }

        public final Object getElem(Object x)
        {
            return $outer.getElem(x);
        }

        private final int initDepth;
        private final Iterable initArrayStack[][];
        private final int initPosStack[];
        private final Iterable initArrayD[];
        private final int initPosD;
        private final Iterator initSubIter;
        private final TrieIterator $outer;

        public DupIterator(Iterable xs[])
        {
            if(TrieIterator.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = TrieIterator.this;
                int initDepth = scala$collection$immutable$TrieIterator$$depth;
                this.initDepth = initDepth;
                Iterable initArrayStack[][] = scala$collection$immutable$TrieIterator$$arrayStack;
                this.initArrayStack = initArrayStack;
                int initPosStack[] = scala$collection$immutable$TrieIterator$$posStack;
                this.initPosStack = initPosStack;
                Iterable initArrayD[] = scala$collection$immutable$TrieIterator$$arrayD;
                this.initArrayD = initArrayD;
                int initPosD = scala$collection$immutable$TrieIterator$$posD;
                this.initPosD = initPosD;
                Iterator initSubIter = scala$collection$immutable$TrieIterator$$subIter;
                this.initSubIter = initSubIter;
                super(xs);
                return;
            }
        }
    }


    public abstract Object getElem(Object obj);

    public int initDepth()
    {
        return 0;
    }

    public Iterable[][] initArrayStack()
    {
        return new Iterable[6][];
    }

    public int[] initPosStack()
    {
        return new int[6];
    }

    public Iterable[] initArrayD()
    {
        return elems;
    }

    public int initPosD()
    {
        return 0;
    }

    public Iterator initSubIter()
    {
        return null;
    }

    private Iterable[] getElems(Iterable x)
    {
label0:
        {
            scala.collection.AbstractIterable aabstractiterable[];
            if(x instanceof HashMap.HashTrieMap)
            {
                HashMap.HashTrieMap hashtriemap = (HashMap.HashTrieMap)x;
                aabstractiterable = (scala.collection.AbstractIterable[])hashtriemap.elems();
            } else
            {
                if(!(x instanceof HashSet.HashTrieSet))
                    break label0;
                HashSet.HashTrieSet hashtrieset = (HashSet.HashTrieSet)x;
                aabstractiterable = (scala.collection.AbstractIterable[])hashtrieset.elems();
            }
            return (Iterable[])aabstractiterable;
        }
        throw new MatchError(x);
    }

    private Iterable[] collisionToArray(Iterable x)
    {
label0:
        {
            scala.collection.AbstractIterable aabstractiterable[];
            if(x instanceof HashMap.HashMapCollision1)
            {
                HashMap.HashMapCollision1 hashmapcollision1 = (HashMap.HashMapCollision1)x;
                aabstractiterable = (scala.collection.AbstractIterable[])((TraversableOnce)hashmapcollision1.kvs().map(new Serializable() {

                    public final HashMap apply(Tuple2 x)
                    {
                        return (HashMap)HashMap$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                            x
                        })));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Tuple2)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, Iterable$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.apply(scala/collection/immutable/HashMap));
            } else
            {
                if(!(x instanceof HashSet.HashSetCollision1))
                    break label0;
                HashSet.HashSetCollision1 hashsetcollision1 = (HashSet.HashSetCollision1)x;
                aabstractiterable = (scala.collection.AbstractIterable[])((TraversableOnce)hashsetcollision1.ks().map(new Serializable() {

                    public final HashSet apply(Object x)
                    {
                        return (HashSet)HashSet$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                            x
                        }))));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, ListSet$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.apply(scala/collection/immutable/HashSet));
            }
            return (Iterable[])aabstractiterable;
        }
        throw new MatchError(x);
    }

    private boolean isTrie(Object x)
    {
        boolean flag;
        if(x instanceof HashMap.HashTrieMap)
            flag = true;
        else
        if(x instanceof HashSet.HashTrieSet)
            flag = true;
        else
            flag = false;
        boolean flag1;
        if(flag)
            flag1 = true;
        else
            flag1 = false;
        return flag1;
    }

    private boolean isContainer(Object x)
    {
        boolean flag;
        if(x instanceof HashMap.HashMap1)
            flag = true;
        else
        if(x instanceof HashSet.HashSet1)
            flag = true;
        else
            flag = false;
        boolean flag1;
        if(flag)
            flag1 = true;
        else
            flag1 = false;
        return flag1;
    }

    public TrieIterator dupIterator()
    {
        return new DupIterator(elems);
    }

    private TrieIterator newIterator(Iterable xs[])
    {
        return new TrieIterator(xs) {

            public final Object getElem(Object x)
            {
                return $outer.getElem(x);
            }

            private final TrieIterator $outer;

            public 
            {
                if(TrieIterator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TrieIterator.this;
                    super(xs$1);
                    return;
                }
            }
        }
;
    }

    private Tuple2 iteratorWithSize(Iterable arr[])
    {
        return new Tuple2(newIterator(arr), Predef$.MODULE$.intArrayOps((int[])Predef$.MODULE$.refArrayOps((Object[])arr).map(new Serializable() {

            public final int apply(Iterable x$1)
            {
                return x$1.size();
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToInteger(apply((Iterable)v1));
            }

            public static final long serialVersionUID = 0L;

        }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.Int()))).sum(scala.math.Numeric.IntIsIntegral..MODULE$));
    }

    private Tuple2 arrayToIterators(Iterable arr[])
    {
        Tuple2 tuple2_1 = Predef$.MODULE$.refArrayOps((Object[])arr).splitAt(arr.length / 2);
        if(tuple2_1 != null)
        {
            Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
            Iterable fst[] = (Iterable[])tuple2._1();
            Iterable snd[] = (Iterable[])tuple2._2();
            return new Tuple2(iteratorWithSize(snd), newIterator(fst));
        } else
        {
            throw new MatchError(tuple2_1);
        }
    }

    private Tuple2 splitArray(Iterable ad[])
    {
_L7:
        if(ad.length <= 1) goto _L2; else goto _L1
_L1:
        arrayToIterators(ad);
          goto _L3
_L2:
        boolean flag;
        Iterable iterable = ad[0];
        if(iterable instanceof HashMap.HashMapCollision1)
            flag = true;
        else
        if(iterable instanceof HashSet.HashSetCollision1)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L5; else goto _L4
_L4:
        arrayToIterators(collisionToArray(ad[0]));
_L3:
        return;
_L5:
        ad = getElems(ad[0]);
        if(true) goto _L7; else goto _L6
_L6:
    }

    public boolean hasNext()
    {
        return scala$collection$immutable$TrieIterator$$subIter != null || scala$collection$immutable$TrieIterator$$depth >= 0;
    }

    public Object next()
    {
        if(scala$collection$immutable$TrieIterator$$subIter == null) goto _L2; else goto _L1
_L1:
        Object el;
        el = scala$collection$immutable$TrieIterator$$subIter.next();
        if(!scala$collection$immutable$TrieIterator$$subIter.hasNext())
            scala$collection$immutable$TrieIterator$$subIter = null;
        el;
          goto _L3
_L2:
        next0(scala$collection$immutable$TrieIterator$$arrayD, scala$collection$immutable$TrieIterator$$posD);
_L3:
        return;
    }

    private Object next0(Iterable elems[], int i)
    {
_L5:
        Iterable m;
        if(i == elems.length - 1)
        {
            scala$collection$immutable$TrieIterator$$depth = scala$collection$immutable$TrieIterator$$depth - 1;
            if(scala$collection$immutable$TrieIterator$$depth >= 0)
            {
                scala$collection$immutable$TrieIterator$$arrayD = scala$collection$immutable$TrieIterator$$arrayStack[scala$collection$immutable$TrieIterator$$depth];
                scala$collection$immutable$TrieIterator$$posD = scala$collection$immutable$TrieIterator$$posStack[scala$collection$immutable$TrieIterator$$depth];
                scala$collection$immutable$TrieIterator$$arrayStack[scala$collection$immutable$TrieIterator$$depth] = null;
            } else
            {
                scala$collection$immutable$TrieIterator$$arrayD = null;
                scala$collection$immutable$TrieIterator$$posD = 0;
            }
        } else
        {
            scala$collection$immutable$TrieIterator$$posD = scala$collection$immutable$TrieIterator$$posD + 1;
        }
        m = elems[i];
        if(!isContainer(m)) goto _L2; else goto _L1
_L1:
        getElem(m);
          goto _L3
_L2:
        if(!isTrie(m))
            break; /* Loop/switch isn't completed */
        if(scala$collection$immutable$TrieIterator$$depth >= 0)
        {
            scala$collection$immutable$TrieIterator$$arrayStack[scala$collection$immutable$TrieIterator$$depth] = scala$collection$immutable$TrieIterator$$arrayD;
            scala$collection$immutable$TrieIterator$$posStack[scala$collection$immutable$TrieIterator$$depth] = scala$collection$immutable$TrieIterator$$posD;
        }
        scala$collection$immutable$TrieIterator$$depth = scala$collection$immutable$TrieIterator$$depth + 1;
        scala$collection$immutable$TrieIterator$$arrayD = getElems(m);
        scala$collection$immutable$TrieIterator$$posD = 0;
        i = 0;
        elems = getElems(m);
        if(true) goto _L5; else goto _L4
_L4:
        scala$collection$immutable$TrieIterator$$subIter = m.iterator();
        next();
_L3:
        return;
    }

    public Tuple2 split()
    {
        if(scala$collection$immutable$TrieIterator$$arrayD != null && scala$collection$immutable$TrieIterator$$depth == 0 && scala$collection$immutable$TrieIterator$$posD == 0)
            return splitArray(scala$collection$immutable$TrieIterator$$arrayD);
        if(scala$collection$immutable$TrieIterator$$subIter == null) goto _L2; else goto _L1
_L1:
        Buffer buff;
        buff = scala$collection$immutable$TrieIterator$$subIter.toBuffer();
        scala$collection$immutable$TrieIterator$$subIter = null;
        new Tuple2(new Tuple2(buff.iterator(), BoxesRunTime.boxToInteger(buff.length())), this);
          goto _L3
_L2:
        if(scala$collection$immutable$TrieIterator$$depth <= 0) goto _L5; else goto _L4
_L4:
        scala$collection$immutable$TrieIterator$$arrayStack[0];
        if(scala$collection$immutable$TrieIterator$$posStack[0] != scala$collection$immutable$TrieIterator$$arrayStack[0].length - 1) goto _L7; else goto _L6
_L6:
        Iterable snd[];
        int szsnd;
        Iterable aiterable[];
        Range range1;
        aiterable = new Iterable[1];
        Object aobj[] = (Object[])scala$collection$immutable$TrieIterator$$arrayStack[0];
        Predef$ predef$ = Predef$.MODULE$;
        aiterable[0] = (Iterable)scala.collection.IndexedSeqOptimized.class.last(new scala.collection.mutable.ArrayOps.ofRef(aobj));
        snd = (Iterable[])(Object[])aiterable;
        szsnd = snd[0].size();
        scala$collection$immutable$TrieIterator$$depth = scala$collection$immutable$TrieIterator$$depth - 1;
        Predef$ predef$1 = Predef$.MODULE$;
        int i = scala$collection$immutable$TrieIterator$$arrayStack.length;
        Range$ range$ = Range$.MODULE$;
        Serializable serializable;
        Range range;
        range1 = new Range(1, i, 1);
        serializable = new Serializable() {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                $outer.scala$collection$immutable$TrieIterator$$arrayStack[i - 1] = $outer.scala$collection$immutable$TrieIterator$$arrayStack[i];
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final TrieIterator $outer;

            public 
            {
                if(TrieIterator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TrieIterator.this;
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
                scala$collection$immutable$TrieIterator$$arrayStack[i1 - 1] = scala$collection$immutable$TrieIterator$$arrayStack[i1];

        }
        scala$collection$immutable$TrieIterator$$arrayStack[scala$collection$immutable$TrieIterator$$arrayStack.length - 1] = (Iterable[])(Object[])(new Iterable[] {
            null
        });
        int ai[] = scala$collection$immutable$TrieIterator$$posStack;
        Predef$ predef$2 = Predef$.MODULE$;
        int ai1[] = (int[])scala.collection.IndexedSeqOptimized.class.tail(new scala.collection.mutable.ArrayOps.ofInt(ai));
        Predef$ predef$3 = Predef$.MODULE$;
        int ai2[] = (int[])Array$.MODULE$.apply(Predef$.MODULE$.wrapIntArray(new int[] {
            0
        }), ClassTag$.MODULE$.Int());
        Predef$ predef$4 = Predef$.MODULE$;
        scala.reflect.ClassTag classtag = ClassTag$.MODULE$.Int();
        Array$ array$ = Array$.MODULE$;
        scala$collection$immutable$TrieIterator$$posStack = (int[])scala.collection.TraversableLike.class.$plus$plus(new scala.collection.mutable.ArrayOps.ofInt(ai1), new scala.collection.mutable.ArrayOps.ofInt(ai2), new scala.Array..anon._cls2(classtag));
        new Tuple2(new Tuple2(new .anon._cls1(snd), BoxesRunTime.boxToInteger(szsnd)), this);
          goto _L3
_L7:
        Tuple2 tuple2_1;
        Object aobj1[] = (Object[])scala$collection$immutable$TrieIterator$$arrayStack[0];
        Predef$ predef$5 = Predef$.MODULE$;
        tuple2_1 = scala.collection.IndexedSeqOptimized.class.splitAt(new scala.collection.mutable.ArrayOps.ofRef(aobj1), scala$collection$immutable$TrieIterator$$arrayStack[0].length - ((scala$collection$immutable$TrieIterator$$arrayStack[0].length - scala$collection$immutable$TrieIterator$$posStack[0]) + 1) / 2);
        if(tuple2_1 == null) goto _L9; else goto _L8
_L8:
        Iterable snd[];
        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
        Iterable fst[] = (Iterable[])tuple2._1();
        snd = (Iterable[])tuple2._2();
        scala$collection$immutable$TrieIterator$$arrayStack[0] = fst;
        new Tuple2(iteratorWithSize(snd), this);
          goto _L3
_L9:
        throw new MatchError(tuple2_1);
_L5:
        if(scala$collection$immutable$TrieIterator$$posD != scala$collection$immutable$TrieIterator$$arrayD.length - 1) goto _L11; else goto _L10
_L10:
        Iterable m = scala$collection$immutable$TrieIterator$$arrayD[scala$collection$immutable$TrieIterator$$posD];
        arrayToIterators(isTrie(m) ? getElems(m) : collisionToArray(m));
          goto _L3
_L11:
        Tuple2 tuple2_3;
        Object aobj2[] = (Object[])scala$collection$immutable$TrieIterator$$arrayD;
        Predef$ predef$6 = Predef$.MODULE$;
        tuple2_3 = scala.collection.IndexedSeqOptimized.class.splitAt(new scala.collection.mutable.ArrayOps.ofRef(aobj2), scala$collection$immutable$TrieIterator$$arrayD.length - ((scala$collection$immutable$TrieIterator$$arrayD.length - scala$collection$immutable$TrieIterator$$posD) + 1) / 2);
        if(tuple2_3 == null) goto _L13; else goto _L12
_L12:
        Iterable snd[];
        Tuple2 tuple2_2 = new Tuple2(tuple2_3._1(), tuple2_3._2());
        Iterable fst[] = (Iterable[])tuple2_2._1();
        snd = (Iterable[])tuple2_2._2();
        scala$collection$immutable$TrieIterator$$arrayD = fst;
        new Tuple2(iteratorWithSize(snd), this);
_L3:
        return;
_L13:
        throw new MatchError(tuple2_3);
    }

    public TrieIterator(Iterable elems[])
    {
        this.elems = elems;
        super();
        scala$collection$immutable$TrieIterator$$depth = initDepth();
        scala$collection$immutable$TrieIterator$$arrayStack = initArrayStack();
        scala$collection$immutable$TrieIterator$$posStack = initPosStack();
        scala$collection$immutable$TrieIterator$$arrayD = initArrayD();
        scala$collection$immutable$TrieIterator$$posD = initPosD();
        scala$collection$immutable$TrieIterator$$subIter = initSubIter();
    }

    private final Iterable elems[];
    public int scala$collection$immutable$TrieIterator$$depth;
    public Iterable scala$collection$immutable$TrieIterator$$arrayStack[][];
    public int scala$collection$immutable$TrieIterator$$posStack[];
    public Iterable scala$collection$immutable$TrieIterator$$arrayD[];
    public int scala$collection$immutable$TrieIterator$$posD;
    public Iterator scala$collection$immutable$TrieIterator$$subIter;
}
