// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnconditionalBranchFolder.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.shimple.Shimple;
import soot.shimple.ShimpleBody;
import soot.shimple.internal.SUnitBox;
import soot.util.Chain;

public class UnconditionalBranchFolder extends BodyTransformer
{
    private static class Transformer
    {

        public Result transform()
        {
            stmtMap.clear();
            Result res = new Result();
            Iterator stmtIt = units.iterator();
label0:
            do
            {
                Unit stmt;
                do
                {
                    if(!stmtIt.hasNext())
                        break label0;
                    stmt = (Unit)stmtIt.next();
                    if(stmt instanceof GotoStmt)
                    {
                        GotoStmt stmtAsGotoStmt = (GotoStmt)stmt;
                        Stmt gotoTarget = (Stmt)stmtAsGotoStmt.getTarget();
                        if(stmtIt.hasNext())
                        {
                            Unit successor = (Unit)units.getSuccOf(stmt);
                            if(successor == gotoTarget)
                            {
                                if(!isShimple || removalIsSafeInShimple(stmt))
                                {
                                    stmtIt.remove();
                                    res.updateCounters(BranchType.GOTO_SUCCESSOR, true);
                                } else
                                {
                                    res.updateCounters(BranchType.GOTO_SUCCESSOR, false);
                                }
                                continue label0;
                            }
                        }
                        res.updateCounters(handle(stmtAsGotoStmt, gotoTarget));
                        continue label0;
                    }
                    if(!(stmt instanceof IfStmt))
                        continue;
                    IfStmt stmtAsIfStmt = (IfStmt)stmt;
                    Stmt ifTarget = stmtAsIfStmt.getTarget();
                    if(stmtIt.hasNext())
                    {
                        Unit successor = (Unit)units.getSuccOf(stmt);
                        if(successor == ifTarget)
                        {
                            if(!isShimple || removalIsSafeInShimple(stmt))
                            {
                                stmtIt.remove();
                                res.updateCounters(BranchType.IF_SAME_TARGET, true);
                            } else
                            {
                                res.updateCounters(BranchType.IF_SAME_TARGET, false);
                            }
                            continue label0;
                        }
                        if(successor instanceof GotoStmt)
                        {
                            GotoStmt succAsGoto = (GotoStmt)successor;
                            Stmt gotoTarget = (Stmt)succAsGoto.getTarget();
                            if(gotoTarget == ifTarget)
                            {
                                if(!isShimple || removalIsSafeInShimple(stmt))
                                {
                                    stmtIt.remove();
                                    res.updateCounters(BranchType.IF_SAME_TARGET, true);
                                } else
                                {
                                    res.updateCounters(BranchType.IF_SAME_TARGET, false);
                                }
                                continue label0;
                            }
                            Unit afterSuccessor = (Unit)units.getSuccOf(successor);
                            if(afterSuccessor == ifTarget)
                            {
                                Value oldCondition = stmtAsIfStmt.getCondition();
                                if(!$assertionsDisabled && !(oldCondition instanceof ConditionExpr))
                                    throw new AssertionError();
                                stmtAsIfStmt.setCondition(UnconditionalBranchFolder.reverseCondition((ConditionExpr)oldCondition));
                                succAsGoto.setTarget(ifTarget);
                                stmtAsIfStmt.setTarget(gotoTarget);
                                ifTarget = gotoTarget;
                            }
                        }
                    }
                    res.updateCounters(handle(stmtAsIfStmt, ifTarget));
                    continue label0;
                } while(!(stmt instanceof SwitchStmt));
                SwitchStmt stmtAsSwitchStmt = (SwitchStmt)stmt;
                Iterator iterator = stmtAsSwitchStmt.getUnitBoxes().iterator();
                while(iterator.hasNext()) 
                {
                    UnitBox ub = (UnitBox)iterator.next();
                    Stmt caseTarget = (Stmt)ub.getUnit();
                    if(caseTarget instanceof GotoStmt)
                    {
                        Stmt newTarget = getFinalTarget(caseTarget);
                        if(newTarget == null || newTarget == caseTarget)
                        {
                            res.updateCounters(BranchType.GOTO_GOTO, false);
                        } else
                        {
                            ub.setUnit(newTarget);
                            res.updateCounters(BranchType.GOTO_GOTO, true);
                        }
                    }
                }
            } while(true);
            return res;
        }

        private HandleRes handle(GotoStmt gotoStmt, Stmt target)
        {
            if(!$assertionsDisabled && gotoStmt.getTarget() != target)
                throw new AssertionError();
            if(target instanceof GotoStmt)
            {
                if(!isShimple || removalIsSafeInShimple(target))
                {
                    Stmt newTarget = getFinalTarget(target);
                    if(newTarget == null)
                        newTarget = gotoStmt;
                    if(newTarget != target)
                    {
                        if(isShimple)
                        {
                            if(!$assertionsDisabled && !hasNoPointersOrSingleJumpPred(target, gotoStmt))
                                throw new AssertionError();
                            Shimple.redirectPointers(target, gotoStmt);
                        }
                        gotoStmt.setTarget(newTarget);
                        return new HandleRes(BranchType.GOTO_GOTO, true);
                    }
                }
                return new HandleRes(BranchType.GOTO_GOTO, false);
            }
            if(target instanceof IfStmt)
                return new HandleRes(BranchType.GOTO_IF, false);
            else
                return new HandleRes(BranchType.TOTAL_COUNT, false);
        }

