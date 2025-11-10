// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFullIdentNonvoidType.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNonvoidType, TFullIdentifier, PArrayBrackets, Node, 
//            Switch

public final class AFullIdentNonvoidType extends PNonvoidType
{

    public AFullIdentNonvoidType()
    {
        _arrayBrackets_ = new LinkedList();
    }

    public AFullIdentNonvoidType(TFullIdentifier _fullIdentifier_, List _arrayBrackets_)
    {
        this._arrayBrackets_ = new LinkedList();
        setFullIdentifier(_fullIdentifier_);
        setArrayBrackets(_arrayBrackets_);
    }

    public Object clone()
    {
        return new AFullIdentNonvoidType((TFullIdentifier)cloneNode(_fullIdentifier_), cloneList(_arrayBrackets_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFullIdentNonvoidType(this);
    }

    public TFullIdentifier getFullIdentifier()
    {
        return _fullIdentifier_;
    }

    public void setFullIdentifier(TFullIdentifier node)
    {
        if(_fullIdentifier_ != null)
            _fullIdentifier_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fullIdentifier_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_fullIdentifier_)))).append(toString(((List) (_arrayBrackets_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_fullIdentifier_ == child)
        {
            _fullIdentifier_ = null;
            return;
        }
        if(_arrayBrackets_.remove(child))
            return;
        else
            throw new RuntimeException("Not a child.");
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_fullIdentifier_ == oldChild)
        {
            setFullIdentifier((TFullIdentifier)newChild);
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

    private TFullIdentifier _fullIdentifier_;
    private final LinkedList _arrayBrackets_;
}
