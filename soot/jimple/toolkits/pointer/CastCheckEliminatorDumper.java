// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastCheckEliminatorDumper.java

package soot.jimple.toolkits.pointer;

import java.util.Map;
import soot.*;
import soot.toolkits.graph.BriefUnitGraph;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            CastCheckEliminator

public class CastCheckEliminatorDumper extends BodyTransformer
{

    public CastCheckEliminatorDumper(soot.Singletons.Global g)
    {
    }

    public static CastCheckEliminatorDumper v()
    {
        return G.v().soot_jimple_toolkits_pointer_CastCheckEliminatorDumper();
    }

    public String getDefaultOptions()
    {
        return "";
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        CastCheckEliminator cce = new CastCheckEliminator(new BriefUnitGraph(b));
    }
}
