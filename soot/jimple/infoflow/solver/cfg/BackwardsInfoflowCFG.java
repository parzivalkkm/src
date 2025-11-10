// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BackwardsInfoflowCFG.java

package soot.jimple.infoflow.solver.cfg;

import soot.*;
import soot.jimple.toolkits.ide.icfg.BackwardsInterproceduralCFG;

// Referenced classes of package soot.jimple.infoflow.solver.cfg:
//            InfoflowCFG, IInfoflowCFG

public class BackwardsInfoflowCFG extends InfoflowCFG
{

    public BackwardsInfoflowCFG(IInfoflowCFG baseCFG)
    {
        super(new BackwardsInterproceduralCFG(baseCFG));
        this.baseCFG = baseCFG;
    }

    public IInfoflowCFG getBaseCFG()
    {
        return baseCFG;
    }

    public boolean isStaticFieldRead(SootMethod method, SootField variable)
    {
        return baseCFG.isStaticFieldRead(method, variable);
    }

    public boolean isStaticFieldUsed(SootMethod method, SootField variable)
    {
        return baseCFG.isStaticFieldUsed(method, variable);
    }

    public boolean hasSideEffects(SootMethod method)
    {
        return baseCFG.hasSideEffects(method);
    }

    public boolean methodReadsValue(SootMethod m, Value v)
    {
        return baseCFG.methodReadsValue(m, v);
    }

    public boolean methodWritesValue(SootMethod m, Value v)
    {
        return baseCFG.methodWritesValue(m, v);
    }

    public IInfoflowCFG.UnitContainer getPostdominatorOf(Unit u)
    {
        return baseCFG.getPostdominatorOf(u);
    }

    public void purge()
    {
        baseCFG.purge();
        super.purge();
    }

    private final IInfoflowCFG baseCFG;
}
