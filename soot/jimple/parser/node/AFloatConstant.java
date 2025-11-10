// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AFloatConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PConstant, TMinus, TFloatConstant, Node, 
//            Switch

public final class AFloatConstant extends PConstant
{

    public AFloatConstant()
    {
    }

    public AFloatConstant(TMinus _minus_, TFloatConstant _floatConstant_)
    {
        setMinus(_minus_);
        setFloatConstant(_floatConstant_);
    }

    public Object clone()
    {
        return new AFloatConstant((TMinus)cloneNode(_minus_), (TFloatConstant)cloneNode(_floatConstant_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAFloatConstant(this);
    }

    public TMinus getMinus()
    {
        return _minus_;
    }

    public void setMinus(TMinus node)
    {
        if(_minus_ != null)
            _minus_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _minus_ = node;
    }

    public TFloatConstant getFloatConstant()
    {
        return _floatConstant_;
    }

    public void setFloatConstant(TFloatConstant node)
    {
        if(_floatConstant_ != null)
            _floatConstant_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _floatConstant_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_minus_)))).append(toString(((Node) (_floatConstant_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_minus_ == child)
        {
            _minus_ = null;
            return;
        }
        if(_floatConstant_ == child)
        {
            _floatConstant_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_minus_ == oldChild)
        {
            setMinus((TMinus)newChild);
            return;
        }
        if(_floatConstant_ == oldChild)
        {
            setFloatConstant((TFloatConstant)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TMinus _minus_;
    private TFloatConstant _floatConstant_;
}
