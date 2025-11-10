// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownFieldSetLiteSchema.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            UnknownFieldSchema, WireFormat, GeneratedMessageLite, UnknownFieldSetLite, 
//            Reader, ByteString, Writer

class UnknownFieldSetLiteSchema extends UnknownFieldSchema
{

    UnknownFieldSetLiteSchema()
    {
    }

    boolean shouldDiscardUnknownFields(Reader reader)
    {
        return false;
    }

    UnknownFieldSetLite newBuilder()
    {
        return UnknownFieldSetLite.newInstance();
    }

    void addVarint(UnknownFieldSetLite fields, int number, long value)
    {
        fields.storeField(WireFormat.makeTag(number, 0), Long.valueOf(value));
    }

    void addFixed32(UnknownFieldSetLite fields, int number, int value)
    {
        fields.storeField(WireFormat.makeTag(number, 5), Integer.valueOf(value));
    }

    void addFixed64(UnknownFieldSetLite fields, int number, long value)
    {
        fields.storeField(WireFormat.makeTag(number, 1), Long.valueOf(value));
    }

    void addLengthDelimited(UnknownFieldSetLite fields, int number, ByteString value)
    {
        fields.storeField(WireFormat.makeTag(number, 2), value);
    }

    void addGroup(UnknownFieldSetLite fields, int number, UnknownFieldSetLite subFieldSet)
    {
        fields.storeField(WireFormat.makeTag(number, 3), subFieldSet);
    }

    UnknownFieldSetLite toImmutable(UnknownFieldSetLite fields)
    {
        fields.makeImmutable();
        return fields;
    }

    void setToMessage(Object message, UnknownFieldSetLite fields)
    {
        ((GeneratedMessageLite)message).unknownFields = fields;
    }

    UnknownFieldSetLite getFromMessage(Object message)
    {
        return ((GeneratedMessageLite)message).unknownFields;
    }

    UnknownFieldSetLite getBuilderFromMessage(Object message)
    {
        UnknownFieldSetLite unknownFields = getFromMessage(message);
        if(unknownFields == UnknownFieldSetLite.getDefaultInstance())
        {
            unknownFields = UnknownFieldSetLite.newInstance();
            setToMessage(message, unknownFields);
        }
        return unknownFields;
    }

    void setBuilderToMessage(Object message, UnknownFieldSetLite fields)
    {
        setToMessage(message, fields);
    }

    void makeImmutable(Object message)
    {
        getFromMessage(message).makeImmutable();
    }

    void writeTo(UnknownFieldSetLite fields, Writer writer)
        throws IOException
    {
        fields.writeTo(writer);
    }

    void writeAsMessageSetTo(UnknownFieldSetLite fields, Writer writer)
        throws IOException
    {
        fields.writeAsMessageSetTo(writer);
    }

    UnknownFieldSetLite merge(UnknownFieldSetLite target, UnknownFieldSetLite source)
    {
        if(UnknownFieldSetLite.getDefaultInstance().equals(source))
            return target;
        if(UnknownFieldSetLite.getDefaultInstance().equals(target))
            return UnknownFieldSetLite.mutableCopyOf(target, source);
        else
            return target.mergeFrom(source);
    }

    int getSerializedSize(UnknownFieldSetLite unknowns)
    {
        return unknowns.getSerializedSize();
    }

    int getSerializedSizeAsMessageSet(UnknownFieldSetLite unknowns)
    {
        return unknowns.getSerializedSizeAsMessageSet();
    }

    volatile int getSerializedSize(Object obj)
    {
        return getSerializedSize((UnknownFieldSetLite)obj);
    }

    volatile int getSerializedSizeAsMessageSet(Object obj)
    {
        return getSerializedSizeAsMessageSet((UnknownFieldSetLite)obj);
    }

    volatile Object merge(Object obj, Object obj1)
    {
        return merge((UnknownFieldSetLite)obj, (UnknownFieldSetLite)obj1);
    }

    volatile void writeAsMessageSetTo(Object obj, Writer writer)
        throws IOException
    {
        writeAsMessageSetTo((UnknownFieldSetLite)obj, writer);
    }

    volatile void writeTo(Object obj, Writer writer)
        throws IOException
    {
        writeTo((UnknownFieldSetLite)obj, writer);
    }

    volatile void setBuilderToMessage(Object obj, Object obj1)
    {
        setBuilderToMessage(obj, (UnknownFieldSetLite)obj1);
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
        setToMessage(obj, (UnknownFieldSetLite)obj1);
    }

    volatile Object toImmutable(Object obj)
    {
        return toImmutable((UnknownFieldSetLite)obj);
    }

    volatile Object newBuilder()
    {
        return newBuilder();
    }

    volatile void addGroup(Object obj, int i, Object obj1)
    {
        addGroup((UnknownFieldSetLite)obj, i, (UnknownFieldSetLite)obj1);
    }

    volatile void addLengthDelimited(Object obj, int i, ByteString bytestring)
    {
        addLengthDelimited((UnknownFieldSetLite)obj, i, bytestring);
    }

    volatile void addFixed64(Object obj, int i, long l)
    {
        addFixed64((UnknownFieldSetLite)obj, i, l);
    }

    volatile void addFixed32(Object obj, int i, int j)
    {
        addFixed32((UnknownFieldSetLite)obj, i, j);
    }

    volatile void addVarint(Object obj, int i, long l)
    {
        addVarint((UnknownFieldSetLite)obj, i, l);
    }
}
