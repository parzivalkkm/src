// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardPieURLGenerator.java

package org.jfree.chart.urls;

import java.io.Serializable;
import org.jfree.data.general.PieDataset;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.urls:
//            PieURLGenerator, URLUtilities

public class StandardPieURLGenerator
    implements PieURLGenerator, Serializable
{

    public StandardPieURLGenerator()
    {
        this("index.html");
    }

    public StandardPieURLGenerator(String prefix)
    {
        this(prefix, "category");
    }

    public StandardPieURLGenerator(String prefix, String categoryParameterName)
    {
        this(prefix, categoryParameterName, "pieIndex");
    }

    public StandardPieURLGenerator(String prefix, String categoryParameterName, String indexParameterName)
    {
        this.prefix = "index.html";
        this.categoryParameterName = "category";
        this.indexParameterName = "pieIndex";
        if(prefix == null)
            throw new IllegalArgumentException("Null 'prefix' argument.");
        if(categoryParameterName == null)
        {
            throw new IllegalArgumentException("Null 'categoryParameterName' argument.");
        } else
        {
            this.prefix = prefix;
            this.categoryParameterName = categoryParameterName;
            this.indexParameterName = indexParameterName;
            return;
        }
    }

    public String generateURL(PieDataset dataset, Comparable key, int pieIndex)
    {
        String url = prefix;
        if(url.indexOf("?") > -1)
            url = url + "&amp;" + categoryParameterName + "=" + URLUtilities.encode(key.toString(), "UTF-8");
        else
            url = url + "?" + categoryParameterName + "=" + URLUtilities.encode(key.toString(), "UTF-8");
        if(indexParameterName != null)
            url = url + "&amp;" + indexParameterName + "=" + String.valueOf(pieIndex);
        return url;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardPieURLGenerator))
            return false;
        StandardPieURLGenerator that = (StandardPieURLGenerator)obj;
        if(!prefix.equals(that.prefix))
            return false;
        if(!categoryParameterName.equals(that.categoryParameterName))
            return false;
        return ObjectUtilities.equal(indexParameterName, that.indexParameterName);
    }

    private static final long serialVersionUID = 0x1694255298a1e11bL;
    private String prefix;
    private String categoryParameterName;
    private String indexParameterName;
}
