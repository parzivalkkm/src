// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sources.java

package soot.jimple.toolkits.callgraph;

import java.util.Iterator;
import soot.MethodOrMethodContext;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge

public final class Sources
    implements Iterator
{

    public Sources(Iterator edges)
    {
        this.edges = edges;
    }

    public boolean hasNext()
    {
        return edges.hasNext();
    }

    public MethodOrMethodContext next()
    {
        Edge e = (Edge)edges.next();
        return e.getSrc();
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
