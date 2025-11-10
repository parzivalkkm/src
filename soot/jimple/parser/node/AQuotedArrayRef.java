// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AQuotedArrayRef.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PArrayRef, TQuotedName, PFixedArrayDescriptor, Node, 
//            Switch

public final class AQuotedArrayRef extends PArrayRef
{

    public AQuotedArrayRef()
    {
    }

    public AQuotedArrayRef(TQuotedName _quotedName_, PFixedArrayDescriptor _fixedArrayDescriptor_)
    {
        setQuotedName(_quotedName_);
        setFixedArrayDescriptor(_fixedArrayDescriptor_);
    }

    public Object clone()
    {
        return new AQuotedArrayRef((TQuotedName)cloneNode(_quotedName_), (PFixedArrayDescriptor)cloneNode(_fixedArrayDescriptor_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAQuotedArrayRef(this);
    }

    public TQuotedName getQuotedName()
    {
        return _quotedName_;
    }

    public void setQuotedName(TQuotedName node)
    {
        if(_quotedName_ != null)
            _quotedName_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _quotedName_ = node;
    }

    public PFixedArrayDescriptor getFixedArrayDescriptor()
    {
        return _fixedArrayDescriptor_;
    }

    public void setFixedArrayDescriptor(PFixedArrayDescriptor node)
    {
        if(_fixedArrayDescriptor_ != null)
            _fixedArrayDescriptor_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fixedArrayDescriptor_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_quotedName_)))).append(toString(((Node) (_fixedArrayDescriptor_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_quotedName_ == child)
        {
            _quotedName_ = null;
            return;
        }
        if(_fixedArrayDescriptor_ == child)
        {
            _fixedArrayDescriptor_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_quotedName_ == oldChild)
        {
            setQuotedName((TQuotedName)newChild);
            return;
        }
        if(_fixedArrayDescriptor_ == oldChild)
        {
            setFixedArrayDescriptor((PFixedArrayDescriptor)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TQuotedName _quotedName_;
    private PFixedArrayDescriptor _fixedArrayDescriptor_;
}
