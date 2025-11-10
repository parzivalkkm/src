// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownFieldSchema.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            WireFormat, Reader, InvalidProtocolBufferException, ByteString, 
//            Writer

abstract class UnknownFieldSchema
{

    UnknownFieldSchema()
    {
    }

    abstract boolean shouldDiscardUnknownFields(Reader reader);

    abstract void addVarint(Object obj, int i, long l);

    abstract void addFixed32(Object obj, int i, int j);

    abstract void addFixed64(Object obj, int i, long l);

    abstract void addLengthDelimited(Object obj, int i, ByteString bytestring);

    abstract void addGroup(Object obj, int i, Object obj1);

    abstract Object newBuilder();

    abstract Object toImmutable(Object obj);

    abstract void setToMessage(Object obj, Object obj1);

    abstract Object getFromMessage(Object obj);

    abstract Object getBuilderFromMessage(Object obj);

    abstract void setBuilderToMessage(Object obj, Object obj1);

    abstract void makeImmutable(Object obj);

    final boolean mergeOneFieldFrom(Object unknownFields, Reader reader)
        throws IOException
    {
        int tag = reader.getTag();
        int fieldNumber = WireFormat.getTagFieldNumber(tag);
        switch(WireFormat.getTagWireType(tag))
        {
        case 0: // '\0'
            addVarint(unknownFields, fieldNumber, reader.readInt64());
            return true;

        case 5: // '\005'
            addFixed32(unknownFields, fieldNumber, reader.readFixed32());
            return true;

        case 1: // '\001'
            addFixed64(unknownFields, fieldNumber, reader.readFixed64());
            return true;

        case 2: // '\002'
            addLengthDelimited(unknownFields, fieldNumber, reader.readBytes());
            return true;

        case 3: // '\003'
            Object subFields = newBuilder();
            int endGroupTag = WireFormat.makeTag(fieldNumber, 4);
            mergeFrom(subFields, reader);
            if(endGroupTag != reader.getTag())
            {
                throw InvalidProtocolBufferException.invalidEndTag();
            } else
            {
                addGroup(unknownFields, fieldNumber, toImmutable(subFields));
                return true;
            }

        case 4: // '\004'
            return false;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    final void mergeFrom(Object unknownFields, Reader reader)
        throws IOException
    {
        while(reader.getFieldNumber() != 0x7fffffff && mergeOneFieldFrom(unknownFields, reader)) ;
    }

    abstract void writeTo(Object obj, Writer writer)
        throws IOException;

    abstract void writeAsMessageSetTo(Object obj, Writer writer)
        throws IOException;

    abstract Object merge(Object obj, Object obj1);

    abstract int getSerializedSizeAsMessageSet(Object obj);

    abstract int getSerializedSize(Object obj);
}
