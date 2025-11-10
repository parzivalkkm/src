// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontCache.scala

package org.graphstream.ui.util.swing;

import java.awt.Font;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import scala.*;
import scala.collection.mutable.HashMap;

// Referenced classes of package org.graphstream.ui.util.swing:
//            FontCache

public final class FontCache$
{

    public Font defFont()
    {
        return defFont;
    }

    public void defFont_$eq(Font x$1)
    {
        defFont = x$1;
    }

    public HashMap cache()
    {
        return cache;
    }

    public Font defaultFont()
    {
        return defFont();
    }

    public Font getDefaultFont(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        return getFont("SansSerif", style, size);
    }

    public Font getFont(String name, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
    {
        Option option = cache().get(name);
        None$.MODULE$;
        Option option1;
        option1 = option;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_30;
        JVM INSTR pop ;
        if(option1 != null)
            break MISSING_BLOCK_LABEL_73;
        break MISSING_BLOCK_LABEL_38;
        option1;
        equals();
        JVM INSTR ifeq 73;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_38;
_L2:
        break MISSING_BLOCK_LABEL_73;
        Font font;
        FontCache.FontSlot slot = new FontCache.FontSlot(name, style, size);
        cache().put(name, slot);
        font = slot.getFont(style, size);
        break MISSING_BLOCK_LABEL_103;
        if(!(option instanceof Some))
            break MISSING_BLOCK_LABEL_106;
        Some some = (Some)option;
        font = ((FontCache.FontSlot)some.get()).getFont(style, size);
        return font;
        throw new MatchError(option);
    }

    private FontCache$()
    {
        defFont = new Font("SansSerif", 0, 11);
    }

    public static final FontCache$ MODULE$ = this;
    private Font defFont;
    private final HashMap cache = new HashMap();

    static 
    {
        new FontCache$();
    }
}
