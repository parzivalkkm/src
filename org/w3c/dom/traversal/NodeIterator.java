// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.traversal;

import org.w3c.dom.DOMException;
import org.w3c.dom.Node;

// Referenced classes of package org.w3c.dom.traversal:
//            NodeFilter

public interface NodeIterator
{

    public abstract Node getRoot();

    public abstract int getWhatToShow();

    public abstract NodeFilter getFilter();

    public abstract boolean getExpandEntityReferences();

    public abstract Node nextNode()
        throws DOMException;

    public abstract Node previousNode()
        throws DOMException;

    public abstract void detach();
}
