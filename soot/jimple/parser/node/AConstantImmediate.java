// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AConstantImmediate.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PImmediate, PConstant, Node, Switch

public final class AConstantImmediate extends PImmediate
{

    public AConstantImmediate()
    {
    }

    public AConstantImmediate(PConstant _constant_)
    {
        setConstant(_constant_);
    }

    public Object clone()
    {
        return new AConstantImmediate((PConstant)cloneNode(_constant_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAConstantImmediate(this);
    }

    public PConstant getConstant()
    {
        return _constant_;
    }

    public void setConstant(PConstant node)
    {
        if(_constant_ != null)
            _constant_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _constant_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_constant_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_constant_ == child)
        {
            _constant_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_constant_ == oldChild)
        {
            setConstant((PConstant)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PConstant _constant_;
}
