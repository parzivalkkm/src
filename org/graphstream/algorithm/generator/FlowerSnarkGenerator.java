// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowerSnarkGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class FlowerSnarkGenerator extends BaseGenerator
{
    protected static final class N extends Enum
    {

        public static N[] values()
        {
            return (N[])$VALUES.clone();
        }

        public static N valueOf(String name)
        {
            return (N)Enum.valueOf(org/graphstream/algorithm/generator/FlowerSnarkGenerator$N, name);
        }

        public static final N A;
        public static final N B;
        public static final N C;
        public static final N D;
        private static final N $VALUES[];

        static 
        {
            A = new N("A", 0);
            B = new N("B", 1);
            C = new N("C", 2);
            D = new N("D", 3);
            $VALUES = (new N[] {
                A, B, C, D
            });
        }

        private N(String s, int i)
        {
            super(s, i);
        }
    }


    public FlowerSnarkGenerator()
    {
        nextStarNumber = 1;
    }

    public void begin()
    {
        addStar();
        addStar();
        addStar();
        addEdge(N.B, 1, N.B, 2);
        addEdge(N.B, 2, N.B, 3);
        addEdge(N.B, 3, N.B, 1);
        addEdge(N.C, 1, N.C, 2);
        addEdge(N.C, 2, N.C, 3);
        addEdge(N.C, 3, N.D, 1);
        addEdge(N.D, 1, N.D, 2);
        addEdge(N.D, 2, N.D, 3);
        addEdge(N.D, 3, N.C, 1);
        flushCoords();
    }

    public boolean nextEvents()
    {
        delEdge(N.B, nextStarNumber - 1, N.B, 1);
        delEdge(N.C, nextStarNumber - 1, N.D, 1);
        delEdge(N.D, nextStarNumber - 1, N.C, 1);
        addStar();
        addEdge(N.B, nextStarNumber - 2, N.B, nextStarNumber - 1);
        addEdge(N.B, nextStarNumber - 1, N.B, 1);
        addEdge(N.C, nextStarNumber - 2, N.C, nextStarNumber - 1);
        addEdge(N.C, nextStarNumber - 1, N.D, 1);
        addEdge(N.D, nextStarNumber - 2, N.D, nextStarNumber - 1);
        addEdge(N.D, nextStarNumber - 1, N.C, 1);
        flushCoords();
        return true;
    }

    private void addStar()
    {
        int i = nextStarNumber++;
        addNode(N.A, i);
        addNode(N.B, i);
        addNode(N.C, i);
        addNode(N.D, i);
        addEdge(N.A, i, N.B, i);
        addEdge(N.A, i, N.C, i);
        addEdge(N.A, i, N.D, i);
    }

    private void addNode(N n, int i)
    {
        addNode(getNodeId(n, i));
    }

    protected String getNodeId(N n, int i)
    {
        return String.format("%s%04d", new Object[] {
            n, Integer.valueOf(i)
        });
    }

    private void addEdge(N n1, int i1, N n2, int i2)
    {
        addEdge(getEdgeId(n1, i1, n2, i2), getNodeId(n1, i1), getNodeId(n2, i2));
    }

    private void delEdge(N n1, int i1, N n2, int i2)
    {
        delEdge(getEdgeId(n1, i1, n2, i2));
    }

    protected String getEdgeId(N n1, int i1, N n2, int i2)
    {
        return String.format("%s%s", new Object[] {
            getNodeId(n1, i1), getNodeId(n2, i2)
        });
    }

    protected void flushCoords()
    {
        double d = 6.2831853071795862D / (double)(nextStarNumber - 1);
        for(int i = 1; i < nextStarNumber; i++)
        {
            sendNodeAttributeChanged(sourceId, getNodeId(N.B, i), "x", null, Double.valueOf(Math.cos((double)(i - 1) * d)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.B, i), "y", null, Double.valueOf(Math.sin((double)(i - 1) * d)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.A, i), "x", null, Double.valueOf(2D * Math.cos((double)(i - 1) * d)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.A, i), "y", null, Double.valueOf(2D * Math.sin((double)(i - 1) * d)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.C, i), "x", null, Double.valueOf(3D * Math.cos((double)(i - 1) * d - d / 4D)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.C, i), "y", null, Double.valueOf(3D * Math.sin((double)(i - 1) * d - d / 4D)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.D, i), "x", null, Double.valueOf(3D * Math.cos((double)(i - 1) * d + d / 4D)));
            sendNodeAttributeChanged(sourceId, getNodeId(N.D, i), "y", null, Double.valueOf(3D * Math.sin((double)(i - 1) * d + d / 4D)));
        }

    }

    private int nextStarNumber;
}
