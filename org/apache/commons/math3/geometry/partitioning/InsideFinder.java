// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsideFinder.java

package org.apache.commons.math3.geometry.partitioning;


// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            BSPTree, SubHyperplane, Side, Region, 
//            Hyperplane

class InsideFinder
{

    public InsideFinder(Region region)
    {
        this.region = region;
        plusFound = false;
        minusFound = false;
    }

    public void recurseSides(BSPTree node, SubHyperplane sub)
    {
        if(node.getCut() == null)
        {
            if(((Boolean)node.getAttribute()).booleanValue())
            {
                plusFound = true;
                minusFound = true;
            }
            return;
        }
        Hyperplane hyperplane = node.getCut().getHyperplane();
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side = new int[Side.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.PLUS.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.MINUS.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$geometry$partitioning$Side[Side.BOTH.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.geometry.partitioning.Side[sub.side(hyperplane).ordinal()])
        {
        case 1: // '\001'
            if(node.getCut().side(sub.getHyperplane()) == Side.PLUS)
            {
                if(!region.isEmpty(node.getMinus()))
                    plusFound = true;
            } else
            if(!region.isEmpty(node.getMinus()))
                minusFound = true;
            if(!plusFound || !minusFound)
                recurseSides(node.getPlus(), sub);
            break;

        case 2: // '\002'
            if(node.getCut().side(sub.getHyperplane()) == Side.PLUS)
            {
                if(!region.isEmpty(node.getPlus()))
                    plusFound = true;
            } else
            if(!region.isEmpty(node.getPlus()))
                minusFound = true;
            if(!plusFound || !minusFound)
                recurseSides(node.getMinus(), sub);
            break;

        case 3: // '\003'
            SubHyperplane.SplitSubHyperplane split = sub.split(hyperplane);
            recurseSides(node.getPlus(), split.getPlus());
            if(!plusFound || !minusFound)
                recurseSides(node.getMinus(), split.getMinus());
            break;

        default:
            if(node.getCut().getHyperplane().sameOrientationAs(sub.getHyperplane()))
            {
                if(node.getPlus().getCut() != null || ((Boolean)node.getPlus().getAttribute()).booleanValue())
                    plusFound = true;
                if(node.getMinus().getCut() != null || ((Boolean)node.getMinus().getAttribute()).booleanValue())
                    minusFound = true;
                break;
            }
            if(node.getPlus().getCut() != null || ((Boolean)node.getPlus().getAttribute()).booleanValue())
                minusFound = true;
            if(node.getMinus().getCut() != null || ((Boolean)node.getMinus().getAttribute()).booleanValue())
                plusFound = true;
            break;
        }
    }

    public boolean plusFound()
    {
        return plusFound;
    }

    public boolean minusFound()
    {
        return minusFound;
    }

    private final Region region;
    private boolean plusFound;
    private boolean minusFound;
}
