// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ABinopBoolExpr.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBoolExpr, PBinopExpr, Node, Switch

public final class ABinopBoolExpr extends PBoolExpr
{

    public ABinopBoolExpr()
    {
    }

    public ABinopBoolExpr(PBinopExpr _binopExpr_)
    {
        setBinopExpr(_binopExpr_);
    }

    public Object clone()
    {
        return new ABinopBoolExpr((PBinopExpr)cloneNode(_binopExpr_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseABinopBoolExpr(this);
    }

    public PBinopExpr getBinopExpr()
    {
        return _binopExpr_;
    }

    public void setBinopExpr(PBinopExpr node)
    {
        if(_binopExpr_ != null)
            _binopExpr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _binopExpr_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_binopExpr_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_binopExpr_ == child)
        {
            _binopExpr_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_binopExpr_ == oldChild)
        {
            setBinopExpr((PBinopExpr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PBinopExpr _binopExpr_;
}
