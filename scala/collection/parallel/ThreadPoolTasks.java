// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import scala.Function0;
import scala.Serializable;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction0;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel:
//            Tasks, Task, ThreadPoolTasks$

public interface ThreadPoolTasks
    extends Tasks
{
    public interface WrappedTask
        extends Runnable, Tasks.WrappedTask
    {

        public abstract boolean owned();

        public abstract void owned_$eq(boolean flag);

        public abstract boolean completed();

        public abstract void completed_$eq(boolean flag);

        public abstract void start();

        public abstract void sync();

        public abstract boolean tryCancel();

        public abstract void run();

        public abstract void release();

        public abstract ThreadPoolTasks scala$collection$parallel$ThreadPoolTasks$WrappedTask$$$outer();
    }

    public abstract class WrappedTask.class
    {

        public static void start(WrappedTask $this)
        {
            WrappedTask wrappedtask = $this;
            JVM INSTR monitorenter ;
            ThreadPoolExecutor threadpoolexecutor = $this.outer().executor();
            JVM INSTR monitorenter ;
            class.scala.collection.parallel.ThreadPoolTasks..incrTasks($this.outer());
            $this.outer().executor().submit($this);
            $this;
            JVM INSTR monitorexit ;
            return;
            threadpoolexecutor;
            JVM INSTR monitorexit ;
              goto _L1
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
_L1:
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
        }

        public static void sync(WrappedTask $this)
        {
            WrappedTask wrappedtask = $this;
            JVM INSTR monitorenter ;
            ThreadPoolExecutor threadpoolexecutor = $this.outer().executor();
            JVM INSTR monitorenter ;
            int coresize = $this.outer().executor().getCorePoolSize();
            if(coresize < $this.outer().totaltasks())
                $this.outer().executor().setCorePoolSize(coresize + 1);
_L2:
            if(!$this.completed())
                break MISSING_BLOCK_LABEL_79;
            $this;
            JVM INSTR monitorexit ;
            return;
            $this.wait();
            if(true) goto _L2; else goto _L1
_L1:
            threadpoolexecutor;
            JVM INSTR monitorexit ;
              goto _L3
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
_L3:
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
        }

        public static boolean tryCancel(WrappedTask $this)
        {
            WrappedTask wrappedtask = $this;
            JVM INSTR monitorenter ;
            Boolean boolean1;
            if($this.owned())
            {
                boolean1 = BoxesRunTime.boxToBoolean(false);
            } else
            {
                $this.eq(true);
                boolean1 = BoxesRunTime.boxToBoolean(true);
            }
            $this;
            JVM INSTR monitorexit ;
            return BoxesRunTime.unboxToBoolean(boolean1);
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
        }

        public static void run(WrappedTask $this)
        {
            boolean isOkToRun = false;
            WrappedTask wrappedtask = $this;
            JVM INSTR monitorenter ;
            if(!$this.owned())
            {
                $this.eq(true);
                isOkToRun = true;
            }
            $this;
            JVM INSTR monitorexit ;
            if(isOkToRun)
                $this.compute();
            return;
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
        }

        public static void release(WrappedTask $this)
        {
            WrappedTask wrappedtask = $this;
            JVM INSTR monitorenter ;
            $this.eq(true);
            ThreadPoolExecutor threadpoolexecutor = $this.outer().executor();
            JVM INSTR monitorenter ;
            class.scala.collection.parallel.ThreadPoolTasks..decrTasks($this.outer());
            $this.notifyAll();
            $this;
            JVM INSTR monitorexit ;
            return;
            threadpoolexecutor;
            JVM INSTR monitorexit ;
              goto _L1
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
_L1:
            wrappedtask;
            JVM INSTR monitorexit ;
            throw ;
        }

        public static void $init$(WrappedTask $this)
        {
            $this.eq(false);
            $this.eq(false);
        }

        private class class
        {

            public static ThreadPoolExecutor executor(ThreadPoolTasks $this)
            {
                return $this.environment();
            }

            public static LinkedBlockingQueue queue(ThreadPoolTasks $this)
            {
                return (LinkedBlockingQueue)$this.executor().getQueue();
            }

            public static void scala$collection$parallel$ThreadPoolTasks$$incrTasks(ThreadPoolTasks $this)
            {
                ThreadPoolTasks threadpooltasks = $this;
                JVM INSTR monitorenter ;
                $this.totaltasks_$eq($this.totaltasks() + 1);
                $this;
                JVM INSTR monitorexit ;
                return;
                threadpooltasks;
                JVM INSTR monitorexit ;
                throw ;
            }

            public static void scala$collection$parallel$ThreadPoolTasks$$decrTasks(ThreadPoolTasks $this)
            {
                ThreadPoolTasks threadpooltasks = $this;
                JVM INSTR monitorenter ;
                $this.totaltasks_$eq($this.totaltasks() - 1);
                $this;
                JVM INSTR monitorexit ;
                return;
                threadpooltasks;
                JVM INSTR monitorexit ;
                throw ;
            }

            public static Function0 execute(ThreadPoolTasks $this, Task task)
            {
                WrappedTask t = $this.newWrappedTask(task);
                t.start();
                return $this. new Serializable(t) {

                    public final Object apply()
                    {
                        t$1.sync();
                        t$1.body().forwardThrowable();
                        return t$1.body().result();
                    }

                    public static final long serialVersionUID = 0L;
                    private final WrappedTask t$1;

            public 
            {
                this.t$1 = t$1;
                super();
            }
                }
;
            }

            public static Object executeAndWaitResult(ThreadPoolTasks $this, Task task)
            {
                WrappedTask t = $this.newWrappedTask(task);
                t.start();
                t.sync();
                t.body().forwardThrowable();
                return t.body().result();
            }

            public static int parallelismLevel(ThreadPoolTasks $this)
            {
                return ThreadPoolTasks$.MODULE$.numCores();
            }

            public static void $init$(ThreadPoolTasks $this)
            {
                $this.totaltasks_$eq(0);
            }
        }

    }


    public abstract WrappedTask newWrappedTask(Task task);

    public abstract ThreadPoolExecutor environment();

    public abstract ThreadPoolExecutor executor();

    public abstract LinkedBlockingQueue queue();

    public abstract int totaltasks();

    public abstract void totaltasks_$eq(int i);

    public abstract Function0 execute(Task task);

    public abstract Object executeAndWaitResult(Task task);

    public abstract int parallelismLevel();

    // Unreferenced inner class scala/collection/parallel/ThreadPoolTasks$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ThreadFactory
    {

        public Thread newThread(Runnable r)
        {
            Thread t = new Thread(r);
            t.setName((new StringBuilder()).append("pc-thread-").append(BoxesRunTime.boxToLong(ThreadPoolTasks$.MODULE$.tcount().incrementAndGet())).toString());
            t.setDaemon(true);
            return t;
        }

    }

}
