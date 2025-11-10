// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMutableEdgeLabelledDirectedGraph.java

package soot.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.toolkits.graph:
//            HashMutableDirectedGraph, MutableEdgeLabelledDirectedGraph, MutableDirectedGraph, DirectedGraph

public class HashMutableEdgeLabelledDirectedGraph
    implements MutableEdgeLabelledDirectedGraph
{
    protected static class DGEdge
    {

        public Object from()
        {
            return from;
        }

        public Object to()
        {
            return to;
        }

        public boolean equals(Object o)
        {
            if(o instanceof DGEdge)
            {
                DGEdge other = (DGEdge)o;
                return from.equals(other.from) && to.equals(other.to);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Arrays.hashCode(new Object[] {
                from, to
            });
        }

        final Object from;
        final Object to;

        public DGEdge(Object from, Object to)
        {
            this.from = from;
            this.to = to;
        }
    }


    private static List getCopy(Collection c)
    {
        return Collections.unmodifiableList(new ArrayList(c));
    }

    public HashMutableEdgeLabelledDirectedGraph()
    {
        nodeToPreds = new HashMap();
        nodeToSuccs = new HashMap();
        edgeToLabels = new HashMap();
        labelToEdges = new HashMap();
        heads = new HashSet();
        tails = new HashSet();
    }

    public HashMutableEdgeLabelledDirectedGraph(HashMutableEdgeLabelledDirectedGraph orig)
    {
        nodeToPreds = deepCopy(orig.nodeToPreds);
        nodeToSuccs = deepCopy(orig.nodeToSuccs);
        edgeToLabels = deepCopy(orig.edgeToLabels);
        labelToEdges = deepCopy(orig.labelToEdges);
        heads = new HashSet(orig.heads);
        tails = new HashSet(orig.tails);
    }

    private static Map deepCopy(Map in)
    {
        HashMap retVal = new HashMap(in);
        java.util.Map.Entry e;
        for(Iterator iterator1 = retVal.entrySet().iterator(); iterator1.hasNext(); e.setValue(new ArrayList((Collection)e.getValue())))
            e = (java.util.Map.Entry)iterator1.next();

        return retVal;
    }

    public HashMutableEdgeLabelledDirectedGraph clone()
    {
        return new HashMutableEdgeLabelledDirectedGraph(this);
    }

    public void clearAll()
    {
        nodeToPreds.clear();
        nodeToSuccs.clear();
        edgeToLabels.clear();
        labelToEdges.clear();
        heads.clear();
        tails.clear();
    }

    public List getHeads()
    {
        return getCopy(heads);
    }

    public List getTails()
    {
        return getCopy(tails);
    }

    public List getPredsOf(Object s)
    {
        List preds = (List)nodeToPreds.get(s);
        if(preds != null)
            return Collections.unmodifiableList(preds);
        else
            throw new RuntimeException((new StringBuilder()).append(s).append(" not in graph!").toString());
    }

    public List getSuccsOf(Object s)
    {
        List succs = (List)nodeToSuccs.get(s);
        if(succs != null)
            return Collections.unmodifiableList(succs);
        else
            throw new RuntimeException((new StringBuilder()).append(s).append(" not in graph!").toString());
    }

    public int size()
    {
        return nodeToPreds.keySet().size();
    }

    public Iterator iterator()
    {
        return nodeToPreds.keySet().iterator();
    }

    public void addEdge(Object from, Object to, Object label)
    {
        if(from == null || to == null)
            throw new RuntimeException("edge with null endpoint");
        if(label == null)
            throw new RuntimeException("edge with null label");
        if(containsEdge(from, to, label))
            return;
        List succsList = (List)nodeToSuccs.get(from);
        if(succsList == null)
            throw new RuntimeException((new StringBuilder()).append(from).append(" not in graph!").toString());
        List predsList = (List)nodeToPreds.get(to);
        if(predsList == null)
            throw new RuntimeException((new StringBuilder()).append(to).append(" not in graph!").toString());
        heads.remove(to);
        tails.remove(from);
        if(!succsList.contains(to))
            succsList.add(to);
        if(!predsList.contains(from))
            predsList.add(from);
        DGEdge edge = new DGEdge(from, to);
        List labels = (List)edgeToLabels.get(edge);
        if(labels == null)
            edgeToLabels.put(edge, labels = new ArrayList());
        List edges = (List)labelToEdges.get(label);
        if(edges == null)
            labelToEdges.put(label, edges = new ArrayList());
        labels.add(label);
        edges.add(edge);
    }

    public List getLabelsForEdges(Object from, Object to)
    {
        DGEdge edge = new DGEdge(from, to);
        return (List)edgeToLabels.get(edge);
    }

    public MutableDirectedGraph getEdgesForLabel(Object label)
    {
        List edges = (List)labelToEdges.get(label);
        MutableDirectedGraph ret = new HashMutableDirectedGraph();
        if(edges == null)
            return ret;
        Object from;
        Object to;
        for(Iterator iterator1 = edges.iterator(); iterator1.hasNext(); ret.addEdge(from, to))
        {
            DGEdge edge = (DGEdge)iterator1.next();
            from = edge.from();
            if(!ret.containsNode(from))
                ret.addNode(from);
            to = edge.to();
            if(!ret.containsNode(to))
                ret.addNode(to);
        }

        return ret;
    }

    public void removeEdge(Object from, Object to, Object label)
    {
        DGEdge edge = new DGEdge(from, to);
        List labels = (List)edgeToLabels.get(edge);
        if(labels == null || !labels.contains(label))
            return;
        List edges = (List)labelToEdges.get(label);
        if(edges == null)
            throw new RuntimeException((new StringBuilder()).append("label ").append(label).append(" not in graph!").toString());
        labels.remove(label);
        edges.remove(edge);
        if(labels.isEmpty())
        {
            edgeToLabels.remove(edge);
            List succsList = (List)nodeToSuccs.get(from);
            if(succsList == null)
                throw new RuntimeException((new StringBuilder()).append(from).append(" not in graph!").toString());
            List predsList = (List)nodeToPreds.get(to);
            if(predsList == null)
                throw new RuntimeException((new StringBuilder()).append(to).append(" not in graph!").toString());
            succsList.remove(to);
            predsList.remove(from);
            if(succsList.isEmpty())
                tails.add(from);
            if(predsList.isEmpty())
                heads.add(to);
        }
        if(edges.isEmpty())
            labelToEdges.remove(label);
    }

    public void removeAllEdges(Object from, Object to)
    {
        DGEdge edge = new DGEdge(from, to);
        List labels = (List)edgeToLabels.get(edge);
        if(labels == null || labels.isEmpty())
            return;
        Object label;
        for(Iterator iterator1 = getCopy(labels).iterator(); iterator1.hasNext(); removeEdge(from, to, label))
            label = iterator1.next();

    }

    public void removeAllEdges(Object label)
    {
        List edges = (List)labelToEdges.get(label);
        if(edges == null || edges.isEmpty())
            return;
        DGEdge edge;
        for(Iterator iterator1 = getCopy(edges).iterator(); iterator1.hasNext(); removeEdge(edge.from(), edge.to(), label))
            edge = (DGEdge)iterator1.next();

    }

    public boolean containsEdge(Object from, Object to, Object label)
    {
        List labels = (List)edgeToLabels.get(new DGEdge(from, to));
        return labels != null && labels.contains(label);
    }

    public boolean containsAnyEdge(Object from, Object to)
    {
        List labels = (List)edgeToLabels.get(new DGEdge(from, to));
        return labels != null && !labels.isEmpty();
    }

    public boolean containsAnyEdge(Object label)
    {
        List edges = (List)labelToEdges.get(label);
        return edges != null && !edges.isEmpty();
    }

    public boolean containsNode(Object node)
    {
        return nodeToPreds.keySet().contains(node);
    }

    public void addNode(Object node)
    {
        if(containsNode(node))
        {
            throw new RuntimeException("Node already in graph");
        } else
        {
            nodeToSuccs.put(node, new ArrayList());
            nodeToPreds.put(node, new ArrayList());
            heads.add(node);
            tails.add(node);
            return;
        }
    }

    public void removeNode(Object node)
    {
        Object n;
        for(Iterator iterator1 = (new ArrayList((Collection)nodeToSuccs.get(node))).iterator(); iterator1.hasNext(); removeAllEdges(node, n))
            n = iterator1.next();

        nodeToSuccs.remove(node);
        Object n;
        for(Iterator iterator2 = (new ArrayList((Collection)nodeToPreds.get(node))).iterator(); iterator2.hasNext(); removeAllEdges(n, node))
            n = iterator2.next();

        nodeToPreds.remove(node);
        heads.remove(node);
        tails.remove(node);
    }

    public void printGraph()
    {
        for(Iterator iterator1 = iterator(); iterator1.hasNext();)
        {
            Object node = iterator1.next();
            logger.debug((new StringBuilder()).append("Node = ").append(node).toString());
            logger.debug("Preds:");
            Object pred;
            List labels;
            for(Iterator iterator2 = getPredsOf(node).iterator(); iterator2.hasNext(); logger.debug((new StringBuilder()).append("     ").append(pred).append(" [").append(labels).append("]").toString()))
            {
                pred = iterator2.next();
                DGEdge edge = new DGEdge(pred, node);
                labels = (List)edgeToLabels.get(edge);
            }

            logger.debug("Succs:");
            Iterator iterator3 = getSuccsOf(node).iterator();
            while(iterator3.hasNext()) 
            {
                Object succ = iterator3.next();
                DGEdge edge = new DGEdge(node, succ);
                List labels = (List)edgeToLabels.get(edge);
                logger.debug((new StringBuilder()).append("     ").append(succ).append(" [").append(labels).append("]").toString());
            }
        }

    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile DirectedGraph getEdgesForLabel(Object obj)
    {
        return getEdgesForLabel(obj);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/HashMutableEdgeLabelledDirectedGraph);
    protected final Map nodeToPreds;
    protected final Map nodeToSuccs;
    protected final Map edgeToLabels;
    protected final Map labelToEdges;
    protected final Set heads;
    protected final Set tails;

}
