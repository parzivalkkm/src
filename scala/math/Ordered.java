// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ordered.scala

package scala.math;


// Referenced classes of package scala.math:
//            Ordered$, Ordering

public interface Ordered
    extends Comparable
{

    public abstract int compare(Object obj);

    public abstract boolean $less(Object obj);

    public abstract boolean $greater(Object obj);

    public abstract boolean $less$eq(Object obj);

    public abstract boolean $greater$eq(Object obj);

    public abstract int compareTo(Object obj);

    // Unreferenced inner class scala/math/Ordered$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements Ordered
    {
            private class class
            {

                public static boolean $less(Ordered $this, Object that)
                {
                    return $this.compare(that) < 0;
                }

                public static boolean $greater(Ordered $this, Object that)
                {
                    return $this.compare(that) > 0;
                }

                public static boolean $less$eq(Ordered $this, Object that)
                {
                    return $this.compare(that) <= 0;
                }

                public static boolean $greater$eq(Ordered $this, Object that)
                {
                    return $this.compare(that) >= 0;
                }

                public static int compareTo(Ordered $this, Object that)
                {
                    return $this.compare(that);
                }

                public static void $init$(Ordered ordered)
                {
                }
            }


        public boolean $less(Object that)
        {
            return class..less(this, that);
        }

        public boolean $greater(Object that)
        {
            return class..greater(this, that);
        }

        public boolean $less$eq(Object that)
        {
            return class..less.eq(this, that);
        }

        public boolean $greater$eq(Object that)
        {
            return class..greater.eq(this, that);
        }

        public int compareTo(Object that)
        {
            return class.compareTo(this, that);
        }

        public int compare(Object that)
        {
            return ord$1.compare(x$1, that);
        }

        private final Object x$1;
        private final Ordering ord$1;

            public 
            {
                this.x$1 = x$1;
                this.ord$1 = ord$1;
                super();
                class..init.(this);
            }
    }

}