        private HandleRes handle(IfStmt ifStmt, Stmt target)
        {
            if(!$assertionsDisabled && ifStmt.getTarget() != target)
                throw new AssertionError();
            if(target instanceof GotoStmt)
            {
                if(!isShimple || removalIsSafeInShimple(target))
                {
                    Stmt newTarget = getFinalTarget(target);
                    if(newTarget == null)
                        newTarget = ifStmt;
                    if(newTarget != target)
                    {
                        if(isShimple)
                        {
                            if(!$assertionsDisabled && !hasNoPointersOrSingleJumpPred(target, ifStmt))
                                throw new AssertionError();
                            Shimple.redirectPointers(target, ifStmt);
                        }
                        ifStmt.setTarget(newTarget);
                        return new HandleRes(BranchType.IF_TO_GOTO, true);
                    }
                }
                return new HandleRes(BranchType.IF_TO_GOTO, false);
            }
            if(target instanceof IfStmt)
            {
                if(ifStmt != target && (!isShimple || removalIsSafeInShimple(target)))
                {
                    IfStmt targetAsIfStmt = (IfStmt)target;
                    Stmt newTarget = targetAsIfStmt.getTarget();
                    if(newTarget != target && ifStmt.getCondition().equivTo(targetAsIfStmt.getCondition()))
                    {
                        if(isShimple)
                        {
                            if(!$assertionsDisabled && !hasNoPointersOrSingleJumpPred(target, ifStmt))
                                throw new AssertionError();
                            Shimple.redirectPointers(target, ifStmt);
                        }
                        ifStmt.setTarget(newTarget);
                        return new HandleRes(BranchType.IF_TO_IF, true);
                    }
                }
                return new HandleRes(BranchType.IF_TO_IF, false);
            } else
            {
                return new HandleRes(BranchType.TOTAL_COUNT, false);
            }
        }

        private Stmt getFinalTarget(Stmt stmt)
        {
            if(!(stmt instanceof GotoStmt))
                return stmt;
            stmtMap.put(stmt, stmt);
            Stmt target = (Stmt)((GotoStmt)stmt).getTarget();
            Stmt finalTarget;
            if(stmtMap.containsKey(target))
            {
                finalTarget = (Stmt)stmtMap.get(target);
                if(finalTarget == target)
                    finalTarget = null;
            } else
            {
                finalTarget = getFinalTarget(target);
            }
            stmtMap.put(stmt, finalTarget);
            return finalTarget;
        }

        private boolean removalIsSafeInShimple(Unit stmt)
        {
            Unit chainPred = (Unit)units.getPredOf(stmt);
            if(chainPred == null)
                return true;
            List boxesPointingToThis = stmt.getBoxesPointingToThis();
            if(boxesPointingToThis.isEmpty())
                return true;
            boolean hasBackref = false;
            HashSet predBoxes = new HashSet();
            for(Iterator iterator = boxesPointingToThis.iterator(); iterator.hasNext();)
            {
                UnitBox ub = (UnitBox)iterator.next();
                if(ub.isBranchTarget())
                {
                    if(!$assertionsDisabled && stmt != ub.getUnit())
                        throw new AssertionError();
                    predBoxes.add(ub);
                } else
                {
                    if(!$assertionsDisabled && !(ub instanceof SUnitBox))
                        throw new AssertionError();
                    hasBackref = true;
                }
            }

            if(!hasBackref)
                return true;
            int predecessorCount = predBoxes.size();
            if(predecessorCount > 1)
                return false;
            if(chainPred.fallsThrough() && Collections.disjoint(chainPred.getUnitBoxes(), predBoxes))
                predecessorCount++;
            return predecessorCount == 1;
        }

        private boolean hasNoPointersOrSingleJumpPred(Unit toRemove, Unit jumpPred)
        {
            boolean hasBackref = false;
            HashSet predBoxes = new HashSet();
            for(Iterator iterator = toRemove.getBoxesPointingToThis().iterator(); iterator.hasNext();)
            {
                UnitBox ub = (UnitBox)iterator.next();
                if(ub.isBranchTarget())
                {
                    if(!$assertionsDisabled && toRemove != ub.getUnit())
                        throw new AssertionError();
                    predBoxes.add(ub);
                } else
                {
                    if(!$assertionsDisabled && !(ub instanceof SUnitBox))
                        throw new AssertionError();
                    hasBackref = true;
                }
            }

            if(!hasBackref)
                return true;
            if(predBoxes.size() != 1 || !jumpPred.getUnitBoxes().containsAll(predBoxes))
            {
                return false;
            } else
            {
                Unit chainPred = (Unit)units.getPredOf(toRemove);
                return chainPred == null || !chainPred.fallsThrough();
            }
        }

