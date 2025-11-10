// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceSinkType.java

package soot.jimple.infoflow.methodSummary.data.summary;


public final class SourceSinkType extends Enum
{

    public static SourceSinkType[] values()
    {
        return (SourceSinkType[])$VALUES.clone();
    }

    public static SourceSinkType valueOf(String name)
    {
        return (SourceSinkType)Enum.valueOf(soot/jimple/infoflow/methodSummary/data/summary/SourceSinkType, name);
    }

    private SourceSinkType(String s, int i)
    {
        super(s, i);
    }

    public static final SourceSinkType Field;
    public static final SourceSinkType Parameter;
    public static final SourceSinkType Return;
    public static final SourceSinkType GapBaseObject;
    public static final SourceSinkType Custom;
    private static final SourceSinkType $VALUES[];

    static 
    {
        Field = new SourceSinkType("Field", 0);
        Parameter = new SourceSinkType("Parameter", 1);
        Return = new SourceSinkType("Return", 2);
        GapBaseObject = new SourceSinkType("GapBaseObject", 3);
        Custom = new SourceSinkType("Custom", 4);
        $VALUES = (new SourceSinkType[] {
            Field, Parameter, Return, GapBaseObject, Custom
        });
    }
}
