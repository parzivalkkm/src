// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodSummaries.java

package soot.jimple.infoflow.methodSummary.data.summary;

import heros.solver.Pair;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import soot.Scene;
import soot.SootMethod;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSink;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSource;
import soot.util.*;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            MethodFlow, MethodClear, GapDefinition, ImmutableMethodSummaries, 
//            SourceSinkType

public class MethodSummaries
    implements Iterable
{

    public MethodSummaries()
    {
        this(((MultiMap) (new ConcurrentHashMultiMap())));
    }

    MethodSummaries(Set flows)
    {
        this(flowSetToFlowMap(flows), ((Map) (new ConcurrentHashMap())));
    }

    MethodSummaries(MultiMap flows)
    {
        this(flows, null);
    }

    MethodSummaries(MultiMap flows, Map gaps)
    {
        this(flows, null, gaps);
    }

    MethodSummaries(MultiMap flows, MultiMap clears, Map gaps)
    {
        this.flows = flows;
        this.clears = clears;
        this.gaps = gaps;
    }

    private static MultiMap flowSetToFlowMap(Set flows)
    {
        MultiMap flowSet = new HashMultiMap();
        if(flows != null && !flows.isEmpty())
        {
            MethodFlow flow;
            for(Iterator iterator1 = flows.iterator(); iterator1.hasNext(); flowSet.put(flow.methodSig(), flow))
                flow = (MethodFlow)iterator1.next();

        }
        return flowSet;
    }

    public void mergeFlows(Collection newFlows)
    {
        if(newFlows != null && !newFlows.isEmpty())
        {
            ensureFlows();
            MethodFlow flow;
            for(Iterator iterator1 = newFlows.iterator(); iterator1.hasNext(); flows.put(flow.methodSig(), flow))
                flow = (MethodFlow)iterator1.next();

        }
    }

    public void mergeClears(Collection newClears)
    {
        if(newClears != null && !newClears.isEmpty())
        {
            ensureClears();
            MethodClear clear;
            for(Iterator iterator1 = newClears.iterator(); iterator1.hasNext(); clears.put(clear.methodSig(), clear))
                clear = (MethodClear)iterator1.next();

        }
    }

    public void mergeSummaries(Collection newSummaries)
    {
        if(newSummaries != null && !newSummaries.isEmpty())
        {
            MethodSummaries summaries;
            for(Iterator iterator1 = newSummaries.iterator(); iterator1.hasNext(); merge(summaries))
                summaries = (MethodSummaries)iterator1.next();

        }
    }

    public void merge(MultiMap newFlows)
    {
        if(newFlows != null && !newFlows.isEmpty())
            flows.putAll(newFlows);
    }

    public boolean merge(MethodSummaries newFlows)
    {
        if(newFlows == null || newFlows.isEmpty())
            return false;
        Map renumberedGaps = null;
        if(newFlows.gaps != null)
        {
            renumberedGaps = new HashMap();
            int lastFreeGapId = 0;
            Iterator iterator1 = newFlows.gaps.keySet().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Integer newGapId = (Integer)iterator1.next();
                GapDefinition newGap = (GapDefinition)newFlows.gaps.get(newGapId);
                GapDefinition oldGap = gaps != null ? (GapDefinition)gaps.get(Integer.valueOf(newGap.getID())) : null;
                if(oldGap != null && oldGap != newGap)
                {
                    for(; gaps.containsKey(Integer.valueOf(lastFreeGapId)); lastFreeGapId++);
                    GapDefinition renumberedGap = newGap.renumber(lastFreeGapId);
                    renumberedGaps.put(newGapId, renumberedGap);
                    lastFreeGapId++;
                }
            } while(true);
        }
        boolean newData = false;
        if(newFlows.flows != null && !newFlows.flows.isEmpty())
        {
            for(Iterator iterator2 = newFlows.flows.keySet().iterator(); iterator2.hasNext();)
            {
                String key = (String)iterator2.next();
                Iterator iterator5 = newFlows.flows.get(key).iterator();
                while(iterator5.hasNext()) 
                {
                    MethodFlow flow = (MethodFlow)iterator5.next();
                    MethodFlow replacedFlow = flow.replaceGaps(renumberedGaps);
                    ensureFlows();
                    if(flows.put(key, replacedFlow))
                        newData = true;
                }
            }

        }
        if(newFlows.clears != null && !newFlows.clears.isEmpty())
        {
            for(Iterator iterator3 = newFlows.clears.keySet().iterator(); iterator3.hasNext();)
            {
                String key = (String)iterator3.next();
                Iterator iterator6 = newFlows.clears.get(key).iterator();
                while(iterator6.hasNext()) 
                {
                    MethodClear clear = (MethodClear)iterator6.next();
                    MethodClear replacedFlow = clear.replaceGaps(renumberedGaps);
                    ensureClears();
                    if(clears.put(key, replacedFlow))
                        newData = true;
                }
            }

        }
        if(newFlows.gaps != null)
        {
            for(Iterator iterator4 = newFlows.gaps.keySet().iterator(); iterator4.hasNext();)
            {
                Integer newGapId = (Integer)iterator4.next();
                GapDefinition replacedGap = (GapDefinition)renumberedGaps.get(newGapId);
                if(replacedGap == null)
                    replacedGap = (GapDefinition)newFlows.gaps.get(newGapId);
                ensureGaps();
                gaps.put(Integer.valueOf(replacedGap.getID()), replacedGap);
                newData = true;
            }

        }
        return newData;
    }

    public Set getFlowsForMethod(String methodSig)
    {
        return flows != null ? flows.get(methodSig) : null;
    }

    public MethodSummaries filterForMethod(String signature)
    {
        MethodSummaries summaries = null;
        if(flows != null && !flows.isEmpty())
        {
            Set sigFlows = flows.get(signature);
            if(sigFlows != null && !sigFlows.isEmpty())
            {
                if(summaries == null)
                    summaries = new MethodSummaries();
                summaries.mergeFlows(sigFlows);
            }
        }
        if(clears != null && !clears.isEmpty())
        {
            Set sigClears = clears.get(signature);
            if(sigClears != null && !sigClears.isEmpty())
            {
                if(summaries == null)
                    summaries = new MethodSummaries();
                summaries.mergeClears(sigClears);
            }
        }
        return summaries;
    }

    public boolean addFlow(MethodFlow flow)
    {
        ensureFlows();
        return flows.put(flow.methodSig, flow);
    }

    public boolean addClear(MethodClear clear)
    {
        ensureClears();
        return clears.put(clear.methodSig, clear);
    }

    public Map getGaps()
    {
        return gaps;
    }

    public GapDefinition getGap(int id)
    {
        return gaps != null ? (GapDefinition)gaps.get(Integer.valueOf(id)) : null;
    }

    public Collection getAllGaps()
    {
        return gaps != null ? gaps.values() : null;
    }

    public MultiMap getFlows()
    {
        return flows;
    }

    public MultiMap getClears()
    {
        return clears;
    }

    public Set getAllFlows()
    {
        return flows != null ? flows.values() : null;
    }

    public Set getAllClears()
    {
        return clears != null ? clears.values() : null;
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return flowIt.hasNext();
            }

            public MethodFlow next()
            {
                curPair = (Pair)flowIt.next();
                return (MethodFlow)curPair.getO2();
            }

            public void remove()
            {
                flows.remove(curPair.getO1(), curPair.getO2());
            }

            public volatile Object next()
            {
                return next();
            }

            private Pair curPair;
            private Iterator flowIt;
            final MethodSummaries this$0;

            
            {
                this.this$0 = MethodSummaries.this;
                super();
                curPair = null;
                flowIt = flows.iterator();
            }
        }
