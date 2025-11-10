// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceInvokeEdgesPred.java

package soot.jimple.toolkits.callgraph;


// Referenced classes of package soot.jimple.toolkits.callgraph:
//            EdgePredicate, Edge

public class InstanceInvokeEdgesPred
    implements EdgePredicate
{

    public InstanceInvokeEdgesPred()
    {
    }

    public boolean want(Edge e)
    {
        return e.isInstance();
    }
}
