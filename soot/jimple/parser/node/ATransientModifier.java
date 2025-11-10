// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ATransientModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TTransient, Node, Switch

public final class ATransientModifier extends PModifier
{

    public ATransientModifier()
    {
    }

    public ATransientModifier(TTransient _transient_)
    {
        setTransient(_transient_);
    }

    public Object clone()
    {
        return new ATransientModifier((TTransient)cloneNode(_transient_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseATransientModifier(this);
    }

    public TTransient getTransient()
    {
        return _transient_;
    }

    public void setTransient(TTransient node)
    {
        if(_transient_ != null)
            _transient_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _transient_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_transient_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_transient_ == child)
        {
            _transient_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_transient_ == oldChild)
        {
            setTransient((TTransient)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TTransient _transient_;
}
