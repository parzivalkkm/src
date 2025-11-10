// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmp, Node, Switch

public final class ACmpBinop extends PBinop
{

    public ACmpBinop()
    {
    }

    public ACmpBinop(TCmp _cmp_)
    {
        setCmp(_cmp_);
    }

    public Object clone()
    {
        return new ACmpBinop((TCmp)cloneNode(_cmp_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpBinop(this);
    }

    public TCmp getCmp()
    {
        return _cmp_;
    }

    public void setCmp(TCmp node)
    {
        if(_cmp_ != null)
            _cmp_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmp_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmp_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmp_ == child)
        {
            _cmp_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmp_ == oldChild)
        {
            setCmp((TCmp)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmp _cmp_;
}
