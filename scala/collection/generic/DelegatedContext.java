// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;


// Referenced classes of package scala.collection.generic:
//            DelegatedSignalling, Signalling

public class DelegatedContext
    implements DelegatedSignalling
{

    public boolean isAborted()
    {
        return DelegatedSignalling.class.isAborted(this);
    }

    public void abort()
    {
        DelegatedSignalling.class.abort(this);
    }

    public int indexFlag()
    {
        return DelegatedSignalling.class.indexFlag(this);
    }

    public void setIndexFlag(int f)
    {
        DelegatedSignalling.class.setIndexFlag(this, f);
    }

    public void setIndexFlagIfGreater(int f)
    {
        DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
    }

    public void setIndexFlagIfLesser(int f)
    {
        DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
    }

    public int tag()
    {
        return DelegatedSignalling.class.tag(this);
    }

    public Signalling signalDelegate()
    {
        return signalDelegate;
    }

    public void signalDelegate_$eq(Signalling x$1)
    {
        signalDelegate = x$1;
    }

    public DelegatedContext(Signalling signalDelegate)
    {
        this.signalDelegate = signalDelegate;
        super();
        DelegatedSignalling.class.$init$(this);
    }

    private Signalling signalDelegate;
}
