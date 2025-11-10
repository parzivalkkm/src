// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AIdentArrayRef.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PArrayRef, TIdentifier, PFixedArrayDescriptor, Node, 
//            Switch

public final class AIdentArrayRef extends PArrayRef
{

    public AIdentArrayRef()
    {
    }

    public AIdentArrayRef(TIdentifier _identifier_, PFixedArrayDescriptor _fixedArrayDescriptor_)
    {
        setIdentifier(_identifier_);
        setFixedArrayDescriptor(_fixedArrayDescriptor_);
    }

    public Object clone()
    {
        return new AIdentArrayRef((TIdentifier)cloneNode(_identifier_), (PFixedArrayDescriptor)cloneNode(_fixedArrayDescriptor_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAIdentArrayRef(this);
    }

    public TIdentifier getIdentifier()
    {
        return _identifier_;
    }

    public void setIdentifier(TIdentifier node)
    {
        if(_identifier_ != null)
            _identifier_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _identifier_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_identifier_)))).append(toString(((Node) (_fixedArrayDescriptor_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_identifier_ == child)
        {
            _identifier_ = null;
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
        if(_identifier_ == oldChild)
        {
            setIdentifier((TIdentifier)newChild);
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

    private TIdentifier _identifier_;
    private PFixedArrayDescriptor _fixedArrayDescriptor_;
}
