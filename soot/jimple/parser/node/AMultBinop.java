// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AMultBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TMult, Node, Switch

public final class AMultBinop extends PBinop
{

    public AMultBinop()
    {
    }

    public AMultBinop(TMult _mult_)
    {
        setMult(_mult_);
    }

    public Object clone()
    {
        return new AMultBinop((TMult)cloneNode(_mult_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAMultBinop(this);
    }

    public TMult getMult()
    {
        return _mult_;
    }

    public void setMult(TMult node)
    {
        if(_mult_ != null)
            _mult_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _mult_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_mult_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_mult_ == child)
        {
            _mult_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_mult_ == oldChild)
        {
            setMult((TMult)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TMult _mult_;
}
