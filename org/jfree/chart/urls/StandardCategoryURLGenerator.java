// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardCategoryURLGenerator.java

package org.jfree.chart.urls;

import java.io.Serializable;
import org.jfree.data.category.CategoryDataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.urls:
//            CategoryURLGenerator, URLUtilities

public class StandardCategoryURLGenerator
    implements CategoryURLGenerator, Cloneable, Serializable
{

    public StandardCategoryURLGenerator()
    {
        prefix = "index.html";
        seriesParameterName = "series";
        categoryParameterName = "category";
    }

    public StandardCategoryURLGenerator(String prefix)
    {
        this.prefix = "index.html";
        seriesParameterName = "series";
        categoryParameterName = "category";
        if(prefix == null)
        {
            throw new IllegalArgumentException("Null 'prefix' argument.");
        } else
        {
            this.prefix = prefix;
            return;
        }
    }

    public StandardCategoryURLGenerator(String prefix, String seriesParameterName, String categoryParameterName)
    {
        this.prefix = "index.html";
        this.seriesParameterName = "series";
        this.categoryParameterName = "category";
        if(prefix == null)
            throw new IllegalArgumentException("Null 'prefix' argument.");
        if(seriesParameterName == null)
            throw new IllegalArgumentException("Null 'seriesParameterName' argument.");
        if(categoryParameterName == null)
        {
            throw new IllegalArgumentException("Null 'categoryParameterName' argument.");
        } else
        {
            this.prefix = prefix;
            this.seriesParameterName = seriesParameterName;
            this.categoryParameterName = categoryParameterName;
            return;
        }
    }

    public String generateURL(CategoryDataset dataset, int series, int category)
    {
        String url = prefix;
        Comparable seriesKey = dataset.getRowKey(series);
        Comparable categoryKey = dataset.getColumnKey(category);
        boolean firstParameter = url.indexOf("?") == -1;
        url = url + (firstParameter ? "?" : "&amp;");
        url = url + seriesParameterName + "=" + URLUtilities.encode(seriesKey.toString(), "UTF-8");
        url = url + "&amp;" + categoryParameterName + "=" + URLUtilities.encode(categoryKey.toString(), "UTF-8");
        return url;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardCategoryURLGenerator))
            return false;
        StandardCategoryURLGenerator that = (StandardCategoryURLGenerator)obj;
        if(!ObjectUtilities.equal(prefix, that.prefix))
            return false;
        if(!ObjectUtilities.equal(seriesParameterName, that.seriesParameterName))
            return false;
        return ObjectUtilities.equal(categoryParameterName, that.categoryParameterName);
    }

    public int hashCode()
    {
        int result = prefix == null ? 0 : prefix.hashCode();
        result = 29 * result + (seriesParameterName == null ? 0 : seriesParameterName.hashCode());
        result = 29 * result + (categoryParameterName == null ? 0 : categoryParameterName.hashCode());
        return result;
    }

    private static final long serialVersionUID = 0x1f9859882f022d75L;
    private String prefix;
    private String seriesParameterName;
    private String categoryParameterName;
}
