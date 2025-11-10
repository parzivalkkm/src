// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardCategoryToolTipGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.NumberFormat;
import org.jfree.data.category.CategoryDataset;

// Referenced classes of package org.jfree.chart.labels:
//            AbstractCategoryItemLabelGenerator, CategoryToolTipGenerator

public class StandardCategoryToolTipGenerator extends AbstractCategoryItemLabelGenerator
    implements CategoryToolTipGenerator, Serializable
{

    public StandardCategoryToolTipGenerator()
    {
        super("({0}, {1}) = {2}", NumberFormat.getInstance());
    }

    public StandardCategoryToolTipGenerator(String labelFormat, NumberFormat formatter)
    {
        super(labelFormat, formatter);
    }

    public StandardCategoryToolTipGenerator(String labelFormat, DateFormat formatter)
    {
        super(labelFormat, formatter);
    }

    public String generateToolTip(CategoryDataset dataset, int row, int column)
    {
        return generateLabelString(dataset, row, column);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardCategoryToolTipGenerator))
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0xa2105e445d7b3d14L;
    public static final String DEFAULT_TOOL_TIP_FORMAT_STRING = "({0}, {1}) = {2}";
}
