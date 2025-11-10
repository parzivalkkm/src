// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardPieToolTipGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;
import org.jfree.data.general.PieDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            AbstractPieItemLabelGenerator, PieToolTipGenerator

public class StandardPieToolTipGenerator extends AbstractPieItemLabelGenerator
    implements PieToolTipGenerator, Cloneable, PublicCloneable, Serializable
{

    public StandardPieToolTipGenerator()
    {
        this("{0}: ({1}, {2})");
    }

    public StandardPieToolTipGenerator(Locale locale)
    {
        this("{0}: ({1}, {2})", locale);
    }

    public StandardPieToolTipGenerator(String labelFormat)
    {
        this(labelFormat, Locale.getDefault());
    }

    public StandardPieToolTipGenerator(String labelFormat, Locale locale)
    {
        this(labelFormat, NumberFormat.getNumberInstance(locale), NumberFormat.getPercentInstance(locale));
    }

    public StandardPieToolTipGenerator(String labelFormat, NumberFormat numberFormat, NumberFormat percentFormat)
    {
        super(labelFormat, numberFormat, percentFormat);
    }

    public String generateToolTip(PieDataset dataset, Comparable key)
    {
        return generateSectionLabel(dataset, key);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x2991754cedcdab93L;
    public static final String DEFAULT_TOOLTIP_FORMAT = "{0}: ({1}, {2})";
    /**
     * @deprecated Field DEFAULT_SECTION_LABEL_FORMAT is deprecated
     */
    public static final String DEFAULT_SECTION_LABEL_FORMAT = "{0} = {1}";
}
