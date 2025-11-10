// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACharBaseType.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseType, TChar, Node, Switch

public final class ACharBaseType extends PBaseType
{

    public ACharBaseType()
    {
    }

    public ACharBaseType(TChar _char_)
    {
        setChar(_char_);
    }

    public Object clone()
    {
        return new ACharBaseType((TChar)cloneNode(_char_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACharBaseType(this);
    }

    public TChar getChar()
    {
        return _char_;
    }

    public void setChar(TChar node)
    {
        if(_char_ != null)
            _char_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _char_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_char_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_char_ == child)
        {
            _char_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_char_ == oldChild)
        {
            setChar((TChar)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TChar _char_;
}
