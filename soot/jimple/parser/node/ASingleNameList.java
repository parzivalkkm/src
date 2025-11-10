// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASingleNameList.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNameList, PName, Node, Switch

public final class ASingleNameList extends PNameList
{

    public ASingleNameList()
    {
    }

    public ASingleNameList(PName _name_)
    {
        setName(_name_);
    }

    public Object clone()
    {
        return new ASingleNameList((PName)cloneNode(_name_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseASingleNameList(this);
    }

    public PName getName()
    {
        return _name_;
    }

    public void setName(PName node)
    {
        if(_name_ != null)
            _name_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _name_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_name_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_name_ == child)
        {
            _name_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_name_ == oldChild)
        {
            setName((PName)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PName _name_;
}
