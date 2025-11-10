// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVirtualNonstaticInvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNonstaticInvoke, TVirtualinvoke, Node, Switch

public final class AVirtualNonstaticInvoke extends PNonstaticInvoke
{

    public AVirtualNonstaticInvoke()
    {
    }

    public AVirtualNonstaticInvoke(TVirtualinvoke _virtualinvoke_)
    {
        setVirtualinvoke(_virtualinvoke_);
    }

    public Object clone()
    {
        return new AVirtualNonstaticInvoke((TVirtualinvoke)cloneNode(_virtualinvoke_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAVirtualNonstaticInvoke(this);
    }

    public TVirtualinvoke getVirtualinvoke()
    {
        return _virtualinvoke_;
    }

    public void setVirtualinvoke(TVirtualinvoke node)
    {
        if(_virtualinvoke_ != null)
            _virtualinvoke_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _virtualinvoke_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_virtualinvoke_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_virtualinvoke_ == child)
        {
            _virtualinvoke_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_virtualinvoke_ == oldChild)
        {
            setVirtualinvoke((TVirtualinvoke)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TVirtualinvoke _virtualinvoke_;
}
