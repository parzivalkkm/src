// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpeqBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmpeq, Node, Switch

public final class ACmpeqBinop extends PBinop
{

    public ACmpeqBinop()
    {
    }

    public ACmpeqBinop(TCmpeq _cmpeq_)
    {
        setCmpeq(_cmpeq_);
    }

    public Object clone()
    {
        return new ACmpeqBinop((TCmpeq)cloneNode(_cmpeq_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpeqBinop(this);
    }

    public TCmpeq getCmpeq()
    {
        return _cmpeq_;
    }

    public void setCmpeq(TCmpeq node)
    {
        if(_cmpeq_ != null)
            _cmpeq_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmpeq_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmpeq_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmpeq_ == child)
        {
            _cmpeq_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmpeq_ == oldChild)
        {
            setCmpeq((TCmpeq)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmpeq _cmpeq_;
}
