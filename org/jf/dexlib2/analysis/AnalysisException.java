// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnalysisException.java

package org.jf.dexlib2.analysis;

import org.jf.util.ExceptionWithContext;

public class AnalysisException extends ExceptionWithContext
{

    public AnalysisException(Throwable cause)
    {
        super(cause);
    }

    public transient AnalysisException(Throwable cause, String message, Object formatArgs[])
    {
        super(cause, message, formatArgs);
    }

    public transient AnalysisException(String message, Object formatArgs[])
    {
        super(message, formatArgs);
    }

    public int codeAddress;
}
