// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Propagator.java

package soot.jimple.spark.ondemand.genericutil;

import java.util.Set;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            Stack

public class Propagator
{

    public Propagator(Set marked, Stack worklist)
    {
        this.marked = marked;
        this.worklist = worklist;
    }

    public void prop(Object val)
    {
        if(marked.add(val))
            worklist.push(val);
    }

    private final Set marked;
    private final Stack worklist;
}
