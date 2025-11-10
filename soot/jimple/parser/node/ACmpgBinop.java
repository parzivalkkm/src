// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpgBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmpg, Node, Switch

public final class ACmpgBinop extends PBinop
{

    public ACmpgBinop()
    {
    }

    public ACmpgBinop(TCmpg _cmpg_)
    {
        setCmpg(_cmpg_);
    }

    public Object clone()
    {
        return new ACmpgBinop((TCmpg)cloneNode(_cmpg_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpgBinop(this);
    }

    public TCmpg getCmpg()
    {
        return _cmpg_;
    }

    public void setCmpg(TCmpg node)
    {
        if(_cmpg_ != null)
            _cmpg_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmpg_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmpg_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmpg_ == child)
        {
            _cmpg_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmpg_ == oldChild)
        {
            setCmpg((TCmpg)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmpg _cmpg_;
}
