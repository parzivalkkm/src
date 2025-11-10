// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SlowPseudoTopologicalOrderer.java

package soot.toolkits.graph;

import java.util.*;
import soot.G;
import soot.Singletons;

// Referenced classes of package soot.toolkits.graph:
//            Orderer, DirectedGraph

public class SlowPseudoTopologicalOrderer
    implements Orderer
{
    private static class ReverseOrderBuilder extends AbstractOrderBuilder
    {

        protected void visitNode(Object startStmt)
        {
            LinkedList stmtStack = new LinkedList();
            LinkedList indexStack = new LinkedList();
            stmtToColor.put(startStmt, AbstractOrderBuilder.Color.GRAY);
            stmtStack.addLast(startStmt);
            indexStack.addLast(Integer.valueOf(-1));
            do
            {
                if(stmtStack.isEmpty())
                    break;
                int toVisitIndex = ((Integer)indexStack.removeLast()).intValue();
                Object toVisitNode = stmtStack.getLast();
                toVisitIndex++;
                indexStack.addLast(Integer.valueOf(toVisitIndex));
                if(toVisitIndex >= graph.getPredsOf(toVisitNode).size())
                {
                    if(reverse)
                        order.addLast(toVisitNode);
                    else
                        order.addFirst(toVisitNode);
                    stmtToColor.put(toVisitNode, AbstractOrderBuilder.Color.BLACK);
                    stmtStack.removeLast();
                    indexStack.removeLast();
                } else
                {
                    Object childNode = graph.getPredsOf(toVisitNode).get(toVisitIndex);
                    if(stmtToColor.get(childNode) == AbstractOrderBuilder.Color.WHITE)
                    {
                        stmtToColor.put(childNode, AbstractOrderBuilder.Color.GRAY);
                        stmtStack.addLast(childNode);
                        indexStack.addLast(Integer.valueOf(-1));
                    }
                }
            } while(true);
        }

        public ReverseOrderBuilder(DirectedGraph graph)
        {
            super(graph, false);
        }
    }

    private static class ForwardOrderBuilder extends AbstractOrderBuilder
    {

        public LinkedList computeOrder()
        {
            reverseOrder = (new ReverseOrderBuilder(graph)).computeOrder();
            return super.computeOrder();
        }

        protected void visitNode(Object startStmt)
        {
            LinkedList stmtStack = new LinkedList();
            LinkedList indexStack = new LinkedList();
            stmtToColor.put(startStmt, AbstractOrderBuilder.Color.GRAY);
            stmtStack.addLast(startStmt);
            indexStack.addLast(Integer.valueOf(-1));
            do
            {
                if(stmtStack.isEmpty())
                    break;
                int toVisitIndex = ((Integer)indexStack.removeLast()).intValue();
                Object toVisitNode = stmtStack.getLast();
                toVisitIndex++;
                indexStack.addLast(Integer.valueOf(toVisitIndex));
                if(toVisitIndex >= graph.getSuccsOf(toVisitNode).size())
                {
                    if(reverse)
                        order.addLast(toVisitNode);
                    else
                        order.addFirst(toVisitNode);
                    stmtToColor.put(toVisitNode, AbstractOrderBuilder.Color.BLACK);
                    stmtStack.removeLast();
                    indexStack.removeLast();
                } else
                {
                    List orderedSuccs = (List)succsMap.get(toVisitNode);
                    if(orderedSuccs == null)
                    {
                        orderedSuccs = new LinkedList();
                        succsMap.put(toVisitNode, orderedSuccs);
                        List allsuccs = graph.getSuccsOf(toVisitNode);
                        for(int i = 0; i < allsuccs.size(); i++)
                        {
                            Object cur = allsuccs.get(i);
                            int j = 0;
                            do
                            {
                                if(j >= orderedSuccs.size())
                                    break;
                                Object comp = orderedSuccs.get(j);
                                if(reverseOrder.indexOf(cur) < reverseOrder.indexOf(comp))
                                    break;
                                j++;
                            } while(true);
                            orderedSuccs.add(j, cur);
                        }

                    }
                    Object childNode = orderedSuccs.get(toVisitIndex);
                    if(stmtToColor.get(childNode) == AbstractOrderBuilder.Color.WHITE)
                    {
                        stmtToColor.put(childNode, AbstractOrderBuilder.Color.GRAY);
                        stmtStack.addLast(childNode);
                        indexStack.addLast(Integer.valueOf(-1));
                    }
                }
            } while(true);
        }

        private final HashMap succsMap = new HashMap();
        private List reverseOrder;

        public ForwardOrderBuilder(DirectedGraph graph, boolean reverse)
        {
            super(graph, reverse);
        }
    }

    private static abstract class AbstractOrderBuilder
    {
        protected static final class Color extends Enum
        {

            public static Color[] values()
            {
                return (Color[])$VALUES.clone();
            }

            public static Color valueOf(String name)
            {
                return (Color)Enum.valueOf(soot/toolkits/graph/SlowPseudoTopologicalOrderer$AbstractOrderBuilder$Color, name);
            }

            public static final Color WHITE;
            public static final Color GRAY;
            public static final Color BLACK;
            private static final Color $VALUES[];

            static 
            {
                WHITE = new Color("WHITE", 0);
                GRAY = new Color("GRAY", 1);
                BLACK = new Color("BLACK", 2);
                $VALUES = (new Color[] {
                    WHITE, GRAY, BLACK
                });
            }

            private Color(String s, int i)
            {
                super(s, i);
            }
        }


        protected abstract void visitNode(Object obj);

        public LinkedList computeOrder()
        {
            Object s;
            for(Iterator iterator = graph.iterator(); iterator.hasNext(); stmtToColor.put(s, Color.WHITE))
                s = iterator.next();

            Iterator iterator1 = graph.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object s = iterator1.next();
                if(stmtToColor.get(s) == Color.WHITE)
                    visitNode(s);
            } while(true);
            return order;
        }

        protected final Map stmtToColor = new HashMap();
        protected final LinkedList order = new LinkedList();
        protected final DirectedGraph graph;
        protected final boolean reverse;

        protected AbstractOrderBuilder(DirectedGraph g, boolean reverse)
        {
            graph = g;
            this.reverse = reverse;
        }
    }


    public SlowPseudoTopologicalOrderer(soot.Singletons.Global g)
    {
        mIsReversed = false;
    }

    public static SlowPseudoTopologicalOrderer v()
    {
        return G.v().soot_toolkits_graph_SlowPseudoTopologicalOrderer();
    }

    public SlowPseudoTopologicalOrderer()
    {
        mIsReversed = false;
    }

    public List newList(DirectedGraph g, boolean reverse)
    {
        mIsReversed = reverse;
        return (new ForwardOrderBuilder(g, reverse)).computeOrder();
    }

    /**
     * @deprecated Method SlowPseudoTopologicalOrderer is deprecated
     */

    public SlowPseudoTopologicalOrderer(boolean isReversed)
    {
        mIsReversed = false;
        mIsReversed = isReversed;
    }

    /**
     * @deprecated Method newList is deprecated
     */

    public List newList(DirectedGraph g)
    {
        return (new ForwardOrderBuilder(g, mIsReversed)).computeOrder();
    }

    /**
     * @deprecated Method setReverseOrder is deprecated
     */

    public void setReverseOrder(boolean isReversed)
    {
        mIsReversed = isReversed;
    }

    /**
     * @deprecated Method isReverseOrder is deprecated
     */

    public boolean isReverseOrder()
    {
        return mIsReversed;
    }

    private boolean mIsReversed;
}
