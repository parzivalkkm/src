// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DfsForBackEdge.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.tagkit.Tag;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            DominatorsFinder

public class DfsForBackEdge
{

    DfsForBackEdge(Chain chain, DirectedGraph peg)
    {
        domFinder = new DominatorsFinder(chain, peg);
        Iterator it = chain.iterator();
        dfs(it, peg);
        testBackEdge();
    }

    private void dfs(Iterator it, DirectedGraph g)
    {
        do
        {
            if(!it.hasNext())
                break;
            Object s = it.next();
            if(!gray.contains(s))
                visitNode(g, s);
        } while(true);
    }

    private void visitNode(DirectedGraph g, Object s)
    {
        gray.add(s);
        Iterator it = g.getSuccsOf(s).iterator();
        if(g.getSuccsOf(s).size() > 0)
            do
            {
                if(!it.hasNext())
                    break;
                Object succ = it.next();
                if(!gray.contains(succ))
                    visitNode(g, succ);
                else
                if(gray.contains(succ) && !black.contains(succ))
                {
                    FlowSet dominators = domFinder.getDominatorsOf(s);
                    if(dominators.contains(succ))
                    {
                        System.out.println((new StringBuilder()).append("s is ").append(s).toString());
                        System.out.println((new StringBuilder()).append("succ is ").append(succ).toString());
                        backEdges.put(s, succ);
                    }
                }
            } while(true);
        black.add(s);
    }

    protected Map getBackEdges()
    {
        return backEdges;
    }

    private void testBackEdge()
    {
        System.out.println("===test backEdges==");
        Set maps = backEdges.entrySet();
        JPegStmt value;
        Tag tag1;
        for(Iterator iter = maps.iterator(); iter.hasNext(); System.out.println((new StringBuilder()).append("---value=  ").append(tag1).append(" ").append(value).toString()))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iter.next();
            JPegStmt key = (JPegStmt)entry.getKey();
            Tag tag = (Tag)key.getTags().get(0);
            System.out.println((new StringBuilder()).append("---key=  ").append(tag).append(" ").append(key).toString());
            value = (JPegStmt)entry.getValue();
            tag1 = (Tag)value.getTags().get(0);
        }

        System.out.println("===test backEdges==end==");
    }

    private final Map backEdges = new HashMap();
    private final Set gray = new HashSet();
    private final Set black = new HashSet();
    private final DominatorsFinder domFinder;
}
