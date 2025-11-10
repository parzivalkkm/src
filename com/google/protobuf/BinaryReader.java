// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryReader.java

package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            WireFormat, Reader, DoubleArrayList, FloatArrayList, 
//            LongArrayList, IntArrayList, BooleanArrayList, LazyStringList, 
//            InvalidProtocolBufferException, ByteString, ExtensionRegistryLite, Utf8, 
//            Internal, Protobuf, Schema, CodedInputStream, 
//            MapEntryLite

abstract class BinaryReader
    implements Reader
{
    private static final class SafeHeapReader extends BinaryReader
    {

        private boolean isAtEnd()
        {
            return pos == limit;
        }

        public int getTotalBytesRead()
        {
            return pos - initialPos;
        }

        public int getFieldNumber()
            throws IOException
        {
            if(isAtEnd())
                return 0x7fffffff;
            tag = readVarint32();
            if(tag == endGroupTag)
                return 0x7fffffff;
            else
                return WireFormat.getTagFieldNumber(tag);
        }

        public int getTag()
        {
            return tag;
        }

        public boolean skipField()
            throws IOException
        {
            if(isAtEnd() || tag == endGroupTag)
                return false;
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                skipVarint();
                return true;

            case 1: // '\001'
                skipBytes(8);
                return true;

            case 2: // '\002'
                skipBytes(readVarint32());
                return true;

            case 5: // '\005'
                skipBytes(4);
                return true;

            case 3: // '\003'
                skipGroup();
                return true;

            case 4: // '\004'
            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        public double readDouble()
            throws IOException
        {
            requireWireType(1);
            return Double.longBitsToDouble(readLittleEndian64());
        }

        public float readFloat()
            throws IOException
        {
            requireWireType(5);
            return Float.intBitsToFloat(readLittleEndian32());
        }

        public long readUInt64()
            throws IOException
        {
            requireWireType(0);
            return readVarint64();
        }

        public long readInt64()
            throws IOException
        {
            requireWireType(0);
            return readVarint64();
        }

        public int readInt32()
            throws IOException
        {
            requireWireType(0);
            return readVarint32();
        }

        public long readFixed64()
            throws IOException
        {
            requireWireType(1);
            return readLittleEndian64();
        }

        public int readFixed32()
            throws IOException
        {
            requireWireType(5);
            return readLittleEndian32();
        }

        public boolean readBool()
            throws IOException
        {
            requireWireType(0);
            return readVarint32() != 0;
        }

        public String readString()
            throws IOException
        {
            return readStringInternal(false);
        }

        public String readStringRequireUtf8()
            throws IOException
        {
            return readStringInternal(true);
        }

        public String readStringInternal(boolean requireUtf8)
            throws IOException
        {
            requireWireType(2);
            int size = readVarint32();
            if(size == 0)
                return "";
            requireBytes(size);
            if(requireUtf8 && !Utf8.isValidUtf8(buffer, pos, pos + size))
            {
                throw InvalidProtocolBufferException.invalidUtf8();
            } else
            {
                String result = new String(buffer, pos, size, Internal.UTF_8);
                pos += size;
                return result;
            }
        }

        public Object readMessage(Class clazz, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            requireWireType(2);
            return readMessage(Protobuf.getInstance().schemaFor(clazz), extensionRegistry);
        }

        public Object readMessageBySchemaWithCheck(Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            requireWireType(2);
            return readMessage(schema, extensionRegistry);
        }

        private Object readMessage(Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            Object newInstance = schema.newInstance();
            mergeMessageField(newInstance, schema, extensionRegistry);
            schema.makeImmutable(newInstance);
            return newInstance;
        }

        public void mergeMessageField(Object target, Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int prevLimit;
            int newLimit;
            int size = readVarint32();
            requireBytes(size);
            prevLimit = limit;
            newLimit = pos + size;
            limit = newLimit;
            schema.mergeFrom(target, this, extensionRegistry);
            if(pos != newLimit)
                throw InvalidProtocolBufferException.parseFailure();
            limit = prevLimit;
            break MISSING_BLOCK_LABEL_75;
            Exception exception;
            exception;
            limit = prevLimit;
            throw exception;
        }

        /**
         * @deprecated Method readGroup is deprecated
         */

        public Object readGroup(Class clazz, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            requireWireType(3);
            return readGroup(Protobuf.getInstance().schemaFor(clazz), extensionRegistry);
        }

        /**
         * @deprecated Method readGroupBySchemaWithCheck is deprecated
         */

        public Object readGroupBySchemaWithCheck(Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            requireWireType(3);
            return readGroup(schema, extensionRegistry);
        }

        private Object readGroup(Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            Object newInstance = schema.newInstance();
            mergeGroupField(newInstance, schema, extensionRegistry);
            schema.makeImmutable(newInstance);
            return newInstance;
        }

        public void mergeGroupField(Object target, Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int prevEndGroupTag;
            prevEndGroupTag = endGroupTag;
            endGroupTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
            schema.mergeFrom(target, this, extensionRegistry);
            if(tag != endGroupTag)
                throw InvalidProtocolBufferException.parseFailure();
            endGroupTag = prevEndGroupTag;
            break MISSING_BLOCK_LABEL_65;
            Exception exception;
            exception;
            endGroupTag = prevEndGroupTag;
            throw exception;
        }

        public ByteString readBytes()
            throws IOException
        {
            requireWireType(2);
            int size = readVarint32();
            if(size == 0)
            {
                return ByteString.EMPTY;
            } else
            {
                requireBytes(size);
                ByteString bytes = bufferIsImmutable ? ByteString.wrap(buffer, pos, size) : ByteString.copyFrom(buffer, pos, size);
                pos += size;
                return bytes;
            }
        }

        public int readUInt32()
            throws IOException
        {
            requireWireType(0);
            return readVarint32();
        }

        public int readEnum()
            throws IOException
        {
            requireWireType(0);
            return readVarint32();
        }

        public int readSFixed32()
            throws IOException
        {
            requireWireType(5);
            return readLittleEndian32();
        }

        public long readSFixed64()
            throws IOException
        {
            requireWireType(1);
            return readLittleEndian64();
        }

        public int readSInt32()
            throws IOException
        {
            requireWireType(0);
            return CodedInputStream.decodeZigZag32(readVarint32());
        }

        public long readSInt64()
            throws IOException
        {
            requireWireType(0);
            return CodedInputStream.decodeZigZag64(readVarint64());
        }

        public void readDoubleList(List target)
            throws IOException
        {
            if(target instanceof DoubleArrayList)
            {
                DoubleArrayList plist = (DoubleArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed64Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addDouble(Double.longBitsToDouble(readLittleEndian64_NoCheck()));

                    break;

                case 1: // '\001'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addDouble(readDouble());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed64Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Double.valueOf(Double.longBitsToDouble(readLittleEndian64_NoCheck())));

                    break;

                case 1: // '\001'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Double.valueOf(readDouble()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readFloatList(List target)
            throws IOException
        {
            if(target instanceof FloatArrayList)
            {
                FloatArrayList plist = (FloatArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addFloat(Float.intBitsToFloat(readLittleEndian32_NoCheck()));

                    break;

                case 5: // '\005'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addFloat(readFloat());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Float.valueOf(Float.intBitsToFloat(readLittleEndian32_NoCheck())));

                    break;

                case 5: // '\005'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Float.valueOf(readFloat()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readUInt64List(List target)
            throws IOException
        {
            if(target instanceof LongArrayList)
            {
                LongArrayList plist = (LongArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addLong(readVarint64());

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addLong(readUInt64());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Long.valueOf(readVarint64()));

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Long.valueOf(readUInt64()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readInt64List(List target)
            throws IOException
        {
            if(target instanceof LongArrayList)
            {
                LongArrayList plist = (LongArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addLong(readVarint64());

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addLong(readInt64());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Long.valueOf(readVarint64()));

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Long.valueOf(readInt64()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readInt32List(List target)
            throws IOException
        {
            if(target instanceof IntArrayList)
            {
                IntArrayList plist = (IntArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addInt(readVarint32());

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addInt(readInt32());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Integer.valueOf(readVarint32()));

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Integer.valueOf(readInt32()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readFixed64List(List target)
            throws IOException
        {
            if(target instanceof LongArrayList)
            {
                LongArrayList plist = (LongArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed64Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addLong(readLittleEndian64_NoCheck());

                    break;

                case 1: // '\001'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addLong(readFixed64());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed64Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Long.valueOf(readLittleEndian64_NoCheck()));

                    break;

                case 1: // '\001'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Long.valueOf(readFixed64()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readFixed32List(List target)
            throws IOException
        {
            if(target instanceof IntArrayList)
            {
                IntArrayList plist = (IntArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addInt(readLittleEndian32_NoCheck());

                    break;

                case 5: // '\005'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addInt(readFixed32());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Integer.valueOf(readLittleEndian32_NoCheck()));

                    break;

                case 5: // '\005'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Integer.valueOf(readFixed32()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readBoolList(List target)
            throws IOException
        {
            if(target instanceof BooleanArrayList)
            {
                BooleanArrayList plist = (BooleanArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addBoolean(readVarint32() != 0);

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addBoolean(readBool());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    int fieldEndPos;
                    for(fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Boolean.valueOf(readVarint32() != 0));

                    requirePosition(fieldEndPos);
                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Boolean.valueOf(readBool()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readStringList(List target)
            throws IOException
        {
            readStringListInternal(target, false);
        }

        public void readStringListRequireUtf8(List target)
            throws IOException
        {
            readStringListInternal(target, true);
        }

        public void readStringListInternal(List target, boolean requireUtf8)
            throws IOException
        {
            if(WireFormat.getTagWireType(tag) != 2)
                throw InvalidProtocolBufferException.invalidWireType();
            if((target instanceof LazyStringList) && !requireUtf8)
            {
                LazyStringList lazyList = (LazyStringList)target;
                int prevPos;
                int nextTag;
                do
                {
                    lazyList.add(readBytes());
                    if(isAtEnd())
                        return;
                    prevPos = pos;
                    nextTag = readVarint32();
                } while(nextTag == tag);
                pos = prevPos;
                return;
            }
            int prevPos;
            int nextTag;
            do
            {
                target.add(readStringInternal(requireUtf8));
                if(isAtEnd())
                    return;
                prevPos = pos;
                nextTag = readVarint32();
            } while(nextTag == tag);
            pos = prevPos;
        }

        public void readMessageList(List target, Class targetType, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            Schema schema = Protobuf.getInstance().schemaFor(targetType);
            readMessageList(target, schema, extensionRegistry);
        }

        public void readMessageList(List target, Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            if(WireFormat.getTagWireType(tag) != 2)
                throw InvalidProtocolBufferException.invalidWireType();
            int listTag = tag;
            int prevPos;
            int nextTag;
            do
            {
                target.add(readMessage(schema, extensionRegistry));
                if(isAtEnd())
                    return;
                prevPos = pos;
                nextTag = readVarint32();
            } while(nextTag == listTag);
            pos = prevPos;
        }

        /**
         * @deprecated Method readGroupList is deprecated
         */

        public void readGroupList(List target, Class targetType, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            Schema schema = Protobuf.getInstance().schemaFor(targetType);
            readGroupList(target, schema, extensionRegistry);
        }

        /**
         * @deprecated Method readGroupList is deprecated
         */

        public void readGroupList(List target, Schema schema, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            if(WireFormat.getTagWireType(tag) != 3)
                throw InvalidProtocolBufferException.invalidWireType();
            int listTag = tag;
            int prevPos;
            int nextTag;
            do
            {
                target.add(readGroup(schema, extensionRegistry));
                if(isAtEnd())
                    return;
                prevPos = pos;
                nextTag = readVarint32();
            } while(nextTag == listTag);
            pos = prevPos;
        }

        public void readBytesList(List target)
            throws IOException
        {
            if(WireFormat.getTagWireType(tag) != 2)
                throw InvalidProtocolBufferException.invalidWireType();
            int prevPos;
            int nextTag;
            do
            {
                target.add(readBytes());
                if(isAtEnd())
                    return;
                prevPos = pos;
                nextTag = readVarint32();
            } while(nextTag == tag);
            pos = prevPos;
        }

        public void readUInt32List(List target)
            throws IOException
        {
            if(target instanceof IntArrayList)
            {
                IntArrayList plist = (IntArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addInt(readVarint32());

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addInt(readUInt32());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Integer.valueOf(readVarint32()));

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Integer.valueOf(readUInt32()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readEnumList(List target)
            throws IOException
        {
            if(target instanceof IntArrayList)
            {
                IntArrayList plist = (IntArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addInt(readVarint32());

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addInt(readEnum());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Integer.valueOf(readVarint32()));

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Integer.valueOf(readEnum()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readSFixed32List(List target)
            throws IOException
        {
            if(target instanceof IntArrayList)
            {
                IntArrayList plist = (IntArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addInt(readLittleEndian32_NoCheck());

                    break;

                case 5: // '\005'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addInt(readSFixed32());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Integer.valueOf(readLittleEndian32_NoCheck()));

                    break;

                case 5: // '\005'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Integer.valueOf(readSFixed32()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readSFixed64List(List target)
            throws IOException
        {
            if(target instanceof LongArrayList)
            {
                LongArrayList plist = (LongArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed64Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addLong(readLittleEndian64_NoCheck());

                    break;

                case 1: // '\001'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addLong(readSFixed64());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    verifyPackedFixed64Length(bytes);
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Long.valueOf(readLittleEndian64_NoCheck()));

                    break;

                case 1: // '\001'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Long.valueOf(readSFixed64()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readSInt32List(List target)
            throws IOException
        {
            if(target instanceof IntArrayList)
            {
                IntArrayList plist = (IntArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addInt(CodedInputStream.decodeZigZag32(readVarint32()));

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addInt(readSInt32());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Integer.valueOf(CodedInputStream.decodeZigZag32(readVarint32())));

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Integer.valueOf(readSInt32()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readSInt64List(List target)
            throws IOException
        {
            if(target instanceof LongArrayList)
            {
                LongArrayList plist = (LongArrayList)target;
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        plist.addLong(CodedInputStream.decodeZigZag64(readVarint64()));

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        plist.addLong(readSInt64());
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            } else
            {
                switch(WireFormat.getTagWireType(tag))
                {
                case 2: // '\002'
                    int bytes = readVarint32();
                    for(int fieldEndPos = pos + bytes; pos < fieldEndPos;)
                        target.add(Long.valueOf(CodedInputStream.decodeZigZag64(readVarint64())));

                    break;

                case 0: // '\0'
                    int prevPos;
                    int nextTag;
                    do
                    {
                        target.add(Long.valueOf(readSInt64()));
                        if(isAtEnd())
                            return;
                        prevPos = pos;
                        nextTag = readVarint32();
                    } while(nextTag == tag);
                    pos = prevPos;
                    return;

                default:
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }

        public void readMap(Map target, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int prevLimit;
            requireWireType(2);
            int size = readVarint32();
            requireBytes(size);
            prevLimit = limit;
            int newLimit = pos + size;
            limit = newLimit;
            Object key;
            Object value;
            key = metadata.defaultKey;
            value = metadata.defaultValue;
_L2:
            int number;
            number = getFieldNumber();
            if(number == 0x7fffffff)
                break; /* Loop/switch isn't completed */
            switch(number)
            {
            default:
                continue; /* Loop/switch isn't completed */

            case 1: // '\001'
                key = readField(metadata.keyType, null, null);
                break;

            case 2: // '\002'
                value = readField(metadata.valueType, metadata.defaultValue.getClass(), extensionRegistry);
                break;
            }
            if(true) goto _L2; else goto _L1
_L1:
            break; /* Loop/switch isn't completed */
            if(skipField()) goto _L2; else goto _L3
_L3:
            throw new InvalidProtocolBufferException("Unable to parse map entry.");
            InvalidProtocolBufferException.InvalidWireTypeException ignore;
            ignore;
            if(!skipField())
                throw new InvalidProtocolBufferException("Unable to parse map entry.");
            if(true) goto _L2; else goto _L4
_L4:
            target.put(key, value);
            limit = prevLimit;
            break MISSING_BLOCK_LABEL_205;
            Exception exception;
            exception;
            limit = prevLimit;
            throw exception;
        }

        private Object readField(WireFormat.FieldType fieldType, Class messageType, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            static class _cls1
            {

                static final int $SwitchMap$com$google$protobuf$WireFormat$FieldType[];

                static 
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[WireFormat.FieldType.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError nosuchfielderror12) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError nosuchfielderror13) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError nosuchfielderror14) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 16;
                    }
                    catch(NoSuchFieldError nosuchfielderror15) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 17;
                    }
                    catch(NoSuchFieldError nosuchfielderror16) { }
                }
            }

            switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[fieldType.ordinal()])
            {
            case 1: // '\001'
                return Boolean.valueOf(readBool());

            case 2: // '\002'
                return readBytes();

            case 3: // '\003'
                return Double.valueOf(readDouble());

            case 4: // '\004'
                return Integer.valueOf(readEnum());

            case 5: // '\005'
                return Integer.valueOf(readFixed32());

            case 6: // '\006'
                return Long.valueOf(readFixed64());

            case 7: // '\007'
                return Float.valueOf(readFloat());

            case 8: // '\b'
                return Integer.valueOf(readInt32());

            case 9: // '\t'
                return Long.valueOf(readInt64());

            case 10: // '\n'
                return readMessage(messageType, extensionRegistry);

            case 11: // '\013'
                return Integer.valueOf(readSFixed32());

            case 12: // '\f'
                return Long.valueOf(readSFixed64());

            case 13: // '\r'
                return Integer.valueOf(readSInt32());

            case 14: // '\016'
                return Long.valueOf(readSInt64());

            case 15: // '\017'
                return readStringRequireUtf8();

            case 16: // '\020'
                return Integer.valueOf(readUInt32());

            case 17: // '\021'
                return Long.valueOf(readUInt64());
            }
            throw new RuntimeException("unsupported field type.");
        }

        private int readVarint32()
            throws IOException
        {
            int i = pos;
            if(limit == pos)
                throw InvalidProtocolBufferException.truncatedMessage();
            int x;
            if((x = buffer[i++]) >= 0)
            {
                pos = i;
                return x;
            }
            if(limit - i < 9)
                return (int)readVarint64SlowPath();
            if((x ^= buffer[i++] << 7) < 0)
                x ^= 0xffffff80;
            else
            if((x ^= buffer[i++] << 14) >= 0)
                x ^= 0x3f80;
            else
            if((x ^= buffer[i++] << 21) < 0)
            {
                x ^= 0xffe03f80;
            } else
            {
                int y = buffer[i++];
                x ^= y << 28;
                x ^= 0xfe03f80;
                if(y < 0 && buffer[i++] < 0 && buffer[i++] < 0 && buffer[i++] < 0 && buffer[i++] < 0 && buffer[i++] < 0)
                    throw InvalidProtocolBufferException.malformedVarint();
            }
            pos = i;
            return x;
        }

        public long readVarint64()
            throws IOException
        {
            int i = pos;
            if(limit == i)
                throw InvalidProtocolBufferException.truncatedMessage();
            byte buffer[] = this.buffer;
            int y;
            if((y = buffer[i++]) >= 0)
            {
                pos = i;
                return (long)y;
            }
            if(limit - i < 9)
                return readVarint64SlowPath();
            long x;
            if((y ^= buffer[i++] << 7) < 0)
                x = y ^ 0xffffff80;
            else
            if((y ^= buffer[i++] << 14) >= 0)
                x = y ^ 0x3f80;
            else
            if((y ^= buffer[i++] << 21) < 0)
                x = y ^ 0xffe03f80;
            else
            if((x = (long)y ^ (long)buffer[i++] << 28) >= 0L)
                x ^= 0xfe03f80L;
            else
            if((x ^= (long)buffer[i++] << 35) < 0L)
                x ^= 0xfffffff80fe03f80L;
            else
            if((x ^= (long)buffer[i++] << 42) >= 0L)
                x ^= 0x3f80fe03f80L;
            else
            if((x ^= (long)buffer[i++] << 49) < 0L)
            {
                x ^= 0xfffe03f80fe03f80L;
            } else
            {
                x ^= (long)buffer[i++] << 56;
                x ^= 0xfe03f80fe03f80L;
                if(x < 0L && (long)buffer[i++] < 0L)
                    throw InvalidProtocolBufferException.malformedVarint();
            }
            pos = i;
            return x;
        }

        private long readVarint64SlowPath()
            throws IOException
        {
            long result = 0L;
            for(int shift = 0; shift < 64; shift += 7)
            {
                byte b = readByte();
                result |= (long)(b & 0x7f) << shift;
                if((b & 0x80) == 0)
                    return result;
            }

            throw InvalidProtocolBufferException.malformedVarint();
        }

        private byte readByte()
            throws IOException
        {
            if(pos == limit)
                throw InvalidProtocolBufferException.truncatedMessage();
            else
                return buffer[pos++];
        }

        private int readLittleEndian32()
            throws IOException
        {
            requireBytes(4);
            return readLittleEndian32_NoCheck();
        }

        private long readLittleEndian64()
            throws IOException
        {
            requireBytes(8);
            return readLittleEndian64_NoCheck();
        }

        private int readLittleEndian32_NoCheck()
        {
            int p = pos;
            byte buffer[] = this.buffer;
            pos = p + 4;
            return buffer[p] & 0xff | (buffer[p + 1] & 0xff) << 8 | (buffer[p + 2] & 0xff) << 16 | (buffer[p + 3] & 0xff) << 24;
        }

        private long readLittleEndian64_NoCheck()
        {
            int p = pos;
            byte buffer[] = this.buffer;
            pos = p + 8;
            return (long)buffer[p] & 255L | ((long)buffer[p + 1] & 255L) << 8 | ((long)buffer[p + 2] & 255L) << 16 | ((long)buffer[p + 3] & 255L) << 24 | ((long)buffer[p + 4] & 255L) << 32 | ((long)buffer[p + 5] & 255L) << 40 | ((long)buffer[p + 6] & 255L) << 48 | ((long)buffer[p + 7] & 255L) << 56;
        }

        private void skipVarint()
            throws IOException
        {
            if(limit - pos >= 10)
            {
                byte buffer[] = this.buffer;
                int p = pos;
                for(int i = 0; i < 10; i++)
                    if(buffer[p++] >= 0)
                    {
                        pos = p;
                        return;
                    }

            }
            skipVarintSlowPath();
        }

        private void skipVarintSlowPath()
            throws IOException
        {
            for(int i = 0; i < 10; i++)
                if(readByte() >= 0)
                    return;

            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipBytes(int size)
            throws IOException
        {
            requireBytes(size);
            pos += size;
        }

        private void skipGroup()
            throws IOException
        {
            int prevEndGroupTag = endGroupTag;
            endGroupTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(tag), 4);
            while(getFieldNumber() != 0x7fffffff && skipField()) ;
            if(tag != endGroupTag)
            {
                throw InvalidProtocolBufferException.parseFailure();
            } else
            {
                endGroupTag = prevEndGroupTag;
                return;
            }
        }

        private void requireBytes(int size)
            throws IOException
        {
            if(size < 0 || size > limit - pos)
                throw InvalidProtocolBufferException.truncatedMessage();
            else
                return;
        }

        private void requireWireType(int requiredWireType)
            throws IOException
        {
            if(WireFormat.getTagWireType(tag) != requiredWireType)
                throw InvalidProtocolBufferException.invalidWireType();
            else
                return;
        }

        private void verifyPackedFixed64Length(int bytes)
            throws IOException
        {
            requireBytes(bytes);
            if((bytes & 7) != 0)
                throw InvalidProtocolBufferException.parseFailure();
            else
                return;
        }

        private void verifyPackedFixed32Length(int bytes)
            throws IOException
        {
            requireBytes(bytes);
            if((bytes & 3) != 0)
                throw InvalidProtocolBufferException.parseFailure();
            else
                return;
        }

        private void requirePosition(int expectedPosition)
            throws IOException
        {
            if(pos != expectedPosition)
                throw InvalidProtocolBufferException.truncatedMessage();
            else
                return;
        }

        private final boolean bufferIsImmutable;
        private final byte buffer[];
        private int pos;
        private final int initialPos;
        private int limit;
        private int tag;
        private int endGroupTag;

        public SafeHeapReader(ByteBuffer bytebuf, boolean bufferIsImmutable)
        {
            this.bufferIsImmutable = bufferIsImmutable;
            buffer = bytebuf.array();
            initialPos = pos = bytebuf.arrayOffset() + bytebuf.position();
            limit = bytebuf.arrayOffset() + bytebuf.limit();
        }
    }


    public static BinaryReader newInstance(ByteBuffer buffer, boolean bufferIsImmutable)
    {
        if(buffer.hasArray())
            return new SafeHeapReader(buffer, bufferIsImmutable);
        else
            throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    private BinaryReader()
    {
    }

    public abstract int getTotalBytesRead();

    public boolean shouldDiscardUnknownFields()
    {
        return false;
    }

    BinaryReader(_cls1 x0)
    {
        this();
    }

    private static final int FIXED32_MULTIPLE_MASK = 3;
    private static final int FIXED64_MULTIPLE_MASK = 7;
}
