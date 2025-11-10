// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugAbstractionTree.java

package soot.jimple.infoflow.util;

import com.google.common.escape.Escaper;
import com.google.common.html.HtmlEscapers;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.data.Abstraction;
import soot.util.IdentityHashSet;

public final class DebugAbstractionTree
{

    private DebugAbstractionTree()
    {
    }

    public static String createDotGraph(Abstraction absStart, boolean printNeighbors)
    {
        IdentityHashMap absToId = new IdentityHashMap();
        ArrayDeque workQueue = new ArrayDeque();
        StringBuilder sbNodes = new StringBuilder();
        StringBuilder sbEdges = new StringBuilder();
        int idCounter = 0;
        workQueue.add(absStart);
        do
        {
            if(workQueue.isEmpty())
                break;
            Abstraction p = (Abstraction)workQueue.poll();
            Integer id = (Integer)absToId.get(p);
            if(id == null)
            {
                idCounter++;
                absToId.put(p, Integer.valueOf(idCounter));
                String absName = String.valueOf(idCounter);
                logger.info((new StringBuilder()).append(idCounter).append(": ").append(p).toString());
                StringBuilder neighbors = new StringBuilder();
                for(int i = 0; i < p.getNeighborCount(); i++)
                    neighbors.append(String.format("|<n%d> n%d", new Object[] {
                        Integer.valueOf(i), Integer.valueOf(i)
                    }));

                if(p.getNeighborCount() > 0 && printNeighbors)
                    workQueue.addAll(p.getNeighbors());
                if(p.getPredecessor() != null)
                    workQueue.add(p.getPredecessor());
                else
                if(p.getSourceContext() != null)
                    absName = (new StringBuilder()).append(absName).append(" [source]").toString();
                sbNodes.append(String.format("    abs%d[label=\"{%s|{<a> A%s}}\"];\n", new Object[] {
                    Integer.valueOf(idCounter), absName, neighbors.toString()
                }));
            }
        } while(true);
        workQueue.add(absStart);
        Set seen = new IdentityHashSet();
        do
        {
            if(workQueue.isEmpty())
                break;
            Abstraction p = (Abstraction)workQueue.poll();
            if(seen.add(p))
            {
                Integer id = (Integer)absToId.get(p);
                Abstraction pred = p.getPredecessor();
                if(pred != null)
                {
                    int dest = ((Integer)absToId.get(pred)).intValue();
                    sbEdges.append(String.format("    abs%s:a -> abs%d;\n", new Object[] {
                        id, Integer.valueOf(dest)
                    }));
                    workQueue.add(pred);
                }
                if(p.getNeighborCount() > 0 && printNeighbors)
                {
                    int i = 0;
                    for(Iterator iterator = p.getNeighbors().iterator(); iterator.hasNext();)
                    {
                        Abstraction n = (Abstraction)iterator.next();
                        int dest = ((Integer)absToId.get(n)).intValue();
                        sbEdges.append(String.format("    abs%s:n%s -> abs%d;\n", new Object[] {
                            id, Integer.valueOf(i), Integer.valueOf(dest)
                        }));
                        i++;
                    }

                    workQueue.addAll(p.getNeighbors());
                }
            }
        } while(true);
        return (new StringBuilder()).append("digraph Debug {\n    node [shape=record];\n").append(sbNodes.toString()).append(sbEdges.toString()).append("}").toString();
    }

    private static String escape(String string)
    {
        return HtmlEscapers.htmlEscaper().escape(string);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/util/DebugAbstractionTree);

}
