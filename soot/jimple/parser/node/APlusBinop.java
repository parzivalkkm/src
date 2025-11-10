// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   APlusBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TPlus, Node, Switch

public final class APlusBinop extends PBinop
{

    public APlusBinop()
    {
    }

    public APlusBinop(TPlus _plus_)
    {
        setPlus(_plus_);
    }

    public Object clone()
    {
        return new APlusBinop((TPlus)cloneNode(_plus_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAPlusBinop(this);
    }

    public TPlus getPlus()
    {
        return _plus_;
    }

    public void setPlus(TPlus node)
    {
        if(_plus_ != null)
            _plus_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _plus_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_plus_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_plus_ == child)
        {
            _plus_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_plus_ == oldChild)
        {
            setPlus((TPlus)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TPlus _plus_;
}
