// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredMultimap.java

package com.google.common.collect;

import com.google.common.base.Predicate;
import java.util.Map;

// Referenced classes of package com.google.common.collect:
//            Multimap

interface FilteredMultimap
    extends Multimap
{

    public abstract Multimap unfiltered();

    public abstract Predicate entryPredicate();
}
