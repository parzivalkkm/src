// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBasedEscaperMap.java

package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.*;

public final class ArrayBasedEscaperMap
{

    public static ArrayBasedEscaperMap create(Map replacements)
    {
        return new ArrayBasedEscaperMap(createReplacementArray(replacements));
    }

    private ArrayBasedEscaperMap(char replacementArray[][])
    {
        this.replacementArray = replacementArray;
    }

    char[][] getReplacementArray()
    {
        return replacementArray;
    }

    static char[][] createReplacementArray(Map map)
    {
        Preconditions.checkNotNull(map);
        if(map.isEmpty())
            return EMPTY_REPLACEMENT_ARRAY;
        char max = ((Character)Collections.max(map.keySet())).charValue();
        char replacements[][] = new char[max + 1][];
        for(Iterator iterator = map.keySet().iterator(); iterator.hasNext();)
        {
            char c = ((Character)iterator.next()).charValue();
            replacements[c] = ((String)map.get(Character.valueOf(c))).toCharArray();
        }

        return replacements;
    }

    private final char replacementArray[][];
    private static final char EMPTY_REPLACEMENT_ARRAY[][] = new char[0][0];

}
