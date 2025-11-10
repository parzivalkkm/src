// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AQuotedClassName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PClassName, TQuotedName, Node, Switch

public final class AQuotedClassName extends PClassName
{

    public AQuotedClassName()
    {
    }

    public AQuotedClassName(TQuotedName _quotedName_)
    {
        setQuotedName(_quotedName_);
    }

    public Object clone()
    {
        return new AQuotedClassName((TQuotedName)cloneNode(_quotedName_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAQuotedClassName(this);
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

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_quotedName_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_quotedName_ == child)
        {
            _quotedName_ = null;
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
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TQuotedName _quotedName_;
}
