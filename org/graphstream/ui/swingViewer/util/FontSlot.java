// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontCache.java

package org.graphstream.ui.swingViewer.util;

import java.awt.Font;
import java.util.HashMap;
import java.util.Map;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;

class FontSlot
{

    public FontSlot(String name, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        this.name = name;
        insert(style, size);
    }

    protected Map mapFromStyle(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$TextStyle[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle[style.ordinal()])
        {
        case 1: // '\001'
            if(bold == null)
                bold = new HashMap();
            return bold;

        case 2: // '\002'
            if(italic == null)
                italic = new HashMap();
            return italic;

        case 3: // '\003'
            if(boldItalic == null)
                boldItalic = new HashMap();
            return boldItalic;
        }
        if(normal == null)
            normal = new HashMap();
        return normal;
    }

    protected int toJavaStyle(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style)
    {
        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle[style.ordinal()])
        {
        case 1: // '\001'
            return 1;

        case 2: // '\002'
            return 2;

        case 3: // '\003'
            return 3;

        case 4: // '\004'
        default:
            return 0;
        }
    }

    public Font insert(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        return insert(mapFromStyle(style), toJavaStyle(style), size);
    }

    protected Font insert(Map map, int style, int size)
    {
        Font font = (Font)map.get(Integer.valueOf(size));
        if(font == null)
        {
            font = new Font(name, style, size);
            map.put(Integer.valueOf(size), font);
        }
        return font;
    }

    protected Font getFont(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        Map map = mapFromStyle(style);
        Font font = (Font)map.get(Integer.valueOf(size));
        if(font == null)
            font = insert(map, toJavaStyle(style), size);
        return font;
    }

    String name;
    public HashMap normal;
    public HashMap bold;
    public HashMap italic;
    public HashMap boldItalic;
}
