// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AggregateFutureState.java

package com.google.common.util.concurrent;

import com.google.common.collect.Sets;
import com.google.j2objc.annotations.ReflectionSupport;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

abstract class AggregateFutureState
{
    private static final class SynchronizedAtomicHelper extends AtomicHelper
    {

        void compareAndSetSeenExceptions(AggregateFutureState state, Set expect, Set update)
        {
            synchronized(state)
            {
                if(state.seenExceptions == expect)
                    state.seenExceptions = update;
            }
        }

        int decrementAndGetRemainingCount(AggregateFutureState state)
        {
            AggregateFutureState aggregatefuturestate = state;
            JVM INSTR monitorenter ;
            state.remaining--;
            return state.remaining;
            Exception exception;
            exception;
            throw exception;
        }

        private SynchronizedAtomicHelper()
        {
        }

    }

    private static final class SafeAtomicHelper extends AtomicHelper
    {

        void compareAndSetSeenExceptions(AggregateFutureState state, Set expect, Set update)
        {
            seenExceptionsUpdater.compareAndSet(state, expect, update);
        }

        int decrementAndGetRemainingCount(AggregateFutureState state)
        {
            return remainingCountUpdater.decrementAndGet(state);
        }

        final AtomicReferenceFieldUpdater seenExceptionsUpdater;
        final AtomicIntegerFieldUpdater remainingCountUpdater;

        SafeAtomicHelper(AtomicReferenceFieldUpdater seenExceptionsUpdater, AtomicIntegerFieldUpdater remainingCountUpdater)
        {
            this.seenExceptionsUpdater = seenExceptionsUpdater;
            this.remainingCountUpdater = remainingCountUpdater;
        }
    }

    private static abstract class AtomicHelper
    {

        abstract void compareAndSetSeenExceptions(AggregateFutureState aggregatefuturestate, Set set, Set set1);

        abstract int decrementAndGetRemainingCount(AggregateFutureState aggregatefuturestate);

        private AtomicHelper()
        {
        }

    }


    AggregateFutureState(int remainingFutures)
    {
        seenExceptions = null;
        remaining = remainingFutures;
    }

    final Set getOrInitSeenExceptions()
    {
        Set seenExceptionsLocal = seenExceptions;
        if(seenExceptionsLocal == null)
        {
            seenExceptionsLocal = Sets.newConcurrentHashSet();
            addInitialException(seenExceptionsLocal);
            ATOMIC_HELPER.compareAndSetSeenExceptions(this, null, seenExceptionsLocal);
            seenExceptionsLocal = seenExceptions;
        }
        return seenExceptionsLocal;
    }

    abstract void addInitialException(Set set);

    final int decrementRemainingAndGet()
    {
        return ATOMIC_HELPER.decrementAndGetRemainingCount(this);
    }

    private volatile Set seenExceptions;
    private volatile int remaining;
    private static final AtomicHelper ATOMIC_HELPER;
    private static final Logger log;

    static 
    {
        log = Logger.getLogger(com/google/common/util/concurrent/AggregateFutureState.getName());
        Throwable thrownReflectionFailure = null;
        AtomicHelper helper;
        try
        {
            helper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(com/google/common/util/concurrent/AggregateFutureState, java/util/Set, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(com/google/common/util/concurrent/AggregateFutureState, "remaining"));
        }
        catch(Throwable reflectionFailure)
        {
            thrownReflectionFailure = reflectionFailure;
            helper = new SynchronizedAtomicHelper();
        }
        ATOMIC_HELPER = helper;
        if(thrownReflectionFailure != null)
            log.log(Level.SEVERE, "SafeAtomicHelper is broken!", thrownReflectionFailure);
    }




}
