// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ACmpleBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TCmple, Node, Switch

public final class ACmpleBinop extends PBinop
{

    public ACmpleBinop()
    {
    }

    public ACmpleBinop(TCmple _cmple_)
    {
        setCmple(_cmple_);
    }

    public Object clone()
    {
        return new ACmpleBinop((TCmple)cloneNode(_cmple_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseACmpleBinop(this);
    }

    public TCmple getCmple()
    {
        return _cmple_;
    }

    public void setCmple(TCmple node)
    {
        if(_cmple_ != null)
            _cmple_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _cmple_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_cmple_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_cmple_ == child)
        {
            _cmple_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_cmple_ == oldChild)
        {
            setCmple((TCmple)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TCmple _cmple_;
}
