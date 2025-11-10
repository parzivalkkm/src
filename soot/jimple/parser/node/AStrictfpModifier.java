// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AStrictfpModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TStrictfp, Node, Switch

public final class AStrictfpModifier extends PModifier
{

    public AStrictfpModifier()
    {
    }

    public AStrictfpModifier(TStrictfp _strictfp_)
    {
        setStrictfp(_strictfp_);
    }

    public Object clone()
    {
        return new AStrictfpModifier((TStrictfp)cloneNode(_strictfp_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAStrictfpModifier(this);
    }

    public TStrictfp getStrictfp()
    {
        return _strictfp_;
    }

    public void setStrictfp(TStrictfp node)
    {
        if(_strictfp_ != null)
            _strictfp_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _strictfp_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_strictfp_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_strictfp_ == child)
        {
            _strictfp_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_strictfp_ == oldChild)
        {
            setStrictfp((TStrictfp)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TStrictfp _strictfp_;
}
