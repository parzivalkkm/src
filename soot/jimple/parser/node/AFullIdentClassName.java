// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFullIdentClassName.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PClassName, TFullIdentifier, Node, Switch

public final class AFullIdentClassName extends PClassName
{

    public AFullIdentClassName()
    {
    }

    public AFullIdentClassName(TFullIdentifier _fullIdentifier_)
    {
        setFullIdentifier(_fullIdentifier_);
    }

    public Object clone()
    {
        return new AFullIdentClassName((TFullIdentifier)cloneNode(_fullIdentifier_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFullIdentClassName(this);
    }

    public TFullIdentifier getFullIdentifier()
    {
        return _fullIdentifier_;
    }

    public void setFullIdentifier(TFullIdentifier node)
    {
        if(_fullIdentifier_ != null)
            _fullIdentifier_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _fullIdentifier_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_fullIdentifier_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_fullIdentifier_ == child)
        {
            _fullIdentifier_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_fullIdentifier_ == oldChild)
        {
            setFullIdentifier((TFullIdentifier)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TFullIdentifier _fullIdentifier_;
}
