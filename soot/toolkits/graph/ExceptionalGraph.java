// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionalGraph.java

package soot.toolkits.graph;

import java.util.Collection;
import java.util.List;
import soot.Body;
import soot.Trap;
import soot.toolkits.exceptions.ThrowableSet;

// Referenced classes of package soot.toolkits.graph:
//            DirectedBodyGraph

public interface ExceptionalGraph
    extends DirectedBodyGraph
{
    public static interface ExceptionDest
    {

        public abstract Trap getTrap();

        public abstract ThrowableSet getThrowables();

        public abstract Object getHandlerNode();
    }


    public abstract Body getBody();

    public abstract List getUnexceptionalPredsOf(Object obj);

    public abstract List getUnexceptionalSuccsOf(Object obj);

    public abstract List getExceptionalPredsOf(Object obj);

    public abstract List getExceptionalSuccsOf(Object obj);

    public abstract Collection getExceptionDests(Object obj);
}
