// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CentroidCluster.java

package org.apache.commons.math3.ml.clustering;


// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Cluster, Clusterable

public class CentroidCluster extends Cluster
{

    public CentroidCluster(Clusterable center)
    {
        this.center = center;
    }

    public Clusterable getCenter()
    {
        return center;
    }

    private static final long serialVersionUID = 0xd5526162aee33540L;
    private final Clusterable center;
}
