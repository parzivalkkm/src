// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ADynamicInvokeExpr.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PInvokeExpr, TDynamicinvoke, TStringConstant, PUnnamedMethodSignature, 
//            TLParen, PArgList, TRParen, PMethodSignature, 
//            Node, Switch

public final class ADynamicInvokeExpr extends PInvokeExpr
{

    public ADynamicInvokeExpr()
    {
    }

    public ADynamicInvokeExpr(TDynamicinvoke _dynamicinvoke_, TStringConstant _stringConstant_, PUnnamedMethodSignature _dynmethod_, TLParen _firstl_, PArgList _dynargs_, TRParen _firstr_, PMethodSignature _bsm_, 
            TLParen _lParen_, PArgList _staticargs_, TRParen _rParen_)
    {
        setDynamicinvoke(_dynamicinvoke_);
        setStringConstant(_stringConstant_);
        setDynmethod(_dynmethod_);
        setFirstl(_firstl_);
        setDynargs(_dynargs_);
        setFirstr(_firstr_);
        setBsm(_bsm_);
        setLParen(_lParen_);
        setStaticargs(_staticargs_);
        setRParen(_rParen_);
    }

    public Object clone()
    {
        return new ADynamicInvokeExpr((TDynamicinvoke)cloneNode(_dynamicinvoke_), (TStringConstant)cloneNode(_stringConstant_), (PUnnamedMethodSignature)cloneNode(_dynmethod_), (TLParen)cloneNode(_firstl_), (PArgList)cloneNode(_dynargs_), (TRParen)cloneNode(_firstr_), (PMethodSignature)cloneNode(_bsm_), (TLParen)cloneNode(_lParen_), (PArgList)cloneNode(_staticargs_), (TRParen)cloneNode(_rParen_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseADynamicInvokeExpr(this);
    }

    public TDynamicinvoke getDynamicinvoke()
    {
        return _dynamicinvoke_;
    }

    public void setDynamicinvoke(TDynamicinvoke node)
    {
        if(_dynamicinvoke_ != null)
            _dynamicinvoke_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _dynamicinvoke_ = node;
    }

    public TStringConstant getStringConstant()
    {
        return _stringConstant_;
    }

    public void setStringConstant(TStringConstant node)
    {
        if(_stringConstant_ != null)
            _stringConstant_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _stringConstant_ = node;
    }

    public PUnnamedMethodSignature getDynmethod()
    {
        return _dynmethod_;
    }

    public void setDynmethod(PUnnamedMethodSignature node)
    {
        if(_dynmethod_ != null)
            _dynmethod_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _dynmethod_ = node;
    }

    public TLParen getFirstl()
    {
        return _firstl_;
    }

    public void setFirstl(TLParen node)
    {
        if(_firstl_ != null)
            _firstl_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _firstl_ = node;
    }

    public PArgList getDynargs()
    {
        return _dynargs_;
    }

    public void setDynargs(PArgList node)
    {
        if(_dynargs_ != null)
            _dynargs_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _dynargs_ = node;
    }

    public TRParen getFirstr()
    {
        return _firstr_;
    }

    public void setFirstr(TRParen node)
    {
        if(_firstr_ != null)
            _firstr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _firstr_ = node;
    }

    public PMethodSignature getBsm()
    {
        return _bsm_;
    }

    public void setBsm(PMethodSignature node)
    {
        if(_bsm_ != null)
            _bsm_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _bsm_ = node;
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

    public PArgList getStaticargs()
    {
        return _staticargs_;
    }

    public void setStaticargs(PArgList node)
    {
        if(_staticargs_ != null)
            _staticargs_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _staticargs_ = node;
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

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_dynamicinvoke_)))).append(toString(((Node) (_stringConstant_)))).append(toString(((Node) (_dynmethod_)))).append(toString(((Node) (_firstl_)))).append(toString(((Node) (_dynargs_)))).append(toString(((Node) (_firstr_)))).append(toString(((Node) (_bsm_)))).append(toString(((Node) (_lParen_)))).append(toString(((Node) (_staticargs_)))).append(toString(((Node) (_rParen_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_dynamicinvoke_ == child)
        {
            _dynamicinvoke_ = null;
            return;
        }
        if(_stringConstant_ == child)
        {
            _stringConstant_ = null;
            return;
        }
        if(_dynmethod_ == child)
        {
            _dynmethod_ = null;
            return;
        }
        if(_firstl_ == child)
        {
            _firstl_ = null;
            return;
        }
        if(_dynargs_ == child)
        {
            _dynargs_ = null;
            return;
        }
        if(_firstr_ == child)
        {
            _firstr_ = null;
            return;
        }
        if(_bsm_ == child)
        {
            _bsm_ = null;
            return;
        }
        if(_lParen_ == child)
        {
            _lParen_ = null;
            return;
        }
        if(_staticargs_ == child)
        {
            _staticargs_ = null;
            return;
        }
        if(_rParen_ == child)
        {
            _rParen_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_dynamicinvoke_ == oldChild)
        {
            setDynamicinvoke((TDynamicinvoke)newChild);
            return;
        }
        if(_stringConstant_ == oldChild)
        {
            setStringConstant((TStringConstant)newChild);
            return;
        }
        if(_dynmethod_ == oldChild)
        {
            setDynmethod((PUnnamedMethodSignature)newChild);
            return;
        }
        if(_firstl_ == oldChild)
        {
            setFirstl((TLParen)newChild);
            return;
        }
        if(_dynargs_ == oldChild)
        {
            setDynargs((PArgList)newChild);
            return;
        }
        if(_firstr_ == oldChild)
        {
            setFirstr((TRParen)newChild);
            return;
        }
        if(_bsm_ == oldChild)
        {
            setBsm((PMethodSignature)newChild);
            return;
        }
        if(_lParen_ == oldChild)
        {
            setLParen((TLParen)newChild);
            return;
        }
        if(_staticargs_ == oldChild)
        {
            setStaticargs((PArgList)newChild);
            return;
        }
        if(_rParen_ == oldChild)
        {
            setRParen((TRParen)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TDynamicinvoke _dynamicinvoke_;
    private TStringConstant _stringConstant_;
    private PUnnamedMethodSignature _dynmethod_;
    private TLParen _firstl_;
    private PArgList _dynargs_;
    private TRParen _firstr_;
    private PMethodSignature _bsm_;
    private TLParen _lParen_;
    private PArgList _staticargs_;
    private TRParen _rParen_;
}
