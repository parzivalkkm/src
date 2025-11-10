// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticInliner.java

package soot.jimple.toolkits.invoke;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.*;
import soot.options.Options;
import soot.tagkit.Host;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.invoke:
//            InlinerSafetyManager, SiteInliner

public class StaticInliner extends SceneTransformer
{

    public StaticInliner(soot.Singletons.Global g)
    {
    }

    public static StaticInliner v()
    {
        return G.v().soot_jimple_toolkits_invoke_StaticInliner();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        Filter explicitInvokesFilter = new Filter(new ExplicitEdgesPred());
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(phaseName).append("] Inlining methods...").toString());
        computeAverageMethodSizeAndSaveOriginalSizes();
        String modifierOptions = PhaseOptions.getString(options, "allowed-modifier-changes");
        ArrayList sitesToInline = new ArrayList();
        CallGraph cg = Scene.v().getCallGraph();
        TopologicalOrderer orderer = new TopologicalOrderer(cg);
        orderer.go();
        List order = orderer.order();
        for(ListIterator it = order.listIterator(order.size()); it.hasPrevious();)
        {
            SootMethod container = (SootMethod)it.previous();
            if(container.isConcrete() && methodToOriginalSize.containsKey(container) && explicitInvokesFilter.wrap(cg.edgesOutOf(container)).hasNext())
            {
                Iterator iterator1 = (new ArrayList(container.retrieveActiveBody().getUnits())).iterator();
                while(iterator1.hasNext()) 
                {
                    Unit u = (Unit)iterator1.next();
                    Stmt s = (Stmt)u;
                    if(s.containsInvokeExpr())
                    {
                        Targets targets = new Targets(explicitInvokesFilter.wrap(cg.edgesOutOf(s)));
                        if(targets.hasNext())
                        {
                            SootMethod target = (SootMethod)targets.next();
                            if(!targets.hasNext() && target.isConcrete() && target.getDeclaringClass().isApplicationClass() && InlinerSafetyManager.ensureInlinability(target, s, container, modifierOptions))
                                sitesToInline.add(new Host[] {
                                    target, s, container
                                });
                        }
                    }
                }
            }
        }

        float expansionFactor = PhaseOptions.getFloat(options, "expansion-factor");
        int maxContainerSize = PhaseOptions.getInt(options, "max-container-size");
        int maxInlineeSize = PhaseOptions.getInt(options, "max-inlinee-size");
        Pack jbPack = PhaseOptions.getBoolean(options, "rerun-jb") ? PackManager.v().getPack("jb") : null;
        Iterator iterator = sitesToInline.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Host site[] = (Host[])iterator.next();
            SootMethod inlinee = (SootMethod)site[0];
            int inlineeSize = inlinee.retrieveActiveBody().getUnits().size();
            SootMethod container = (SootMethod)site[2];
            int containerSize = container.retrieveActiveBody().getUnits().size();
            if(inlineeSize <= maxInlineeSize)
            {
                int inlinedSize = inlineeSize + containerSize;
                if(inlinedSize <= maxContainerSize && (float)inlinedSize <= expansionFactor * (float)((Integer)methodToOriginalSize.get(container)).intValue())
                {
                    Stmt invokeStmt = (Stmt)site[1];
                    if(InlinerSafetyManager.ensureInlinability(inlinee, invokeStmt, container, modifierOptions))
                    {
                        SiteInliner.inlineSite(inlinee, invokeStmt, container, options);
                        if(jbPack != null)
                            jbPack.apply(container.getActiveBody());
                    }
                }
            }
        } while(true);
    }

    private void computeAverageMethodSizeAndSaveOriginalSizes()
    {
        for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            Iterator methodsIt = c.methodIterator();
            while(methodsIt.hasNext()) 
            {
                SootMethod m = (SootMethod)methodsIt.next();
                if(m.isConcrete())
                {
                    int size = m.retrieveActiveBody().getUnits().size();
                    methodToOriginalSize.put(m, Integer.valueOf(size));
                }
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/invoke/StaticInliner);
    private final HashMap methodToOriginalSize = new HashMap();

}
