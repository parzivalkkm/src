// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ADeclaration.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PDeclaration, PJimpleType, PLocalNameList, TSemicolon, 
//            Node, Switch

public final class ADeclaration extends PDeclaration
{

    public ADeclaration()
    {
    }

    public ADeclaration(PJimpleType _jimpleType_, PLocalNameList _localNameList_, TSemicolon _semicolon_)
    {
        setJimpleType(_jimpleType_);
        setLocalNameList(_localNameList_);
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new ADeclaration((PJimpleType)cloneNode(_jimpleType_), (PLocalNameList)cloneNode(_localNameList_), (TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseADeclaration(this);
    }

    public PJimpleType getJimpleType()
    {
        return _jimpleType_;
    }

    public void setJimpleType(PJimpleType node)
    {
        if(_jimpleType_ != null)
            _jimpleType_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _jimpleType_ = node;
    }

    public PLocalNameList getLocalNameList()
    {
        return _localNameList_;
    }

    public void setLocalNameList(PLocalNameList node)
    {
        if(_localNameList_ != null)
            _localNameList_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _localNameList_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_jimpleType_)))).append(toString(((Node) (_localNameList_)))).append(toString(((Node) (_semicolon_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_jimpleType_ == child)
        {
            _jimpleType_ = null;
            return;
        }
        if(_localNameList_ == child)
        {
            _localNameList_ = null;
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
        if(_jimpleType_ == oldChild)
        {
            setJimpleType((PJimpleType)newChild);
            return;
        }
        if(_localNameList_ == oldChild)
        {
            setLocalNameList((PLocalNameList)newChild);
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

    private PJimpleType _jimpleType_;
    private PLocalNameList _localNameList_;
    private TSemicolon _semicolon_;
}
