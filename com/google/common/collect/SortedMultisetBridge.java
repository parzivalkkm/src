// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMultisetBridge.java

package com.google.common.collect;

import java.util.SortedSet;

// Referenced classes of package com.google.common.collect:
//            Multiset

interface SortedMultisetBridge
    extends Multiset
{

    public abstract SortedSet elementSet();
}
