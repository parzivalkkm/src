// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   APublicModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TPublic, Node, Switch

public final class APublicModifier extends PModifier
{

    public APublicModifier()
    {
    }

    public APublicModifier(TPublic _public_)
    {
        setPublic(_public_);
    }

    public Object clone()
    {
        return new APublicModifier((TPublic)cloneNode(_public_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAPublicModifier(this);
    }

    public TPublic getPublic()
    {
        return _public_;
    }

    public void setPublic(TPublic node)
    {
        if(_public_ != null)
            _public_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _public_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_public_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_public_ == child)
        {
            _public_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_public_ == oldChild)
        {
            setPublic((TPublic)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TPublic _public_;
}
