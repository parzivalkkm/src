// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PseudoTopologicalOrderer.java

package soot.toolkits.graph;

import java.util.*;

// Referenced classes of package soot.toolkits.graph:
//            Orderer, DirectedGraph

public class PseudoTopologicalOrderer
    implements Orderer
{
    private static class ReverseOrderBuilder
    {

        public List computeOrder(boolean reverse)
        {
            Iterator iterator = graph.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object s = iterator.next();
                if(visited.add(s))
                    visitNode(s);
            } while(orderLength != graphSize);
            if(reverse)
                reverseArray(order);
            return Arrays.asList(order);
        }

        private void visitNode(Object startStmt)
        {
            int last = 0;
            stmtStack[last] = startStmt;
            indexStack[last++] = -1;
            do
            {
                if(last <= 0)
                    break;
                int toVisitIndex = ++indexStack[last - 1];
                Object toVisitNode = stmtStack[last - 1];
                List succs = graph.getSuccsOf(toVisitNode);
                if(toVisitIndex >= succs.size())
                {
                    order[orderLength++] = toVisitNode;
                    last--;
                } else
                {
                    Object childNode = succs.get(toVisitIndex);
                    if(visited.add(childNode))
                    {
                        stmtStack[last] = childNode;
                        indexStack[last++] = -1;
                    }
                }
            } while(true);
        }

        private static void reverseArray(Object array[])
        {
            int max = array.length >> 1;
            int i = 0;
            for(int j = array.length - 1; i < max; j--)
            {
                Object temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
            }

        }

        private final DirectedGraph graph;
        private final int graphSize;
        private final int indexStack[];
        private final Object stmtStack[];
        private final Set visited;
        private final Object order[];
        private int orderLength;

        public ReverseOrderBuilder(DirectedGraph g)
        {
            graph = g;
            int n = g.size();
            graphSize = n;
            visited = Collections.newSetFromMap(new IdentityHashMap(n * 2 + 1));
            indexStack = new int[n];
            Object tempStmtStack[] = (Object[])new Object[n];
            stmtStack = tempStmtStack;
            Object tempOrder[] = (Object[])new Object[n];
            order = tempOrder;
            orderLength = 0;
        }
    }


    public PseudoTopologicalOrderer()
    {
        mIsReversed = false;
    }

    public List newList(DirectedGraph g, boolean reverse)
    {
        mIsReversed = reverse;
        return (new ReverseOrderBuilder(g)).computeOrder(!reverse);
    }

    /**
     * @deprecated Method PseudoTopologicalOrderer is deprecated
     */

    public PseudoTopologicalOrderer(boolean isReversed)
    {
        mIsReversed = false;
        mIsReversed = isReversed;
    }

    /**
     * @deprecated Method newList is deprecated
     */

    public List newList(DirectedGraph g)
    {
        return (new ReverseOrderBuilder(g)).computeOrder(!mIsReversed);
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

    public static final boolean REVERSE = true;
    private boolean mIsReversed;
}
