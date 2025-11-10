// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFullMethodBody.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PMethodBody, TLBrace, TRBrace, PDeclaration, 
//            PStatement, PCatchClause, Node, Switch

public final class AFullMethodBody extends PMethodBody
{

    public AFullMethodBody()
    {
        _declaration_ = new LinkedList();
        _statement_ = new LinkedList();
        _catchClause_ = new LinkedList();
    }

    public AFullMethodBody(TLBrace _lBrace_, List _declaration_, List _statement_, List _catchClause_, TRBrace _rBrace_)
    {
        this._declaration_ = new LinkedList();
        this._statement_ = new LinkedList();
        this._catchClause_ = new LinkedList();
        setLBrace(_lBrace_);
        setDeclaration(_declaration_);
        setStatement(_statement_);
        setCatchClause(_catchClause_);
        setRBrace(_rBrace_);
    }

    public Object clone()
    {
        return new AFullMethodBody((TLBrace)cloneNode(_lBrace_), cloneList(_declaration_), cloneList(_statement_), cloneList(_catchClause_), (TRBrace)cloneNode(_rBrace_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFullMethodBody(this);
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

    public LinkedList getDeclaration()
    {
        return _declaration_;
    }

    public void setDeclaration(List list)
    {
        PDeclaration e;
        for(Iterator iterator = _declaration_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PDeclaration)iterator.next();

        _declaration_.clear();
        PDeclaration e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _declaration_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PDeclaration)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public LinkedList getStatement()
    {
        return _statement_;
    }

    public void setStatement(List list)
    {
        PStatement e;
        for(Iterator iterator = _statement_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PStatement)iterator.next();

        _statement_.clear();
        PStatement e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _statement_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PStatement)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public LinkedList getCatchClause()
    {
        return _catchClause_;
    }

    public void setCatchClause(List list)
    {
        PCatchClause e;
        for(Iterator iterator = _catchClause_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PCatchClause)iterator.next();

        _catchClause_.clear();
        PCatchClause e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _catchClause_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PCatchClause)obj_e;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_lBrace_)))).append(toString(((List) (_declaration_)))).append(toString(((List) (_statement_)))).append(toString(((List) (_catchClause_)))).append(toString(((Node) (_rBrace_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lBrace_ == child)
        {
            _lBrace_ = null;
            return;
        }
        if(_declaration_.remove(child))
            return;
        if(_statement_.remove(child))
            return;
        if(_catchClause_.remove(child))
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
        for(ListIterator i = _declaration_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PDeclaration)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        for(ListIterator i = _statement_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PStatement)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        for(ListIterator i = _catchClause_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PCatchClause)newChild);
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
    private final LinkedList _declaration_;
    private final LinkedList _statement_;
    private final LinkedList _catchClause_;
    private TRBrace _rBrace_;
}
