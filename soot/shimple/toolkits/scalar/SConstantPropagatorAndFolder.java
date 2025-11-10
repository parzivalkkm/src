// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SConstantPropagatorAndFolder.java

package soot.shimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.options.ShimpleOptions;
import soot.shimple.ShimpleBody;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.UnitValueBoxPair;
import soot.util.Chain;

// Referenced classes of package soot.shimple.toolkits.scalar:
//            SCPFAnalysis, ShimpleLocalDefs, ShimpleLocalUses, SEvaluator

public class SConstantPropagatorAndFolder extends BodyTransformer
{

    public SConstantPropagatorAndFolder(soot.Singletons.Global g)
    {
    }

    public static SConstantPropagatorAndFolder v()
    {
        return G.v().soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(!(b instanceof ShimpleBody))
            throw new RuntimeException("SConstantPropagatorAndFolder requires a ShimpleBody.");
        ShimpleBody castBody = (ShimpleBody)b;
        if(!castBody.isSSA())
            throw new RuntimeException("ShimpleBody is not in proper SSA form as required by SConstantPropagatorAndFolder. You may need to rebuild it or use ConstantPropagatorAndFolder instead.");
        sb = castBody;
        debug = Options.v().debug() || castBody.getOptions().debug();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(castBody.getMethod().getName()).append("] Propagating and folding constants (SSA)...").toString());
        SCPFAnalysis scpf = new SCPFAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(castBody));
        propagateResults(scpf.getResults());
        if(PhaseOptions.getBoolean(options, "prune-cfg"))
        {
            removeStmts(scpf.getDeadStmts());
            replaceStmts(scpf.getStmtsToReplace());
        }
    }

    protected void propagateResults(Map localToConstant)
    {
        ShimpleLocalDefs localDefs = new ShimpleLocalDefs(sb);
        ShimpleLocalUses localUses = new ShimpleLocalUses(sb);
        for(Iterator iterator = sb.getLocals().iterator(); iterator.hasNext();)
        {
            Local local = (Local)iterator.next();
            Constant constant = (Constant)localToConstant.get(local);
            if(!(constant instanceof SEvaluator.MetaConstant))
            {
                DefinitionStmt stmt = (DefinitionStmt)localDefs.getDefsOf(local).get(0);
                ValueBox defSrcBox = stmt.getRightOpBox();
                Value defSrcOld = defSrcBox.getValue();
                if(defSrcBox.canContainValue(constant))
                {
                    defSrcBox.setValue(constant);
                    if(defSrcOld instanceof UnitBoxOwner)
                        ((UnitBoxOwner)defSrcOld).clearUnitBoxes();
                } else
                if(debug)
                    logger.warn((new StringBuilder()).append("Couldn't propagate constant ").append(constant).append(" to box ").append(defSrcBox.getValue()).append(" in unit ").append(stmt).toString());
                stmt = localUses.getUsesOf(local).iterator();
                while(stmt.hasNext()) 
                {
                    UnitValueBoxPair pair = (UnitValueBoxPair)stmt.next();
                    ValueBox useBox = pair.getValueBox();
                    if(useBox.canContainValue(constant))
                        useBox.setValue(constant);
                    else
                    if(debug)
                        logger.warn((new StringBuilder()).append("Couldn't propagate constant ").append(constant).append(" to box ").append(useBox.getValue()).append(" in unit ").append(pair.getUnit()).toString());
                }
            }
        }

    }

    protected void removeStmts(List deadStmts)
    {
        Chain units = sb.getUnits();
        IfStmt dead;
        for(Iterator iterator = deadStmts.iterator(); iterator.hasNext(); dead.clearUnitBoxes())
        {
            dead = (IfStmt)iterator.next();
            units.remove(dead);
        }

    }

    protected void replaceStmts(Map stmtsToReplace)
    {
        Chain units = sb.getUnits();
        java.util.Map.Entry e;
        for(Iterator iterator = stmtsToReplace.entrySet().iterator(); iterator.hasNext(); units.swapWith(e.getKey(), e.getValue()))
            e = (java.util.Map.Entry)iterator.next();

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/toolkits/scalar/SConstantPropagatorAndFolder);
    protected ShimpleBody sb;
    protected boolean debug;

}
