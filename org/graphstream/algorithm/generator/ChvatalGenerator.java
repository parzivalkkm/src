// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChvatalGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class ChvatalGenerator extends BaseGenerator
{

    public ChvatalGenerator()
    {
    }

    public void begin()
    {
        for(int i = 0; i < 12; i++)
        {
            String id = String.format("%02d", new Object[] {
                Integer.valueOf(i + 1)
            });
            addNode(id);
            sendNodeAttributeAdded(sourceId, id, "x", Double.valueOf(coordinates[i][0]));
            sendNodeAttributeAdded(sourceId, id, "y", Double.valueOf(coordinates[i][1]));
        }

        for(int i = 0; i < 12; i++)
        {
            for(int j = i; j < 12; j++)
                if(adjacencyMatrix[i][j])
                    addEdge(String.format("%02d_%02d", new Object[] {
                        Integer.valueOf(i + 1), Integer.valueOf(j + 1)
                    }), String.format("%02d", new Object[] {
                        Integer.valueOf(i + 1)
                    }), String.format("%02d", new Object[] {
                        Integer.valueOf(j + 1)
                    }));

        }

    }

    public boolean nextEvents()
    {
        return false;
    }

    private static final boolean adjacencyMatrix[][] = {
        {
            false, true, false, true, true, true, false, false, false, false, 
            false, false
        }, {
            false, false, true, false, false, false, true, true, false, false, 
            false, false
        }, {
            false, false, false, true, false, false, false, false, true, true, 
            false, false
        }, {
            false, false, false, false, false, false, false, false, false, false, 
            true, true
        }, {
            false, false, false, false, false, false, false, false, true, true, 
            false, true
        }, {
            false, false, false, false, false, false, true, false, true, true, 
            false, false
        }, {
            false, false, false, false, false, false, false, false, false, false, 
            true, true
        }, {
            false, false, false, false, false, false, false, false, true, false, 
            true, true
        }, {
            false, false, false, false, false, false, false, false, false, false, 
            false, false
        }, {
            false, false, false, false, false, false, false, false, false, false, 
            true, false
        }, {
            false, false, false, false, false, false, false, false, false, false, 
            false, false
        }, {
            false, false, false, false, false, false, false, false, false, false, 
            false, false
        }
    };
    private static final double coordinates[][] = {
        {
            0.0D, 0.0D
        }, {
            5D, 0.0D
        }, {
            5D, 5D
        }, {
            0.0D, 5D
        }, {
            1.0D, 2D
        }, {
            2D, 1.0D
        }, {
            3D, 1.0D
        }, {
            4D, 2D
        }, {
            4D, 3D
        }, {
            3D, 4D
        }, {
            2D, 4D
        }, {
            1.0D, 3D
        }
    };

}
