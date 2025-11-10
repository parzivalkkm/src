// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryCatchCombiner.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.jimpleTransformations.FieldRenamer;
import soot.jbco.util.Rand;
import soot.jimple.IntConstant;
import soot.jimple.NullConstant;
import soot.toolkits.graph.BriefUnitGraph;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator, FixUndefinedLocals

public class TryCatchCombiner extends BodyTransformer
    implements IJbcoTransform
{

    public TryCatchCombiner()
    {
        totalcount = 0;
        changedcount = 0;
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
        out.println((new StringBuilder()).append("Total try blocks found: ").append(totalcount).toString());
        out.println((new StringBuilder()).append("Combined TryCatches: ").append(changedcount).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        int trapCount = 0;
        PatchingChain units = b.getUnits();
        ArrayList headList = new ArrayList();
        ArrayList trapList = new ArrayList();
        Iterator traps = b.getTraps().iterator();
        do
        {
            if(!traps.hasNext())
                break;
            Trap t = (Trap)traps.next();
            totalcount++;
            if(isRewritable(t))
            {
                headList.add(t.getBeginUnit());
                trapList.add(t);
                trapCount++;
            }
        } while(true);
        if(trapCount == 0)
            return;
        for(int i = 0; i < headList.size(); i++)
        {
            for(int j = 0; j < headList.size(); j++)
                if(i != j && headList.get(i) == headList.get(j))
                {
                    Trap t = (Trap)trapList.get(i);
                    Unit nop = Baf.v().newNopInst();
                    units.insertBeforeNoRedirect(nop, (Unit)headList.get(i));
                    headList.set(i, nop);
                    t.setBeginUnit(nop);
                }

        }

        Unit first = null;
        Iterator uit = units.iterator();
        do
        {
            if(!uit.hasNext())
                break;
            Unit unit = (Unit)uit.next();
            if(!(unit instanceof IdentityInst))
                break;
            first = unit;
        } while(true);
        if(first == null)
        {
            first = Baf.v().newNopInst();
            units.insertBefore(first, units.getFirst());
        } else
        {
            first = units.getSuccOf(first);
        }
        Collection locs = b.getLocals();
        Map stackHeightsBefore = null;
        Map bafToJLocals = (Map)Main.methods2Baf2JLocals.get(b.getMethod());
        int varCount = trapCount + 1;
        traps = b.getTraps().snapshotIterator();
        do
        {
            if(!traps.hasNext())
                break;
            Trap t = (Trap)traps.next();
            Unit begUnit = t.getBeginUnit();
            if(isRewritable(t) && Rand.getInt(10) <= weight)
            {
                stackHeightsBefore = StackTypeHeightCalculator.calculateStackHeights(b, bafToJLocals);
                boolean badType = false;
                Stack s = (Stack)((Stack)stackHeightsBefore.get(begUnit)).clone();
                if(s.size() > 0)
                {
                    int i = 0;
                    do
                    {
                        if(i >= s.size())
                            break;
                        if(s.pop() instanceof StmtAddressType)
                        {
                            badType = true;
                            break;
                        }
                        i++;
                    } while(true);
                }
                if(!badType)
                {
                    Local controlLocal = Baf.v().newLocal((new StringBuilder()).append("controlLocal_tccomb").append(trapCount).toString(), IntType.v());
                    locs.add(controlLocal);
                    Unit pushZero = Baf.v().newPushInst(IntConstant.v(0));
                    Unit storZero = Baf.v().newStoreInst(IntType.v(), controlLocal);
                    units.insertBeforeNoRedirect((Unit)pushZero.clone(), first);
                    units.insertBeforeNoRedirect((Unit)storZero.clone(), first);
                    BriefUnitGraph graph = new BriefUnitGraph(b);
                    List l = graph.getPredsOf(begUnit);
                    units.add(pushZero);
                    units.add(storZero);
                    Stack varsToLoad = new Stack();
                    s = (Stack)stackHeightsBefore.get(begUnit);
                    if(s.size() > 0)
                    {
                        for(int i = 0; i < s.size(); i++)
                        {
                            Type type = (Type)s.pop();
                            Local varLocal = Baf.v().newLocal((new StringBuilder()).append("varLocal_tccomb").append(varCount++).toString(), type);
                            locs.add(varLocal);
                            varsToLoad.push(varLocal);
                            units.add(Baf.v().newStoreInst(type, varLocal));
                            units.insertBeforeNoRedirect(FixUndefinedLocals.getPushInitializer(varLocal, type), first);
                            units.insertBeforeNoRedirect(Baf.v().newStoreInst(type, varLocal), first);
                        }

                    }
                    units.add(Baf.v().newPushInst(NullConstant.v()));
                    units.add(Baf.v().newGotoInst(begUnit));
                    for(int i = 0; i < l.size(); i++)
                    {
                        Unit pred = (Unit)l.get(i);
                        if(isIf(pred))
                        {
                            TargetArgInst ifPred = (TargetArgInst)pred;
                            if(ifPred.getTarget() == begUnit)
                                ifPred.setTarget(pushZero);
                            Unit succ = units.getSuccOf(ifPred);
                            if(succ == begUnit)
                                units.insertAfter(Baf.v().newGotoInst(pushZero), ifPred);
                            continue;
                        }
                        if((pred instanceof GotoInst) && ((GotoInst)pred).getTarget() == begUnit)
                            ((GotoInst)pred).setTarget(pushZero);
                        else
                            units.insertAfter(Baf.v().newGotoInst(pushZero), pred);
                    }

                    Unit handlerUnit = t.getHandlerUnit();
                    Unit newBeginUnit = Baf.v().newLoadInst(IntType.v(), controlLocal);
                    units.insertBefore(newBeginUnit, begUnit);
                    units.insertBefore(Baf.v().newIfNeInst(handlerUnit), begUnit);
                    units.insertBefore(Baf.v().newPopInst(RefType.v()), begUnit);
                    Local varLocal;
                    for(; varsToLoad.size() > 0; units.insertBefore(Baf.v().newLoadInst(varLocal.getType(), varLocal), begUnit))
                        varLocal = (Local)varsToLoad.pop();

                    try
                    {
                        SootField f[] = FieldRenamer.v().getRandomOpaques();
                        if(f[0] != null && f[1] != null)
                        {
                            loadBooleanValue(units, f[0], begUnit);
                            loadBooleanValue(units, f[1], begUnit);
                            units.insertBeforeNoRedirect(Baf.v().newIfCmpEqInst(BooleanType.v(), begUnit), begUnit);
                        }
                    }
                    catch(NullPointerException npe)
                    {
                        logger.debug(npe.getMessage(), npe);
                    }
                    if(Rand.getInt() % 2 == 0)
                    {
                        units.insertBeforeNoRedirect(Baf.v().newPushInst(IntConstant.v(Rand.getInt(3) + 1)), begUnit);
                        units.insertBeforeNoRedirect(Baf.v().newStoreInst(IntType.v(), controlLocal), begUnit);
                    } else
                    {
                        units.insertBeforeNoRedirect(Baf.v().newIncInst(controlLocal, IntConstant.v(Rand.getInt(3) + 1)), begUnit);
                    }
                    trapCount--;
                    t.setBeginUnit(newBeginUnit);
                    t.setHandlerUnit(newBeginUnit);
                    changedcount++;
                    if(debug)
                        StackTypeHeightCalculator.printStack(units, StackTypeHeightCalculator.calculateStackHeights(b), false);
                }
            }
        } while(true);
    }

    private void loadBooleanValue(PatchingChain units, SootField f, Unit insert)
    {
        units.insertBefore(Baf.v().newStaticGetInst(f.makeRef()), insert);
        if(f.getType() instanceof RefType)
        {
            SootMethod boolInit = ((RefType)f.getType()).getSootClass().getMethod("boolean booleanValue()");
            units.insertBefore(Baf.v().newVirtualInvokeInst(boolInit.makeRef()), insert);
        }
    }

    private boolean isIf(Unit u)
    {
        return (u instanceof TargetArgInst) && !(u instanceof GotoInst) && !(u instanceof JSRInst);
    }

    private boolean isRewritable(Trap t)
    {
        if(t.getBeginUnit() == t.getHandlerUnit())
            return false;
        SootClass exc = t.getException();
        if(exc.getName().equals("java.lang.Throwable"))
            return false;
        do
            if(exc.getName().equals("java.lang.RuntimeException"))
                return false;
        while(exc.hasSuperclass() && (exc = exc.getSuperclass()) != null);
        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jbco/bafTransformations/TryCatchCombiner);
    int totalcount;
    int changedcount;
    public static String dependancies[] = {
        "bb.jbco_j2bl", "bb.jbco_ctbcb", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_ctbcb";

}
