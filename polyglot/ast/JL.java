// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JL.java

package polyglot.ast;

import polyglot.util.Copy;

// Referenced classes of package polyglot.ast:
//            NodeOps, Node

public interface JL
    extends NodeOps, Copy
{

    public abstract Node node();

    public abstract void init(Node node1);
}
