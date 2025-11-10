// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ANullBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TNullType, Node, Switch

public final class ANullBaseTypeNoName extends PBaseTypeNoName
{

    public ANullBaseTypeNoName()
    {
    }

    public ANullBaseTypeNoName(TNullType _nullType_)
    {
        setNullType(_nullType_);
    }

    public Object clone()
    {
        return new ANullBaseTypeNoName((TNullType)cloneNode(_nullType_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseANullBaseTypeNoName(this);
    }

    public TNullType getNullType()
    {
        return _nullType_;
    }

    public void setNullType(TNullType node)
    {
        if(_nullType_ != null)
            _nullType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _nullType_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_nullType_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_nullType_ == child)
        {
            _nullType_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_nullType_ == oldChild)
        {
            setNullType((TNullType)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TNullType _nullType_;
}
