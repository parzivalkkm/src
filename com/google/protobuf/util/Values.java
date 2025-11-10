// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Values.java

package com.google.protobuf.util;

import com.google.protobuf.*;

public final class Values
{

    public static Value ofNull()
    {
        return NULL_VALUE;
    }

    public static Value of(boolean value)
    {
        return Value.newBuilder().setBoolValue(value).build();
    }

    public static Value of(double value)
    {
        return Value.newBuilder().setNumberValue(value).build();
    }

    public static Value of(String value)
    {
        return Value.newBuilder().setStringValue(value).build();
    }

    public static Value of(Struct value)
    {
        return Value.newBuilder().setStructValue(value).build();
    }

    public static Value of(ListValue value)
    {
        return Value.newBuilder().setListValue(value).build();
    }

    public static Value of(Iterable values)
    {
        com.google.protobuf.Value.Builder valueBuilder = Value.newBuilder();
        com.google.protobuf.ListValue.Builder listValue = valueBuilder.getListValueBuilder();
        listValue.addAllValues(values);
        return valueBuilder.build();
    }

    private Values()
    {
    }

    private static final Value NULL_VALUE;

    static 
    {
        NULL_VALUE = Value.newBuilder().setNullValue(NullValue.NULL_VALUE).build();
    }
}
