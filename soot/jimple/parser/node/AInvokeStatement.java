// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AInvokeStatement.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PStatement, PInvokeExpr, TSemicolon, Node, 
//            Switch

public final class AInvokeStatement extends PStatement
{

    public AInvokeStatement()
    {
    }

    public AInvokeStatement(PInvokeExpr _invokeExpr_, TSemicolon _semicolon_)
    {
        setInvokeExpr(_invokeExpr_);
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new AInvokeStatement((PInvokeExpr)cloneNode(_invokeExpr_), (TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAInvokeStatement(this);
    }

    public PInvokeExpr getInvokeExpr()
    {
        return _invokeExpr_;
    }

    public void setInvokeExpr(PInvokeExpr node)
    {
        if(_invokeExpr_ != null)
            _invokeExpr_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _invokeExpr_ = node;
    }

    public TSemicolon getSemicolon()
    {
        return _semicolon_;
    }

    public void setSemicolon(TSemicolon node)
    {
        if(_semicolon_ != null)
            _semicolon_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _semicolon_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_invokeExpr_)))).append(toString(((Node) (_semicolon_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_invokeExpr_ == child)
        {
            _invokeExpr_ = null;
            return;
        }
        if(_semicolon_ == child)
        {
            _semicolon_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_invokeExpr_ == oldChild)
        {
            setInvokeExpr((PInvokeExpr)newChild);
            return;
        }
        if(_semicolon_ == oldChild)
        {
            setSemicolon((TSemicolon)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PInvokeExpr _invokeExpr_;
    private TSemicolon _semicolon_;
}
