// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyImmutableSetMultimap.java

package com.google.common.collect;


// Referenced classes of package com.google.common.collect:
//            ImmutableSetMultimap, ImmutableMap

class EmptyImmutableSetMultimap extends ImmutableSetMultimap
{

    private EmptyImmutableSetMultimap()
    {
        super(ImmutableMap.of(), 0, null);
    }

    private Object readResolve()
    {
        return INSTANCE;
    }

    static final EmptyImmutableSetMultimap INSTANCE = new EmptyImmutableSetMultimap();
    private static final long serialVersionUID = 0L;

}
