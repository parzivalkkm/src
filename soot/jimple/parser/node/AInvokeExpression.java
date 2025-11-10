// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AInvokeExpression.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PExpression, PInvokeExpr, Node, Switch

public final class AInvokeExpression extends PExpression
{

    public AInvokeExpression()
    {
    }

    public AInvokeExpression(PInvokeExpr _invokeExpr_)
    {
        setInvokeExpr(_invokeExpr_);
    }

    public Object clone()
    {
        return new AInvokeExpression((PInvokeExpr)cloneNode(_invokeExpr_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAInvokeExpression(this);
    }

    public PInvokeExpr getInvokeExpr()
    {
        return _invokeExpr_;
    }

    public void setInvokeExpr(PInvokeExpr node)
    {
        if(_invokeExpr_ != null)
            _invokeExpr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _invokeExpr_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_invokeExpr_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_invokeExpr_ == child)
        {
            _invokeExpr_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_invokeExpr_ == oldChild)
        {
            setInvokeExpr((PInvokeExpr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PInvokeExpr _invokeExpr_;
}
