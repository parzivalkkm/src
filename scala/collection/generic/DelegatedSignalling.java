// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;


// Referenced classes of package scala.collection.generic:
//            Signalling

public interface DelegatedSignalling
    extends Signalling
{

    public abstract Signalling signalDelegate();

    public abstract void signalDelegate_$eq(Signalling signalling);

    public abstract boolean isAborted();

    public abstract void abort();

    public abstract int indexFlag();

    public abstract void setIndexFlag(int i);

    public abstract void setIndexFlagIfGreater(int i);

    public abstract void setIndexFlagIfLesser(int i);

    public abstract int tag();
}
