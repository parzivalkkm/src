// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AAndBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TAnd, Node, Switch

public final class AAndBinop extends PBinop
{

    public AAndBinop()
    {
    }

    public AAndBinop(TAnd _and_)
    {
        setAnd(_and_);
    }

    public Object clone()
    {
        return new AAndBinop((TAnd)cloneNode(_and_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAAndBinop(this);
    }

    public TAnd getAnd()
    {
        return _and_;
    }

    public void setAnd(TAnd node)
    {
        if(_and_ != null)
            _and_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _and_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_and_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_and_ == child)
        {
            _and_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_and_ == oldChild)
        {
            setAnd((TAnd)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TAnd _and_;
}
