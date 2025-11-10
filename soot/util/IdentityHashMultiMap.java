// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityHashMultiMap.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            HashMultiMap, IdentityHashSet

public class IdentityHashMultiMap extends HashMultiMap
{

    public IdentityHashMultiMap()
    {
    }

    protected Map createMap(int initialSize)
    {
        return new IdentityHashMap(initialSize);
    }

    protected Set newSet()
    {
        return new IdentityHashSet();
    }

    private static final long serialVersionUID = 0x44d836044ced2977L;
}
