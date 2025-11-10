// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardContourToolTipGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.*;
import java.util.Date;
import org.jfree.data.contour.ContourDataset;

// Referenced classes of package org.jfree.chart.labels:
//            ContourToolTipGenerator

/**
 * @deprecated Class StandardContourToolTipGenerator is deprecated
 */

public class StandardContourToolTipGenerator
    implements ContourToolTipGenerator, Serializable
{

    public StandardContourToolTipGenerator()
    {
        valueForm = new DecimalFormat("##.###");
    }

    public String generateToolTip(ContourDataset data, int item)
    {
        double x = data.getXValue(0, item);
        double y = data.getYValue(0, item);
        double z = data.getZValue(0, item);
        String xString = null;
        if(data.isDateAxis(0))
        {
            SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss");
            StringBuffer strbuf = new StringBuffer();
            strbuf = formatter.format(new Date((long)x), strbuf, new FieldPosition(0));
            xString = strbuf.toString();
        } else
        {
            xString = valueForm.format(x);
        }
        if(!Double.isNaN(z))
            return "X: " + xString + ", Y: " + valueForm.format(y) + ", Z: " + valueForm.format(z);
        else
            return "X: " + xString + ", Y: " + valueForm.format(y) + ", Z: no data";
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardContourToolTipGenerator))
            return false;
        StandardContourToolTipGenerator that = (StandardContourToolTipGenerator)obj;
        if(valueForm != null)
            return valueForm.equals(that.valueForm);
        else
            return false;
    }

    private static final long serialVersionUID = 0xe5e300ca1c99c289L;
    private DecimalFormat valueForm;
}
