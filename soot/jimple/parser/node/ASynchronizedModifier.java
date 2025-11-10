// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASynchronizedModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TSynchronized, Node, Switch

public final class ASynchronizedModifier extends PModifier
{

    public ASynchronizedModifier()
    {
    }

    public ASynchronizedModifier(TSynchronized _synchronized_)
    {
        setSynchronized(_synchronized_);
    }

    public Object clone()
    {
        return new ASynchronizedModifier((TSynchronized)cloneNode(_synchronized_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseASynchronizedModifier(this);
    }

    public TSynchronized getSynchronized()
    {
        return _synchronized_;
    }

    public void setSynchronized(TSynchronized node)
    {
        if(_synchronized_ != null)
            _synchronized_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _synchronized_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_synchronized_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_synchronized_ == child)
        {
            _synchronized_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_synchronized_ == oldChild)
        {
            setSynchronized((TSynchronized)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TSynchronized _synchronized_;
}
