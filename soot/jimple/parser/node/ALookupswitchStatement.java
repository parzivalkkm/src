// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ALookupswitchStatement.java

package soot.jimple.parser.node;

import java.util.*;
import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PStatement, TLookupswitch, TLParen, PImmediate, 
//            TRParen, TLBrace, TRBrace, TSemicolon, 
//            PCaseStmt, Node, Switch

public final class ALookupswitchStatement extends PStatement
{

    public ALookupswitchStatement()
    {
        _caseStmt_ = new LinkedList();
    }

    public ALookupswitchStatement(TLookupswitch _lookupswitch_, TLParen _lParen_, PImmediate _immediate_, TRParen _rParen_, TLBrace _lBrace_, List _caseStmt_, TRBrace _rBrace_, 
            TSemicolon _semicolon_)
    {
        this._caseStmt_ = new LinkedList();
        setLookupswitch(_lookupswitch_);
        setLParen(_lParen_);
        setImmediate(_immediate_);
        setRParen(_rParen_);
        setLBrace(_lBrace_);
        setCaseStmt(_caseStmt_);
        setRBrace(_rBrace_);
        setSemicolon(_semicolon_);
    }

    public Object clone()
    {
        return new ALookupswitchStatement((TLookupswitch)cloneNode(_lookupswitch_), (TLParen)cloneNode(_lParen_), (PImmediate)cloneNode(_immediate_), (TRParen)cloneNode(_rParen_), (TLBrace)cloneNode(_lBrace_), cloneList(_caseStmt_), (TRBrace)cloneNode(_rBrace_), (TSemicolon)cloneNode(_semicolon_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseALookupswitchStatement(this);
    }

    public TLookupswitch getLookupswitch()
    {
        return _lookupswitch_;
    }

    public void setLookupswitch(TLookupswitch node)
    {
        if(_lookupswitch_ != null)
            _lookupswitch_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lookupswitch_ = node;
    }

    public TLParen getLParen()
    {
        return _lParen_;
    }

    public void setLParen(TLParen node)
    {
        if(_lParen_ != null)
            _lParen_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lParen_ = node;
    }

    public PImmediate getImmediate()
    {
        return _immediate_;
    }

    public void setImmediate(PImmediate node)
    {
        if(_immediate_ != null)
            _immediate_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _immediate_ = node;
    }

    public TRParen getRParen()
    {
        return _rParen_;
    }

    public void setRParen(TRParen node)
    {
        if(_rParen_ != null)
            _rParen_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _rParen_ = node;
    }

    public TLBrace getLBrace()
    {
        return _lBrace_;
    }

    public void setLBrace(TLBrace node)
    {
        if(_lBrace_ != null)
            _lBrace_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _lBrace_ = node;
    }

    public LinkedList getCaseStmt()
    {
        return _caseStmt_;
    }

    public void setCaseStmt(List list)
    {
        PCaseStmt e;
        for(Iterator iterator = _caseStmt_.iterator(); iterator.hasNext(); e.parent(null))
            e = (PCaseStmt)iterator.next();

        _caseStmt_.clear();
        PCaseStmt e;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); _caseStmt_.add(e))
        {
            Object obj_e = iterator1.next();
            e = (PCaseStmt)obj_e;
            if(e.parent() != null)
                e.parent().removeChild(e);
            e.parent(this);
        }

    }

    public TRBrace getRBrace()
    {
        return _rBrace_;
    }

    public void setRBrace(TRBrace node)
    {
        if(_rBrace_ != null)
            _rBrace_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _rBrace_ = node;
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
        return (new StringBuilder()).append("").append(toString(((Node) (_lookupswitch_)))).append(toString(((Node) (_lParen_)))).append(toString(((Node) (_immediate_)))).append(toString(((Node) (_rParen_)))).append(toString(((Node) (_lBrace_)))).append(toString(((List) (_caseStmt_)))).append(toString(((Node) (_rBrace_)))).append(toString(((Node) (_semicolon_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_lookupswitch_ == child)
        {
            _lookupswitch_ = null;
            return;
        }
        if(_lParen_ == child)
        {
            _lParen_ = null;
            return;
        }
        if(_immediate_ == child)
        {
            _immediate_ = null;
            return;
        }
        if(_rParen_ == child)
        {
            _rParen_ = null;
            return;
        }
        if(_lBrace_ == child)
        {
            _lBrace_ = null;
            return;
        }
        if(_caseStmt_.remove(child))
            return;
        if(_rBrace_ == child)
        {
            _rBrace_ = null;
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
        if(_lookupswitch_ == oldChild)
        {
            setLookupswitch((TLookupswitch)newChild);
            return;
        }
        if(_lParen_ == oldChild)
        {
            setLParen((TLParen)newChild);
            return;
        }
        if(_immediate_ == oldChild)
        {
            setImmediate((PImmediate)newChild);
            return;
        }
        if(_rParen_ == oldChild)
        {
            setRParen((TRParen)newChild);
            return;
        }
        if(_lBrace_ == oldChild)
        {
            setLBrace((TLBrace)newChild);
            return;
        }
        for(ListIterator i = _caseStmt_.listIterator(); i.hasNext();)
            if(i.next() == oldChild)
                if(newChild != null)
                {
                    i.set((PCaseStmt)newChild);
                    newChild.parent(this);
                    oldChild.parent(null);
                    return;
                } else
                {
                    i.remove();
                    oldChild.parent(null);
                    return;
                }

        if(_rBrace_ == oldChild)
        {
            setRBrace((TRBrace)newChild);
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

    private TLookupswitch _lookupswitch_;
    private TLParen _lParen_;
    private PImmediate _immediate_;
    private TRParen _rParen_;
    private TLBrace _lBrace_;
    private final LinkedList _caseStmt_;
    private TRBrace _rBrace_;
    private TSemicolon _semicolon_;
}
