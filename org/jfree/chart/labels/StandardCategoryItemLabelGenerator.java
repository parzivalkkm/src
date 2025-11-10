// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardCategoryItemLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.NumberFormat;
import org.jfree.data.category.CategoryDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            AbstractCategoryItemLabelGenerator, CategoryItemLabelGenerator

public class StandardCategoryItemLabelGenerator extends AbstractCategoryItemLabelGenerator
    implements CategoryItemLabelGenerator, Cloneable, PublicCloneable, Serializable
{

    public StandardCategoryItemLabelGenerator()
    {
        super("{2}", NumberFormat.getInstance());
    }

    public StandardCategoryItemLabelGenerator(String labelFormat, NumberFormat formatter)
    {
        super(labelFormat, formatter);
    }

    public StandardCategoryItemLabelGenerator(String labelFormat, NumberFormat formatter, NumberFormat percentFormatter)
    {
        super(labelFormat, formatter, percentFormatter);
    }

    public StandardCategoryItemLabelGenerator(String labelFormat, DateFormat formatter)
    {
        super(labelFormat, formatter);
    }

    public String generateLabel(CategoryDataset dataset, int row, int column)
    {
        return generateLabelString(dataset, row, column);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardCategoryItemLabelGenerator))
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0x30916fe1d724a192L;
    public static final String DEFAULT_LABEL_FORMAT_STRING = "{2}";
}
