// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpgtBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmpgt, Node, Switch

public final class ACmpgtBinop extends PBinop
{

    public ACmpgtBinop()
    {
    }

    public ACmpgtBinop(TCmpgt _cmpgt_)
    {
        setCmpgt(_cmpgt_);
    }

    public Object clone()
    {
        return new ACmpgtBinop((TCmpgt)cloneNode(_cmpgt_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpgtBinop(this);
    }

    public TCmpgt getCmpgt()
    {
        return _cmpgt_;
    }

    public void setCmpgt(TCmpgt node)
    {
        if(_cmpgt_ != null)
            _cmpgt_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmpgt_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmpgt_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmpgt_ == child)
        {
            _cmpgt_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmpgt_ == oldChild)
        {
            setCmpgt((TCmpgt)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmpgt _cmpgt_;
}
