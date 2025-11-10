// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DetWordAutom.scala

package scala.util.automata;

import scala.Array$;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.GenMap;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Builder;
import scala.collection.mutable.Map;
import scala.collection.mutable.MapBuilder;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.WrappedArray;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

/**
 * @deprecated Class DetWordAutom is deprecated
 */

public abstract class DetWordAutom
{

    public abstract int nstates();

    public abstract int[] finals();

    public abstract Map[] delta();

    public abstract int[] _mthdefault();

    public boolean isFinal(int q)
    {
        return finals()[q] != 0;
    }

    public boolean isSink(int q)
    {
        return delta()[q].isEmpty() && _mthdefault()[q] == q;
    }

    public int next(int q, Object label)
    {
        return BoxesRunTime.unboxToInt(delta()[q].getOrElse(label, new Serializable(q) {

            public final int apply()
            {
                return $outer._mthdefault()[q$1];
            }

            public int apply$mcI$sp()
            {
                return $outer._mthdefault()[q$1];
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToInteger(apply());
            }

            public static final long serialVersionUID = 0L;
            public final DetWordAutom $outer;
            public final int q$1;

            public 
            {
                if(DetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DetWordAutom.this;
                    this.q$1 = q$1;
                    super();
                    return;
                }
            }
        }
));
    }

    public String toString()
    {
        Serializable serializable;
        Range range;
        StringBuilder sb;
        Range range1;
        sb = new StringBuilder("[DetWordAutom  nstates=");
        sb.append(nstates());
        sb.append(" finals=");
        int ai[] = finals();
        Predef$ predef$ = Predef$.MODULE$;
        ClassTag classtag = ClassTag$.MODULE$.apply(scala/Tuple2);
        Array$ array$ = Array$.MODULE$;
        Object aobj[] = (Object[])scala.collection.IndexedSeqOptimized.class.zipWithIndex(new scala.collection.mutable.ArrayOps.ofInt(ai), new scala.Array..anon._cls2(classtag));
        public class .anonfun._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final Tuple2 apply(Tuple2 x$1)
            {
                return x$1.swap$mcII$sp();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;

        }

        Predef$ predef$1 = Predef$.MODULE$;
        ClassTag classtag1 = ClassTag$.MODULE$.apply(scala/Tuple2);
        Array$ array$1 = Array$.MODULE$;
        WrappedArray wrappedarray = Predef$.MODULE$.wrapRefArray((Object[])scala.collection.TraversableLike.class.map(new scala.collection.mutable.ArrayOps.ofRef(aobj), new .anonfun._cls1(), new scala.Array..anon._cls2(classtag1)));
        scala.collection.immutable.Map map = (scala.collection.immutable.Map)(GenMap)((Builder)(new MapBuilder(scala.collection.immutable.Map.EmptyMap..MODULE$)).$plus$plus$eq(wrappedarray)).result();
        sb.append(map.toString());
        sb.append(" delta=\n");
        Predef$ predef$2 = Predef$.MODULE$;
        int i = nstates();
        Range$ range$ = Range$.MODULE$;
        range1 = new Range(0, i, 1);
        serializable = new Serializable(sb) {

            public final Object apply(int i)
            {
                Predef$ predef$5 = Predef$.MODULE$;
                sb$1.append((new StringOps("%d->%s\n")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                    BoxesRunTime.boxToInteger(i), $outer.delta()[i]
                })))));
                if(i >= $outer._mthdefault().length) goto _L2; else goto _L1
_L1:
                Predef$ predef$6 = Predef$.MODULE$;
                sb$1.append((new StringOps("_>%s\n")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                    BoxesRunTime.boxToInteger($outer._mthdefault()[i])
                })))));
                  goto _L3
_L2:
                BoxedUnit.UNIT;
_L3:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            public final DetWordAutom $outer;
            public final StringBuilder sb$1;

            public 
            {
                if(DetWordAutom.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DetWordAutom.this;
                    this.sb$1 = sb$1;
                    super();
                    return;
                }
            }
        }
;
        range = range1;
        if(!range1.validateRangeBoundaries(serializable)) goto _L2; else goto _L1
_L1:
        int terminal1;
        int step1;
        int i1;
        i1 = range.start();
        terminal1 = range.terminalElement();
        step1 = range.step();
_L6:
        int j;
        if(i1 == terminal1)
            break; /* Loop/switch isn't completed */
        j = i1;
        Predef$ predef$3 = Predef$.MODULE$;
        sb.append(scala.collection.immutable.StringLike.class.format(new StringOps("%d->%s\n"), Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(j), delta()[j]
        })))));
        if(j >= _mthdefault().length) goto _L4; else goto _L3
_L3:
        Predef$ predef$4 = Predef$.MODULE$;
        sb.append(scala.collection.immutable.StringLike.class.format(new StringOps("_>%s\n"), Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(_mthdefault()[j])
        })))));
          goto _L5
_L4:
        BoxedUnit.UNIT;
_L5:
        JVM INSTR pop ;
        i1 += step1;
        if(true) goto _L6; else goto _L2
_L2:
        return sb.toString();
    }

    public DetWordAutom()
    {
    }
}
