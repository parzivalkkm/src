// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeightedDirectedSparseGraph.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;

// Referenced classes of package soot.jimple.toolkits.annotation.arraycheck:
//            IntContainer, WeightedDirectedEdge

class WeightedDirectedSparseGraph
{

    public WeightedDirectedSparseGraph(HashSet vertexset)
    {
        this(vertexset, false);
    }

    public WeightedDirectedSparseGraph(HashSet vertexset, boolean isTop)
    {
        sources = new Hashtable();
        vertexes = new HashSet();
        reachableNodes = new HashSet();
        reachableEdges = new HashSet();
        distance = new Hashtable();
        pei = new Hashtable();
        vertexes = vertexset;
        isUnknown = !isTop;
    }

    public void setTop()
    {
        isUnknown = false;
        sources.clear();
    }

    public HashSet getVertexes()
    {
        return vertexes;
    }

    public void setVertexes(HashSet newset)
    {
        vertexes = newset;
        sources.clear();
    }

    public void addEdge(Object from, Object to, int w)
    {
        if(isUnknown)
            throw new RuntimeException("Unknown graph can not have edges");
        Hashtable targets = (Hashtable)sources.get(from);
        if(targets == null)
        {
            targets = new Hashtable();
            sources.put(from, targets);
        }
        IntContainer weight = (IntContainer)targets.get(to);
        if(weight == null)
        {
            weight = new IntContainer(w);
            targets.put(to, weight);
        } else
        if(weight.value > w)
            weight.value = w;
    }

    public void addMutualEdges(Object from, Object to, int weight)
    {
        addEdge(from, to, weight);
        addEdge(to, from, -weight);
    }

    public void removeEdge(Object from, Object to)
    {
        Hashtable targets = (Hashtable)sources.get(from);
        if(targets == null)
            return;
        targets.remove(to);
        if(targets.size() == 0)
            sources.remove(from);
    }

    public boolean hasEdge(Object from, Object to)
    {
        Hashtable targets = (Hashtable)sources.get(from);
        if(targets == null)
            return false;
        else
            return targets.containsKey(to);
    }

    public int edgeWeight(Object from, Object to)
    {
        Hashtable targets = (Hashtable)sources.get(from);
        if(targets == null)
            throw new RuntimeException((new StringBuilder()).append("No such edge (").append(from).append(" ,").append(to).append(") exists.").toString());
        IntContainer weight = (IntContainer)targets.get(to);
        if(weight == null)
            throw new RuntimeException((new StringBuilder()).append("No such edge (").append(from).append(", ").append(to).append(") exists.").toString());
        else
            return weight.value;
    }

    public void unionSelf(WeightedDirectedSparseGraph other)
    {
        if(other == null)
            return;
        WeightedDirectedSparseGraph othergraph = other;
        if(othergraph.isUnknown)
            return;
        if(isUnknown)
            addAll(othergraph);
        List sourceList = new ArrayList(sources.keySet());
        Iterator firstSrcIt = sourceList.iterator();
        do
        {
            if(!firstSrcIt.hasNext())
                break;
            Object srcKey = firstSrcIt.next();
            Hashtable src1 = (Hashtable)sources.get(srcKey);
            Hashtable src2 = (Hashtable)othergraph.sources.get(srcKey);
            if(src2 == null)
            {
                sources.remove(srcKey);
            } else
            {
                List targetList = new ArrayList(src1.keySet());
                Iterator targetIt = targetList.iterator();
                do
                {
                    if(!targetIt.hasNext())
                        break;
                    Object target = targetIt.next();
                    IntContainer w1 = (IntContainer)src1.get(target);
                    IntContainer w2 = (IntContainer)src2.get(target);
                    if(w2 == null)
                        src1.remove(target);
                    else
                    if(w2.value > w1.value)
                        w1.value = w2.value;
                } while(true);
                if(src1.size() == 0)
                    sources.remove(srcKey);
            }
        } while(true);
    }

    public void widenEdges(WeightedDirectedSparseGraph othergraph)
    {
        WeightedDirectedSparseGraph other = othergraph;
        if(other.isUnknown)
            return;
        Hashtable othersources = other.sources;
        List sourceList = new ArrayList(sources.keySet());
        Iterator srcIt = sourceList.iterator();
        do
        {
            if(!srcIt.hasNext())
                break;
            Object src = srcIt.next();
            Hashtable thistargets = (Hashtable)sources.get(src);
            Hashtable othertargets = (Hashtable)othersources.get(src);
            if(othertargets == null)
            {
                sources.remove(src);
            } else
            {
                List targetList = new ArrayList(thistargets.keySet());
                Iterator targetIt = targetList.iterator();
                do
                {
                    if(!targetIt.hasNext())
                        break;
                    Object target = targetIt.next();
                    IntContainer thisweight = (IntContainer)thistargets.get(target);
                    IntContainer otherweight = (IntContainer)othertargets.get(target);
                    if(otherweight == null)
                        thistargets.remove(target);
                    else
                    if(thisweight.value > otherweight.value)
                        thistargets.remove(target);
                } while(true);
                if(thistargets.size() == 0)
                    sources.remove(src);
            }
        } while(true);
    }

