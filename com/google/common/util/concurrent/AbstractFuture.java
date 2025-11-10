// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFuture.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.google.j2objc.annotations.ReflectionSupport;
import java.lang.reflect.Field;
import java.security.*;
import java.util.Locale;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

// Referenced classes of package com.google.common.util.concurrent:
//            ListenableFuture, DirectExecutor

public abstract class AbstractFuture extends InternalFutureFailureAccess
    implements ListenableFuture
{
    private static final class SynchronizedHelper extends AtomicHelper
    {

        void putThread(Waiter waiter, Thread newValue)
        {
            waiter.thread = newValue;
        }

        void putNext(Waiter waiter, Waiter newValue)
        {
            waiter.next = newValue;
        }

        boolean casWaiters(AbstractFuture future, Waiter expect, Waiter update)
        {
            AbstractFuture abstractfuture = future;
            JVM INSTR monitorenter ;
            if(future.waiters == expect)
            {
                future.waiters = update;
                return true;
            }
            false;
            abstractfuture;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        boolean casListeners(AbstractFuture future, Listener expect, Listener update)
        {
            AbstractFuture abstractfuture = future;
            JVM INSTR monitorenter ;
            if(future.listeners == expect)
            {
                future.listeners = update;
                return true;
            }
            false;
            abstractfuture;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        boolean casValue(AbstractFuture future, Object expect, Object update)
        {
            AbstractFuture abstractfuture = future;
            JVM INSTR monitorenter ;
            if(future.value == expect)
            {
                future.value = update;
                return true;
            }
            false;
            abstractfuture;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        private SynchronizedHelper()
        {
        }

    }

    private static final class SafeAtomicHelper extends AtomicHelper
    {

        void putThread(Waiter waiter, Thread newValue)
        {
            waiterThreadUpdater.lazySet(waiter, newValue);
        }

        void putNext(Waiter waiter, Waiter newValue)
        {
            waiterNextUpdater.lazySet(waiter, newValue);
        }

        boolean casWaiters(AbstractFuture future, Waiter expect, Waiter update)
        {
            return waitersUpdater.compareAndSet(future, expect, update);
        }

        boolean casListeners(AbstractFuture future, Listener expect, Listener update)
        {
            return listenersUpdater.compareAndSet(future, expect, update);
        }

        boolean casValue(AbstractFuture future, Object expect, Object update)
        {
            return valueUpdater.compareAndSet(future, expect, update);
        }

        final AtomicReferenceFieldUpdater waiterThreadUpdater;
        final AtomicReferenceFieldUpdater waiterNextUpdater;
        final AtomicReferenceFieldUpdater waitersUpdater;
        final AtomicReferenceFieldUpdater listenersUpdater;
        final AtomicReferenceFieldUpdater valueUpdater;

        SafeAtomicHelper(AtomicReferenceFieldUpdater waiterThreadUpdater, AtomicReferenceFieldUpdater waiterNextUpdater, AtomicReferenceFieldUpdater waitersUpdater, AtomicReferenceFieldUpdater listenersUpdater, AtomicReferenceFieldUpdater valueUpdater)
        {
            this.waiterThreadUpdater = waiterThreadUpdater;
            this.waiterNextUpdater = waiterNextUpdater;
            this.waitersUpdater = waitersUpdater;
            this.listenersUpdater = listenersUpdater;
            this.valueUpdater = valueUpdater;
        }
    }

    private static final class UnsafeAtomicHelper extends AtomicHelper
    {

        void putThread(Waiter waiter, Thread newValue)
        {
            UNSAFE.putObject(waiter, WAITER_THREAD_OFFSET, newValue);
        }

        void putNext(Waiter waiter, Waiter newValue)
        {
            UNSAFE.putObject(waiter, WAITER_NEXT_OFFSET, newValue);
        }

        boolean casWaiters(AbstractFuture future, Waiter expect, Waiter update)
        {
            return UNSAFE.compareAndSwapObject(future, WAITERS_OFFSET, expect, update);
        }

        boolean casListeners(AbstractFuture future, Listener expect, Listener update)
        {
            return UNSAFE.compareAndSwapObject(future, LISTENERS_OFFSET, expect, update);
        }

        boolean casValue(AbstractFuture future, Object expect, Object update)
        {
            return UNSAFE.compareAndSwapObject(future, VALUE_OFFSET, expect, update);
        }

        static final Unsafe UNSAFE;
        static final long LISTENERS_OFFSET;
        static final long WAITERS_OFFSET;
        static final long VALUE_OFFSET;
        static final long WAITER_THREAD_OFFSET;
        static final long WAITER_NEXT_OFFSET;

        static 
        {
            Unsafe unsafe = null;
            try
            {
                unsafe = Unsafe.getUnsafe();
            }
            catch(SecurityException tryReflectionInstead)
            {
                try
                {
                    unsafe = (Unsafe)AccessController.doPrivileged(new PrivilegedExceptionAction() {

                        public Unsafe run()
                            throws Exception
                        {
                            Class k = sun/misc/Unsafe;
                            Field afield[] = k.getDeclaredFields();
                            int i = afield.length;
                            for(int j = 0; j < i; j++)
                            {
                                Field f = afield[j];
                                f.setAccessible(true);
                                Object x = f.get(null);
                                if(k.isInstance(x))
                                    return (Unsafe)k.cast(x);
                            }

                            throw new NoSuchFieldError("the Unsafe");
                        }

                        public volatile Object run()
                            throws Exception
                        {
                            return run();
                        }

                    }
);
                }
                catch(PrivilegedActionException e)
                {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            }
            try
            {
                Class abstractFuture = com/google/common/util/concurrent/AbstractFuture;
                WAITERS_OFFSET = unsafe.objectFieldOffset(abstractFuture.getDeclaredField("waiters"));
                LISTENERS_OFFSET = unsafe.objectFieldOffset(abstractFuture.getDeclaredField("listeners"));
                VALUE_OFFSET = unsafe.objectFieldOffset(abstractFuture.getDeclaredField("value"));
                WAITER_THREAD_OFFSET = unsafe.objectFieldOffset(com/google/common/util/concurrent/AbstractFuture$Waiter.getDeclaredField("thread"));
                WAITER_NEXT_OFFSET = unsafe.objectFieldOffset(com/google/common/util/concurrent/AbstractFuture$Waiter.getDeclaredField("next"));
                UNSAFE = unsafe;
            }
            catch(Exception e)
            {
                Throwables.throwIfUnchecked(e);
                throw new RuntimeException(e);
            }
        }

        private UnsafeAtomicHelper()
        {
        }

    }

    private static abstract class AtomicHelper
    {

        abstract void putThread(Waiter waiter, Thread thread);

        abstract void putNext(Waiter waiter, Waiter waiter1);

        abstract boolean casWaiters(AbstractFuture abstractfuture, Waiter waiter, Waiter waiter1);

        abstract boolean casListeners(AbstractFuture abstractfuture, Listener listener, Listener listener1);

        abstract boolean casValue(AbstractFuture abstractfuture, Object obj, Object obj1);

        private AtomicHelper()
        {
        }

    }

    private static final class SetFuture
        implements Runnable
    {

        public void run()
        {
            if(owner.value != this)
                return;
            Object valueToSet = AbstractFuture.getFutureValue(future);
            if(AbstractFuture.ATOMIC_HELPER.casValue(owner, this, valueToSet))
                AbstractFuture.complete(owner);
        }

        final AbstractFuture owner;
        final ListenableFuture future;

        SetFuture(AbstractFuture owner, ListenableFuture future)
        {
            this.owner = owner;
            this.future = future;
        }
    }

    private static final class Cancellation
    {

        static final Cancellation CAUSELESS_INTERRUPTED;
        static final Cancellation CAUSELESS_CANCELLED;
        final boolean wasInterrupted;
        final Throwable cause;

        static 
        {
            if(AbstractFuture.GENERATE_CANCELLATION_CAUSES)
            {
                CAUSELESS_CANCELLED = null;
                CAUSELESS_INTERRUPTED = null;
            } else
            {
                CAUSELESS_CANCELLED = new Cancellation(false, null);
                CAUSELESS_INTERRUPTED = new Cancellation(true, null);
            }
        }

        Cancellation(boolean wasInterrupted, Throwable cause)
        {
            this.wasInterrupted = wasInterrupted;
            this.cause = cause;
        }
    }

    private static final class Failure
    {

        static final Failure FALLBACK_INSTANCE = new Failure(new Throwable("Failure occurred while trying to finish a future.") {

            public synchronized Throwable fillInStackTrace()
            {
                return this;
            }

        }
);
        final Throwable exception;


        Failure(Throwable exception)
        {
            this.exception = (Throwable)Preconditions.checkNotNull(exception);
        }
    }

    private static final class Listener
    {

        static final Listener TOMBSTONE = new Listener(null, null);
        final Runnable task;
        final Executor executor;
        Listener next;


        Listener(Runnable task, Executor executor)
        {
            this.task = task;
            this.executor = executor;
        }
    }

    private static final class Waiter
    {

        void setNext(Waiter next)
        {
            AbstractFuture.ATOMIC_HELPER.putNext(this, next);
        }

        void unpark()
        {
            Thread w = thread;
            if(w != null)
            {
                thread = null;
                LockSupport.unpark(w);
            }
        }

        static final Waiter TOMBSTONE = new Waiter(false);
        volatile Thread thread;
        volatile Waiter next;


        Waiter(boolean unused)
        {
        }

        Waiter()
        {
            AbstractFuture.ATOMIC_HELPER.putThread(this, Thread.currentThread());
        }
    }

    static abstract class TrustedFuture extends AbstractFuture
        implements Trusted
    {

        public final Object get()
            throws InterruptedException, ExecutionException
        {
            return get();
        }

        public final Object get(long timeout, TimeUnit unit)
            throws InterruptedException, ExecutionException, TimeoutException
        {
            return get(timeout, unit);
        }

        public final boolean isDone()
        {
            return isDone();
        }

        public final boolean isCancelled()
        {
            return isCancelled();
        }

        public final void addListener(Runnable listener, Executor executor)
        {
            addListener(listener, executor);
        }

        public final boolean cancel(boolean mayInterruptIfRunning)
        {
            return cancel(mayInterruptIfRunning);
        }

        TrustedFuture()
        {
        }
    }

    static interface Trusted
        extends ListenableFuture
    {
    }


    private void removeWaiter(Waiter node)
    {
        node.thread = null;
_L3:
        Waiter pred;
        Waiter curr;
        pred = null;
        curr = waiters;
        if(curr == Waiter.TOMBSTONE)
            return;
_L6:
        if(curr == null) goto _L2; else goto _L1
_L1:
        Waiter succ;
        succ = curr.next;
        if(curr.thread != null)
        {
            pred = curr;
            continue; /* Loop/switch isn't completed */
        }
        if(pred == null)
            continue; /* Loop/switch isn't completed */
        pred.next = succ;
        if(pred.thread != null) goto _L4; else goto _L3
_L4:
        continue; /* Loop/switch isn't completed */
        if(ATOMIC_HELPER.casWaiters(this, curr, succ)) goto _L5; else goto _L3
_L5:
        curr = succ;
          goto _L6
_L2:
    }

    protected AbstractFuture()
    {
    }

    public Object get(long timeout, TimeUnit unit)
        throws InterruptedException, TimeoutException, ExecutionException
    {
        long remainingNanos;
        long endNanos;
label0:
        {
            long timeoutNanos = unit.toNanos(timeout);
            remainingNanos = timeoutNanos;
            if(Thread.interrupted())
                throw new InterruptedException();
            Object localValue = value;
            if((localValue != null) & (!(localValue instanceof SetFuture)))
                return getDoneValue(localValue);
            endNanos = remainingNanos <= 0L ? 0L : System.nanoTime() + remainingNanos;
            if(remainingNanos < 1000L)
                break label0;
            Waiter oldHead = waiters;
            if(oldHead != Waiter.TOMBSTONE)
            {
                Waiter node = new Waiter();
                do
                {
                    node.setNext(oldHead);
                    if(ATOMIC_HELPER.casWaiters(this, oldHead, node))
                    {
                        do
                        {
                            LockSupport.parkNanos(this, remainingNanos);
                            if(Thread.interrupted())
                            {
                                removeWaiter(node);
                                throw new InterruptedException();
                            }
                            localValue = value;
                            if((localValue != null) & (!(localValue instanceof SetFuture)))
                                return getDoneValue(localValue);
                            remainingNanos = endNanos - System.nanoTime();
                        } while(remainingNanos >= 1000L);
                        removeWaiter(node);
                        break label0;
                    }
                    oldHead = waiters;
                } while(oldHead != Waiter.TOMBSTONE);
            }
            return getDoneValue(value);
        }
        for(; remainingNanos > 0L; remainingNanos = endNanos - System.nanoTime())
        {
            Object localValue = value;
            if((localValue != null) & (!(localValue instanceof SetFuture)))
                return getDoneValue(localValue);
            if(Thread.interrupted())
                throw new InterruptedException();
        }

        String futureToString = toString();
        String unitString = unit.toString().toLowerCase(Locale.ROOT);
        String message = (new StringBuilder()).append("Waited ").append(timeout).append(" ").append(unit.toString().toLowerCase(Locale.ROOT)).toString();
        if(remainingNanos + 1000L < 0L)
        {
            message = (new StringBuilder()).append(message).append(" (plus ").toString();
            long overWaitNanos = -remainingNanos;
            long overWaitUnits = unit.convert(overWaitNanos, TimeUnit.NANOSECONDS);
            long overWaitLeftoverNanos = overWaitNanos - unit.toNanos(overWaitUnits);
            boolean shouldShowExtraNanos = overWaitUnits == 0L || overWaitLeftoverNanos > 1000L;
            if(overWaitUnits > 0L)
            {
                message = (new StringBuilder()).append(message).append(overWaitUnits).append(" ").append(unitString).toString();
                if(shouldShowExtraNanos)
                    message = (new StringBuilder()).append(message).append(",").toString();
                message = (new StringBuilder()).append(message).append(" ").toString();
            }
            if(shouldShowExtraNanos)
                message = (new StringBuilder()).append(message).append(overWaitLeftoverNanos).append(" nanoseconds ").toString();
            message = (new StringBuilder()).append(message).append("delay)").toString();
        }
        if(isDone())
            throw new TimeoutException((new StringBuilder()).append(message).append(" but future completed as timeout expired").toString());
        else
            throw new TimeoutException((new StringBuilder()).append(message).append(" for ").append(futureToString).toString());
    }

    public Object get()
        throws InterruptedException, ExecutionException
    {
        if(Thread.interrupted())
            throw new InterruptedException();
        Object localValue = value;
        if((localValue != null) & (!(localValue instanceof SetFuture)))
            return getDoneValue(localValue);
        Waiter oldHead = waiters;
        if(oldHead != Waiter.TOMBSTONE)
        {
            Waiter node = new Waiter();
            do
            {
                node.setNext(oldHead);
                if(ATOMIC_HELPER.casWaiters(this, oldHead, node))
                {
                    do
                    {
                        LockSupport.park(this);
                        if(Thread.interrupted())
                        {
                            removeWaiter(node);
                            throw new InterruptedException();
                        }
                        localValue = value;
                    } while(!((localValue != null) & (!(localValue instanceof SetFuture))));
                    return getDoneValue(localValue);
                }
                oldHead = waiters;
            } while(oldHead != Waiter.TOMBSTONE);
        }
        return getDoneValue(value);
    }

    private Object getDoneValue(Object obj)
        throws ExecutionException
    {
        if(obj instanceof Cancellation)
            throw cancellationExceptionWithCause("Task was cancelled.", ((Cancellation)obj).cause);
        if(obj instanceof Failure)
            throw new ExecutionException(((Failure)obj).exception);
        if(obj == NULL)
        {
            return null;
        } else
        {
            Object asV = obj;
            return asV;
        }
    }

    public boolean isDone()
    {
        Object localValue = value;
        return (localValue != null) & (!(localValue instanceof SetFuture));
    }

    public boolean isCancelled()
    {
        Object localValue = value;
        return localValue instanceof Cancellation;
    }

    public boolean cancel(boolean mayInterruptIfRunning)
    {
        Object localValue = value;
        boolean rValue = false;
        if((localValue == null) | (localValue instanceof SetFuture))
        {
            Object valueToSet = GENERATE_CANCELLATION_CAUSES ? ((Object) (new Cancellation(mayInterruptIfRunning, new CancellationException("Future.cancel() was called.")))) : ((Object) (mayInterruptIfRunning ? ((Object) (Cancellation.CAUSELESS_INTERRUPTED)) : ((Object) (Cancellation.CAUSELESS_CANCELLED))));
label0:
            do
            {
                AbstractFuture abstractFuture;
                for(abstractFuture = this; ATOMIC_HELPER.casValue(abstractFuture, localValue, valueToSet);)
                {
                    rValue = true;
                    if(mayInterruptIfRunning)
                        abstractFuture.interruptTask();
                    complete(abstractFuture);
                    if(!(localValue instanceof SetFuture))
                        break label0;
                    ListenableFuture futureToPropagateTo = ((SetFuture)localValue).future;
                    if(futureToPropagateTo instanceof Trusted)
                    {
                        AbstractFuture trusted = (AbstractFuture)futureToPropagateTo;
                        localValue = trusted.value;
                        if(!((localValue == null) | (localValue instanceof SetFuture)))
                            break label0;
                        abstractFuture = trusted;
                    } else
                    {
                        futureToPropagateTo.cancel(mayInterruptIfRunning);
                        break label0;
                    }
                }

                localValue = abstractFuture.value;
            } while(localValue instanceof SetFuture);
        }
        return rValue;
    }

    protected void interruptTask()
    {
    }

    protected final boolean wasInterrupted()
    {
        Object localValue = value;
        return (localValue instanceof Cancellation) && ((Cancellation)localValue).wasInterrupted;
    }

    public void addListener(Runnable listener, Executor executor)
    {
        Preconditions.checkNotNull(listener, "Runnable was null.");
        Preconditions.checkNotNull(executor, "Executor was null.");
        if(!isDone())
        {
            Listener oldHead = listeners;
            if(oldHead != Listener.TOMBSTONE)
            {
                Listener newNode = new Listener(listener, executor);
                do
                {
                    newNode.next = oldHead;
                    if(ATOMIC_HELPER.casListeners(this, oldHead, newNode))
                        return;
                    oldHead = listeners;
                } while(oldHead != Listener.TOMBSTONE);
            }
        }
        executeListener(listener, executor);
    }

    protected boolean set(Object value)
    {
        Object valueToSet = value != null ? value : NULL;
        if(ATOMIC_HELPER.casValue(this, null, valueToSet))
        {
            complete(this);
            return true;
        } else
        {
            return false;
        }
    }

    protected boolean setException(Throwable throwable)
    {
        Object valueToSet = new Failure((Throwable)Preconditions.checkNotNull(throwable));
        if(ATOMIC_HELPER.casValue(this, null, valueToSet))
        {
            complete(this);
            return true;
        } else
        {
            return false;
        }
    }

    protected boolean setFuture(ListenableFuture future)
    {
        Preconditions.checkNotNull(future);
        Object localValue = this.value;
        if(localValue == null)
        {
            if(future.isDone())
            {
                Object value = getFutureValue(future);
                if(ATOMIC_HELPER.casValue(this, null, value))
                {
                    complete(this);
                    return true;
                } else
                {
                    return false;
                }
            }
            SetFuture valueToSet = new SetFuture(this, future);
            if(ATOMIC_HELPER.casValue(this, null, valueToSet))
            {
                try
                {
                    future.addListener(valueToSet, DirectExecutor.INSTANCE);
                }
                catch(Throwable t)
                {
                    Failure failure;
                    try
                    {
                        failure = new Failure(t);
                    }
                    catch(Throwable oomMostLikely)
                    {
                        failure = Failure.FALLBACK_INSTANCE;
                    }
                    boolean flag = ATOMIC_HELPER.casValue(this, valueToSet, failure);
                }
                return true;
            }
            localValue = this.value;
        }
        if(localValue instanceof Cancellation)
            future.cancel(((Cancellation)localValue).wasInterrupted);
        return false;
    }

    private static Object getFutureValue(ListenableFuture future)
    {
        if(future instanceof Trusted)
        {
            Object v = ((AbstractFuture)future).value;
            if(v instanceof Cancellation)
            {
                Cancellation c = (Cancellation)v;
                if(c.wasInterrupted)
                    v = c.cause == null ? ((Object) (Cancellation.CAUSELESS_CANCELLED)) : ((Object) (new Cancellation(false, c.cause)));
            }
            return v;
        }
        if(future instanceof InternalFutureFailureAccess)
        {
            Throwable throwable = InternalFutures.tryInternalFastPathGetFailure((InternalFutureFailureAccess)future);
            if(throwable != null)
                return new Failure(throwable);
        }
        boolean wasCancelled = future.isCancelled();
        if((!GENERATE_CANCELLATION_CAUSES) & wasCancelled)
            return Cancellation.CAUSELESS_CANCELLED;
        Object v;
        try
        {
            v = getUninterruptibly(future);
            if(wasCancelled)
                return new Cancellation(false, new IllegalArgumentException((new StringBuilder()).append("get() did not throw CancellationException, despite reporting isCancelled() == true: ").append(future).toString()));
        }
        catch(ExecutionException exception)
        {
            if(wasCancelled)
                return new Cancellation(false, new IllegalArgumentException((new StringBuilder()).append("get() did not throw CancellationException, despite reporting isCancelled() == true: ").append(future).toString(), exception));
            else
                return new Failure(exception.getCause());
        }
        catch(CancellationException cancellation)
        {
            if(!wasCancelled)
                return new Failure(new IllegalArgumentException((new StringBuilder()).append("get() threw CancellationException, despite reporting isCancelled() == false: ").append(future).toString(), cancellation));
            else
                return new Cancellation(false, cancellation);
        }
        catch(Throwable t)
        {
            return new Failure(t);
        }
        return v != null ? v : NULL;
    }

    private static Object getUninterruptibly(Future future)
        throws ExecutionException
    {
        boolean interrupted = false;
_L2:
        Object obj = future.get();
        if(interrupted)
            Thread.currentThread().interrupt();
        return obj;
        InterruptedException e;
        e;
        interrupted = true;
        if(true) goto _L2; else goto _L1
_L1:
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
    }

    private static void complete(AbstractFuture future)
    {
        Listener next = null;
_L5:
        future.releaseWaiters();
        future.afterDone();
        next = future.clearListeners(next);
        future = null;
_L4:
        Listener curr;
        Runnable task;
        if(next == null)
            break MISSING_BLOCK_LABEL_103;
        curr = next;
        next = next.next;
        task = curr.task;
        if(!(task instanceof SetFuture)) goto _L2; else goto _L1
_L1:
        SetFuture setFuture;
        setFuture = (SetFuture)task;
        future = setFuture.owner;
        if(future.value != setFuture) goto _L4; else goto _L3
_L3:
        Object valueToSet = getFutureValue(setFuture.future);
        if(!ATOMIC_HELPER.casValue(future, setFuture, valueToSet)) goto _L4; else goto _L5
_L2:
        executeListener(task, curr.executor);
          goto _L4
    }

    protected void afterDone()
    {
    }

    protected final Throwable tryInternalFastPathGetFailure()
    {
        if(this instanceof Trusted)
        {
            Object obj = value;
            if(obj instanceof Failure)
                return ((Failure)obj).exception;
        }
        return null;
    }

    final void maybePropagateCancellationTo(Future related)
    {
        if((related != null) & isCancelled())
            related.cancel(wasInterrupted());
    }

    private void releaseWaiters()
    {
        Waiter head;
        do
            head = waiters;
        while(!ATOMIC_HELPER.casWaiters(this, head, Waiter.TOMBSTONE));
        for(Waiter currentWaiter = head; currentWaiter != null; currentWaiter = currentWaiter.next)
            currentWaiter.unpark();

    }

    private Listener clearListeners(Listener onto)
    {
        Listener head;
        do
            head = listeners;
        while(!ATOMIC_HELPER.casListeners(this, head, Listener.TOMBSTONE));
        Listener reversedList;
        Listener tmp;
        for(reversedList = onto; head != null; reversedList = tmp)
        {
            tmp = head;
            head = head.next;
            tmp.next = reversedList;
        }

        return reversedList;
    }

    public String toString()
    {
        StringBuilder builder = (new StringBuilder()).append(super.toString()).append("[status=");
        if(isCancelled())
            builder.append("CANCELLED");
        else
        if(isDone())
        {
            addDoneString(builder);
        } else
        {
            String pendingDescription;
            try
            {
                pendingDescription = pendingToString();
            }
            catch(RuntimeException e)
            {
                pendingDescription = (new StringBuilder()).append("Exception thrown from implementation: ").append(e.getClass()).toString();
            }
            if(pendingDescription != null && !pendingDescription.isEmpty())
                builder.append("PENDING, info=[").append(pendingDescription).append("]");
            else
            if(isDone())
                addDoneString(builder);
            else
                builder.append("PENDING");
        }
        return builder.append("]").toString();
    }

    protected String pendingToString()
    {
        Object localValue = value;
        if(localValue instanceof SetFuture)
            return (new StringBuilder()).append("setFuture=[").append(userObjectToString(((SetFuture)localValue).future)).append("]").toString();
        if(this instanceof ScheduledFuture)
            return (new StringBuilder()).append("remaining delay=[").append(((ScheduledFuture)this).getDelay(TimeUnit.MILLISECONDS)).append(" ms]").toString();
        else
            return null;
    }

    private void addDoneString(StringBuilder builder)
    {
        try
        {
            Object value = getUninterruptibly(this);
            builder.append("SUCCESS, result=[").append(userObjectToString(value)).append("]");
        }
        catch(ExecutionException e)
        {
            builder.append("FAILURE, cause=[").append(e.getCause()).append("]");
        }
        catch(CancellationException e)
        {
            builder.append("CANCELLED");
        }
        catch(RuntimeException e)
        {
            builder.append("UNKNOWN, cause=[").append(e.getClass()).append(" thrown from get()]");
        }
    }

    private String userObjectToString(Object o)
    {
        if(o == this)
            return "this future";
        else
            return String.valueOf(o);
    }

    private static void executeListener(Runnable runnable, Executor executor)
    {
        try
        {
            executor.execute(runnable);
        }
        catch(RuntimeException e)
        {
            log.log(Level.SEVERE, (new StringBuilder()).append("RuntimeException while executing runnable ").append(runnable).append(" with executor ").append(executor).toString(), e);
        }
    }

    private static CancellationException cancellationExceptionWithCause(String message, Throwable cause)
    {
        CancellationException exception = new CancellationException(message);
        exception.initCause(cause);
        return exception;
    }

    private static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger log;
    private static final long SPIN_THRESHOLD_NANOS = 1000L;
    private static final AtomicHelper ATOMIC_HELPER;
    private static final Object NULL = new Object();
    private volatile Object value;
    private volatile Listener listeners;
    private volatile Waiter waiters;

    static 
    {
        log = Logger.getLogger(com/google/common/util/concurrent/AbstractFuture.getName());
        Throwable thrownUnsafeFailure = null;
        Throwable thrownAtomicReferenceFieldUpdaterFailure = null;
        AtomicHelper helper;
        try
        {
            helper = new UnsafeAtomicHelper();
        }
        catch(Throwable unsafeFailure)
        {
            thrownUnsafeFailure = unsafeFailure;
            try
            {
                helper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(com/google/common/util/concurrent/AbstractFuture$Waiter, java/lang/Thread, "thread"), AtomicReferenceFieldUpdater.newUpdater(com/google/common/util/concurrent/AbstractFuture$Waiter, com/google/common/util/concurrent/AbstractFuture$Waiter, "next"), AtomicReferenceFieldUpdater.newUpdater(com/google/common/util/concurrent/AbstractFuture, com/google/common/util/concurrent/AbstractFuture$Waiter, "waiters"), AtomicReferenceFieldUpdater.newUpdater(com/google/common/util/concurrent/AbstractFuture, com/google/common/util/concurrent/AbstractFuture$Listener, "listeners"), AtomicReferenceFieldUpdater.newUpdater(com/google/common/util/concurrent/AbstractFuture, java/lang/Object, "value"));
            }
            catch(Throwable atomicReferenceFieldUpdaterFailure)
            {
                thrownAtomicReferenceFieldUpdaterFailure = atomicReferenceFieldUpdaterFailure;
                helper = new SynchronizedHelper();
            }
        }
        ATOMIC_HELPER = helper;
        Class ensureLoaded = java/util/concurrent/locks/LockSupport;
        if(thrownAtomicReferenceFieldUpdaterFailure != null)
        {
            log.log(Level.SEVERE, "UnsafeAtomicHelper is broken!", thrownUnsafeFailure);
            log.log(Level.SEVERE, "SafeAtomicHelper is broken!", thrownAtomicReferenceFieldUpdaterFailure);
        }
    }










}
