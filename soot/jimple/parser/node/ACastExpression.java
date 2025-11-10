// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACastExpression.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PExpression, TLParen, PNonvoidType, TRParen, 
//            PImmediate, Node, Switch

public final class ACastExpression extends PExpression
{

    public ACastExpression()
    {
    }

    public ACastExpression(TLParen _lParen_, PNonvoidType _nonvoidType_, TRParen _rParen_, PImmediate _immediate_)
    {
        setLParen(_lParen_);
        setNonvoidType(_nonvoidType_);
        setRParen(_rParen_);
        setImmediate(_immediate_);
    }

    public Object clone()
    {
        return new ACastExpression((TLParen)cloneNode(_lParen_), (PNonvoidType)cloneNode(_nonvoidType_), (TRParen)cloneNode(_rParen_), (PImmediate)cloneNode(_immediate_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACastExpression(this);
    }

    public TLParen getLParen()
    {
        return _lParen_;
    }

    public void setLParen(TLParen node)
    {
        if(_lParen_ != null)
            _lParen_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lParen_ = node;
    }

    public PNonvoidType getNonvoidType()
    {
        return _nonvoidType_;
    }

    public void setNonvoidType(PNonvoidType node)
    {
        if(_nonvoidType_ != null)
            _nonvoidType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _nonvoidType_ = node;
    }

    public TRParen getRParen()
    {
        return _rParen_;
    }

    public void setRParen(TRParen node)
    {
        if(_rParen_ != null)
            _rParen_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _rParen_ = node;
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

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_lParen_)))).append(toString(((Node) (_nonvoidType_)))).append(toString(((Node) (_rParen_)))).append(toString(((Node) (_immediate_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lParen_ == child)
        {
            _lParen_ = null;
            return;
        }
        if(_nonvoidType_ == child)
        {
            _nonvoidType_ = null;
            return;
        }
        if(_rParen_ == child)
        {
            _rParen_ = null;
            return;
        }
        if(_immediate_ == child)
        {
            _immediate_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_lParen_ == oldChild)
        {
            setLParen((TLParen)newChild);
            return;
        }
        if(_nonvoidType_ == oldChild)
        {
            setNonvoidType((PNonvoidType)newChild);
            return;
        }
        if(_rParen_ == oldChild)
        {
            setRParen((TRParen)newChild);
            return;
        }
        if(_immediate_ == oldChild)
        {
            setImmediate((PImmediate)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TLParen _lParen_;
    private PNonvoidType _nonvoidType_;
    private TRParen _rParen_;
    private PImmediate _immediate_;
}
