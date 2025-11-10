// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AUshrBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TUshr, Node, Switch

public final class AUshrBinop extends PBinop
{

    public AUshrBinop()
    {
    }

    public AUshrBinop(TUshr _ushr_)
    {
        setUshr(_ushr_);
    }

    public Object clone()
    {
        return new AUshrBinop((TUshr)cloneNode(_ushr_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAUshrBinop(this);
    }

    public TUshr getUshr()
    {
        return _ushr_;
    }

    public void setUshr(TUshr node)
    {
        if(_ushr_ != null)
            _ushr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _ushr_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_ushr_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_ushr_ == child)
        {
            _ushr_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_ushr_ == oldChild)
        {
            setUshr((TUshr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TUshr _ushr_;
}
