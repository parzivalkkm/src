// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForkJoinTask.java

package scala.concurrent.forkjoin;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import sun.misc.Unsafe;

// Referenced classes of package scala.concurrent.forkjoin:
//            ForkJoinWorkerThread, ForkJoinPool

public abstract class ForkJoinTask
    implements Future, Serializable
{
    static final class AdaptedCallable extends ForkJoinTask
        implements RunnableFuture
    {

        public final Object getRawResult()
        {
            return result;
        }

        public final void setRawResult(Object v)
        {
            result = v;
        }

        public final boolean exec()
        {
            try
            {
                result = callable.call();
                return true;
            }
            catch(Error err)
            {
                throw err;
            }
            catch(RuntimeException rex)
            {
                throw rex;
            }
            catch(Exception ex)
            {
                throw new RuntimeException(ex);
            }
        }

        public final void run()
        {
            invoke();
        }

        final Callable callable;
        Object result;
        private static final long serialVersionUID = 0x2763fe86dcb18e30L;

        AdaptedCallable(Callable callable)
        {
            if(callable == null)
            {
                throw new NullPointerException();
            } else
            {
                this.callable = callable;
                return;
            }
        }
    }

    static final class AdaptedRunnableAction extends ForkJoinTask
        implements RunnableFuture
    {

        public final Void getRawResult()
        {
            return null;
        }

        public final void setRawResult(Void void1)
        {
        }

        public final boolean exec()
        {
            runnable.run();
            return true;
        }

        public final void run()
        {
            invoke();
        }

        public volatile void setRawResult(Object x0)
        {
            setRawResult((Void)x0);
        }

        public volatile Object getRawResult()
        {
            return getRawResult();
        }

        final Runnable runnable;
        private static final long serialVersionUID = 0x489d6925990d6e4eL;

        AdaptedRunnableAction(Runnable runnable)
        {
            if(runnable == null)
            {
                throw new NullPointerException();
            } else
            {
                this.runnable = runnable;
                return;
            }
        }
    }

    static final class AdaptedRunnable extends ForkJoinTask
        implements RunnableFuture
    {

        public final Object getRawResult()
        {
            return result;
        }

        public final void setRawResult(Object v)
        {
            result = v;
        }

        public final boolean exec()
        {
            runnable.run();
            return true;
        }

        public final void run()
        {
            invoke();
        }

        final Runnable runnable;
        Object result;
        private static final long serialVersionUID = 0x489d6925990d6e4eL;

        AdaptedRunnable(Runnable runnable, Object result)
        {
            if(runnable == null)
            {
                throw new NullPointerException();
            } else
            {
                this.runnable = runnable;
                this.result = result;
                return;
            }
        }
    }

    static final class ExceptionNode extends WeakReference
    {

        final Throwable ex;
        ExceptionNode next;
        final long thrower = Thread.currentThread().getId();

        ExceptionNode(ForkJoinTask task, Throwable ex, ExceptionNode next)
        {
            super(task, ForkJoinTask.exceptionTableRefQueue);
            this.ex = ex;
            this.next = next;
        }
    }


    public ForkJoinTask()
    {
    }

    private int setCompletion(int completion)
    {
        int s;
        do
            if((s = status) < 0)
                return s;
        while(!U.compareAndSwapInt(this, STATUS, s, s | completion));
        if(s >>> 16 != 0)
            synchronized(this)
            {
                notifyAll();
            }
        return completion;
    }

    final int doExec()
    {
        int s;
        if((s = status) >= 0)
        {
            boolean completed;
            try
            {
                completed = exec();
            }
            catch(Throwable rex)
            {
                return setExceptionalCompletion(rex);
            }
            if(completed)
                s = setCompletion(0xf0000000);
        }
        return s;
    }

    final boolean trySetSignal()
    {
        int s = status;
        return s >= 0 && U.compareAndSwapInt(this, STATUS, s, s | 0x10000);
    }

    private int externalAwaitDone()
    {
        boolean interrupted = false;
        int s;
        do
        {
            if((s = status) < 0)
                break;
            if(U.compareAndSwapInt(this, STATUS, s, s | 0x10000))
                synchronized(this)
                {
                    if(status >= 0)
                        try
                        {
                            wait();
                        }
                        catch(InterruptedException ie)
                        {
                            interrupted = true;
                        }
                    else
                        notifyAll();
                }
        } while(true);
        if(interrupted)
            Thread.currentThread().interrupt();
        return s;
    }

    private int externalInterruptibleAwaitDone()
        throws InterruptedException
    {
        if(Thread.interrupted())
            throw new InterruptedException();
        int s;
        do
        {
            if((s = status) < 0)
                break;
            if(U.compareAndSwapInt(this, STATUS, s, s | 0x10000))
                synchronized(this)
                {
                    if(status >= 0)
                        wait();
                    else
                        notifyAll();
                }
        } while(true);
        return s;
    }

    private int doJoin()
    {
        int s;
        Thread t;
        ForkJoinWorkerThread wt;
        ForkJoinPool.WorkQueue w;
        if((s = status) >= 0)
            if((t = Thread.currentThread()) instanceof ForkJoinWorkerThread)
            {
                if(!(w = (wt = (ForkJoinWorkerThread)t).workQueue).tryUnpush(this) || (s = doExec()) >= 0)
                    s = wt.pool.awaitJoin(w, this);
            } else
            {
                s = externalAwaitDone();
            }
        return s;
    }

    private int doInvoke()
    {
        int s;
        Thread t;
        ForkJoinWorkerThread wt;
        if((s = doExec()) >= 0)
            if((t = Thread.currentThread()) instanceof ForkJoinWorkerThread)
                s = (wt = (ForkJoinWorkerThread)t).pool.awaitJoin(wt.workQueue, this);
            else
                s = externalAwaitDone();
        return s;
    }

    private int setExceptionalCompletion(Throwable ex)
    {
        int s;
        int h;
        ReentrantLock lock;
        if((s = status) < 0)
            break MISSING_BLOCK_LABEL_122;
        h = System.identityHashCode(this);
        lock = exceptionTableLock;
        lock.lock();
        expungeStaleExceptions();
        ExceptionNode t[] = exceptionTable;
        int i = h & t.length - 1;
        ExceptionNode e = t[i];
        do
        {
            if(e == null)
            {
                t[i] = new ExceptionNode(this, ex, t[i]);
                break;
            }
            if(e.get() == this)
                break;
            e = e.next;
        } while(true);
        lock.unlock();
        break MISSING_BLOCK_LABEL_115;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        s = setCompletion(0x80000000);
        ForkJoinTask p = internalGetCompleter();
        if(p != null && p.status >= 0)
            p.setExceptionalCompletion(ex);
        return s;
    }

    ForkJoinTask internalGetCompleter()
    {
        return null;
    }

    static final void cancelIgnoringExceptions(ForkJoinTask t)
    {
        if(t != null && t.status >= 0)
            try
            {
                t.cancel(false);
            }
            catch(Throwable ignore) { }
    }

    private void clearExceptionalCompletion()
    {
        int h;
        ReentrantLock lock;
        h = System.identityHashCode(this);
        lock = exceptionTableLock;
        lock.lock();
        ExceptionNode t[] = exceptionTable;
        int i = h & t.length - 1;
        ExceptionNode e = t[i];
        ExceptionNode pred = null;
        do
        {
            if(e == null)
                break;
            ExceptionNode next = e.next;
            if(e.get() == this)
            {
                if(pred == null)
                    t[i] = next;
                else
                    pred.next = next;
                break;
            }
            pred = e;
            e = next;
        } while(true);
        expungeStaleExceptions();
        status = 0;
        lock.unlock();
        break MISSING_BLOCK_LABEL_114;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    private Throwable getThrowableException()
    {
        int h;
        ReentrantLock lock;
        if((status & 0xf0000000) != 0x80000000)
            return null;
        h = System.identityHashCode(this);
        lock = exceptionTableLock;
        lock.lock();
        ExceptionNode e;
        expungeStaleExceptions();
        ExceptionNode t[] = exceptionTable;
        for(e = t[h & t.length - 1]; e != null && e.get() != this; e = e.next);
        lock.unlock();
        break MISSING_BLOCK_LABEL_82;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        Throwable ex;
        if(e == null || (ex = e.ex) == null)
            return null;
        else
            return ex;
    }

    private static void expungeStaleExceptions()
    {
label0:
        do
        {
            Object x;
            if((x = exceptionTableRefQueue.poll()) != null)
            {
                if(!(x instanceof ExceptionNode))
                    continue;
                ForkJoinTask key = (ForkJoinTask)((ExceptionNode)x).get();
                ExceptionNode t[] = exceptionTable;
                int i = System.identityHashCode(key) & t.length - 1;
                ExceptionNode e = t[i];
                ExceptionNode pred = null;
                do
                {
                    if(e == null)
                        continue label0;
                    ExceptionNode next = e.next;
                    if(e == x)
                    {
                        if(pred == null)
                            t[i] = next;
                        else
                            pred.next = next;
                        continue label0;
                    }
                    pred = e;
                    e = next;
                } while(true);
            }
            return;
        } while(true);
    }

    static final void helpExpungeStaleExceptions()
    {
        ReentrantLock lock;
        lock = exceptionTableLock;
        if(!lock.tryLock())
            break MISSING_BLOCK_LABEL_28;
        expungeStaleExceptions();
        lock.unlock();
        break MISSING_BLOCK_LABEL_28;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    static void rethrow(Throwable ex)
    {
        if(ex != null)
        {
            if(ex instanceof Error)
                throw (Error)ex;
            if(ex instanceof RuntimeException)
                throw (RuntimeException)ex;
            uncheckedThrow(ex);
        }
    }

    static void uncheckedThrow(Throwable t)
        throws Throwable
    {
        if(t != null)
            throw t;
        else
            return;
    }

    private void reportException(int s)
    {
        Throwable ex = ((Throwable) (s != 0xc0000000 ? s != 0x80000000 ? null : getThrowableException() : ((Throwable) (new CancellationException()))));
        if(ex != null)
            rethrow(ex);
    }

    public final ForkJoinTask fork()
    {
        ((ForkJoinWorkerThread)Thread.currentThread()).workQueue.push(this);
        return this;
    }

    public final Object join()
    {
        int s;
        if((s = doJoin() & 0xf0000000) != 0xf0000000)
            reportException(s);
        return getRawResult();
    }

    public final Object invoke()
    {
        int s;
        if((s = doInvoke() & 0xf0000000) != 0xf0000000)
            reportException(s);
        return getRawResult();
    }

    public static void invokeAll(ForkJoinTask t1, ForkJoinTask t2)
    {
        t2.fork();
        int s1;
        if((s1 = t1.doInvoke() & 0xf0000000) != 0xf0000000)
            t1.reportException(s1);
        int s2;
        if((s2 = t2.doJoin() & 0xf0000000) != 0xf0000000)
            t2.reportException(s2);
    }

    public static transient void invokeAll(ForkJoinTask tasks[])
    {
        Throwable ex = null;
        int last = tasks.length - 1;
        for(int i = last; i >= 0; i--)
        {
            ForkJoinTask t = tasks[i];
            if(t == null)
            {
                if(ex == null)
                    ex = new NullPointerException();
                continue;
            }
            if(i != 0)
            {
                t.fork();
                continue;
            }
            if(t.doInvoke() < 0xf0000000 && ex == null)
                ex = t.getException();
        }

        for(int i = 1; i <= last; i++)
        {
            ForkJoinTask t = tasks[i];
            if(t == null)
                continue;
            if(ex != null)
            {
                t.cancel(false);
                continue;
            }
            if(t.doJoin() < 0xf0000000)
                ex = t.getException();
        }

        if(ex != null)
            rethrow(ex);
    }

    public static Collection invokeAll(Collection tasks)
    {
        if(!(tasks instanceof RandomAccess) || !(tasks instanceof List))
        {
            invokeAll((ForkJoinTask[])tasks.toArray(new ForkJoinTask[tasks.size()]));
            return tasks;
        }
        List ts = (List)tasks;
        Throwable ex = null;
        int last = ts.size() - 1;
        for(int i = last; i >= 0; i--)
        {
            ForkJoinTask t = (ForkJoinTask)ts.get(i);
            if(t == null)
            {
                if(ex == null)
                    ex = new NullPointerException();
                continue;
            }
            if(i != 0)
            {
                t.fork();
                continue;
            }
            if(t.doInvoke() < 0xf0000000 && ex == null)
                ex = t.getException();
        }

        for(int i = 1; i <= last; i++)
        {
            ForkJoinTask t = (ForkJoinTask)ts.get(i);
            if(t == null)
                continue;
            if(ex != null)
            {
                t.cancel(false);
                continue;
            }
            if(t.doJoin() < 0xf0000000)
                ex = t.getException();
        }

        if(ex != null)
            rethrow(ex);
        return tasks;
    }

    public boolean cancel(boolean mayInterruptIfRunning)
    {
        return (setCompletion(0xc0000000) & 0xf0000000) == 0xc0000000;
    }

    public final boolean isDone()
    {
        return status < 0;
    }

    public final boolean isCancelled()
    {
        return (status & 0xf0000000) == 0xc0000000;
    }

    public final boolean isCompletedAbnormally()
    {
        return status < 0xf0000000;
    }

    public final boolean isCompletedNormally()
    {
        return (status & 0xf0000000) == 0xf0000000;
    }

    public final Throwable getException()
    {
        int s = status & 0xf0000000;
        return ((Throwable) (s < 0xf0000000 ? s != 0xc0000000 ? getThrowableException() : new CancellationException() : null));
    }

    public void completeExceptionally(Throwable ex)
    {
        setExceptionalCompletion(((Throwable) (!(ex instanceof RuntimeException) && !(ex instanceof Error) ? ((Throwable) (new RuntimeException(ex))) : ex)));
    }

    public void complete(Object value)
    {
        try
        {
            setRawResult(value);
        }
        catch(Throwable rex)
        {
            setExceptionalCompletion(rex);
            return;
        }
        setCompletion(0xf0000000);
    }

    public final void quietlyComplete()
    {
        setCompletion(0xf0000000);
    }

    public final Object get()
        throws InterruptedException, ExecutionException
    {
        int s = (Thread.currentThread() instanceof ForkJoinWorkerThread) ? doJoin() : externalInterruptibleAwaitDone();
        if((s &= 0xf0000000) == 0xc0000000)
            throw new CancellationException();
        Throwable ex;
        if(s == 0x80000000 && (ex = getThrowableException()) != null)
            throw new ExecutionException(ex);
        else
            return getRawResult();
    }

    public final Object get(long timeout, TimeUnit unit)
        throws InterruptedException, ExecutionException, TimeoutException
    {
        int s;
        long ns;
        long deadline;
        ForkJoinPool p;
        ForkJoinPool.WorkQueue w;
        boolean canBlock;
        boolean interrupted;
        if(Thread.interrupted())
            throw new InterruptedException();
        if((s = status) < 0 || (ns = unit.toNanos(timeout)) <= 0L)
            break MISSING_BLOCK_LABEL_328;
        deadline = System.nanoTime() + ns;
        p = null;
        w = null;
        Thread t = Thread.currentThread();
        if(t instanceof ForkJoinWorkerThread)
        {
            ForkJoinWorkerThread wt = (ForkJoinWorkerThread)t;
            p = wt.pool;
            w = wt.workQueue;
            s = p.helpJoinOnce(w, this);
        }
        canBlock = false;
        interrupted = false;
label0:
        do
        {
            do
            {
                if((s = status) < 0)
                    break label0;
                if(w != null && w.runState < 0)
                {
                    cancelIgnoringExceptions(this);
                    continue;
                }
                if(canBlock)
                    break;
                if(p == null || p.tryCompensate(this, null))
                    canBlock = true;
            } while(true);
            long ms;
            if((ms = TimeUnit.NANOSECONDS.toMillis(ns)) > 0L && U.compareAndSwapInt(this, STATUS, s, s | 0x10000))
                synchronized(this)
                {
                    if(status >= 0)
                        try
                        {
                            wait(ms);
                        }
                        catch(InterruptedException ie)
                        {
                            if(p == null)
                                interrupted = true;
                        }
                    else
                        notifyAll();
                }
        } while((s = status) >= 0 && !interrupted && (ns = deadline - System.nanoTime()) > 0L);
        if(p != null && canBlock)
            p.incrementActiveCount();
        break MISSING_BLOCK_LABEL_315;
        Exception exception1;
        exception1;
        if(p != null && canBlock)
            p.incrementActiveCount();
        throw exception1;
        if(interrupted)
            throw new InterruptedException();
        if((s &= 0xf0000000) != 0xf0000000)
        {
            if(s == 0xc0000000)
                throw new CancellationException();
            if(s != 0x80000000)
                throw new TimeoutException();
            Throwable ex;
            if((ex = getThrowableException()) != null)
                throw new ExecutionException(ex);
        }
        return getRawResult();
    }

    public final void quietlyJoin()
    {
        doJoin();
    }

    public final void quietlyInvoke()
    {
        doInvoke();
    }

    public static void helpQuiesce()
    {
        ForkJoinWorkerThread wt = (ForkJoinWorkerThread)Thread.currentThread();
        wt.pool.helpQuiescePool(wt.workQueue);
    }

    public void reinitialize()
    {
        if((status & 0xf0000000) == 0x80000000)
            clearExceptionalCompletion();
        else
            status = 0;
    }

    public static ForkJoinPool getPool()
    {
        Thread t = Thread.currentThread();
        return (t instanceof ForkJoinWorkerThread) ? ((ForkJoinWorkerThread)t).pool : null;
    }

    public static boolean inForkJoinPool()
    {
        return Thread.currentThread() instanceof ForkJoinWorkerThread;
    }

    public boolean tryUnfork()
    {
        return ((ForkJoinWorkerThread)Thread.currentThread()).workQueue.tryUnpush(this);
    }

    public static int getQueuedTaskCount()
    {
        return ((ForkJoinWorkerThread)Thread.currentThread()).workQueue.queueSize();
    }

    public static int getSurplusQueuedTaskCount()
    {
        ForkJoinWorkerThread wt = (ForkJoinWorkerThread)Thread.currentThread();
        return wt.workQueue.queueSize() - wt.pool.idlePerActive();
    }

    public abstract Object getRawResult();

    protected abstract void setRawResult(Object obj);

    protected abstract boolean exec();

    protected static ForkJoinTask peekNextLocalTask()
    {
        return ((ForkJoinWorkerThread)Thread.currentThread()).workQueue.peek();
    }

    protected static ForkJoinTask pollNextLocalTask()
    {
        return ((ForkJoinWorkerThread)Thread.currentThread()).workQueue.nextLocalTask();
    }

    protected static ForkJoinTask pollTask()
    {
        ForkJoinWorkerThread wt = (ForkJoinWorkerThread)Thread.currentThread();
        return wt.pool.nextTaskFor(wt.workQueue);
    }

    public final short getForkJoinTaskTag()
    {
        return (short)status;
    }

    public final short setForkJoinTaskTag(short tag)
    {
        int s;
        while(!U.compareAndSwapInt(this, STATUS, s = status, s & 0xffff0000 | tag & 0xffff)) ;
        return (short)s;
    }

    public final boolean compareAndSetForkJoinTaskTag(short e, short tag)
    {
        int s;
        do
            if((short)(s = status) != e)
                return false;
        while(!U.compareAndSwapInt(this, STATUS, s, s & 0xffff0000 | tag & 0xffff));
        return true;
    }

    public static ForkJoinTask adapt(Runnable runnable)
    {
        return new AdaptedRunnableAction(runnable);
    }

    public static ForkJoinTask adapt(Runnable runnable, Object result)
    {
        return new AdaptedRunnable(runnable, result);
    }

    public static ForkJoinTask adapt(Callable callable)
    {
        return new AdaptedCallable(callable);
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        s.defaultWriteObject();
        s.writeObject(getException());
    }

    private void readObject(ObjectInputStream s)
        throws IOException, ClassNotFoundException
    {
        s.defaultReadObject();
        Object ex = s.readObject();
        if(ex != null)
            setExceptionalCompletion((Throwable)ex);
    }

    private static Unsafe getUnsafe()
    {
        return scala.concurrent.util.Unsafe.instance;
    }

    volatile int status;
    static final int DONE_MASK = 0xf0000000;
    static final int NORMAL = 0xf0000000;
    static final int CANCELLED = 0xc0000000;
    static final int EXCEPTIONAL = 0x80000000;
    static final int SIGNAL = 0x10000;
    static final int SMASK = 65535;
    private static final ExceptionNode exceptionTable[] = new ExceptionNode[32];
    private static final ReentrantLock exceptionTableLock = new ReentrantLock();
    private static final ReferenceQueue exceptionTableRefQueue = new ReferenceQueue();
    private static final int EXCEPTION_MAP_CAPACITY = 32;
    private static final long serialVersionUID = 0x94d6a336567902b1L;
    private static final Unsafe U;
    private static final long STATUS;

    static 
    {
        try
        {
            U = getUnsafe();
            STATUS = U.objectFieldOffset(scala/concurrent/forkjoin/ForkJoinTask.getDeclaredField("status"));
        }
        catch(Exception e)
        {
            throw new Error(e);
        }
    }

}
