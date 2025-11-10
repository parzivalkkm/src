// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.Element;
import org.w3c.dom.views.AbstractView;

// Referenced classes of package org.w3c.dom.css:
//            CSSStyleDeclaration

public interface ViewCSS
    extends AbstractView
{

    public abstract CSSStyleDeclaration getComputedStyle(Element element, String s);
}
