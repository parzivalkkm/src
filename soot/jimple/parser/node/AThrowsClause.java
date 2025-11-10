// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AThrowsClause.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PThrowsClause, TThrows, PClassNameList, Node, 
//            Switch

public final class AThrowsClause extends PThrowsClause
{

    public AThrowsClause()
    {
    }

    public AThrowsClause(TThrows _throws_, PClassNameList _classNameList_)
    {
        setThrows(_throws_);
        setClassNameList(_classNameList_);
    }

    public Object clone()
    {
        return new AThrowsClause((TThrows)cloneNode(_throws_), (PClassNameList)cloneNode(_classNameList_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAThrowsClause(this);
    }

    public TThrows getThrows()
    {
        return _throws_;
    }

    public void setThrows(TThrows node)
    {
        if(_throws_ != null)
            _throws_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _throws_ = node;
    }

    public PClassNameList getClassNameList()
    {
        return _classNameList_;
    }

    public void setClassNameList(PClassNameList node)
    {
        if(_classNameList_ != null)
            _classNameList_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _classNameList_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_throws_)))).append(toString(((Node) (_classNameList_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_throws_ == child)
        {
            _throws_ = null;
            return;
        }
        if(_classNameList_ == child)
        {
            _classNameList_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_throws_ == oldChild)
        {
            setThrows((TThrows)newChild);
            return;
        }
        if(_classNameList_ == oldChild)
        {
            setClassNameList((PClassNameList)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TThrows _throws_;
    private PClassNameList _classNameList_;
}
