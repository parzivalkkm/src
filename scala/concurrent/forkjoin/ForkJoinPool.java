// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForkJoinPool.java

package scala.concurrent.forkjoin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;
import java.util.concurrent.locks.Condition;
import sun.misc.Unsafe;

// Referenced classes of package scala.concurrent.forkjoin:
//            ForkJoinTask, ForkJoinWorkerThread

public class ForkJoinPool extends AbstractExecutorService
{
    public static interface ManagedBlocker
    {

        public abstract boolean block()
            throws InterruptedException;

        public abstract boolean isReleasable();
    }

    static final class ThreadSubmitter extends ThreadLocal
    {

        public Submitter initialValue()
        {
            return new Submitter();
        }

        public volatile Object initialValue()
        {
            return initialValue();
        }

        ThreadSubmitter()
        {
        }
    }

    static final class Submitter
    {

        int seed;

        Submitter()
        {
            int s = ForkJoinPool.nextSubmitterSeed.getAndAdd(0x61c88647);
            seed = s != 0 ? s : 1;
        }
    }

    static final class WorkQueue
    {

        final int queueSize()
        {
            int n = base - top;
            return n < 0 ? -n : 0;
        }

        final boolean isEmpty()
        {
            int s;
            int n = base - (s = top);
            ForkJoinTask a[];
            int m;
            return n >= 0 || n == -1 && ((a = array) == null || (m = a.length - 1) < 0 || U.getObjectVolatile(a, ((m & s - 1) << ASHIFT) + ABASE) == null);
        }

        final void push(ForkJoinTask task)
        {
            int s = top;
            ForkJoinTask a[];
            if((a = array) != null)
            {
                int m;
                U.putOrderedObject(a, (((m = a.length - 1) & s) << ASHIFT) + ABASE, task);
                ForkJoinPool p;
                int n;
                if((n = (top = s + 1) - base) <= 2)
                {
                    if((p = pool) != null)
                        p.signalWork();
                } else
                if(n >= m)
                    growArray(true);
            }
        }

        final boolean trySharedPush(ForkJoinTask task)
        {
            boolean submitted;
            ForkJoinTask a[];
            int s;
            submitted = false;
            if(runState != 0 || !U.compareAndSwapInt(this, RUNSTATE, 0, 1))
                break MISSING_BLOCK_LABEL_119;
            a = array;
            s = top;
            if(a != null && a.length > (s + 1) - base || (a = growArray(false)) != null)
            {
                int j = ((a.length - 1 & s) << ASHIFT) + ABASE;
                U.putObject(a, j, task);
                top = s + 1;
                submitted = true;
            }
            runState = 0;
            break MISSING_BLOCK_LABEL_119;
            Exception exception;
            exception;
            runState = 0;
            throw exception;
            return submitted;
        }

        final ForkJoinTask pop()
        {
            ForkJoinTask a[];
            int m;
            if((a = array) != null && (m = a.length - 1) >= 0)
                do
                {
                    int s;
                    if((s = top - 1) - base < 0)
                        break;
                    long j = ((m & s) << ASHIFT) + ABASE;
                    ForkJoinTask t;
                    if((t = (ForkJoinTask)U.getObject(a, j)) == null)
                        break;
                    if(U.compareAndSwapObject(a, j, t, null))
                    {
                        top = s;
                        return t;
                    }
                } while(true);
            return null;
        }

        final ForkJoinTask pollAt(int b)
        {
            ForkJoinTask a[];
            if((a = array) != null)
            {
                int j = ((a.length - 1 & b) << ASHIFT) + ABASE;
                ForkJoinTask t;
                if((t = (ForkJoinTask)U.getObjectVolatile(a, j)) != null && base == b && U.compareAndSwapObject(a, j, t, null))
                {
                    base = b + 1;
                    return t;
                }
            }
            return null;
        }

        final ForkJoinTask poll()
        {
            do
            {
                ForkJoinTask a[];
                int b;
                if((b = base) - top >= 0 || (a = array) == null)
                    break;
                int j = ((a.length - 1 & b) << ASHIFT) + ABASE;
                ForkJoinTask t = (ForkJoinTask)U.getObjectVolatile(a, j);
                if(t != null)
                {
                    if(base == b && U.compareAndSwapObject(a, j, t, null))
                    {
                        base = b + 1;
                        return t;
                    }
                    continue;
                }
                if(base != b)
                    continue;
                if(b + 1 == top)
                    break;
                Thread.yield();
            } while(true);
            return null;
        }

        final ForkJoinTask nextLocalTask()
        {
            return mode != 0 ? poll() : pop();
        }

        final ForkJoinTask peek()
        {
            ForkJoinTask a[] = array;
            int m;
            if(a == null || (m = a.length - 1) < 0)
            {
                return null;
            } else
            {
                int i = mode != 0 ? base : top - 1;
                int j = ((i & m) << ASHIFT) + ABASE;
                return (ForkJoinTask)U.getObjectVolatile(a, j);
            }
        }

        final boolean tryUnpush(ForkJoinTask t)
        {
            ForkJoinTask a[];
            int s;
            if((a = array) != null && (s = top) != base && U.compareAndSwapObject(a, ((a.length - 1 & --s) << ASHIFT) + ABASE, t, null))
            {
                top = s;
                return true;
            } else
            {
                return false;
            }
        }

        final boolean pollFor(ForkJoinTask task)
        {
            ForkJoinTask a[];
            int b;
            if((b = base) - top < 0 && (a = array) != null)
            {
                int j = ((a.length - 1 & b) << ASHIFT) + ABASE;
                if(U.getObjectVolatile(a, j) == task && base == b && U.compareAndSwapObject(a, j, task, null))
                {
                    base = b + 1;
                    return true;
                }
            }
            return false;
        }

