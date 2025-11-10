// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.traversal;

import org.w3c.dom.DOMException;
import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.traversal:
//            NodeFilter, NodeIterator, TreeWalker

public interface DocumentTraversal
{

    public abstract NodeIterator createNodeIterator(Node node, int i, NodeFilter nodefilter, boolean flag)
        throws DOMException;

    public abstract TreeWalker createTreeWalker(Node node, int i, NodeFilter nodefilter, boolean flag)
        throws DOMException;
}
