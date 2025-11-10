// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AClassNameMultiClassNameList.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PClassNameList, PClassName, TComma, Node, 
//            Switch

public final class AClassNameMultiClassNameList extends PClassNameList
{

    public AClassNameMultiClassNameList()
    {
    }

    public AClassNameMultiClassNameList(PClassName _className_, TComma _comma_, PClassNameList _classNameList_)
    {
        setClassName(_className_);
        setComma(_comma_);
        setClassNameList(_classNameList_);
    }

    public Object clone()
    {
        return new AClassNameMultiClassNameList((PClassName)cloneNode(_className_), (TComma)cloneNode(_comma_), (PClassNameList)cloneNode(_classNameList_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAClassNameMultiClassNameList(this);
    }

    public PClassName getClassName()
    {
        return _className_;
    }

    public void setClassName(PClassName node)
    {
        if(_className_ != null)
            _className_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _className_ = node;
    }

    public TComma getComma()
    {
        return _comma_;
    }

    public void setComma(TComma node)
    {
        if(_comma_ != null)
            _comma_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _comma_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_className_)))).append(toString(((Node) (_comma_)))).append(toString(((Node) (_classNameList_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_className_ == child)
        {
            _className_ = null;
            return;
        }
        if(_comma_ == child)
        {
            _comma_ = null;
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
        if(_className_ == oldChild)
        {
            setClassName((PClassName)newChild);
            return;
        }
        if(_comma_ == oldChild)
        {
            setComma((TComma)newChild);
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

    private PClassName _className_;
    private TComma _comma_;
    private PClassNameList _classNameList_;
}
