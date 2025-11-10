// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AIdentityStatement.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PStatement, PLocalName, TColonEquals, TAtIdentifier, 
//            PType, TSemicolon, Node, Switch

public final class AIdentityStatement extends PStatement
{

    public AIdentityStatement()
    {
    }

    public AIdentityStatement(PLocalName _localName_, TColonEquals _colonEquals_, TAtIdentifier _atIdentifier_, PType _type_, TSemicolon _semicolon_)
    {
        setLocalName(_localName_);
        setColonEquals(_colonEquals_);
        setAtIdentifier(_atIdentifier_);
        setType(_type_);
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new AIdentityStatement((PLocalName)cloneNode(_localName_), (TColonEquals)cloneNode(_colonEquals_), (TAtIdentifier)cloneNode(_atIdentifier_), (PType)cloneNode(_type_), (TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseAIdentityStatement(this);
    }

    public PLocalName getLocalName()
    {
        return _localName_;
    }

    public void setLocalName(PLocalName node)
    {
        if(_localName_ != null)
            _localName_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _localName_ = node;
    }

    public TColonEquals getColonEquals()
    {
        return _colonEquals_;
    }

    public void setColonEquals(TColonEquals node)
    {
        if(_colonEquals_ != null)
            _colonEquals_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _colonEquals_ = node;
    }

    public TAtIdentifier getAtIdentifier()
    {
        return _atIdentifier_;
    }

    public void setAtIdentifier(TAtIdentifier node)
    {
        if(_atIdentifier_ != null)
            _atIdentifier_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _atIdentifier_ = node;
    }

    public PType getType()
    {
        return _type_;
    }

    public void setType(PType node)
    {
        if(_type_ != null)
            _type_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _type_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_localName_)))).append(toString(((Node) (_colonEquals_)))).append(toString(((Node) (_atIdentifier_)))).append(toString(((Node) (_type_)))).append(toString(((Node) (_semicolon_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_localName_ == child)
        {
            _localName_ = null;
            return;
        }
        if(_colonEquals_ == child)
        {
            _colonEquals_ = null;
            return;
        }
        if(_atIdentifier_ == child)
        {
            _atIdentifier_ = null;
            return;
        }
        if(_type_ == child)
        {
            _type_ = null;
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
        if(_localName_ == oldChild)
        {
            setLocalName((PLocalName)newChild);
            return;
        }
        if(_colonEquals_ == oldChild)
        {
            setColonEquals((TColonEquals)newChild);
            return;
        }
        if(_atIdentifier_ == oldChild)
        {
            setAtIdentifier((TAtIdentifier)newChild);
            return;
        }
        if(_type_ == oldChild)
        {
            setType((PType)newChild);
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

    private PLocalName _localName_;
    private TColonEquals _colonEquals_;
    private TAtIdentifier _atIdentifier_;
    private PType _type_;
    private TSemicolon _semicolon_;
}
