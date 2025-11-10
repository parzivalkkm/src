// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EditDistance.java

package com.sun.xml.bind.v2.util;

import java.util.*;

public class EditDistance
{

    public static int editDistance(String a, String b)
    {
        java.util.AbstractMap.SimpleEntry entry = new java.util.AbstractMap.SimpleEntry(a, b);
        Integer result = null;
        if(CACHE.containsKey(entry))
            result = (Integer)CACHE.get(entry);
        if(result == null)
        {
            result = Integer.valueOf((new EditDistance(a, b)).calc());
            CACHE.put(entry, result);
        }
        return result.intValue();
    }

    public static String findNearest(String key, String group[])
    {
        return findNearest(key, ((Collection) (Arrays.asList(group))));
    }

    public static String findNearest(String key, Collection group)
    {
        int c = 0x7fffffff;
        String r = null;
        Iterator iterator = group.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String s = (String)iterator.next();
            int ed = editDistance(key, s);
            if(c > ed)
            {
                c = ed;
                r = s;
            }
        } while(true);
        return r;
    }

    private EditDistance(String a, String b)
    {
        this.a = a;
        this.b = b;
        cost = new int[a.length() + 1];
        back = new int[a.length() + 1];
        for(int i = 0; i <= a.length(); i++)
            cost[i] = i;

    }

    private void flip()
    {
        int t[] = cost;
        cost = back;
        back = t;
    }

    private int min(int a, int b, int c)
    {
        return Math.min(a, Math.min(b, c));
    }

    private int calc()
    {
        for(int j = 0; j < b.length(); j++)
        {
            flip();
            cost[0] = j + 1;
            for(int i = 0; i < a.length(); i++)
            {
                int match = a.charAt(i) != b.charAt(j) ? 1 : 0;
                cost[i + 1] = min(back[i] + match, cost[i] + 1, back[i + 1] + 1);
            }

        }

        return cost[a.length()];
    }

    private static final WeakHashMap CACHE = new WeakHashMap();
    private int cost[];
    private int back[];
    private final String a;
    private final String b;

}
