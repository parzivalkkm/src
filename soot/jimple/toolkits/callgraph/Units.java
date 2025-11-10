// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Units.java

package soot.jimple.toolkits.callgraph;

import java.util.Iterator;
import soot.Unit;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge

public final class Units
    implements Iterator
{

    public Units(Iterator edges)
    {
        this.edges = edges;
    }

    public boolean hasNext()
    {
        return edges.hasNext();
    }

    public Unit next()
    {
        Edge e = (Edge)edges.next();
        return e.srcUnit();
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public volatile Object next()
    {
        return next();
    }

    final Iterator edges;
}
