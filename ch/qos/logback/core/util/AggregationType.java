// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AggregationType.java

package ch.qos.logback.core.util;


public final class AggregationType extends Enum
{

    public static AggregationType[] values()
    {
        return (AggregationType[])$VALUES.clone();
    }

    public static AggregationType valueOf(String name)
    {
        return (AggregationType)Enum.valueOf(ch/qos/logback/core/util/AggregationType, name);
    }

    private AggregationType(String s, int i)
    {
        super(s, i);
    }

    private static AggregationType[] $values()
    {
        return (new AggregationType[] {
            NOT_FOUND, AS_BASIC_PROPERTY, AS_COMPLEX_PROPERTY, AS_BASIC_PROPERTY_COLLECTION, AS_COMPLEX_PROPERTY_COLLECTION
        });
    }

    public static final AggregationType NOT_FOUND = new AggregationType("NOT_FOUND", 0);
    public static final AggregationType AS_BASIC_PROPERTY = new AggregationType("AS_BASIC_PROPERTY", 1);
    public static final AggregationType AS_COMPLEX_PROPERTY = new AggregationType("AS_COMPLEX_PROPERTY", 2);
    public static final AggregationType AS_BASIC_PROPERTY_COLLECTION = new AggregationType("AS_BASIC_PROPERTY_COLLECTION", 3);
    public static final AggregationType AS_COMPLEX_PROPERTY_COLLECTION = new AggregationType("AS_COMPLEX_PROPERTY_COLLECTION", 4);
    private static final AggregationType $VALUES[] = $values();

}
