// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSetLike.scala

package scala.collection.parallel;

import scala.Serializable;
import scala.collection.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.parallel:
//            ParIterableLike, ParSet

public interface ParSetLike
    extends GenSetLike, ParIterableLike
{

    public abstract ParSet empty();

    public abstract ParSet union(GenSet genset);

    public abstract ParSet diff(GenSet genset);

    // Unreferenced inner class scala/collection/parallel/ParSetLike$$anonfun$diff$1

/* anonymous class */
    public class .anonfun.diff._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Set apply(Set x$2)
        {
            return x$2.diff(that$2);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Set)v1);
        }

        public static final long serialVersionUID = 0L;
        private final GenSet that$2;

            public 
            {
                this.that$2 = that$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParSetLike$$anonfun$union$1

/* anonymous class */
    public class .anonfun.union._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Set apply(Set x$1)
        {
            return x$1.union(that$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Set)v1);
        }

        public static final long serialVersionUID = 0L;
        private final GenSet that$1;

            public 
            {
                this.that$1 = that$1;
                super();
            }
    }

}
