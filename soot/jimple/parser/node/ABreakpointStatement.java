// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ABreakpointStatement.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PStatement, TBreakpoint, TSemicolon, Node, 
//            Switch

public final class ABreakpointStatement extends PStatement
{

    public ABreakpointStatement()
    {
    }

    public ABreakpointStatement(TBreakpoint _breakpoint_, TSemicolon _semicolon_)
    {
        setBreakpoint(_breakpoint_);
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new ABreakpointStatement((TBreakpoint)cloneNode(_breakpoint_), (TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseABreakpointStatement(this);
    }

    public TBreakpoint getBreakpoint()
    {
        return _breakpoint_;
    }

    public void setBreakpoint(TBreakpoint node)
    {
        if(_breakpoint_ != null)
            _breakpoint_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _breakpoint_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_breakpoint_)))).append(toString(((Node) (_semicolon_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_breakpoint_ == child)
        {
            _breakpoint_ = null;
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
        if(_breakpoint_ == oldChild)
        {
            setBreakpoint((TBreakpoint)newChild);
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

    private TBreakpoint _breakpoint_;
    private TSemicolon _semicolon_;
}
