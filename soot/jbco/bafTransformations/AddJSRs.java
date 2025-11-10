// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AddJSRs.java

package soot.jbco.bafTransformations;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.BodyBuilder;
import soot.jbco.util.Rand;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class AddJSRs extends BodyTransformer
    implements IJbcoTransform
{

    public AddJSRs()
    {
        jsrcount = 0;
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
        logger.info("{} If/Gotos replaced with JSRs.", Integer.valueOf(jsrcount));
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        boolean fallsthrough = false;
        HashMap trapsToHandler = new HashMap();
        Trap t;
        for(Iterator iterator = b.getTraps().iterator(); iterator.hasNext(); trapsToHandler.put(t, t.getHandlerUnit()))
            t = (Trap)iterator.next();

        List targets = new ArrayList();
        List seenUts = new ArrayList();
        HashMap switches = new HashMap();
        HashMap switchDefs = new HashMap();
        HashMap ignoreJumps = new HashMap();
        PatchingChain u = b.getUnits();
        Iterator it;
        Unit unit;
        for(it = u.snapshotIterator(); it.hasNext(); seenUts.add(unit))
        {
            unit = (Unit)it.next();
            if(unit instanceof TargetArgInst)
            {
                TargetArgInst ti = (TargetArgInst)unit;
                Unit tu = ti.getTarget();
                if(Rand.getInt(10) > weight)
                    ignoreJumps.put(ti, tu);
                else
                if(!targets.contains(tu))
                    targets.add(tu);
            }
            if(unit instanceof TableSwitchInst)
            {
                TableSwitchInst ts = (TableSwitchInst)unit;
                switches.put(unit, new ArrayList(ts.getTargets()));
                switchDefs.put(unit, ts.getDefaultTarget());
                continue;
            }
            if(unit instanceof LookupSwitchInst)
            {
                LookupSwitchInst ls = (LookupSwitchInst)unit;
                switches.put(unit, new ArrayList(ls.getTargets()));
                switchDefs.put(unit, ls.getDefaultTarget());
            }
        }

        it = u.snapshotIterator();
        ArrayList processedLabels = new ArrayList();
        HashMap builtJsrs = new HashMap();
        HashMap popsBuilt = new HashMap();
        Unit unit;
        for(Unit prev = null; it.hasNext(); prev = unit)
        {
            unit = (Unit)it.next();
            if(targets.contains(unit))
            {
                if(fallsthrough)
                {
                    JSRInst ji = Baf.v().newJSRInst(unit);
                    builtJsrs.put(unit, ji);
                    u.insertAfter(ji, prev);
                    jsrcount++;
                }
                soot.baf.PopInst pop = Baf.v().newPopInst(RefType.v());
                u.insertBefore(pop, unit);
                processedLabels.add(unit);
                popsBuilt.put(pop, unit);
            }
            fallsthrough = unit.fallsThrough();
        }

        it = u.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit unit = (Unit)it.next();
            if(!builtJsrs.containsValue(unit) && ((unit instanceof TargetArgInst) && !ignoreJumps.containsKey(unit)))
            {
                TargetArgInst ti = (TargetArgInst)unit;
                Unit tu = ti.getTarget();
                if(!popsBuilt.containsKey(tu))
                    throw new RuntimeException("It appears a target was found that was not updated with a POP.\n\"This makes no sense,\" said the bug as it flew through the code.");
                JSRInst ji = (JSRInst)builtJsrs.get(popsBuilt.get(tu));
                if(BodyBuilder.isBafIf(unit))
                {
                    if(Rand.getInt(10) > weight)
                        ti.setTarget((Unit)popsBuilt.get(tu));
                    else
                    if(ji != null)
                    {
                        ti.setTarget(ji);
                    } else
                    {
                        ji = Baf.v().newJSRInst(tu);
                        u.insertAfter(ji, u.getPredOf(tu));
                        ti.setTarget(ji);
                        builtJsrs.put(popsBuilt.get(tu), ji);
                        jsrcount++;
                    }
                } else
                if(unit instanceof GotoInst)
                    if(ji != null)
                    {
                        if(Rand.getInt(10) < weight)
                            ((GotoInst)unit).setTarget(ji);
                        else
                            ((GotoInst)unit).setTarget((Unit)popsBuilt.get(tu));
                    } else
                    {
                        ((GotoInst)unit).setTarget((Unit)popsBuilt.get(tu));
                    }
            }
        } while(true);
        Trap t;
        for(Iterator iterator1 = trapsToHandler.keySet().iterator(); iterator1.hasNext(); t.setHandlerUnit((Unit)trapsToHandler.get(t)))
            t = (Trap)iterator1.next();

        Iterator iterator2 = ignoreJumps.keySet().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            TargetArgInst ti = (TargetArgInst)iterator2.next();
            if(popsBuilt.containsKey(ti.getTarget()))
                ti.setTarget((Unit)popsBuilt.get(ti.getTarget()));
        } while(true);
        targets.clear();
        it = u.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit unit = (Unit)it.next();
            if(unit instanceof TargetArgInst)
            {
                Unit targ = ((TargetArgInst)unit).getTarget();
                if(!targets.contains(targ))
                    targets.add(targ);
            }
        } while(true);
        it = popsBuilt.keySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit pop = (Unit)it.next();
            if(!targets.contains(pop))
                u.remove(pop);
        } while(true);
        it = switches.keySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit sw = (Unit)it.next();
            List targs = (List)switches.get(sw);
            for(int i = 0; i < targs.size(); i++)
            {
                if(Rand.getInt(10) > weight)
                    continue;
                Unit unit = (Unit)targs.get(i);
                Unit ji = (Unit)builtJsrs.get(unit);
                if(ji != null)
                    targs.set(i, ji);
            }

            Unit def = (Unit)switchDefs.get(sw);
            if(Rand.getInt(10) < weight && builtJsrs.get(def) != null)
                def = (Unit)builtJsrs.get(def);
            if(sw instanceof TableSwitchInst)
            {
                ((TableSwitchInst)sw).setTargets(targs);
                ((TableSwitchInst)sw).setDefaultTarget(def);
            } else
            if(sw instanceof LookupSwitchInst)
            {
                ((LookupSwitchInst)sw).setTargets(targs);
                ((LookupSwitchInst)sw).setDefaultTarget(def);
            }
        } while(true);
        if(debug)
            StackTypeHeightCalculator.calculateStackHeights(b);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jbco/bafTransformations/AddJSRs);
    int jsrcount;
    public static String dependancies[] = {
        "jtp.jbco_jl", "bb.jbco_cb2ji", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_cb2ji";

}
