// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AImmediateExpression.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PExpression, PImmediate, Node, Switch

public final class AImmediateExpression extends PExpression
{

    public AImmediateExpression()
    {
    }

    public AImmediateExpression(PImmediate _immediate_)
    {
        setImmediate(_immediate_);
    }

    public Object clone()
    {
        return new AImmediateExpression((PImmediate)cloneNode(_immediate_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAImmediateExpression(this);
    }

    public PImmediate getImmediate()
    {
        return _immediate_;
    }

    public void setImmediate(PImmediate node)
    {
        if(_immediate_ != null)
            _immediate_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _immediate_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_immediate_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_immediate_ == child)
        {
            _immediate_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_immediate_ == oldChild)
        {
            setImmediate((PImmediate)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PImmediate _immediate_;
}
