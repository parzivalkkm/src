// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayDecoders.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            MessageSchema, IntArrayList, LongArrayList, FloatArrayList, 
//            DoubleArrayList, BooleanArrayList, WireFormat, InvalidProtocolBufferException, 
//            FieldSet, Schema, UnknownFieldSetLite, Internal, 
//            Utf8, ByteString, CodedInputStream, ExtensionRegistryLite, 
//            GeneratedMessageLite, SchemaUtil, Protobuf, MessageLite, 
//            UnknownFieldSchema

final class ArrayDecoders
{
    static final class Registers
    {

        public int int1;
        public long long1;
        public Object object1;
        public final ExtensionRegistryLite extensionRegistry;

        Registers()
        {
            extensionRegistry = ExtensionRegistryLite.getEmptyRegistry();
        }

        Registers(ExtensionRegistryLite extensionRegistry)
        {
            if(extensionRegistry == null)
            {
                throw new NullPointerException();
            } else
            {
                this.extensionRegistry = extensionRegistry;
                return;
            }
        }
    }


    private ArrayDecoders()
    {
    }

    static int decodeVarint32(byte data[], int position, Registers registers)
    {
        int value = data[position++];
        if(value >= 0)
        {
            registers.int1 = value;
            return position;
        } else
        {
            return decodeVarint32(value, data, position, registers);
        }
    }

    static int decodeVarint32(int firstByte, byte data[], int position, Registers registers)
    {
        int value = firstByte & 0x7f;
        byte b2 = data[position++];
        if(b2 >= 0)
        {
            registers.int1 = value | b2 << 7;
            return position;
        }
        value |= (b2 & 0x7f) << 7;
        byte b3 = data[position++];
        if(b3 >= 0)
        {
            registers.int1 = value | b3 << 14;
            return position;
        }
        value |= (b3 & 0x7f) << 14;
        byte b4 = data[position++];
        if(b4 >= 0)
        {
            registers.int1 = value | b4 << 21;
            return position;
        }
        value |= (b4 & 0x7f) << 21;
        byte b5 = data[position++];
        if(b5 >= 0)
        {
            registers.int1 = value | b5 << 28;
            return position;
        }
        value |= (b5 & 0x7f) << 28;
        while(data[position++] < 0) ;
        registers.int1 = value;
        return position;
    }

    static int decodeVarint64(byte data[], int position, Registers registers)
    {
        long value = data[position++];
        if(value >= 0L)
        {
            registers.long1 = value;
            return position;
        } else
        {
            return decodeVarint64(value, data, position, registers);
        }
    }

    static int decodeVarint64(long firstByte, byte data[], int position, Registers registers)
    {
        long value = firstByte & 127L;
        byte next = data[position++];
        int shift = 7;
        for(value |= (long)(next & 0x7f) << 7; next < 0; value |= (long)(next & 0x7f) << shift)
        {
            next = data[position++];
            shift += 7;
        }

        registers.long1 = value;
        return position;
    }

    static int decodeFixed32(byte data[], int position)
    {
        return data[position] & 0xff | (data[position + 1] & 0xff) << 8 | (data[position + 2] & 0xff) << 16 | (data[position + 3] & 0xff) << 24;
    }

    static long decodeFixed64(byte data[], int position)
    {
        return (long)data[position] & 255L | ((long)data[position + 1] & 255L) << 8 | ((long)data[position + 2] & 255L) << 16 | ((long)data[position + 3] & 255L) << 24 | ((long)data[position + 4] & 255L) << 32 | ((long)data[position + 5] & 255L) << 40 | ((long)data[position + 6] & 255L) << 48 | ((long)data[position + 7] & 255L) << 56;
    }

    static double decodeDouble(byte data[], int position)
    {
        return Double.longBitsToDouble(decodeFixed64(data, position));
    }

    static float decodeFloat(byte data[], int position)
    {
        return Float.intBitsToFloat(decodeFixed32(data, position));
    }

