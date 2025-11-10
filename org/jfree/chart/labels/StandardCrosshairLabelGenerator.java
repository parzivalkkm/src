// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardCrosshairLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.text.MessageFormat;
import java.text.NumberFormat;
import org.jfree.chart.plot.Crosshair;

// Referenced classes of package org.jfree.chart.labels:
//            CrosshairLabelGenerator

public class StandardCrosshairLabelGenerator
    implements CrosshairLabelGenerator, Serializable
{

    public StandardCrosshairLabelGenerator()
    {
        this("{0}", NumberFormat.getNumberInstance());
    }

    public StandardCrosshairLabelGenerator(String labelTemplate, NumberFormat numberFormat)
    {
        if(labelTemplate == null)
            throw new IllegalArgumentException("Null 'labelTemplate' argument.");
        if(numberFormat == null)
        {
            throw new IllegalArgumentException("Null 'numberFormat' argument.");
        } else
        {
            this.labelTemplate = labelTemplate;
            this.numberFormat = numberFormat;
            return;
        }
    }

    public String getLabelTemplate()
    {
        return labelTemplate;
    }

    public NumberFormat getNumberFormat()
    {
        return numberFormat;
    }

    public String generateLabel(Crosshair crosshair)
    {
        Object v[] = {
            numberFormat.format(crosshair.getValue())
        };
        String result = MessageFormat.format(labelTemplate, v);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof StandardCrosshairLabelGenerator))
            return false;
        StandardCrosshairLabelGenerator that = (StandardCrosshairLabelGenerator)obj;
        if(!labelTemplate.equals(that.labelTemplate))
            return false;
        return numberFormat.equals(that.numberFormat);
    }

    public int hashCode()
    {
        return labelTemplate.hashCode();
    }

    private String labelTemplate;
    private NumberFormat numberFormat;
}
