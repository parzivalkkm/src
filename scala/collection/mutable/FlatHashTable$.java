// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlatHashTable.scala

package scala.collection.mutable;

import java.io.ObjectOutputStream;
import scala.Predef$;
import scala.Serializable;
import scala.collection.*;
import scala.math.package$;
import scala.runtime.*;
import scala.util.Random;

// Referenced classes of package scala.collection.mutable:
//            StringBuilder, FlatHashTable, ArrayOps

public final class FlatHashTable$
{

    public final ThreadLocal seedGenerator()
    {
        return new ThreadLocal() {

            public Random initialValue()
            {
                return new Random();
            }

            public volatile Object initialValue()
            {
                return initialValue();
            }

        }
;
    }

    public int defaultLoadFactor()
    {
        return 450;
    }

    public final int loadFactorDenum()
    {
        return 1000;
    }

    public int sizeForThreshold(int size, int _loadFactor)
    {
        return package$.MODULE$.max(32, (int)(((long)size * (long)loadFactorDenum()) / (long)_loadFactor));
    }

    public int newThreshold(int _loadFactor, int size)
    {
        boolean flag = _loadFactor < 1000 / 2;
        Predef$ predef$ = Predef$.MODULE$;
        if(flag)
            return (int)(((long)size * (long)_loadFactor) / (long)1000);
        else
            throw new AssertionError((new StringBuilder()).append("assertion failed: ").append("loadFactor too large; must be < 0.5").toString());
    }

    private FlatHashTable$()
    {
    }

    public static final FlatHashTable$ MODULE$ = this;

    static 
    {
        new FlatHashTable$();
    }

    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            for(; i() < $outer.table().length && $outer.table()[i()] == null; i_$eq(i() + 1));
            return i() < $outer.table().length;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            i_$eq(i() + 1);
            $outer.table()[i() - 1];
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private int i;
        private final FlatHashTable $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    i = 0;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anonfun$serializeTo$1

/* anonymous class */
    public class anonfun.serializeTo._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x$1)
        {
            out$1.writeObject(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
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


    // Unreferenced inner class scala/collection/mutable/FlatHashTable$$anonfun$checkConsistent$1

/* anonymous class */
    public class anonfun.checkConsistent._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            Serializable serializable;
label0:
            {
                if($outer.table()[i] != null && !$outer.containsEntry($outer.table()[i]))
                {
                    serializable = new Serializable(i) {

                        public final String apply()
                        {
    public class anonfun.checkConsistent._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int i)
        {
            apply$mcVI$sp(i);
        }

        public void apply$mcVI$sp(int i)
        {
            Serializable serializable;
label0:
            {
                if($outer.table()[i] != null && !$outer.containsEntry($outer.table()[i]))
                {
                    serializable = new Serializable(i)                             return (new StringBuilder()).append(i$1).append(" ").append($outer.outer.table()[i$1]).append(" ").append(Predef$.MODULE$.refArrayOps($outer.outer.table()).mkString()).toString();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        public final anonfun.checkConsistent._cls1 $outer;
                        public final int i$1;

                    public 
                    {
                        if(anonfun.checkConsistent._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.checkConsistent._cls1.this;
                            this.i$1 = i$1;
                            super();
                            return;
                        }
                    }
                    }
;
                    Predef$ predef$ = Predef$.MODULE$;
                    if(true)
                        break label0;
                }
                return;
            }
            throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(serializable.apply()).toString());
        }

        public FlatHashTable scala$collection$mutable$FlatHashTable$$anonfun$$$outer()
        {
            return $outer;
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final FlatHashTable $outer;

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
