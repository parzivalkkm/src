// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AShrBinop.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBinop, TShr, Node, Switch

public final class AShrBinop extends PBinop
{

    public AShrBinop()
    {
    }

    public AShrBinop(TShr _shr_)
    {
        setShr(_shr_);
    }

    public Object clone()
    {
        return new AShrBinop((TShr)cloneNode(_shr_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAShrBinop(this);
    }

    public TShr getShr()
    {
        return _shr_;
    }

    public void setShr(TShr node)
    {
        if(_shr_ != null)
            _shr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _shr_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_shr_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_shr_ == child)
        {
            _shr_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_shr_ == oldChild)
        {
            setShr((TShr)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TShr _shr_;
}
