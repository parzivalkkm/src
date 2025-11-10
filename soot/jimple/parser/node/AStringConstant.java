// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AStringConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PConstant, TStringConstant, Node, Switch

public final class AStringConstant extends PConstant
{

    public AStringConstant()
    {
    }

    public AStringConstant(TStringConstant _stringConstant_)
    {
        setStringConstant(_stringConstant_);
    }

    public Object clone()
    {
        return new AStringConstant((TStringConstant)cloneNode(_stringConstant_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAStringConstant(this);
    }

    public TStringConstant getStringConstant()
    {
        return _stringConstant_;
    }

    public void setStringConstant(TStringConstant node)
    {
        if(_stringConstant_ != null)
            _stringConstant_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _stringConstant_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_stringConstant_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_stringConstant_ == child)
        {
            _stringConstant_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_stringConstant_ == oldChild)
        {
            setStringConstant((TStringConstant)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TStringConstant _stringConstant_;
}
