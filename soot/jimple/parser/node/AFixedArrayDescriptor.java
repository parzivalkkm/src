// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFixedArrayDescriptor.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFixedArrayDescriptor, TLBracket, PImmediate, TRBracket, 
//            Node, Switch

public final class AFixedArrayDescriptor extends PFixedArrayDescriptor
{

    public AFixedArrayDescriptor()
    {
    }

    public AFixedArrayDescriptor(TLBracket _lBracket_, PImmediate _immediate_, TRBracket _rBracket_)
    {
        setLBracket(_lBracket_);
        setImmediate(_immediate_);
        setRBracket(_rBracket_);
    }

    public Object clone()
    {
        return new AFixedArrayDescriptor((TLBracket)cloneNode(_lBracket_), (PImmediate)cloneNode(_immediate_), (TRBracket)cloneNode(_rBracket_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFixedArrayDescriptor(this);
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

    public PImmediate getImmediate()
    {
        return _immediate_;
    }

    public void setImmediate(PImmediate node)
    {
        if(_immediate_ != null)
            _immediate_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _immediate_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_lBracket_)))).append(toString(((Node) (_immediate_)))).append(toString(((Node) (_rBracket_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lBracket_ == child)
        {
            _lBracket_ = null;
            return;
        }
        if(_immediate_ == child)
        {
            _immediate_ = null;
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
        if(_immediate_ == oldChild)
        {
            setImmediate((PImmediate)newChild);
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
    private PImmediate _immediate_;
    private TRBracket _rBracket_;
}
