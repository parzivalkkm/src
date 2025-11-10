// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PetersenGraphGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class PetersenGraphGenerator extends BaseGenerator
{

    public PetersenGraphGenerator()
    {
    }

    public void begin()
    {
        makeCycle(0, 4);
        makeCycle(5, 9);
        double a = 1.5707963267948966D;
        double d = 1.2566370614359172D;
        for(int i = 0; i < 5; i++)
        {
            String id1 = getNodeId(nodes[0][i]);
            String id2 = getNodeId(nodes[1][i]);
            addEdge(getEdgeId(nodes[0][i], nodes[1][i]), id1, id2);
            double x = Math.cos(a);
            double y = Math.sin(a);
            sendNodeAttributeAdded(sourceId, id1, "x", Double.valueOf(x));
            sendNodeAttributeAdded(sourceId, id1, "y", Double.valueOf(y));
            sendNodeAttributeAdded(sourceId, id2, "x", Double.valueOf(2D * x));
            sendNodeAttributeAdded(sourceId, id2, "y", Double.valueOf(2D * y));
            a += d;
        }

    }

    public boolean nextEvents()
    {
        return false;
    }

    protected void makeCycle(int i, int j)
    {
        for(int k = i; k <= j; k++)
        {
            addNode(getNodeId(k));
            if(k > i)
                addEdge(getEdgeId(k - 1, k), getNodeId(k - 1), getNodeId(k));
        }

        addEdge(getEdgeId(i, j), getNodeId(i), getNodeId(j));
    }

    protected String getNodeId(int i)
    {
        return String.format("%02d", new Object[] {
            Integer.valueOf(i)
        });
    }

    protected String getEdgeId(int i, int j)
    {
        if(i > j)
        {
            j += i;
            i = j - i;
            j -= i;
        }
        return String.format("(%s;%s)", new Object[] {
            getNodeId(i), getNodeId(j)
        });
    }

    private int nodes[][] = {
        {
            0, 2, 4, 1, 3
        }, {
            7, 6, 5, 9, 8
        }
    };
}