    public void killNode(Object tokill)
    {
        if(!vertexes.contains(tokill))
            return;
        makeShortestPathGraph();
        List sourceList = new ArrayList(sources.keySet());
        Iterator srcIt = sourceList.iterator();
        do
        {
            if(!srcIt.hasNext())
                break;
            Object src = srcIt.next();
            Hashtable targets = (Hashtable)sources.get(src);
            targets.remove(tokill);
            if(targets.size() == 0)
                sources.remove(src);
        } while(true);
        sources.remove(tokill);
        makeShortestPathGraph();
    }

    public void updateWeight(Object which, int c)
    {
        Iterator srcIt = sources.keySet().iterator();
        do
        {
            if(!srcIt.hasNext())
                break;
            Object from = srcIt.next();
            Hashtable targets = (Hashtable)sources.get(from);
            IntContainer weight = (IntContainer)targets.get(which);
            if(weight != null)
                weight.value += c;
        } while(true);
        Hashtable toset = (Hashtable)sources.get(which);
        if(toset == null)
            return;
        for(Iterator toIt = toset.keySet().iterator(); toIt.hasNext();)
        {
            Object to = toIt.next();
            IntContainer weight = (IntContainer)toset.get(to);
            weight.value -= c;
        }

    }

    public void clear()
    {
        sources.clear();
    }

    public void replaceAllEdges(WeightedDirectedSparseGraph other)
    {
        isUnknown = other.isUnknown;
        vertexes = other.vertexes;
        sources = other.sources;
    }

    public void addBoundedAll(WeightedDirectedSparseGraph another)
    {
        isUnknown = another.isUnknown;
        Hashtable othersources = another.sources;
        Iterator thisnodeIt = vertexes.iterator();
        do
        {
            if(!thisnodeIt.hasNext())
                break;
            Object src = thisnodeIt.next();
            Hashtable othertargets = (Hashtable)othersources.get(src);
            if(othertargets != null)
            {
                Hashtable thistargets = new Hashtable();
                Iterator othertargetIt = othertargets.keySet().iterator();
                do
                {
                    if(!othertargetIt.hasNext())
                        break;
                    Object key = othertargetIt.next();
                    if(vertexes.contains(key))
                    {
                        IntContainer weight = (IntContainer)othertargets.get(key);
                        thistargets.put(key, weight.dup());
                    }
                } while(true);
                if(thistargets.size() > 0)
                    sources.put(src, thistargets);
            }
        } while(true);
    }

    public void addAll(WeightedDirectedSparseGraph othergraph)
    {
        WeightedDirectedSparseGraph another = othergraph;
        isUnknown = another.isUnknown;
        clear();
        Hashtable othersources = another.sources;
        for(Iterator othersrcIt = othersources.keySet().iterator(); othersrcIt.hasNext();)
        {
            Object src = othersrcIt.next();
            Hashtable othertargets = (Hashtable)othersources.get(src);
            Hashtable thistargets = new Hashtable(othersources.size());
            sources.put(src, thistargets);
            Iterator targetIt = othertargets.keySet().iterator();
            while(targetIt.hasNext()) 
            {
                Object target = targetIt.next();
                IntContainer otherweight = (IntContainer)othertargets.get(target);
                thistargets.put(target, otherweight.dup());
            }
        }

    }

    public boolean equals(Object other)
    {
        if(other == null || !(other instanceof WeightedDirectedSparseGraph))
            return false;
        WeightedDirectedSparseGraph othergraph = (WeightedDirectedSparseGraph)other;
        if(isUnknown != othergraph.isUnknown)
            return false;
        if(isUnknown)
            return true;
        Hashtable othersources = othergraph.sources;
        if(sources.size() != othersources.size())
            return false;
        Iterator sourceIt = sources.keySet().iterator();
label0:
        do
            if(sourceIt.hasNext())
            {
                Object src = sourceIt.next();
                Hashtable thistarget = (Hashtable)sources.get(src);
                Hashtable othertarget = (Hashtable)othersources.get(src);
                if(othertarget == null || thistarget.size() != othertarget.size())
                    return false;
                Iterator targetIt = thistarget.keySet().iterator();
                IntContainer thisweight;
                IntContainer otherweight;
                do
                {
                    if(!targetIt.hasNext())
                        continue label0;
                    Object target = targetIt.next();
                    thisweight = (IntContainer)thistarget.get(target);
                    otherweight = (IntContainer)othertarget.get(target);
                    if(otherweight == null)
                        return false;
                } while(thisweight.value == otherweight.value);
                break;
            } else
            {
                return true;
            }
        while(true);
        return false;
    }

