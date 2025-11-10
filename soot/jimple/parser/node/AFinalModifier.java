// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFinalModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TFinal, Node, Switch

public final class AFinalModifier extends PModifier
{

    public AFinalModifier()
    {
    }

    public AFinalModifier(TFinal _final_)
    {
        setFinal(_final_);
    }

    public Object clone()
    {
        return new AFinalModifier((TFinal)cloneNode(_final_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFinalModifier(this);
    }

    public TFinal getFinal()
    {
        return _final_;
    }

    public void setFinal(TFinal node)
    {
        if(_final_ != null)
            _final_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _final_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_final_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_final_ == child)
        {
            _final_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_final_ == oldChild)
        {
            setFinal((TFinal)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TFinal _final_;
}
