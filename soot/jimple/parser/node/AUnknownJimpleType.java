// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AUnknownJimpleType.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PJimpleType, TUnknown, Node, Switch

public final class AUnknownJimpleType extends PJimpleType
{

    public AUnknownJimpleType()
    {
    }

    public AUnknownJimpleType(TUnknown _unknown_)
    {
        setUnknown(_unknown_);
    }

    public Object clone()
    {
        return new AUnknownJimpleType((TUnknown)cloneNode(_unknown_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAUnknownJimpleType(this);
    }

    public TUnknown getUnknown()
    {
        return _unknown_;
    }

    public void setUnknown(TUnknown node)
    {
        if(_unknown_ != null)
            _unknown_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _unknown_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_unknown_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_unknown_ == child)
        {
            _unknown_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_unknown_ == oldChild)
        {
            setUnknown((TUnknown)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TUnknown _unknown_;
}
