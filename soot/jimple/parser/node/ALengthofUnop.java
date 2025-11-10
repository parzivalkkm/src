// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ALengthofUnop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PUnop, TLengthof, Node, Switch

public final class ALengthofUnop extends PUnop
{

    public ALengthofUnop()
    {
    }

    public ALengthofUnop(TLengthof _lengthof_)
    {
        setLengthof(_lengthof_);
    }

    public Object clone()
    {
        return new ALengthofUnop((TLengthof)cloneNode(_lengthof_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseALengthofUnop(this);
    }

    public TLengthof getLengthof()
    {
        return _lengthof_;
    }

    public void setLengthof(TLengthof node)
    {
        if(_lengthof_ != null)
            _lengthof_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lengthof_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_lengthof_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lengthof_ == child)
        {
            _lengthof_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_lengthof_ == oldChild)
        {
            setLengthof((TLengthof)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TLengthof _lengthof_;
}
