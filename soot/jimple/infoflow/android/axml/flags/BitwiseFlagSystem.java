// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitwiseFlagSystem.java

package soot.jimple.infoflow.android.axml.flags;

import java.util.*;

public class BitwiseFlagSystem
{

    public BitwiseFlagSystem()
    {
        keys = new ArrayList();
        values = new ArrayList();
    }

    public void register(Object key, int setBits)
    {
        keys.add(key);
        values.add(Integer.valueOf(setBits));
    }

    public final Collection getFlags(int value)
    {
        List matchedResults = new ArrayList(4);
        List matchedValues = new ArrayList(4);
        for(int i = 0; i < keys.size(); i++)
        {
            int v = ((Integer)values.get(i)).intValue();
            if((v & value) == v && !hadAnyMatch(v, matchedValues))
            {
                matchedResults.add(keys.get(i));
                matchedValues.add(Integer.valueOf(v));
            }
        }

        return matchedResults;
    }

    private static boolean hadAnyMatch(int value, List matchedValues)
    {
        for(Iterator iterator = matchedValues.iterator(); iterator.hasNext();)
        {
            int c = ((Integer)iterator.next()).intValue();
            if((c & value) == value)
                return true;
        }

        return false;
    }

    public final transient boolean isSet(int inputValue, Object flag[])
    {
        List flagsLeft;
        Iterator iterator;
        flagsLeft = new ArrayList(flag.length);
        Object aobj[] = flag;
        int j = aobj.length;
        for(int k = 0; k < j; k++)
        {
            Object i = aobj[k];
            flagsLeft.add(i);
        }

        iterator = getFlags(inputValue).iterator();
_L2:
        Object t;
        Iterator it;
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_135;
        t = iterator.next();
        it = flagsLeft.iterator();
_L4:
        if(!it.hasNext()) goto _L2; else goto _L1
_L1:
        if(!it.next().equals(t)) goto _L4; else goto _L3
_L3:
        it.remove();
        if(!flagsLeft.isEmpty()) goto _L4; else goto _L5
_L5:
        return true;
        return false;
    }

    private List keys;
    private List values;
}
