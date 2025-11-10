// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyImmutableListMultimap.java

package com.google.common.collect;


// Referenced classes of package com.google.common.collect:
//            ImmutableListMultimap, ImmutableMap

class EmptyImmutableListMultimap extends ImmutableListMultimap
{

    private EmptyImmutableListMultimap()
    {
        super(ImmutableMap.of(), 0);
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    static final EmptyImmutableListMultimap INSTANCE = new EmptyImmutableListMultimap();
    private static final long serialVersionUID = 0L;

}