    static int decodeString(byte data[], int position, Registers registers)
        throws InvalidProtocolBufferException
    {
        position = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0)
            throw InvalidProtocolBufferException.negativeSize();
        if(length == 0)
        {
            registers.object1 = "";
            return position;
        } else
        {
            registers.object1 = new String(data, position, length, Internal.UTF_8);
            return position + length;
        }
    }

    static int decodeStringRequireUtf8(byte data[], int position, Registers registers)
        throws InvalidProtocolBufferException
    {
        position = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0)
            throw InvalidProtocolBufferException.negativeSize();
        if(length == 0)
        {
            registers.object1 = "";
            return position;
        } else
        {
            registers.object1 = Utf8.decodeUtf8(data, position, length);
            return position + length;
        }
    }

    static int decodeBytes(byte data[], int position, Registers registers)
        throws InvalidProtocolBufferException
    {
        position = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0)
            throw InvalidProtocolBufferException.negativeSize();
        if(length > data.length - position)
            throw InvalidProtocolBufferException.truncatedMessage();
        if(length == 0)
        {
            registers.object1 = ByteString.EMPTY;
            return position;
        } else
        {
            registers.object1 = ByteString.copyFrom(data, position, length);
            return position + length;
        }
    }

    static int decodeMessageField(Schema schema, byte data[], int position, int limit, Registers registers)
        throws IOException
    {
        Object msg = schema.newInstance();
        int offset = mergeMessageField(msg, schema, data, position, limit, registers);
        schema.makeImmutable(msg);
        registers.object1 = msg;
        return offset;
    }

    static int decodeGroupField(Schema schema, byte data[], int position, int limit, int endGroup, Registers registers)
        throws IOException
    {
        Object msg = schema.newInstance();
        int offset = mergeGroupField(msg, schema, data, position, limit, endGroup, registers);
        schema.makeImmutable(msg);
        registers.object1 = msg;
        return offset;
    }

    static int mergeMessageField(Object msg, Schema schema, byte data[], int position, int limit, Registers registers)
        throws IOException
    {
        int length = data[position++];
        if(length < 0)
        {
            position = decodeVarint32(length, data, position, registers);
            length = registers.int1;
        }
        if(length < 0 || length > limit - position)
        {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else
        {
            schema.mergeFrom(msg, data, position, position + length, registers);
            registers.object1 = msg;
            return position + length;
        }
    }

    static int mergeGroupField(Object msg, Schema schema, byte data[], int position, int limit, int endGroup, Registers registers)
        throws IOException
    {
        MessageSchema messageSchema = (MessageSchema)schema;
        int endPosition = messageSchema.parseProto2Message(msg, data, position, limit, endGroup, registers);
        registers.object1 = msg;
        return endPosition;
    }

    static int decodeVarint32List(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        IntArrayList output = (IntArrayList)list;
        position = decodeVarint32(data, position, registers);
        output.addInt(registers.int1);
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint32(data, nextPosition, registers);
            output.addInt(registers.int1);
        } while(true);
        return position;
    }

    static int decodeVarint64List(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        LongArrayList output = (LongArrayList)list;
        position = decodeVarint64(data, position, registers);
        output.addLong(registers.long1);
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint64(data, nextPosition, registers);
            output.addLong(registers.long1);
        } while(true);
        return position;
    }

    static int decodeFixed32List(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        IntArrayList output = (IntArrayList)list;
        output.addInt(decodeFixed32(data, position));
        position += 4;
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            output.addInt(decodeFixed32(data, nextPosition));
            position = nextPosition + 4;
        } while(true);
        return position;
    }

    static int decodeFixed64List(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        LongArrayList output = (LongArrayList)list;
        output.addLong(decodeFixed64(data, position));
        position += 8;
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            output.addLong(decodeFixed64(data, nextPosition));
            position = nextPosition + 8;
        } while(true);
        return position;
    }

    static int decodeFloatList(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        FloatArrayList output = (FloatArrayList)list;
        output.addFloat(decodeFloat(data, position));
        position += 4;
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            output.addFloat(decodeFloat(data, nextPosition));
            position = nextPosition + 4;
        } while(true);
        return position;
    }

    static int decodeDoubleList(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        DoubleArrayList output = (DoubleArrayList)list;
        output.addDouble(decodeDouble(data, position));
        position += 8;
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            output.addDouble(decodeDouble(data, nextPosition));
            position = nextPosition + 8;
        } while(true);
        return position;
    }

    static int decodeBoolList(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        BooleanArrayList output = (BooleanArrayList)list;
        position = decodeVarint64(data, position, registers);
        output.addBoolean(registers.long1 != 0L);
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint64(data, nextPosition, registers);
            output.addBoolean(registers.long1 != 0L);
        } while(true);
        return position;
    }

    static int decodeSInt32List(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        IntArrayList output = (IntArrayList)list;
        position = decodeVarint32(data, position, registers);
        output.addInt(CodedInputStream.decodeZigZag32(registers.int1));
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint32(data, nextPosition, registers);
            output.addInt(CodedInputStream.decodeZigZag32(registers.int1));
        } while(true);
        return position;
    }

    static int decodeSInt64List(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
    {
        LongArrayList output = (LongArrayList)list;
        position = decodeVarint64(data, position, registers);
        output.addLong(CodedInputStream.decodeZigZag64(registers.long1));
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint64(data, nextPosition, registers);
            output.addLong(CodedInputStream.decodeZigZag64(registers.long1));
        } while(true);
        return position;
    }

    static int decodePackedVarint32List(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        IntArrayList output = (IntArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit;)
        {
            position = decodeVarint32(data, position, registers);
            output.addInt(registers.int1);
        }

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedVarint64List(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        LongArrayList output = (LongArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit;)
        {
            position = decodeVarint64(data, position, registers);
            output.addLong(registers.long1);
        }

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedFixed32List(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        IntArrayList output = (IntArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit; position += 4)
            output.addInt(decodeFixed32(data, position));

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedFixed64List(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        LongArrayList output = (LongArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit; position += 8)
            output.addLong(decodeFixed64(data, position));

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedFloatList(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        FloatArrayList output = (FloatArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit; position += 4)
            output.addFloat(decodeFloat(data, position));

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedDoubleList(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        DoubleArrayList output = (DoubleArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit; position += 8)
            output.addDouble(decodeDouble(data, position));

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedBoolList(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        BooleanArrayList output = (BooleanArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit;)
        {
            position = decodeVarint64(data, position, registers);
            output.addBoolean(registers.long1 != 0L);
        }

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedSInt32List(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        IntArrayList output = (IntArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit;)
        {
            position = decodeVarint32(data, position, registers);
            output.addInt(CodedInputStream.decodeZigZag32(registers.int1));
        }

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodePackedSInt64List(byte data[], int position, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        LongArrayList output = (LongArrayList)list;
        position = decodeVarint32(data, position, registers);
        int fieldLimit;
        for(fieldLimit = position + registers.int1; position < fieldLimit;)
        {
            position = decodeVarint64(data, position, registers);
            output.addLong(CodedInputStream.decodeZigZag64(registers.long1));
        }

        if(position != fieldLimit)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return position;
    }

    static int decodeStringList(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
        throws InvalidProtocolBufferException
    {
        Internal.ProtobufList output = list;
        position = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0)
            throw InvalidProtocolBufferException.negativeSize();
        if(length == 0)
        {
            output.add("");
        } else
        {
            String value = new String(data, position, length, Internal.UTF_8);
            output.add(value);
            position += length;
        }
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint32(data, nextPosition, registers);
            int nextLength = registers.int1;
            if(nextLength < 0)
                throw InvalidProtocolBufferException.negativeSize();
            if(nextLength == 0)
            {
                output.add("");
            } else
            {
                String value = new String(data, position, nextLength, Internal.UTF_8);
                output.add(value);
                position += nextLength;
            }
        } while(true);
        return position;
    }

    static int decodeStringListRequireUtf8(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
        throws InvalidProtocolBufferException
    {
        Internal.ProtobufList output = list;
        position = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0)
            throw InvalidProtocolBufferException.negativeSize();
        if(length == 0)
        {
            output.add("");
        } else
        {
            if(!Utf8.isValidUtf8(data, position, position + length))
                throw InvalidProtocolBufferException.invalidUtf8();
            String value = new String(data, position, length, Internal.UTF_8);
            output.add(value);
            position += length;
        }
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint32(data, nextPosition, registers);
            int nextLength = registers.int1;
            if(nextLength < 0)
                throw InvalidProtocolBufferException.negativeSize();
            if(nextLength == 0)
            {
                output.add("");
            } else
            {
                if(!Utf8.isValidUtf8(data, position, position + nextLength))
                    throw InvalidProtocolBufferException.invalidUtf8();
                String value = new String(data, position, nextLength, Internal.UTF_8);
                output.add(value);
                position += nextLength;
            }
        } while(true);
        return position;
    }

    static int decodeBytesList(int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
        throws InvalidProtocolBufferException
    {
        Internal.ProtobufList output = list;
        position = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0)
            throw InvalidProtocolBufferException.negativeSize();
        if(length > data.length - position)
            throw InvalidProtocolBufferException.truncatedMessage();
        if(length == 0)
        {
            output.add(ByteString.EMPTY);
        } else
        {
            output.add(ByteString.copyFrom(data, position, length));
            position += length;
        }
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeVarint32(data, nextPosition, registers);
            int nextLength = registers.int1;
            if(nextLength < 0)
                throw InvalidProtocolBufferException.negativeSize();
            if(nextLength > data.length - position)
                throw InvalidProtocolBufferException.truncatedMessage();
            if(nextLength == 0)
            {
                output.add(ByteString.EMPTY);
            } else
            {
                output.add(ByteString.copyFrom(data, position, nextLength));
                position += nextLength;
            }
        } while(true);
        return position;
    }

    static int decodeMessageList(Schema schema, int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        Internal.ProtobufList output = list;
        position = decodeMessageField(schema, data, position, limit, registers);
        output.add(registers.object1);
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeMessageField(schema, data, nextPosition, limit, registers);
            output.add(registers.object1);
        } while(true);
        return position;
    }

    static int decodeGroupList(Schema schema, int tag, byte data[], int position, int limit, Internal.ProtobufList list, Registers registers)
        throws IOException
    {
        Internal.ProtobufList output = list;
        int endgroup = tag & -8 | 4;
        position = decodeGroupField(schema, data, position, limit, endgroup, registers);
        output.add(registers.object1);
        do
        {
            if(position >= limit)
                break;
            int nextPosition = decodeVarint32(data, position, registers);
            if(tag != registers.int1)
                break;
            position = decodeGroupField(schema, data, nextPosition, limit, endgroup, registers);
            output.add(registers.object1);
        } while(true);
        return position;
    }

    static int decodeExtensionOrUnknownField(int tag, byte data[], int position, int limit, Object message, MessageLite defaultInstance, UnknownFieldSchema unknownFieldSchema, Registers registers)
        throws IOException
    {
        int number = tag >>> 3;
        GeneratedMessageLite.GeneratedExtension extension = registers.extensionRegistry.findLiteExtensionByNumber(defaultInstance, number);
        if(extension == null)
        {
            return decodeUnknownField(tag, data, position, limit, MessageSchema.getMutableUnknownFields(message), registers);
        } else
        {
            FieldSet unused = ((GeneratedMessageLite.ExtendableMessage)message).ensureExtensionsAreMutable();
            return decodeExtension(tag, data, position, limit, (GeneratedMessageLite.ExtendableMessage)message, extension, unknownFieldSchema, registers);
        }
    }

    static int decodeExtension(int tag, byte data[], int position, int limit, GeneratedMessageLite.ExtendableMessage message, GeneratedMessageLite.GeneratedExtension extension, UnknownFieldSchema unknownFieldSchema, Registers registers)
        throws IOException
    {
        FieldSet extensions = message.extensions;
        int fieldNumber = tag >>> 3;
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
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 11;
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
            switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[extension.getLiteType().ordinal()])
            {
            case 1: // '\001'
            {
                DoubleArrayList list = new DoubleArrayList();
                position = decodePackedDoubleList(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 2: // '\002'
            {
                FloatArrayList list = new FloatArrayList();
                position = decodePackedFloatList(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 3: // '\003'
            case 4: // '\004'
            {
                LongArrayList list = new LongArrayList();
                position = decodePackedVarint64List(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 5: // '\005'
            case 6: // '\006'
            {
                IntArrayList list = new IntArrayList();
                position = decodePackedVarint32List(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 7: // '\007'
            case 8: // '\b'
            {
                LongArrayList list = new LongArrayList();
                position = decodePackedFixed64List(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 9: // '\t'
            case 10: // '\n'
            {
                IntArrayList list = new IntArrayList();
                position = decodePackedFixed32List(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 11: // '\013'
            {
                BooleanArrayList list = new BooleanArrayList();
                position = decodePackedBoolList(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 12: // '\f'
            {
                IntArrayList list = new IntArrayList();
                position = decodePackedSInt32List(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 13: // '\r'
            {
                LongArrayList list = new LongArrayList();
                position = decodePackedSInt64List(data, position, list, registers);
                extensions.setField(extension.descriptor, list);
                break;
            }

            case 14: // '\016'
            {
                IntArrayList list = new IntArrayList();
                position = decodePackedVarint32List(data, position, list, registers);
                SchemaUtil.filterUnknownEnumList(message, fieldNumber, list, extension.descriptor.getEnumType(), null, unknownFieldSchema);
                extensions.setField(extension.descriptor, list);
                break;
            }

            default:
            {
                throw new IllegalStateException((new StringBuilder()).append("Type cannot be packed: ").append(extension.descriptor.getLiteType()).toString());
            }
            }
        } else
        {
            Object value = null;
            if(extension.getLiteType() == WireFormat.FieldType.ENUM)
            {
                position = decodeVarint32(data, position, registers);
                Object enumValue = extension.descriptor.getEnumType().findValueByNumber(registers.int1);
                if(enumValue == null)
                {
                    SchemaUtil.storeUnknownEnum(message, fieldNumber, registers.int1, null, unknownFieldSchema);
                    return position;
                }
                value = Integer.valueOf(registers.int1);
            } else
            {
                switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[extension.getLiteType().ordinal()])
                {
                default:
                    break;

                case 1: // '\001'
                {
                    value = Double.valueOf(decodeDouble(data, position));
                    position += 8;
                    break;
                }

                case 2: // '\002'
                {
                    value = Float.valueOf(decodeFloat(data, position));
                    position += 4;
                    break;
                }

                case 3: // '\003'
                case 4: // '\004'
                {
                    position = decodeVarint64(data, position, registers);
                    value = Long.valueOf(registers.long1);
                    break;
                }

                case 5: // '\005'
                case 6: // '\006'
                {
                    position = decodeVarint32(data, position, registers);
                    value = Integer.valueOf(registers.int1);
                    break;
                }

                case 7: // '\007'
                case 8: // '\b'
                {
                    value = Long.valueOf(decodeFixed64(data, position));
                    position += 8;
                    break;
                }

                case 9: // '\t'
                case 10: // '\n'
                {
                    value = Integer.valueOf(decodeFixed32(data, position));
                    position += 4;
                    break;
                }

                case 11: // '\013'
                {
                    position = decodeVarint64(data, position, registers);
                    value = Boolean.valueOf(registers.long1 != 0L);
                    break;
                }

                case 15: // '\017'
                {
                    position = decodeBytes(data, position, registers);
                    value = registers.object1;
                    break;
                }

                case 12: // '\f'
                {
                    position = decodeVarint32(data, position, registers);
                    value = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                    break;
                }

                case 13: // '\r'
                {
                    position = decodeVarint64(data, position, registers);
                    value = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                    break;
                }

                case 16: // '\020'
                {
                    position = decodeString(data, position, registers);
                    value = registers.object1;
                    break;
                }

                case 17: // '\021'
                {
                    int endTag = fieldNumber << 3 | 4;
                    Schema fieldSchema = Protobuf.getInstance().schemaFor(extension.getMessageDefaultInstance().getClass());
                    if(extension.isRepeated())
                    {
                        position = decodeGroupField(fieldSchema, data, position, limit, endTag, registers);
                        extensions.addRepeatedField(extension.descriptor, registers.object1);
                    } else
                    {
                        Object oldValue = extensions.getField(extension.descriptor);
                        if(oldValue == null)
                        {
                            oldValue = fieldSchema.newInstance();
                            extensions.setField(extension.descriptor, oldValue);
                        }
                        position = mergeGroupField(oldValue, fieldSchema, data, position, limit, endTag, registers);
                    }
                    return position;
                }

                case 18: // '\022'
                {
                    Schema fieldSchema = Protobuf.getInstance().schemaFor(extension.getMessageDefaultInstance().getClass());
                    if(extension.isRepeated())
                    {
                        position = decodeMessageField(fieldSchema, data, position, limit, registers);
                        extensions.addRepeatedField(extension.descriptor, registers.object1);
                    } else
                    {
                        Object oldValue = extensions.getField(extension.descriptor);
                        if(oldValue == null)
                        {
                            oldValue = fieldSchema.newInstance();
                            extensions.setField(extension.descriptor, oldValue);
                        }
                        position = mergeMessageField(oldValue, fieldSchema, data, position, limit, registers);
                    }
                    return position;
                }

                case 14: // '\016'
                {
                    throw new IllegalStateException("Shouldn't reach here.");
                }
                }
            }
            if(extension.isRepeated())
                extensions.addRepeatedField(extension.descriptor, value);
            else
                extensions.setField(extension.descriptor, value);
        }
        return position;
    }

    static int decodeUnknownField(int tag, byte data[], int position, int limit, UnknownFieldSetLite unknownFields, Registers registers)
        throws InvalidProtocolBufferException
    {
        if(WireFormat.getTagFieldNumber(tag) == 0)
            throw InvalidProtocolBufferException.invalidTag();
        switch(WireFormat.getTagWireType(tag))
        {
        case 0: // '\0'
            position = decodeVarint64(data, position, registers);
            unknownFields.storeField(tag, Long.valueOf(registers.long1));
            return position;

        case 5: // '\005'
            unknownFields.storeField(tag, Integer.valueOf(decodeFixed32(data, position)));
            return position + 4;

        case 1: // '\001'
            unknownFields.storeField(tag, Long.valueOf(decodeFixed64(data, position)));
            return position + 8;

        case 2: // '\002'
            position = decodeVarint32(data, position, registers);
            int length = registers.int1;
            if(length < 0)
                throw InvalidProtocolBufferException.negativeSize();
            if(length > data.length - position)
                throw InvalidProtocolBufferException.truncatedMessage();
            if(length == 0)
                unknownFields.storeField(tag, ByteString.EMPTY);
            else
                unknownFields.storeField(tag, ByteString.copyFrom(data, position, length));
            return position + length;

        case 3: // '\003'
            UnknownFieldSetLite child = UnknownFieldSetLite.newInstance();
            int endGroup = tag & -8 | 4;
            int lastTag = 0;
            do
            {
                if(position >= limit)
                    break;
                position = decodeVarint32(data, position, registers);
                lastTag = registers.int1;
                if(lastTag == endGroup)
                    break;
                position = decodeUnknownField(lastTag, data, position, limit, child, registers);
            } while(true);
            if(position > limit || lastTag != endGroup)
            {
                throw InvalidProtocolBufferException.parseFailure();
            } else
            {
                unknownFields.storeField(tag, child);
                return position;
            }

        case 4: // '\004'
        default:
            throw InvalidProtocolBufferException.invalidTag();
        }
    }

    static int skipField(int tag, byte data[], int position, int limit, Registers registers)
        throws InvalidProtocolBufferException
    {
        if(WireFormat.getTagFieldNumber(tag) == 0)
            throw InvalidProtocolBufferException.invalidTag();
        switch(WireFormat.getTagWireType(tag))
        {
        case 0: // '\0'
            position = decodeVarint64(data, position, registers);
            return position;

        case 5: // '\005'
            return position + 4;

        case 1: // '\001'
            return position + 8;

        case 2: // '\002'
            position = decodeVarint32(data, position, registers);
            return position + registers.int1;

        case 3: // '\003'
            int endGroup = tag & -8 | 4;
            int lastTag = 0;
            do
            {
                if(position >= limit)
                    break;
                position = decodeVarint32(data, position, registers);
                lastTag = registers.int1;
                if(lastTag == endGroup)
                    break;
                position = skipField(lastTag, data, position, limit, registers);
            } while(true);
            if(position > limit || lastTag != endGroup)
                throw InvalidProtocolBufferException.parseFailure();
            else
                return position;

        case 4: // '\004'
        default:
            throw InvalidProtocolBufferException.invalidTag();
        }
    }
}
