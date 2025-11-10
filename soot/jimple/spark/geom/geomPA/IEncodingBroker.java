// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IEncodingBroker.java

package soot.jimple.spark.geom.geomPA;

import soot.jimple.spark.pag.Node;

// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            IVarAbstraction, GeomPointsTo

public abstract class IEncodingBroker
{

    public IEncodingBroker()
    {
    }

    public abstract IVarAbstraction generateNode(Node node);

    public abstract void initFlowGraph(GeomPointsTo geompointsto);

    public abstract String getSignature();
}
