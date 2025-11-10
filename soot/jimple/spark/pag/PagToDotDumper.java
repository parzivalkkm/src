// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PagToDotDumper.java

package soot.jimple.spark.pag;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.spark.ondemand.genericutil.Predicate;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.pag:
//            FieldRefNode, LocalVarNode, AllocNode, VarNode, 
//            Node, PAG

public class PagToDotDumper
{
    class P2SetToDotPrinter extends P2SetVisitor
    {

        public void visit(Node n)
        {
            ps.println((new StringBuilder()).append("\t").append(PagToDotDumper.makeNodeName(n)).append(" [label=\"").append(PagToDotDumper.makeLabel((AllocNode)n)).append("\"];").toString());
            ps.print((new StringBuilder()).append("\t").append(PagToDotDumper.makeNodeName(curNode)).append(" -> ").toString());
            ps.println((new StringBuilder()).append(PagToDotDumper.makeNodeName(n)).append(";").toString());
        }

        private final Node curNode;
        private final PrintStream ps;
        final PagToDotDumper this$0;

        P2SetToDotPrinter(Node curNode, PrintStream ps)
        {
            this.this$0 = PagToDotDumper.this;
            super();
            this.curNode = curNode;
            this.ps = ps;
        }
    }


    public PagToDotDumper(PAG pag)
    {
        this.pag = pag;
        vmatches = new HashMap();
        invVmatches = new HashMap();
    }

    private void buildVmatchEdges()
    {
        for(Iterator iter = pag.loadSourcesIterator(); iter.hasNext();)
        {
            FieldRefNode frn1 = (FieldRefNode)iter.next();
            Iterator iter2 = pag.storeInvSourcesIterator();
            while(iter2.hasNext()) 
            {
                FieldRefNode frn2 = (FieldRefNode)iter2.next();
                VarNode base1 = frn1.getBase();
                VarNode base2 = frn2.getBase();
                if(frn1.getField().equals(frn2.getField()) && base1.getP2Set().hasNonEmptyIntersection(base2.getP2Set()))
                {
                    Node src[] = pag.loadLookup(frn1);
                    Node dst[] = pag.storeInvLookup(frn2);
                    int i;
                    for(i = 0; i < src.length; i++)
                        vmatches.put(src[i], dst);

                    i = 0;
                    while(i < dst.length) 
                    {
                        invVmatches.put(dst[i], src);
                        i++;
                    }
                }
            }
        }

    }

    private void debug(FieldRefNode frn1, FieldRefNode frn2, VarNode base1, VarNode base2)
    {
        if((base1 instanceof LocalVarNode) && (base2 instanceof LocalVarNode))
        {
            LocalVarNode lvn1 = (LocalVarNode)base1;
            LocalVarNode lvn2 = (LocalVarNode)base2;
            if(lvn1.getMethod().getDeclaringClass().getName().equals("java.util.Hashtable$ValueCollection") && lvn1.getMethod().getName().equals("contains") && lvn2.getMethod().getDeclaringClass().getName().equals("java.util.Hashtable$ValueCollection") && lvn2.getMethod().getName().equals("<init>"))
            {
                System.err.println((new StringBuilder()).append("Method: ").append(lvn1.getMethod().getName()).toString());
                System.err.println(makeLabel(frn1));
                System.err.println((new StringBuilder()).append("Base: ").append(base1.getVariable()).toString());
                System.err.println((new StringBuilder()).append("Field: ").append(frn1.getField()).toString());
                System.err.println(makeLabel(frn2));
                System.err.println((new StringBuilder()).append("Base: ").append(base2.getVariable()).toString());
                System.err.println((new StringBuilder()).append("Field: ").append(frn2.getField()).toString());
                if(frn1.getField().equals(frn2.getField()))
                {
                    System.err.println("field match");
                    if(base1.getP2Set().hasNonEmptyIntersection(base2.getP2Set()))
                    {
                        System.err.println("non empty");
                    } else
                    {
                        System.err.println((new StringBuilder()).append("b1: ").append(base1.getP2Set()).toString());
                        System.err.println((new StringBuilder()).append("b2: ").append(base2.getP2Set()).toString());
                    }
                }
            }
        }
    }

