// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Characterization.java

package org.apache.commons.math3.geometry.partitioning;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.MathInternalError;

// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            NodesSet, BSPTree, SubHyperplane, Side

class Characterization
{

    public Characterization(BSPTree node, SubHyperplane sub)
    {
        outsideTouching = null;
        insideTouching = null;
        characterize(node, sub, new ArrayList());
    }

    private void characterize(BSPTree node, SubHyperplane sub, List splitters)
    {
        if(node.getCut() == null)
        {
            boolean inside = ((Boolean)node.getAttribute()).booleanValue();
            if(inside)
                addInsideTouching(sub, splitters);
            else
                addOutsideTouching(sub, splitters);
        } else
        {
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
                characterize(node.getPlus(), sub, splitters);
                break;

            case 2: // '\002'
                characterize(node.getMinus(), sub, splitters);
                break;

            case 3: // '\003'
                SubHyperplane.SplitSubHyperplane split = sub.split(hyperplane);
                splitters.add(node);
                characterize(node.getPlus(), split.getPlus(), splitters);
                characterize(node.getMinus(), split.getMinus(), splitters);
                splitters.remove(splitters.size() - 1);
                break;

            default:
                throw new MathInternalError();
            }
        }
    }

    private void addOutsideTouching(SubHyperplane sub, List splitters)
    {
        if(outsideTouching == null)
            outsideTouching = sub;
        else
            outsideTouching = outsideTouching.reunite(sub);
        outsideSplitters.addAll(splitters);
    }

    private void addInsideTouching(SubHyperplane sub, List splitters)
    {
        if(insideTouching == null)
            insideTouching = sub;
        else
            insideTouching = insideTouching.reunite(sub);
        insideSplitters.addAll(splitters);
    }

    public boolean touchOutside()
    {
        return outsideTouching != null && !outsideTouching.isEmpty();
    }

    public SubHyperplane outsideTouching()
    {
        return outsideTouching;
    }

    public NodesSet getOutsideSplitters()
    {
        return outsideSplitters;
    }

    public boolean touchInside()
    {
        return insideTouching != null && !insideTouching.isEmpty();
    }

    public SubHyperplane insideTouching()
    {
        return insideTouching;
    }

    public NodesSet getInsideSplitters()
    {
        return insideSplitters;
    }

    private SubHyperplane outsideTouching;
    private SubHyperplane insideTouching;
    private final NodesSet outsideSplitters = new NodesSet();
    private final NodesSet insideSplitters = new NodesSet();
}
