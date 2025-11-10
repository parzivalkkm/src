// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ALongBaseType.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseType, TLong, Node, Switch

public final class ALongBaseType extends PBaseType
{

    public ALongBaseType()
    {
    }

    public ALongBaseType(TLong _long_)
    {
        setLong(_long_);
    }

    public Object clone()
    {
        return new ALongBaseType((TLong)cloneNode(_long_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseALongBaseType(this);
    }

    public TLong getLong()
    {
        return _long_;
    }

    public void setLong(TLong node)
    {
        if(_long_ != null)
            _long_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _long_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_long_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_long_ == child)
        {
            _long_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_long_ == oldChild)
        {
            setLong((TLong)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TLong _long_;
}
