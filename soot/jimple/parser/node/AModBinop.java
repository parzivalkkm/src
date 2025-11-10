// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AModBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TMod, Node, Switch

public final class AModBinop extends PBinop
{

    public AModBinop()
    {
    }

    public AModBinop(TMod _mod_)
    {
        setMod(_mod_);
    }

    public Object clone()
    {
        return new AModBinop((TMod)cloneNode(_mod_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAModBinop(this);
    }

    public TMod getMod()
    {
        return _mod_;
    }

    public void setMod(TMod node)
    {
        if(_mod_ != null)
            _mod_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _mod_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_mod_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_mod_ == child)
        {
            _mod_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_mod_ == oldChild)
        {
            setMod((TMod)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TMod _mod_;
}
