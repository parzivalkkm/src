// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple;

import java.util.*;

public class ItemList
{

    public ItemList()
    {
        sp = ",";
        items = new ArrayList();
    }

    public ItemList(String s)
    {
        sp = ",";
        items = new ArrayList();
        split(s, sp, items);
    }

    public ItemList(String s, String s1)
    {
        sp = ",";
        items = new ArrayList();
        sp = s;
        split(s, s1, items);
    }

    public ItemList(String s, String s1, boolean flag)
    {
        sp = ",";
        items = new ArrayList();
        split(s, s1, items, flag);
    }

    public List getItems()
    {
        return items;
    }

    public String[] getArray()
    {
        return (String[])(String[])items.toArray();
    }

    public void split(String s, String s1, List list, boolean flag)
    {
        if(s == null || s1 == null)
            return;
        if(flag)
        {
            for(StringTokenizer stringtokenizer = new StringTokenizer(s, s1); stringtokenizer.hasMoreTokens(); list.add(stringtokenizer.nextToken().trim()));
        } else
        {
            split(s, s1, list);
        }
    }

    public void split(String s, String s1, List list)
    {
        if(s == null || s1 == null)
            return;
        int i = 0;
        int j = 0;
        do
        {
            j = i;
            i = s.indexOf(s1, i);
            if(i == -1)
                break;
            list.add(s.substring(j, i).trim());
            i += s1.length();
        } while(i != -1);
        list.add(s.substring(j).trim());
    }

    public void setSP(String s)
    {
        sp = s;
    }

    public void add(int i, String s)
    {
        if(s == null)
        {
            return;
        } else
        {
            items.add(i, s.trim());
            return;
        }
    }

    public void add(String s)
    {
        if(s == null)
        {
            return;
        } else
        {
            items.add(s.trim());
            return;
        }
    }

    public void addAll(ItemList itemlist)
    {
        items.addAll(itemlist.items);
    }

    public void addAll(String s)
    {
        split(s, sp, items);
    }

    public void addAll(String s, String s1)
    {
        split(s, s1, items);
    }

    public void addAll(String s, String s1, boolean flag)
    {
        split(s, s1, items, flag);
    }

    public String get(int i)
    {
        return (String)items.get(i);
    }

    public int size()
    {
        return items.size();
    }

    public String toString()
    {
        return toString(sp);
    }

    public String toString(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < items.size(); i++)
            if(i == 0)
            {
                stringbuffer.append(items.get(i));
            } else
            {
                stringbuffer.append(s);
                stringbuffer.append(items.get(i));
            }

        return stringbuffer.toString();
    }

    public void clear()
    {
        items.clear();
    }

    public void reset()
    {
        sp = ",";
        items.clear();
    }

    private String sp;
    List items;
}
