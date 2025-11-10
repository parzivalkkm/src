// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ANewExpression.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PExpression, PNewExpr, Node, Switch

public final class ANewExpression extends PExpression
{

    public ANewExpression()
    {
    }

    public ANewExpression(PNewExpr _newExpr_)
    {
        setNewExpr(_newExpr_);
    }

    public Object clone()
    {
        return new ANewExpression((PNewExpr)cloneNode(_newExpr_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseANewExpression(this);
    }

    public PNewExpr getNewExpr()
    {
        return _newExpr_;
    }

    public void setNewExpr(PNewExpr node)
    {
        if(_newExpr_ != null)
            _newExpr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _newExpr_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_newExpr_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_newExpr_ == child)
        {
            _newExpr_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_newExpr_ == oldChild)
        {
            setNewExpr((PNewExpr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PNewExpr _newExpr_;
}
