// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AShortBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TShort, Node, Switch

public final class AShortBaseTypeNoName extends PBaseTypeNoName
{

    public AShortBaseTypeNoName()
    {
    }

    public AShortBaseTypeNoName(TShort _short_)
    {
        setShort(_short_);
    }

    public Object clone()
    {
        return new AShortBaseTypeNoName((TShort)cloneNode(_short_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAShortBaseTypeNoName(this);
    }

    public TShort getShort()
    {
        return _short_;
    }

    public void setShort(TShort node)
    {
        if(_short_ != null)
            _short_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _short_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_short_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_short_ == child)
        {
            _short_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_short_ == oldChild)
        {
            setShort((TShort)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TShort _short_;
}
