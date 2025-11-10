// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AInterfaceNonstaticInvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNonstaticInvoke, TInterfaceinvoke, Node, Switch

public final class AInterfaceNonstaticInvoke extends PNonstaticInvoke
{

    public AInterfaceNonstaticInvoke()
    {
    }

    public AInterfaceNonstaticInvoke(TInterfaceinvoke _interfaceinvoke_)
    {
        setInterfaceinvoke(_interfaceinvoke_);
    }

    public Object clone()
    {
        return new AInterfaceNonstaticInvoke((TInterfaceinvoke)cloneNode(_interfaceinvoke_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAInterfaceNonstaticInvoke(this);
    }

    public TInterfaceinvoke getInterfaceinvoke()
    {
        return _interfaceinvoke_;
    }

    public void setInterfaceinvoke(TInterfaceinvoke node)
    {
        if(_interfaceinvoke_ != null)
            _interfaceinvoke_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _interfaceinvoke_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_interfaceinvoke_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_interfaceinvoke_ == child)
        {
            _interfaceinvoke_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_interfaceinvoke_ == oldChild)
        {
            setInterfaceinvoke((TInterfaceinvoke)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TInterfaceinvoke _interfaceinvoke_;
}
