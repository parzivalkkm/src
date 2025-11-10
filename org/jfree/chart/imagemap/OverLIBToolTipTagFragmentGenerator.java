// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OverLIBToolTipTagFragmentGenerator.java

package org.jfree.chart.imagemap;


// Referenced classes of package org.jfree.chart.imagemap:
//            ToolTipTagFragmentGenerator, ImageMapUtilities

public class OverLIBToolTipTagFragmentGenerator
    implements ToolTipTagFragmentGenerator
{

    public OverLIBToolTipTagFragmentGenerator()
    {
    }

    public String generateToolTipFragment(String toolTipText)
    {
        return " onMouseOver=\"return overlib('" + ImageMapUtilities.javascriptEscape(toolTipText) + "');\" onMouseOut=\"return nd();\"";
    }
}
