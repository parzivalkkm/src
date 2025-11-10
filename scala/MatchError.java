// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatchError.scala

package scala;

import scala.collection.mutable.StringBuilder;

public final class MatchError extends RuntimeException
{

    private String objString$lzycompute()
    {
        MatchError matcherror = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            objString = obj != null ? (new StringBuilder()).append(obj.toString()).append(" (of class ").append(obj.getClass().getName()).append(")").toString() : "null";
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return objString;
        matcherror;
        JVM INSTR monitorexit ;
        throw ;
    }

    private String objString()
    {
        return bitmap$0 ? objString : objString$lzycompute();
    }

    public String getMessage()
    {
        return objString();
    }

    public MatchError(Object obj)
    {
        this.obj = obj;
        super();
    }

    private final Object obj;
    private String objString;
    private volatile boolean bitmap$0;
}