        final ForkJoinTask[] growArray(boolean rejectOnFailure)
        {
            ForkJoinTask oldA[] = array;
            int size = oldA == null ? 8192 : oldA.length << 1;
            if(size <= 0x4000000)
            {
                ForkJoinTask a[] = array = new ForkJoinTask[size];
                int oldMask;
                int t;
                int b;
                if(oldA != null && (oldMask = oldA.length - 1) >= 0 && (t = top) - (b = base) > 0)
                {
                    int mask = size - 1;
                    do
                    {
                        int oldj = ((b & oldMask) << ASHIFT) + ABASE;
                        int j = ((b & mask) << ASHIFT) + ABASE;
                        ForkJoinTask x = (ForkJoinTask)U.getObjectVolatile(oldA, oldj);
                        if(x != null && U.compareAndSwapObject(oldA, oldj, x, null))
                            U.putObjectVolatile(a, j, x);
                    } while(++b != t);
                }
                return a;
            }
            if(!rejectOnFailure)
                return null;
            else
                throw new RejectedExecutionException("Queue capacity exceeded");
        }

        final void cancelAll()
        {
            ForkJoinTask.cancelIgnoringExceptions(currentJoin);
            ForkJoinTask.cancelIgnoringExceptions(currentSteal);
            ForkJoinTask t;
            while((t = poll()) != null) 
                ForkJoinTask.cancelIgnoringExceptions(t);
        }

        final int nextSeed()
        {
            int r = seed;
            r ^= r << 13;
            r ^= r >>> 17;
            return seed = r ^= r << 5;
        }

        private void popAndExecAll()
        {
            do
            {
                ForkJoinTask a[];
                int m;
                int s;
                long j;
                ForkJoinTask t;
                if((a = array) == null || (m = a.length - 1) < 0 || (s = top - 1) - base < 0 || (t = (ForkJoinTask)U.getObject(a, j = ((m & s) << ASHIFT) + ABASE)) == null)
                    break;
                if(U.compareAndSwapObject(a, j, t, null))
                {
                    top = s;
                    t.doExec();
                }
            } while(true);
        }

        private void pollAndExecAll()
        {
            ForkJoinTask t;
            while((t = poll()) != null) 
                t.doExec();
        }

        final int tryRemoveAndExec(ForkJoinTask task)
        {
            int stat = 1;
            boolean removed = false;
            boolean empty = true;
            ForkJoinTask a[];
            int m;
            int s;
            int b;
            int n;
            ForkJoinTask t;
            int j;
            if((a = array) != null && (m = a.length - 1) >= 0 && (n = (s = top) - (b = base)) > 0)
                do
                {
                    j = ((--s & m) << ASHIFT) + ABASE;
                    t = (ForkJoinTask)U.getObjectVolatile(a, j);
                    if(t == null)
                        break;
                    if(t == task)
                    {
                        if(s + 1 == top)
                        {
                            if(U.compareAndSwapObject(a, j, task, null))
                            {
                                top = s;
                                removed = true;
                            }
                        } else
                        if(base == b)
                            removed = U.compareAndSwapObject(a, j, task, new EmptyTask());
                        break;
                    }
                    if(t.status >= 0)
                        empty = false;
                    else
                    if(s + 1 == top)
                    {
                        if(U.compareAndSwapObject(a, j, t, null))
                            top = s;
                        break;
                    }
                    if(--n != 0)
                        continue;
                    if(!empty && base == b)
                        stat = 0;
                    break;
                } while(true);
            if(removed)
                task.doExec();
            return stat;
        }

        final void runTask(ForkJoinTask t)
        {
            if(t != null)
            {
                currentSteal = t;
                t.doExec();
                if(top != base)
                    if(mode == 0)
                        popAndExecAll();
                    else
                        pollAndExecAll();
                nsteals++;
                currentSteal = null;
            }
        }

        final void runSubtask(ForkJoinTask t)
        {
            if(t != null)
            {
                ForkJoinTask ps = currentSteal;
                currentSteal = t;
                t.doExec();
                currentSteal = ps;
            }
        }

        final boolean isApparentlyUnblocked()
        {
            Thread wt;
            Thread.State s;
            return eventCount >= 0 && (wt = owner) != null && (s = wt.getState()) != Thread.State.BLOCKED && s != Thread.State.WAITING && s != Thread.State.TIMED_WAITING;
        }

        final void interruptOwner()
        {
            Thread wt;
            if((wt = owner) != null && !wt.isInterrupted())
                try
                {
                    wt.interrupt();
                }
                catch(SecurityException ignore) { }
            Thread p;
            if((p = parker) != null)
                U.unpark(p);
        }

        static final int INITIAL_QUEUE_CAPACITY = 8192;
        static final int MAXIMUM_QUEUE_CAPACITY = 0x4000000;
        volatile long totalSteals;
        int seed;
        volatile int eventCount;
        int nextWait;
        int rescans;
        int nsteals;
        final int mode;
        int poolIndex;
        int stealHint;
        volatile int runState;
        volatile int base;
        int top;
        ForkJoinTask array[];
        final ForkJoinPool pool;
        final ForkJoinWorkerThread owner;
        volatile Thread parker;
        volatile ForkJoinTask currentJoin;
        ForkJoinTask currentSteal;
        Object p00;
        Object p01;
        Object p02;
        Object p03;
        Object p04;
        Object p05;
        Object p06;
        Object p07;
        Object p08;
        Object p09;
        Object p0a;
        Object p0b;
        Object p0c;
        Object p0d;
        Object p0e;
        private static final Unsafe U;
        private static final long RUNSTATE;
        private static final int ABASE;
        private static final int ASHIFT;

        static 
        {
            int s;
            try
            {
                U = ForkJoinPool.getUnsafe();
                Class k = scala/concurrent/forkjoin/ForkJoinPool$WorkQueue;
                Class ak = [Lscala/concurrent/forkjoin/ForkJoinTask;;
                RUNSTATE = U.objectFieldOffset(k.getDeclaredField("runState"));
                ABASE = U.arrayBaseOffset(ak);
                s = U.arrayIndexScale(ak);
            }
            catch(Exception e)
            {
                throw new Error(e);
            }
            if((s & s - 1) != 0)
            {
                throw new Error("data type scale not a power of two");
            } else
            {
                ASHIFT = 31 - Integer.numberOfLeadingZeros(s);
            }
        }

        WorkQueue(ForkJoinPool pool, ForkJoinWorkerThread owner, int mode)
        {
            this.mode = mode;
            this.pool = pool;
            this.owner = owner;
            base = top = 4096;
        }
    }

    static final class EmptyTask extends ForkJoinTask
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
            return true;
        }

