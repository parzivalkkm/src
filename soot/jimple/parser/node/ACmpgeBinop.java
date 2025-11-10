// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpgeBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmpge, Node, Switch

public final class ACmpgeBinop extends PBinop
{

    public ACmpgeBinop()
    {
    }

    public ACmpgeBinop(TCmpge _cmpge_)
    {
        setCmpge(_cmpge_);
    }

    public Object clone()
    {
        return new ACmpgeBinop((TCmpge)cloneNode(_cmpge_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpgeBinop(this);
    }

    public TCmpge getCmpge()
    {
        return _cmpge_;
    }

    public void setCmpge(TCmpge node)
    {
        if(_cmpge_ != null)
            _cmpge_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmpge_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmpge_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmpge_ == child)
        {
            _cmpge_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmpge_ == oldChild)
        {
            setCmpge((TCmpge)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmpge _cmpge_;
}
