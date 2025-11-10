// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AClassFileType.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFileType, TClass, Node, Switch

public final class AClassFileType extends PFileType
{

    public AClassFileType()
    {
    }

    public AClassFileType(TClass _theclass_)
    {
        setTheclass(_theclass_);
    }

    public Object clone()
    {
        return new AClassFileType((TClass)cloneNode(_theclass_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAClassFileType(this);
    }

    public TClass getTheclass()
    {
        return _theclass_;
    }

    public void setTheclass(TClass node)
    {
        if(_theclass_ != null)
            _theclass_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _theclass_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_theclass_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_theclass_ == child)
        {
            _theclass_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_theclass_ == oldChild)
        {
            setTheclass((TClass)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TClass _theclass_;
}
