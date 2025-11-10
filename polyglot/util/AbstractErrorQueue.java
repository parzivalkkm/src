// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractErrorQueue.java

package polyglot.util;


// Referenced classes of package polyglot.util:
//            ErrorInfo, ErrorLimitError, ErrorQueue, Position

public abstract class AbstractErrorQueue
    implements ErrorQueue
{

    public AbstractErrorQueue(int limit, String name)
    {
        errorCount = 0;
        this.limit = limit;
        this.name = name;
        flushed = true;
    }

    public final void enqueue(int type, String message)
    {
        enqueue(type, message, null);
    }

    public final void enqueue(int type, String message, Position position)
    {
        enqueue(new ErrorInfo(type, message, position));
    }

    public final void enqueue(ErrorInfo e)
    {
        if(e.getErrorKind() != 0)
            errorCount++;
        flushed = false;
        displayError(e);
        if(errorCount >= limit)
        {
            tooManyErrors(e);
            flush();
            throw new ErrorLimitError();
        } else
        {
            return;
        }
    }

    protected abstract void displayError(ErrorInfo errorinfo);

    protected void tooManyErrors(ErrorInfo errorinfo)
    {
    }

    public void flush()
    {
        flushed = true;
    }

    public final boolean hasErrors()
    {
        return errorCount > 0;
    }

    public final int errorCount()
    {
        return errorCount;
    }

    protected boolean flushed;
    protected int errorCount;
    protected final int limit;
    protected final String name;
}
