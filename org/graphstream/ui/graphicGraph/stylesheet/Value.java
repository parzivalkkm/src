// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Value.java

package org.graphstream.ui.graphicGraph.stylesheet;


// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            StyleConstants

public class Value extends Number
{

    public Value(StyleConstants.Units units, double value)
    {
        this.value = value;
        this.units = units;
    }

    public Value(Value other)
    {
        value = other.value;
        units = other.units;
    }

    public float floatValue()
    {
        return (float)value;
    }

    public double doubleValue()
    {
        return value;
    }

    public int intValue()
    {
        return (int)Math.round(value);
    }

    public long longValue()
    {
        return Math.round(value);
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append(value);
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units = new int[StyleConstants.Units.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[StyleConstants.Units.GU.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[StyleConstants.Units.PX.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[StyleConstants.Units.PERCENTS.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[units.ordinal()])
        {
        case 1: // '\001'
            builder.append("gu");
            break;

        case 2: // '\002'
            builder.append("px");
            break;

        case 3: // '\003'
            builder.append("%");
            break;

        default:
            builder.append("wtf (what's the fuck?)");
            break;
        }
        return builder.toString();
    }

    public boolean equals(Value o)
    {
        if(o != this)
        {
            if(!(o instanceof Value))
                return false;
            Value other = o;
            if(other.units != units)
                return false;
            if(other.value != value)
                return false;
        }
        return true;
    }

    private static final long serialVersionUID = 1L;
    public double value;
    public StyleConstants.Units units;
}
