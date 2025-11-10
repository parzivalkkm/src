// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ext.java

package polyglot.ast;

import polyglot.util.CodeWriter;
import polyglot.util.Copy;

// Referenced classes of package polyglot.ast:
//            Node

public interface Ext
    extends Copy
{

    public abstract Node node();

    public abstract void init(Node node1);

    public abstract Ext ext();

    public abstract Ext ext(Ext ext1);

    public abstract void dump(CodeWriter codewriter);
}
