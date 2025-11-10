// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicDriveToolTipTagFragmentGenerator.java

package org.jfree.chart.imagemap;


// Referenced classes of package org.jfree.chart.imagemap:
//            ToolTipTagFragmentGenerator, ImageMapUtilities

public class DynamicDriveToolTipTagFragmentGenerator
    implements ToolTipTagFragmentGenerator
{

    public DynamicDriveToolTipTagFragmentGenerator()
    {
        title = "";
        style = 1;
    }

    public DynamicDriveToolTipTagFragmentGenerator(String title, int style)
    {
        this.title = "";
        this.style = 1;
        this.title = title;
        this.style = style;
    }

    public String generateToolTipFragment(String toolTipText)
    {
        return " onMouseOver=\"return stm(['" + ImageMapUtilities.javascriptEscape(title) + "','" + ImageMapUtilities.javascriptEscape(toolTipText) + "'],Style[" + style + "]);\"" + " onMouseOut=\"return htm();\"";
    }

    protected String title;
    protected int style;
}
