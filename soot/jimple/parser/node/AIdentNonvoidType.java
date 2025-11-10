// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AIdentNonvoidType.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNonvoidType, TIdentifier, PArrayBrackets, Node, 
//            Switch

public final class AIdentNonvoidType extends PNonvoidType
{

    public AIdentNonvoidType()
    {
        _arrayBrackets_ = new LinkedList();
    }

    public AIdentNonvoidType(TIdentifier _identifier_, List _arrayBrackets_)
    {
        this._arrayBrackets_ = new LinkedList();
        setIdentifier(_identifier_);
        setArrayBrackets(_arrayBrackets_);
    }

    public Object clone()
    {
        return new AIdentNonvoidType((TIdentifier)cloneNode(_identifier_), cloneList(_arrayBrackets_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAIdentNonvoidType(this);
    }

    public TIdentifier getIdentifier()
    {
        return _identifier_;
    }

    public void setIdentifier(TIdentifier node)
    {
        if(_identifier_ != null)
            _identifier_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _identifier_ = node;
    }

    public LinkedList getArrayBrackets()
    {
        return _arrayBrackets_;
    }

    public void setArrayBrackets(List list)
    {
        PArrayBrackets e;
        for(Iterator iterator = _arrayBrackets_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PArrayBrackets)iterator.next();

        _arrayBrackets_.clear();
        PArrayBrackets e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _arrayBrackets_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PArrayBrackets)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_identifier_)))).append(toString(((List) (_arrayBrackets_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_identifier_ == child)
        {
            _identifier_ = null;
            return;
        }
        if(_arrayBrackets_.remove(child))
            return;
        else
            throw new RuntimeException("Not a child.");
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_identifier_ == oldChild)
        {
            setIdentifier((TIdentifier)newChild);
            return;
        }
        for(ListIterator i = _arrayBrackets_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PArrayBrackets)newChild);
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

    private TIdentifier _identifier_;
    private final LinkedList _arrayBrackets_;
}
