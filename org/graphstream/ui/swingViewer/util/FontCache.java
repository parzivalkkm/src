// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontCache.java

package org.graphstream.ui.swingViewer.util;

import java.awt.Font;
import java.util.Map;
import java.util.TreeMap;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;

// Referenced classes of package org.graphstream.ui.swingViewer.util:
//            FontSlot

public class FontCache
{

    public FontCache()
    {
    }

    public Font getDefaultFont()
    {
        return defaultFont;
    }

    public static FontCache defaultFontCache()
    {
        if(defaultFontCache == null)
            defaultFontCache = new FontCache();
        return defaultFontCache;
    }

    public Font getDefaultFont(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        return getFont("SansSerif", style, size);
    }

    public Font getFont(String name, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        FontSlot slot = (FontSlot)cache.get(name);
        if(slot == null)
        {
            slot = new FontSlot(name, style, size);
            cache.put(name, slot);
        }
        return slot.getFont(style, size);
    }

    protected final Font defaultFont = new Font("SansSerif", 0, 11);
    protected final Map cache = new TreeMap();
    public static FontCache defaultFontCache;
}
