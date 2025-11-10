// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;
import org.w3c.dom.DOMImplementation;

// Referenced classes of package org.w3c.dom.css:
//            CSSStyleSheet

public interface DOMImplementationCSS
    extends DOMImplementation
{

    public abstract CSSStyleSheet createCSSStyleSheet(String s, String s1)
        throws DOMException;
}
