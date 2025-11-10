// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedTransferQueue.java

package scala.concurrent.forkjoin;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

// Referenced classes of package scala.concurrent.forkjoin:
//            TransferQueue, ThreadLocalRandom

public class LinkedTransferQueue extends AbstractQueue
    implements TransferQueue, Serializable
{
    final class Itr
        implements Iterator
    {

        private void advance(Node prev)
        {
            Node r;
            Node b;
            if((r = lastRet) != null && !r.isMatched())
                lastPred = r;
            else
            if((b = lastPred) == null || b.isMatched())
            {
                lastPred = null;
            } else
            {
                Node s;
                Node n;
                for(; (s = b.next) != null && s != b && s.isMatched() && (n = s.next) != null && n != s; b.casNext(s, n));
            }
            lastRet = prev;
            Node p = prev;
            do
            {
                Node s = p != null ? p.next : head;
                if(s == null)
                    break;
                if(s == p)
                {
                    p = null;
                    continue;
                }
                Object item = s.item;
                if(s.isData)
                {
                    if(item != null && item != s)
                    {
                        nextItem = LinkedTransferQueue.cast(item);
                        nextNode = s;
                        return;
                    }
                } else
                if(item == null)
                    break;
                if(p == null)
                {
                    p = s;
                    continue;
                }
                Node n;
                if((n = s.next) == null)
                    break;
                if(s == n)
                    p = null;
                else
                    p.casNext(s, n);
            } while(true);
            nextNode = null;
            nextItem = null;
        }

        public final boolean hasNext()
        {
            return nextNode != null;
        }

        public final Object next()
        {
            Node p = nextNode;
            if(p == null)
            {
                throw new NoSuchElementException();
            } else
            {
                Object e = nextItem;
                advance(p);
                return e;
            }
        }

        public final void remove()
        {
            Node lastRet = this.lastRet;
            if(lastRet == null)
                throw new IllegalStateException();
            this.lastRet = null;
            if(lastRet.tryMatchData())
                unsplice(lastPred, lastRet);
        }

        private Node nextNode;
        private Object nextItem;
        private Node lastRet;
        private Node lastPred;
        final LinkedTransferQueue this$0;

        Itr()
        {
            this$0 = LinkedTransferQueue.this;
            super();
            advance(null);
        }
    }

    static final class Node
    {

        final boolean casNext(Node cmp, Node val)
        {
            return UNSAFE.compareAndSwapObject(this, nextOffset, cmp, val);
        }

        final boolean casItem(Object cmp, Object val)
        {
            return UNSAFE.compareAndSwapObject(this, itemOffset, cmp, val);
        }

        final void forgetNext()
        {
            UNSAFE.putObject(this, nextOffset, this);
        }

        final void forgetContents()
        {
            UNSAFE.putObject(this, itemOffset, this);
            UNSAFE.putObject(this, waiterOffset, null);
        }

        final boolean isMatched()
        {
            Object x = item;
            return x == this || (x == null) == isData;
        }

        final boolean isUnmatchedRequest()
        {
            return !isData && item == null;
        }

        final boolean cannotPrecede(boolean haveData)
        {
            boolean d = isData;
            Object x;
            return d != haveData && (x = item) != this && (x != null) == d;
        }

        final boolean tryMatchData()
        {
            Object x = item;
            if(x != null && x != this && casItem(x, null))
            {
                LockSupport.unpark(waiter);
                return true;
            } else
            {
                return false;
            }
        }

        final boolean isData;
        volatile Object item;
        volatile Node next;
        volatile Thread waiter;
        private static final long serialVersionUID = 0xd1261c33b18e3356L;
        private static final Unsafe UNSAFE;
        private static final long itemOffset;
        private static final long nextOffset;
        private static final long waiterOffset;

        static 
        {
            try
            {
                UNSAFE = LinkedTransferQueue.getUnsafe();
                Class k = scala/concurrent/forkjoin/LinkedTransferQueue$Node;
                itemOffset = UNSAFE.objectFieldOffset(k.getDeclaredField("item"));
                nextOffset = UNSAFE.objectFieldOffset(k.getDeclaredField("next"));
                waiterOffset = UNSAFE.objectFieldOffset(k.getDeclaredField("waiter"));
            }
            catch(Exception e)
            {
                throw new Error(e);
            }
        }

        Node(Object item, boolean isData)
        {
            UNSAFE.putObject(this, itemOffset, item);
            this.isData = isData;
        }
    }


    private boolean casTail(Node cmp, Node val)
    {
        return UNSAFE.compareAndSwapObject(this, tailOffset, cmp, val);
    }

    private boolean casHead(Node cmp, Node val)
    {
        return UNSAFE.compareAndSwapObject(this, headOffset, cmp, val);
    }

    private boolean casSweepVotes(int cmp, int val)
    {
        return UNSAFE.compareAndSwapInt(this, sweepVotesOffset, cmp, val);
    }

    static Object cast(Object item)
    {
        return item;
    }

    private Object xfer(Object e, boolean haveData, int how, long nanos)
    {
        if(haveData && e == null)
            throw new NullPointerException();
        Node s = null;
        do
        {
            Node h = head;
            Node n;
            for(Node p = h; p != null; p = p == n ? (h = head) : n)
            {
                boolean isData = p.isData;
                Object item = p.item;
                if(item != p && (item != null) == isData)
                {
                    if(isData == haveData)
                        break;
                    if(p.casItem(item, e))
                    {
                        Node q = p;
                        do
                        {
                            if(q == h)
                                break;
                            Node n = q.next;
                            if(head != h || !casHead(h, n != null ? n : q))
                                continue;
                            h.forgetNext();
                            break;
                        } while((h = head) != null && (q = h.next) != null && q.isMatched());
                        LockSupport.unpark(p.waiter);
                        return cast(item);
                    }
                }
                n = p.next;
            }

            if(how == 0)
                break;
            if(s == null)
                s = new Node(e, haveData);
            Node pred = tryAppend(s, haveData);
            if(pred == null)
                continue;
            if(how != 1)
                return awaitMatch(s, pred, e, how == 3, nanos);
            break;
        } while(true);
        return e;
    }

    private Node tryAppend(Node s, boolean haveData)
    {
        Node t = tail;
        Node p = t;
        do
        {
            if(p == null && (p = head) == null)
            {
                if(casHead(null, s))
                    return s;
                continue;
            }
            if(p.cannotPrecede(haveData))
                return null;
            Node n;
            if((n = p.next) != null)
            {
                Node u;
                p = p == t || t == (u = tail) ? p == n ? null : n : (t = u);
                continue;
            }
            if(p.casNext(null, s))
                break;
            p = p.next;
        } while(true);
        if(p != t)
            while((tail != t || !casTail(t, s)) && (t = tail) != null && (s = t.next) != null && (s = s.next) != null && s != t) ;
        return p;
    }

    private Object awaitMatch(Node s, Node pred, Object e, boolean timed, long nanos)
    {
        long lastTime = timed ? System.nanoTime() : 0L;
        Thread w = Thread.currentThread();
        int spins = -1;
        ThreadLocalRandom randomYields = null;
        do
        {
            Object item = s.item;
            if(item != e)
            {
                s.forgetContents();
                return cast(item);
            }
            if((w.isInterrupted() || timed && nanos <= 0L) && s.casItem(e, s))
            {
                unsplice(pred, s);
                return e;
            }
            if(spins < 0)
            {
                if((spins = spinsFor(pred, s.isData)) > 0)
                    randomYields = ThreadLocalRandom.current();
            } else
            if(spins > 0)
            {
                spins--;
                if(randomYields.nextInt(64) == 0)
                    Thread.yield();
            } else
            if(s.waiter == null)
                s.waiter = w;
            else
            if(timed)
            {
                long now = System.nanoTime();
                if((nanos -= now - lastTime) > 0L)
                    LockSupport.parkNanos(this, nanos);
                lastTime = now;
            } else
            {
                LockSupport.park(this);
            }
        } while(true);
    }

    private static int spinsFor(Node pred, boolean haveData)
    {
        if(MP && pred != null)
        {
            if(pred.isData != haveData)
                return 192;
            if(pred.isMatched())
                return 128;
            if(pred.waiter == null)
                return 64;
        }
        return 0;
    }

    final Node succ(Node p)
    {
        Node next = p.next;
        return p != next ? next : head;
    }

    private Node firstOfMode(boolean isData)
    {
        for(Node p = head; p != null; p = succ(p))
            if(!p.isMatched())
                return p.isData != isData ? null : p;

        return null;
    }

    private Object firstDataItem()
    {
        for(Node p = head; p != null; p = succ(p))
        {
            Object item = p.item;
            if(p.isData)
            {
                if(item != null && item != p)
                    return cast(item);
                continue;
            }
            if(item == null)
                return null;
        }

        return null;
    }

    private int countOfMode(boolean data)
    {
        int count = 0;
        Node p = head;
        do
        {
            if(p == null)
                break;
            if(!p.isMatched())
            {
                if(p.isData != data)
                    return 0;
                if(++count == 0x7fffffff)
                    break;
            }
            Node n = p.next;
            if(n != p)
            {
                p = n;
            } else
            {
                count = 0;
                p = head;
            }
        } while(true);
        return count;
    }

    final void unsplice(Node pred, Node s)
    {
label0:
        {
            s.forgetContents();
            if(pred == null || pred == s || pred.next != s)
                break label0;
            Node n = s.next;
            if(n != null && (n == s || !pred.casNext(s, n) || !pred.isMatched()))
                break label0;
            do
            {
                Node h = head;
                if(h == pred || h == s || h == null)
                    return;
                if(!h.isMatched())
                    break;
                Node hn = h.next;
                if(hn == null)
                    return;
                if(hn != h && casHead(h, hn))
                    h.forgetNext();
            } while(true);
            if(pred.next == pred || s.next == s)
                break label0;
            int v;
label1:
            do
            {
                do
                {
                    v = sweepVotes;
                    if(v >= 32)
                        continue label1;
                } while(!casSweepVotes(v, v + 1));
                break label0;
            } while(!casSweepVotes(v, 0));
            sweep();
        }
    }

    private void sweep()
    {
        Node p = head;
        do
        {
            Node s;
            if(p == null || (s = p.next) == null)
                break;
            if(!s.isMatched())
            {
                p = s;
                continue;
            }
            Node n;
            if((n = s.next) == null)
                break;
            if(s == n)
                p = head;
            else
                p.casNext(s, n);
        } while(true);
    }

    private boolean findAndRemove(Object e)
    {
        if(e != null)
        {
            Node pred = null;
            Node p = head;
            do
            {
                if(p == null)
                    break;
                Object item = p.item;
                if(p.isData)
                {
                    if(item != null && item != p && e.equals(item) && p.tryMatchData())
                    {
                        unsplice(pred, p);
                        return true;
                    }
                } else
                if(item == null)
                    break;
                pred = p;
                if((p = p.next) == pred)
                {
                    pred = null;
                    p = head;
                }
            } while(true);
        }
        return false;
    }

    public LinkedTransferQueue()
    {
    }

    public LinkedTransferQueue(Collection c)
    {
        this();
        addAll(c);
    }

    public void put(Object e)
    {
        xfer(e, true, 1, 0L);
    }

    public boolean offer(Object e, long timeout, TimeUnit unit)
    {
        xfer(e, true, 1, 0L);
        return true;
    }

    public boolean offer(Object e)
    {
        xfer(e, true, 1, 0L);
        return true;
    }

    public boolean add(Object e)
    {
        xfer(e, true, 1, 0L);
        return true;
    }

    public boolean tryTransfer(Object e)
    {
        return xfer(e, true, 0, 0L) == null;
    }

    public void transfer(Object e)
        throws InterruptedException
    {
        if(xfer(e, true, 2, 0L) != null)
        {
            Thread.interrupted();
            throw new InterruptedException();
        } else
        {
            return;
        }
    }

    public boolean tryTransfer(Object e, long timeout, TimeUnit unit)
        throws InterruptedException
    {
        if(xfer(e, true, 3, unit.toNanos(timeout)) == null)
            return true;
        if(!Thread.interrupted())
            return false;
        else
            throw new InterruptedException();
    }

    public Object take()
        throws InterruptedException
    {
        Object e = xfer(null, false, 2, 0L);
        if(e != null)
        {
            return e;
        } else
        {
            Thread.interrupted();
            throw new InterruptedException();
        }
    }

    public Object poll(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        Object e = xfer(null, false, 3, unit.toNanos(timeout));
        if(e != null || !Thread.interrupted())
            return e;
        else
            throw new InterruptedException();
    }

    public Object poll()
    {
        return xfer(null, false, 0, 0L);
    }

    public int drainTo(Collection c)
    {
        if(c == null)
            throw new NullPointerException();
        if(c == this)
            throw new IllegalArgumentException();
        int n;
        Object e;
        for(n = 0; (e = poll()) != null; n++)
            c.add(e);

        return n;
    }

    public int drainTo(Collection c, int maxElements)
    {
        if(c == null)
            throw new NullPointerException();
        if(c == this)
            throw new IllegalArgumentException();
        int n;
        Object e;
        for(n = 0; n < maxElements && (e = poll()) != null; n++)
            c.add(e);

        return n;
    }

    public Iterator iterator()
    {
        return new Itr();
    }

    public Object peek()
    {
        return firstDataItem();
    }

    public boolean isEmpty()
    {
        for(Node p = head; p != null; p = succ(p))
            if(!p.isMatched())
                return !p.isData;

        return true;
    }

    public boolean hasWaitingConsumer()
    {
        return firstOfMode(false) != null;
    }

    public int size()
    {
        return countOfMode(true);
    }

    public int getWaitingConsumerCount()
    {
        return countOfMode(false);
    }

    public boolean remove(Object o)
    {
        return findAndRemove(o);
    }

    public boolean contains(Object o)
    {
        if(o == null)
            return false;
        for(Node p = head; p != null; p = succ(p))
        {
            Object item = p.item;
            if(p.isData)
            {
                if(item != null && item != p && o.equals(item))
                    return true;
                continue;
            }
            if(item == null)
                break;
        }

        return false;
    }

    public int remainingCapacity()
    {
        return 0x7fffffff;
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        s.defaultWriteObject();
        Object e;
        for(Iterator i$ = iterator(); i$.hasNext(); s.writeObject(e))
            e = i$.next();

        s.writeObject(null);
    }

    private void readObject(ObjectInputStream s)
        throws IOException, ClassNotFoundException
    {
        s.defaultReadObject();
        do
        {
            Object item = s.readObject();
            if(item != null)
                offer(item);
            else
                return;
        } while(true);
    }

    static Unsafe getUnsafe()
    {
        return scala.concurrent.util.Unsafe.instance;
    }

    private static final long serialVersionUID = 0xd345336e1f5c3e9aL;
    private static final boolean MP = Runtime.getRuntime().availableProcessors() > 1;
    private static final int FRONT_SPINS = 128;
    private static final int CHAINED_SPINS = 64;
    static final int SWEEP_THRESHOLD = 32;
    volatile transient Node head;
    private volatile transient Node tail;
    private volatile transient int sweepVotes;
    private static final int NOW = 0;
    private static final int ASYNC = 1;
    private static final int SYNC = 2;
    private static final int TIMED = 3;
    private static final Unsafe UNSAFE;
    private static final long headOffset;
    private static final long tailOffset;
    private static final long sweepVotesOffset;

    static 
    {
        try
        {
            UNSAFE = getUnsafe();
            Class k = scala/concurrent/forkjoin/LinkedTransferQueue;
            headOffset = UNSAFE.objectFieldOffset(k.getDeclaredField("head"));
            tailOffset = UNSAFE.objectFieldOffset(k.getDeclaredField("tail"));
            sweepVotesOffset = UNSAFE.objectFieldOffset(k.getDeclaredField("sweepVotes"));
        }
        catch(Exception e)
        {
            throw new Error(e);
        }
    }
}
