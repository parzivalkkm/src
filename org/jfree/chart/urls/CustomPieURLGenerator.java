// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomPieURLGenerator.java

package org.jfree.chart.urls;

import java.io.Serializable;
import java.util.*;
import org.jfree.data.general.PieDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.urls:
//            PieURLGenerator

public class CustomPieURLGenerator
    implements PieURLGenerator, Cloneable, PublicCloneable, Serializable
{

    public CustomPieURLGenerator()
    {
        urls = new ArrayList();
    }

    public String generateURL(PieDataset dataset, Comparable key, int pieIndex)
    {
        return getURL(key, pieIndex);
    }

    public int getListCount()
    {
        return urls.size();
    }

    public int getURLCount(int list)
    {
        int result = 0;
        Map urlMap = (Map)urls.get(list);
        if(urlMap != null)
            result = urlMap.size();
        return result;
    }

    public String getURL(Comparable key, int mapIndex)
    {
        String result = null;
        if(mapIndex < getListCount())
        {
            Map urlMap = (Map)urls.get(mapIndex);
            if(urlMap != null)
                result = (String)urlMap.get(key);
        }
        return result;
    }

    public void addURLs(Map urlMap)
    {
        urls.add(urlMap);
    }

    public boolean equals(Object o)
    {
        if(o == this)
            return true;
        if(o instanceof CustomPieURLGenerator)
        {
            CustomPieURLGenerator generator = (CustomPieURLGenerator)o;
            if(getListCount() != generator.getListCount())
                return false;
            int pieItem = 0;
            do
            {
                if(pieItem >= getListCount())
                    break;
                if(getURLCount(pieItem) != generator.getURLCount(pieItem))
                    return false;
                Set keySet = ((HashMap)urls.get(pieItem)).keySet();
                for(Iterator i = keySet.iterator(); i.hasNext();)
                {
                    String key = (String)i.next();
                    if(!getURL(key, pieItem).equals(generator.getURL(key, pieItem)))
                        return false;
                }

                pieItem++;
            } while(true);
            return true;
        } else
        {
            return false;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        CustomPieURLGenerator urlGen = new CustomPieURLGenerator();
        for(Iterator i = urls.iterator(); i.hasNext();)
        {
            Map map = (Map)i.next();
            Map newMap = new HashMap();
            String key;
            for(Iterator j = map.keySet().iterator(); j.hasNext(); newMap.put(key, map.get(key)))
                key = (String)j.next();

            urlGen.addURLs(newMap);
            newMap = null;
        }

        return urlGen;
    }

    private static final long serialVersionUID = 0x628a6d0e2c669d97L;
    private ArrayList urls;
}
