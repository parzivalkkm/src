// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AUnopExpr.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PUnopExpr, PUnop, PImmediate, Node, 
//            Switch

public final class AUnopExpr extends PUnopExpr
{

    public AUnopExpr()
    {
    }

    public AUnopExpr(PUnop _unop_, PImmediate _immediate_)
    {
        setUnop(_unop_);
        setImmediate(_immediate_);
    }

    public Object clone()
    {
        return new AUnopExpr((PUnop)cloneNode(_unop_), (PImmediate)cloneNode(_immediate_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAUnopExpr(this);
    }

    public PUnop getUnop()
    {
        return _unop_;
    }

    public void setUnop(PUnop node)
    {
        if(_unop_ != null)
            _unop_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _unop_ = node;
    }

    public PImmediate getImmediate()
    {
        return _immediate_;
    }

    public void setImmediate(PImmediate node)
    {
        if(_immediate_ != null)
            _immediate_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _immediate_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_unop_)))).append(toString(((Node) (_immediate_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_unop_ == child)
        {
            _unop_ = null;
            return;
        }
        if(_immediate_ == child)
        {
            _immediate_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_unop_ == oldChild)
        {
            setUnop((PUnop)newChild);
            return;
        }
        if(_immediate_ == oldChild)
        {
            setImmediate((PImmediate)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PUnop _unop_;
    private PImmediate _immediate_;
}
