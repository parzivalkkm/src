// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmplBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmpl, Node, Switch

public final class ACmplBinop extends PBinop
{

    public ACmplBinop()
    {
    }

    public ACmplBinop(TCmpl _cmpl_)
    {
        setCmpl(_cmpl_);
    }

    public Object clone()
    {
        return new ACmplBinop((TCmpl)cloneNode(_cmpl_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmplBinop(this);
    }

    public TCmpl getCmpl()
    {
        return _cmpl_;
    }

    public void setCmpl(TCmpl node)
    {
        if(_cmpl_ != null)
            _cmpl_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmpl_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmpl_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmpl_ == child)
        {
            _cmpl_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmpl_ == oldChild)
        {
            setCmpl((TCmpl)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmpl _cmpl_;
}
