// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlgorithmComputationTrigger.java

package org.graphstream.algorithm;

import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public class AlgorithmComputationTrigger extends SinkAdapter
{
    public static final class Mode extends Enum
    {

        public static Mode[] values()
        {
            return (Mode[])$VALUES.clone();
        }

        public static Mode valueOf(String name)
        {
            return (Mode)Enum.valueOf(org/graphstream/algorithm/AlgorithmComputationTrigger$Mode, name);
        }

        public static final Mode BY_STEP;
        private static final Mode $VALUES[];

        static 
        {
            BY_STEP = new Mode("BY_STEP", 0);
            $VALUES = (new Mode[] {
                BY_STEP
            });
        }

        private Mode(String s, int i)
        {
            super(s, i);
        }
    }


    public AlgorithmComputationTrigger(Mode mode, Algorithm algo)
    {
        this.mode = mode;
        this.algo = algo;
    }

    public void setMode(Mode mode)
    {
        this.mode = mode;
    }

    public Mode getMode()
    {
        return mode;
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$AlgorithmComputationTrigger$Mode[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$AlgorithmComputationTrigger$Mode = new int[Mode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$AlgorithmComputationTrigger$Mode[Mode.BY_STEP.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.algorithm.AlgorithmComputationTrigger.Mode[mode.ordinal()])
        {
        case 1: // '\001'
            algo.compute();
            break;
        }
    }

    protected Mode mode;
    protected Algorithm algo;
}
