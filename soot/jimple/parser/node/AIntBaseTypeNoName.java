// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AIntBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TInt, Node, Switch

public final class AIntBaseTypeNoName extends PBaseTypeNoName
{

    public AIntBaseTypeNoName()
    {
    }

    public AIntBaseTypeNoName(TInt _int_)
    {
        setInt(_int_);
    }

    public Object clone()
    {
        return new AIntBaseTypeNoName((TInt)cloneNode(_int_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAIntBaseTypeNoName(this);
    }

    public TInt getInt()
    {
        return _int_;
    }

    public void setInt(TInt node)
    {
        if(_int_ != null)
            _int_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _int_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_int_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_int_ == child)
        {
            _int_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_int_ == oldChild)
        {
            setInt((TInt)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TInt _int_;
}
