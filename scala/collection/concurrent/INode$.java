// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;


// Referenced classes of package scala.collection.concurrent:
//            Gen, CNode, BasicNode, INode

public final class INode$
{

    public Object KEY_PRESENT()
    {
        return KEY_PRESENT;
    }

    public Object KEY_ABSENT()
    {
        return KEY_ABSENT;
    }

    public INode newRootNode()
    {
        Gen gen = new Gen();
        CNode cn = new CNode(0, new BasicNode[0], gen);
        return new INode(cn, gen);
    }

    private INode$()
    {
    }

    public static final INode$ MODULE$ = this;
    private final Object KEY_PRESENT = new Object();
    private final Object KEY_ABSENT = new Object();

    static 
    {
        new INode$();
    }
}
