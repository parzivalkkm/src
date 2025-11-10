// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AMultiNameList.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PNameList, PName, TComma, Node, 
//            Switch

public final class AMultiNameList extends PNameList
{

    public AMultiNameList()
    {
    }

    public AMultiNameList(PName _name_, TComma _comma_, PNameList _nameList_)
    {
        setName(_name_);
        setComma(_comma_);
        setNameList(_nameList_);
    }

    public Object clone()
    {
        return new AMultiNameList((PName)cloneNode(_name_), (TComma)cloneNode(_comma_), (PNameList)cloneNode(_nameList_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAMultiNameList(this);
    }

    public PName getName()
    {
        return _name_;
    }

    public void setName(PName node)
    {
        if(_name_ != null)
            _name_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _name_ = node;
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

    public PNameList getNameList()
    {
        return _nameList_;
    }

    public void setNameList(PNameList node)
    {
        if(_nameList_ != null)
            _nameList_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _nameList_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_name_)))).append(toString(((Node) (_comma_)))).append(toString(((Node) (_nameList_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_name_ == child)
        {
            _name_ = null;
            return;
        }
        if(_comma_ == child)
        {
            _comma_ = null;
            return;
        }
        if(_nameList_ == child)
        {
            _nameList_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_name_ == oldChild)
        {
            setName((PName)newChild);
            return;
        }
        if(_comma_ == oldChild)
        {
            setComma((TComma)newChild);
            return;
        }
        if(_nameList_ == oldChild)
        {
            setNameList((PNameList)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PName _name_;
    private TComma _comma_;
    private PNameList _nameList_;
}
