// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectedCallGraph.java

package soot.jimple.toolkits.annotation.purity;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.toolkits.graph.DirectedGraph;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            SootMethodFilter

public class DirectedCallGraph
    implements DirectedGraph
{

    public DirectedCallGraph(CallGraph cg, SootMethodFilter filter, Iterator heads, boolean verbose)
    {
        List filteredHeads = new LinkedList();
        do
        {
            if(!heads.hasNext())
                break;
            SootMethod m = (SootMethod)heads.next();
            if(m.isConcrete() && filter.want(m))
                filteredHeads.add(m);
        } while(true);
        nodes = new HashSet(filteredHeads);
        MultiMap s = new HashMultiMap();
        MultiMap p = new HashMultiMap();
        if(verbose)
            logger.debug("[AM] dumping method dependencies");
        int nb = 0;
        Set newRemain;
        for(Set remain = new HashSet(filteredHeads); !remain.isEmpty(); remain = newRemain)
        {
            newRemain = new HashSet();
label0:
            for(Iterator iterator2 = remain.iterator(); iterator2.hasNext(); nb++)
            {
                SootMethod m = (SootMethod)iterator2.next();
                if(verbose)
                    logger.debug((new StringBuilder()).append(" |- ").append(m.toString()).append(" calls").toString());
                Iterator itt = cg.edgesOutOf(m);
                do
                {
                    if(!itt.hasNext())
                        continue label0;
                    Edge edge = (Edge)itt.next();
                    SootMethod mm = edge.tgt();
                    boolean keep = mm.isConcrete() && filter.want(mm);
                    if(verbose)
                        logger.debug((new StringBuilder()).append(" |  |- ").append(mm.toString()).append(keep ? "" : " (filtered out)").toString());
                    if(keep)
                    {
                        if(nodes.add(mm))
                            newRemain.add(mm);
                        s.put(m, mm);
                        p.put(mm, m);
                    }
                } while(true);
            }

        }

        logger.debug((new StringBuilder()).append("[AM] number of methods to be analysed: ").append(nb).toString());
        succ = new HashMap();
        pred = new HashMap();
        tails = new LinkedList();
        this.heads = new LinkedList();
        Iterator iterator1 = nodes.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            SootMethod x = (SootMethod)iterator1.next();
            Set ss = s.get(x);
            Set pp = p.get(x);
            succ.put(x, new LinkedList(ss));
            pred.put(x, new LinkedList(pp));
            if(ss.isEmpty())
                tails.add(x);
            if(pp.isEmpty())
                this.heads.add(x);
        } while(true);
        size = nodes.size();
    }

    public List getHeads()
    {
        return heads;
    }

    public List getTails()
    {
        return tails;
    }

    public Iterator iterator()
    {
        return nodes.iterator();
    }

    public int size()
    {
        return size;
    }

    public List getSuccsOf(SootMethod s)
    {
        return (List)succ.get(s);
    }

    public List getPredsOf(SootMethod s)
    {
        return (List)pred.get(s);
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((SootMethod)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((SootMethod)obj);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/purity/DirectedCallGraph);
    protected Set nodes;
    protected Map succ;
    protected Map pred;
    protected List heads;
    protected List tails;
    protected int size;

}
