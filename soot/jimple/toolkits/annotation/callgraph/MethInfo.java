// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethInfo.java

package soot.jimple.toolkits.annotation.callgraph;

import soot.Kind;
import soot.SootMethod;

public class MethInfo
{

    public MethInfo(SootMethod meth, boolean b, Kind kind)
    {
        method(meth);
        canExpandCollapse(b);
        edgeKind(kind);
    }

    public Kind edgeKind()
    {
        return edgeKind;
    }

    public void edgeKind(Kind kind)
    {
        edgeKind = kind;
    }

    public boolean canExpandCollapse()
    {
        return canExpandCollapse;
    }

    public void canExpandCollapse(boolean b)
    {
        canExpandCollapse = b;
    }

    public SootMethod method()
    {
        return method;
    }

    public void method(SootMethod m)
    {
        method = m;
    }

    private SootMethod method;
    private boolean canExpandCollapse;
    private Kind edgeKind;
}
