// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ADoubleBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TDouble, Node, Switch

public final class ADoubleBaseTypeNoName extends PBaseTypeNoName
{

    public ADoubleBaseTypeNoName()
    {
    }

    public ADoubleBaseTypeNoName(TDouble _double_)
    {
        setDouble(_double_);
    }

    public Object clone()
    {
        return new ADoubleBaseTypeNoName((TDouble)cloneNode(_double_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseADoubleBaseTypeNoName(this);
    }

    public TDouble getDouble()
    {
        return _double_;
    }

    public void setDouble(TDouble node)
    {
        if(_double_ != null)
            _double_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _double_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_double_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_double_ == child)
        {
            _double_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_double_ == oldChild)
        {
            setDouble((TDouble)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TDouble _double_;
}
