// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionSchemaFull.java

package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            ExtensionSchema, FieldSet, ByteString, ExtensionRegistry, 
//            Message, LazyField, Reader, GeneratedMessageV3, 
//            UnsafeUtil, SchemaUtil, Internal, Descriptors, 
//            Writer, ExtensionRegistryLite, BinaryReader, Protobuf, 
//            InvalidProtocolBufferException, WireFormat, MessageLite, UnknownFieldSchema

final class ExtensionSchemaFull extends ExtensionSchema
{

    ExtensionSchemaFull()
    {
    }

    private static long getExtensionsFieldOffset()
    {
        try
        {
            java.lang.reflect.Field field = com/google/protobuf/GeneratedMessageV3$ExtendableMessage.getDeclaredField("extensions");
            return UnsafeUtil.objectFieldOffset(field);
        }
        catch(Throwable e)
        {
            throw new IllegalStateException("Unable to lookup extension field offset");
        }
    }

    boolean hasExtensions(MessageLite prototype)
    {
        return prototype instanceof GeneratedMessageV3.ExtendableMessage;
    }

    public FieldSet getExtensions(Object message)
    {
        return (FieldSet)UnsafeUtil.getObject(message, EXTENSION_FIELD_OFFSET);
    }

    void setExtensions(Object message, FieldSet extensions)
    {
        UnsafeUtil.putObject(message, EXTENSION_FIELD_OFFSET, extensions);
    }

    FieldSet getMutableExtensions(Object message)
    {
        FieldSet extensions = getExtensions(message);
        if(extensions.isImmutable())
        {
            extensions = extensions.clone();
            setExtensions(message, extensions);
        }
        return extensions;
    }

    void makeImmutable(Object message)
    {
        getExtensions(message).makeImmutable();
    }