    private static String translateEdge(Node src, Node dest, String label)
    {
        return (new StringBuilder()).append(makeNodeName(src)).append(" -> ").append(makeNodeName(dest)).append(" [label=\"").append(label).append("\"];").toString();
    }

    public static String makeDotNodeLabel(Node n, Predicate p)
    {
        String color = "";
        if(p.test(n))
            color = ", color=red";
        String label;
        if(n instanceof LocalVarNode)
            label = makeLabel((LocalVarNode)n);
        else
        if(n instanceof AllocNode)
            label = makeLabel((AllocNode)n);
        else
        if(n instanceof FieldRefNode)
            label = makeLabel((FieldRefNode)n);
        else
            label = n.toString();
        return (new StringBuilder()).append(makeNodeName(n)).append("[label=\"").append(label).append("\"").append(color).append("];").toString();
    }

    private static String translateLabel(Node n)
    {
        return makeDotNodeLabel(n, emptyP2SetPred);
    }

    private boolean isDefinedIn(LocalVarNode lvNode, String cName, String mName)
    {
        return lvNode.getMethod() != null && lvNode.getMethod().getDeclaringClass().getName().equals(cName) && lvNode.getMethod().getName().equals(mName);
    }

    private void printOneNode(VarNode node)
    {
        PrintStream ps = System.err;
        ps.println(makeLabel(node));
        Node succs[] = pag.simpleInvLookup(node);
        ps.println("assign");
        ps.println("======");
        for(int i = 0; i < succs.length; i++)
            ps.println(succs[i]);

        succs = pag.allocInvLookup(node);
        ps.println("new");
        ps.println("======");
        for(int i = 0; i < succs.length; i++)
            ps.println(succs[i]);

        succs = pag.loadInvLookup(node);
        ps.println("load");
        ps.println("======");
        for(int i = 0; i < succs.length; i++)
            ps.println(succs[i]);

        succs = pag.storeLookup(node);
        ps.println("store");
        ps.println("======");
        for(int i = 0; i < succs.length; i++)
            ps.println(succs[i]);

    }

    public void dumpP2SetsForLocals(String fName, String mName)
        throws FileNotFoundException
    {
        FileOutputStream fos = new FileOutputStream(new File(fName));
        PrintStream ps = new PrintStream(fos);
        ps.println("digraph G {");
        dumpLocalP2Set(mName, ps);
        ps.print("}");
    }

