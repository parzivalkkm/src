// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            Tasks, Task

public interface AdaptiveWorkStealingTasks
    extends Tasks
{
    public interface WrappedTask
        extends Tasks.WrappedTask
    {

        public abstract WrappedTask next();

        public abstract void next_$eq(WrappedTask wrappedtask);

        public abstract boolean shouldWaitFor();

        public abstract void shouldWaitFor_$eq(boolean flag);

        public abstract Seq split();

        public abstract void compute();

        public abstract void internal();

        public abstract WrappedTask spawnSubtasks();

        public abstract void printChain();

        public abstract AdaptiveWorkStealingTasks scala$collection$parallel$AdaptiveWorkStealingTasks$WrappedTask$$$outer();

        // Unreferenced inner class scala/collection/parallel/AdaptiveWorkStealingTasks$WrappedTask$$anonfun$spawnSubtasks$1

/* anonymous class */
        public class .anonfun.spawnSubtasks._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(WrappedTask t)
            {
                t.eq((WrappedTask)last$1.elem);
                last$1.elem = t;
                t.start();
            }

            public final volatile Object apply(Object v1)
            {
                apply((WrappedTask)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectRef last$1;

                public 
                {
                    this.last$1 = last$1;
                    super();
                }
        }

    }

    public abstract class WrappedTask.class
    {

        public static void compute(WrappedTask $this)
        {
            if($this.body().shouldSplitFurther())
            {
                $this.internal();
                $this.release();
            } else
            {
                $this.body().tryLeaf(None$.MODULE$);
                $this.release();
            }
        }

        public static void internal(WrappedTask $this)
        {
            WrappedTask last = $this.spawnSubtasks();
            last.body().tryLeaf(None$.MODULE$);
            last.release();
            $this.body().result_$eq(last.body().result());
            $this.body().throwable_$eq(last.body().throwable());
            do
            {
                if(last.next() == null)
                    return;
                if((last = last.next()).tryCancel())
                {
                    last.body().tryLeaf(new Some($this.body().result()));
                    last.release();
                } else
                {
                    last.sync();
                }
                $this.body().tryMerge(last.body().repr());
            } while(true);
        }

        public static WrappedTask spawnSubtasks(WrappedTask $this)
        {
            ObjectRef last = new ObjectRef(null);
            WrappedTask head = $this;
            do
            {
                Seq subtasks = head.split();
                head = (WrappedTask)subtasks.head();
                ((IterableLike)((SeqLike)subtasks.tail()).reverse()).foreach($this. new Serializable(last)         public class .anonfun.spawnSubtasks._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(WrappedTask t)
            {
                t.eq((WrappedTask)last$1.elem);
                last$1.elem = t;
                t.start();
            }

            public final volatile Object apply(Object v1)
            {
                apply((WrappedTask)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectRef last$1;

                public 
                {
                    this.last$1 = last$1;
                    super();
                }
        }
);
            } while(head.body().shouldSplitFurther());
            head.eq((WrappedTask)last.elem);
            return head;
        }

        public static void printChain(WrappedTask $this)
        {
            WrappedTask curr = $this;
            String chain = "chain: ";
            do
            {
                if(curr == null)
                {
                    Predef$.MODULE$.println(chain);
                    return;
                }
                chain = (new StringBuilder()).append(chain).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(curr), " ---> ")).toString();
                curr = curr.next();
            } while(true);
        }

        public static void $init$(WrappedTask $this)
        {
            $this.eq(null);
            $this.eq(true);
        }
    }


    public abstract WrappedTask newWrappedTask(Task task);
}
