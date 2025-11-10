// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package polyglot.util;


class MaxLevels
{

    MaxLevels(int ml, int mli)
    {
        maxLevel = ml;
        maxLevelInner = mli;
    }

    public int hashCode()
    {
        return maxLevel * 17 + maxLevelInner;
    }

    public boolean equals(Object o)
    {
        if(o instanceof MaxLevels)
        {
            MaxLevels m2 = (MaxLevels)o;
            return maxLevel == m2.maxLevel && maxLevelInner == m2.maxLevelInner;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return "[" + maxLevel + "/" + maxLevelInner + "]";
    }

    int maxLevel;
    int maxLevelInner;
}
