// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGToDotGraph.java

package soot.util.cfgcmd;

import java.util.*;
import soot.*;
import soot.toolkits.exceptions.ThrowableSet;
import soot.toolkits.graph.*;
import soot.util.dot.*;

public class CFGToDotGraph
{
    private static class DotNamer extends HashMap
    {

        String getName(Object node)
        {
            Integer index = (Integer)get(node);
            if(index == null)
            {
                index = Integer.valueOf(nodecount++);
                put(node, index);
            }
            return index.toString();
        }

        int getNumber(Object node)
        {
            Integer index = (Integer)get(node);
            if(index == null)
            {
                index = Integer.valueOf(nodecount++);
                put(node, index);
            }
            return index.intValue();
        }

        private int nodecount;

        DotNamer(int initialCapacity, float loadFactor)
        {
            super(initialCapacity, loadFactor);
            nodecount = 0;
        }
    }

    private static class ExceptionDestComparator
        implements Comparator
    {

        private int getValue(soot.toolkits.graph.ExceptionalGraph.ExceptionDest o)
        {
            Object handler = o.getHandlerNode();
            if(handler == null)
                return 0x7fffffff;
            else
                return namer.getNumber(handler);
        }

        public int compare(soot.toolkits.graph.ExceptionalGraph.ExceptionDest o1, soot.toolkits.graph.ExceptionalGraph.ExceptionDest o2)
        {
            return getValue(o1) - getValue(o2);
        }

        public boolean equal(soot.toolkits.graph.ExceptionalGraph.ExceptionDest o1, soot.toolkits.graph.ExceptionalGraph.ExceptionDest o2)
        {
            return getValue(o1) == getValue(o2);
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((soot.toolkits.graph.ExceptionalGraph.ExceptionDest)obj, (soot.toolkits.graph.ExceptionalGraph.ExceptionDest)obj1);
        }

        private final DotNamer namer;

        ExceptionDestComparator(DotNamer namer)
        {
            this.namer = namer;
        }
    }

    private static class NodeComparator
        implements Comparator
    {

        public int compare(Object o1, Object o2)
        {
            return namer.getNumber(o1) - namer.getNumber(o2);
        }

        public boolean equal(Object o1, Object o2)
        {
            return namer.getNumber(o1) == namer.getNumber(o2);
        }

        private final DotNamer namer;

        NodeComparator(DotNamer namer)
        {
            this.namer = namer;
        }
    }


    public CFGToDotGraph()
    {
        setOnePage(true);
        setBriefLabels(false);
        setShowExceptions(true);
        setUnexceptionalControlFlowAttr("color", "black");
        setExceptionalControlFlowAttr("color", "red");
        setExceptionEdgeAttr("color", "lightgray");
        setHeadAttr("fillcolor", "gray");
        setTailAttr("fillcolor", "lightgray");
    }

    public void setOnePage(boolean onePage)
    {
        this.onePage = onePage;
    }

    public void setBriefLabels(boolean useBrief)
    {
        isBrief = useBrief;
    }

    public void setShowExceptions(boolean showExceptions)
    {
        this.showExceptions = showExceptions;
    }

    public void setUnexceptionalControlFlowAttr(String id, String value)
    {
        unexceptionalControlFlowAttr = new DotGraphAttribute(id, value);
    }

    public void setExceptionalControlFlowAttr(String id, String value)
    {
        exceptionalControlFlowAttr = new DotGraphAttribute(id, value);
    }

    public void setExceptionEdgeAttr(String id, String value)
    {
        exceptionEdgeAttr = new DotGraphAttribute(id, value);
    }

    public void setHeadAttr(String id, String value)
    {
        headAttr = new DotGraphAttribute(id, value);
    }

    public void setTailAttr(String id, String value)
    {
        tailAttr = new DotGraphAttribute(id, value);
    }

    private static Iterator sortedIterator(Collection coll, Comparator comp)
    {
        if(coll.size() <= 1)
        {
            return coll.iterator();
        } else
        {
            ArrayList list = new ArrayList(coll);
            Collections.sort(list, comp);
            return list.iterator();
        }
    }

