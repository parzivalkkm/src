// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AStaticModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TStatic, Node, Switch

public final class AStaticModifier extends PModifier
{

    public AStaticModifier()
    {
    }

    public AStaticModifier(TStatic _static_)
    {
        setStatic(_static_);
    }

    public Object clone()
    {
        return new AStaticModifier((TStatic)cloneNode(_static_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAStaticModifier(this);
    }

    public TStatic getStatic()
    {
        return _static_;
    }

    public void setStatic(TStatic node)
    {
        if(_static_ != null)
            _static_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _static_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_static_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_static_ == child)
        {
            _static_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_static_ == oldChild)
        {
            setStatic((TStatic)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TStatic _static_;
}
