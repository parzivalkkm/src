// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.traversal;

import org.w3c.dom.DOMException;
import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.traversal:
//            NodeFilter

public interface TreeWalker
{

    public abstract Node getRoot();

    public abstract int getWhatToShow();

    public abstract NodeFilter getFilter();

    public abstract boolean getExpandEntityReferences();

    public abstract Node getCurrentNode();

    public abstract void setCurrentNode(Node node)
        throws DOMException;

    public abstract Node parentNode();

    public abstract Node firstChild();

    public abstract Node lastChild();

    public abstract Node previousSibling();

    public abstract Node nextSibling();

    public abstract Node previousNode();

    public abstract Node nextNode();
}
