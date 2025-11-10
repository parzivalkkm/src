// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;
import org.w3c.dom.stylesheets.StyleSheet;

// Referenced classes of package org.w3c.dom.css:
//            CSSRule, CSSRuleList

public interface CSSStyleSheet
    extends StyleSheet
{

    public abstract CSSRule getOwnerRule();

    public abstract CSSRuleList getCssRules();

    public abstract int insertRule(String s, int i)
        throws DOMException;

    public abstract void deleteRule(int i)
        throws DOMException;
}
