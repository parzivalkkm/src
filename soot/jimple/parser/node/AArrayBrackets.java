// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AArrayBrackets.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PArrayBrackets, TLBracket, TRBracket, Node, 
//            Switch

public final class AArrayBrackets extends PArrayBrackets
{

    public AArrayBrackets()
    {
    }

    public AArrayBrackets(TLBracket _lBracket_, TRBracket _rBracket_)
    {
        setLBracket(_lBracket_);
        setRBracket(_rBracket_);
    }

    public Object clone()
    {
        return new AArrayBrackets((TLBracket)cloneNode(_lBracket_), (TRBracket)cloneNode(_rBracket_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAArrayBrackets(this);
    }

    public TLBracket getLBracket()
    {
        return _lBracket_;
    }

    public void setLBracket(TLBracket node)
    {
        if(_lBracket_ != null)
            _lBracket_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lBracket_ = node;
    }

    public TRBracket getRBracket()
    {
        return _rBracket_;
    }

    public void setRBracket(TRBracket node)
    {
        if(_rBracket_ != null)
            _rBracket_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _rBracket_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_lBracket_)))).append(toString(((Node) (_rBracket_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lBracket_ == child)
        {
            _lBracket_ = null;
            return;
        }
        if(_rBracket_ == child)
        {
            _rBracket_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_lBracket_ == oldChild)
        {
            setLBracket((TLBracket)newChild);
            return;
        }
        if(_rBracket_ == oldChild)
        {
            setRBracket((TRBracket)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TLBracket _lBracket_;
    private TRBracket _rBracket_;
}
