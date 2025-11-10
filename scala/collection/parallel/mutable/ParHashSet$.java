// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.mutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.DebugUtils$;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParSetFactory;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashSetCombiner$, ParHashSet

public final class ParHashSet$ extends ParSetFactory
    implements Serializable
{

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParSetFactory.GenericCanCombineFrom(this);
    }

    public Combiner newBuilder()
    {
        return newCombiner();
    }

    public Combiner newCombiner()
    {
        return ParHashSetCombiner$.MODULE$.apply();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    private ParHashSet$()
    {
    }

    public static final ParHashSet$ MODULE$ = this;

    static 
    {
        new ParHashSet$();
    }

    // Unreferenced inner class scala/collection/parallel/mutable/ParHashSet$$anonfun$readObject$1

/* anonymous class */
    public class anonfun.readObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object obj)
        {
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashSet$$anonfun$debugInformation$1

/* anonymous class */
    public class anonfun.debugInformation._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Function1 append)
        {
            append.apply("Parallel flat hash table set");
            append.apply((new StringBuilder()).append("No. elems: ").append(BoxesRunTime.boxToInteger($outer.tableSize())).toString());
            append.apply((new StringBuilder()).append("Table length: ").append(BoxesRunTime.boxToInteger($outer.table().length)).toString());
            append.apply("Table: ");
            append.apply(DebugUtils$.MODULE$.arrayString(((Object) ($outer.table())), 0, $outer.table().length));
            append.apply("Sizemap: ");
            append.apply(DebugUtils$.MODULE$.arrayString($outer.sizemap(), 0, $outer.sizemap().length));
        }

        public final volatile Object apply(Object v1)
        {
            apply((Function1)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ParHashSet $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
