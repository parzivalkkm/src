// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;


// Referenced classes of package scala.collection.generic:
//            Signalling

public interface VolatileAbort
    extends Signalling
{

    public abstract boolean scala$collection$generic$VolatileAbort$$abortflag();

    public abstract void scala$collection$generic$VolatileAbort$$abortflag_$eq(boolean flag);

    public abstract boolean isAborted();

    public abstract void abort();
}
