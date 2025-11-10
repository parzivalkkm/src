// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastColorer.java

package soot.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.options.Options;
import soot.toolkits.exceptions.PedanticThrowAnalysis;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.ArraySet;

// Referenced classes of package soot.toolkits.scalar:
//            SimpleLiveLocals, LiveLocals

public class FastColorer
{
    private static class StringGroupPair
    {

        public boolean equals(Object p)
        {
            if(p instanceof StringGroupPair)
            {
                StringGroupPair temp = (StringGroupPair)p;
                return string.equals(temp.string) && group.equals(temp.group);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return string.hashCode() * 101 + group.hashCode() + 17;
        }

        private final String string;
        private final Object group;

        public StringGroupPair(String s, Object g)
        {
            string = s;
            group = g;
        }
    }

    private static class UnitInterferenceGraph
    {

        public List getLocals()
        {
            return locals;
        }

        public void setInterference(Local l1, Local l2)
        {
            Set locals = (Set)localToLocals.get(l1);
            if(locals == null)
            {
                locals = new ArraySet();
                localToLocals.put(l1, locals);
            }
            locals.add(l2);
            locals = (Set)localToLocals.get(l2);
            if(locals == null)
            {
                locals = new ArraySet();
                localToLocals.put(l2, locals);
            }
            locals.add(l1);
        }

        public int getInterferenceCount(Local l)
        {
            Set localSet = (Set)localToLocals.get(l);
            return localSet != null ? localSet.size() : 0;
        }

        public Local[] getInterferencesOf(Local l)
        {
            Set localSet = (Set)localToLocals.get(l);
            if(localSet == null)
                return null;
            else
                return (Local[])localSet.toArray(new Local[localSet.size()]);
        }

        final Map localToLocals;
        final List locals;

        public UnitInterferenceGraph(Body body, Map localToGroup, LiveLocals liveLocals, ExceptionalUnitGraph unitGraph)
        {
            locals = new ArrayList(body.getLocals());
            localToLocals = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
            for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
            {
                Unit unit = (Unit)iterator.next();
                List defBoxes = unit.getDefBoxes();
                if(!defBoxes.isEmpty())
                {
                    if(defBoxes.size() != 1)
                        throw new RuntimeException("invalid number of def boxes");
                    Value defValue = ((ValueBox)defBoxes.get(0)).getValue();
                    if(defValue instanceof Local)
                    {
                        Local defLocal = (Local)defValue;
                        Set liveLocalsAtUnit = new HashSet();
                        Unit succ;
                        for(Iterator iterator1 = unitGraph.getSuccsOf(unit).iterator(); iterator1.hasNext(); liveLocalsAtUnit.addAll(liveLocals.getLiveLocalsBefore(succ)))
                            succ = (Unit)iterator1.next();

                        Iterator iterator2 = liveLocalsAtUnit.iterator();
                        while(iterator2.hasNext()) 
                        {
                            Local otherLocal = (Local)iterator2.next();
                            if(localToGroup.get(otherLocal).equals(localToGroup.get(defLocal)))
                                setInterference(defLocal, otherLocal);
                        }
                    }
                }
            }

        }
    }


    private FastColorer()
    {
    }

