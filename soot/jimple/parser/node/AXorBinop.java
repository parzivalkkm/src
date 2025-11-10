// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXorBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TXor, Node, Switch

public final class AXorBinop extends PBinop
{

    public AXorBinop()
    {
    }

    public AXorBinop(TXor _xor_)
    {
        setXor(_xor_);
    }

    public Object clone()
    {
        return new AXorBinop((TXor)cloneNode(_xor_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAXorBinop(this);
    }

    public TXor getXor()
    {
        return _xor_;
    }

    public void setXor(TXor node)
    {
        if(_xor_ != null)
            _xor_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _xor_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_xor_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_xor_ == child)
        {
            _xor_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_xor_ == oldChild)
        {
            setXor((TXor)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TXor _xor_;
}
