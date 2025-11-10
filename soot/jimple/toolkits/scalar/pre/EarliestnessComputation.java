// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EarliestnessComputation.java

package soot.jimple.toolkits.scalar.pre;

import java.util.*;
import soot.*;
import soot.jimple.FieldRef;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ArraySparseSet;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.scalar.pre:
//            UpSafetyAnalysis, DownSafetyAnalysis

public class EarliestnessComputation
{

    public EarliestnessComputation(UnitGraph unitGraph, UpSafetyAnalysis upSafe, DownSafetyAnalysis downSafe, SideEffectTester sideEffect)
    {
        this(unitGraph, upSafe, downSafe, sideEffect, ((FlowSet) (new ArraySparseSet())));
    }

    public EarliestnessComputation(UnitGraph unitGraph, UpSafetyAnalysis upSafe, DownSafetyAnalysis downSafe, SideEffectTester sideEffect, FlowSet set)
    {
        unitToEarliest = new HashMap(unitGraph.size() + 1, 0.7F);
        for(Iterator iterator = unitGraph.iterator(); iterator.hasNext();)
        {
            Unit currentUnit = (Unit)iterator.next();
            FlowSet earliest = set.emptySet();
            unitToEarliest.put(currentUnit, earliest);
            FlowSet downSafeSet = ((FlowSet)downSafe.getFlowBefore(currentUnit)).clone();
            List predList = unitGraph.getPredsOf(currentUnit);
            if(predList.isEmpty())
            {
                earliest.union(downSafeSet);
            } else
            {
                Iterator iterator1 = predList.iterator();
                while(iterator1.hasNext()) 
                {
                    Unit predecessor = (Unit)iterator1.next();
                    Iterator downSafeIt = downSafeSet.iterator();
label0:
                    do
                    {
                        if(!downSafeIt.hasNext())
                            break;
                        EquivalentValue equiVal = (EquivalentValue)downSafeIt.next();
                        Value avail = equiVal.getValue();
                        if(avail instanceof FieldRef)
                        {
                            if(sideEffect.unitCanWriteTo(predecessor, avail))
                            {
                                earliest.add(equiVal);
                                downSafeIt.remove();
                            }
                            continue;
                        }
                        Iterator iterator2 = avail.getUseBoxes().iterator();
                        Value use;
                        do
                        {
                            if(!iterator2.hasNext())
                                continue label0;
                            ValueBox useBox = (ValueBox)iterator2.next();
                            use = useBox.getValue();
                        } while(!sideEffect.unitCanWriteTo(predecessor, use));
                        earliest.add(equiVal);
                        downSafeIt.remove();
                    } while(true);
                    downSafeIt = downSafeSet.iterator();
                    while(downSafeIt.hasNext()) 
                    {
                        EquivalentValue equiVal = (EquivalentValue)downSafeIt.next();
                        FlowSet preDown = (FlowSet)downSafe.getFlowBefore(predecessor);
                        FlowSet preUp = (FlowSet)upSafe.getFlowBefore(predecessor);
                        if(!preDown.contains(equiVal) && !preUp.contains(equiVal))
                        {
                            earliest.add(equiVal);
                            downSafeIt.remove();
                        }
                    }
                }
            }
        }

    }

    public FlowSet getFlowBefore(Object node)
    {
        return (FlowSet)unitToEarliest.get(node);
    }

    private final Map unitToEarliest;
}
