// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementPath.java

package ch.qos.logback.core.joran.spi;

import java.util.*;

public class ElementPath
{

    public ElementPath()
    {
        partList = new ArrayList();
    }

    public ElementPath(List list)
    {
        partList = new ArrayList();
        partList.addAll(list);
    }

    public ElementPath(String pathStr)
    {
        partList = new ArrayList();
        if(pathStr == null)
            return;
        String partArray[] = pathStr.split("/");
        if(partArray == null)
            return;
        String as[] = partArray;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String part = as[j];
            if(part.length() > 0)
                partList.add(part);
        }

    }

    public ElementPath duplicate()
    {
        ElementPath p = new ElementPath();
        p.partList.addAll(partList);
        return p;
    }

    public boolean equals(Object o)
    {
        if(o == null || !(o instanceof ElementPath))
            return false;
        ElementPath r = (ElementPath)o;
        if(r.size() != size())
            return false;
        int len = size();
        for(int i = 0; i < len; i++)
            if(!equalityCheck(get(i), r.get(i)))
                return false;

        return true;
    }

    private boolean equalityCheck(String x, String y)
    {
        return x.equalsIgnoreCase(y);
    }

    public List getCopyOfPartList()
    {
        return new ArrayList(partList);
    }

    public void push(String s)
    {
        partList.add(s);
    }

    public String get(int i)
    {
        return (String)partList.get(i);
    }

    public void pop()
    {
        if(!partList.isEmpty())
            partList.remove(partList.size() - 1);
    }

    public String peekLast()
    {
        if(!partList.isEmpty())
        {
            int size = partList.size();
            return (String)partList.get(size - 1);
        } else
        {
            return null;
        }
    }

    public int size()
    {
        return partList.size();
    }

    protected String toStableString()
    {
        StringBuilder result = new StringBuilder();
        String current;
        for(Iterator iterator = partList.iterator(); iterator.hasNext(); result.append("[").append(current).append("]"))
            current = (String)iterator.next();

        return result.toString();
    }

    public String toString()
    {
        return toStableString();
    }

    ArrayList partList;
}
