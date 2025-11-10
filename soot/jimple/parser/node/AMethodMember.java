// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AMethodMember.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PMember, PType, PName, TLParen, 
//            PParameterList, TRParen, PThrowsClause, PMethodBody, 
//            PModifier, Node, Switch

public final class AMethodMember extends PMember
{

    public AMethodMember()
    {
        _modifier_ = new LinkedList();
    }

    public AMethodMember(List _modifier_, PType _type_, PName _name_, TLParen _lParen_, PParameterList _parameterList_, TRParen _rParen_, PThrowsClause _throwsClause_, 
            PMethodBody _methodBody_)
    {
        this._modifier_ = new LinkedList();
        setModifier(_modifier_);
        setType(_type_);
        setName(_name_);
        setLParen(_lParen_);
        setParameterList(_parameterList_);
        setRParen(_rParen_);
        setThrowsClause(_throwsClause_);
        setMethodBody(_methodBody_);
    }

    public Object clone()
    {
        return new AMethodMember(cloneList(_modifier_), (PType)cloneNode(_type_), (PName)cloneNode(_name_), (TLParen)cloneNode(_lParen_), (PParameterList)cloneNode(_parameterList_), (TRParen)cloneNode(_rParen_), (PThrowsClause)cloneNode(_throwsClause_), (PMethodBody)cloneNode(_methodBody_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAMethodMember(this);
    }

    public LinkedList getModifier()
    {
        return _modifier_;
    }

    public void setModifier(List list)
    {
        PModifier e;
        for(Iterator iterator = _modifier_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PModifier)iterator.next();

        _modifier_.clear();
        PModifier e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _modifier_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PModifier)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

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

    public PName getName()
    {
        return _name_;
    }

    public void setName(PName node)
    {
        if(_name_ != null)
            _name_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _name_ = node;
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

    public PThrowsClause getThrowsClause()
    {
        return _throwsClause_;
    }

    public void setThrowsClause(PThrowsClause node)
    {
        if(_throwsClause_ != null)
            _throwsClause_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _throwsClause_ = node;
    }

    public PMethodBody getMethodBody()
    {
        return _methodBody_;
    }

    public void setMethodBody(PMethodBody node)
    {
        if(_methodBody_ != null)
            _methodBody_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _methodBody_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((List) (_modifier_)))).append(toString(((Node) (_type_)))).append(toString(((Node) (_name_)))).append(toString(((Node) (_lParen_)))).append(toString(((Node) (_parameterList_)))).append(toString(((Node) (_rParen_)))).append(toString(((Node) (_throwsClause_)))).append(toString(((Node) (_methodBody_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_modifier_.remove(child))
            return;
        if(_type_ == child)
        {
            _type_ = null;
            return;
        }
        if(_name_ == child)
        {
            _name_ = null;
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
        if(_throwsClause_ == child)
        {
            _throwsClause_ = null;
            return;
        }
        if(_methodBody_ == child)
        {
            _methodBody_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        for(ListIterator i = _modifier_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PModifier)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        if(_type_ == oldChild)
        {
            setType((PType)newChild);
            return;
        }
        if(_name_ == oldChild)
        {
            setName((PName)newChild);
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
        if(_throwsClause_ == oldChild)
        {
            setThrowsClause((PThrowsClause)newChild);
            return;
        }
        if(_methodBody_ == oldChild)
        {
            setMethodBody((PMethodBody)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private final LinkedList _modifier_;
    private PType _type_;
    private PName _name_;
    private TLParen _lParen_;
    private PParameterList _parameterList_;
    private TRParen _rParen_;
    private PThrowsClause _throwsClause_;
    private PMethodBody _methodBody_;
}
