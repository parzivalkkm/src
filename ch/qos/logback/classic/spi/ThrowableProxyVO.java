// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowableProxyVO.java

package ch.qos.logback.classic.spi;

import java.io.Serializable;
import java.util.Arrays;

// Referenced classes of package ch.qos.logback.classic.spi:
//            IThrowableProxy, StackTraceElementProxy

public class ThrowableProxyVO
    implements IThrowableProxy, Serializable
{

    public ThrowableProxyVO()
    {
    }

    public String getMessage()
    {
        return message;
    }

    public String getClassName()
    {
        return className;
    }

    public int getCommonFrames()
    {
        return commonFramesCount;
    }

    public IThrowableProxy getCause()
    {
        return cause;
    }

    public StackTraceElementProxy[] getStackTraceElementProxyArray()
    {
        return stackTraceElementProxyArray;
    }

    public IThrowableProxy[] getSuppressed()
    {
        return suppressed;
    }

    public boolean isCyclic()
    {
        return cyclic;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (className != null ? className.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        ThrowableProxyVO other = (ThrowableProxyVO)obj;
        if(className == null)
        {
            if(other.className != null)
                return false;
        } else
        if(!className.equals(other.className))
            return false;
        if(!Arrays.equals(stackTraceElementProxyArray, other.stackTraceElementProxyArray))
            return false;
        if(!Arrays.equals(suppressed, other.suppressed))
            return false;
        if(cause == null)
        {
            if(other.cause != null)
                return false;
        } else
        if(!cause.equals(other.cause))
            return false;
        return true;
    }

    public static ThrowableProxyVO build(IThrowableProxy throwableProxy)
    {
        if(throwableProxy == null)
            return null;
        ThrowableProxyVO tpvo = new ThrowableProxyVO();
        tpvo.className = throwableProxy.getClassName();
        tpvo.message = throwableProxy.getMessage();
        tpvo.commonFramesCount = throwableProxy.getCommonFrames();
        tpvo.stackTraceElementProxyArray = throwableProxy.getStackTraceElementProxyArray();
        tpvo.cyclic = throwableProxy.isCyclic();
        IThrowableProxy cause = throwableProxy.getCause();
        if(cause != null)
            tpvo.cause = build(cause);
        IThrowableProxy suppressed[] = throwableProxy.getSuppressed();
        if(suppressed != null)
        {
            tpvo.suppressed = new IThrowableProxy[suppressed.length];
            for(int i = 0; i < suppressed.length; i++)
                tpvo.suppressed[i] = build(suppressed[i]);

        }
        return tpvo;
    }

    private static final long serialVersionUID = 0xf54432135b2763ddL;
    private String className;
    private String message;
    private int commonFramesCount;
    private StackTraceElementProxy stackTraceElementProxyArray[];
    private IThrowableProxy cause;
    private IThrowableProxy suppressed[];
    private boolean cyclic;
}
