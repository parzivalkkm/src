// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;

import java.util.concurrent.atomic.AtomicInteger;

// Referenced classes of package scala.collection.generic:
//            Signalling

public interface AtomicIndexFlag
    extends Signalling
{

    public abstract void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger atomicinteger);

    public abstract AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag();

    public abstract int indexFlag();

    public abstract void setIndexFlag(int i);

    public abstract void setIndexFlagIfGreater(int i);

    public abstract void setIndexFlagIfLesser(int i);
}