    Object parseExtension(Object containerMessage, Reader reader, Object extensionObject, ExtensionRegistryLite extensionRegistry, FieldSet extensions, Object unknownFields, UnknownFieldSchema unknownFieldSchema)
        throws IOException
    {
        ExtensionRegistry.ExtensionInfo extension = (ExtensionRegistry.ExtensionInfo)extensionObject;
        int fieldNumber = extension.descriptor.getNumber();
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$WireFormat$FieldType[];

            static 
            {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[WireFormat.FieldType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
            }
        }

        if(extension.descriptor.isRepeated() && extension.descriptor.isPacked())
        {
            Object value = null;
            switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[extension.descriptor.getLiteType().ordinal()])
            {
            case 1: // '\001'
            {
                List list = new ArrayList();
                reader.readDoubleList(list);
                value = list;
                break;
            }

            case 2: // '\002'
            {
                List list = new ArrayList();
                reader.readFloatList(list);
                value = list;
                break;
            }

            case 3: // '\003'
            {
                List list = new ArrayList();
                reader.readInt64List(list);
                value = list;
                break;
            }

            case 4: // '\004'
            {
                List list = new ArrayList();
                reader.readUInt64List(list);
                value = list;
                break;
            }

            case 5: // '\005'
            {
                List list = new ArrayList();
                reader.readInt32List(list);
                value = list;
                break;
            }

            case 6: // '\006'
            {
                List list = new ArrayList();
                reader.readFixed64List(list);
                value = list;
                break;
            }

            case 7: // '\007'
            {
                List list = new ArrayList();
                reader.readFixed32List(list);
                value = list;
                break;
            }

            case 8: // '\b'
            {
                List list = new ArrayList();
                reader.readBoolList(list);
                value = list;
                break;
            }

            case 9: // '\t'
            {
                List list = new ArrayList();
                reader.readUInt32List(list);
                value = list;
                break;
            }

            case 10: // '\n'
            {
                List list = new ArrayList();
                reader.readSFixed32List(list);
                value = list;
                break;
            }

            case 11: // '\013'
            {
                List list = new ArrayList();
                reader.readSFixed64List(list);
                value = list;
                break;
            }

            case 12: // '\f'
            {
                List list = new ArrayList();
                reader.readSInt32List(list);
                value = list;
                break;
            }

            case 13: // '\r'
            {
                List list = new ArrayList();
                reader.readSInt64List(list);
                value = list;
                break;
            }

            case 14: // '\016'
            {
                List list = new ArrayList();
                reader.readEnumList(list);
                List enumList = new ArrayList();
                for(Iterator iterator = list.iterator(); iterator.hasNext();)
                {
                    int number = ((Integer)iterator.next()).intValue();
                    Descriptors.EnumValueDescriptor enumDescriptor = extension.descriptor.getEnumType().findValueByNumber(number);
                    if(enumDescriptor != null)
                        enumList.add(enumDescriptor);
                    else
                        unknownFields = SchemaUtil.storeUnknownEnum(containerMessage, fieldNumber, number, unknownFields, unknownFieldSchema);
                }

                value = enumList;
                break;
            }

            default:
            {
                throw new IllegalStateException((new StringBuilder()).append("Type cannot be packed: ").append(extension.descriptor.getLiteType()).toString());
            }
            }
            extensions.setField(extension.descriptor, value);
        } else
        {
            Object value = null;
            if(extension.descriptor.getLiteType() == WireFormat.FieldType.ENUM)
            {
                int number = reader.readInt32();
                Object enumValue = extension.descriptor.getEnumType().findValueByNumber(number);
                if(enumValue == null)
                    return SchemaUtil.storeUnknownEnum(containerMessage, fieldNumber, number, unknownFields, unknownFieldSchema);
                value = enumValue;
            } else
            {
                switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[extension.descriptor.getLiteType().ordinal()])
                {
                case 1: // '\001'
                    value = Double.valueOf(reader.readDouble());
                    break;

                case 2: // '\002'
                    value = Float.valueOf(reader.readFloat());
                    break;

                case 3: // '\003'
                    value = Long.valueOf(reader.readInt64());
                    break;

                case 4: // '\004'
                    value = Long.valueOf(reader.readUInt64());
                    break;

                case 5: // '\005'
                    value = Integer.valueOf(reader.readInt32());
                    break;

                case 6: // '\006'
                    value = Long.valueOf(reader.readFixed64());
                    break;

                case 7: // '\007'
                    value = Integer.valueOf(reader.readFixed32());
                    break;

                case 8: // '\b'
                    value = Boolean.valueOf(reader.readBool());
                    break;

                case 15: // '\017'
                    value = reader.readBytes();
                    break;

                case 9: // '\t'
                    value = Integer.valueOf(reader.readUInt32());
                    break;

                case 10: // '\n'
                    value = Integer.valueOf(reader.readSFixed32());
                    break;

                case 11: // '\013'
                    value = Long.valueOf(reader.readSFixed64());
                    break;

                case 12: // '\f'
                    value = Integer.valueOf(reader.readSInt32());
                    break;

                case 13: // '\r'
                    value = Long.valueOf(reader.readSInt64());
                    break;

                case 16: // '\020'
                    value = reader.readString();
                    break;

                case 17: // '\021'
                    value = reader.readGroup(extension.defaultInstance.getClass(), extensionRegistry);
                    break;

                case 18: // '\022'
                    value = reader.readMessage(extension.defaultInstance.getClass(), extensionRegistry);
                    break;

                case 14: // '\016'
                    throw new IllegalStateException("Shouldn't reach here.");
                }
            }
            if(extension.descriptor.isRepeated())
                extensions.addRepeatedField(extension.descriptor, value);
            else
                switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[extension.descriptor.getLiteType().ordinal()])
                {
                case 17: // '\021'
                case 18: // '\022'
                    Object oldValue = extensions.getField(extension.descriptor);
                    if(oldValue != null)
                        value = Internal.mergeMessage(oldValue, value);
                    // fall through

                default:
                    extensions.setField(extension.descriptor, value);
                    break;
                }
        }
        return unknownFields;
    }

    int extensionNumber(java.util.Map.Entry extension)
    {
        Descriptors.FieldDescriptor descriptor = (Descriptors.FieldDescriptor)extension.getKey();
        return descriptor.getNumber();
    }

    void serializeExtension(Writer writer, java.util.Map.Entry extension)
        throws IOException
    {
        Descriptors.FieldDescriptor descriptor = (Descriptors.FieldDescriptor)extension.getKey();
        if(descriptor.isRepeated())
            switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[descriptor.getLiteType().ordinal()])
            {
            case 1: // '\001'
                SchemaUtil.writeDoubleList(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 2: // '\002'
                SchemaUtil.writeFloatList(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 3: // '\003'
                SchemaUtil.writeInt64List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 4: // '\004'
                SchemaUtil.writeUInt64List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 5: // '\005'
                SchemaUtil.writeInt32List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 6: // '\006'
                SchemaUtil.writeFixed64List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 7: // '\007'
                SchemaUtil.writeFixed32List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 8: // '\b'
                SchemaUtil.writeBoolList(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 15: // '\017'
                SchemaUtil.writeBytesList(descriptor.getNumber(), (List)extension.getValue(), writer);
                break;

            case 9: // '\t'
                SchemaUtil.writeUInt32List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 10: // '\n'
                SchemaUtil.writeSFixed32List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 11: // '\013'
                SchemaUtil.writeSFixed64List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 12: // '\f'
                SchemaUtil.writeSInt32List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 13: // '\r'
                SchemaUtil.writeSInt64List(descriptor.getNumber(), (List)extension.getValue(), writer, descriptor.isPacked());
                break;

            case 14: // '\016'
                List enumList = (List)extension.getValue();
                List list = new ArrayList();
                Descriptors.EnumValueDescriptor d;
                for(Iterator iterator = enumList.iterator(); iterator.hasNext(); list.add(Integer.valueOf(d.getNumber())))
                    d = (Descriptors.EnumValueDescriptor)iterator.next();

                SchemaUtil.writeInt32List(descriptor.getNumber(), list, writer, descriptor.isPacked());
                break;

            case 16: // '\020'
                SchemaUtil.writeStringList(descriptor.getNumber(), (List)extension.getValue(), writer);
                break;

            case 17: // '\021'
                SchemaUtil.writeGroupList(descriptor.getNumber(), (List)extension.getValue(), writer);
                break;

            case 18: // '\022'
                SchemaUtil.writeMessageList(descriptor.getNumber(), (List)extension.getValue(), writer);
                break;
            }
        else
            switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[descriptor.getLiteType().ordinal()])
            {
            case 1: // '\001'
                writer.writeDouble(descriptor.getNumber(), ((Double)extension.getValue()).doubleValue());
                break;

            case 2: // '\002'
                writer.writeFloat(descriptor.getNumber(), ((Float)extension.getValue()).floatValue());
                break;

            case 3: // '\003'
                writer.writeInt64(descriptor.getNumber(), ((Long)extension.getValue()).longValue());
                break;

            case 4: // '\004'
                writer.writeUInt64(descriptor.getNumber(), ((Long)extension.getValue()).longValue());
                break;

            case 5: // '\005'
                writer.writeInt32(descriptor.getNumber(), ((Integer)extension.getValue()).intValue());
                break;

            case 6: // '\006'
                writer.writeFixed64(descriptor.getNumber(), ((Long)extension.getValue()).longValue());
                break;

            case 7: // '\007'
                writer.writeFixed32(descriptor.getNumber(), ((Integer)extension.getValue()).intValue());
                break;

            case 8: // '\b'
                writer.writeBool(descriptor.getNumber(), ((Boolean)extension.getValue()).booleanValue());
                break;

            case 15: // '\017'
                writer.writeBytes(descriptor.getNumber(), (ByteString)extension.getValue());
                break;

            case 9: // '\t'
                writer.writeUInt32(descriptor.getNumber(), ((Integer)extension.getValue()).intValue());
                break;

            case 10: // '\n'
                writer.writeSFixed32(descriptor.getNumber(), ((Integer)extension.getValue()).intValue());
                break;

            case 11: // '\013'
                writer.writeSFixed64(descriptor.getNumber(), ((Long)extension.getValue()).longValue());
                break;

            case 12: // '\f'
                writer.writeSInt32(descriptor.getNumber(), ((Integer)extension.getValue()).intValue());
                break;

            case 13: // '\r'
                writer.writeSInt64(descriptor.getNumber(), ((Long)extension.getValue()).longValue());
                break;

            case 14: // '\016'
                writer.writeInt32(descriptor.getNumber(), ((Descriptors.EnumValueDescriptor)extension.getValue()).getNumber());
                break;

            case 16: // '\020'
                writer.writeString(descriptor.getNumber(), (String)extension.getValue());
                break;

            case 17: // '\021'
                writer.writeGroup(descriptor.getNumber(), extension.getValue());
                break;

            case 18: // '\022'
                writer.writeMessage(descriptor.getNumber(), extension.getValue());
                break;
            }
    }

    Object findExtensionByNumber(ExtensionRegistryLite extensionRegistry, MessageLite defaultInstance, int number)
    {
        return ((ExtensionRegistry)extensionRegistry).findImmutableExtensionByNumber(((Message)defaultInstance).getDescriptorForType(), number);
    }

    void parseLengthPrefixedMessageSetItem(Reader reader, Object extension, ExtensionRegistryLite extensionRegistry, FieldSet extensions)
        throws IOException
    {
        ExtensionRegistry.ExtensionInfo extensionInfo = (ExtensionRegistry.ExtensionInfo)extension;
        if(ExtensionRegistryLite.isEagerlyParseMessageSets())
        {
            Object value = reader.readMessage(extensionInfo.defaultInstance.getClass(), extensionRegistry);
            extensions.setField(extensionInfo.descriptor, value);
        } else
        {
            extensions.setField(extensionInfo.descriptor, new LazyField(extensionInfo.defaultInstance, extensionRegistry, reader.readBytes()));
        }
    }

    void parseMessageSetItem(ByteString data, Object extension, ExtensionRegistryLite extensionRegistry, FieldSet extensions)
        throws IOException
    {
        ExtensionRegistry.ExtensionInfo extensionInfo = (ExtensionRegistry.ExtensionInfo)extension;
        Object value = extensionInfo.defaultInstance.newBuilderForType().buildPartial();
        if(ExtensionRegistryLite.isEagerlyParseMessageSets())
        {
            Reader reader = BinaryReader.newInstance(ByteBuffer.wrap(data.toByteArray()), true);
            Protobuf.getInstance().mergeFrom(value, reader, extensionRegistry);
            extensions.setField(extensionInfo.descriptor, value);
            if(reader.getFieldNumber() != 0x7fffffff)
                throw InvalidProtocolBufferException.invalidEndTag();
        } else
        {
            extensions.setField(extensionInfo.descriptor, new LazyField(extensionInfo.defaultInstance, extensionRegistry, data));
        }
    }

    private static final long EXTENSION_FIELD_OFFSET = getExtensionsFieldOffset();

}
