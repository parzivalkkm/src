// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import java.util.ArrayList;
import java.util.HashMap;

public class ChainedProperties
{

    public ChainedProperties()
    {
        chain = new ArrayList();
    }

    public String getProperty(String s)
    {
        for(int i = chain.size() - 1; i >= 0; i--)
        {
            Object aobj[] = (Object[])chain.get(i);
            HashMap hashmap = (HashMap)aobj[1];
            String s1 = (String)hashmap.get(s);
            if(s1 != null)
                return s1;
        }

        return null;
    }

    public boolean hasProperty(String s)
    {
        for(int i = chain.size() - 1; i >= 0; i--)
        {
            Object aobj[] = (Object[])chain.get(i);
            HashMap hashmap = (HashMap)aobj[1];
            if(hashmap.containsKey(s))
                return true;
        }

        return false;
    }

    public void addToChain(String s, HashMap hashmap)
    {
        String s1 = (String)hashmap.get("size");
        if(s1 != null)
            if(s1.endsWith("px"))
            {
                hashmap.put("size", s1.substring(0, s1.length() - 2));
            } else
            {
                int i = 0;
                if(s1.startsWith("+") || s1.startsWith("-"))
                {
                    String s2 = getProperty("basefontsize");
                    if(s2 == null)
                        s2 = "12";
                    float f = Float.parseFloat(s2);
                    int j = (int)f;
                    int k = fontSizes.length - 1;
                    do
                    {
                        if(k < 0)
                            break;
                        if(j >= fontSizes[k])
                        {
                            i = k;
                            break;
                        }
                        k--;
                    } while(true);
                    k = Integer.parseInt(s1.startsWith("+") ? s1.substring(1) : s1);
                    i += k;
                } else
                {
                    try
                    {
                        i = Integer.parseInt(s1) - 1;
                    }
                    catch(NumberFormatException numberformatexception)
                    {
                        i = 0;
                    }
                }
                if(i < 0)
                    i = 0;
                else
                if(i >= fontSizes.length)
                    i = fontSizes.length - 1;
                hashmap.put("size", Integer.toString(fontSizes[i]));
            }
        chain.add(((Object) (new Object[] {
            s, hashmap
        })));
    }

    public void removeChain(String s)
    {
        for(int i = chain.size() - 1; i >= 0; i--)
            if(s.equals(((Object[])chain.get(i))[0]))
            {
                chain.remove(i);
                return;
            }

    }

    public static final int fontSizes[] = {
        8, 10, 12, 14, 18, 24, 36
    };
    public ArrayList chain;

}
