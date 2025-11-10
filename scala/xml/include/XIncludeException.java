// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XIncludeException.scala

package scala.xml.include;


public class XIncludeException extends Exception
{

    private Throwable rootCause()
    {
        return rootCause;
    }

    private void rootCause_$eq(Throwable x$1)
    {
        rootCause = x$1;
    }

    public void setRootCause(Throwable nestedException)
    {
        rootCause_$eq(nestedException);
    }

    public Throwable getRootCause()
    {
        return rootCause();
    }

    public XIncludeException(String message)
    {
        super(message);
        rootCause = null;
    }

    public XIncludeException()
    {
        this(null);
    }

    private Throwable rootCause;
}