    private void dumpLocalP2Set(String mName, PrintStream ps)
    {
        Iterator iter = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            VarNode vNode = (VarNode)iter.next();
            if(vNode instanceof LocalVarNode)
            {
                LocalVarNode lvNode = (LocalVarNode)vNode;
                if(lvNode.getMethod() != null && lvNode.getMethod().getName().equals(mName))
                {
                    ps.println((new StringBuilder()).append("\t").append(makeNodeName(lvNode)).append(" [label=\"").append(makeLabel(lvNode)).append("\"];").toString());
                    lvNode.getP2Set().forall(new P2SetToDotPrinter(lvNode, ps));
                }
            }
        } while(true);
    }

    public void dumpPAGForMethod(String fName, String cName, String mName)
        throws FileNotFoundException
    {
        FileOutputStream fos = new FileOutputStream(new File(fName));
        PrintStream ps = new PrintStream(fos);
        ps.println("digraph G {");
        ps.println("\trankdir=LR;");
        dumpLocalPAG(cName, mName, ps);
        ps.print("}");
        try
        {
            fos.close();
        }
        catch(IOException e)
        {
            logger.error(e.getMessage(), e);
        }
        ps.close();
    }

    private void dumpLocalPAG(String cName, String mName, PrintStream ps)
    {
        Iterator iter = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Node node = (Node)iter.next();
            if(node instanceof LocalVarNode)
            {
                LocalVarNode lvNode = (LocalVarNode)node;
                if(isDefinedIn(lvNode, cName, mName))
                    dumpForwardReachableNodesFrom(lvNode, ps);
            }
        } while(true);
    }

    private void dumpForwardReachableNodesFrom(LocalVarNode lvNode, PrintStream ps)
    {
        ps.println((new StringBuilder()).append("\t").append(translateLabel(lvNode)).toString());
        Node succs[] = pag.simpleInvLookup(lvNode);
        for(int i = 0; i < succs.length; i++)
        {
            ps.println((new StringBuilder()).append("\t").append(translateLabel(succs[i])).toString());
            ps.println((new StringBuilder()).append("\t").append(translateEdge(lvNode, succs[i], "assign")).toString());
        }

        succs = pag.allocInvLookup(lvNode);
        for(int i = 0; i < succs.length; i++)
        {
            ps.println((new StringBuilder()).append("\t").append(translateLabel(succs[i])).toString());
            ps.println((new StringBuilder()).append("\t").append(translateEdge(lvNode, succs[i], "new")).toString());
        }

        succs = pag.loadInvLookup(lvNode);
        for(int i = 0; i < succs.length; i++)
        {
            FieldRefNode frNode = (FieldRefNode)succs[i];
            ps.println((new StringBuilder()).append("\t").append(translateLabel(frNode)).toString());
            ps.println((new StringBuilder()).append("\t").append(translateLabel(frNode.getBase())).toString());
            ps.println((new StringBuilder()).append("\t").append(translateEdge(lvNode, frNode, "load")).toString());
            ps.println((new StringBuilder()).append("\t").append(translateEdge(frNode, frNode.getBase(), "getBase")).toString());
        }

        succs = pag.storeLookup(lvNode);
        for(int i = 0; i < succs.length; i++)
        {
            FieldRefNode frNode = (FieldRefNode)succs[i];
            ps.println((new StringBuilder()).append("\t").append(translateLabel(frNode)).toString());
            ps.println((new StringBuilder()).append("\t").append(translateLabel(frNode.getBase())).toString());
            ps.println((new StringBuilder()).append("\t").append(translateEdge(frNode, lvNode, "store")).toString());
            ps.println((new StringBuilder()).append("\t").append(translateEdge(frNode, frNode.getBase(), "getBase")).toString());
        }

    }

    public void traceNode(int id)
    {
        buildVmatchEdges();
        String fName = (new StringBuilder()).append("trace.").append(id).append(".dot").toString();
        try
        {
            FileOutputStream fos = new FileOutputStream(new File(fName));
            PrintStream ps = new PrintStream(fos);
            ps.println("digraph G {");
            Iterator iter = pag.getVarNodeNumberer().iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                VarNode n = (VarNode)iter.next();
                if(n.getNumber() == id)
                {
                    LocalVarNode lvn = (LocalVarNode)n;
                    printOneNode(lvn);
                    trace(lvn, ps, new HashSet(), 99);
                }
            } while(true);
            ps.print("}");
            ps.close();
            fos.close();
        }
        catch(IOException e)
        {
            logger.error(e.getMessage(), e);
        }
    }

    public void traceNode(String cName, String mName, String varName)
    {
        String mName2 = mName;
        if(mName.indexOf('<') == 0)
            mName2 = mName.substring(1, mName.length() - 1);
        traceLocalVarNode((new StringBuilder()).append("trace.").append(cName).append(".").append(mName2).append(".").append(varName).append(".dot").toString(), cName, mName, varName);
    }

    public void traceLocalVarNode(String fName, String cName, String mName, String varName)
    {
        buildVmatchEdges();
        try
        {
            FileOutputStream fos = new FileOutputStream(new File(fName));
            PrintStream ps = new PrintStream(fos);
            ps.println("digraph G {");
            Iterator iter = pag.getVarNodeNumberer().iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                VarNode n = (VarNode)iter.next();
                if(n instanceof LocalVarNode)
                {
                    LocalVarNode lvn = (LocalVarNode)n;
                    if(lvn.getMethod() != null && (isDefinedIn(lvn, cName, mName) && lvn.getVariable().toString().equals(varName)))
                        trace(lvn, ps, new HashSet(), 10);
                }
            } while(true);
            ps.print("}");
            ps.close();
            fos.close();
        }
        catch(IOException e)
        {
            logger.error(e.getMessage(), e);
        }
    }

    private void trace(VarNode node, PrintStream ps, HashSet visitedNodes, int level)
    {
        if(level < 1)
            return;
        ps.println((new StringBuilder()).append("\t").append(translateLabel(node)).toString());
        Node succs[] = pag.simpleInvLookup(node);
        for(int i = 0; i < succs.length; i++)
            if(!visitedNodes.contains(succs[i]))
            {
                ps.println((new StringBuilder()).append("\t").append(translateLabel(succs[i])).toString());
                ps.println((new StringBuilder()).append("\t").append(translateEdge(node, succs[i], "assign")).toString());
                visitedNodes.add(succs[i]);
                trace((VarNode)succs[i], ps, visitedNodes, level - 1);
            }

        succs = pag.allocInvLookup(node);
        for(int i = 0; i < succs.length; i++)
            if(!visitedNodes.contains(succs[i]))
            {
                ps.println((new StringBuilder()).append("\t").append(translateLabel(succs[i])).toString());
                ps.println((new StringBuilder()).append("\t").append(translateEdge(node, succs[i], "new")).toString());
            }

        succs = (Node[])vmatches.get(node);
        if(succs != null)
        {
            for(int i = 0; i < succs.length; i++)
                if(!visitedNodes.contains(succs[i]))
                {
                    ps.println((new StringBuilder()).append("\t").append(translateLabel(succs[i])).toString());
                    ps.println((new StringBuilder()).append("\t").append(translateEdge(node, succs[i], "vmatch")).toString());
                    trace((VarNode)succs[i], ps, visitedNodes, level - 1);
                }

        }
    }

    public static String makeNodeName(Node n)
    {
        return (new StringBuilder()).append("node_").append(n.getNumber()).toString();
    }

    public static String makeLabel(AllocNode n)
    {
        return n.getNewExpr().toString();
    }

    public static String makeLabel(LocalVarNode n)
    {
        SootMethod sm = n.getMethod();
        return (new StringBuilder()).append("LV ").append(n.getVariable().toString()).append(" ").append(n.getNumber()).append("\\n").append(sm.getDeclaringClass()).append("\\n").append(sm.getName()).toString();
    }

    public static String makeLabel(FieldRefNode node)
    {
        if(node.getField() instanceof SootField)
        {
            SootField sf = (SootField)node.getField();
            return (new StringBuilder()).append("FNR ").append(makeLabel(node.getBase())).append(".").append(sf.getName()).toString();
        } else
        {
            return (new StringBuilder()).append("FNR ").append(makeLabel(node.getBase())).append(".").append(node.getField()).toString();
        }
    }

    public static String makeLabel(VarNode base)
    {
        if(base instanceof LocalVarNode)
            return makeLabel((LocalVarNode)base);
        else
            return base.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/pag/PagToDotDumper);
    public static final int TRACE_MAX_LVL = 99;
    private PAG pag;
    private HashMap vmatches;
    private HashMap invVmatches;
    private static final Predicate emptyP2SetPred = new Predicate() {

        public boolean test(Node n)
        {
            return !(n instanceof AllocNode) && n.getP2Set().isEmpty();
        }

        public volatile boolean test(Object obj)
        {
            return test((Node)obj);
        }

    }
;

}
