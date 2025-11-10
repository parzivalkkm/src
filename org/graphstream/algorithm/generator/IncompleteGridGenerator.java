// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncompleteGridGenerator.java

package org.graphstream.algorithm.generator;

import java.util.HashSet;
import java.util.Random;
import org.graphstream.graph.Graph;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class IncompleteGridGenerator extends BaseGenerator
{

    public IncompleteGridGenerator()
    {
        this(true, 0.5F, 5, 3);
    }

    public IncompleteGridGenerator(boolean cross, float holeProbability, int holeMaxSize, int holesPerStep)
    {
        currentWidth = 0;
        currentHeight = 0;
        this.holeProbability = 0.5F;
        this.holeMaxSize = 5;
        this.holesPerStep = 3;
        this.cross = true;
        unbreakable = new HashSet();
        setUseInternalGraph(true);
        this.cross = cross;
        this.holeProbability = holeProbability;
        this.holeMaxSize = holeMaxSize;
        this.holesPerStep = holesPerStep;
    }

    protected String getNodeId(int x, int y)
    {
        return String.format("%d_%d", new Object[] {
            Integer.valueOf(x), Integer.valueOf(y)
        });
    }

    protected String getEdgeId(String n1, String n2)
    {
        if(n1.compareTo(n2) < 0)
        {
            String tmp = n2;
            n2 = n1;
            n1 = tmp;
        }
        return String.format("%s-%s", new Object[] {
            n1, n2
        });
    }

    protected void connectNode(int x, int y)
    {
        String nodeId = getNodeId(x, y);
        if(x > 0)
        {
            String neigh = getNodeId(x - 1, y);
            if(internalGraph.getNode(neigh) != null)
                addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
            else
                unbreakable.add(nodeId);
        }
        if(x < currentWidth - 1)
        {
            String neigh = getNodeId(x + 1, y);
            if(internalGraph.getNode(neigh) != null)
                addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
            else
                unbreakable.add(nodeId);
        }
        if(y > 0)
        {
            String neigh = getNodeId(x, y - 1);
            if(internalGraph.getNode(neigh) != null)
                addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
            else
                unbreakable.add(nodeId);
        }
        if(y < currentHeight - 1)
        {
            String neigh = getNodeId(x, y + 1);
            if(internalGraph.getNode(neigh) != null)
                addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
            else
                unbreakable.add(nodeId);
        }
        if(x > 0)
        {
            if(y > 0)
            {
                String neigh = getNodeId(x - 1, y - 1);
                if(internalGraph.getNode(neigh) != null)
                {
                    if(cross)
                        addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
                } else
                {
                    unbreakable.add(nodeId);
                }
            }
            if(y < currentHeight - 1)
            {
                String neigh = getNodeId(x - 1, y + 1);
                if(internalGraph.getNode(neigh) != null)
                {
                    if(cross)
                        addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
                } else
                {
                    unbreakable.add(nodeId);
                }
            }
        }
        if(x < currentWidth - 1)
        {
            if(y > 0)
            {
                String neigh = getNodeId(x + 1, y - 1);
                if(internalGraph.getNode(neigh) != null)
                {
                    if(cross)
                        addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
                } else
                {
                    unbreakable.add(nodeId);
                }
            }
            if(y < currentHeight - 1)
            {
                String neigh = getNodeId(x + 1, y + 1);
                if(internalGraph.getNode(neigh) != null)
                {
                    if(cross)
                        addEdge(getEdgeId(nodeId, neigh), nodeId, neigh);
                } else
                {
                    unbreakable.add(nodeId);
                }
            }
        }
    }

    protected void disconnectNode(int x, int y)
    {
        String nodeId = getNodeId(x, y);
        if(x > 0)
        {
            String neigh = getNodeId(x - 1, y);
            if(internalGraph.getNode(neigh) != null)
                delEdge(getEdgeId(nodeId, neigh));
        }
        if(x < currentWidth - 1)
        {
            String neigh = getNodeId(x + 1, y);
            if(internalGraph.getNode(neigh) != null)
                delEdge(getEdgeId(nodeId, neigh));
        }
        if(y > 0)
        {
            String neigh = getNodeId(x, y - 1);
            if(internalGraph.getNode(neigh) != null)
                delEdge(getEdgeId(nodeId, neigh));
        }
        if(y < currentHeight - 1)
        {
            String neigh = getNodeId(x, y + 1);
            if(internalGraph.getNode(neigh) != null)
                delEdge(getEdgeId(nodeId, neigh));
        }
        if(cross)
        {
            if(x > 0)
            {
                if(y > 0)
                {
                    String neigh = getNodeId(x - 1, y - 1);
                    if(internalGraph.getNode(neigh) != null)
                        delEdge(getEdgeId(nodeId, neigh));
                }
                if(y < currentHeight - 1)
                {
                    String neigh = getNodeId(x - 1, y + 1);
                    if(internalGraph.getNode(neigh) != null)
                        delEdge(getEdgeId(nodeId, neigh));
                }
            }
            if(x < currentWidth - 1)
            {
                if(y > 0)
                {
                    String neigh = getNodeId(x + 1, y - 1);
                    if(internalGraph.getNode(neigh) != null)
                        delEdge(getEdgeId(nodeId, neigh));
                }
                if(y < currentHeight - 1)
                {
                    String neigh = getNodeId(x + 1, y + 1);
                    if(internalGraph.getNode(neigh) != null)
                        delEdge(getEdgeId(nodeId, neigh));
                }
            }
        }
    }

    public void begin()
    {
    }

    public boolean nextEvents()
    {
        for(int i = 0; i < currentWidth; i++)
        {
            addNode(getNodeId(i, currentHeight), i, currentHeight);
            connectNode(i, currentHeight);
        }

        for(int i = 0; i < currentHeight; i++)
        {
            addNode(getNodeId(currentWidth, i), currentWidth, i);
            connectNode(currentWidth, i);
        }

        addNode(getNodeId(currentWidth, currentHeight), currentWidth, currentHeight);
        connectNode(currentWidth, currentHeight);
        currentWidth++;
        currentHeight++;
label0:
        for(int k = 0; k < holesPerStep; k++)
        {
            if(random.nextFloat() >= holeProbability)
                continue;
            int t = 0;
            int x1;
            int y1;
            do
            {
                x1 = random.nextInt(currentWidth);
                y1 = random.nextInt(currentHeight);
                t++;
            } while((internalGraph.getNode(getNodeId(x1, y1)) == null || unbreakable.contains(getNodeId(x1, y1))) && t < internalGraph.getNodeCount());
            if(t >= internalGraph.getNodeCount())
                continue;
            int sizeX = random.nextInt(holeMaxSize);
            int sizeY = random.nextInt(holeMaxSize - sizeX);
            int i = 0;
            do
            {
                if(i >= sizeX)
                    continue label0;
                for(int j = 0; j < sizeY; j++)
                {
                    String id = getNodeId(x1 + i, y1 + j);
                    if(internalGraph.getNode(id) == null || unbreakable.contains(id))
                        continue;
                    disconnectNode(x1 + i, y1 + j);
                    delNode(getNodeId(x1 + i, y1 + j));
                    if(j == 0 && y1 > 0)
                        unbreakable.add(getNodeId(x1 + i, y1 - 1));
                    if(j == sizeY - 1 && y1 + sizeY < currentHeight)
                        unbreakable.add(getNodeId(x1 + i, y1 + sizeY));
                    if(i == 0 && x1 > 0)
                        unbreakable.add(getNodeId(x1 - 1, y1 + j));
                    if(i == sizeX - 1 && x1 + sizeX < currentWidth)
                        unbreakable.add(getNodeId(x1 + sizeX, y1 + j));
                    if(i == 0 && x1 > 0 && j == 0 && y1 > 0)
                        unbreakable.add(getNodeId(x1 - 1, y1 - 1));
                    if(i == sizeX - 1 && x1 + sizeX < currentWidth && j == sizeY - 1 && y1 + sizeY < currentHeight)
                        unbreakable.add(getNodeId(x1 + sizeX, y1 + sizeY));
                    if(i == 0 && x1 > 0 && j == sizeY - 1 && y1 + sizeY < currentHeight)
                        unbreakable.add(getNodeId(x1 - 1, y1 + sizeY));
                    if(i == sizeX - 1 && x1 + sizeX < currentWidth && j == 0 && y1 > 0)
                        unbreakable.add(getNodeId(x1 + sizeX, y1 - 1));
                }

                i++;
            } while(true);
        }

        return true;
    }

    public void end()
    {
        super.end();
    }

    protected int currentWidth;
    protected int currentHeight;
    protected float holeProbability;
    protected int holeMaxSize;
    protected int holesPerStep;
    protected boolean cross;
    protected HashSet unbreakable;
}
