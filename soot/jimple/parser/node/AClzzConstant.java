// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AClzzConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PConstant, TClass, TStringConstant, Node, 
//            Switch

public final class AClzzConstant extends PConstant
{

    public AClzzConstant()
    {
    }

    public AClzzConstant(TClass _id_, TStringConstant _stringConstant_)
    {
        setId(_id_);
        setStringConstant(_stringConstant_);
    }

    public Object clone()
    {
        return new AClzzConstant((TClass)cloneNode(_id_), (TStringConstant)cloneNode(_stringConstant_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAClzzConstant(this);
    }

    public TClass getId()
    {
        return _id_;
    }

    public void setId(TClass node)
    {
        if(_id_ != null)
            _id_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _id_ = node;
    }

    public TStringConstant getStringConstant()
    {
        return _stringConstant_;
    }

    public void setStringConstant(TStringConstant node)
    {
        if(_stringConstant_ != null)
            _stringConstant_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _stringConstant_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_id_)))).append(toString(((Node) (_stringConstant_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_id_ == child)
        {
            _id_ = null;
            return;
        }
        if(_stringConstant_ == child)
        {
            _stringConstant_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_id_ == oldChild)
        {
            setId((TClass)newChild);
            return;
        }
        if(_stringConstant_ == oldChild)
        {
            setStringConstant((TStringConstant)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TClass _id_;
    private TStringConstant _stringConstant_;
}
