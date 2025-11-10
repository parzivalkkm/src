// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GotoInstrumenter.java

package soot.jbco.jimpleTransformations;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.jimple.*;
import soot.util.Chain;

public class GotoInstrumenter extends BodyTransformer
    implements IJbcoTransform
{

    public GotoInstrumenter()
    {
        trapsAdded = 0;
        gotosInstrumented = 0;
    }

    public String getName()
    {
        return "jtp.jbco_gia";
    }

    public String[] getDependencies()
    {
        return (String[])Arrays.copyOf(dependencies, dependencies.length);
    }

    public void outputSummary()
    {
        logger.info("Instrumented {} GOTOs, added {} traps.", Integer.valueOf(gotosInstrumented), Integer.valueOf(trapsAdded));
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if("<init>".equals(body.getMethod().getName()) || "<clinit>".equals(body.getMethod().getName()))
        {
            if(isVerbose())
                logger.info("Skipping {} method GOTO instrumentation as it is constructor/initializer.", body.getMethod().getSignature());
            return;
        }
        if(Main.getWeight(phaseName, body.getMethod().getSignature()) == 0)
            return;
        PatchingChain units = body.getUnits();
        int precedingFirstNotIdentityIndex = 0;
        Unit precedingFirstNotIdentity = null;
        Iterator iterator = units.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            if(!(unit instanceof IdentityStmt))
                break;
            precedingFirstNotIdentity = unit;
            precedingFirstNotIdentityIndex++;
        } while(true);
        int unitsLeft = units.size() - precedingFirstNotIdentityIndex;
        if(unitsLeft < 8)
        {
            if(isVerbose())
                logger.info("Skipping {} method GOTO instrumentation as it is too small.", body.getMethod().getSignature());
            return;
        }
        int tries = 0;
        int unitsQuantityToReorder = 0;
        Unit selectedUnit;
        do
        {
            if(tries >= 10)
                break;
            unitsQuantityToReorder = Rand.getInt(unitsLeft - 2) + 1;
            tries++;
            selectedUnit = (Unit)Iterables.get(units, precedingFirstNotIdentityIndex + unitsQuantityToReorder);
        } while(isExceptionCaught(selectedUnit, units, body.getTraps()));
        if(tries >= 10)
            return;
        if(isVerbose())
            logger.info("Adding GOTOs to \"{}\".", body.getMethod().getName());
        Unit first = precedingFirstNotIdentity != null ? precedingFirstNotIdentity : units.getFirst();
        Unit firstReorderingUnit = units.getSuccOf(first);
        Unit reorderingUnit = firstReorderingUnit;
        for(int reorder = 0; reorder < unitsQuantityToReorder; reorder++)
        {
            UnitBox pointingToReorderingUnit[] = (UnitBox[])reorderingUnit.getBoxesPointingToThis().toArray(EMPTY_UNIT_BOX_ARRAY);
            UnitBox aunitbox[] = pointingToReorderingUnit;
            int i = aunitbox.length;
            for(int j = 0; j < i; j++)
            {
                UnitBox element = aunitbox[j];
                reorderingUnit.removeBoxPointingToThis(element);
            }

            Unit nextReorderingUnit = units.getSuccOf(reorderingUnit);
            units.remove(reorderingUnit);
            units.add(reorderingUnit);
            UnitBox aunitbox1[] = pointingToReorderingUnit;
            int k = aunitbox1.length;
            for(int l = 0; l < k; l++)
            {
                UnitBox element = aunitbox1[l];
                reorderingUnit.addBoxPointingToThis(element);
            }

            reorderingUnit = nextReorderingUnit;
        }

        Unit firstReorderingNotGotoStmt = (first instanceof GotoStmt) ? ((GotoStmt)first).getTargetBox().getUnit() : firstReorderingUnit;
        GotoStmt gotoFirstReorderingNotGotoStmt = Jimple.v().newGotoStmt(firstReorderingNotGotoStmt);
        units.insertBeforeNoRedirect(gotoFirstReorderingNotGotoStmt, reorderingUnit);
        if(units.getLast().fallsThrough())
        {
            Stmt gotoStmt = (reorderingUnit instanceof GotoStmt) ? ((Stmt) (Jimple.v().newGotoStmt(((GotoStmt)reorderingUnit).getTargetBox().getUnit()))) : ((Stmt) (Jimple.v().newGotoStmt(reorderingUnit)));
            units.add(gotoStmt);
        }
        gotosInstrumented++;
        Unit secondReorderedUnit = units.getSuccOf(firstReorderingNotGotoStmt);
        if(secondReorderedUnit == null || secondReorderedUnit.equals(units.getLast()) && (secondReorderedUnit instanceof IdentityStmt))
        {
            if(firstReorderingNotGotoStmt instanceof IdentityStmt)
            {
                if(isVerbose())
                    logger.info("Skipping adding try-catch block at \"{}\".", body.getMethod().getSignature());
                return;
            }
            secondReorderedUnit = firstReorderingNotGotoStmt;
        }
        RefType throwable = Scene.v().getRefType("java.lang.Throwable");
        Local caughtExceptionLocal = Jimple.v().newLocal("jbco_gi_caughtExceptionLocal", throwable);
        body.getLocals().add(caughtExceptionLocal);
        Unit caughtExceptionHandler = Jimple.v().newIdentityStmt(caughtExceptionLocal, Jimple.v().newCaughtExceptionRef());
        units.add(caughtExceptionHandler);
        units.add(Jimple.v().newThrowStmt(caughtExceptionLocal));
        Iterator reorderedUnitsIterator = units.iterator(secondReorderedUnit, units.getPredOf(caughtExceptionHandler));
        Unit trapEndUnit;
        for(trapEndUnit = (Unit)reorderedUnitsIterator.next(); (trapEndUnit instanceof IdentityStmt) && reorderedUnitsIterator.hasNext(); trapEndUnit = (Unit)reorderedUnitsIterator.next());
        trapEndUnit = units.getSuccOf(trapEndUnit);
        body.getTraps().add(Jimple.v().newTrap(throwable.getSootClass(), units.getPredOf(firstReorderingNotGotoStmt), trapEndUnit, caughtExceptionHandler));
        trapsAdded++;
    }

    private static boolean isExceptionCaught(Unit unit, Chain units, Chain traps)
    {
        for(Iterator iterator = traps.iterator(); iterator.hasNext();)
        {
            Trap trap = (Trap)iterator.next();
            Unit end = trap.getEndUnit();
            if(end.equals(unit))
                return true;
            Iterator unitsInTryIterator = units.iterator(trap.getBeginUnit(), units.getPredOf(end));
            if(Iterators.contains(unitsInTryIterator, unit))
                return true;
        }

        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jbco/jimpleTransformations/GotoInstrumenter);
    public static final String name = "jtp.jbco_gia";
    public static final String dependencies[] = {
        "jtp.jbco_gia"
    };
    private int trapsAdded;
    private int gotosInstrumented;
    private static final UnitBox EMPTY_UNIT_BOX_ARRAY[] = new UnitBox[0];
    private static final int MAX_TRIES_TO_GET_REORDER_COUNT = 10;

}
