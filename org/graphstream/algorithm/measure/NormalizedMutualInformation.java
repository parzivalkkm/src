// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalizedMutualInformation.java

package org.graphstream.algorithm.measure;

import java.util.*;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.measure:
//            CommunityRelativeMeasure

public class NormalizedMutualInformation extends CommunityRelativeMeasure
{

    public NormalizedMutualInformation(String marker)
    {
        super(marker);
    }

    public NormalizedMutualInformation(String marker, String referenceMarker)
    {
        super(marker, referenceMarker);
    }

    public void compute()
    {
        if(graphChanged)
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

                N_B[j] = ttl;
            }

            float n = graph.getNodeCount();
            float num = 0.0F;
            for(int i = 0; i < N_A.length; i++)
            {
                for(int j = 0; j < N_B.length; j++)
                    if(N[i][j] > 0)
                        num = (float)((double)num + -2D * (double)N[i][j] * Math.log(((float)N[i][j] * n) / (float)(N_A[i] * N_B[j])));

            }

            float denom = 0.0F;
            for(int i = 0; i < N_A.length; i++)
                denom = (float)((double)denom + (double)N_A[i] * Math.log((float)N_A[i] / n));

            for(int j = 0; j < N_B.length; j++)
                denom = (float)((double)denom + (double)N_B[j] * Math.log((float)N_B[j] / n));

            M = num / denom;
            graphChanged = false;
        }
    }

    protected int[][] confusionMatrix()
    {
        int c_A = referenceCommunities.size();
        int c_B = communities.size();
        int N[][] = new int[c_A][];
        Object keys_A[] = new Object[c_A];
        Object keys_B[] = new Object[c_B];
        int k_A = 0;
        for(Iterator i$ = referenceCommunities.keySet().iterator(); i$.hasNext();)
        {
            Object key = i$.next();
            keys_A[k_A++] = key;
        }

        int k_B = 0;
        for(Iterator i$ = communities.keySet().iterator(); i$.hasNext();)
        {
            Object key = i$.next();
            keys_B[k_B++] = key;
        }

        for(int i = 0; i < c_A; i++)
        {
            N[i] = new int[c_B];
            for(int j = 0; j < c_B; j++)
            {
                int commonNodes = 0;
                Iterator i$ = ((HashSet)communities.get(keys_B[j])).iterator();
                do
                {
                    if(!i$.hasNext())
                        break;
                    Node n = (Node)i$.next();
                    if(((HashSet)referenceCommunities.get(keys_A[i])).contains(n))
                        commonNodes++;
                } while(true);
                N[i][j] = commonNodes;
            }

        }

        return N;
    }
}
