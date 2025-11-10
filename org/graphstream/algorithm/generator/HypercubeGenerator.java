// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HypercubeGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class HypercubeGenerator extends BaseGenerator
{

    public HypercubeGenerator()
    {
    }

    public void begin()
    {
        dim = edgeId = 0;
        addNode("0");
    }

    public boolean nextEvents()
    {
        int oldN = 1 << dim++;
        int newN = oldN << 1;
        for(int j = oldN; j < newN; j++)
        {
            addNode((new StringBuilder()).append("").append(j).toString());
            for(int d = 0; d < dim; d++)
            {
                int mask = 1 << d;
                if((j & mask) != 0)
                {
                    int i = j & ~mask;
                    addEdge((new StringBuilder()).append("").append(edgeId++).toString(), (new StringBuilder()).append(i).append("").toString(), (new StringBuilder()).append(j).append("").toString());
                }
            }

        }

        return true;
    }

    protected int dim;
    protected int edgeId;
}
