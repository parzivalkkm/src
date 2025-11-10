// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.Serializable;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.parallel:
//            ThreadPoolTasks, AdaptiveWorkStealingTasks, Task, Tasks

public interface AdaptiveWorkStealingThreadPoolTasks
    extends ThreadPoolTasks, AdaptiveWorkStealingTasks
{
    public class WrappedTask
        implements ThreadPoolTasks.WrappedTask, AdaptiveWorkStealingTasks.WrappedTask
    {

        public AdaptiveWorkStealingTasks.WrappedTask next()
        {
            return next;
        }

        public void next_$eq(AdaptiveWorkStealingTasks.WrappedTask x$1)
        {
            next = x$1;
        }

        public boolean shouldWaitFor()
        {
            return shouldWaitFor;
        }

        public void shouldWaitFor_$eq(boolean x$1)
        {
            shouldWaitFor = x$1;
        }

        public void compute()
        {
            AdaptiveWorkStealingTasks.WrappedTask.class.compute(this);
        }

        public void internal()
        {
            AdaptiveWorkStealingTasks.WrappedTask.class.internal(this);
        }

        public AdaptiveWorkStealingTasks.WrappedTask spawnSubtasks()
        {
            return AdaptiveWorkStealingTasks.WrappedTask.class.spawnSubtasks(this);
        }

        public void printChain()
        {
            AdaptiveWorkStealingTasks.WrappedTask.class.printChain(this);
        }

        public boolean owned()
        {
            return owned;
        }

        public void owned_$eq(boolean x$1)
        {
            owned = x$1;
        }

        public boolean completed()
        {
            return completed;
        }

        public void completed_$eq(boolean x$1)
        {
            completed = x$1;
        }

        public void start()
        {
            ThreadPoolTasks.WrappedTask.class.start(this);
        }

        public void sync()
        {
            ThreadPoolTasks.WrappedTask.class.sync(this);
        }

        public boolean tryCancel()
        {
            return ThreadPoolTasks.WrappedTask.class.tryCancel(this);
        }

        public void run()
        {
            ThreadPoolTasks.WrappedTask.class.run(this);
        }

        public void release()
        {
            ThreadPoolTasks.WrappedTask.class.release(this);
        }

        public Task body()
        {
            return body;
        }

        public Seq split()
        {
            return (Seq)body().split().map(new Serializable() {

                public final WrappedTask apply(Task b)
                {
                    return $outer.outer().newWrappedTask(b);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Task)v1);
                }

                public static final long serialVersionUID = 0L;
                private final WrappedTask $outer;

                public 
                {
                    if(WrappedTask.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WrappedTask.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public AdaptiveWorkStealingThreadPoolTasks scala$collection$parallel$AdaptiveWorkStealingThreadPoolTasks$WrappedTask$$$outer()
        {
            return $outer;
        }

        public AdaptiveWorkStealingTasks scala$collection$parallel$AdaptiveWorkStealingTasks$WrappedTask$$$outer()
        {
            return scala$collection$parallel$AdaptiveWorkStealingThreadPoolTasks$WrappedTask$$$outer();
        }

        public ThreadPoolTasks scala$collection$parallel$ThreadPoolTasks$WrappedTask$$$outer()
        {
            return scala$collection$parallel$AdaptiveWorkStealingThreadPoolTasks$WrappedTask$$$outer();
        }

        public Tasks scala$collection$parallel$Tasks$WrappedTask$$$outer()
        {
            return scala$collection$parallel$AdaptiveWorkStealingThreadPoolTasks$WrappedTask$$$outer();
        }

        private final Task body;
        public final AdaptiveWorkStealingThreadPoolTasks $outer;
        private volatile AdaptiveWorkStealingTasks.WrappedTask next;
        private volatile boolean shouldWaitFor;
        private volatile boolean owned;
        private volatile boolean completed;

        public WrappedTask(Task body)
        {
            this.body = body;
            if(AdaptiveWorkStealingThreadPoolTasks.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = AdaptiveWorkStealingThreadPoolTasks.this;
                super();
                Tasks.WrappedTask.class.$init$(this);
                ThreadPoolTasks.WrappedTask.class.$init$(this);
                AdaptiveWorkStealingTasks.WrappedTask.class.$init$(this);
                return;
            }
        }
    }


    public abstract WrappedTask newWrappedTask(Task task);
}
