// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteredEdgeIterator.java

package org.graphstream.util;

import java.util.Iterator;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Graph;

// Referenced classes of package org.graphstream.util:
//            Filter

public class FilteredEdgeIterator
    implements Iterator
{

    public FilteredEdgeIterator(Graph g, Filter filter)
    {
        this(g.getEdgeIterator(), filter);
    }

    public FilteredEdgeIterator(Iterator ite, Filter filter)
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
            next = (Edge)globalIterator.next();
            if(!filter.isAvailable(next))
                next = null;
        } while(true);
    }

    public boolean hasNext()
    {
        return next != null;
    }

    public Edge next()
    {
        Edge tmp = next;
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
    protected Edge next;
}
