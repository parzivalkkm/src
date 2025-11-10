// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AReferenceVariable.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PVariable, PReference, Node, Switch

public final class AReferenceVariable extends PVariable
{

    public AReferenceVariable()
    {
    }

    public AReferenceVariable(PReference _reference_)
    {
        setReference(_reference_);
    }

    public Object clone()
    {
        return new AReferenceVariable((PReference)cloneNode(_reference_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAReferenceVariable(this);
    }

    public PReference getReference()
    {
        return _reference_;
    }

    public void setReference(PReference node)
    {
        if(_reference_ != null)
            _reference_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _reference_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_reference_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_reference_ == child)
        {
            _reference_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_reference_ == oldChild)
        {
            setReference((PReference)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PReference _reference_;
}
