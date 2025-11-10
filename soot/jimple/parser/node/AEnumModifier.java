// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AEnumModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TEnum, Node, Switch

public final class AEnumModifier extends PModifier
{

    public AEnumModifier()
    {
    }

    public AEnumModifier(TEnum _enum_)
    {
        setEnum(_enum_);
    }

    public Object clone()
    {
        return new AEnumModifier((TEnum)cloneNode(_enum_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAEnumModifier(this);
    }

    public TEnum getEnum()
    {
        return _enum_;
    }

    public void setEnum(TEnum node)
    {
        if(_enum_ != null)
            _enum_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _enum_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_enum_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_enum_ == child)
        {
            _enum_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_enum_ == oldChild)
        {
            setEnum((TEnum)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TEnum _enum_;
}
