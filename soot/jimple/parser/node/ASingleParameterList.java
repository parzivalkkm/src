// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASingleParameterList.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PParameterList, PParameter, Node, Switch

public final class ASingleParameterList extends PParameterList
{

    public ASingleParameterList()
    {
    }

    public ASingleParameterList(PParameter _parameter_)
    {
        setParameter(_parameter_);
    }

    public Object clone()
    {
        return new ASingleParameterList((PParameter)cloneNode(_parameter_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseASingleParameterList(this);
    }

    public PParameter getParameter()
    {
        return _parameter_;
    }

    public void setParameter(PParameter node)
    {
        if(_parameter_ != null)
            _parameter_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _parameter_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_parameter_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_parameter_ == child)
        {
            _parameter_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_parameter_ == oldChild)
        {
            setParameter((PParameter)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PParameter _parameter_;
}
