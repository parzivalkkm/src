// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AArrayReference.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PReference, PArrayRef, Node, Switch

public final class AArrayReference extends PReference
{

    public AArrayReference()
    {
    }

    public AArrayReference(PArrayRef _arrayRef_)
    {
        setArrayRef(_arrayRef_);
    }

    public Object clone()
    {
        return new AArrayReference((PArrayRef)cloneNode(_arrayRef_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAArrayReference(this);
    }

    public PArrayRef getArrayRef()
    {
        return _arrayRef_;
    }

    public void setArrayRef(PArrayRef node)
    {
        if(_arrayRef_ != null)
            _arrayRef_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _arrayRef_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_arrayRef_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_arrayRef_ == child)
        {
            _arrayRef_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_arrayRef_ == oldChild)
        {
            setArrayRef((PArrayRef)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PArrayRef _arrayRef_;
}
