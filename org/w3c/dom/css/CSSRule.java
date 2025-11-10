// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;

// Referenced classes of package org.w3c.dom.css:
//            CSSStyleSheet

public interface CSSRule
{

    public abstract short getType();

    public abstract String getCssText();

    public abstract void setCssText(String s)
        throws DOMException;

    public abstract CSSStyleSheet getParentStyleSheet();

    public abstract CSSRule getParentRule();

    public static final short UNKNOWN_RULE = 0;
    public static final short STYLE_RULE = 1;
    public static final short CHARSET_RULE = 2;
    public static final short IMPORT_RULE = 3;
    public static final short MEDIA_RULE = 4;
    public static final short FONT_FACE_RULE = 5;
    public static final short PAGE_RULE = 6;
}
