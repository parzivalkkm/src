// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariationOfInformation.java

package org.graphstream.algorithm.measure;

import java.util.HashMap;
import org.graphstream.graph.Graph;

// Referenced classes of package org.graphstream.algorithm.measure:
//            NormalizedMutualInformation

public class VariationOfInformation extends NormalizedMutualInformation
{

    public VariationOfInformation(String marker)
    {
        super(marker);
    }

    public VariationOfInformation(String marker, String referenceMarker)
    {
        super(marker, referenceMarker);
    }

    public void compute()
    {
        int N[][] = confusionMatrix();
        int N_A[] = new int[referenceCommunities.size()];
        int N_B[] = new int[communities.size()];
        for(int i = 0; i < N_A.length; i++)
        {
            int ttl = 0;
            for(int j = 0; j < N_B.length; j++)
                ttl += N[i][j];

            N_A[i] = ttl;
        }

        for(int j = 0; j < N_B.length; j++)
        {
            int ttl = 0;
            for(int i = 0; i < N_A.length; i++)
                ttl += N[i][j];

            N_A[j] = ttl;
        }

        float n = graph.getNodeCount();
        float voi = 0.0F;
        for(int i = 0; i < N_A.length; i++)
        {
            for(int j = 0; j < N_B.length; j++)
                voi = (float)((double)voi + (double)N[i][j] * (Math.log((float)N[i][j] / (float)N_B[j]) + Math.log((float)N[i][j] / (float)N_A[i])));

        }

        M = (-1F / n) * voi;
    }
}
