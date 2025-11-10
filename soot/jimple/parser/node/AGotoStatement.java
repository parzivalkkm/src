// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AGotoStatement.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PStatement, PGotoStmt, Node, Switch

public final class AGotoStatement extends PStatement
{

    public AGotoStatement()
    {
    }

    public AGotoStatement(PGotoStmt _gotoStmt_)
    {
        setGotoStmt(_gotoStmt_);
    }

    public Object clone()
    {
        return new AGotoStatement((PGotoStmt)cloneNode(_gotoStmt_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAGotoStatement(this);
    }

    public PGotoStmt getGotoStmt()
    {
        return _gotoStmt_;
    }

    public void setGotoStmt(PGotoStmt node)
    {
        if(_gotoStmt_ != null)
            _gotoStmt_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _gotoStmt_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_gotoStmt_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_gotoStmt_ == child)
        {
            _gotoStmt_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_gotoStmt_ == oldChild)
        {
            setGotoStmt((PGotoStmt)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PGotoStmt _gotoStmt_;
}
