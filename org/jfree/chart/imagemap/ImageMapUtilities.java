// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImageMapUtilities.java

package org.jfree.chart.imagemap;

import java.io.IOException;
import java.io.PrintWriter;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.entity.ChartEntity;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.util.StringUtils;

// Referenced classes of package org.jfree.chart.imagemap:
//            StandardToolTipTagFragmentGenerator, StandardURLTagFragmentGenerator, OverLIBToolTipTagFragmentGenerator, ToolTipTagFragmentGenerator, 
//            URLTagFragmentGenerator

public class ImageMapUtilities
{

    public ImageMapUtilities()
    {
    }

    public static void writeImageMap(PrintWriter writer, String name, ChartRenderingInfo info)
        throws IOException
    {
        writeImageMap(writer, name, info, ((ToolTipTagFragmentGenerator) (new StandardToolTipTagFragmentGenerator())), ((URLTagFragmentGenerator) (new StandardURLTagFragmentGenerator())));
    }

    public static void writeImageMap(PrintWriter writer, String name, ChartRenderingInfo info, boolean useOverLibForToolTips)
        throws IOException
    {
        ToolTipTagFragmentGenerator toolTipTagFragmentGenerator = null;
        if(useOverLibForToolTips)
            toolTipTagFragmentGenerator = new OverLIBToolTipTagFragmentGenerator();
        else
            toolTipTagFragmentGenerator = new StandardToolTipTagFragmentGenerator();
        writeImageMap(writer, name, info, toolTipTagFragmentGenerator, ((URLTagFragmentGenerator) (new StandardURLTagFragmentGenerator())));
    }

    public static void writeImageMap(PrintWriter writer, String name, ChartRenderingInfo info, ToolTipTagFragmentGenerator toolTipTagFragmentGenerator, URLTagFragmentGenerator urlTagFragmentGenerator)
        throws IOException
    {
        writer.println(getImageMap(name, info, toolTipTagFragmentGenerator, urlTagFragmentGenerator));
    }

    public static String getImageMap(String name, ChartRenderingInfo info)
    {
        return getImageMap(name, info, ((ToolTipTagFragmentGenerator) (new StandardToolTipTagFragmentGenerator())), ((URLTagFragmentGenerator) (new StandardURLTagFragmentGenerator())));
    }

    public static String getImageMap(String name, ChartRenderingInfo info, ToolTipTagFragmentGenerator toolTipTagFragmentGenerator, URLTagFragmentGenerator urlTagFragmentGenerator)
    {
        StringBuffer sb = new StringBuffer();
        sb.append("<map id=\"" + htmlEscape(name) + "\" name=\"" + htmlEscape(name) + "\">");
        sb.append(StringUtils.getLineSeparator());
        EntityCollection entities = info.getEntityCollection();
        if(entities != null)
        {
            int count = entities.getEntityCount();
            for(int i = count - 1; i >= 0; i--)
            {
                ChartEntity entity = entities.getEntity(i);
                if(entity.getToolTipText() == null && entity.getURLText() == null)
                    continue;
                String area = entity.getImageMapAreaTag(toolTipTagFragmentGenerator, urlTagFragmentGenerator);
                if(area.length() > 0)
                {
                    sb.append(area);
                    sb.append(StringUtils.getLineSeparator());
                }
            }

        }
        sb.append("</map>");
        return sb.toString();
    }

    public static String htmlEscape(String input)
    {
        if(input == null)
            throw new IllegalArgumentException("Null 'input' argument.");
        StringBuffer result = new StringBuffer();
        int length = input.length();
        for(int i = 0; i < length; i++)
        {
            char c = input.charAt(i);
            if(c == '&')
            {
                result.append("&amp;");
                continue;
            }
            if(c == '"')
            {
                result.append("&quot;");
                continue;
            }
            if(c == '<')
            {
                result.append("&lt;");
                continue;
            }
            if(c == '>')
            {
                result.append("&gt;");
                continue;
            }
            if(c == '\'')
            {
                result.append("&#39;");
                continue;
            }
            if(c == '\\')
                result.append("&#092;");
            else
                result.append(c);
        }

        return result.toString();
    }

    public static String javascriptEscape(String input)
    {
        if(input == null)
            throw new IllegalArgumentException("Null 'input' argument.");
        StringBuffer result = new StringBuffer();
        int length = input.length();
        for(int i = 0; i < length; i++)
        {
            char c = input.charAt(i);
            if(c == '"')
            {
                result.append("\\\"");
                continue;
            }
            if(c == '\'')
            {
                result.append("\\'");
                continue;
            }
            if(c == '\\')
                result.append("\\\\");
            else
                result.append(c);
        }

        return result.toString();
    }
}
