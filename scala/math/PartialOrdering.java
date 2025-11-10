// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PartialOrdering.scala

package scala.math;

import scala.Option;

// Referenced classes of package scala.math:
//            Equiv

public interface PartialOrdering
    extends Equiv
{

    public abstract Option tryCompare(Object obj, Object obj1);

    public abstract boolean lteq(Object obj, Object obj1);

    public abstract boolean gteq(Object obj, Object obj1);

    public abstract boolean lt(Object obj, Object obj1);

    public abstract boolean gt(Object obj, Object obj1);

    public abstract boolean equiv(Object obj, Object obj1);

    public abstract PartialOrdering reverse();

    // Unreferenced inner class scala/math/PartialOrdering$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements PartialOrdering
    {
            private class class
            {

                public static boolean gteq(PartialOrdering $this, Object x, Object y)
                {
                    return $this.lteq(y, x);
                }

                public static boolean lt(PartialOrdering $this, Object x, Object y)
                {
                    return $this.lteq(x, y) && !$this.equiv(x, y);
                }

                public static boolean gt(PartialOrdering $this, Object x, Object y)
                {
                    return $this.gteq(x, y) && !$this.equiv(x, y);
                }

                public static boolean equiv(PartialOrdering $this, Object x, Object y)
                {
                    return $this.lteq(x, y) && $this.lteq(y, x);
                }

                public static PartialOrdering reverse(PartialOrdering $this)
                {
                    return $this. new PartialOrdering()     public class .anon._cls1
        implements PartialOrdering
    {;
                }

                public static void $init$(PartialOrdering partialordering)
                {
                }
            }


        public boolean gteq(Object x, Object y)
        {
            return class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return class.equiv(this, x, y);
        }

        public PartialOrdering reverse()
        {
            return $outer;
        }

        public boolean lteq(Object x, Object y)
        {
            return $outer.lteq(y, x);
        }

        public Option tryCompare(Object x, Object y)
        {
            return $outer.tryCompare(y, x);
        }

        private final PartialOrdering $outer;

            public 
            {
                if(PartialOrdering.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PartialOrdering.this;
                    super();
                    class..init.(this);
                    return;
                }
            }
    }

}
