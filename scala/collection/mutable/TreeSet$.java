// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeSet.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.SortedSet;
import scala.collection.generic.MutableSortedSetFactory;
import scala.math.Ordering;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            TreeSet

public final class TreeSet$ extends MutableSortedSetFactory
    implements Serializable
{

    public TreeSet empty(Ordering ordering)
    {
        return new TreeSet(ordering);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile SortedSet empty(Ordering ord)
    {
        return empty(ord);
    }

    private TreeSet$()
    {
    }

    public static final TreeSet$ MODULE$ = this;

    static 
    {
        new TreeSet$();
    }

    // Unreferenced inner class scala/collection/mutable/TreeSet$$anonfun$iterator$1

/* anonymous class */
    public class anonfun.iterator._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object e)
        {
            return !$outer.scala$collection$mutable$TreeSet$$isLeftAcceptable($outer.scala$collection$mutable$TreeSet$$from(), $outer.ordering(), e);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final TreeSet $outer;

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


    // Unreferenced inner class scala/collection/mutable/TreeSet$$anonfun$iterator$2

/* anonymous class */
    public class anonfun.iterator._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object e)
        {
            return $outer.scala$collection$mutable$TreeSet$$isRightAcceptable($outer.scala$collection$mutable$TreeSet$$until(), $outer.ordering(), e);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final TreeSet $outer;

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
