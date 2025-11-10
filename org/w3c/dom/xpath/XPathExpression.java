// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.xpath;

import org.w3c.dom.DOMException;
import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.xpath:
//            XPathException

public interface XPathExpression
{

    public abstract Object evaluate(Node node, short word0, Object obj)
        throws XPathException, DOMException;
}
