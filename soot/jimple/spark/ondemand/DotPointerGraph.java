// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotPointerGraph.java

package soot.jimple.spark.ondemand;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.spark.ondemand.genericutil.Predicate;
import soot.jimple.spark.pag.*;

public class DotPointerGraph
{

    public DotPointerGraph()
    {
    }

    public void addAssign(VarNode from, VarNode to)
    {
        addEdge(to, from, "", "black");
    }

    private void addEdge(Node from, Node to, String edgeLabel, String color)
    {
        nodes.add(from);
        nodes.add(to);
        addEdge(PagToDotDumper.makeNodeName(from), PagToDotDumper.makeNodeName(to), edgeLabel, color);
    }

    private void addEdge(String from, String to, String edgeLabel, String color)
    {
        StringBuffer tmp = new StringBuffer();
        tmp.append("    ");
        tmp.append(from);
        tmp.append(" -> ");
        tmp.append(to);
        tmp.append(" [label=\"");
        tmp.append(edgeLabel);
        tmp.append("\", color=");
        tmp.append(color);
        tmp.append("];");
        edges.add(tmp.toString());
    }

    public void addNew(AllocNode from, VarNode to)
    {
        addEdge(to, from, "", "yellow");
    }

    public void addCall(VarNode from, VarNode to, Integer callSite)
    {
        addEdge(to, from, callSite.toString(), "blue");
    }

    public void addMatch(VarNode from, VarNode to)
    {
        addEdge(to, from, "", "brown");
    }

    public void addLoad(FieldRefNode from, VarNode to)
    {
        addEdge(to, from.getBase(), from.getField().toString(), "green");
    }

    public void addStore(VarNode from, FieldRefNode to)
    {
        addEdge(to.getBase(), from, to.getField().toString(), "red");
    }

    public int numEdges()
    {
        return edges.size();
    }

    public void dump(String filename)
    {
        PrintWriter pw = null;
        try
        {
            pw = new PrintWriter(new FileOutputStream(filename));
        }
        catch(FileNotFoundException e)
        {
            logger.error(e.getMessage(), e);
        }
        pw.println("digraph G {");
        Predicate falsePred = new Predicate() {

            public boolean test(Node obj_)
            {
                return false;
            }

            public volatile boolean test(Object obj)
            {
                return test((Node)obj);
            }

            final DotPointerGraph this$0;

            
            {
                this.this$0 = DotPointerGraph.this;
                super();
            }
        }
;
        Node node;
        for(Iterator iterator = nodes.iterator(); iterator.hasNext(); pw.println(PagToDotDumper.makeDotNodeLabel(node, falsePred)))
            node = (Node)iterator.next();

        String edge;
        for(Iterator iterator1 = edges.iterator(); iterator1.hasNext(); pw.println(edge))
            edge = (String)iterator1.next();

        pw.println("}");
        pw.close();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/ondemand/DotPointerGraph);
    private final Set edges = new HashSet();
    private final Set nodes = new HashSet();

}
