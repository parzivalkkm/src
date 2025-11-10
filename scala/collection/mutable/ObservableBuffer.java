// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObservableBuffer.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.script.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            Buffer, Publisher, Undoable, ArrayBuffer

public interface ObservableBuffer
    extends Buffer, Publisher
{

    public abstract ObservableBuffer scala$collection$mutable$ObservableBuffer$$super$$plus$eq(Object obj);

    public abstract ObservableBuffer scala$collection$mutable$ObservableBuffer$$super$$plus$eq$colon(Object obj);

    public abstract void scala$collection$mutable$ObservableBuffer$$super$update(int i, Object obj);

    public abstract Object scala$collection$mutable$ObservableBuffer$$super$remove(int i);

    public abstract void scala$collection$mutable$ObservableBuffer$$super$clear();

    public abstract void scala$collection$mutable$ObservableBuffer$$super$insertAll(int i, Traversable traversable);

    public abstract ObservableBuffer $plus$eq(Object obj);

    public abstract ObservableBuffer $plus$plus$eq(TraversableOnce traversableonce);

    public abstract ObservableBuffer $plus$eq$colon(Object obj);

    public abstract void update(int i, Object obj);

    public abstract Object remove(int i);

    public abstract void clear();

    public abstract void insertAll(int i, Traversable traversable);

    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anon$2

/* anonymous class */
    public class .anon._cls2 extends Include
        implements Undoable
    {

        public void undo()
        {
            $outer.trimEnd(1);
        }

        private final ObservableBuffer $outer;

            public 
            {
                if(ObservableBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableBuffer.this;
                    super(End$.MODULE$, element$1);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anon$3

/* anonymous class */
    public class .anon._cls3 extends Include
        implements Undoable
    {

        public void undo()
        {
            $outer.trimStart(1);
        }

        private final ObservableBuffer $outer;

            public 
            {
                if(ObservableBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableBuffer.this;
                    super(Start$.MODULE$, element$2);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anon$4

/* anonymous class */
    public class .anon._cls4 extends Update
        implements Undoable
    {

        public void undo()
        {
            $outer.update(n$1, oldelement$1);
        }

        private final ObservableBuffer $outer;
        private final Object oldelement$1;
        private final int n$1;

            public 
            {
                if(ObservableBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableBuffer.this;
                    this.oldelement$1 = oldelement$1;
                    this.n$1 = n$1;
                    super(new Index(n$1), newelement$1);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anon$5

/* anonymous class */
    public class .anon._cls5 extends Remove
        implements Undoable
    {

        public void undo()
        {
            $outer.insert(n$2, Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                oldelement$2
            }))));
        }

        private final ObservableBuffer $outer;
        private final Object oldelement$2;
        private final int n$2;

            public 
            {
                if(ObservableBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableBuffer.this;
                    this.oldelement$2 = oldelement$2;
                    this.n$2 = n$2;
                    super(new Index(n$2), oldelement$2);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anon$6

/* anonymous class */
    public class .anon._cls6 extends Reset
        implements Undoable
    {

        public void undo()
        {
            throw new UnsupportedOperationException("cannot undo");
        }

    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Script
        implements Undoable
    {

        public void undo()
        {
            throw new UnsupportedOperationException("cannot undo");
        }

    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Script apply(Script x0$1, Object x1$1)
        {
            Tuple2 tuple2 = new Tuple2(x0$1, x1$1);
            if(tuple2 != null)
            {
                curr$1.elem = curr$1.elem + 1;
                return (Script)((ArrayBuffer)tuple2._1()).$plus$eq(new Include(new Index(curr$1.elem), tuple2._2()));
            } else
            {
                throw new MatchError(tuple2);
            }
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Script)v1, v2);
        }

        public static final long serialVersionUID = 0L;
        private final IntRef curr$1;

            public 
            {
                this.curr$1 = curr$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableBuffer$$anonfun$$plus$plus$eq$1

/* anonymous class */
    public class .anonfun..plus.plus.eq._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ObservableBuffer apply(Object x)
        {
            return $outer.$plus$eq(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final ObservableBuffer $outer;

            public 
            {
                if(ObservableBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableBuffer.this;
                    super();
                    return;
                }
            }
    }

}
