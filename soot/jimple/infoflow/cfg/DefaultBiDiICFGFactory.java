// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultBiDiICFGFactory.java

package soot.jimple.infoflow.cfg;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Body;
import soot.Scene;
import soot.dexpler.DalvikThrowAnalysis;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.cfg.InfoflowCFG;
import soot.jimple.toolkits.ide.icfg.*;
import soot.toolkits.graph.*;

// Referenced classes of package soot.jimple.infoflow.cfg:
//            BiDirICFGFactory

public class DefaultBiDiICFGFactory
    implements BiDirICFGFactory
{

    public DefaultBiDiICFGFactory()
    {
        isAndroid = false;
    }

    public IInfoflowCFG buildBiDirICFG(soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm callgraphAlgorithm, boolean enableExceptions)
    {
        if(callgraphAlgorithm == soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm.OnDemand)
        {
            long beforeClassLoading = System.nanoTime();
            OnTheFlyJimpleBasedICFG.loadAllClassesOnClassPathToSignatures();
            logger.info("Class loading took {} seconds", Double.valueOf((double)(System.nanoTime() - beforeClassLoading) / 1000000000D));
            long beforeHierarchy = System.nanoTime();
            Scene.v().getOrMakeFastHierarchy();
            if(!$assertionsDisabled && !Scene.v().hasFastHierarchy())
            {
                throw new AssertionError();
            } else
            {
                logger.info("Hierarchy building took {} seconds", Double.valueOf((double)(System.nanoTime() - beforeHierarchy) / 1000000000D));
                long beforeCFG = System.nanoTime();
                IInfoflowCFG cfg = new InfoflowCFG(new OnTheFlyJimpleBasedICFG(Scene.v().getEntryPoints()));
                logger.info("CFG generation took {} seconds", Double.valueOf((double)(System.nanoTime() - beforeCFG) / 1000000000D));
                return cfg;
            }
        } else
        {
            BiDiInterproceduralCFG baseCFG = getBaseCFG(enableExceptions);
            return new InfoflowCFG(baseCFG);
        }
    }

    protected BiDiInterproceduralCFG getBaseCFG(boolean enableExceptions)
    {
        JimpleBasedInterproceduralCFG baseCFG = null;
        if(isAndroid)
            baseCFG = new JimpleBasedInterproceduralCFG(enableExceptions, true) {

                protected DirectedGraph makeGraph(Body body)
                {
                    return ((DirectedGraph) (enableExceptions ? ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, DalvikThrowAnalysis.interproc(), true) : new BriefUnitGraph(body)));
                }

                final DefaultBiDiICFGFactory this$0;

            
            {
                this.this$0 = DefaultBiDiICFGFactory.this;
                super(x0, x1);
            }
            }
;
        else
            baseCFG = new JimpleBasedInterproceduralCFG(enableExceptions, true);
        baseCFG.setIncludePhantomCallees(true);
        return baseCFG;
    }

    public void setIsAndroid(boolean isAndroid)
    {
        this.isAndroid = isAndroid;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    protected boolean isAndroid;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/cfg/DefaultBiDiICFGFactory.desiredAssertionStatus();

}
