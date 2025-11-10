// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomCategoryURLGenerator.java

package org.jfree.chart.urls;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jfree.data.category.CategoryDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.urls:
//            CategoryURLGenerator

public class CustomCategoryURLGenerator
    implements CategoryURLGenerator, Cloneable, PublicCloneable, Serializable
{

    public CustomCategoryURLGenerator()
    {
        urlSeries = new ArrayList();
    }

    public int getListCount()
    {
        return urlSeries.size();
    }

    public int getURLCount(int list)
    {
        int result = 0;
        List urls = (List)urlSeries.get(list);
        if(urls != null)
            result = urls.size();
        return result;
    }

    public String getURL(int series, int item)
    {
        String result = null;
        if(series < getListCount())
        {
            List urls = (List)urlSeries.get(series);
            if(urls != null && item < urls.size())
                result = (String)urls.get(item);
        }
        return result;
    }

    public String generateURL(CategoryDataset dataset, int series, int item)
    {
        return getURL(series, item);
    }

    public void addURLSeries(List urls)
    {
        List listToAdd = null;
        if(urls != null)
            listToAdd = new ArrayList(urls);
        urlSeries.add(listToAdd);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CustomCategoryURLGenerator))
            return false;
        CustomCategoryURLGenerator generator = (CustomCategoryURLGenerator)obj;
        int listCount = getListCount();
        if(listCount != generator.getListCount())
            return false;
        for(int series = 0; series < listCount; series++)
        {
            int urlCount = getURLCount(series);
            if(urlCount != generator.getURLCount(series))
                return false;
            for(int item = 0; item < urlCount; item++)
            {
                String u1 = getURL(series, item);
                String u2 = generator.getURL(series, item);
                if(u1 != null)
                {
                    if(!u1.equals(u2))
                        return false;
                    continue;
                }
                if(u2 != null)
                    return false;
            }

        }

        return true;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        CustomCategoryURLGenerator clone = (CustomCategoryURLGenerator)super.clone();
        clone.urlSeries = new ArrayList(urlSeries);
        return clone;
    }

    private ArrayList urlSeries;
}
