// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ANegUnop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PUnop, TNeg, Node, Switch

public final class ANegUnop extends PUnop
{

    public ANegUnop()
    {
    }

    public ANegUnop(TNeg _neg_)
    {
        setNeg(_neg_);
    }

    public Object clone()
    {
        return new ANegUnop((TNeg)cloneNode(_neg_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseANegUnop(this);
    }

    public TNeg getNeg()
    {
        return _neg_;
    }

    public void setNeg(TNeg node)
    {
        if(_neg_ != null)
            _neg_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _neg_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_neg_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_neg_ == child)
        {
            _neg_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_neg_ == oldChild)
        {
            setNeg((TNeg)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TNeg _neg_;
}
