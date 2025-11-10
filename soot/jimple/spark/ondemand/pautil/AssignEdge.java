// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssignEdge.java

package soot.jimple.spark.ondemand.pautil;

import soot.jimple.spark.pag.VarNode;

public final class AssignEdge
{

    public AssignEdge(VarNode from, VarNode to)
    {
        callSite = null;
        src = from;
        dst = to;
    }

    public boolean isParamEdge()
    {
        return (scratch & 1) != 0;
    }

    public void setParamEdge()
    {
        scratch |= 1;
    }

    public boolean isReturnEdge()
    {
        return (scratch & 2) != 0;
    }

    public void setReturnEdge()
    {
        scratch |= 2;
    }

    public boolean isCallEdge()
    {
        return (scratch & 3) != 0;
    }

    public void clearCallEdge()
    {
        scratch = 0;
    }

    public Integer getCallSite()
    {
        if(!$assertionsDisabled && callSite == null)
            throw new AssertionError((new StringBuilder()).append(this).append(" is not a call edge!").toString());
        else
            return callSite;
    }

    public void setCallSite(Integer i)
    {
        callSite = i;
    }

    public String toString()
    {
        String ret = (new StringBuilder()).append(src).append(" -> ").append(dst).toString();
        if(isReturnEdge())
            ret = (new StringBuilder()).append(ret).append("(* return").append(callSite).append(" *)").toString();
        else
        if(isParamEdge())
            ret = (new StringBuilder()).append(ret).append("(* param").append(callSite).append(" *)").toString();
        return ret;
    }

    public VarNode getSrc()
    {
        return src;
    }

    public VarNode getDst()
    {
        return dst;
    }

    private static final int PARAM_MASK = 1;
    private static final int RETURN_MASK = 2;
    private static final int CALL_MASK = 3;
    private Integer callSite;
    private final VarNode src;
    private int scratch;
    private final VarNode dst;
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/pautil/AssignEdge.desiredAssertionStatus();

}
