// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.stylesheets.MediaList;

// Referenced classes of package org.w3c.dom.css:
//            CSSRule, CSSStyleSheet

public interface CSSImportRule
    extends CSSRule
{

    public abstract String getHref();

    public abstract MediaList getMedia();

    public abstract CSSStyleSheet getStyleSheet();
}
