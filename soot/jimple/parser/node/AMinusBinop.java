// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AMinusBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TMinus, Node, Switch

public final class AMinusBinop extends PBinop
{

    public AMinusBinop()
    {
    }

    public AMinusBinop(TMinus _minus_)
    {
        setMinus(_minus_);
    }

    public Object clone()
    {
        return new AMinusBinop((TMinus)cloneNode(_minus_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAMinusBinop(this);
    }

    public TMinus getMinus()
    {
        return _minus_;
    }

    public void setMinus(TMinus node)
    {
        if(_minus_ != null)
            _minus_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _minus_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_minus_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_minus_ == child)
        {
            _minus_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_minus_ == oldChild)
        {
            setMinus((TMinus)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TMinus _minus_;
}
