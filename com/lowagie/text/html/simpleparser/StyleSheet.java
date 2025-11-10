// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import java.util.HashMap;

public class StyleSheet
{

    public StyleSheet()
    {
        classMap = new HashMap();
        tagMap = new HashMap();
    }

    public void applyStyle(String s, HashMap hashmap)
    {
        HashMap hashmap1 = (HashMap)tagMap.get(s.toLowerCase());
        if(hashmap1 != null)
        {
            HashMap hashmap2 = new HashMap(hashmap1);
            hashmap2.putAll(hashmap);
            hashmap.putAll(hashmap2);
        }
        String s1 = (String)hashmap.get("class");
        if(s1 == null)
            return;
        hashmap1 = (HashMap)classMap.get(s1.toLowerCase());
        if(hashmap1 == null)
        {
            return;
        } else
        {
            hashmap.remove("class");
            HashMap hashmap3 = new HashMap(hashmap1);
            hashmap3.putAll(hashmap);
            hashmap.putAll(hashmap3);
            return;
        }
    }

    public void loadStyle(String s, HashMap hashmap)
    {
        classMap.put(s.toLowerCase(), hashmap);
    }

    public void loadStyle(String s, String s1, String s2)
    {
        s = s.toLowerCase();
        HashMap hashmap = (HashMap)classMap.get(s);
        if(hashmap == null)
        {
            hashmap = new HashMap();
            classMap.put(s, hashmap);
        }
        hashmap.put(s1, s2);
    }

    public void loadTagStyle(String s, HashMap hashmap)
    {
        tagMap.put(s.toLowerCase(), hashmap);
    }

    public void loadTagStyle(String s, String s1, String s2)
    {
        s = s.toLowerCase();
        HashMap hashmap = (HashMap)tagMap.get(s);
        if(hashmap == null)
        {
            hashmap = new HashMap();
            tagMap.put(s, hashmap);
        }
        hashmap.put(s1, s2);
    }

    public HashMap classMap;
    public HashMap tagMap;
}
