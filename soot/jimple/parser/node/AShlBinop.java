// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AShlBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TShl, Node, Switch

public final class AShlBinop extends PBinop
{

    public AShlBinop()
    {
    }

    public AShlBinop(TShl _shl_)
    {
        setShl(_shl_);
    }

    public Object clone()
    {
        return new AShlBinop((TShl)cloneNode(_shl_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAShlBinop(this);
    }

    public TShl getShl()
    {
        return _shl_;
    }

    public void setShl(TShl node)
    {
        if(_shl_ != null)
            _shl_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _shl_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_shl_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_shl_ == child)
        {
            _shl_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_shl_ == oldChild)
        {
            setShl((TShl)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TShl _shl_;
}
