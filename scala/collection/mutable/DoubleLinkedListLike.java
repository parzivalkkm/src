// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleLinkedListLike.scala

package scala.collection.mutable;

import scala.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            LinkedListLike, Seq

public interface DoubleLinkedListLike
    extends LinkedListLike
{

    public abstract void scala$collection$mutable$DoubleLinkedListLike$$super$insert(Seq seq);

    public abstract Seq prev();

    public abstract void prev_$eq(Seq seq);

    public abstract Seq append(Seq seq);

    public abstract void insert(Seq seq);

    public abstract void remove();

    public abstract Seq drop(int i);

    public abstract Seq tail();

    public abstract Object apply(int i);

    public abstract void update(int i, Object obj);

    public abstract Option get(int i);

    // Unreferenced inner class scala/collection/mutable/DoubleLinkedListLike$$anonfun$get$1

/* anonymous class */
    public class .anonfun.get._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Some apply(Seq x)
        {
            return new Some(((LinkedListLike)x).elem());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Seq)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/mutable/DoubleLinkedListLike$$anonfun$get$2

/* anonymous class */
    public class .anonfun.get._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final None$ apply()
        {
            return None$.MODULE$;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/mutable/DoubleLinkedListLike$$anonfun$apply$1

/* anonymous class */
    public class .anonfun.apply._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Seq x$1)
        {
            return ((LinkedListLike)x$1).elem();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Seq)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/mutable/DoubleLinkedListLike$$anonfun$apply$2

/* anonymous class */
    public class .anonfun.apply._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Nothing$ apply()
        {
            return class.scala.collection.mutable.DoubleLinkedListLike..outofbounds($outer, n$1);
        }

        public final volatile Object apply()
        {
            throw apply();
        }

        public static final long serialVersionUID = 0L;
        private final DoubleLinkedListLike $outer;
        private final int n$1;

            public 
            {
                if(DoubleLinkedListLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DoubleLinkedListLike.this;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }

        private class class
        {

            public static Seq append(DoubleLinkedListLike $this, Seq that)
            {
                if(!$this.isEmpty()) goto _L2; else goto _L1
_L1:
                that;
                  goto _L3
_L2:
                if(!((LinkedListLike)$this.next()).isEmpty()) goto _L5; else goto _L4
_L4:
                $this.next_$eq(that);
                if(that.nonEmpty())
                    ((DoubleLinkedListLike)that).prev_$eq((Seq)$this.repr());
                BoxedUnit.UNIT;
                  goto _L6
_L5:
                ((DoubleLinkedListLike)$this.next()).append(that);
_L6:
                JVM INSTR pop ;
                (Seq)$this.repr();
_L3:
                return;
            }

            public static void insert(DoubleLinkedListLike $this, Seq that)
            {
                $this.scala$collection$mutable$DoubleLinkedListLike$$super$insert(that);
                if(that.nonEmpty())
                    ((DoubleLinkedListLike)that).prev_$eq((Seq)$this.repr());
            }

            public static void remove(DoubleLinkedListLike $this)
            {
                if($this.nonEmpty())
                {
                    ((DoubleLinkedListLike)$this.next()).prev_$eq($this.prev());
                    if($this.prev() != null)
                        ((LinkedListLike)$this.prev()).next_$eq($this.next());
                }
            }

            private static Object atLocation(DoubleLinkedListLike $this, int n, Function1 f, Function0 onOutOfBounds)
            {
                if(!$this.isEmpty()) goto _L2; else goto _L1
_L1:
                onOutOfBounds.apply();
                  goto _L3
_L2:
                Seq loc;
                loc = (Seq)$this.repr();
                for(int left = n; left > 0;)
                {
                    loc = ((LinkedListLike)loc).next();
                    left--;
                    ((LinkedListLike)loc).isEmpty() ? onOutOfBounds.apply() : BoxedUnit.UNIT;
                }

                f.apply(loc);
_L3:
                return;
            }

            public static Nothing$ scala$collection$mutable$DoubleLinkedListLike$$outofbounds(DoubleLinkedListLike $this, int n)
            {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
            }

            public static Seq drop(DoubleLinkedListLike $this, int n)
            {
                return (Seq)scala.collection.IterableLike.class.drop($this, n);
            }

            public static Seq tail(DoubleLinkedListLike $this)
            {
                return $this.drop(1);
            }

            public static Object apply(DoubleLinkedListLike $this, int n)
            {
                return atLocation($this, n, $this. new Serializable()     public class .anonfun.apply._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Seq x$1)
        {
            return ((LinkedListLike)x$1).elem();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Seq)v1);
        }

        public static final long serialVersionUID = 0L;

    }
, $this. new Serializable(n)     public class .anonfun.apply._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Nothing$ apply()
        {
            return class.scala.collection.mutable.DoubleLinkedListLike..outofbounds($outer, n$1);
        }

        public final volatile Object apply()
        {
            throw apply();
        }

        public static final long serialVersionUID = 0L;
        private final DoubleLinkedListLike $outer;
        private final int n$1;

            public 
            {
                if(DoubleLinkedListLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DoubleLinkedListLike.this;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }
);
            }

            public static void update(DoubleLinkedListLike $this, int n, Object x)
            {
                atLocation($this, n, $this. new Serializable(x) {

                    public final void apply(Seq x$2)
                    {
                        ((LinkedListLike)x$2).elem_$eq(x$3);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((Seq)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final Object x$3;

            public 
            {
                this.x$3 = x$3;
                super();
            }
                }
, $this. new Serializable(n) {

                    public final Nothing$ apply()
                    {
                        return class.scala.collection.mutable.DoubleLinkedListLike..outofbounds($outer, n$2);
                    }

                    public final volatile Object apply()
                    {
                        throw apply();
                    }

                    public static final long serialVersionUID = 0L;
                    private final DoubleLinkedListLike $outer;
                    private final int n$2;

            public 
            {
                if(DoubleLinkedListLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DoubleLinkedListLike.this;
                    this.n$2 = n$2;
                    super();
                    return;
                }
            }
                }
);
            }

            public static Option get(DoubleLinkedListLike $this, int n)
            {
                return (Option)atLocation($this, n, $this. new Serializable()     public class .anonfun.get._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Some apply(Seq x)
        {
            return new Some(((LinkedListLike)x).elem());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Seq)v1);
        }

        public static final long serialVersionUID = 0L;

    }
, $this. new Serializable()     public class .anonfun.get._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final None$ apply()
        {
            return None$.MODULE$;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }
);
            }

            public static void $init$(DoubleLinkedListLike doublelinkedlistlike)
            {
            }
        }

    }

}
