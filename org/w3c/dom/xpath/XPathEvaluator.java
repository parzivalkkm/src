// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.xpath;

import org.w3c.dom.DOMException;
import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.xpath:
//            XPathException, XPathNSResolver, XPathExpression

public interface XPathEvaluator
{

    public abstract XPathExpression createExpression(String s, XPathNSResolver xpathnsresolver)
        throws XPathException, DOMException;

    public abstract XPathNSResolver createNSResolver(Node node);

    public abstract Object evaluate(String s, Node node, XPathNSResolver xpathnsresolver, short word0, Object obj)
        throws XPathException, DOMException;
}
