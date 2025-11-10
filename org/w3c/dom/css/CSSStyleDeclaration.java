// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;

// Referenced classes of package org.w3c.dom.css:
//            CSSValue, CSSRule

public interface CSSStyleDeclaration
{

    public abstract String getCssText();

    public abstract void setCssText(String s)
        throws DOMException;

    public abstract String getPropertyValue(String s);

    public abstract CSSValue getPropertyCSSValue(String s);

    public abstract String removeProperty(String s)
        throws DOMException;

    public abstract String getPropertyPriority(String s);

    public abstract void setProperty(String s, String s1, String s2)
        throws DOMException;

    public abstract int getLength();

    public abstract String item(int i);

    public abstract CSSRule getParentRule();
}
