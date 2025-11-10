// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   APrivateModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TPrivate, Node, Switch

public final class APrivateModifier extends PModifier
{

    public APrivateModifier()
    {
    }

    public APrivateModifier(TPrivate _private_)
    {
        setPrivate(_private_);
    }

    public Object clone()
    {
        return new APrivateModifier((TPrivate)cloneNode(_private_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAPrivateModifier(this);
    }

    public TPrivate getPrivate()
    {
        return _private_;
    }

    public void setPrivate(TPrivate node)
    {
        if(_private_ != null)
            _private_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _private_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_private_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_private_ == child)
        {
            _private_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_private_ == oldChild)
        {
            setPrivate((TPrivate)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TPrivate _private_;
}
