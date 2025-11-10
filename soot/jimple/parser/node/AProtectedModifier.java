// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AProtectedModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TProtected, Node, Switch

public final class AProtectedModifier extends PModifier
{

    public AProtectedModifier()
    {
    }

    public AProtectedModifier(TProtected _protected_)
    {
        setProtected(_protected_);
    }

    public Object clone()
    {
        return new AProtectedModifier((TProtected)cloneNode(_protected_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAProtectedModifier(this);
    }

    public TProtected getProtected()
    {
        return _protected_;
    }

    public void setProtected(TProtected node)
    {
        if(_protected_ != null)
            _protected_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _protected_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_protected_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_protected_ == child)
        {
            _protected_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_protected_ == oldChild)
        {
            setProtected((TProtected)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TProtected _protected_;
}
