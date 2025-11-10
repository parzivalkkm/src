// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.Element;
import org.w3c.dom.stylesheets.DocumentStyle;

// Referenced classes of package org.w3c.dom.css:
//            CSSStyleDeclaration

public interface DocumentCSS
    extends DocumentStyle
{

    public abstract CSSStyleDeclaration getOverrideStyle(Element element, String s);
}
