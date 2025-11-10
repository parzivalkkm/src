// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidFlowSpecificationException.java

package soot.jimple.infoflow.methodSummary.data.sourceSink;


// Referenced classes of package soot.jimple.infoflow.methodSummary.data.sourceSink:
//            AbstractFlowSinkSource

public class InvalidFlowSpecificationException extends RuntimeException
{

    public InvalidFlowSpecificationException(String message, AbstractFlowSinkSource sinkSource)
    {
        super(message);
        this.sinkSource = sinkSource;
    }

    public AbstractFlowSinkSource getSinkSource()
    {
        return sinkSource;
    }

    private static final long serialVersionUID = 0xa51fd05b345e5730L;
    private final AbstractFlowSinkSource sinkSource;
}
