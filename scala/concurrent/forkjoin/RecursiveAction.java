// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecursiveAction.java

package scala.concurrent.forkjoin;


// Referenced classes of package scala.concurrent.forkjoin:
//            ForkJoinTask

public abstract class RecursiveAction extends ForkJoinTask
{

    public RecursiveAction()
    {
    }

    protected abstract void compute();

    public final Void getRawResult()
    {
        return null;
    }

    protected final void setRawResult(Void void1)
    {
    }

    protected final boolean exec()
    {
        compute();
        return true;
    }

    protected volatile void setRawResult(Object x0)
    {
        setRawResult((Void)x0);
    }

    public volatile Object getRawResult()
    {
        return getRawResult();
    }

    private static final long serialVersionUID = 0x489d6925990753ceL;
}
