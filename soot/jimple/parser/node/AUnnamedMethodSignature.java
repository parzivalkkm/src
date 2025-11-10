// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AUnnamedMethodSignature.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PUnnamedMethodSignature, TCmplt, PType, TLParen, 
//            PParameterList, TRParen, TCmpgt, Node, 
//            Switch

public final class AUnnamedMethodSignature extends PUnnamedMethodSignature
{

    public AUnnamedMethodSignature()
    {
    }

    public AUnnamedMethodSignature(TCmplt _cmplt_, PType _type_, TLParen _lParen_, PParameterList _parameterList_, TRParen _rParen_, TCmpgt _cmpgt_)
    {
        setCmplt(_cmplt_);
        setType(_type_);
        setLParen(_lParen_);
        setParameterList(_parameterList_);
        setRParen(_rParen_);
        setCmpgt(_cmpgt_);
    }

    public Object clone()
    {
        return new AUnnamedMethodSignature((TCmplt)cloneNode(_cmplt_), (PType)cloneNode(_type_), (TLParen)cloneNode(_lParen_), (PParameterList)cloneNode(_parameterList_), (TRParen)cloneNode(_rParen_), (TCmpgt)cloneNode(_cmpgt_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAUnnamedMethodSignature(this);
    }

    public TCmplt getCmplt()
    {
        return _cmplt_;
    }

    public void setCmplt(TCmplt node)
    {
        if(_cmplt_ != null)
            _cmplt_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmplt_ = node;
    }

    public PType getType()
    {
        return _type_;
    }

    public void setType(PType node)
    {
        if(_type_ != null)
            _type_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _type_ = node;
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

    public PParameterList getParameterList()
    {
        return _parameterList_;
    }

    public void setParameterList(PParameterList node)
    {
        if(_parameterList_ != null)
            _parameterList_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _parameterList_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_cmplt_)))).append(toString(((Node) (_type_)))).append(toString(((Node) (_lParen_)))).append(toString(((Node) (_parameterList_)))).append(toString(((Node) (_rParen_)))).append(toString(((Node) (_cmpgt_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmplt_ == child)
        {
            _cmplt_ = null;
            return;
        }
        if(_type_ == child)
        {
            _type_ = null;
            return;
        }
        if(_lParen_ == child)
        {
            _lParen_ = null;
            return;
        }
        if(_parameterList_ == child)
        {
            _parameterList_ = null;
            return;
        }
        if(_rParen_ == child)
        {
            _rParen_ = null;
            return;
        }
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
        if(_cmplt_ == oldChild)
        {
            setCmplt((TCmplt)newChild);
            return;
        }
        if(_type_ == oldChild)
        {
            setType((PType)newChild);
            return;
        }
        if(_lParen_ == oldChild)
        {
            setLParen((TLParen)newChild);
            return;
        }
        if(_parameterList_ == oldChild)
        {
            setParameterList((PParameterList)newChild);
            return;
        }
        if(_rParen_ == oldChild)
        {
            setRParen((TRParen)newChild);
            return;
        }
        if(_cmpgt_ == oldChild)
        {
            setCmpgt((TCmpgt)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmplt _cmplt_;
    private PType _type_;
    private TLParen _lParen_;
    private PParameterList _parameterList_;
    private TRParen _rParen_;
    private TCmpgt _cmpgt_;
}
