// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFieldReference.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PReference, PFieldRef, Node, Switch

public final class AFieldReference extends PReference
{

    public AFieldReference()
    {
    }

    public AFieldReference(PFieldRef _fieldRef_)
    {
        setFieldRef(_fieldRef_);
    }

    public Object clone()
    {
        return new AFieldReference((PFieldRef)cloneNode(_fieldRef_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFieldReference(this);
    }

    public PFieldRef getFieldRef()
    {
        return _fieldRef_;
    }

    public void setFieldRef(PFieldRef node)
    {
        if(_fieldRef_ != null)
            _fieldRef_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fieldRef_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_fieldRef_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_fieldRef_ == child)
        {
            _fieldRef_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_fieldRef_ == oldChild)
        {
            setFieldRef((PFieldRef)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PFieldRef _fieldRef_;
}
