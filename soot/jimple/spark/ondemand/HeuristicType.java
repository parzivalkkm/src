// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeuristicType.java

package soot.jimple.spark.ondemand;

import soot.jimple.spark.internal.TypeManager;

// Referenced classes of package soot.jimple.spark.ondemand:
//            ManualFieldCheckHeuristic, InnerTypesIncrementalHeuristic, EverythingHeuristic, ManualAndInnerHeuristic, 
//            NothingHeuristic, FieldCheckHeuristic

public final class HeuristicType extends Enum
{

    public static HeuristicType[] values()
    {
        return (HeuristicType[])$VALUES.clone();
    }

    public static HeuristicType valueOf(String name)
    {
        return (HeuristicType)Enum.valueOf(soot/jimple/spark/ondemand/HeuristicType, name);
    }

    private HeuristicType(String s, int i)
    {
        super(s, i);
    }

    public static FieldCheckHeuristic getHeuristic(HeuristicType type, TypeManager tm, int maxPasses)
    {
        FieldCheckHeuristic ret = null;
        static class _cls1
        {

            static final int $SwitchMap$soot$jimple$spark$ondemand$HeuristicType[];

            static 
            {
                $SwitchMap$soot$jimple$spark$ondemand$HeuristicType = new int[HeuristicType.values().length];
                try
                {
                    $SwitchMap$soot$jimple$spark$ondemand$HeuristicType[HeuristicType.MANUAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$spark$ondemand$HeuristicType[HeuristicType.INCR.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$spark$ondemand$HeuristicType[HeuristicType.EVERY.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$jimple$spark$ondemand$HeuristicType[HeuristicType.MANUALINCR.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$spark$ondemand$HeuristicType[HeuristicType.NOTHING.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        switch(_cls1..SwitchMap.soot.jimple.spark.ondemand.HeuristicType[type.ordinal()])
        {
        case 1: // '\001'
            ret = new ManualFieldCheckHeuristic();
            break;

        case 2: // '\002'
            ret = new InnerTypesIncrementalHeuristic(tm, maxPasses);
            break;

        case 3: // '\003'
            ret = new EverythingHeuristic();
            break;

        case 4: // '\004'
            ret = new ManualAndInnerHeuristic(tm, maxPasses);
            break;

        case 5: // '\005'
            ret = new NothingHeuristic();
            break;
        }
        return ret;
    }

    public static final HeuristicType MANUAL;
    public static final HeuristicType INCR;
    public static final HeuristicType EVERY;
    public static final HeuristicType MANUALINCR;
    public static final HeuristicType NOTHING;
    private static final HeuristicType $VALUES[];

    static 
    {
        MANUAL = new HeuristicType("MANUAL", 0);
        INCR = new HeuristicType("INCR", 1);
        EVERY = new HeuristicType("EVERY", 2);
        MANUALINCR = new HeuristicType("MANUALINCR", 3);
        NOTHING = new HeuristicType("NOTHING", 4);
        $VALUES = (new HeuristicType[] {
            MANUAL, INCR, EVERY, MANUALINCR, NOTHING
        });
    }
}
