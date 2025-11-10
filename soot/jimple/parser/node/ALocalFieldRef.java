// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ALocalFieldRef.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFieldRef, PLocalName, TDot, PFieldSignature, 
//            Node, Switch

public final class ALocalFieldRef extends PFieldRef
{

    public ALocalFieldRef()
    {
    }

    public ALocalFieldRef(PLocalName _localName_, TDot _dot_, PFieldSignature _fieldSignature_)
    {
        setLocalName(_localName_);
        setDot(_dot_);
        setFieldSignature(_fieldSignature_);
    }

    public Object clone()
    {
        return new ALocalFieldRef((PLocalName)cloneNode(_localName_), (TDot)cloneNode(_dot_), (PFieldSignature)cloneNode(_fieldSignature_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseALocalFieldRef(this);
    }

    public PLocalName getLocalName()
    {
        return _localName_;
    }

    public void setLocalName(PLocalName node)
    {
        if(_localName_ != null)
            _localName_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _localName_ = node;
    }

    public TDot getDot()
    {
        return _dot_;
    }

    public void setDot(TDot node)
    {
        if(_dot_ != null)
            _dot_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _dot_ = node;
    }

    public PFieldSignature getFieldSignature()
    {
        return _fieldSignature_;
    }

    public void setFieldSignature(PFieldSignature node)
    {
        if(_fieldSignature_ != null)
            _fieldSignature_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fieldSignature_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_localName_)))).append(toString(((Node) (_dot_)))).append(toString(((Node) (_fieldSignature_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_localName_ == child)
        {
            _localName_ = null;
            return;
        }
        if(_dot_ == child)
        {
            _dot_ = null;
            return;
        }
        if(_fieldSignature_ == child)
        {
            _fieldSignature_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_localName_ == oldChild)
        {
            setLocalName((PLocalName)newChild);
            return;
        }
        if(_dot_ == oldChild)
        {
            setDot((TDot)newChild);
            return;
        }
        if(_fieldSignature_ == oldChild)
        {
            setFieldSignature((PFieldSignature)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PLocalName _localName_;
    private TDot _dot_;
    private PFieldSignature _fieldSignature_;
}
