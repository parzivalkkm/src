// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EigenvectorCentrality.java

package org.graphstream.algorithm.measure;

import java.util.Arrays;
import org.graphstream.graph.*;

// Referenced classes of package org.graphstream.algorithm.measure:
//            AbstractCentrality

public class EigenvectorCentrality extends AbstractCentrality
{

    public EigenvectorCentrality()
    {
        this("DEFAULT_ATTRIBUTE_KEY", AbstractCentrality.NormalizationMode.NONE);
    }

    public EigenvectorCentrality(String attribute, AbstractCentrality.NormalizationMode normalize)
    {
        this(attribute, normalize, 100, "weight");
    }

    public EigenvectorCentrality(String attribute, AbstractCentrality.NormalizationMode normalize, int maxIter, String weightAttribute)
    {
        super(attribute, normalize);
        this.maxIter = maxIter;
        this.weightAttribute = weightAttribute;
    }

    protected void computeCentrality()
    {
        int n = graph.getNodeCount();
        double x1[] = new double[n];
        double x2[] = new double[n];
        int iter = maxIter;
        Arrays.fill(x2, 1.0D / (double)n);
        while(iter-- > 0) 
        {
            double t[] = x1;
            x1 = x2;
            x2 = t;
            Arrays.fill(x2, 0.0D);
            double s = 0.0D;
            int idx;
            for(idx = 0; idx < n; idx++)
            {
                Node node = graph.getNode(idx);
                for(int i = 0; i < node.getDegree(); i++)
                {
                    Edge edge = node.getEdge(i);
                    double f = 1.0D;
                    if(edge.hasNumber(weightAttribute))
                        f = edge.getNumber(weightAttribute);
                    x2[idx] += x1[edge.getOpposite(node).getIndex()] * f;
                }

                s += x2[idx] * x2[idx];
            }

            s = s != 0.0D ? 1.0D / Math.sqrt(s) : 1.0D;
            idx = 0;
            while(idx < n) 
            {
                x2[idx] *= s;
                idx++;
            }
        }
        data = x2;
    }

    public static final String DEFAULT_ATTRIBUTE_KEY = "eigenvector";
    public static final int DEFAULT_MAX_ITER = 100;
    protected int maxIter;
    protected String weightAttribute;
}
