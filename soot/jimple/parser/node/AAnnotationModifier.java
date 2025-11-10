// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AAnnotationModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TAnnotation, Node, Switch

public final class AAnnotationModifier extends PModifier
{

    public AAnnotationModifier()
    {
    }

    public AAnnotationModifier(TAnnotation _annotation_)
    {
        setAnnotation(_annotation_);
    }

    public Object clone()
    {
        return new AAnnotationModifier((TAnnotation)cloneNode(_annotation_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAAnnotationModifier(this);
    }

    public TAnnotation getAnnotation()
    {
        return _annotation_;
    }

    public void setAnnotation(TAnnotation node)
    {
        if(_annotation_ != null)
            _annotation_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _annotation_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_annotation_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_annotation_ == child)
        {
            _annotation_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_annotation_ == oldChild)
        {
            setAnnotation((TAnnotation)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TAnnotation _annotation_;
}
