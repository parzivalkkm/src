// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AAbstractModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TAbstract, Node, Switch

public final class AAbstractModifier extends PModifier
{

    public AAbstractModifier()
    {
    }

    public AAbstractModifier(TAbstract _abstract_)
    {
        setAbstract(_abstract_);
    }

    public Object clone()
    {
        return new AAbstractModifier((TAbstract)cloneNode(_abstract_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAAbstractModifier(this);
    }

    public TAbstract getAbstract()
    {
        return _abstract_;
    }

    public void setAbstract(TAbstract node)
    {
        if(_abstract_ != null)
            _abstract_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _abstract_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_abstract_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_abstract_ == child)
        {
            _abstract_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_abstract_ == oldChild)
        {
            setAbstract((TAbstract)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TAbstract _abstract_;
}
