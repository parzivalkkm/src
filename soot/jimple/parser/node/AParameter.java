// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AParameter.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PParameter, PNonvoidType, Node, Switch

public final class AParameter extends PParameter
{

    public AParameter()
    {
    }

    public AParameter(PNonvoidType _nonvoidType_)
    {
        setNonvoidType(_nonvoidType_);
    }

    public Object clone()
    {
        return new AParameter((PNonvoidType)cloneNode(_nonvoidType_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAParameter(this);
    }

    public PNonvoidType getNonvoidType()
    {
        return _nonvoidType_;
    }

    public void setNonvoidType(PNonvoidType node)
    {
        if(_nonvoidType_ != null)
            _nonvoidType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _nonvoidType_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_nonvoidType_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_nonvoidType_ == child)
        {
            _nonvoidType_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_nonvoidType_ == oldChild)
        {
            setNonvoidType((PNonvoidType)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PNonvoidType _nonvoidType_;
}
