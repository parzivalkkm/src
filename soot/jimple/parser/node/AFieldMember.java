// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFieldMember.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PMember, PType, PName, TSemicolon, 
//            PModifier, Node, Switch

public final class AFieldMember extends PMember
{

    public AFieldMember()
    {
        _modifier_ = new LinkedList();
    }

    public AFieldMember(List _modifier_, PType _type_, PName _name_, TSemicolon _semicolon_)
    {
        this._modifier_ = new LinkedList();
        setModifier(_modifier_);
        setType(_type_);
        setName(_name_);
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new AFieldMember(cloneList(_modifier_), (PType)cloneNode(_type_), (PName)cloneNode(_name_), (TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFieldMember(this);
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

    public TSemicolon getSemicolon()
    {
        return _semicolon_;
    }

    public void setSemicolon(TSemicolon node)
    {
        if(_semicolon_ != null)
            _semicolon_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _semicolon_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((List) (_modifier_)))).append(toString(((Node) (_type_)))).append(toString(((Node) (_name_)))).append(toString(((Node) (_semicolon_)))).toString();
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
        if(_semicolon_ == child)
        {
            _semicolon_ = null;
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
        if(_semicolon_ == oldChild)
        {
            setSemicolon((TSemicolon)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private final LinkedList _modifier_;
    private PType _type_;
    private PName _name_;
    private TSemicolon _semicolon_;
}
