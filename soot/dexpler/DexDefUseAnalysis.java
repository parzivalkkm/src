// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexDefUseAnalysis.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.AssignStmt;
import soot.jimple.DefinitionStmt;
import soot.toolkits.scalar.LocalDefs;
import soot.util.Chain;

public class DexDefUseAnalysis
    implements LocalDefs
{

    public DexDefUseAnalysis(Body body)
    {
        localToNumber = new HashMap();
        this.body = body;
        initialize();
    }

    protected void initialize()
    {
        int lastLocalNumber = 0;
        Local l;
        for(Iterator iterator = body.getLocals().iterator(); iterator.hasNext(); localToNumber.put(l, Integer.valueOf(lastLocalNumber++)))
            l = (Local)iterator.next();

        localToDefsBits = new BitSet[body.getLocalCount()];
        localToUsesBits = new BitSet[body.getLocalCount()];
        unitList = new ArrayList(body.getUnits());
label0:
        for(int i = 0; i < unitList.size(); i++)
        {
            Unit u = (Unit)unitList.get(i);
            if(u instanceof DefinitionStmt)
            {
                Value val = ((DefinitionStmt)u).getLeftOp();
                if(val instanceof Local)
                {
                    int localIdx = ((Integer)localToNumber.get((Local)val)).intValue();
                    BitSet bs = localToDefsBits[localIdx];
                    if(bs == null)
                        localToDefsBits[localIdx] = bs = new BitSet();
                    bs.set(i);
                }
            }
            Iterator iterator1 = u.getUseBoxes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    continue label0;
                ValueBox vb = (ValueBox)iterator1.next();
                Value val = vb.getValue();
                if(val instanceof Local)
                {
                    int localIdx = ((Integer)localToNumber.get((Local)val)).intValue();
                    BitSet bs = localToUsesBits[localIdx];
                    if(bs == null)
                        localToUsesBits[localIdx] = bs = new BitSet();
                    bs.set(i);
                }
            } while(true);
        }

    }

    public Set getUsesOf(Local l)
    {
        Set uses = (Set)localToUses.get(l);
        if(uses == null)
        {
            uses = new HashSet();
            BitSet bs = localToUsesBits[((Integer)localToNumber.get(l)).intValue()];
            if(bs != null)
            {
                for(int i = bs.nextSetBit(0); i >= 0; i = bs.nextSetBit(i + 1))
                    uses.add(unitList.get(i));

            }
            localToUses.put(l, uses);
        }
        return uses;
    }

    protected Set collectDefinitionsWithAliases(Local l)
    {
        Set defs = (Set)localToDefsWithAliases.get(l);
        if(defs == null)
        {
            defs = new HashSet();
            Set seenLocals = new HashSet();
            List newLocals = new ArrayList();
            newLocals.add(l);
            do
            {
                if(newLocals.isEmpty())
                    break;
                Local curLocal = (Local)newLocals.remove(0);
                BitSet bsDefs = localToDefsBits[((Integer)localToNumber.get(curLocal)).intValue()];
                if(bsDefs != null)
                {
                    for(int i = bsDefs.nextSetBit(0); i >= 0; i = bsDefs.nextSetBit(i + 1))
                    {
                        Unit u = (Unit)unitList.get(i);
                        defs.add(u);
                        DefinitionStmt defStmt = (DefinitionStmt)u;
                        if((defStmt.getRightOp() instanceof Local) && seenLocals.add((Local)defStmt.getRightOp()))
                            newLocals.add((Local)defStmt.getRightOp());
                    }

                }
                BitSet bsUses = localToUsesBits[((Integer)localToNumber.get(curLocal)).intValue()];
                if(bsUses != null)
                {
                    int i = bsUses.nextSetBit(0);
                    while(i >= 0) 
                    {
                        Unit use = (Unit)unitList.get(i);
                        if(use instanceof AssignStmt)
                        {
                            AssignStmt assignUse = (AssignStmt)use;
                            if(assignUse.getRightOp() == curLocal && (assignUse.getLeftOp() instanceof Local) && seenLocals.add((Local)assignUse.getLeftOp()))
                                newLocals.add((Local)assignUse.getLeftOp());
                        }
                        i = bsUses.nextSetBit(i + 1);
                    }
                }
            } while(true);
            localToDefsWithAliases.put(l, defs);
        }
        return defs;
    }

    public List getDefsOfAt(Local l, Unit s)
    {
        return getDefsOf(l);
    }

    public List getDefsOf(Local l)
    {
        Set defs = (Set)localToDefs.get(l);
        if(defs == null)
        {
            defs = new HashSet();
            BitSet bs = localToDefsBits[((Integer)localToNumber.get(l)).intValue()];
            if(bs != null)
            {
                for(int i = bs.nextSetBit(0); i >= 0; i = bs.nextSetBit(i + 1))
                {
                    Unit u = (Unit)unitList.get(i);
                    if((u instanceof DefinitionStmt) && ((DefinitionStmt)u).getLeftOp() == l)
                        defs.add(u);
                }

            }
            localToDefs.put(l, defs);
        }
        return new ArrayList(defs);
    }

    private final Body body;
    private final Map localToUses = new HashMap();
    private final Map localToDefs = new HashMap();
    private final Map localToDefsWithAliases = new HashMap();
    protected Map localToNumber;
    protected BitSet localToDefsBits[];
    protected BitSet localToUsesBits[];
    protected List unitList;
}
