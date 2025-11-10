// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorQueue.java

package polyglot.util;


// Referenced classes of package polyglot.util:
//            Position, ErrorInfo

public interface ErrorQueue
{

    public abstract void enqueue(int i, String s);

    public abstract void enqueue(int i, String s, Position position);

    public abstract void enqueue(ErrorInfo errorinfo);

    public abstract void flush();

    public abstract boolean hasErrors();

    public abstract int errorCount();
}
