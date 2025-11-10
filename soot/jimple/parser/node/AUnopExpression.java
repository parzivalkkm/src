// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AUnopExpression.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PExpression, PUnopExpr, Node, Switch

public final class AUnopExpression extends PExpression
{

    public AUnopExpression()
    {
    }

    public AUnopExpression(PUnopExpr _unopExpr_)
    {
        setUnopExpr(_unopExpr_);
    }

    public Object clone()
    {
        return new AUnopExpression((PUnopExpr)cloneNode(_unopExpr_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAUnopExpression(this);
    }

    public PUnopExpr getUnopExpr()
    {
        return _unopExpr_;
    }

    public void setUnopExpr(PUnopExpr node)
    {
        if(_unopExpr_ != null)
            _unopExpr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _unopExpr_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_unopExpr_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_unopExpr_ == child)
        {
            _unopExpr_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_unopExpr_ == oldChild)
        {
            setUnopExpr((PUnopExpr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PUnopExpr _unopExpr_;
}
