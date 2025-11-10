// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Shimple.java

package soot.shimple;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.AssignStmt;
import soot.jimple.JimpleBody;
import soot.options.Options;
import soot.options.ShimpleOptions;
import soot.shimple.internal.SPhiExpr;
import soot.shimple.internal.SPiExpr;
import soot.toolkits.scalar.ValueUnitPair;
import soot.util.Chain;

// Referenced classes of package soot.shimple:
//            ShimpleBody, PhiExpr, PiExpr, ShimpleExpr

public class Shimple
{

    public Shimple(soot.Singletons.Global g)
    {
    }

    public static Shimple v()
    {
        return G.v().soot_shimple_Shimple();
    }

    public ShimpleBody newBody(SootMethod m)
    {
        Map options = PhaseOptions.v().getPhaseOptions("shimple");
        return new ShimpleBody(m, options);
    }

    public ShimpleBody newBody(SootMethod m, Map options)
    {
        return new ShimpleBody(m, options);
    }

    public ShimpleBody newBody(Body b)
    {
        Map options = PhaseOptions.v().getPhaseOptions("shimple");
        return new ShimpleBody(b, options);
    }

    public ShimpleBody newBody(Body b, Map options)
    {
        return new ShimpleBody(b, options);
    }

    public PhiExpr newPhiExpr(Local leftLocal, List preds)
    {
        return new SPhiExpr(leftLocal, preds);
    }

    public PiExpr newPiExpr(Local local, Unit predicate, Object targetKey)
    {
        return new SPiExpr(local, predicate, targetKey);
    }

    public PhiExpr newPhiExpr(List args, List preds)
    {
        return new SPhiExpr(args, preds);
    }

    public JimpleBody newJimpleBody(ShimpleBody body)
    {
        return body.toJimpleBody();
    }

    public static boolean isPhiExpr(Value value)
    {
        return value instanceof PhiExpr;
    }

    public static boolean isPhiNode(Unit unit)
    {
        return getPhiExpr(unit) != null;
    }

    public static PhiExpr getPhiExpr(Unit unit)
    {
        if(unit instanceof AssignStmt)
        {
            Value right = ((AssignStmt)unit).getRightOp();
            if(isPhiExpr(right))
                return (PhiExpr)right;
        }
        return null;
    }

    public static boolean isPiExpr(Value value)
    {
        return value instanceof PiExpr;
    }

    public static boolean isPiNode(Unit unit)
    {
        return getPiExpr(unit) != null;
    }

    public static PiExpr getPiExpr(Unit unit)
    {
        if(unit instanceof AssignStmt)
        {
            Value right = ((AssignStmt)unit).getRightOp();
            if(isPiExpr(right))
                return (PiExpr)right;
        }
        return null;
    }

    public static Local getLhsLocal(Unit unit)
    {
        if(unit instanceof AssignStmt)
        {
            AssignStmt assign = (AssignStmt)unit;
            if(assign.getRightOp() instanceof ShimpleExpr)
                return (Local)assign.getLeftOp();
        }
        return null;
    }

    public static void redirectToPreds(Body body, Unit remove)
    {
        boolean debug;
        Chain units;
        Set preds;
        Set phis;
label0:
        {
label1:
            {
                if(remove.getBoxesPointingToThis().isEmpty())
                    return;
                debug = Options.v().debug();
                if(body instanceof ShimpleBody)
                    debug |= ((ShimpleBody)body).getOptions().debug();
                units = body.getUnits();
                preds = new HashSet();
                phis = new HashSet();
                if(!remove.equals(units.getFirst()))
                {
                    Unit possiblePred = (Unit)units.getPredOf(remove);
                    if(possiblePred.fallsThrough())
                        preds.add(possiblePred);
                }
                for(Iterator iterator = units.iterator(); iterator.hasNext();)
                {
                    Unit unit = (Unit)iterator.next();
                    Iterator iterator3 = unit.getUnitBoxes().iterator();
                    while(iterator3.hasNext()) 
                    {
                        UnitBox targetBox = (UnitBox)iterator3.next();
                        if(remove.equals(targetBox.getUnit()))
                            if(targetBox.isBranchTarget())
                            {
                                preds.add(unit);
                            } else
                            {
                                PhiExpr phiExpr = getPhiExpr(unit);
                                if(phiExpr != null)
                                    phis.add(phiExpr);
                            }
                    }
                }

                if(!phis.isEmpty())
                    break label0;
                if(!debug)
                    break label1;
                Iterator iterator1 = remove.getBoxesPointingToThis().iterator();
                UnitBox u;
                do
                {
                    if(!iterator1.hasNext())
                        break label1;
                    u = (UnitBox)iterator1.next();
                } while(u.isBranchTarget());
                logger.warn((new StringBuilder()).append("Orphaned UnitBoxes to ").append(remove).append("? Shimple.redirectToPreds is giving up.").toString());
            }
            return;
        }
        if(preds.isEmpty())
        {
            if(debug)
                logger.warn((new StringBuilder()).append("Shimple.redirectToPreds found no predecessors for ").append(remove).append(" in ").append(body.getMethod()).append(".").toString());
            if(!remove.equals(units.getFirst()))
            {
                Unit pred = (Unit)units.getPredOf(remove);
                if(debug)
                    logger.warn((new StringBuilder()).append("Falling back to immediate chain predecessor: ").append(pred).append(".").toString());
                preds.add(pred);
            } else
            if(!remove.equals(units.getLast()))
            {
                Unit succ = (Unit)units.getSuccOf(remove);
                if(debug)
                    logger.warn((new StringBuilder()).append("Falling back to immediate chain successor: ").append(succ).append(".").toString());
                preds.add(succ);
            } else
            {
                throw new RuntimeException("Assertion failed.");
            }
        }
        for(Iterator iterator2 = phis.iterator(); iterator2.hasNext();)
        {
            PhiExpr phiExpr = (PhiExpr)iterator2.next();
            ValueUnitPair argBox = phiExpr.getArgBox(remove);
            if(argBox == null)
                throw new RuntimeException("Assertion failed.");
            Value arg = argBox.getValue();
            phiExpr.removeArg(argBox);
            Iterator iterator4 = preds.iterator();
            while(iterator4.hasNext()) 
            {
                Unit pred = (Unit)iterator4.next();
                boolean added = phiExpr.addArg(arg, pred);
                if(!added)
                {
                    BriefUnitPrinter prtr = new BriefUnitPrinter(body);
                    prtr.setIndent("");
                    phiExpr.toString(prtr);
                    logger.warn((new StringBuilder()).append("Shimple.redirectToPreds failed to add ").append(arg).append(" (for predecessor: ").append(pred).append(") to ").append(prtr.toString()).append(" in ").append(body.getMethod()).append(".").toString());
                }
            }
        }

    }

    public static void redirectPointers(Unit oldLocation, Unit newLocation)
    {
        Iterator iterator = (new ArrayList(oldLocation.getBoxesPointingToThis())).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            UnitBox box = (UnitBox)iterator.next();
            if(box.getUnit() != oldLocation)
                throw new RuntimeException("Something weird's happening");
            if(!box.isBranchTarget())
                box.setUnit(newLocation);
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/Shimple);
    public static final String IFALIAS = "IfAlias";
    public static final String MAYMODIFY = "MayModify";
    public static final String PHI = "Phi";
    public static final String PI = "Pi";
    public static final String PHASE = "shimple";

}
