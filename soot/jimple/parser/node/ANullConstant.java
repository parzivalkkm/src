// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ANullConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PConstant, TNull, Node, Switch

public final class ANullConstant extends PConstant
{

    public ANullConstant()
    {
    }

    public ANullConstant(TNull _null_)
    {
        setNull(_null_);
    }

    public Object clone()
    {
        return new ANullConstant((TNull)cloneNode(_null_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseANullConstant(this);
    }

    public TNull getNull()
    {
        return _null_;
    }

    public void setNull(TNull node)
    {
        if(_null_ != null)
            _null_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _null_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_null_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_null_ == child)
        {
            _null_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_null_ == oldChild)
        {
            setNull((TNull)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TNull _null_;
}
