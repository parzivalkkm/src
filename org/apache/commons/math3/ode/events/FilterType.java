// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterType.java

package org.apache.commons.math3.ode.events;

import org.apache.commons.math3.exception.MathInternalError;

// Referenced classes of package org.apache.commons.math3.ode.events:
//            Transformer

public abstract class FilterType extends Enum
{

    public static FilterType[] values()
    {
        return (FilterType[])$VALUES.clone();
    }

    public static FilterType valueOf(String name)
    {
        return (FilterType)Enum.valueOf(org/apache/commons/math3/ode/events/FilterType, name);
    }

    private FilterType(String s, int i)
    {
        super(s, i);
    }

    protected abstract boolean getTriggeredIncreasing();

    protected abstract Transformer selectTransformer(Transformer transformer, double d, boolean flag);


    public static final FilterType TRIGGER_ONLY_DECREASING_EVENTS;
    public static final FilterType TRIGGER_ONLY_INCREASING_EVENTS;
    private static final FilterType $VALUES[];

    static 
    {
        TRIGGER_ONLY_DECREASING_EVENTS = new FilterType("TRIGGER_ONLY_DECREASING_EVENTS", 0) {

            protected boolean getTriggeredIncreasing()
            {
                return false;
            }

            protected Transformer selectTransformer(Transformer previous, double g, boolean forward)
            {
                static class _cls3
                {

                    static final int $SwitchMap$org$apache$commons$math3$ode$events$Transformer[];

                    static 
                    {
                        $SwitchMap$org$apache$commons$math3$ode$events$Transformer = new int[Transformer.values().length];
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ode$events$Transformer[Transformer.UNINITIALIZED.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ode$events$Transformer[Transformer.PLUS.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ode$events$Transformer[Transformer.MINUS.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ode$events$Transformer[Transformer.MIN.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ode$events$Transformer[Transformer.MAX.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError ex) { }
                    }
                }

                if(forward)
                {
                    switch(_cls3..SwitchMap.org.apache.commons.math3.ode.events.Transformer[previous.ordinal()])
                    {
                    case 1: // '\001'
                        if(g > 0.0D)
                            return Transformer.MAX;
                        if(g < 0.0D)
                            return Transformer.PLUS;
                        else
                            return Transformer.UNINITIALIZED;

                    case 2: // '\002'
                        if(g >= 0.0D)
                            return Transformer.MIN;
                        else
                            return previous;

                    case 3: // '\003'
                        if(g >= 0.0D)
                            return Transformer.MAX;
                        else
                            return previous;

                    case 4: // '\004'
                        if(g <= 0.0D)
                            return Transformer.MINUS;
                        else
                            return previous;

                    case 5: // '\005'
                        if(g <= 0.0D)
                            return Transformer.PLUS;
                        else
                            return previous;
                    }
                    throw new MathInternalError();
                }
                switch(_cls3..SwitchMap.org.apache.commons.math3.ode.events.Transformer[previous.ordinal()])
                {
                case 1: // '\001'
                    if(g > 0.0D)
                        return Transformer.MINUS;
                    if(g < 0.0D)
                        return Transformer.MIN;
                    else
                        return Transformer.UNINITIALIZED;

                case 2: // '\002'
                    if(g <= 0.0D)
                        return Transformer.MAX;
                    else
                        return previous;

                case 3: // '\003'
                    if(g <= 0.0D)
                        return Transformer.MIN;
                    else
                        return previous;

                case 4: // '\004'
                    if(g >= 0.0D)
                        return Transformer.PLUS;
                    else
                        return previous;

                case 5: // '\005'
                    if(g >= 0.0D)
                        return Transformer.MINUS;
                    else
                        return previous;
                }
                throw new MathInternalError();
            }

        }
;
        TRIGGER_ONLY_INCREASING_EVENTS = new FilterType("TRIGGER_ONLY_INCREASING_EVENTS", 1) {

            protected boolean getTriggeredIncreasing()
            {
                return true;
            }

            protected Transformer selectTransformer(Transformer previous, double g, boolean forward)
            {
                if(forward)
                {
                    switch(_cls3..SwitchMap.org.apache.commons.math3.ode.events.Transformer[previous.ordinal()])
                    {
                    case 1: // '\001'
                        if(g > 0.0D)
                            return Transformer.PLUS;
                        if(g < 0.0D)
                            return Transformer.MIN;
                        else
                            return Transformer.UNINITIALIZED;

                    case 2: // '\002'
                        if(g <= 0.0D)
                            return Transformer.MAX;
                        else
                            return previous;

                    case 3: // '\003'
                        if(g <= 0.0D)
                            return Transformer.MIN;
                        else
                            return previous;

                    case 4: // '\004'
                        if(g >= 0.0D)
                            return Transformer.PLUS;
                        else
                            return previous;

                    case 5: // '\005'
                        if(g >= 0.0D)
                            return Transformer.MINUS;
                        else
                            return previous;
                    }
                    throw new MathInternalError();
                }
                switch(_cls3..SwitchMap.org.apache.commons.math3.ode.events.Transformer[previous.ordinal()])
                {
                case 1: // '\001'
                    if(g > 0.0D)
                        return Transformer.MAX;
                    if(g < 0.0D)
                        return Transformer.MINUS;
                    else
                        return Transformer.UNINITIALIZED;

                case 2: // '\002'
                    if(g >= 0.0D)
                        return Transformer.MIN;
                    else
                        return previous;

                case 3: // '\003'
                    if(g >= 0.0D)
                        return Transformer.MAX;
                    else
                        return previous;

                case 4: // '\004'
                    if(g <= 0.0D)
                        return Transformer.MINUS;
                    else
                        return previous;

                case 5: // '\005'
                    if(g <= 0.0D)
                        return Transformer.PLUS;
                    else
                        return previous;
                }
                throw new MathInternalError();
            }

        }
;
        $VALUES = (new FilterType[] {
            TRIGGER_ONLY_DECREASING_EVENTS, TRIGGER_ONLY_INCREASING_EVENTS
        });
    }
}
