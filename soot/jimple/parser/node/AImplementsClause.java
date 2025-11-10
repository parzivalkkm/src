// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AImplementsClause.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PImplementsClause, TImplements, PClassNameList, Node, 
//            Switch

public final class AImplementsClause extends PImplementsClause
{

    public AImplementsClause()
    {
    }

    public AImplementsClause(TImplements _implements_, PClassNameList _classNameList_)
    {
        setImplements(_implements_);
        setClassNameList(_classNameList_);
    }

    public Object clone()
    {
        return new AImplementsClause((TImplements)cloneNode(_implements_), (PClassNameList)cloneNode(_classNameList_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAImplementsClause(this);
    }

    public TImplements getImplements()
    {
        return _implements_;
    }

    public void setImplements(TImplements node)
    {
        if(_implements_ != null)
            _implements_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _implements_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_implements_)))).append(toString(((Node) (_classNameList_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_implements_ == child)
        {
            _implements_ = null;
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
        if(_implements_ == oldChild)
        {
            setImplements((TImplements)newChild);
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

    private TImplements _implements_;
    private PClassNameList _classNameList_;
}
