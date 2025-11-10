// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ANativeModifier.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            PModifier, TNative, Node, Switch

public final class ANativeModifier extends PModifier
{

    public ANativeModifier()
    {
    }

    public ANativeModifier(TNative _native_)
    {
        setNative(_native_);
    }

    public Object clone()
    {
        return new ANativeModifier((TNative)cloneNode(_native_));
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseANativeModifier(this);
    }

    public TNative getNative()
    {
        return _native_;
    }

    public void setNative(TNative node)
    {
        if(_native_ != null)
            _native_.parent(null);
        if(node != null)
        {
            if(node.parent() != null)
                node.parent().removeChild(node);
            node.parent(this);
        }
        _native_ = node;
    }

    public String toString()
    {
        return (new StringBuilder()).append("").append(toString(((Node) (_native_)))).toString();
    }

    void removeChild(Node child)
    {
        if(_native_ == child)
        {
            _native_ = null;
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        if(_native_ == oldChild)
        {
            setNative((TNative)newChild);
            return;
        } else
        {
            throw new RuntimeException("Not a child.");
        }
    }

    private TNative _native_;
}
