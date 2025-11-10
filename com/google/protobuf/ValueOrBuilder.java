// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueOrBuilder.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, Value, NullValue, ByteString, 
//            Struct, StructOrBuilder, ListValue, ListValueOrBuilder

public interface ValueOrBuilder
    extends MessageOrBuilder
{

    public abstract boolean hasNullValue();

    public abstract int getNullValueValue();

    public abstract NullValue getNullValue();

    public abstract boolean hasNumberValue();

    public abstract double getNumberValue();

    public abstract boolean hasStringValue();

    public abstract String getStringValue();

    public abstract ByteString getStringValueBytes();

    public abstract boolean hasBoolValue();

    public abstract boolean getBoolValue();

    public abstract boolean hasStructValue();

    public abstract Struct getStructValue();

    public abstract StructOrBuilder getStructValueOrBuilder();

    public abstract boolean hasListValue();

    public abstract ListValue getListValue();

    public abstract ListValueOrBuilder getListValueOrBuilder();

    public abstract Value.KindCase getKindCase();
}
