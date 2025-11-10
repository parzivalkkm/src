// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;

// Referenced classes of package org.w3c.dom.css:
//            CSSRule, CSSStyleDeclaration

public interface CSSStyleRule
    extends CSSRule
{

    public abstract String getSelectorText();

    public abstract void setSelectorText(String s)
        throws DOMException;

    public abstract CSSStyleDeclaration getStyle();
}
