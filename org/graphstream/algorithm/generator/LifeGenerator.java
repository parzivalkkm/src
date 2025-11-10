// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LifeGenerator.java

package org.graphstream.algorithm.generator;

import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Arrays;
import javax.imageio.ImageIO;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class LifeGenerator extends BaseGenerator
{

    public LifeGenerator(int width, int height, boolean data[])
    {
        this.width = width;
        this.height = height;
        cells = Arrays.copyOf(data, data.length);
        swap = new boolean[width * height];
    }

    public LifeGenerator(String path)
        throws IOException
    {
        File in = new File(path);
        BufferedImage data = ImageIO.read(in);
        loadData(data);
        pushCoords = true;
        tore = true;
    }

    public LifeGenerator(InputStream in)
        throws IOException
    {
        BufferedImage data = ImageIO.read(in);
        loadData(data);
        pushCoords = true;
        tore = true;
    }

    public LifeGenerator(BufferedImage cellsData)
    {
        loadData(cellsData);
        pushCoords = true;
        tore = true;
    }

    protected void loadData(BufferedImage data)
    {
        width = data.getWidth();
        height = data.getHeight();
        cells = new boolean[width * height];
        swap = new boolean[width * height];
        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
            {
                int rgb = data.getRGB(x, y);
                cells[x * height + y] = (rgb & 0xff0000) != 0;
            }

        }

    }

    protected void computeNextState()
    {
        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
            {
                int c = 0;
                int idx = x * height + y;
                boolean alive = cells[idx];
                for(int i = 0; i < NEIGHT.length; i += 2)
                {
                    if(!tore && (x + NEIGHT[i] < 0 || x + NEIGHT[i] >= width || y + NEIGHT[i + 1] < 0 || y + NEIGHT[i + 1] >= height))
                        continue;
                    int nx = (x + NEIGHT[i] + width) % width;
                    int ny = (y + NEIGHT[i + 1] + height) % height;
                    if(cells[nx * height + ny])
                        c++;
                }

                swap[idx] = false;
                if(!alive && c == 3)
                {
                    swap[idx] = true;
                    continue;
                }
                if(alive && c < 2)
                {
                    swap[idx] = false;
                    continue;
                }
                if(alive && c < 4)
                {
                    swap[idx] = true;
                    continue;
                }
                if(alive && c > 3)
                    swap[idx] = false;
            }

        }

    }

    protected void addNode(int x, int y)
    {
        String id = nodeId(x, y);
        addNode(id);
        if(pushCoords)
            sendNodeAttributeAdded(sourceId, id, "xyz", new float[] {
                (float)x, (float)y, 0.0F
            });
    }

    protected void delNode(int x, int y)
    {
        delNode(nodeId(x, y));
    }

    protected void addEdge(int x1, int y1, int x2, int y2)
    {
        addEdge(edgeId(x1, y1, x2, y2), nodeId(x1, y1), nodeId(x2, y2));
    }

    protected void delEdge(int x1, int y1, int x2, int y2)
    {
        delEdge(edgeId(x1, y1, x2, y2));
    }

    protected String nodeId(int x, int y)
    {
        return String.format("%d_%d", new Object[] {
            Integer.valueOf(x), Integer.valueOf(y)
        });
    }

    protected String edgeId(int x1, int y1, int x2, int y2)
    {
        return String.format("%d_%d__%d_%d", new Object[] {
            Integer.valueOf(x1), Integer.valueOf(y1), Integer.valueOf(x2), Integer.valueOf(y2)
        });
    }

    public void begin()
    {
        step = 0.0D;
        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
                if(cells[x * height + y])
                    addNode(x, y);

        }

        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
            {
                boolean alive = cells[x * height + y];
                for(int i = 0; i < LINK_WITH.length; i += 2)
                {
                    if(!tore && (x + LINK_WITH[i] < 0 || x + LINK_WITH[i] >= width || y + LINK_WITH[i + 1] < 0 || y + LINK_WITH[i + 1] >= height))
                        continue;
                    int nx = (x + LINK_WITH[i] + width) % width;
                    int ny = (y + LINK_WITH[i + 1] + height) % height;
                    boolean nalive = cells[nx * height + ny];
                    if(alive && nalive)
                        addEdge(x, y, nx, ny);
                }

            }

        }

    }

    public boolean nextEvents()
    {
        computeNextState();
        sendStepBegins(sourceId, step++);
        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
            {
                int idx = x * height + y;
                if(!cells[idx] && swap[idx])
                    addNode(x, y);
            }

        }

        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
            {
                boolean alive = swap[x * height + y];
                boolean alived = cells[x * height + y];
                for(int i = 0; i < LINK_WITH.length; i += 2)
                {
                    if(!tore && (x + LINK_WITH[i] < 0 || x + LINK_WITH[i] >= width || y + LINK_WITH[i + 1] < 0 || y + LINK_WITH[i + 1] >= height))
                        continue;
                    int nx = (x + LINK_WITH[i] + width) % width;
                    int ny = (y + LINK_WITH[i + 1] + height) % height;
                    boolean nalive = swap[nx * height + ny];
                    boolean nalived = cells[nx * height + ny];
                    if(alived && nalived && (alive && !nalive || !alive && nalive))
                    {
                        delEdge(x, y, nx, ny);
                        continue;
                    }
                    if((!alived && nalived || alived && !nalived || !alived && !nalived) && alive && nalive)
                        addEdge(x, y, nx, ny);
                }

            }

        }

        for(int x = 0; x < width; x++)
        {
            for(int y = 0; y < height; y++)
            {
                int idx = x * height + y;
                if(cells[idx] && !swap[idx])
                    delNode(x, y);
            }

        }

        boolean tmp[] = cells;
        cells = swap;
        swap = tmp;
        return true;
    }

    public void setTore(boolean on)
    {
        tore = on;
    }

    public boolean isTore()
    {
        return tore;
    }

    public void setPushCoords(boolean on)
    {
        pushCoords = on;
    }

    public boolean isCoordsPushed()
    {
        return pushCoords;
    }

    public int getWidth()
    {
        return width;
    }

    public int getHeight()
    {
        return height;
    }

    private static final int NEIGHT[] = {
        -1, -1, 0, -1, 1, -1, -1, 0, 1, 0, 
        -1, 1, 0, 1, 1, 1
    };
    private static final int LINK_WITH[] = {
        -1, -1, 0, -1, 1, -1, -1, 0
    };
    int width;
    int height;
    boolean cells[];
    boolean swap[];
    boolean tore;
    boolean pushCoords;
    double step;

}
