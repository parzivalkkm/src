// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundaryAttribute.java

package org.apache.commons.math3.geometry.partitioning;


// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            SubHyperplane, NodesSet

public class BoundaryAttribute
{

    /**
     * @deprecated Method BoundaryAttribute is deprecated
     */

    public BoundaryAttribute(SubHyperplane plusOutside, SubHyperplane plusInside)
    {
        this(plusOutside, plusInside, null);
    }

    BoundaryAttribute(SubHyperplane plusOutside, SubHyperplane plusInside, NodesSet splitters)
    {
        this.plusOutside = plusOutside;
        this.plusInside = plusInside;
        this.splitters = splitters;
    }

    public SubHyperplane getPlusOutside()
    {
        return plusOutside;
    }

    public SubHyperplane getPlusInside()
    {
        return plusInside;
    }

    public NodesSet getSplitters()
    {
        return splitters;
    }

    private final SubHyperplane plusOutside;
    private final SubHyperplane plusInside;
    private final NodesSet splitters;
}
