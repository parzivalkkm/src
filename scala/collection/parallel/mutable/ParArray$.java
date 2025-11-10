// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParArray.scala

package scala.collection.parallel.mutable;

import scala.*;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParFactory;
import scala.collection.mutable.Builder;
import scala.collection.parallel.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            package$, ResizableParArrayCombiner$, ParArray, ExposedArraySeq, 
//            ResizableParArrayCombiner

public final class ParArray$ extends ParFactory
    implements Serializable
{

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParFactory.GenericCanCombineFrom(this);
    }

    public Combiner newBuilder()
    {
        return newCombiner();
    }

    public Combiner newCombiner()
    {
        return package$.MODULE$.ParArrayCombiner().apply();
    }

    public ParArray handoff(Object arr)
    {
        return wrapOrRebuild(arr, ScalaRunTime$.MODULE$.array_length(arr));
    }

    public ParArray handoff(Object arr, int sz)
    {
        return wrapOrRebuild(arr, sz);
    }

    private ParArray wrapOrRebuild(Object arr, int sz)
    {
        ParArray pararray;
        if(arr instanceof Object[])
        {
            Object aobj[] = (Object[])arr;
            pararray = new ParArray(new ExposedArraySeq(aobj, sz));
        } else
        {
            pararray = new ParArray(new ExposedArraySeq(ScalaRunTime$.MODULE$.toObjectArray(arr), sz));
        }
        return pararray;
    }

    public ParArray createFromCopy(Object arr[], ClassTag evidence$1)
    {
        Object newarr[] = (Object[])evidence$1.newArray(arr.length);
        Array$.MODULE$.copy(((Object) (arr)), 0, ((Object) (newarr)), 0, arr.length);
        return handoff(((Object) (newarr)));
    }

    public ParArray fromTraversables(Seq xss)
    {
        ResizableParArrayCombiner cb = package$.MODULE$.ParArrayCombiner().apply();
        xss.foreach(new Serializable(cb) {

            public final ResizableParArrayCombiner apply(GenTraversableOnce xs)
            {
                return (ResizableParArrayCombiner)cb$1.$plus$plus$eq(xs.seq());
            }

            public final volatile Object apply(Object v1)
            {
                return apply((GenTraversableOnce)v1);
            }

            public static final long serialVersionUID = 0L;
            private final ResizableParArrayCombiner cb$1;

            public 
            {
                this.cb$1 = cb$1;
                super();
            }
        }
);
        return (ParArray)cb.result();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    private ParArray$()
    {
    }

    public static final ParArray$ MODULE$ = this;

    static 
    {
        new ParArray$();
    }

    // Unreferenced inner class scala/collection/parallel/mutable/ParArray$$anonfun$scan$1

/* anonymous class */
    public class anonfun.scan._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(scala.collection.parallel.ParIterableLike.ScanTree tree)
        {
            $outer.tasksupport().executeAndWaitResult(new ParArray.ScanToArray($outer, tree, z$1, op$1, targetarr$1));
        }

        public final volatile Object apply(Object v1)
        {
            apply((scala.collection.parallel.ParIterableLike.ScanTree)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ParArray $outer;
        private final Object z$1;
        private final Function2 op$1;
        private final Object targetarr$1[];

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    this.targetarr$1 = targetarr$1;
                    super();
                    return;
                }
            }
    }

}
