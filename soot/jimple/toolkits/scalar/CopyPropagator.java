// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CopyPropagator.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.CPOptions;
import soot.options.Options;
import soot.tagkit.*;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;

public class CopyPropagator extends BodyTransformer
{

    public CopyPropagator(soot.Singletons.Global g)
    {
        throwAnalysis = null;
        forceOmitExceptingUnitEdges = false;
    }

    public CopyPropagator(ThrowAnalysis ta)
    {
        throwAnalysis = null;
        forceOmitExceptingUnitEdges = false;
        throwAnalysis = ta;
    }

    public CopyPropagator(ThrowAnalysis ta, boolean forceOmitExceptingUnitEdges)
    {
        throwAnalysis = null;
        this.forceOmitExceptingUnitEdges = false;
        throwAnalysis = ta;
        this.forceOmitExceptingUnitEdges = forceOmitExceptingUnitEdges;
    }

    public static CopyPropagator v()
    {
        return G.v().soot_jimple_toolkits_scalar_CopyPropagator();
    }

    protected void internalTransform(Body b, String phaseName, Map opts)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Propagating copies...").toString());
        if(Options.v().time())
            Timers.v().propagatorTimer.start();
        Map localToDefCount = new HashMap(b.getLocalCount() * 2 + 1);
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof DefinitionStmt)
            {
                Value leftOp = ((DefinitionStmt)u).getLeftOp();
                if(leftOp instanceof Local)
                {
                    Local loc = (Local)leftOp;
                    Integer old = (Integer)localToDefCount.get(loc);
                    localToDefCount.put(loc, Integer.valueOf(old != null ? old.intValue() + 1 : 1));
                }
            }
        } while(true);
        if(throwAnalysis == null)
            throwAnalysis = Scene.v().getDefaultThrowAnalysis();
        if(!forceOmitExceptingUnitEdges)
            forceOmitExceptingUnitEdges = Options.v().omit_excepting_unit_edges();
        int fastCopyPropagationCount = 0;
        int slowCopyPropagationCount = 0;
        UnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b, throwAnalysis, forceOmitExceptingUnitEdges);
        LocalDefs localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(graph);
        CPOptions options = new CPOptions(opts);
        boolean onlyRegularLocals = options.only_regular_locals();
        boolean onlyStackLocals = options.only_stack_locals();
        boolean allLocals = onlyRegularLocals && onlyStackLocals;
        for(Iterator iterator1 = (new PseudoTopologicalOrderer()).newList(graph, false).iterator(); iterator1.hasNext();)
        {
            Unit u = (Unit)iterator1.next();
            Iterator iterator2 = u.getUseBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox useBox = (ValueBox)iterator2.next();
                Value value = useBox.getValue();
                if(value instanceof Local)
                {
                    Local l = (Local)value;
                    if(allLocals || (l.getType() instanceof NullType) || (!onlyRegularLocals || !l.isStackLocal()) && (!onlyStackLocals || l.isStackLocal()))
                    {
                        List defsOfUse = localDefs.getDefsOfAt(l, u);
                        boolean propagateDef = defsOfUse.size() == 1;
                        if(!propagateDef && defsOfUse.size() > 0)
                        {
                            boolean agrees = true;
                            Constant constVal = null;
                            boolean defAgrees;
                            for(Iterator iterator3 = defsOfUse.iterator(); iterator3.hasNext(); agrees &= defAgrees)
                            {
                                Unit defUnit = (Unit)iterator3.next();
                                defAgrees = false;
                                if(!(defUnit instanceof AssignStmt))
                                    continue;
                                Value rightOp = ((AssignStmt)defUnit).getRightOp();
                                if(!(rightOp instanceof Constant))
                                    continue;
                                if(constVal == null)
                                {
                                    constVal = (Constant)rightOp;
                                    defAgrees = true;
                                    continue;
                                }
                                if(constVal.equals(rightOp))
                                    defAgrees = true;
                            }

                            propagateDef = agrees;
                        }
                        if(propagateDef)
                        {
                            DefinitionStmt def = (DefinitionStmt)defsOfUse.get(0);
                            Value rightOp = def.getRightOp();
                            if(rightOp instanceof Constant)
                            {
                                if(useBox.canContainValue(rightOp))
                                {
                                    useBox.setValue(rightOp);
                                    copyLineTags(useBox, def);
                                }
                            } else
                            if(rightOp instanceof CastExpr)
                            {
                                CastExpr ce = (CastExpr)rightOp;
                                if(ce.getCastType() instanceof RefLikeType)
                                {
                                    Value op = ce.getOp();
                                    if(((op instanceof IntConstant) && ((IntConstant)op).value == 0 || (op instanceof LongConstant) && ((LongConstant)op).value == 0L) && useBox.canContainValue(NullConstant.v()))
                                    {
                                        useBox.setValue(NullConstant.v());
                                        copyLineTags(useBox, def);
                                    }
                                }
                            } else
                            if(rightOp instanceof Local)
                            {
                                Local m = (Local)rightOp;
                                if(l != m)
                                {
                                    Integer defCount = (Integer)localToDefCount.get(m);
                                    if(defCount == null || defCount.intValue() == 0)
                                        throw new RuntimeException((new StringBuilder()).append("Variable ").append(m).append(" used without definition!").toString());
                                    if(defCount.intValue() == 1)
                                    {
                                        useBox.setValue(m);
                                        copyLineTags(useBox, def);
                                        fastCopyPropagationCount++;
                                    } else
                                    {
                                        List path = graph.getExtendedBasicBlockPathBetween(def, u);
                                        if(path != null)
                                        {
                                            boolean isRedefined = false;
                                            Iterator pathIt = path.iterator();
                                            pathIt.next();
                                            do
                                            {
                                                if(!pathIt.hasNext())
                                                    break;
                                                Stmt s = (Stmt)pathIt.next();
                                                if(u == s)
                                                    break;
                                                if(!(s instanceof DefinitionStmt) || ((DefinitionStmt)s).getLeftOp() != m)
                                                    continue;
                                                isRedefined = true;
                                                break;
                                            } while(true);
                                            if(!isRedefined)
                                            {
                                                useBox.setValue(m);
                                                slowCopyPropagationCount++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Propagated: ").append(fastCopyPropagationCount).append(" fast copies  ").append(slowCopyPropagationCount).append(" slow copies").toString());
        if(Options.v().time())
            Timers.v().propagatorTimer.end();
    }

    public static void copyLineTags(ValueBox useBox, DefinitionStmt def)
    {
        if(!copyLineTags(useBox, ((Host) (def.getRightOpBox()))))
            copyLineTags(useBox, ((Host) (def)));
    }

    private static boolean copyLineTags(ValueBox useBox, Host host)
    {
        boolean res = false;
        Tag tag = host.getTag("SourceLnPosTag");
        if(tag != null)
        {
            useBox.addTag(tag);
            res = true;
        }
        tag = host.getTag("LineNumberTag");
        if(tag != null)
        {
            useBox.addTag(tag);
            res = true;
        }
        return res;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/CopyPropagator);
    protected ThrowAnalysis throwAnalysis;
    protected boolean forceOmitExceptingUnitEdges;

}
