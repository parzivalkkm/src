// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AClassNameSingleClassNameList.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PClassNameList, PClassName, Node, Switch

public final class AClassNameSingleClassNameList extends PClassNameList
{

    public AClassNameSingleClassNameList()
    {
    }

    public AClassNameSingleClassNameList(PClassName _className_)
    {
        setClassName(_className_);
    }

    public Object clone()
    {
        return new AClassNameSingleClassNameList((PClassName)cloneNode(_className_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAClassNameSingleClassNameList(this);
    }

    public PClassName getClassName()
    {
        return _className_;
    }

    public void setClassName(PClassName node)
    {
        if(_className_ != null)
            _className_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _className_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_className_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_className_ == child)
        {
            _className_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_className_ == oldChild)
        {
            setClassName((PClassName)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PClassName _className_;
}
