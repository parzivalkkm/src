// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionWithContext.java

package org.jf.util;

import java.io.PrintStream;
import java.io.PrintWriter;

public class ExceptionWithContext extends RuntimeException
{

    public static transient ExceptionWithContext withContext(Throwable ex, String str, Object formatArgs[])
    {
        ExceptionWithContext ewc;
        if(ex instanceof ExceptionWithContext)
            ewc = (ExceptionWithContext)ex;
        else
            ewc = new ExceptionWithContext(ex);
        ewc.addContext(String.format(str, formatArgs));
        return ewc;
    }

    public transient ExceptionWithContext(String message, Object formatArgs[])
    {
        this(null, message, formatArgs);
    }

    public ExceptionWithContext(Throwable cause)
    {
        this(cause, null, new Object[0]);
    }

    public transient ExceptionWithContext(Throwable cause, String message, Object formatArgs[])
    {
        super(message == null ? cause == null ? null : cause.getMessage() : formatMessage(message, formatArgs), cause);
        if(cause instanceof ExceptionWithContext)
        {
            String ctx = ((ExceptionWithContext)cause).context.toString();
            context = new StringBuffer(ctx.length() + 200);
            context.append(ctx);
        } else
        {
            context = new StringBuffer(200);
        }
    }

    private static transient String formatMessage(String message, Object formatArgs[])
    {
        if(message == null)
            return null;
        else
            return String.format(message, formatArgs);
    }

    public void printStackTrace(PrintStream out)
    {
        super.printStackTrace(out);
        out.println(context);
    }

    public void printStackTrace(PrintWriter out)
    {
        super.printStackTrace(out);
        out.println(context);
    }

    public void addContext(String str)
    {
        if(str == null)
            throw new NullPointerException("str == null");
        context.append(str);
        if(!str.endsWith("\n"))
            context.append('\n');
    }

    public String getContext()
    {
        return context.toString();
    }

    public void printContext(PrintStream out)
    {
        out.println(getMessage());
        out.print(context);
    }

    public void printContext(PrintWriter out)
    {
        out.println(getMessage());
        out.print(context);
    }

    private StringBuffer context;
}
