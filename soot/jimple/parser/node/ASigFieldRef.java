// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASigFieldRef.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PFieldRef, PFieldSignature, Node, Switch

public final class ASigFieldRef extends PFieldRef
{

    public ASigFieldRef()
    {
    }

    public ASigFieldRef(PFieldSignature _fieldSignature_)
    {
        setFieldSignature(_fieldSignature_);
    }

    public Object clone()
    {
        return new ASigFieldRef((PFieldSignature)cloneNode(_fieldSignature_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseASigFieldRef(this);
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
        return (new StringBuilder()).append("").append(toString(((Node) (_fieldSignature_)))).toString();
    }

    void removeChild(Node child)
    {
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
        if(_fieldSignature_ == oldChild)
        {
            setFieldSignature((PFieldSignature)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PFieldSignature _fieldSignature_;
}
