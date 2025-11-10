// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageSetSchema.java

package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, WireFormat, ByteString, Reader, 
//            Schema, FieldSet, UnknownFieldSetLite, UnknownFieldSchema, 
//            ExtensionSchema, ExtensionRegistryLite, MessageLite, SchemaUtil, 
//            LazyField, Writer, ArrayDecoders, Protobuf, 
//            InvalidProtocolBufferException

final class MessageSetSchema
    implements Schema
{

    private MessageSetSchema(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite defaultInstance)
    {
        this.unknownFieldSchema = unknownFieldSchema;
        hasExtensions = extensionSchema.hasExtensions(defaultInstance);
        this.extensionSchema = extensionSchema;
        this.defaultInstance = defaultInstance;
    }

    static MessageSetSchema newSchema(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MessageLite defaultInstance)
    {
        return new MessageSetSchema(unknownFieldSchema, extensionSchema, defaultInstance);
    }

    public Object newInstance()
    {
        if(defaultInstance instanceof GeneratedMessageLite)
            return ((GeneratedMessageLite)defaultInstance).newMutableInstance();
        else
            return defaultInstance.newBuilderForType().buildPartial();
    }

    public boolean equals(Object message, Object other)
    {
        Object messageUnknown = unknownFieldSchema.getFromMessage(message);
        Object otherUnknown = unknownFieldSchema.getFromMessage(other);
        if(!messageUnknown.equals(otherUnknown))
            return false;
        if(hasExtensions)
        {
            FieldSet messageExtensions = extensionSchema.getExtensions(message);
            FieldSet otherExtensions = extensionSchema.getExtensions(other);
            return messageExtensions.equals(otherExtensions);
        } else
        {
            return true;
        }
    }

    public int hashCode(Object message)
    {
        int hashCode = unknownFieldSchema.getFromMessage(message).hashCode();
        if(hasExtensions)
        {
            FieldSet extensions = extensionSchema.getExtensions(message);
            hashCode = hashCode * 53 + extensions.hashCode();
        }
        return hashCode;
    }

    public void mergeFrom(Object message, Object other)
    {
        SchemaUtil.mergeUnknownFields(unknownFieldSchema, message, other);
        if(hasExtensions)
            SchemaUtil.mergeExtensions(extensionSchema, message, other);
    }

    public void writeTo(Object message, Writer writer)
        throws IOException
    {
        FieldSet extensions = extensionSchema.getExtensions(message);
        for(Iterator iterator = extensions.iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry extension = (java.util.Map.Entry)iterator.next();
            FieldSet.FieldDescriptorLite fd = (FieldSet.FieldDescriptorLite)extension.getKey();
            if(fd.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fd.isRepeated() || fd.isPacked())
                throw new IllegalStateException("Found invalid MessageSet item.");
            if(extension instanceof LazyField.LazyEntry)
                writer.writeMessageSetItem(fd.getNumber(), ((LazyField.LazyEntry)extension).getField().toByteString());
            else
                writer.writeMessageSetItem(fd.getNumber(), extension.getValue());
        }

        writeUnknownFieldsHelper(unknownFieldSchema, message, writer);
    }

    private void writeUnknownFieldsHelper(UnknownFieldSchema unknownFieldSchema, Object message, Writer writer)
        throws IOException
    {
        unknownFieldSchema.writeAsMessageSetTo(unknownFieldSchema.getFromMessage(message), writer);
    }

    public void mergeFrom(Object message, byte data[], int position, int limit, ArrayDecoders.Registers registers)
        throws IOException
    {
        UnknownFieldSetLite unknownFields = ((GeneratedMessageLite)message).unknownFields;
        if(unknownFields == UnknownFieldSetLite.getDefaultInstance())
        {
            unknownFields = UnknownFieldSetLite.newInstance();
            ((GeneratedMessageLite)message).unknownFields = unknownFields;
        }
        FieldSet extensions = ((GeneratedMessageLite.ExtendableMessage)message).ensureExtensionsAreMutable();
        GeneratedMessageLite.GeneratedExtension extension = null;
        do
        {
            if(position >= limit)
                break;
            position = ArrayDecoders.decodeVarint32(data, position, registers);
            int startTag = registers.int1;
            if(startTag != WireFormat.MESSAGE_SET_ITEM_TAG)
            {
                if(WireFormat.getTagWireType(startTag) == 2)
                {
                    extension = (GeneratedMessageLite.GeneratedExtension)extensionSchema.findExtensionByNumber(registers.extensionRegistry, defaultInstance, WireFormat.getTagFieldNumber(startTag));
                    if(extension != null)
                    {
                        position = ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(extension.getMessageDefaultInstance().getClass()), data, position, limit, registers);
                        extensions.setField(extension.descriptor, registers.object1);
                    } else
                    {
                        position = ArrayDecoders.decodeUnknownField(startTag, data, position, limit, unknownFields, registers);
                    }
                } else
                {
                    position = ArrayDecoders.skipField(startTag, data, position, limit, registers);
                }
            } else
            {
                int typeId = 0;
                ByteString rawBytes = null;
                do
                {
                    if(position >= limit)
                        break;
                    position = ArrayDecoders.decodeVarint32(data, position, registers);
                    int tag = registers.int1;
                    int number = WireFormat.getTagFieldNumber(tag);
                    int wireType = WireFormat.getTagWireType(tag);
                    switch(number)
                    {
                    case 2: // '\002'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint32(data, position, registers);
                            typeId = registers.int1;
                            extension = (GeneratedMessageLite.GeneratedExtension)extensionSchema.findExtensionByNumber(registers.extensionRegistry, defaultInstance, typeId);
                            continue;
                        }
                        break;

                    case 3: // '\003'
                        if(extension != null)
                        {
                            position = ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(extension.getMessageDefaultInstance().getClass()), data, position, limit, registers);
                            extensions.setField(extension.descriptor, registers.object1);
                            continue;
                        }
                        if(wireType == 2)
                        {
                            position = ArrayDecoders.decodeBytes(data, position, registers);
                            rawBytes = (ByteString)registers.object1;
                            continue;
                        }
                        break;
                    }
                    if(tag == WireFormat.MESSAGE_SET_ITEM_END_TAG)
                        break;
                    position = ArrayDecoders.skipField(tag, data, position, limit, registers);
                } while(true);
                if(rawBytes != null)
                    unknownFields.storeField(WireFormat.makeTag(typeId, 2), rawBytes);
            }
        } while(true);
        if(position != limit)
            throw InvalidProtocolBufferException.parseFailure();
        else
            return;
    }

    public void mergeFrom(Object message, Reader reader, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        mergeFromHelper(unknownFieldSchema, extensionSchema, message, reader, extensionRegistry);
    }

    private void mergeFromHelper(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object message, Reader reader, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        Object unknownFields;
        FieldSet extensions;
        unknownFields = unknownFieldSchema.getBuilderFromMessage(message);
        extensions = extensionSchema.getMutableExtensions(message);
_L1:
        int number = reader.getFieldNumber();
        if(number == 0x7fffffff)
        {
            unknownFieldSchema.setBuilderToMessage(message, unknownFields);
            return;
        }
        if(!parseMessageSetItemOrUnknownField(reader, extensionRegistry, extensionSchema, extensions, unknownFieldSchema, unknownFields)) goto _L2; else goto _L1
_L2:
        unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        return;
        Exception exception;
        exception;
        unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        throw exception;
    }

    public void makeImmutable(Object message)
    {
        unknownFieldSchema.makeImmutable(message);
        extensionSchema.makeImmutable(message);
    }

    private boolean parseMessageSetItemOrUnknownField(Reader reader, ExtensionRegistryLite extensionRegistry, ExtensionSchema extensionSchema, FieldSet extensions, UnknownFieldSchema unknownFieldSchema, Object unknownFields)
        throws IOException
    {
        int startTag = reader.getTag();
        if(startTag != WireFormat.MESSAGE_SET_ITEM_TAG)
            if(WireFormat.getTagWireType(startTag) == 2)
            {
                Object extension = extensionSchema.findExtensionByNumber(extensionRegistry, defaultInstance, WireFormat.getTagFieldNumber(startTag));
                if(extension != null)
                {
                    extensionSchema.parseLengthPrefixedMessageSetItem(reader, extension, extensionRegistry, extensions);
                    return true;
                } else
                {
                    return unknownFieldSchema.mergeOneFieldFrom(unknownFields, reader);
                }
            } else
            {
                return reader.skipField();
            }
        int typeId = 0;
        ByteString rawBytes = null;
        Object extension = null;
label0:
        do
            do
            {
                int number = reader.getFieldNumber();
                if(number == 0x7fffffff)
                    break label0;
                int tag = reader.getTag();
                if(tag == WireFormat.MESSAGE_SET_TYPE_ID_TAG)
                {
                    typeId = reader.readUInt32();
                    extension = extensionSchema.findExtensionByNumber(extensionRegistry, defaultInstance, typeId);
                } else
                {
                    if(tag != WireFormat.MESSAGE_SET_MESSAGE_TAG)
                        continue label0;
                    if(extension != null)
                        extensionSchema.parseLengthPrefixedMessageSetItem(reader, extension, extensionRegistry, extensions);
                    else
                        rawBytes = reader.readBytes();
                }
            } while(true);
        while(reader.skipField());
        if(reader.getTag() != WireFormat.MESSAGE_SET_ITEM_END_TAG)
            throw InvalidProtocolBufferException.invalidEndTag();
        if(rawBytes != null)
            if(extension != null)
                extensionSchema.parseMessageSetItem(rawBytes, extension, extensionRegistry, extensions);
            else
                unknownFieldSchema.addLengthDelimited(unknownFields, typeId, rawBytes);
        return true;
    }

    public final boolean isInitialized(Object message)
    {
        FieldSet extensions = extensionSchema.getExtensions(message);
        return extensions.isInitialized();
    }

    public int getSerializedSize(Object message)
    {
        int size = 0;
        size += getUnknownFieldsSerializedSize(unknownFieldSchema, message);
        if(hasExtensions)
            size += extensionSchema.getExtensions(message).getMessageSetSerializedSize();
        return size;
    }

    private int getUnknownFieldsSerializedSize(UnknownFieldSchema schema, Object message)
    {
        Object unknowns = schema.getFromMessage(message);
        return schema.getSerializedSizeAsMessageSet(unknowns);
    }

    private final MessageLite defaultInstance;
    private final UnknownFieldSchema unknownFieldSchema;
    private final boolean hasExtensions;
    private final ExtensionSchema extensionSchema;
}