    public DotGraph drawCFG(DirectedGraph graph, Body body)
    {
        DotGraph canvas = initDotGraph(body);
        DotNamer namer = new DotNamer((int)((float)graph.size() / 0.7F), 0.7F);
        NodeComparator comparator = new NodeComparator(namer);
        Object node;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); namer.getName(node))
            node = iterator.next();

        for(Iterator iterator1 = graph.iterator(); iterator1.hasNext();)
        {
            Object node = iterator1.next();
            canvas.drawNode(namer.getName(node));
            Iterator succsIt = sortedIterator(graph.getSuccsOf(node), comparator);
            while(succsIt.hasNext()) 
            {
                Object succ = succsIt.next();
                canvas.drawEdge(namer.getName(node), namer.getName(succ));
            }
        }

        setStyle(graph.getHeads(), canvas, namer, "filled", headAttr);
        setStyle(graph.getTails(), canvas, namer, "filled", tailAttr);
        if(!isBrief)
            formatNodeText(body, canvas, namer);
        return canvas;
    }

    public DotGraph drawCFG(ExceptionalGraph graph)
    {
        Body body = graph.getBody();
        DotGraph canvas = initDotGraph(body);
        DotNamer namer = new DotNamer((int)((float)graph.size() / 0.7F), 0.7F);
        NodeComparator nodeComparator = new NodeComparator(namer);
        Object node;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); namer.getName(node))
            node = iterator.next();

        Iterator iterator1 = graph.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object node = iterator1.next();
            canvas.drawNode(namer.getName(node));
            DotGraphEdge edge;
            for(Iterator succsIt = sortedIterator(graph.getUnexceptionalSuccsOf(node), nodeComparator); succsIt.hasNext(); edge.setAttribute(unexceptionalControlFlowAttr))
            {
                Object succ = succsIt.next();
                edge = canvas.drawEdge(namer.getName(node), namer.getName(succ));
            }

            DotGraphEdge edge;
            for(Iterator succsIt = sortedIterator(graph.getExceptionalSuccsOf(node), nodeComparator); succsIt.hasNext(); edge.setAttribute(exceptionalControlFlowAttr))
            {
                Object succ = succsIt.next();
                edge = canvas.drawEdge(namer.getName(node), namer.getName(succ));
            }

            if(showExceptions)
            {
                Collection exDests = graph.getExceptionDests(node);
                if(exDests != null)
                {
                    ExceptionDestComparator comp = new ExceptionDestComparator(namer);
                    Iterator destsIt = sortedIterator(exDests, comp);
                    while(destsIt.hasNext()) 
                    {
                        soot.toolkits.graph.ExceptionalGraph.ExceptionDest dest = (soot.toolkits.graph.ExceptionalGraph.ExceptionDest)destsIt.next();
                        Object handlerStart = dest.getHandlerNode();
                        if(handlerStart == null)
                        {
                            handlerStart = new Object() {

                                public String toString()
                                {
                                    return "Esc";
                                }

                                final CFGToDotGraph this$0;

            
            {
                this.this$0 = CFGToDotGraph.this;
                super();
            }
                            }
;
                            DotGraphNode escapeNode = canvas.drawNode(namer.getName(handlerStart));
                            escapeNode.setStyle("invis");
                        }
                        DotGraphEdge edge = canvas.drawEdge(namer.getName(node), namer.getName(handlerStart));
                        edge.setAttribute(exceptionEdgeAttr);
                        edge.setLabel(formatThrowableSet(dest.getThrowables()));
                    }
                }
            }
        } while(true);
        setStyle(graph.getHeads(), canvas, namer, "filled", headAttr);
        setStyle(graph.getTails(), canvas, namer, "filled", tailAttr);
        if(!isBrief)
            formatNodeText(graph.getBody(), canvas, namer);
        return canvas;
    }

    private DotGraph initDotGraph(Body body)
    {
        String graphname = "cfg";
        if(body != null)
            graphname = body.getMethod().getSubSignature();
        DotGraph canvas = new DotGraph(graphname);
        canvas.setGraphLabel(graphname);
        if(!onePage)
            canvas.setPageSize(8.5D, 11D);
        if(isBrief)
            canvas.setNodeShape("circle");
        else
            canvas.setNodeShape("box");
        return canvas;
    }

    private void formatNodeText(Body body, DotGraph canvas, DotNamer namer)
    {
        LabeledUnitPrinter printer = null;
        if(body != null)
        {
            printer = new BriefUnitPrinter(body);
            printer.noIndent();
        }
        DotGraphNode dotnode;
        String nodeLabel;
        for(Iterator iterator = namer.keySet().iterator(); iterator.hasNext(); dotnode.setLabel(nodeLabel))
        {
            Object node = iterator.next();
            dotnode = canvas.getNode(namer.getName(node));
            if(node instanceof DominatorNode)
            {
                DominatorNode n = (DominatorNode)node;
                node = n.getGode();
            }
            if(printer == null)
            {
                nodeLabel = node.toString();
                continue;
            }
            if(node instanceof Unit)
            {
                Unit nodeUnit = (Unit)node;
                nodeUnit.toString(printer);
                String targetLabel = (String)printer.labels().get(nodeUnit);
                if(targetLabel == null)
                    nodeLabel = printer.toString();
                else
                    nodeLabel = (new StringBuilder()).append(targetLabel).append(": ").append(printer.toString()).toString();
                continue;
            }
            if(node instanceof Block)
            {
                Block block = (Block)node;
                StringBuilder buffer = new StringBuilder();
                buffer.append(block.toShortString()).append("\\n");
                for(Iterator iterator1 = block.iterator(); iterator1.hasNext(); buffer.append(printer.toString()).append("\\l"))
                {
                    Unit unit = (Unit)iterator1.next();
                    String targetLabel = (String)printer.labels().get(unit);
                    if(targetLabel != null)
                        buffer.append(targetLabel).append(":\\n");
                    unit.toString(printer);
                }

                nodeLabel = buffer.toString();
            } else
            {
                nodeLabel = node.toString();
            }
        }

    }

    private void setStyle(Collection objects, DotGraph canvas, DotNamer namer, String style, DotGraphAttribute attrib)
    {
        DotGraphNode objectNode;
        for(Iterator iterator = objects.iterator(); iterator.hasNext(); objectNode.setAttribute(attrib))
        {
            Object object = iterator.next();
            objectNode = canvas.getNode(namer.getName(object));
            objectNode.setStyle(style);
        }

    }

    private String formatThrowableSet(ThrowableSet set)
    {
        String input = set.toAbbreviatedString();
        int inputLength = input.length();
        StringBuilder result = new StringBuilder(inputLength + 5);
        for(int i = 0; i < inputLength; i++)
        {
            char c = input.charAt(i);
            if(c == '+' || c == '-')
                result.append("\\l");
            result.append(c);
        }

        return result.toString();
    }

    private boolean onePage;
    private boolean isBrief;
    private boolean showExceptions;
    private DotGraphAttribute unexceptionalControlFlowAttr;
    private DotGraphAttribute exceptionalControlFlowAttr;
    private DotGraphAttribute exceptionEdgeAttr;
    private DotGraphAttribute headAttr;
    private DotGraphAttribute tailAttr;
}
