// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.Option;
import scala.Serializable;
import scala.collection.Seq;
import scala.runtime.BoxedUnit;

public interface Task
{

    public abstract Object repr();

    public abstract void leaf(Option option);

    public abstract Object result();

    public abstract void result_$eq(Object obj);

    public abstract boolean shouldSplitFurther();

    public abstract Seq split();

    public abstract void merge(Object obj);

    public abstract Throwable throwable();

    public abstract void throwable_$eq(Throwable throwable1);

    public abstract void forwardThrowable();

    public abstract void tryLeaf(Option option);

    public abstract void tryMerge(Object obj);

    public abstract void mergeThrowables(Task task);

    public abstract void signalAbort();

    // Unreferenced inner class scala/collection/parallel/Task$$anonfun$tryLeaf$1

/* anonymous class */
    public class .anonfun.tryLeaf._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            apply$mcV$sp();
        }

        public void apply$mcV$sp()
        {
            $outer.leaf(lastres$1);
            $outer.result_$eq($outer.result());
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Task $outer;
        private final Option lastres$1;

            public 
            {
                if(Task.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Task.this;
                    this.lastres$1 = lastres$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/parallel/Task$$anonfun$tryLeaf$2

/* anonymous class */
    public class .anonfun.tryLeaf._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.signalAbort();
        }

        public void apply$mcV$sp()
        {
            $outer.signalAbort();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final Task $outer;

            public 
            {
                if(Task.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Task.this;
                    super();
                    return;
                }
            }
    }

}