        public volatile void setRawResult(Object x0)
        {
            setRawResult((Void)x0);
        }

        public volatile Object getRawResult()
        {
            return getRawResult();
        }

        EmptyTask()
        {
            status = 0xf0000000;
        }
    }

    static final class Mutex extends AbstractQueuedSynchronizer
    {

        public final boolean tryAcquire(int ignore)
        {
            return compareAndSetState(0, 1);
        }

        public final boolean tryRelease(int ignore)
        {
            setState(0);
            return true;
        }

        public final void lock()
        {
            acquire(0);
        }

        public final void unlock()
        {
            release(0);
        }

        public final boolean isHeldExclusively()
        {
            return getState() == 1;
        }

        public final Condition newCondition()
        {
            return new java.util.concurrent.locks.AbstractQueuedSynchronizer.ConditionObject(this);
        }

        Mutex()
        {
        }
    }

    static class DefaultForkJoinWorkerThreadFactory
        implements ForkJoinWorkerThreadFactory
    {

        public ForkJoinWorkerThread newThread(ForkJoinPool pool)
        {
            return new ForkJoinWorkerThread(pool);
        }

        DefaultForkJoinWorkerThreadFactory()
        {
        }
    }

    public static interface ForkJoinWorkerThreadFactory
    {

        public abstract ForkJoinWorkerThread newThread(ForkJoinPool forkjoinpool);
    }


    private static void checkPermission()
    {
        SecurityManager security = System.getSecurityManager();
        if(security != null)
            security.checkPermission(modifyThreadPermission);
    }

    private void addWorker()
    {
        Throwable ex = null;
        ForkJoinWorkerThread wt = null;
        try
        {
            if((wt = factory.newThread(this)) != null)
            {
                wt.start();
                return;
            }
        }
        catch(Throwable e)
        {
            ex = e;
        }
        deregisterWorker(wt, ex);
    }

    final String nextWorkerName()
    {
        return workerNamePrefix.concat(Integer.toString(nextWorkerNumber.addAndGet(1)));
    }

    final void registerWorker(WorkQueue w)
    {
        Mutex lock;
        lock = this.lock;
        lock.lock();
        WorkQueue ws[] = workQueues;
        if(w != null && ws != null)
        {
            int n = ws.length;
            int m = n - 1;
            int s = nextSeed += 0x61c88647;
            w.seed = s != 0 ? s : 1;
            int r = s << 1 | 1;
            if(ws[r &= m] != null)
            {
                int probes = 0;
                int step = n > 4 ? (n >>> 1 & 0xfffe) + 2 : 2;
                do
                {
                    if(ws[r = r + step & m] == null)
                        break;
                    if(++probes >= n)
                    {
                        workQueues = ws = (WorkQueue[])Arrays.copyOf(ws, n <<= 1);
                        m = n - 1;
                        probes = 0;
                    }
                } while(true);
            }
            w.eventCount = w.poolIndex = r;
            ws[r] = w;
            int rs;
            runState = (rs = runState) & 0x80000000 | rs + 2 & 0x7fffffff;
        }
        lock.unlock();
        break MISSING_BLOCK_LABEL_218;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    final void deregisterWorker(ForkJoinWorkerThread wt, Throwable ex)
    {
        Mutex lock;
        WorkQueue w;
        int idx;
        lock = this.lock;
        w = null;
        if(wt == null || (w = wt.workQueue) == null)
            break MISSING_BLOCK_LABEL_115;
        w.runState = -1;
        stealCount.getAndAdd(w.totalSteals + (long)w.nsteals);
        idx = w.poolIndex;
        lock.lock();
        WorkQueue ws[] = workQueues;
        if(ws != null && idx >= 0 && idx < ws.length && ws[idx] == w)
            ws[idx] = null;
        lock.unlock();
        break MISSING_BLOCK_LABEL_115;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        long c;
        while(!U.compareAndSwapLong(this, CTL, c = ctl, c - 0x1000000000000L & 0xffff000000000000L | c - 0x100000000L & 0xffff00000000L | c & 0xffffffffL)) ;
        if(!tryTerminate(false, false) && w != null)
        {
            w.cancelAll();
            if(w.array != null)
                signalWork();
            if(ex == null)
                ForkJoinTask.helpExpungeStaleExceptions();
        }
        if(ex != null)
            ForkJoinTask.rethrow(ex);
        return;
    }

    private void doSubmit(ForkJoinTask task)
    {
        Submitter s;
        int r;
        int m;
        s = (Submitter)submitters.get();
        r = s.seed;
        m = submitMask;
_L2:
        WorkQueue ws[];
        WorkQueue q;
        int k;
        WorkQueue nq;
        Mutex lock;
        k = r & m & 0xfffe;
        if(runState < 0 || (ws = workQueues) == null || ws.length <= k)
            throw new RejectedExecutionException();
        if((q = ws[k]) != null)
            break MISSING_BLOCK_LABEL_165;
        nq = new WorkQueue(this, null, -1);
        lock = this.lock;
        lock.lock();
        int rs = runState;
        if(ws == workQueues && ws[k] == null)
        {
            ws[k] = nq;
            runState = rs & 0x80000000 | rs + 2 & 0x7fffffff;
        }
        lock.unlock();
        continue; /* Loop/switch isn't completed */
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        if(q.trySharedPush(task))
        {
            signalWork();
            return;
        }
        if(m > 1)
        {
            r ^= r << 13;
            r ^= r >>> 17;
            s.seed = r ^= r << 5;
        } else
        {
            Thread.yield();
        }
        if(true) goto _L2; else goto _L1
_L1:
    }

    final void incrementActiveCount()
    {
        long c;
        while(!U.compareAndSwapLong(this, CTL, c = ctl, c + 0x1000000000000L)) ;
    }

    final void signalWork()
    {
        do
        {
            long c;
            int u;
            if((u = (int)((c = ctl) >>> 32)) >= 0)
                break;
            WorkQueue ws[] = workQueues;
            int e;
            long nc;
            if((e = (int)c) > 0)
            {
                int i;
                WorkQueue w;
                if(ws == null || (i = e & 0xffff) >= ws.length || (w = ws[i]) == null || w.eventCount != (e | 0x80000000))
                    break;
                nc = (long)(w.nextWait & 0x7fffffff) | (long)(u + 0x10000) << 32;
                if(!U.compareAndSwapLong(this, CTL, c, nc))
                    continue;
                w.eventCount = e + 0x10000 & 0x7fffffff;
                Thread p;
                if((p = w.parker) != null)
                    U.unpark(p);
                break;
            }
            if(e != 0 || (u & 0x8000) == 0)
                break;
            nc = (long)(u + 1 & 0xffff | u + 0x10000 & 0xffff0000) << 32;
            if(!U.compareAndSwapLong(this, CTL, c, nc))
                continue;
            addWorker();
            break;
        } while(true);
    }

    final void runWorker(WorkQueue w)
    {
        w.growArray(false);
        do
            w.runTask(scan(w));
        while(w.runState >= 0);
    }

    private final ForkJoinTask scan(WorkQueue w)
    {
        int r = w.seed;
        r ^= r << 13;
        r ^= r >>> 17;
        w.seed = r ^= r << 5;
        int rs = runState;
        WorkQueue ws[];
        int m;
        if((ws = workQueues) != null && (m = ws.length - 1) > 0)
        {
            int ec = w.eventCount;
            int step = r >>> 16 | 1;
            int j = m + 1 << 2;
            do
            {
                WorkQueue q;
                ForkJoinTask a[];
                int b;
                if((q = ws[r & m]) != null && (b = q.base) - q.top < 0 && (a = q.array) != null)
                {
                    int i = ((a.length - 1 & b) << ASHIFT) + ABASE;
                    ForkJoinTask t = (ForkJoinTask)U.getObjectVolatile(a, i);
                    if(q.base == b && ec >= 0 && t != null && U.compareAndSwapObject(a, i, t, null))
                    {
                        q.base = b + 1;
                        return t;
                    }
                    if(ec < 0 || j <= m)
                    {
                        rs = 0;
                        break;
                    }
                }
                if(--j < 0)
                    break;
                r += step;
            } while(true);
            long c = ctl;
            int e = (int)c;
            int a = (int)(c >> 48);
            int nr;
            WorkQueue v;
            if(e < 0)
                w.runState = -1;
            else
            if(rs == 0 || rs != runState)
            {
                if(e > 0 && a < 0 && w.eventCount == ec && (v = ws[e & m]) != null && v.eventCount == (e | 0x80000000))
                {
                    long nc = (long)(v.nextWait & 0x7fffffff) | c + 0x1000000000000L & 0xffffffff00000000L;
                    if(ctl == c && U.compareAndSwapLong(this, CTL, c, nc))
                    {
                        v.eventCount = e + 0x10000 & 0x7fffffff;
                        Thread p;
                        if((p = v.parker) != null)
                            U.unpark(p);
                    }
                }
            } else
            if(ec >= 0)
            {
                long nc = (long)ec | c - 0x1000000000000L & 0xffffffff00000000L;
                w.nextWait = e;
                w.eventCount = ec | 0x80000000;
                if(ctl != c || !U.compareAndSwapLong(this, CTL, c, nc))
                {
                    w.eventCount = ec;
                } else
                {
                    int ns;
                    if((ns = w.nsteals) != 0)
                    {
                        w.nsteals = 0;
                        w.rescans = a <= 0 ? a + parallelism : 0;
                        w.totalSteals += ns;
                    }
                    if(a == 1 - parallelism)
                        idleAwaitWork(w, nc, c);
                }
            } else
            if(w.eventCount < 0)
                if((nr = w.rescans) > 0)
                {
                    int ac = a + parallelism;
                    if(((w.rescans = ac >= nr ? nr - 1 : ac) & 3) == 0)
                        Thread.yield();
                } else
                {
                    Thread.interrupted();
                    Thread wt = Thread.currentThread();
                    U.putObject(wt, PARKBLOCKER, this);
                    w.parker = wt;
                    if(w.eventCount < 0)
                        U.park(false, 0L);
                    w.parker = null;
                    U.putObject(wt, PARKBLOCKER, null);
                }
        }
        return null;
    }

    private void idleAwaitWork(WorkQueue w, long currentCtl, long prevCtl)
    {
label0:
        {
            if(w.eventCount >= 0 || tryTerminate(false, false) || (int)prevCtl == 0 || hasQueuedSubmissions() || ctl != currentCtl)
                break label0;
            Thread wt = Thread.currentThread();
            Thread.yield();
            long startTime;
            do
            {
                if(ctl != currentCtl)
                    break label0;
                startTime = System.nanoTime();
                Thread.interrupted();
                U.putObject(wt, PARKBLOCKER, this);
                w.parker = wt;
                if(ctl == currentCtl)
                    U.park(false, 0xee6b2800L);
                w.parker = null;
                U.putObject(wt, PARKBLOCKER, null);
                if(ctl != currentCtl)
                    break label0;
            } while(System.nanoTime() - startTime < 0xd693a400L || !U.compareAndSwapLong(this, CTL, currentCtl, prevCtl));
            w.eventCount = w.eventCount + 0x10000 | 0x7fffffff;
            w.runState = -1;
        }
    }

    private int tryHelpStealer(WorkQueue joiner, ForkJoinTask task)
    {
        int stat;
        int steps;
        stat = 0;
        steps = 0;
        if(joiner == null || task == null) goto _L2; else goto _L1
_L1:
        ForkJoinTask subtask;
        WorkQueue j;
        subtask = task;
        j = joiner;
_L16:
        WorkQueue ws[];
        int m;
        int s;
        if((s = task.status) < 0)
        {
            stat = s;
            break; /* Loop/switch isn't completed */
        }
        if((ws = workQueues) == null || (m = ws.length - 1) <= 0)
            break; /* Loop/switch isn't completed */
        WorkQueue v;
        int h;
        if((v = ws[h = (j.stealHint | 1) & m]) != null && v.currentSteal == subtask) goto _L4; else goto _L3
_L3:
        int origin = h;
_L9:
        if(((h = h + 2 & m) & 0xf) != 1 || subtask.status >= 0 && j.currentJoin == subtask) goto _L5; else goto _L1
_L5:
        if((v = ws[h]) == null || v.currentSteal != subtask) goto _L7; else goto _L6
_L6:
        j.stealHint = h;
          goto _L4
_L7:
        if(h != origin) goto _L9; else goto _L8
_L8:
        break; /* Loop/switch isn't completed */
_L4:
        if(subtask.status >= 0) goto _L10; else goto _L1
_L10:
        ForkJoinTask a[];
        int b;
        if((b = v.base) - v.top >= 0 || (a = v.array) == null) goto _L12; else goto _L11
_L11:
        int i;
        ForkJoinTask t;
        i = ((a.length - 1 & b) << ASHIFT) + ABASE;
        t = (ForkJoinTask)U.getObjectVolatile(a, i);
        if(subtask.status >= 0 && j.currentJoin == subtask && v.currentSteal == subtask) goto _L13; else goto _L1
_L13:
        stat = 1;
        if(t == null || v.base != b || !U.compareAndSwapObject(a, i, t, null))
            continue; /* Loop/switch isn't completed */
        v.base = b + 1;
        joiner.runSubtask(t);
          goto _L4
        if(v.base != b || ++steps != 64) goto _L4; else goto _L2
_L12:
        ForkJoinTask next = v.currentJoin;
        if(subtask.status >= 0 && j.currentJoin == subtask && v.currentSteal == subtask) goto _L14; else goto _L1
_L14:
        if(next != null && ++steps != 64) goto _L15; else goto _L2
_L15:
        subtask = next;
        j = v;
          goto _L16
_L2:
        return stat;
    }

    private void tryPollForAndExec(WorkQueue joiner, ForkJoinTask task)
    {
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            int j = 1;
            do
            {
                if(j >= ws.length || task.status < 0)
                    break;
                WorkQueue q = ws[j];
                if(q != null && q.pollFor(task))
                {
                    joiner.runSubtask(task);
                    break;
                }
                j += 2;
            } while(true);
        }
    }

    final boolean tryCompensate(ForkJoinTask task, ManagedBlocker blocker)
    {
        int pc = parallelism;
        long c = ctl;
        WorkQueue ws[] = workQueues;
        int e;
        if((e = (int)c) >= 0 && ws != null)
        {
            int u;
            int tc = (short)((u = (int)(c >>> 32)) >>> 0) + pc;
            boolean replace = false;
            int a;
            int ac;
            int hc;
            WorkQueue w;
            if((a = u >> 16) <= 0)
                if((ac = a + pc) <= 1)
                    replace = true;
                else
                if(e > 0 || task != null && ac <= (hc = pc >>> 1) && tc < pc + hc)
                {
                    int j = 0;
                    do
                    {
                        if(j >= ws.length)
                            break;
                        if((w = ws[j]) != null && !w.isEmpty())
                        {
                            replace = true;
                            break;
                        }
                        j++;
                    } while(true);
                }
            int i;
            if((task == null || task.status >= 0) && (blocker == null || !blocker.isReleasable()) && ctl == c)
                if(!replace)
                {
                    long nc = c - 0x1000000000000L & 0xffff000000000000L | c & 0xffffffffffffL;
                    if(U.compareAndSwapLong(this, CTL, c, nc))
                        return true;
                } else
                if(e != 0)
                {
                    if((i = e & 0xffff) < ws.length && (nc = ws[i]) != null)
                    {
                        long nc = (long)(((WorkQueue) (nc)).nextWait & 0x7fffffff) | c & 0xffffffff00000000L;
                        if(((WorkQueue) (nc)).eventCount == (e | 0x80000000) && U.compareAndSwapLong(this, CTL, c, nc))
                        {
                            nc.eventCount = e + 0x10000 & 0x7fffffff;
                            Thread p;
                            if((p = ((WorkQueue) (nc)).parker) != null)
                                U.unpark(p);
                            return true;
                        }
                    }
                } else
                if(tc < 32767)
                {
                    long nc = c + 0x100000000L & 0xffff00000000L | c & 0xffff0000ffffffffL;
                    if(U.compareAndSwapLong(this, CTL, c, nc))
                    {
                        addWorker();
                        return true;
                    }
                }
        }
        return false;
    }

    final int awaitJoin(WorkQueue joiner, ForkJoinTask task)
    {
        int s;
        if((s = task.status) >= 0)
        {
            ForkJoinTask prevJoin = joiner.currentJoin;
            joiner.currentJoin = task;
            long startTime = 0L;
            int k = 0;
            do
            {
                if((s = joiner.isEmpty() ? tryHelpStealer(joiner, task) : joiner.tryRemoveAndExec(task)) == 0 && (s = task.status) >= 0)
                    if(k == 0)
                    {
                        startTime = System.nanoTime();
                        tryPollForAndExec(joiner, task);
                    } else
                    if((k & 0x3f) == 0 && System.nanoTime() - startTime >= 0x40000L && tryCompensate(task, null))
                    {
                        if(task.trySetSignal())
                            synchronized(task)
                            {
                                if(task.status >= 0)
                                    try
                                    {
                                        task.wait();
                                    }
                                    catch(InterruptedException ie) { }
                                else
                                    task.notifyAll();
                            }
                        long c;
                        while(!U.compareAndSwapLong(this, CTL, c = ctl, c + 0x1000000000000L)) ;
                    }
                if(s < 0 || (s = task.status) < 0)
                {
                    joiner.currentJoin = prevJoin;
                    break;
                }
                if((k++ & 0x3f) == 32)
                    Thread.yield();
            } while(true);
        }
        return s;
    }

    final int helpJoinOnce(WorkQueue joiner, ForkJoinTask task)
    {
        int s;
        while((s = task.status) >= 0 && (joiner.isEmpty() ? tryHelpStealer(joiner, task) : joiner.tryRemoveAndExec(task)) != 0) ;
        return s;
    }

    private WorkQueue findNonEmptyStealQueue(WorkQueue w)
    {
        int r;
        int step;
        r = w.seed;
        r ^= r << 13;
        r ^= r >>> 17;
        w.seed = r ^= r << 5;
        step = r >>> 16 | 1;
_L2:
        int rs = runState;
        WorkQueue ws[];
        int m;
        if((ws = workQueues) == null || (m = ws.length - 1) < 1)
            return null;
        int j = m + 1 << 2;
        do
        {
label0:
            {
                WorkQueue q = ws[(r << 1 | 1) & m];
                if(q != null && !q.isEmpty())
                    return q;
                if(--j >= 0)
                    break label0;
                if(runState == rs)
                    return null;
            }
            if(true)
                continue;
            r += step;
        } while(true);
        if(true) goto _L2; else goto _L1
_L1:
    }

    final void helpQuiescePool(WorkQueue w)
    {
        boolean active = true;
        long c;
        do
        {
            do
            {
                ForkJoinTask localTask;
                while((localTask = w.nextLocalTask()) != null) 
                    localTask.doExec();
                WorkQueue q = findNonEmptyStealQueue(w);
                if(q == null)
                    break;
                if(!active)
                {
                    active = true;
                    long c;
                    while(!U.compareAndSwapLong(this, CTL, c = ctl, c + 0x1000000000000L)) ;
                }
                ForkJoinTask t;
                int b;
                if((b = q.base) - q.top < 0 && (t = q.pollAt(b)) != null)
                    w.runSubtask(t);
            } while(true);
            if(active)
            {
                active = false;
                while(!U.compareAndSwapLong(this, CTL, c = ctl, c -= 0x1000000000000L)) ;
            } else
            {
                c = ctl;
            }
        } while((int)(c >> 48) + parallelism != 0);
        while(!U.compareAndSwapLong(this, CTL, c = ctl, c + 0x1000000000000L)) ;
    }

    final ForkJoinTask nextTaskFor(WorkQueue w)
    {
        ForkJoinTask t;
        WorkQueue q;
        int b;
        do
        {
            if((t = w.nextLocalTask()) != null)
                return t;
            if((q = findNonEmptyStealQueue(w)) == null)
                return null;
        } while((b = q.base) - q.top >= 0 || (t = q.pollAt(b)) == null);
        return t;
    }

    final int idlePerActive()
    {
        int p = parallelism;
        int a = p + (int)(ctl >> 48);
        return a <= (p >>>= 1) ? a <= (p >>>= 1) ? a <= (p >>>= 1) ? ((int) (a <= (p >>>= 1) ? 8 : 4)) : 2 : 1 : 0;
    }

    private boolean tryTerminate(boolean now, boolean enable)
    {
        Mutex lock = this.lock;
        do
        {
            long c;
            do
            {
                if(((c = ctl) & 0x80000000L) != 0L)
                {
                    if((short)(int)(c >>> 32) == -parallelism)
                    {
                        lock.lock();
                        termination.signalAll();
                        lock.unlock();
                    }
                    return true;
                }
                if(runState >= 0)
                {
                    if(!enable)
                        return false;
                    lock.lock();
                    runState |= 0x80000000;
                    lock.unlock();
                }
                if(!now)
                {
                    if((int)(c >> 48) != -parallelism || hasQueuedSubmissions())
                        return false;
                    WorkQueue ws[] = workQueues;
                    if(ws != null)
                    {
                        for(int i = 1; i < ws.length; i += 2)
                        {
                            WorkQueue w;
                            if((w = ws[i]) != null && w.eventCount >= 0)
                                return false;
                        }

                    }
                }
            } while(!U.compareAndSwapLong(this, CTL, c, c | 0x80000000L));
            int pass = 0;
            while(pass < 3) 
            {
                WorkQueue ws[] = workQueues;
                if(ws != null)
                {
                    int n = ws.length;
                    for(int i = 0; i < n; i++)
                    {
                        WorkQueue w;
                        if((w = ws[i]) == null)
                            continue;
                        w.runState = -1;
                        if(pass <= 0)
                            continue;
                        w.cancelAll();
                        if(pass > 1)
                            w.interruptOwner();
                    }

                    do
                    {
                        WorkQueue w;
                        int i;
                        int e;
                        long cc;
                        if((e = (int)(cc = ctl) & 0x7fffffff) == 0 || (i = e & 0xffff) >= n || (w = ws[i]) == null)
                            break;
                        long nc = (long)(w.nextWait & 0x7fffffff) | cc + 0x1000000000000L & 0xffff000000000000L | cc & 0xffff80000000L;
                        if(w.eventCount == (e | 0x80000000) && U.compareAndSwapLong(this, CTL, cc, nc))
                        {
                            w.eventCount = e + 0x10000 & 0x7fffffff;
                            w.runState = -1;
                            Thread p;
                            if((p = w.parker) != null)
                                U.unpark(p);
                        }
                    } while(true);
                }
                pass++;
            }
        } while(true);
    }

    public ForkJoinPool()
    {
        this(Runtime.getRuntime().availableProcessors(), defaultForkJoinWorkerThreadFactory, null, false);
    }

    public ForkJoinPool(int parallelism)
    {
        this(parallelism, defaultForkJoinWorkerThreadFactory, null, false);
    }

    public ForkJoinPool(int parallelism, ForkJoinWorkerThreadFactory factory, Thread.UncaughtExceptionHandler handler, boolean asyncMode)
    {
        checkPermission();
        if(factory == null)
            throw new NullPointerException();
        if(parallelism <= 0 || parallelism > 32767)
        {
            throw new IllegalArgumentException();
        } else
        {
            this.parallelism = parallelism;
            this.factory = factory;
            ueh = handler;
            localMode = asyncMode ? 1 : 0;
            long np = -parallelism;
            ctl = np << 48 & 0xffff000000000000L | np << 32 & 0xffff00000000L;
            int n = parallelism - 1;
            n |= n >>> 1;
            n |= n >>> 2;
            n |= n >>> 4;
            n |= n >>> 8;
            n |= n >>> 16;
            int size = n + 1 << 1;
            submitMask = size - 1;
            workQueues = new WorkQueue[size];
            termination = (lock = new Mutex()).newCondition();
            stealCount = new AtomicLong();
            nextWorkerNumber = new AtomicInteger();
            int pn = poolNumberGenerator.incrementAndGet();
            StringBuilder sb = new StringBuilder("ForkJoinPool-");
            sb.append(Integer.toString(pn));
            sb.append("-worker-");
            workerNamePrefix = sb.toString();
            lock.lock();
            runState = 1;
            lock.unlock();
            return;
        }
    }

    public Object invoke(ForkJoinTask task)
    {
        if(task == null)
        {
            throw new NullPointerException();
        } else
        {
            doSubmit(task);
            return task.join();
        }
    }

    public void execute(ForkJoinTask task)
    {
        if(task == null)
        {
            throw new NullPointerException();
        } else
        {
            doSubmit(task);
            return;
        }
    }

    public void execute(Runnable task)
    {
        if(task == null)
            throw new NullPointerException();
        ForkJoinTask job;
        if(task instanceof ForkJoinTask)
            job = (ForkJoinTask)task;
        else
            job = new ForkJoinTask.AdaptedRunnableAction(task);
        doSubmit(job);
    }

    public ForkJoinTask submit(ForkJoinTask task)
    {
        if(task == null)
        {
            throw new NullPointerException();
        } else
        {
            doSubmit(task);
            return task;
        }
    }

    public ForkJoinTask submit(Callable task)
    {
        ForkJoinTask job = new ForkJoinTask.AdaptedCallable(task);
        doSubmit(job);
        return job;
    }

    public ForkJoinTask submit(Runnable task, Object result)
    {
        ForkJoinTask job = new ForkJoinTask.AdaptedRunnable(task, result);
        doSubmit(job);
        return job;
    }

    public ForkJoinTask submit(Runnable task)
    {
        if(task == null)
            throw new NullPointerException();
        ForkJoinTask job;
        if(task instanceof ForkJoinTask)
            job = (ForkJoinTask)task;
        else
            job = new ForkJoinTask.AdaptedRunnableAction(task);
        doSubmit(job);
        return job;
    }

    public List invokeAll(Collection tasks)
    {
        List fs;
        List futures;
        boolean done;
        fs = new ArrayList(tasks.size());
        futures = fs;
        done = false;
        List list;
        ForkJoinTask f;
        for(Iterator i$ = tasks.iterator(); i$.hasNext(); fs.add(f))
        {
            Callable t = (Callable)i$.next();
            f = new ForkJoinTask.AdaptedCallable(t);
            doSubmit(f);
        }

        ForkJoinTask f;
        for(Iterator i$ = fs.iterator(); i$.hasNext(); f.quietlyJoin())
            f = (ForkJoinTask)i$.next();

        done = true;
        list = futures;
        if(!done)
        {
            ForkJoinTask f;
            for(Iterator i$ = fs.iterator(); i$.hasNext(); f.cancel(false))
                f = (ForkJoinTask)i$.next();

        }
        return list;
        Exception exception;
        exception;
        if(!done)
        {
            ForkJoinTask f;
            for(Iterator i$ = fs.iterator(); i$.hasNext(); f.cancel(false))
                f = (ForkJoinTask)i$.next();

        }
        throw exception;
    }

    public ForkJoinWorkerThreadFactory getFactory()
    {
        return factory;
    }

    public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler()
    {
        return ueh;
    }

    public int getParallelism()
    {
        return parallelism;
    }

    public int getPoolSize()
    {
        return parallelism + (short)(int)(ctl >>> 32);
    }

    public boolean getAsyncMode()
    {
        return localMode != 0;
    }

    public int getRunningThreadCount()
    {
        int rc = 0;
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 1; i < ws.length; i += 2)
            {
                WorkQueue w;
                if((w = ws[i]) != null && w.isApparentlyUnblocked())
                    rc++;
            }

        }
        return rc;
    }

    public int getActiveThreadCount()
    {
        int r = parallelism + (int)(ctl >> 48);
        return r > 0 ? r : 0;
    }

    public boolean isQuiescent()
    {
        return (int)(ctl >> 48) + parallelism == 0;
    }

    public long getStealCount()
    {
        long count = stealCount.get();
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 1; i < ws.length; i += 2)
            {
                WorkQueue w;
                if((w = ws[i]) != null)
                    count += w.totalSteals;
            }

        }
        return count;
    }

    public long getQueuedTaskCount()
    {
        long count = 0L;
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 1; i < ws.length; i += 2)
            {
                WorkQueue w;
                if((w = ws[i]) != null)
                    count += w.queueSize();
            }

        }
        return count;
    }

    public int getQueuedSubmissionCount()
    {
        int count = 0;
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 0; i < ws.length; i += 2)
            {
                WorkQueue w;
                if((w = ws[i]) != null)
                    count += w.queueSize();
            }

        }
        return count;
    }

    public boolean hasQueuedSubmissions()
    {
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 0; i < ws.length; i += 2)
            {
                WorkQueue w;
                if((w = ws[i]) != null && !w.isEmpty())
                    return true;
            }

        }
        return false;
    }

    protected ForkJoinTask pollSubmission()
    {
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 0; i < ws.length; i += 2)
            {
                WorkQueue w;
                ForkJoinTask t;
                if((w = ws[i]) != null && (t = w.poll()) != null)
                    return t;
            }

        }
        return null;
    }

    protected int drainTasksTo(Collection c)
    {
        int count = 0;
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 0; i < ws.length; i++)
            {
                WorkQueue w;
                if((w = ws[i]) == null)
                    continue;
                ForkJoinTask t;
                while((t = w.poll()) != null) 
                {
                    c.add(t);
                    count++;
                }
            }

        }
        return count;
    }

    public String toString()
    {
        long qt = 0L;
        long qs = 0L;
        int rc = 0;
        long st = stealCount.get();
        long c = ctl;
        WorkQueue ws[];
        if((ws = workQueues) != null)
        {
            for(int i = 0; i < ws.length; i++)
            {
                WorkQueue w;
                if((w = ws[i]) == null)
                    continue;
                int size = w.queueSize();
                if((i & 1) == 0)
                {
                    qs += size;
                    continue;
                }
                qt += size;
                st += w.totalSteals;
                if(w.isApparentlyUnblocked())
                    rc++;
            }

        }
        int pc = parallelism;
        int tc = pc + (short)(int)(c >>> 32);
        int ac = pc + (int)(c >> 48);
        if(ac < 0)
            ac = 0;
        String level;
        if((c & 0x80000000L) != 0L)
            level = tc != 0 ? "Terminating" : "Terminated";
        else
            level = runState >= 0 ? "Running" : "Shutting down";
        return (new StringBuilder()).append(super.toString()).append("[").append(level).append(", parallelism = ").append(pc).append(", size = ").append(tc).append(", active = ").append(ac).append(", running = ").append(rc).append(", steals = ").append(st).append(", tasks = ").append(qt).append(", submissions = ").append(qs).append("]").toString();
    }

    public void shutdown()
    {
        checkPermission();
        tryTerminate(false, true);
    }

    public List shutdownNow()
    {
        checkPermission();
        tryTerminate(true, true);
        return Collections.emptyList();
    }

    public boolean isTerminated()
    {
        long c = ctl;
        return (c & 0x80000000L) != 0L && (short)(int)(c >>> 32) == -parallelism;
    }

    public boolean isTerminating()
    {
        long c = ctl;
        return (c & 0x80000000L) != 0L && (short)(int)(c >>> 32) != -parallelism;
    }

    public boolean isShutdown()
    {
        return runState < 0;
    }

    public boolean awaitTermination(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        long nanos;
        Mutex lock;
        nanos = unit.toNanos(timeout);
        lock = this.lock;
        lock.lock();
_L2:
        boolean flag;
        if(!isTerminated())
            break MISSING_BLOCK_LABEL_36;
        flag = true;
        lock.unlock();
        return flag;
        if(nanos > 0L)
            break MISSING_BLOCK_LABEL_54;
        flag = false;
        lock.unlock();
        return flag;
        nanos = termination.awaitNanos(nanos);
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    public static void managedBlock(ManagedBlocker blocker)
        throws InterruptedException
    {
        ForkJoinPool p;
        Thread t = Thread.currentThread();
        p = (t instanceof ForkJoinWorkerThread) ? ((ForkJoinWorkerThread)t).pool : null;
        do
            if(blocker.isReleasable())
                break MISSING_BLOCK_LABEL_88;
        while(p != null && !p.tryCompensate(null, blocker));
        while(!blocker.isReleasable() && !blocker.block()) ;
        if(p != null)
            p.incrementActiveCount();
        break MISSING_BLOCK_LABEL_88;
        Exception exception;
        exception;
        if(p != null)
            p.incrementActiveCount();
        throw exception;
    }

    protected RunnableFuture newTaskFor(Runnable runnable, Object value)
    {
        return new ForkJoinTask.AdaptedRunnable(runnable, value);
    }

    protected RunnableFuture newTaskFor(Callable callable)
    {
        return new ForkJoinTask.AdaptedCallable(callable);
    }

    private static Unsafe getUnsafe()
    {
        return scala.concurrent.util.Unsafe.instance;
    }

    public volatile Future submit(Callable x0)
    {
        return submit(x0);
    }

    public volatile Future submit(Runnable x0, Object x1)
    {
        return submit(x0, x1);
    }

    public volatile Future submit(Runnable x0)
    {
        return submit(x0);
    }

    public static final ForkJoinWorkerThreadFactory defaultForkJoinWorkerThreadFactory = new DefaultForkJoinWorkerThreadFactory();
    private static final AtomicInteger poolNumberGenerator = new AtomicInteger();
    static final AtomicInteger nextSubmitterSeed = new AtomicInteger(0x55555555);
    private static final RuntimePermission modifyThreadPermission = new RuntimePermission("modifyThread");
    private static final ThreadSubmitter submitters = new ThreadSubmitter();
    private static final long SHRINK_RATE = 0xee6b2800L;
    private static final long SHRINK_TIMEOUT = 0xd693a400L;
    private static final int MAX_HELP = 64;
    private static final long COMPENSATION_DELAY = 0x40000L;
    private static final int SEED_INCREMENT = 0x61c88647;
    private static final int AC_SHIFT = 48;
    private static final int TC_SHIFT = 32;
    private static final int ST_SHIFT = 31;
    private static final int EC_SHIFT = 16;
    private static final int SMASK = 65535;
    private static final int MAX_CAP = 32767;
    private static final int SQMASK = 65534;
    private static final int SHORT_SIGN = 32768;
    private static final int INT_SIGN = 0x80000000;
    private static final long STOP_BIT = 0x80000000L;
    private static final long AC_MASK = 0xffff000000000000L;
    private static final long TC_MASK = 0xffff00000000L;
    private static final long TC_UNIT = 0x100000000L;
    private static final long AC_UNIT = 0x1000000000000L;
    private static final int UAC_SHIFT = 16;
    private static final int UTC_SHIFT = 0;
    private static final int UAC_MASK = 0xffff0000;
    private static final int UTC_MASK = 65535;
    private static final int UAC_UNIT = 0x10000;
    private static final int UTC_UNIT = 1;
    private static final int E_MASK = 0x7fffffff;
    private static final int E_SEQ = 0x10000;
    private static final int SHUTDOWN = 0x80000000;
    static final int LIFO_QUEUE = 0;
    static final int FIFO_QUEUE = 1;
    static final int SHARED_QUEUE = -1;
    volatile long ctl;
    final int parallelism;
    final int localMode;
    final int submitMask;
    int nextSeed;
    volatile int runState;
    WorkQueue workQueues[];
    final Mutex lock;
    final Condition termination;
    final ForkJoinWorkerThreadFactory factory;
    final Thread.UncaughtExceptionHandler ueh;
    final AtomicLong stealCount;
    final AtomicInteger nextWorkerNumber;
    final String workerNamePrefix;
    private static final Unsafe U;
    private static final long CTL;
    private static final long PARKBLOCKER;
    private static final int ABASE;
    private static final int ASHIFT;

    static 
    {
        int s;
        try
        {
            U = getUnsafe();
            Class k = scala/concurrent/forkjoin/ForkJoinPool;
            Class ak = [Lscala/concurrent/forkjoin/ForkJoinTask;;
            CTL = U.objectFieldOffset(k.getDeclaredField("ctl"));
            Class tk = java/lang/Thread;
            PARKBLOCKER = U.objectFieldOffset(tk.getDeclaredField("parkBlocker"));
            ABASE = U.arrayBaseOffset(ak);
            s = U.arrayIndexScale(ak);
        }
        catch(Exception e)
        {
            throw new Error(e);
        }
        if((s & s - 1) != 0)
        {
            throw new Error("data type scale not a power of two");
        } else
        {
            ASHIFT = 31 - Integer.numberOfLeadingZeros(s);
        }
    }

}
