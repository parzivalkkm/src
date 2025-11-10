// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ALocalImmediate.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PImmediate, PLocalName, Node, Switch

public final class ALocalImmediate extends PImmediate
{

    public ALocalImmediate()
    {
    }

    public ALocalImmediate(PLocalName _localName_)
    {
        setLocalName(_localName_);
    }

    public Object clone()
    {
        return new ALocalImmediate((PLocalName)cloneNode(_localName_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseALocalImmediate(this);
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

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_localName_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_localName_ == child)
        {
            _localName_ = null;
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
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private PLocalName _localName_;
}
