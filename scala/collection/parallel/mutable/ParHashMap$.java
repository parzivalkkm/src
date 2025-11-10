// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParMapFactory;
import scala.collection.immutable.List;
import scala.collection.mutable.DefaultEntry;
import scala.collection.mutable.HashTable;
import scala.collection.parallel.Combiner;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParHashMap, ParHashMapCombiner$

public final class ParHashMap$ extends ParMapFactory
    implements Serializable
{

    public int iters()
    {
        return iters;
    }

    public void iters_$eq(int x$1)
    {
        iters = x$1;
    }

    public ParHashMap empty()
    {
        return new ParHashMap();
    }

    public Combiner newCombiner()
    {
        return ParHashMapCombiner$.MODULE$.apply();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParMapFactory.CanCombineFromMap(this);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    private ParHashMap$()
    {
        iters = 0;
    }

    public static final ParHashMap$ MODULE$ = this;
    private int iters;

    static 
    {
        new ParHashMap$();
    }

    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$2

/* anonymous class */
    public class anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(int i)
        {
            return $outer.scala$collection$parallel$mutable$ParHashMap$$checkBucket(i);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        private final ParHashMap $outer;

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


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$3

/* anonymous class */
    public class anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(int i)
        {
            return $outer.scala$collection$parallel$mutable$ParHashMap$$checkEntry(i);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        private final ParHashMap $outer;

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


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends scala.runtime.AbstractFunction2.mcIII.sp
        implements Serializable
    {

        public final int apply(int acc, int c)
        {
            return apply$mcIII$sp(acc, c);
        }

        public int apply$mcIII$sp(int acc, int c)
        {
            return acc + $outer.scala$collection$parallel$mutable$ParHashMap$$count$1($outer.table()[c]);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
        }

        public static final long serialVersionUID = 0L;
        private final ParHashMap $outer;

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


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$readObject$1

/* anonymous class */
    public class anonfun.readObject._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final DefaultEntry apply()
        {
            return $outer.createNewEntry(in$1.readObject(), in$1.readObject());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final ParHashMap $outer;
        private final ObjectInputStream in$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.in$1 = in$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$writeObject$1

/* anonymous class */
    public class anonfun.writeObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(DefaultEntry entry)
        {
            out$1.writeObject(entry.key());
            out$1.writeObject(entry.value());
        }

        public final volatile Object apply(Object v1)
        {
            apply((DefaultEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectOutputStream out$1;

            public 
            {
                this.out$1 = out$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$brokenInvariants$1

/* anonymous class */
    public class anonfun.brokenInvariants._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(List x)
        {
            return x;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/mutable/ParHashMap$$anonfun$brokenInvariants$2

/* anonymous class */
    public class anonfun.brokenInvariants._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(List x)
        {
            return x;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
