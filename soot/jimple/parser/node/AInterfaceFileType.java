// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AInterfaceFileType.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFileType, TInterface, Node, Switch

public final class AInterfaceFileType extends PFileType
{

    public AInterfaceFileType()
    {
    }

    public AInterfaceFileType(TInterface _interface_)
    {
        setInterface(_interface_);
    }

    public Object clone()
    {
        return new AInterfaceFileType((TInterface)cloneNode(_interface_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAInterfaceFileType(this);
    }

    public TInterface getInterface()
    {
        return _interface_;
    }

    public void setInterface(TInterface node)
    {
        if(_interface_ != null)
            _interface_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _interface_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_interface_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_interface_ == child)
        {
            _interface_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_interface_ == oldChild)
        {
            setInterface((TInterface)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TInterface _interface_;
}
