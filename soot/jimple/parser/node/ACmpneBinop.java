// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpneBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmpne, Node, Switch

public final class ACmpneBinop extends PBinop
{

    public ACmpneBinop()
    {
    }

    public ACmpneBinop(TCmpne _cmpne_)
    {
        setCmpne(_cmpne_);
    }

    public Object clone()
    {
        return new ACmpneBinop((TCmpne)cloneNode(_cmpne_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpneBinop(this);
    }

    public TCmpne getCmpne()
    {
        return _cmpne_;
    }

    public void setCmpne(TCmpne node)
    {
        if(_cmpne_ != null)
            _cmpne_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmpne_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmpne_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmpne_ == child)
        {
            _cmpne_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmpne_ == oldChild)
        {
            setCmpne((TCmpne)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmpne _cmpne_;
}
