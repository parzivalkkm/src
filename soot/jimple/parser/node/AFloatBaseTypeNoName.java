// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFloatBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TFloat, Node, Switch

public final class AFloatBaseTypeNoName extends PBaseTypeNoName
{

    public AFloatBaseTypeNoName()
    {
    }

    public AFloatBaseTypeNoName(TFloat _float_)
    {
        setFloat(_float_);
    }

    public Object clone()
    {
        return new AFloatBaseTypeNoName((TFloat)cloneNode(_float_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFloatBaseTypeNoName(this);
    }

    public TFloat getFloat()
    {
        return _float_;
    }

    public void setFloat(TFloat node)
    {
        if(_float_ != null)
            _float_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _float_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_float_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_float_ == child)
        {
            _float_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_float_ == oldChild)
        {
            setFloat((TFloat)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TFloat _float_;
}
