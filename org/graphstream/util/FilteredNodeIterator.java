// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredNodeIterator.java

package org.graphstream.util;

import java.util.Iterator;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.util:
//            Filter

public class FilteredNodeIterator
    implements Iterator
{

    public FilteredNodeIterator(Graph g, Filter filter)
    {
        this(g.getNodeIterator(), filter);
    }

    public FilteredNodeIterator(Iterator ite, Filter filter)
    {
        globalIterator = ite;
        this.filter = filter;
        findNext();
    }

    protected void findNext()
    {
        next = null;
        do
        {
            if(!globalIterator.hasNext() || next != null)
                break;
            next = (Node)globalIterator.next();
            if(!filter.isAvailable(next))
                next = null;
        } while(true);
    }

    public boolean hasNext()
    {
        return next != null;
    }

    public Node next()
    {
        Node tmp = next;
        findNext();
        return tmp;
    }

    public void remove()
    {
    }

    public volatile Object next()
    {
        return next();
    }

    protected Iterator globalIterator;
    protected Filter filter;
    protected Node next;
}
