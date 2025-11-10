// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVolatileModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TVolatile, Node, Switch

public final class AVolatileModifier extends PModifier
{

    public AVolatileModifier()
    {
    }

    public AVolatileModifier(TVolatile _volatile_)
    {
        setVolatile(_volatile_);
    }

    public Object clone()
    {
        return new AVolatileModifier((TVolatile)cloneNode(_volatile_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAVolatileModifier(this);
    }

    public TVolatile getVolatile()
    {
        return _volatile_;
    }

    public void setVolatile(TVolatile node)
    {
        if(_volatile_ != null)
            _volatile_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _volatile_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_volatile_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_volatile_ == child)
        {
            _volatile_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_volatile_ == oldChild)
        {
            setVolatile((TVolatile)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TVolatile _volatile_;
}
