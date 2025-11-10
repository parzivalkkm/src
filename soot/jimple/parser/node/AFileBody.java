// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFileBody.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFileBody, TLBrace, TRBrace, PMember, 
//            Node, Switch

public final class AFileBody extends PFileBody
{

    public AFileBody()
    {
        _member_ = new LinkedList();
    }

    public AFileBody(TLBrace _lBrace_, List _member_, TRBrace _rBrace_)
    {
        this._member_ = new LinkedList();
        setLBrace(_lBrace_);
        setMember(_member_);
        setRBrace(_rBrace_);
    }

    public Object clone()
    {
        return new AFileBody((TLBrace)cloneNode(_lBrace_), cloneList(_member_), (TRBrace)cloneNode(_rBrace_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFileBody(this);
    }

    public TLBrace getLBrace()
    {
        return _lBrace_;
    }

    public void setLBrace(TLBrace node)
    {
        if(_lBrace_ != null)
            _lBrace_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lBrace_ = node;
    }

    public LinkedList getMember()
    {
        return _member_;
    }

    public void setMember(List list)
    {
        PMember e;
        for(Iterator iterator = _member_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PMember)iterator.next();

        _member_.clear();
        PMember e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _member_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PMember)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public TRBrace getRBrace()
    {
        return _rBrace_;
    }

    public void setRBrace(TRBrace node)
    {
        if(_rBrace_ != null)
            _rBrace_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _rBrace_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_lBrace_)))).append(toString(((List) (_member_)))).append(toString(((Node) (_rBrace_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lBrace_ == child)
        {
            _lBrace_ = null;
            return;
        }
        if(_member_.remove(child))
            return;
        if(_rBrace_ == child)
        {
            _rBrace_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_lBrace_ == oldChild)
        {
            setLBrace((TLBrace)newChild);
            return;
        }
        for(ListIterator i = _member_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PMember)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        if(_rBrace_ == oldChild)
        {
            setRBrace((TRBrace)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TLBrace _lBrace_;
    private final LinkedList _member_;
    private TRBrace _rBrace_;
}
