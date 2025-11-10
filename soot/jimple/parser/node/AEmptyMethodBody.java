// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AEmptyMethodBody.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PMethodBody, TSemicolon, Node, Switch

public final class AEmptyMethodBody extends PMethodBody
{

    public AEmptyMethodBody()
    {
    }

    public AEmptyMethodBody(TSemicolon _semicolon_)
    {
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new AEmptyMethodBody((TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAEmptyMethodBody(this);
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
        return (new StringBuilder()).append("").append(toString(((Node) (_semicolon_)))).toString();
    }

    void removeChild(Node child)
    {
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
        if(_semicolon_ == oldChild)
        {
            setSemicolon((TSemicolon)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TSemicolon _semicolon_;
}
