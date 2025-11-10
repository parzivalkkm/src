// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecursiveTask.java

package scala.concurrent.forkjoin;


// Referenced classes of package scala.concurrent.forkjoin:
//            ForkJoinTask

public abstract class RecursiveTask extends ForkJoinTask
{

    public RecursiveTask()
    {
    }

    protected abstract Object compute();

    public final Object getRawResult()
    {
        return result;
    }

    protected final void setRawResult(Object value)
    {
        result = value;
    }

    protected final boolean exec()
    {
        result = compute();
        return true;
    }

    private static final long serialVersionUID = 0x489d692599075496L;
    Object result;
}
