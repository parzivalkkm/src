// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AMultiNewExpr.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNewExpr, TNewmultiarray, TLParen, PBaseType, 
//            TRParen, PArrayDescriptor, Node, Switch

public final class AMultiNewExpr extends PNewExpr
{

    public AMultiNewExpr()
    {
        _arrayDescriptor_ = new LinkedList();
    }

    public AMultiNewExpr(TNewmultiarray _newmultiarray_, TLParen _lParen_, PBaseType _baseType_, TRParen _rParen_, List _arrayDescriptor_)
    {
        this._arrayDescriptor_ = new LinkedList();
        setNewmultiarray(_newmultiarray_);
        setLParen(_lParen_);
        setBaseType(_baseType_);
        setRParen(_rParen_);
        setArrayDescriptor(_arrayDescriptor_);
    }

    public Object clone()
    {
        return new AMultiNewExpr((TNewmultiarray)cloneNode(_newmultiarray_), (TLParen)cloneNode(_lParen_), (PBaseType)cloneNode(_baseType_), (TRParen)cloneNode(_rParen_), cloneList(_arrayDescriptor_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAMultiNewExpr(this);
    }

    public TNewmultiarray getNewmultiarray()
    {
        return _newmultiarray_;
    }

    public void setNewmultiarray(TNewmultiarray node)
    {
        if(_newmultiarray_ != null)
            _newmultiarray_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _newmultiarray_ = node;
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

    public PBaseType getBaseType()
    {
        return _baseType_;
    }

    public void setBaseType(PBaseType node)
    {
        if(_baseType_ != null)
            _baseType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _baseType_ = node;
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

    public LinkedList getArrayDescriptor()
    {
        return _arrayDescriptor_;
    }

    public void setArrayDescriptor(List list)
    {
        PArrayDescriptor e;
        for(Iterator iterator = _arrayDescriptor_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PArrayDescriptor)iterator.next();

        _arrayDescriptor_.clear();
        PArrayDescriptor e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _arrayDescriptor_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PArrayDescriptor)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_newmultiarray_)))).append(toString(((Node) (_lParen_)))).append(toString(((Node) (_baseType_)))).append(toString(((Node) (_rParen_)))).append(toString(((List) (_arrayDescriptor_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_newmultiarray_ == child)
        {
            _newmultiarray_ = null;
            return;
        }
        if(_lParen_ == child)
        {
            _lParen_ = null;
            return;
        }
        if(_baseType_ == child)
        {
            _baseType_ = null;
            return;
        }
        if(_rParen_ == child)
        {
            _rParen_ = null;
            return;
        }
        if(_arrayDescriptor_.remove(child))
            return;
        else
            throw new RuntimeException("Not a child.");
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_newmultiarray_ == oldChild)
        {
            setNewmultiarray((TNewmultiarray)newChild);
            return;
        }
        if(_lParen_ == oldChild)
        {
            setLParen((TLParen)newChild);
            return;
        }
        if(_baseType_ == oldChild)
        {
            setBaseType((PBaseType)newChild);
            return;
        }
        if(_rParen_ == oldChild)
        {
            setRParen((TRParen)newChild);
            return;
        }
        for(ListIterator i = _arrayDescriptor_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PArrayDescriptor)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        throw new RuntimeException("Not a child.");
    }

    private TNewmultiarray _newmultiarray_;
    private TLParen _lParen_;
    private PBaseType _baseType_;
    private TRParen _rParen_;
    private final LinkedList _arrayDescriptor_;
}