        private final Map stmtMap = new HashMap();
        private final boolean isShimple;
        private final Chain units;
        static final boolean $assertionsDisabled = !soot/jimple/toolkits/scalar/UnconditionalBranchFolder.desiredAssertionStatus();


        public Transformer(StmtBody body)
        {
            isShimple = body instanceof ShimpleBody;
            units = body.getUnits();
        }
    }

    private static class Result
    {

        public void updateCounters(HandleRes r)
        {
            updateCounters(r.type, r.fixed);
        }

        public void updateCounters(BranchType type, boolean fixed)
        {
            int indexTotal = BranchType.TOTAL_COUNT.ordinal();
            int indexUpdate = type.ordinal();
            boolean updatingTotal = indexUpdate == indexTotal;
            if(updatingTotal && fixed)
                throw new IllegalArgumentException("Cannot mark TOTAL as fixed!");
            numFound[indexTotal]++;
            if(!updatingTotal)
                numFound[indexUpdate]++;
            if(fixed)
            {
                modified = true;
                numFixed[indexTotal]++;
                numFixed[indexUpdate]++;
            }
        }

        public int getNumFound(BranchType type)
        {
            int indexCurrType = type.ordinal();
            return numFound[indexCurrType];
        }

        public int getNumFixed(BranchType type)
        {
            int indexCurrType = type.ordinal();
            return numFixed[indexCurrType];
        }

        private final int numFound[];
        private final int numFixed[];
        private boolean modified;


        private Result()
        {
            numFound = new int[BranchType.values().length];
            numFixed = new int[BranchType.values().length];
        }

    }

    private static class HandleRes
    {

        final BranchType type;
        final boolean fixed;

        public HandleRes(BranchType type, boolean fixed)
        {
            this.type = type;
            this.fixed = fixed;
        }
    }

    private static final class BranchType extends Enum
    {

        public static BranchType[] values()
        {
            return (BranchType[])$VALUES.clone();
        }

        public static BranchType valueOf(String name)
        {
            return (BranchType)Enum.valueOf(soot/jimple/toolkits/scalar/UnconditionalBranchFolder$BranchType, name);
        }

        public static final BranchType TOTAL_COUNT;
        public static final BranchType GOTO_GOTO;
        public static final BranchType IF_TO_GOTO;
        public static final BranchType GOTO_IF;
        public static final BranchType IF_TO_IF;
        public static final BranchType IF_SAME_TARGET;
        public static final BranchType GOTO_SUCCESSOR;
        private static final BranchType $VALUES[];

        static 
        {
            TOTAL_COUNT = new BranchType("TOTAL_COUNT", 0);
            GOTO_GOTO = new BranchType("GOTO_GOTO", 1);
            IF_TO_GOTO = new BranchType("IF_TO_GOTO", 2);
            GOTO_IF = new BranchType("GOTO_IF", 3);
            IF_TO_IF = new BranchType("IF_TO_IF", 4);
            IF_SAME_TARGET = new BranchType("IF_SAME_TARGET", 5);
            GOTO_SUCCESSOR = new BranchType("GOTO_SUCCESSOR", 6);
            $VALUES = (new BranchType[] {
                TOTAL_COUNT, GOTO_GOTO, IF_TO_GOTO, GOTO_IF, IF_TO_IF, IF_SAME_TARGET, GOTO_SUCCESSOR
            });
        }

        private BranchType(String s, int i)
        {
            super(s, i);
        }
    }


    public UnconditionalBranchFolder(soot.Singletons.Global g)
    {
    }

    public static UnconditionalBranchFolder v()
    {
        return G.v().soot_jimple_toolkits_scalar_UnconditionalBranchFolder();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        boolean verbose = Options.v().verbose();
        if(verbose)
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Folding unconditional branches...").toString());
        Transformer transformer = new Transformer((StmtBody)b);
        int iter = 0;
        Result res;
        do
        {
            res = transformer.transform();
            if(verbose)
            {
                iter++;
                logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     ").append(res.getNumFixed(BranchType.TOTAL_COUNT)).append(" of ").append(res.getNumFound(BranchType.TOTAL_COUNT)).append(" branches folded in iteration ").append(iter).append(".").toString());
            }
        } while(res.modified);
    }

    public static ConditionExpr reverseCondition(ConditionExpr cond)
    {
        ConditionExpr newExpr;
        if(cond instanceof EqExpr)
            newExpr = Jimple.v().newNeExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof NeExpr)
            newExpr = Jimple.v().newEqExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof GtExpr)
            newExpr = Jimple.v().newLeExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof GeExpr)
            newExpr = Jimple.v().newLtExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof LtExpr)
            newExpr = Jimple.v().newGeExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof LeExpr)
            newExpr = Jimple.v().newGtExpr(cond.getOp1(), cond.getOp2());
        else
            throw new RuntimeException("Unknown ConditionExpr");
        newExpr.getOp1Box().addAllTagsOf(cond.getOp1Box());
        newExpr.getOp2Box().addAllTagsOf(cond.getOp2Box());
        return newExpr;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/UnconditionalBranchFolder);

}
