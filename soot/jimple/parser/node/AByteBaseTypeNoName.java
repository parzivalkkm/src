// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AByteBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TByte, Node, Switch

public final class AByteBaseTypeNoName extends PBaseTypeNoName
{

    public AByteBaseTypeNoName()
    {
    }

    public AByteBaseTypeNoName(TByte _byte_)
    {
        setByte(_byte_);
    }

    public Object clone()
    {
        return new AByteBaseTypeNoName((TByte)cloneNode(_byte_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAByteBaseTypeNoName(this);
    }

    public TByte getByte()
    {
        return _byte_;
    }

    public void setByte(TByte node)
    {
        if(_byte_ != null)
            _byte_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _byte_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_byte_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_byte_ == child)
        {
            _byte_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_byte_ == oldChild)
        {
            setByte((TByte)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TByte _byte_;
}