    public String toString()
    {
        String graphstring = "WeightedDirectedSparseGraph:\n";
        graphstring = (new StringBuilder()).append(graphstring).append(vertexes).append("\n").toString();
        for(Iterator srcIt = sources.keySet().iterator(); srcIt.hasNext();)
        {
            Object src = srcIt.next();
            graphstring = (new StringBuilder()).append(graphstring).append(src).append(" : ").toString();
            Hashtable targets = (Hashtable)sources.get(src);
            for(Iterator targetIt = targets.keySet().iterator(); targetIt.hasNext();)
            {
                Object target = targetIt.next();
                IntContainer weight = (IntContainer)targets.get(target);
                graphstring = (new StringBuilder()).append(graphstring).append(target).append("(").append(weight.value).append(")  ").toString();
            }

            graphstring = (new StringBuilder()).append(graphstring).append("\n").toString();
        }

        return graphstring;
    }

    public WeightedDirectedSparseGraph dup()
    {
        WeightedDirectedSparseGraph newone = new WeightedDirectedSparseGraph(vertexes);
        newone.addAll(this);
        return newone;
    }

    public boolean makeShortestPathGraph()
    {
        boolean nonegcycle = true;
        List srcList = new ArrayList(sources.keySet());
        Iterator srcIt = srcList.iterator();
        do
        {
            if(!srcIt.hasNext())
                break;
            Object src = srcIt.next();
            if(!SSSPFinder(src))
                nonegcycle = false;
        } while(true);
        return nonegcycle;
    }

    private boolean SSSPFinder(Object src)
    {
        Hashtable outedges = (Hashtable)sources.get(src);
        if(outedges == null || outedges.size() == 0)
            return true;
        InitializeSingleSource(src);
        getReachableNodesAndEdges(src);
        int vSize = reachableNodes.size();
        for(int i = 0; i < vSize; i++)
        {
            WeightedDirectedEdge edge;
            for(Iterator edgeIt = reachableEdges.iterator(); edgeIt.hasNext(); Relax(edge.from, edge.to, edge.weight))
                edge = (WeightedDirectedEdge)edgeIt.next();

        }

        distance.remove(src);
        for(Iterator edgeIt = reachableEdges.iterator(); edgeIt.hasNext();)
        {
            WeightedDirectedEdge edge = (WeightedDirectedEdge)edgeIt.next();
            IntContainer dfrom = (IntContainer)distance.get(edge.from);
            if(dfrom != null)
            {
                IntContainer dto = (IntContainer)distance.get(edge.to);
                if(dto != null && dto.value > dfrom.value + edge.weight)
                    return false;
            }
        }

        outedges.clear();
        Object to;
        IntContainer dist;
        for(Iterator targetIt = distance.keySet().iterator(); targetIt.hasNext(); outedges.put(to, dist.dup()))
        {
            to = targetIt.next();
            dist = (IntContainer)distance.get(to);
        }

        return true;
    }

    private void InitializeSingleSource(Object src)
    {
        reachableNodes.clear();
        reachableEdges.clear();
        pei.clear();
        distance.clear();
        distance.put(src, new IntContainer(0));
    }

    private void getReachableNodesAndEdges(Object src)
    {
        LinkedList worklist = new LinkedList();
        reachableNodes.add(src);
        worklist.add(src);
        do
        {
            if(worklist.isEmpty())
                break;
            Object from = worklist.removeFirst();
            Hashtable targets = (Hashtable)sources.get(from);
            if(targets != null)
            {
                Iterator targetIt = targets.keySet().iterator();
                while(targetIt.hasNext()) 
                {
                    Object target = targetIt.next();
                    if(!reachableNodes.contains(target))
                    {
                        worklist.add(target);
                        reachableNodes.add(target);
                    }
                    IntContainer weight = (IntContainer)targets.get(target);
                    reachableEdges.add(new WeightedDirectedEdge(from, target, weight.value));
                }
            }
        } while(true);
    }

    private void Relax(Object from, Object to, int weight)
    {
        IntContainer dfrom = (IntContainer)distance.get(from);
        IntContainer dto = (IntContainer)distance.get(to);
        if(dfrom != null)
        {
            int vfrom = dfrom.value;
            int vnew = vfrom + weight;
            if(dto == null)
            {
                distance.put(to, new IntContainer(vnew));
                pei.put(to, from);
            } else
            {
                int vto = dto.value;
                if(vto > vnew)
                {
                    distance.put(to, new IntContainer(vnew));
                    pei.put(to, from);
                }
            }
        }
    }

    private boolean isUnknown;
    private Hashtable sources;
    private HashSet vertexes;
    private final HashSet reachableNodes;
    private final HashSet reachableEdges;
    private final Hashtable distance;
    private final Hashtable pei;
}
