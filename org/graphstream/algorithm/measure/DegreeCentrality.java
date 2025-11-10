// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DegreeCentrality.java

package org.graphstream.algorithm.measure;

import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.measure:
//            AbstractCentrality

public class DegreeCentrality extends AbstractCentrality
{
    public static final class Mode extends Enum
    {

        public static Mode[] values()
        {
            return (Mode[])$VALUES.clone();
        }

        public static Mode valueOf(String name)
        {
            return (Mode)Enum.valueOf(org/graphstream/algorithm/measure/DegreeCentrality$Mode, name);
        }

        public static final Mode INOUT;
        public static final Mode IN;
        public static final Mode OUT;
        private static final Mode $VALUES[];

        static 
        {
            INOUT = new Mode("INOUT", 0);
            IN = new Mode("IN", 1);
            OUT = new Mode("OUT", 2);
            $VALUES = (new Mode[] {
                INOUT, IN, OUT
            });
        }

        private Mode(String s, int i)
        {
            super(s, i);
        }
    }


    public DegreeCentrality()
    {
        this("degree", AbstractCentrality.NormalizationMode.NONE);
    }

    public DegreeCentrality(String attribute, AbstractCentrality.NormalizationMode normalize)
    {
        this(attribute, normalize, Mode.INOUT);
    }

    public DegreeCentrality(String attribute, AbstractCentrality.NormalizationMode normalize, Mode mode)
    {
        super(attribute, normalize);
        this.mode = mode;
    }

    protected void computeCentrality()
    {
        int count = graph.getNodeCount();
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$measure$DegreeCentrality$Mode[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$measure$DegreeCentrality$Mode = new int[Mode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$DegreeCentrality$Mode[Mode.INOUT.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$DegreeCentrality$Mode[Mode.IN.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$DegreeCentrality$Mode[Mode.OUT.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.algorithm.measure.DegreeCentrality.Mode[mode.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
            for(int idx = 0; idx < count; idx++)
                data[idx] = graph.getNode(idx).getDegree();

            break;

        case 2: // '\002'
            for(int idx = 0; idx < count; idx++)
                data[idx] = graph.getNode(idx).getInDegree();

            break;

        case 3: // '\003'
            for(int idx = 0; idx < count; idx++)
                data[idx] = graph.getNode(idx).getOutDegree();

            break;
        }
    }

    public static final String DEFAULT_ATTRIBUTE_KEY = "degree";
    protected Mode mode;
}
