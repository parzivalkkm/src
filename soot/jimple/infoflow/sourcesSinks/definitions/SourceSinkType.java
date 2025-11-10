// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceSinkType.java

package soot.jimple.infoflow.sourcesSinks.definitions;


public final class SourceSinkType extends Enum
{

    public static SourceSinkType[] values()
    {
        return (SourceSinkType[])$VALUES.clone();
    }

    public static SourceSinkType valueOf(String name)
    {
        return (SourceSinkType)Enum.valueOf(soot/jimple/infoflow/sourcesSinks/definitions/SourceSinkType, name);
    }

    private SourceSinkType(String s, int i)
    {
        super(s, i);
    }

    public static SourceSinkType fromFlags(boolean isSink, boolean isSource)
    {
        if(isSink && isSource)
            return Both;
        if(!isSink && !isSource)
            return Neither;
        if(isSource)
            return Source;
        if(isSink)
            return Sink;
        else
            return Undefined;
    }

    public boolean isSource()
    {
        return this == Source || this == Both;
    }

    public boolean isSink()
    {
        return this == Sink || this == Both;
    }

    public SourceSinkType removeType(SourceSinkType toRemove)
    {
        static class _cls1
        {

            static final int $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType = new int[SourceSinkType.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType[SourceSinkType.Neither.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType[SourceSinkType.Undefined.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType[SourceSinkType.Source.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType[SourceSinkType.Sink.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$SourceSinkType[SourceSinkType.Both.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        switch(_cls1..SwitchMap.soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType[ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            return this;

        case 3: // '\003'
            return toRemove != Source && toRemove != Both ? this : Neither;

        case 4: // '\004'
            return toRemove != Sink && toRemove != Both ? this : Neither;

        case 5: // '\005'
            switch(_cls1..SwitchMap.soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType[toRemove.ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
                return this;

            case 3: // '\003'
                return Sink;

            case 4: // '\004'
                return Source;

            case 5: // '\005'
                return Neither;
            }
            break;
        }
        return this;
    }

    public SourceSinkType addType(SourceSinkType toAdd)
    {
        switch(_cls1..SwitchMap.soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType[ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            return toAdd;

        case 3: // '\003'
            return toAdd != Sink && toAdd != Both ? this : Both;

        case 4: // '\004'
            return toAdd != Source && toAdd != Both ? this : Both;

        case 5: // '\005'
            return this;
        }
        return this;
    }

    public static SourceSinkType fromString(String sourceSinkTypeString)
    {
        String s = sourceSinkTypeString;
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 2402104: 
            if(s.equals("NONE"))
                byte0 = 0;
            break;

        case -1843176421: 
            if(s.equals("SOURCE"))
                byte0 = 1;
            break;

        case 2545299: 
            if(s.equals("SINK"))
                byte0 = 2;
            break;

        case 2044801: 
            if(s.equals("BOTH"))
                byte0 = 3;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return Neither;

        case 1: // '\001'
            return Source;

        case 2: // '\002'
            return Sink;

        case 3: // '\003'
            return Both;
        }
        throw new RuntimeException((new StringBuilder()).append("[SourceSinkType.sourceSinkTypeString]error in target definition: ").append(sourceSinkTypeString).toString());
    }

    public static final SourceSinkType Undefined;
    public static final SourceSinkType Source;
    public static final SourceSinkType Sink;
    public static final SourceSinkType Neither;
    public static final SourceSinkType Both;
    private static final SourceSinkType $VALUES[];

    static 
    {
        Undefined = new SourceSinkType("Undefined", 0);
        Source = new SourceSinkType("Source", 1);
        Sink = new SourceSinkType("Sink", 2);
        Neither = new SourceSinkType("Neither", 3);
        Both = new SourceSinkType("Both", 4);
        $VALUES = (new SourceSinkType[] {
            Undefined, Source, Sink, Neither, Both
        });
    }
}