;
    }

    public GapDefinition getOrCreateGap(int gapID, String signature)
    {
        ensureGaps();
        GapDefinition gd = (GapDefinition)gaps.get(Integer.valueOf(gapID));
        if(gd == null)
        {
            gd = new GapDefinition(gapID, signature);
            gaps.put(Integer.valueOf(gapID), gd);
        }
        if(gd.getSignature() == null || gd.getSignature().isEmpty())
            gd.setSignature(signature);
        else
        if(!gd.getSignature().equals(signature))
            throw new RuntimeException("Gap signature mismatch detected");
        return gd;
    }

    public GapDefinition createTemporaryGap(int gapID)
    {
        if(gaps != null && gaps.containsKey(Integer.valueOf(gapID)))
        {
            throw new RuntimeException((new StringBuilder()).append("A gap with the ID ").append(gapID).append(" already exists").toString());
        } else
        {
            ensureGaps();
            GapDefinition gd = new GapDefinition(gapID);
            gaps.put(Integer.valueOf(gapID), gd);
            return gd;
        }
    }

    public boolean removeGap(GapDefinition gap)
    {
        if(gaps == null || gaps.isEmpty())
            return false;
        for(Iterator iterator1 = gaps.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            if(entry.getValue() == gap)
            {
                boolean ok = gaps.remove(entry.getKey()) == gap;
                return ok;
            }
        }

        return false;
    }

    public void clear()
    {
        if(flows != null)
            flows.clear();
        if(clears != null)
            clears.clear();
        if(gaps != null)
            gaps.clear();
    }

    public int getFlowCount()
    {
        return flows != null && !flows.isEmpty() ? flows.values().size() : 0;
    }

    public void validate()
    {
        validateGaps();
        validateFlows();
    }

    private void validateGaps()
    {
label0:
        {
            if(gaps == null || gaps.isEmpty())
                return;
            Iterator iterator1 = getFlows().keySet().iterator();
            String methodName;
            GapDefinition gd;
label1:
            do
            {
                if(iterator1.hasNext())
                {
                    methodName = (String)iterator1.next();
                    Set gapsWithFlows = new HashSet();
                    Set gapsWithBases = new HashSet();
                    Iterator iterator5 = getFlows().get(methodName).iterator();
                    do
                    {
                        if(!iterator5.hasNext())
                            break;
                        MethodFlow flow = (MethodFlow)iterator5.next();
                        if(!flow.isCustom())
                        {
                            if(flow.source().getGap() != null)
                                if(flow.source().getType() == SourceSinkType.GapBaseObject)
                                    gapsWithBases.add(flow.source().getGap());
                                else
                                    gapsWithFlows.add(flow.source().getGap());
                            if(flow.sink().getGap() != null)
                                if(flow.sink().getType() == SourceSinkType.GapBaseObject)
                                    gapsWithBases.add(flow.sink().getGap());
                                else
                                    gapsWithFlows.add(flow.sink().getGap());
                        }
                    } while(true);
                    iterator5 = gapsWithFlows.iterator();
                    SootMethod sm;
                    do
                    {
                        if(!iterator5.hasNext())
                            continue label1;
                        gd = (GapDefinition)iterator5.next();
                        sm = Scene.v().grabMethod(gd.getSignature());
                    } while(sm != null && sm.isStatic() || gapsWithBases.contains(gd));
                    break;
                }
                break label0;
            } while(true);
            throw new RuntimeException((new StringBuilder()).append("Flow to/from a gap without a base detected  for method ").append(methodName).append(". Gap target is ").append(gd.getSignature()).toString());
        }
        for(Iterator iterator2 = getAllGaps().iterator(); iterator2.hasNext();)
        {
            GapDefinition gap = (GapDefinition)iterator2.next();
            if(gap.getSignature() == null || gap.getSignature().isEmpty())
                throw new RuntimeException("Gap without signature detected");
        }

        Iterator iterator3 = gaps.keySet().iterator();
label2:
        do
            if(iterator3.hasNext())
            {
                Integer gapId = (Integer)iterator3.next();
                GapDefinition gd1 = (GapDefinition)gaps.get(gapId);
                Iterator iterator4 = gaps.values().iterator();
                GapDefinition gd2;
                do
                {
                    if(!iterator4.hasNext())
                        continue label2;
                    gd2 = (GapDefinition)iterator4.next();
                } while(gd1 == gd2 || gd1.getID() != gd2.getID());
                break;
            } else
            {
                return;
            }
        while(true);
        throw new RuntimeException("Duplicate gap id");
    }

    private void validateFlows()
    {
        if(flows == null || flows.isEmpty())
            return;
        for(Iterator iterator1 = getFlows().keySet().iterator(); iterator1.hasNext();)
        {
            String methodName = (String)iterator1.next();
            Iterator iterator2 = getFlows().get(methodName).iterator();
            while(iterator2.hasNext()) 
            {
                MethodFlow flow = (MethodFlow)iterator2.next();
                flow.validate();
            }
        }

    }

    public Set getInFlowsForGap(GapDefinition gd)
    {
        Set res = new HashSet();
        for(Iterator iterator1 = getFlows().keySet().iterator(); iterator1.hasNext();)
        {
            String methodName = (String)iterator1.next();
            Iterator iterator2 = getFlows().get(methodName).iterator();
            while(iterator2.hasNext()) 
            {
                MethodFlow flow = (MethodFlow)iterator2.next();
                if(flow.sink().getGap() == gd)
                    res.add(flow);
            }
        }

        return res;
    }

    public Set getOutFlowsForGap(GapDefinition gd)
    {
        Set res = new HashSet();
        for(Iterator iterator1 = getFlows().keySet().iterator(); iterator1.hasNext();)
        {
            String methodName = (String)iterator1.next();
            Iterator iterator2 = getFlows().get(methodName).iterator();
            while(iterator2.hasNext()) 
            {
                MethodFlow flow = (MethodFlow)iterator2.next();
                if(flow.source().getGap() == gd)
                    res.add(flow);
                else
                if(flow.isAlias())
                {
                    MethodFlow reverseFlow = flow.reverse();
                    if(reverseFlow.source().getGap() == gd)
                        res.add(reverseFlow);
                }
            }
        }

        return res;
    }

    public void remove(MethodFlow toRemove)
    {
        Set flowsForMethod = flows.get(toRemove.methodSig());
        if(flowsForMethod != null)
        {
            flowsForMethod.remove(toRemove);
            if(flowsForMethod.isEmpty())
                flows.remove(toRemove.methodSig());
        }
    }

    public void removeAll(Collection toRemove)
    {
        Iterator flowIt = iterator();
        do
        {
            if(!flowIt.hasNext())
                break;
            MethodFlow flow = (MethodFlow)flowIt.next();
            if(toRemove.contains(flow))
                flowIt.remove();
        } while(true);
    }

    public boolean isEmpty()
    {
        return (flows == null || flows.isEmpty()) && (clears == null || clears.isEmpty());
    }

    private void ensureGaps()
    {
        if(gaps == null)
            synchronized(this)
            {
                if(gaps == null)
                    gaps = new ConcurrentHashMap();
            }
    }

    private void ensureFlows()
    {
        if(flows == null)
            synchronized(this)
            {
                if(flows == null)
                    flows = new ConcurrentHashMultiMap();
            }
    }

    private void ensureClears()
    {
        if(clears == null)
            synchronized(this)
            {
                if(clears == null)
                    clears = new ConcurrentHashMultiMap();
            }
    }

    public boolean hasFlows()
    {
        return flows != null && !flows.isEmpty();
    }

    public boolean hasGaps()
    {
        return gaps != null && !gaps.isEmpty();
    }

    public boolean hasClears()
    {
        return clears != null && !clears.isEmpty();
    }

    public MethodSummaries reverse()
    {
        MultiMap reversedFlows = new HashMultiMap(flows.size());
        for(Iterator iterator1 = flows.keySet().iterator(); iterator1.hasNext();)
        {
            String className = (String)iterator1.next();
            Iterator iterator2 = flows.get(className).iterator();
            while(iterator2.hasNext()) 
            {
                MethodFlow flow = (MethodFlow)iterator2.next();
                reversedFlows.put(className, flow.reverse());
            }
        }

        return new MethodSummaries(reversedFlows, clears, gaps);
    }

    public void addExcludedMethod(String methodSignature)
    {
        if(excludedMethods == null)
            excludedMethods = new HashSet();
        excludedMethods.add(methodSignature);
    }

    public boolean isExcluded(String subsignature)
    {
        return excludedMethods != null && excludedMethods.contains(subsignature);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (clears != null ? clears.hashCode() : 0);
        result = 31 * result + (excludedMethods != null ? excludedMethods.hashCode() : 0);
        result = 31 * result + (flows != null ? flows.hashCode() : 0);
        result = 31 * result + (gaps != null ? gaps.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        MethodSummaries other = (MethodSummaries)obj;
        if(clears == null)
        {
            if(other.clears != null)
                return false;
        } else
        if(!clears.equals(other.clears))
            return false;
        if(excludedMethods == null)
        {
            if(other.excludedMethods != null)
                return false;
        } else
        if(!excludedMethods.equals(other.excludedMethods))
            return false;
        if(flows == null)
        {
            if(other.flows != null)
                return false;
        } else
        if(!flows.equals(other.flows))
            return false;
        if(gaps == null)
        {
            if(other.gaps != null)
                return false;
        } else
        if(!gaps.equals(other.gaps))
            return false;
        return true;
    }

    public static final MethodSummaries EMPTY_SUMMARIES = new ImmutableMethodSummaries();
    private volatile MultiMap flows;
    private volatile MultiMap clears;
    private volatile Map gaps;
    private volatile Set excludedMethods;


}
