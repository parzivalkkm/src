// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AOrBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TOr, Node, Switch

public final class AOrBinop extends PBinop
{

    public AOrBinop()
    {
    }

    public AOrBinop(TOr _or_)
    {
        setOr(_or_);
    }

    public Object clone()
    {
        return new AOrBinop((TOr)cloneNode(_or_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAOrBinop(this);
    }

    public TOr getOr()
    {
        return _or_;
    }

    public void setOr(TOr node)
    {
        if(_or_ != null)
            _or_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _or_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_or_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_or_ == child)
        {
            _or_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_or_ == oldChild)
        {
            setOr((TOr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TOr _or_;
}
