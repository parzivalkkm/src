// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyncVar.scala

package scala.concurrent;

import scala.*;

public class SyncVar
{

    private boolean isDefined()
    {
        return isDefined;
    }

    private void isDefined_$eq(boolean x$1)
    {
        isDefined = x$1;
    }

    private Option value()
    {
        return value;
    }

    private void value_$eq(Option x$1)
    {
        value = x$1;
    }

    public synchronized Object get()
    {
        do
        {
            if(isDefined())
                return value().get();
            wait();
        } while(true);
    }

    private long waitMeasuringElapsed(long timeout)
    {
        if(timeout > 0L) goto _L2; else goto _L1
_L1:
        0L;
          goto _L3
_L2:
        long elapsed;
        long start = System.currentTimeMillis();
        wait(timeout);
        elapsed = System.currentTimeMillis() - start;
        elapsed >= 0L ? elapsed : 0L;
_L3:
        return;
    }

    public synchronized Option get(long timeout)
    {
        long elapsed;
        for(long rest = timeout; !isDefined() && rest > 0L; rest -= elapsed)
            elapsed = waitMeasuringElapsed(rest);

        return value();
    }

    public synchronized Object take()
    {
        unsetVal();
        return get();
        Exception exception;
        exception;
        unsetVal();
        throw exception;
    }

    public synchronized Object take(long timeout)
    {
        unsetVal();
        return get(timeout).get();
        Exception exception;
        exception;
        unsetVal();
        throw exception;
    }

    /**
     * @deprecated Method set is deprecated
     */

    public void set(Object x)
    {
        setVal(x);
    }

    public synchronized void put(Object x)
    {
        for(; isDefined(); wait());
        setVal(x);
    }

    public synchronized boolean isSet()
    {
        return isDefined();
    }

    /**
     * @deprecated Method unset is deprecated
     */

    public synchronized void unset()
    {
        isDefined_$eq(false);
        value_$eq(None$.MODULE$);
        notifyAll();
    }

    private synchronized void setVal(Object x)
    {
        isDefined_$eq(true);
        value_$eq(new Some(x));
        notifyAll();
    }

    private synchronized void unsetVal()
    {
        isDefined_$eq(false);
        value_$eq(None$.MODULE$);
        notifyAll();
    }

    public SyncVar()
    {
        isDefined = false;
        value = None$.MODULE$;
    }

    private boolean isDefined;
    private Option value;
}
