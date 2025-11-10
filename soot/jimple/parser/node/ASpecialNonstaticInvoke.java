// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASpecialNonstaticInvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNonstaticInvoke, TSpecialinvoke, Node, Switch

public final class ASpecialNonstaticInvoke extends PNonstaticInvoke
{

    public ASpecialNonstaticInvoke()
    {
    }

    public ASpecialNonstaticInvoke(TSpecialinvoke _specialinvoke_)
    {
        setSpecialinvoke(_specialinvoke_);
    }

    public Object clone()
    {
        return new ASpecialNonstaticInvoke((TSpecialinvoke)cloneNode(_specialinvoke_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseASpecialNonstaticInvoke(this);
    }

    public TSpecialinvoke getSpecialinvoke()
    {
        return _specialinvoke_;
    }

    public void setSpecialinvoke(TSpecialinvoke node)
    {
        if(_specialinvoke_ != null)
            _specialinvoke_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _specialinvoke_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_specialinvoke_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_specialinvoke_ == child)
        {
            _specialinvoke_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_specialinvoke_ == oldChild)
        {
            setSpecialinvoke((TSpecialinvoke)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TSpecialinvoke _specialinvoke_;
}
