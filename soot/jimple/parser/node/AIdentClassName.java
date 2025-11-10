// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AIdentClassName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PClassName, TIdentifier, Node, Switch

public final class AIdentClassName extends PClassName
{

    public AIdentClassName()
    {
    }

    public AIdentClassName(TIdentifier _identifier_)
    {
        setIdentifier(_identifier_);
    }

    public Object clone()
    {
        return new AIdentClassName((TIdentifier)cloneNode(_identifier_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAIdentClassName(this);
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

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_identifier_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_identifier_ == child)
        {
            _identifier_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_identifier_ == oldChild)
        {
            setIdentifier((TIdentifier)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TIdentifier _identifier_;
}
