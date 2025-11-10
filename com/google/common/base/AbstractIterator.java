// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIterator.java

package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Referenced classes of package com.google.common.base:
//            Preconditions

abstract class AbstractIterator
    implements Iterator
{
    private static final class State extends Enum
    {

        public static State[] values()
        {
            return (State[])$VALUES.clone();
        }

        public static State valueOf(String name)
        {
            return (State)Enum.valueOf(com/google/common/base/AbstractIterator$State, name);
        }

        public static final State READY;
        public static final State NOT_READY;
        public static final State DONE;
        public static final State FAILED;
        private static final State $VALUES[];

        static 
        {
            READY = new State("READY", 0);
            NOT_READY = new State("NOT_READY", 1);
            DONE = new State("DONE", 2);
            FAILED = new State("FAILED", 3);
            $VALUES = (new State[] {
                READY, NOT_READY, DONE, FAILED
            });
        }

        private State(String s, int i)
        {
            super(s, i);
        }
    }


    protected AbstractIterator()
    {
        state = State.NOT_READY;
    }

    protected abstract Object computeNext();

    protected final Object endOfData()
    {
        state = State.DONE;
        return null;
    }

    public final boolean hasNext()
    {
        Preconditions.checkState(state != State.FAILED);
        static class _cls1
        {

            static final int $SwitchMap$com$google$common$base$AbstractIterator$State[];

            static 
            {
                $SwitchMap$com$google$common$base$AbstractIterator$State = new int[State.values().length];
                try
                {
                    $SwitchMap$com$google$common$base$AbstractIterator$State[State.READY.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$common$base$AbstractIterator$State[State.DONE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.common.base.AbstractIterator.State[state.ordinal()])
        {
        case 1: // '\001'
            return true;

        case 2: // '\002'
            return false;
        }
        return tryToComputeNext();
    }

    private boolean tryToComputeNext()
    {
        state = State.FAILED;
        next = computeNext();
        if(state != State.DONE)
        {
            state = State.READY;
            return true;
        } else
        {
            return false;
        }
    }

    public final Object next()
    {
        if(!hasNext())
        {
            throw new NoSuchElementException();
        } else
        {
            state = State.NOT_READY;
            Object result = next;
            next = null;
            return result;
        }
    }

    public final void remove()
    {
        throw new UnsupportedOperationException();
    }

    private State state;
    private Object next;
}