    public static void unsplitAssignColorsToLocals(Body unitBody, Map localToGroup, Map localToColor, Map groupToColorCount)
    {
        ExceptionalUnitGraph unitGraph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(unitBody, PedanticThrowAnalysis.v(), Options.v().omit_excepting_unit_edges());
        UnitInterferenceGraph intGraph = new UnitInterferenceGraph(unitBody, localToGroup, new SimpleLiveLocals(unitGraph), unitGraph);
        Map localToOriginalName = new HashMap();
        Local local;
        String name;
        for(Iterator iterator = intGraph.getLocals().iterator(); iterator.hasNext(); localToOriginalName.put(local, name))
        {
            local = (Local)iterator.next();
            name = local.getName();
            int signIndex = name.indexOf('#');
            if(signIndex >= 0)
                name = name.substring(0, signIndex);
        }

        Map originalNameAndGroupToColors = new HashMap();
        int freeColors[] = new int[10];
        Iterator iterator1 = intGraph.getLocals().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Local local = (Local)iterator1.next();
            if(!localToColor.containsKey(local))
            {
                Object group = localToGroup.get(local);
                int colorCount = ((Integer)groupToColorCount.get(group)).intValue();
                if(freeColors.length < colorCount)
                    freeColors = new int[Math.max(freeColors.length * 2, colorCount)];
                Arrays.fill(freeColors, 0, colorCount, 1);
                Local interferences[] = intGraph.getInterferencesOf(local);
                if(interferences != null)
                {
                    Local alocal[] = interferences;
                    int i = alocal.length;
                    for(int j = 0; j < i; j++)
                    {
                        Local element = alocal[j];
                        if(localToColor.containsKey(element))
                        {
                            int usedColor = ((Integer)localToColor.get(element)).intValue();
                            freeColors[usedColor] = 0;
                        }
                    }

                }
                StringGroupPair key = new StringGroupPair((String)localToOriginalName.get(local), group);
                List originalNameColors = (List)originalNameAndGroupToColors.get(key);
                if(originalNameColors == null)
                {
                    originalNameColors = new ArrayList();
                    originalNameAndGroupToColors.put(key, originalNameColors);
                }
                boolean found = false;
                Integer assignedColor = Integer.valueOf(0);
                Iterator iterator2 = originalNameColors.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    Integer color = (Integer)iterator2.next();
                    if(freeColors[color.intValue()] == 1)
                    {
                        found = true;
                        assignedColor = color;
                    }
                } while(true);
                if(!found)
                {
                    assignedColor = Integer.valueOf(colorCount++);
                    groupToColorCount.put(group, Integer.valueOf(colorCount));
                    originalNameColors.add(assignedColor);
                }
                localToColor.put(local, assignedColor);
            }
        } while(true);
    }

    public static void assignColorsToLocals(Body unitBody, Map localToGroup, Map localToColor, Map groupToColorCount)
    {
        ExceptionalUnitGraph unitGraph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(unitBody, PedanticThrowAnalysis.v(), Options.v().omit_excepting_unit_edges());
        UnitInterferenceGraph intGraph = new UnitInterferenceGraph(unitBody, localToGroup, new SimpleLiveLocals(unitGraph), unitGraph);
        List sortedLocals = new ArrayList(intGraph.getLocals());
        Collections.sort(sortedLocals, new Comparator(intGraph) {

            public int compare(Local o1, Local o2)
            {
                return intGraph.getInterferenceCount(o2) - intGraph.getInterferenceCount(o1);
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((Local)obj, (Local)obj1);
            }

            final UnitInterferenceGraph val$intGraph;

            
            {
                intGraph = unitinterferencegraph;
                super();
            }
        }
);
        Iterator iterator = sortedLocals.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local local = (Local)iterator.next();
            if(!localToColor.containsKey(local))
            {
                Object group = localToGroup.get(local);
                int colorCount = ((Integer)groupToColorCount.get(group)).intValue();
                BitSet blockedColors = new BitSet(colorCount);
                Local interferences[] = intGraph.getInterferencesOf(local);
                if(interferences != null)
                {
                    Local alocal[] = interferences;
                    int j = alocal.length;
                    for(int k = 0; k < j; k++)
                    {
                        Local element = alocal[k];
                        if(localToColor.containsKey(element))
                            blockedColors.set(((Integer)localToColor.get(element)).intValue());
                    }

                }
                int assignedColor = -1;
                int i = 0;
                do
                {
                    if(i >= colorCount)
                        break;
                    if(!blockedColors.get(i))
                    {
                        assignedColor = i;
                        break;
                    }
                    i++;
                } while(true);
                if(assignedColor < 0)
                {
                    assignedColor = colorCount++;
                    groupToColorCount.put(group, Integer.valueOf(colorCount));
                }
                localToColor.put(local, Integer.valueOf(assignedColor));
            }
        } while(true);
    }
}
