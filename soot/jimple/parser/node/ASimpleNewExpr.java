// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASimpleNewExpr.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNewExpr, TNew, PBaseType, Node, 
//            Switch

public final class ASimpleNewExpr extends PNewExpr
{

    public ASimpleNewExpr()
    {
    }

    public ASimpleNewExpr(TNew _new_, PBaseType _baseType_)
    {
        setNew(_new_);
        setBaseType(_baseType_);
    }

    public Object clone()
    {
        return new ASimpleNewExpr((TNew)cloneNode(_new_), (PBaseType)cloneNode(_baseType_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseASimpleNewExpr(this);
    }

    public TNew getNew()
    {
        return _new_;
    }

    public void setNew(TNew node)
    {
        if(_new_ != null)
            _new_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _new_ = node;
    }

    public PBaseType getBaseType()
    {
        return _baseType_;
    }

    public void setBaseType(PBaseType node)
    {
        if(_baseType_ != null)
            _baseType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _baseType_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_new_)))).append(toString(((Node) (_baseType_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_new_ == child)
        {
            _new_ = null;
            return;
        }
        if(_baseType_ == child)
        {
            _baseType_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_new_ == oldChild)
        {
            setNew((TNew)newChild);
            return;
        }
        if(_baseType_ == oldChild)
        {
            setBaseType((PBaseType)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TNew _new_;
    private PBaseType _baseType_;
}
