// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextSensitiveCallGraph.java

package soot.jimple.toolkits.callgraph;

import java.util.Iterator;
import soot.*;

public interface ContextSensitiveCallGraph
{

    public abstract Iterator edgeSources();

    public abstract Iterator allEdges();

    public abstract Iterator edgesOutOf(Context context, SootMethod sootmethod, Unit unit);

    public abstract Iterator edgesOutOf(Context context, SootMethod sootmethod);

    public abstract Iterator edgesInto(Context context, SootMethod sootmethod);
}
