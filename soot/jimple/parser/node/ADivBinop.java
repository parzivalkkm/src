// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ADivBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TDiv, Node, Switch

public final class ADivBinop extends PBinop
{

    public ADivBinop()
    {
    }

    public ADivBinop(TDiv _div_)
    {
        setDiv(_div_);
    }

    public Object clone()
    {
        return new ADivBinop((TDiv)cloneNode(_div_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseADivBinop(this);
    }

    public TDiv getDiv()
    {
        return _div_;
    }

    public void setDiv(TDiv node)
    {
        if(_div_ != null)
            _div_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _div_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_div_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_div_ == child)
        {
            _div_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_div_ == oldChild)
        {
            setDiv((TDiv)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TDiv _div_;
}
