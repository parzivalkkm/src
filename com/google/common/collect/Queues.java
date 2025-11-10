// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Queues.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package com.google.common.collect:
//            Collections2, Iterables, Synchronized

public final class Queues
{

    private Queues()
    {
    }

    public static ArrayBlockingQueue newArrayBlockingQueue(int capacity)
    {
        return new ArrayBlockingQueue(capacity);
    }

    public static ArrayDeque newArrayDeque()
    {
        return new ArrayDeque();
    }

    public static ArrayDeque newArrayDeque(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new ArrayDeque(Collections2.cast(elements));
        } else
        {
            ArrayDeque deque = new ArrayDeque();
            Iterables.addAll(deque, elements);
            return deque;
        }
    }

    public static ConcurrentLinkedQueue newConcurrentLinkedQueue()
    {
        return new ConcurrentLinkedQueue();
    }

    public static ConcurrentLinkedQueue newConcurrentLinkedQueue(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new ConcurrentLinkedQueue(Collections2.cast(elements));
        } else
        {
            ConcurrentLinkedQueue queue = new ConcurrentLinkedQueue();
            Iterables.addAll(queue, elements);
            return queue;
        }
    }

    public static LinkedBlockingDeque newLinkedBlockingDeque()
    {
        return new LinkedBlockingDeque();
    }

    public static LinkedBlockingDeque newLinkedBlockingDeque(int capacity)
    {
        return new LinkedBlockingDeque(capacity);
    }

    public static LinkedBlockingDeque newLinkedBlockingDeque(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new LinkedBlockingDeque(Collections2.cast(elements));
        } else
        {
            LinkedBlockingDeque deque = new LinkedBlockingDeque();
            Iterables.addAll(deque, elements);
            return deque;
        }
    }

    public static LinkedBlockingQueue newLinkedBlockingQueue()
    {
        return new LinkedBlockingQueue();
    }

    public static LinkedBlockingQueue newLinkedBlockingQueue(int capacity)
    {
        return new LinkedBlockingQueue(capacity);
    }

    public static LinkedBlockingQueue newLinkedBlockingQueue(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new LinkedBlockingQueue(Collections2.cast(elements));
        } else
        {
            LinkedBlockingQueue queue = new LinkedBlockingQueue();
            Iterables.addAll(queue, elements);
            return queue;
        }
    }

    public static PriorityBlockingQueue newPriorityBlockingQueue()
    {
        return new PriorityBlockingQueue();
    }

    public static PriorityBlockingQueue newPriorityBlockingQueue(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new PriorityBlockingQueue(Collections2.cast(elements));
        } else
        {
            PriorityBlockingQueue queue = new PriorityBlockingQueue();
            Iterables.addAll(queue, elements);
            return queue;
        }
    }

    public static PriorityQueue newPriorityQueue()
    {
        return new PriorityQueue();
    }

    public static PriorityQueue newPriorityQueue(Iterable elements)
    {
        if(elements instanceof Collection)
        {
            return new PriorityQueue(Collections2.cast(elements));
        } else
        {
            PriorityQueue queue = new PriorityQueue();
            Iterables.addAll(queue, elements);
            return queue;
        }
    }

    public static SynchronousQueue newSynchronousQueue()
    {
        return new SynchronousQueue();
    }

    public static int drain(BlockingQueue q, Collection buffer, int numElements, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        Preconditions.checkNotNull(buffer);
        long deadline = System.nanoTime() + unit.toNanos(timeout);
        int added = 0;
        do
        {
            if(added >= numElements)
                break;
            added += q.drainTo(buffer, numElements - added);
            if(added >= numElements)
                continue;
            Object e = q.poll(deadline - System.nanoTime(), TimeUnit.NANOSECONDS);
            if(e == null)
                break;
            buffer.add(e);
            added++;
        } while(true);
        return added;
    }

    public static int drainUninterruptibly(BlockingQueue q, Collection buffer, int numElements, long timeout, TimeUnit unit)
    {
        long deadline;
        int added;
        boolean interrupted;
        Preconditions.checkNotNull(buffer);
        deadline = System.nanoTime() + unit.toNanos(timeout);
        added = 0;
        interrupted = false;
        do
        {
            if(added >= numElements)
                break;
            added += q.drainTo(buffer, numElements - added);
            if(added >= numElements)
                continue;
            Object e;
            do
                try
                {
                    e = q.poll(deadline - System.nanoTime(), TimeUnit.NANOSECONDS);
                    break;
                }
                catch(InterruptedException ex)
                {
                    interrupted = true;
                }
            while(true);
            if(e == null)
                break;
            buffer.add(e);
            added++;
        } while(true);
        if(interrupted)
            Thread.currentThread().interrupt();
        break MISSING_BLOCK_LABEL_132;
        Exception exception;
        exception;
        if(interrupted)
            Thread.currentThread().interrupt();
        throw exception;
        return added;
    }

    public static Queue synchronizedQueue(Queue queue)
    {
        return Synchronized.queue(queue, null);
    }

    public static Deque synchronizedDeque(Deque deque)
    {
        return Synchronized.deque(deque, null);
    }
}
