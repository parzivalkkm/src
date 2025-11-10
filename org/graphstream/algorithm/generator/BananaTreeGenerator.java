// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BananaTreeGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class BananaTreeGenerator extends BaseGenerator
{

    public BananaTreeGenerator()
    {
        this(4);
    }

    public BananaTreeGenerator(int k)
    {
        this.k = k;
        setCoordinates = true;
        currentStarIndex = 0;
        edgeId = 0;
    }

    public void begin()
    {
        addNode("root");
    }

    public boolean nextEvents()
    {
        addNode(getNodeId(currentStarIndex, 0));
        for(int i = 1; i < k; i++)
        {
            addNode(getNodeId(currentStarIndex, i));
            addEdge(String.format("E%04d", new Object[] {
                Integer.valueOf(edgeId++)
            }), getNodeId(currentStarIndex, 0), getNodeId(currentStarIndex, i));
        }

        addEdge(String.format("E%04d", new Object[] {
            Integer.valueOf(edgeId++)
        }), getNodeId(currentStarIndex, 1), "root");
        currentStarIndex++;
        if(setCoordinates)
            flushCoords();
        return true;
    }

    protected String getNodeId(int star, int index)
    {
        return String.format("S%02d_%02d", new Object[] {
            Integer.valueOf(star), Integer.valueOf(index)
        });
    }

    protected void flushCoords()
    {
        sendNodeAttributeChanged(sourceId, "root", "x", null, Integer.valueOf(0));
        sendNodeAttributeChanged(sourceId, "root", "y", null, Integer.valueOf(0));
        double r1 = 8D;
        for(int i = 0; i < currentStarIndex; i++)
        {
            double a = ((double)(i * 2) * 3.1415926535897931D) / (double)currentStarIndex;
            double rx = r1 * Math.cos(a);
            double ry = r1 * Math.sin(a);
            sendNodeAttributeChanged(sourceId, getNodeId(i, 0), "x", null, Double.valueOf(rx));
            sendNodeAttributeChanged(sourceId, getNodeId(i, 0), "y", null, Double.valueOf(ry));
            for(int j = 1; j < k; j++)
            {
                double b = a - ((double)((j - 1) * 2) * 3.1415926535897931D) / (double)(k - 1);
                double r2 = 0.80000000000000004D * r1 * Math.sin(3.1415926535897931D / (double)currentStarIndex);
                sendNodeAttributeChanged(sourceId, getNodeId(i, j), "x", null, Double.valueOf(rx - r2 * Math.cos(b)));
                sendNodeAttributeChanged(sourceId, getNodeId(i, j), "y", null, Double.valueOf(ry - r2 * Math.sin(b)));
            }

        }

    }

    protected int k;
    protected int currentStarIndex;
    protected int edgeId;
    protected boolean setCoordinates;
}
