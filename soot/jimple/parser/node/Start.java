// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Start.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Node, PFile, EOF, Switch

public final class Start extends Node
{

    public Start()
    {
    }

    public Start(PFile _pFile_, EOF _eof_)
    {
        setPFile(_pFile_);
        setEOF(_eof_);
    }

    public Object clone()
    {
        return new Start((PFile)cloneNode(_pFile_), (EOF)cloneNode(_eof_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseStart(this);
    }

    public PFile getPFile()
    {
        return _pFile_;
    }

    public void setPFile(PFile node)
    {
        if(_pFile_ != null)
            _pFile_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _pFile_ = node;
    }

    public EOF getEOF()
    {
        return _eof_;
    }

    public void setEOF(EOF node)
    {
        if(_eof_ != null)
            _eof_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _eof_ = node;
    }

    void removeChild(Node child)
    {
        if(_pFile_ == child)
        {
            _pFile_ = null;
            return;
        }
        if(_eof_ == child)
        {
            _eof_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_pFile_ == oldChild)
        {
            setPFile((PFile)newChild);
            return;
        }
        if(_eof_ == oldChild)
        {
            setEOF((EOF)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_pFile_)))).append(toString(((Node) (_eof_)))).toString();
    }

    private PFile _pFile_;
    private EOF _eof_;
}
