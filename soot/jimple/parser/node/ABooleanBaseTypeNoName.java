// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ABooleanBaseTypeNoName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PBaseTypeNoName, TBoolean, Node, Switch

public final class ABooleanBaseTypeNoName extends PBaseTypeNoName
{

    public ABooleanBaseTypeNoName()
    {
    }

    public ABooleanBaseTypeNoName(TBoolean _boolean_)
    {
        setBoolean(_boolean_);
    }

    public Object clone()
    {
        return new ABooleanBaseTypeNoName((TBoolean)cloneNode(_boolean_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseABooleanBaseTypeNoName(this);
    }

    public TBoolean getBoolean()
    {
        return _boolean_;
    }

    public void setBoolean(TBoolean node)
    {
        if(_boolean_ != null)
            _boolean_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _boolean_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_boolean_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_boolean_ == child)
        {
            _boolean_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_boolean_ == oldChild)
        {
            setBoolean((TBoolean)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TBoolean _boolean_;
}
