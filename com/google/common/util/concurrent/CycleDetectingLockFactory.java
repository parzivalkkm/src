// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CycleDetectingLockFactory.java

package com.google.common.util.concurrent;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CycleDetectingLockFactory
{
    private class CycleDetectingReentrantWriteLock extends java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock
    {

        public void lock()
        {
            aboutToAcquire(readWriteLock);
            super.lock();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            break MISSING_BLOCK_LABEL_35;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public void lockInterruptibly()
            throws InterruptedException
        {
            aboutToAcquire(readWriteLock);
            super.lockInterruptibly();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            break MISSING_BLOCK_LABEL_35;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public boolean tryLock()
        {
            aboutToAcquire(readWriteLock);
            boolean flag = super.tryLock();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            return flag;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public boolean tryLock(long timeout, TimeUnit unit)
            throws InterruptedException
        {
            aboutToAcquire(readWriteLock);
            boolean flag = super.tryLock(timeout, unit);
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            return flag;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public void unlock()
        {
            super.unlock();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            break MISSING_BLOCK_LABEL_24;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        final CycleDetectingReentrantReadWriteLock readWriteLock;
        final CycleDetectingLockFactory this$0;

        CycleDetectingReentrantWriteLock(CycleDetectingReentrantReadWriteLock readWriteLock)
        {
            this$0 = CycleDetectingLockFactory.this;
            super(readWriteLock);
            this.readWriteLock = readWriteLock;
        }
    }

    private class CycleDetectingReentrantReadLock extends java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock
    {

        public void lock()
        {
            aboutToAcquire(readWriteLock);
            super.lock();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            break MISSING_BLOCK_LABEL_35;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public void lockInterruptibly()
            throws InterruptedException
        {
            aboutToAcquire(readWriteLock);
            super.lockInterruptibly();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            break MISSING_BLOCK_LABEL_35;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public boolean tryLock()
        {
            aboutToAcquire(readWriteLock);
            boolean flag = super.tryLock();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            return flag;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public boolean tryLock(long timeout, TimeUnit unit)
            throws InterruptedException
        {
            aboutToAcquire(readWriteLock);
            boolean flag = super.tryLock(timeout, unit);
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            return flag;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        public void unlock()
        {
            super.unlock();
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            break MISSING_BLOCK_LABEL_24;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(readWriteLock);
            throw exception;
        }

        final CycleDetectingReentrantReadWriteLock readWriteLock;
        final CycleDetectingLockFactory this$0;

        CycleDetectingReentrantReadLock(CycleDetectingReentrantReadWriteLock readWriteLock)
        {
            this$0 = CycleDetectingLockFactory.this;
            super(readWriteLock);
            this.readWriteLock = readWriteLock;
        }
    }

    final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock
        implements CycleDetectingLock
    {

        public java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock readLock()
        {
            return readLock;
        }

        public java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock()
        {
            return writeLock;
        }

        public LockGraphNode getLockGraphNode()
        {
            return lockGraphNode;
        }

        public boolean isAcquiredByCurrentThread()
        {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }

        public volatile Lock writeLock()
        {
            return writeLock();
        }

        public volatile Lock readLock()
        {
            return readLock();
        }

        private final CycleDetectingReentrantReadLock readLock;
        private final CycleDetectingReentrantWriteLock writeLock;
        private final LockGraphNode lockGraphNode;
        final CycleDetectingLockFactory this$0;

        private CycleDetectingReentrantReadWriteLock(LockGraphNode lockGraphNode, boolean fair)
        {
            this.this$0 = CycleDetectingLockFactory.this;
            super(fair);
            readLock = new CycleDetectingReentrantReadLock(this);
            writeLock = new CycleDetectingReentrantWriteLock(this);
            this.lockGraphNode = (LockGraphNode)Preconditions.checkNotNull(lockGraphNode);
        }

    }

    final class CycleDetectingReentrantLock extends ReentrantLock
        implements CycleDetectingLock
    {

        public LockGraphNode getLockGraphNode()
        {
            return lockGraphNode;
        }

        public boolean isAcquiredByCurrentThread()
        {
            return isHeldByCurrentThread();
        }

        public void lock()
        {
            aboutToAcquire(this);
            super.lock();
            CycleDetectingLockFactory.lockStateChanged(this);
            break MISSING_BLOCK_LABEL_26;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(this);
            throw exception;
        }

        public void lockInterruptibly()
            throws InterruptedException
        {
            aboutToAcquire(this);
            super.lockInterruptibly();
            CycleDetectingLockFactory.lockStateChanged(this);
            break MISSING_BLOCK_LABEL_26;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(this);
            throw exception;
        }

        public boolean tryLock()
        {
            aboutToAcquire(this);
            boolean flag = super.tryLock();
            CycleDetectingLockFactory.lockStateChanged(this);
            return flag;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(this);
            throw exception;
        }

        public boolean tryLock(long timeout, TimeUnit unit)
            throws InterruptedException
        {
            aboutToAcquire(this);
            boolean flag = super.tryLock(timeout, unit);
            CycleDetectingLockFactory.lockStateChanged(this);
            return flag;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(this);
            throw exception;
        }

        public void unlock()
        {
            super.unlock();
            CycleDetectingLockFactory.lockStateChanged(this);
            break MISSING_BLOCK_LABEL_18;
            Exception exception;
            exception;
            CycleDetectingLockFactory.lockStateChanged(this);
            throw exception;
        }

        private final LockGraphNode lockGraphNode;
        final CycleDetectingLockFactory this$0;

        private CycleDetectingReentrantLock(LockGraphNode lockGraphNode, boolean fair)
        {
            this.this$0 = CycleDetectingLockFactory.this;
            super(fair);
            this.lockGraphNode = (LockGraphNode)Preconditions.checkNotNull(lockGraphNode);
        }

    }

    private static class LockGraphNode
    {

        String getLockName()
        {
            return lockName;
        }

        void checkAcquiredLocks(Policy policy, List acquiredLocks)
        {
            int i = 0;
            for(int size = acquiredLocks.size(); i < size; i++)
                checkAcquiredLock(policy, (LockGraphNode)acquiredLocks.get(i));

        }

        void checkAcquiredLock(Policy policy, LockGraphNode acquiredLock)
        {
            Preconditions.checkState(this != acquiredLock, "Attempted to acquire multiple locks with the same rank %s", acquiredLock.getLockName());
            if(allowedPriorLocks.containsKey(acquiredLock))
                return;
            PotentialDeadlockException previousDeadlockException = (PotentialDeadlockException)disallowedPriorLocks.get(acquiredLock);
            if(previousDeadlockException != null)
            {
                PotentialDeadlockException exception = new PotentialDeadlockException(acquiredLock, this, previousDeadlockException.getConflictingStackTrace());
                policy.handlePotentialDeadlock(exception);
                return;
            }
            Set seen = Sets.newIdentityHashSet();
            ExampleStackTrace path = acquiredLock.findPathTo(this, seen);
            if(path == null)
            {
                allowedPriorLocks.put(acquiredLock, new ExampleStackTrace(acquiredLock, this));
            } else
            {
                PotentialDeadlockException exception = new PotentialDeadlockException(acquiredLock, this, path);
                disallowedPriorLocks.put(acquiredLock, exception);
                policy.handlePotentialDeadlock(exception);
            }
        }

        private ExampleStackTrace findPathTo(LockGraphNode node, Set seen)
        {
            if(!seen.add(this))
                return null;
            ExampleStackTrace found = (ExampleStackTrace)allowedPriorLocks.get(node);
            if(found != null)
                return found;
            for(Iterator iterator = allowedPriorLocks.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                LockGraphNode preAcquiredLock = (LockGraphNode)entry.getKey();
                found = preAcquiredLock.findPathTo(node, seen);
                if(found != null)
                {
                    ExampleStackTrace path = new ExampleStackTrace(preAcquiredLock, this);
                    path.setStackTrace(((ExampleStackTrace)entry.getValue()).getStackTrace());
                    path.initCause(found);
                    return path;
                }
            }

            return null;
        }

        final Map allowedPriorLocks = (new MapMaker()).weakKeys().makeMap();
        final Map disallowedPriorLocks = (new MapMaker()).weakKeys().makeMap();
        final String lockName;

        LockGraphNode(String lockName)
        {
            this.lockName = (String)Preconditions.checkNotNull(lockName);
        }
    }

    private static interface CycleDetectingLock
    {

        public abstract LockGraphNode getLockGraphNode();

        public abstract boolean isAcquiredByCurrentThread();
    }

    public static final class PotentialDeadlockException extends ExampleStackTrace
    {

        public ExampleStackTrace getConflictingStackTrace()
        {
            return conflictingStackTrace;
        }

        public String getMessage()
        {
            StringBuilder message = new StringBuilder(super.getMessage());
            for(Throwable t = conflictingStackTrace; t != null; t = t.getCause())
                message.append(", ").append(t.getMessage());

            return message.toString();
        }

        private final ExampleStackTrace conflictingStackTrace;

        private PotentialDeadlockException(LockGraphNode node1, LockGraphNode node2, ExampleStackTrace conflictingStackTrace)
        {
            super(node1, node2);
            this.conflictingStackTrace = conflictingStackTrace;
            initCause(conflictingStackTrace);
        }

    }

    private static class ExampleStackTrace extends IllegalStateException
    {

        static final StackTraceElement EMPTY_STACK_TRACE[] = new StackTraceElement[0];
        static final ImmutableSet EXCLUDED_CLASS_NAMES = ImmutableSet.of(com/google/common/util/concurrent/CycleDetectingLockFactory.getName(), com/google/common/util/concurrent/CycleDetectingLockFactory$ExampleStackTrace.getName(), com/google/common/util/concurrent/CycleDetectingLockFactory$LockGraphNode.getName());


        ExampleStackTrace(LockGraphNode node1, LockGraphNode node2)
        {
            super((new StringBuilder()).append(node1.getLockName()).append(" -> ").append(node2.getLockName()).toString());
            StackTraceElement origStackTrace[] = getStackTrace();
            int i = 0;
            int n = origStackTrace.length;
            do
            {
                if(i >= n)
                    break;
                if(com/google/common/util/concurrent/CycleDetectingLockFactory$WithExplicitOrdering.getName().equals(origStackTrace[i].getClassName()))
                {
                    setStackTrace(EMPTY_STACK_TRACE);
                    break;
                }
                if(!EXCLUDED_CLASS_NAMES.contains(origStackTrace[i].getClassName()))
                {
                    setStackTrace((StackTraceElement[])Arrays.copyOfRange(origStackTrace, i, n));
                    break;
                }
                i++;
            } while(true);
        }
    }

    public static final class WithExplicitOrdering extends CycleDetectingLockFactory
    {

        public ReentrantLock newReentrantLock(Enum rank)
        {
            return newReentrantLock(rank, false);
        }

        public ReentrantLock newReentrantLock(Enum rank, boolean fair)
        {
            return ((ReentrantLock) (policy != Policies.DISABLED ? new CycleDetectingReentrantLock((LockGraphNode)lockGraphNodes.get(rank), fair) : new ReentrantLock(fair)));
        }

        public ReentrantReadWriteLock newReentrantReadWriteLock(Enum rank)
        {
            return newReentrantReadWriteLock(rank, false);
        }

        public ReentrantReadWriteLock newReentrantReadWriteLock(Enum rank, boolean fair)
        {
            return ((ReentrantReadWriteLock) (policy != Policies.DISABLED ? new CycleDetectingReentrantReadWriteLock((LockGraphNode)lockGraphNodes.get(rank), fair) : new ReentrantReadWriteLock(fair)));
        }

        private final Map lockGraphNodes;

        WithExplicitOrdering(Policy policy, Map lockGraphNodes)
        {
            super(policy, null);
            this.lockGraphNodes = lockGraphNodes;
        }
    }

    public static abstract class Policies extends Enum
        implements Policy
    {

        public static Policies[] values()
        {
            return (Policies[])$VALUES.clone();
        }

        public static Policies valueOf(String name)
        {
            return (Policies)Enum.valueOf(com/google/common/util/concurrent/CycleDetectingLockFactory$Policies, name);
        }

        public static final Policies THROW;
        public static final Policies WARN;
        public static final Policies DISABLED;
        private static final Policies $VALUES[];

        static 
        {
            THROW = new Policies("THROW", 0) {

                public void handlePotentialDeadlock(PotentialDeadlockException e)
                {
                    throw e;
                }

            }
;
            WARN = new Policies("WARN", 1) {

                public void handlePotentialDeadlock(PotentialDeadlockException e)
                {
                    CycleDetectingLockFactory.logger.log(Level.SEVERE, "Detected potential deadlock", e);
                }

            }
;
            DISABLED = new Policies("DISABLED", 2) {

                public void handlePotentialDeadlock(PotentialDeadlockException potentialdeadlockexception)
                {
                }

            }
;
            $VALUES = (new Policies[] {
                THROW, WARN, DISABLED
            });
        }

        private Policies(String s, int i)
        {
            super(s, i);
        }

    }

    public static interface Policy
    {

        public abstract void handlePotentialDeadlock(PotentialDeadlockException potentialdeadlockexception);
    }


    public static CycleDetectingLockFactory newInstance(Policy policy)
    {
        return new CycleDetectingLockFactory(policy);
    }

    public ReentrantLock newReentrantLock(String lockName)
    {
        return newReentrantLock(lockName, false);
    }

    public ReentrantLock newReentrantLock(String lockName, boolean fair)
    {
        return ((ReentrantLock) (policy != Policies.DISABLED ? new CycleDetectingReentrantLock(new LockGraphNode(lockName), fair) : new ReentrantLock(fair)));
    }

    public ReentrantReadWriteLock newReentrantReadWriteLock(String lockName)
    {
        return newReentrantReadWriteLock(lockName, false);
    }

    public ReentrantReadWriteLock newReentrantReadWriteLock(String lockName, boolean fair)
    {
        return ((ReentrantReadWriteLock) (policy != Policies.DISABLED ? new CycleDetectingReentrantReadWriteLock(new LockGraphNode(lockName), fair) : new ReentrantReadWriteLock(fair)));
    }

    public static WithExplicitOrdering newInstanceWithExplicitOrdering(Class enumClass, Policy policy)
    {
        Preconditions.checkNotNull(enumClass);
        Preconditions.checkNotNull(policy);
        Map lockGraphNodes = getOrCreateNodes(enumClass);
        return new WithExplicitOrdering(policy, lockGraphNodes);
    }

    private static Map getOrCreateNodes(Class clazz)
    {
        Map existing = (Map)lockGraphNodesPerType.get(clazz);
        if(existing != null)
        {
            return existing;
        } else
        {
            Map created = createNodes(clazz);
            existing = (Map)lockGraphNodesPerType.putIfAbsent(clazz, created);
            return (Map)MoreObjects.firstNonNull(existing, created);
        }
    }

    static Map createNodes(Class clazz)
    {
        EnumMap map = Maps.newEnumMap(clazz);
        Enum keys[] = (Enum[])clazz.getEnumConstants();
        int numKeys = keys.length;
        ArrayList nodes = Lists.newArrayListWithCapacity(numKeys);
        Enum aenum[] = keys;
        int j = aenum.length;
        for(int k = 0; k < j; k++)
        {
            Enum key = aenum[k];
            LockGraphNode node = new LockGraphNode(getLockName(key));
            nodes.add(node);
            map.put(key, node);
        }

        for(int i = 1; i < numKeys; i++)
            ((LockGraphNode)nodes.get(i)).checkAcquiredLocks(Policies.THROW, nodes.subList(0, i));

        for(int i = 0; i < numKeys - 1; i++)
            ((LockGraphNode)nodes.get(i)).checkAcquiredLocks(Policies.DISABLED, nodes.subList(i + 1, numKeys));

        return Collections.unmodifiableMap(map);
    }

    private static String getLockName(Enum rank)
    {
        return (new StringBuilder()).append(rank.getDeclaringClass().getSimpleName()).append(".").append(rank.name()).toString();
    }

    private CycleDetectingLockFactory(Policy policy)
    {
        this.policy = (Policy)Preconditions.checkNotNull(policy);
    }

    private void aboutToAcquire(CycleDetectingLock lock)
    {
        if(!lock.isAcquiredByCurrentThread())
        {
            ArrayList acquiredLockList = (ArrayList)acquiredLocks.get();
            LockGraphNode node = lock.getLockGraphNode();
            node.checkAcquiredLocks(policy, acquiredLockList);
            acquiredLockList.add(node);
        }
    }

    private static void lockStateChanged(CycleDetectingLock lock)
    {
        if(!lock.isAcquiredByCurrentThread())
        {
            ArrayList acquiredLockList = (ArrayList)acquiredLocks.get();
            LockGraphNode node = lock.getLockGraphNode();
            int i = acquiredLockList.size() - 1;
            do
            {
                if(i < 0)
                    break;
                if(acquiredLockList.get(i) == node)
                {
                    acquiredLockList.remove(i);
                    break;
                }
                i--;
            } while(true);
        }
    }


    private static final ConcurrentMap lockGraphNodesPerType = (new MapMaker()).weakKeys().makeMap();
    private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/CycleDetectingLockFactory.getName());
    final Policy policy;
    private static final ThreadLocal acquiredLocks = new ThreadLocal() {

        protected ArrayList initialValue()
        {
            return Lists.newArrayListWithCapacity(3);
        }

        protected volatile Object initialValue()
        {
            return initialValue();
        }

    }
;




}
