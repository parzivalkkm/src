// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GridGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class GridGenerator extends BaseGenerator
{

    public GridGenerator()
    {
        this(false, false);
    }

    public GridGenerator(boolean cross, boolean tore)
    {
        this(cross, tore, false);
    }

    public GridGenerator(boolean cross, boolean tore, boolean generateXY)
    {
        this(cross, tore, false, false);
    }

    public GridGenerator(boolean cross, boolean tore, boolean generateXY, boolean directed)
    {
        this.cross = false;
        this.tore = false;
        this.generateXY = true;
        currentSize = 0;
        edgeNames = 0;
        this.cross = cross;
        this.tore = tore;
        this.generateXY = generateXY;
        this.directed = directed;
    }

    public void begin()
    {
        addNode(nodeName(0, 0), 0.0D, 0.0D);
    }

    public boolean nextEvents()
    {
        currentSize++;
        for(int y = 0; y < currentSize; y++)
        {
            String id = nodeName(currentSize, y);
            addNode(id, currentSize, y);
            addEdge(Integer.toString(edgeNames++), nodeName(currentSize - 1, y), id);
            if(y <= 0)
                continue;
            addEdge(Integer.toString(edgeNames++), nodeName(currentSize, y - 1), id);
            if(cross)
            {
                addEdge(Integer.toString(edgeNames++), nodeName(currentSize - 1, y - 1), id);
                addEdge(Integer.toString(edgeNames++), nodeName(currentSize, y - 1), nodeName(currentSize - 1, y));
            }
        }

        for(int x = 0; x <= currentSize; x++)
        {
            String id = nodeName(x, currentSize);
            addNode(id, x, currentSize);
            addEdge(Integer.toString(edgeNames++), nodeName(x, currentSize - 1), id);
            if(x <= 0)
                continue;
            addEdge(Integer.toString(edgeNames++), nodeName(x - 1, currentSize), id);
            if(cross)
            {
                addEdge(Integer.toString(edgeNames++), nodeName(x - 1, currentSize - 1), id);
                addEdge(Integer.toString(edgeNames++), nodeName(x - 1, currentSize), nodeName(x, currentSize - 1));
            }
        }

        return true;
    }

    public void end()
    {
        if(tore && currentSize > 0)
        {
            for(int y = 0; y <= currentSize; y++)
            {
                addEdge(Integer.toString(edgeNames++), nodeName(currentSize, y), nodeName(0, y));
                if(cross && y > 0)
                {
                    addEdge(Integer.toString(edgeNames++), nodeName(currentSize, y), nodeName(0, y - 1));
                    addEdge(Integer.toString(edgeNames++), nodeName(currentSize, y - 1), nodeName(0, y));
                }
            }

            for(int x = 0; x <= currentSize; x++)
            {
                addEdge(Integer.toString(edgeNames++), nodeName(x, currentSize), nodeName(x, 0));
                if(cross && x > 0)
                {
                    addEdge(Integer.toString(edgeNames++), nodeName(x, currentSize), nodeName(x - 1, 0));
                    addEdge(Integer.toString(edgeNames++), nodeName(x - 1, currentSize), nodeName(x, 0));
                }
            }

            if(cross)
            {
                addEdge(Integer.toString(edgeNames++), nodeName(currentSize, 0), nodeName(0, currentSize));
                addEdge(Integer.toString(edgeNames++), nodeName(0, 0), nodeName(currentSize, currentSize));
            }
        }
        super.end();
    }

    protected String nodeName(int x, int y)
    {
        return (new StringBuilder()).append(Integer.toString(x)).append("_").append(Integer.toString(y)).toString();
    }

    protected boolean cross;
    protected boolean tore;
    protected boolean generateXY;
    protected int currentSize;
    protected int edgeNames;
}
