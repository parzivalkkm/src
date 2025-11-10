// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Signalling.scala

package scala.collection.generic;


// Referenced classes of package scala.collection.generic:
//            DelegatedContext, Signalling

public class TaggedDelegatedContext extends DelegatedContext
{

    public int tag()
    {
        return tag;
    }

    public TaggedDelegatedContext(Signalling deleg, int tag)
    {
        this.tag = tag;
        super(deleg);
    }

    private final int tag;
}
