// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownFieldSetSchema.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            UnknownFieldSchema, GeneratedMessageV3, UnknownFieldSet, Reader, 
//            ByteString, Writer

class UnknownFieldSetSchema extends UnknownFieldSchema
{

    public UnknownFieldSetSchema(boolean proto3)
    {
        this.proto3 = proto3;
    }

    boolean shouldDiscardUnknownFields(Reader reader)
    {
        return reader.shouldDiscardUnknownFields();
    }

    UnknownFieldSet.Builder newBuilder()
    {
        return UnknownFieldSet.newBuilder();
    }

    void addVarint(UnknownFieldSet.Builder fields, int number, long value)
    {
        fields.mergeField(number, UnknownFieldSet.Field.newBuilder().addVarint(value).build());
    }

    void addFixed32(UnknownFieldSet.Builder fields, int number, int value)
    {
        fields.mergeField(number, UnknownFieldSet.Field.newBuilder().addFixed32(value).build());
    }

    void addFixed64(UnknownFieldSet.Builder fields, int number, long value)
    {
        fields.mergeField(number, UnknownFieldSet.Field.newBuilder().addFixed64(value).build());
    }

    void addLengthDelimited(UnknownFieldSet.Builder fields, int number, ByteString value)
    {
        fields.mergeField(number, UnknownFieldSet.Field.newBuilder().addLengthDelimited(value).build());
    }

    void addGroup(UnknownFieldSet.Builder fields, int number, UnknownFieldSet subFieldSet)
    {
        fields.mergeField(number, UnknownFieldSet.Field.newBuilder().addGroup(subFieldSet).build());
    }

    UnknownFieldSet toImmutable(UnknownFieldSet.Builder fields)
    {
        return fields.build();
    }

    void writeTo(UnknownFieldSet message, Writer writer)
        throws IOException
    {
        message.writeTo(writer);
    }

    void writeAsMessageSetTo(UnknownFieldSet message, Writer writer)
        throws IOException
    {
        message.writeAsMessageSetTo(writer);
    }

    UnknownFieldSet getFromMessage(Object message)
    {
        return ((GeneratedMessageV3)message).unknownFields;
    }

    void setToMessage(Object message, UnknownFieldSet fields)
    {
        ((GeneratedMessageV3)message).unknownFields = fields;
    }

    UnknownFieldSet.Builder getBuilderFromMessage(Object message)
    {
        return ((GeneratedMessageV3)message).unknownFields.toBuilder();
    }

    void setBuilderToMessage(Object message, UnknownFieldSet.Builder builder)
    {
        ((GeneratedMessageV3)message).unknownFields = builder.build();
    }

    void makeImmutable(Object obj)
    {
    }

    UnknownFieldSet merge(UnknownFieldSet message, UnknownFieldSet other)
    {
        return message.toBuilder().mergeFrom(other).build();
    }

    int getSerializedSize(UnknownFieldSet message)
    {
        return message.getSerializedSize();
    }

    int getSerializedSizeAsMessageSet(UnknownFieldSet unknowns)
    {
        return unknowns.getSerializedSizeAsMessageSet();
    }

    volatile int getSerializedSize(Object obj)
    {
        return getSerializedSize((UnknownFieldSet)obj);
    }

    volatile int getSerializedSizeAsMessageSet(Object obj)
    {
        return getSerializedSizeAsMessageSet((UnknownFieldSet)obj);
    }

    volatile Object merge(Object obj, Object obj1)
    {
        return merge((UnknownFieldSet)obj, (UnknownFieldSet)obj1);
    }

    volatile void writeAsMessageSetTo(Object obj, Writer writer)
        throws IOException
    {
        writeAsMessageSetTo((UnknownFieldSet)obj, writer);
    }

    volatile void writeTo(Object obj, Writer writer)
        throws IOException
    {
        writeTo((UnknownFieldSet)obj, writer);
    }

    volatile void setBuilderToMessage(Object obj, Object obj1)
    {
        setBuilderToMessage(obj, (UnknownFieldSet.Builder)obj1);
    }

    volatile Object getBuilderFromMessage(Object obj)
    {
        return getBuilderFromMessage(obj);
    }

    volatile Object getFromMessage(Object obj)
    {
        return getFromMessage(obj);
    }

    volatile void setToMessage(Object obj, Object obj1)
    {
        setToMessage(obj, (UnknownFieldSet)obj1);
    }

    volatile Object toImmutable(Object obj)
    {
        return toImmutable((UnknownFieldSet.Builder)obj);
    }

    volatile Object newBuilder()
    {
        return newBuilder();
    }

    volatile void addGroup(Object obj, int i, Object obj1)
    {
        addGroup((UnknownFieldSet.Builder)obj, i, (UnknownFieldSet)obj1);
    }

    volatile void addLengthDelimited(Object obj, int i, ByteString bytestring)
    {
        addLengthDelimited((UnknownFieldSet.Builder)obj, i, bytestring);
    }

    volatile void addFixed64(Object obj, int i, long l)
    {
        addFixed64((UnknownFieldSet.Builder)obj, i, l);
    }

    volatile void addFixed32(Object obj, int i, int j)
    {
        addFixed32((UnknownFieldSet.Builder)obj, i, j);
    }

    volatile void addVarint(Object obj, int i, long l)
    {
        addVarint((UnknownFieldSet.Builder)obj, i, l);
    }

    private final boolean proto3;
}
