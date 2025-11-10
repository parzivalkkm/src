// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Filter.java

package soot.jimple.toolkits.callgraph;

import java.util.Iterator;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge, EdgePredicate

public class Filter
    implements Iterator
{

    public Filter(EdgePredicate pred)
    {
        next = null;
        this.pred = pred;
    }

    public Iterator wrap(Iterator source)
    {
        this.source = source;
        advance();
        return this;
    }

    private void advance()
    {
        while(source.hasNext()) 
        {
            next = (Edge)source.next();
            if(pred.want(next))
                return;
        }
        next = null;
    }

    public boolean hasNext()
    {
        return next != null;
    }

    public Edge next()
    {
        Edge ret = next;
        advance();
        return ret;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public volatile Object next()
    {
        return next();
    }

    private final EdgePredicate pred;
    private Iterator source;
    private Edge next;
}
