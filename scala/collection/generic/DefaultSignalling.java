// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;


// Referenced classes of package scala.collection.generic:
//            VolatileAbort

public class DefaultSignalling
    implements VolatileAbort
{

    public boolean scala$collection$generic$VolatileAbort$$abortflag()
    {
        return scala$collection$generic$VolatileAbort$$abortflag;
    }

    public void scala$collection$generic$VolatileAbort$$abortflag_$eq(boolean x$1)
    {
        scala$collection$generic$VolatileAbort$$abortflag = x$1;
    }

    public boolean isAborted()
    {
        return VolatileAbort.class.isAborted(this);
    }

    public void abort()
    {
        VolatileAbort.class.abort(this);
    }

    public int indexFlag()
    {
        return -1;
    }

    public void setIndexFlag(int i)
    {
    }

    public void setIndexFlagIfGreater(int i)
    {
    }

    public void setIndexFlagIfLesser(int i)
    {
    }

    public int tag()
    {
        return -1;
    }

    public DefaultSignalling()
    {
        VolatileAbort.class.$init$(this);
    }

    private volatile boolean scala$collection$generic$VolatileAbort$$abortflag;
}
