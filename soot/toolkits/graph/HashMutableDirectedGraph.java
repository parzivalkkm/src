// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMutableDirectedGraph.java

package soot.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.toolkits.graph:
//            MutableDirectedGraph

public class HashMutableDirectedGraph
    implements MutableDirectedGraph
{

    private static List getCopy(Collection c)
    {
        return Collections.unmodifiableList(new ArrayList(c));
    }

    private static Map deepCopy(Map in)
    {
        HashMap retVal = new HashMap(in);
        java.util.Map.Entry e;
        for(Iterator iterator1 = retVal.entrySet().iterator(); iterator1.hasNext(); e.setValue(new LinkedHashSet((Collection)e.getValue())))
            e = (java.util.Map.Entry)iterator1.next();

        return retVal;
    }

    public HashMutableDirectedGraph()
    {
        nodeToPreds = new HashMap();
        nodeToSuccs = new HashMap();
        heads = new HashSet();
        tails = new HashSet();
    }

    public HashMutableDirectedGraph(HashMutableDirectedGraph orig)
    {
        nodeToPreds = deepCopy(orig.nodeToPreds);
        nodeToSuccs = deepCopy(orig.nodeToSuccs);
        heads = new HashSet(orig.heads);
        tails = new HashSet(orig.tails);
    }

    public Object clone()
    {
        return new HashMutableDirectedGraph(this);
    }

    public void clearAll()
    {
        nodeToPreds.clear();
        nodeToSuccs.clear();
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
        Set preds = (Set)nodeToPreds.get(s);
        if(preds != null)
            return getCopy(preds);
        else
            throw new RuntimeException((new StringBuilder()).append(s).append(" not in graph!").toString());
    }

    public Set getPredsOfAsSet(Object s)
    {
        Set preds = (Set)nodeToPreds.get(s);
        if(preds != null)
            return Collections.unmodifiableSet(preds);
        else
            throw new RuntimeException((new StringBuilder()).append(s).append(" not in graph!").toString());
    }

    public List getSuccsOf(Object s)
    {
        Set succs = (Set)nodeToSuccs.get(s);
        if(succs != null)
            return getCopy(succs);
        else
            throw new RuntimeException((new StringBuilder()).append(s).append(" not in graph!").toString());
    }

    public Set getSuccsOfAsSet(Object s)
    {
        Set succs = (Set)nodeToSuccs.get(s);
        if(succs != null)
            return Collections.unmodifiableSet(succs);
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

    public void addEdge(Object from, Object to)
    {
        if(from == null || to == null)
            throw new RuntimeException("edge with null endpoint");
        if(containsEdge(from, to))
            return;
        Set succsList = (Set)nodeToSuccs.get(from);
        if(succsList == null)
            throw new RuntimeException((new StringBuilder()).append(from).append(" not in graph!").toString());
        Set predsList = (Set)nodeToPreds.get(to);
        if(predsList == null)
        {
            throw new RuntimeException((new StringBuilder()).append(to).append(" not in graph!").toString());
        } else
        {
            heads.remove(to);
            tails.remove(from);
            succsList.add(to);
            predsList.add(from);
            return;
        }
    }

    public void removeEdge(Object from, Object to)
    {
        Set succs = (Set)nodeToSuccs.get(from);
        if(succs == null || !succs.contains(to))
            return;
        Set preds = (Set)nodeToPreds.get(to);
        if(preds == null)
            throw new RuntimeException((new StringBuilder()).append(to).append(" not in graph!").toString());
        succs.remove(to);
        preds.remove(from);
        if(succs.isEmpty())
            tails.add(from);
        if(preds.isEmpty())
            heads.add(to);
    }

    public boolean containsEdge(Object from, Object to)
    {
        Set succs = (Set)nodeToSuccs.get(from);
        return succs != null && succs.contains(to);
    }

    public boolean containsNode(Object node)
    {
        return nodeToPreds.keySet().contains(node);
    }

    public List getNodes()
    {
        return getCopy(nodeToPreds.keySet());
    }

    public void addNode(Object node)
    {
        if(containsNode(node))
        {
            throw new RuntimeException("Node already in graph");
        } else
        {
            nodeToSuccs.put(node, new LinkedHashSet());
            nodeToPreds.put(node, new LinkedHashSet());
            heads.add(node);
            tails.add(node);
            return;
        }
    }

    public void removeNode(Object node)
    {
        Object n;
        for(Iterator iterator1 = (new ArrayList((Collection)nodeToSuccs.get(node))).iterator(); iterator1.hasNext(); removeEdge(node, n))
            n = iterator1.next();

        nodeToSuccs.remove(node);
        Object n;
        for(Iterator iterator2 = (new ArrayList((Collection)nodeToPreds.get(node))).iterator(); iterator2.hasNext(); removeEdge(n, node))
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
            Object p;
            for(Iterator iterator2 = getPredsOf(node).iterator(); iterator2.hasNext(); logger.debug((new StringBuilder()).append("").append(p).toString()))
            {
                p = iterator2.next();
                logger.debug("     ");
            }

            logger.debug("Succs:");
            Iterator iterator3 = getSuccsOf(node).iterator();
            while(iterator3.hasNext()) 
            {
                Object s = iterator3.next();
                logger.debug("     ");
                logger.debug((new StringBuilder()).append("").append(s).toString());
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/HashMutableDirectedGraph);
    protected final Map nodeToPreds;
    protected final Map nodeToSuccs;
    protected final Set heads;
    protected final Set tails;

}
