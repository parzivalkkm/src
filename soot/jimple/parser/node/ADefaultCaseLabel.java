// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ADefaultCaseLabel.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PCaseLabel, TDefault, Node, Switch

public final class ADefaultCaseLabel extends PCaseLabel
{

    public ADefaultCaseLabel()
    {
    }

    public ADefaultCaseLabel(TDefault _default_)
    {
        setDefault(_default_);
    }

    public Object clone()
    {
        return new ADefaultCaseLabel((TDefault)cloneNode(_default_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseADefaultCaseLabel(this);
    }

    public TDefault getDefault()
    {
        return _default_;
    }

    public void setDefault(TDefault node)
    {
        if(_default_ != null)
            _default_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _default_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_default_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_default_ == child)
        {
            _default_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_default_ == oldChild)
        {
            setDefault((TDefault)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TDefault _default_;
}
