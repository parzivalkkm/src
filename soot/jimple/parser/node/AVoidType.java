// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVoidType.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PType, TVoid, Node, Switch

public final class AVoidType extends PType
{

    public AVoidType()
    {
    }

    public AVoidType(TVoid _void_)
    {
        setVoid(_void_);
    }

    public Object clone()
    {
        return new AVoidType((TVoid)cloneNode(_void_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAVoidType(this);
    }

    public TVoid getVoid()
    {
        return _void_;
    }

    public void setVoid(TVoid node)
    {
        if(_void_ != null)
            _void_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _void_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_void_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_void_ == child)
        {
            _void_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_void_ == oldChild)
        {
            setVoid((TVoid)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TVoid _void_;
}
