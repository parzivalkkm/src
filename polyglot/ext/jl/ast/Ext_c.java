// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ext_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.Ext;
import polyglot.ast.Node;
import polyglot.util.*;

public abstract class Ext_c
    implements Ext
{

    public Ext_c(Ext ext)
    {
        node = null;
        this.ext = ext;
    }

    public Ext_c()
    {
        this(null);
        node = null;
    }

    public void init(Node node)
    {
        if(this.node != null)
            throw new InternalCompilerError("Already initialized.");
        this.node = node;
        if(ext != null)
            ext.init(node);
    }

    public Node node()
    {
        return node;
    }

    public Ext ext()
    {
        return ext;
    }

    public Ext ext(Ext ext)
    {
        Ext old = this.ext;
        this.ext = null;
        Ext_c copy = (Ext_c)copy();
        copy.ext = ext;
        this.ext = old;
        return copy;
    }

    public Object copy()
    {
        Ext_c copy;
        copy = (Ext_c)super.clone();
        if(ext != null)
            copy.ext = (Ext)ext.copy();
        copy.node = null;
        return copy;
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    public String toString()
    {
        return StringUtil.getShortNameComponent(getClass().getName());
    }

    public void dump(CodeWriter w)
    {
        w.write(toString());
    }

    protected Node node;
    protected Ext ext;
}
