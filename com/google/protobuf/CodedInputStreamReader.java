// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodedInputStreamReader.java

package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            WireFormat, CodedInputStream, Reader, DoubleArrayList, 
//            FloatArrayList, LongArrayList, IntArrayList, BooleanArrayList, 
//            LazyStringList, InvalidProtocolBufferException, ExtensionRegistryLite, Internal, 
//            Protobuf, Schema, MapEntryLite, ByteString

final class CodedInputStreamReader
    implements Reader
{

    public static CodedInputStreamReader forCodedInput(CodedInputStream input)
    {
        if(input.wrapper != null)
            return input.wrapper;
        else
            return new CodedInputStreamReader(input);
    }

    private CodedInputStreamReader(CodedInputStream input)
    {
        nextTag = 0;
        this.input = (CodedInputStream)Internal.checkNotNull(input, "input");
        this.input.wrapper = this;
    }

    public boolean shouldDiscardUnknownFields()
    {
        return input.shouldDiscardUnknownFields();
    }

    public int getFieldNumber()
        throws IOException
    {
        if(nextTag != 0)
        {
            tag = nextTag;
            nextTag = 0;
        } else
        {
            tag = input.readTag();
        }
        if(tag == 0 || tag == endGroupTag)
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
        if(input.isAtEnd() || tag == endGroupTag)
            return false;
        else
            return input.skipField(tag);
    }

    private void requireWireType(int requiredWireType)
        throws IOException
    {
        if(WireFormat.getTagWireType(tag) != requiredWireType)
            throw InvalidProtocolBufferException.invalidWireType();
        else
            return;
    }

    public double readDouble()
        throws IOException
    {
        requireWireType(1);
        return input.readDouble();
    }

    public float readFloat()
        throws IOException
    {
        requireWireType(5);
        return input.readFloat();
    }

    public long readUInt64()
        throws IOException
    {
        requireWireType(0);
        return input.readUInt64();
    }

    public long readInt64()
        throws IOException
    {
        requireWireType(0);
        return input.readInt64();
    }

    public int readInt32()
        throws IOException
    {
        requireWireType(0);
        return input.readInt32();
    }

    public long readFixed64()
        throws IOException
    {
        requireWireType(1);
        return input.readFixed64();
    }

    public int readFixed32()
        throws IOException
    {
        requireWireType(5);
        return input.readFixed32();
    }

    public boolean readBool()
        throws IOException
    {
        requireWireType(0);
        return input.readBool();
    }

    public String readString()
        throws IOException
    {
        requireWireType(2);
        return input.readString();
    }

    public String readStringRequireUtf8()
        throws IOException
    {
        requireWireType(2);
        return input.readStringRequireUtf8();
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

    public void mergeMessageField(Object target, Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        requireWireType(2);
        mergeMessageFieldInternal(target, schema, extensionRegistry);
    }

    private void mergeMessageFieldInternal(Object target, Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        int size = input.readUInt32();
        if(input.recursionDepth >= input.recursionLimit)
        {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        } else
        {
            int prevLimit = input.pushLimit(size);
            input.recursionDepth++;
            schema.mergeFrom(target, this, extensionRegistry);
            input.checkLastTagWas(0);
            input.recursionDepth--;
            input.popLimit(prevLimit);
            return;
        }
    }

    private Object readMessage(Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        Object newInstance = schema.newInstance();
        mergeMessageFieldInternal(newInstance, schema, extensionRegistry);
        schema.makeImmutable(newInstance);
        return newInstance;
    }

    public void mergeGroupField(Object target, Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        requireWireType(3);
        mergeGroupFieldInternal(target, schema, extensionRegistry);
    }

    private void mergeGroupFieldInternal(Object target, Schema schema, ExtensionRegistryLite extensionRegistry)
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

    private Object readGroup(Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        Object newInstance = schema.newInstance();
        mergeGroupFieldInternal(newInstance, schema, extensionRegistry);
        schema.makeImmutable(newInstance);
        return newInstance;
    }

    public ByteString readBytes()
        throws IOException
    {
        requireWireType(2);
        return input.readBytes();
    }

    public int readUInt32()
        throws IOException
    {
        requireWireType(0);
        return input.readUInt32();
    }

    public int readEnum()
        throws IOException
    {
        requireWireType(0);
        return input.readEnum();
    }

    public int readSFixed32()
        throws IOException
    {
        requireWireType(5);
        return input.readSFixed32();
    }

    public long readSFixed64()
        throws IOException
    {
        requireWireType(1);
        return input.readSFixed64();
    }

    public int readSInt32()
        throws IOException
    {
        requireWireType(0);
        return input.readSInt32();
    }

    public long readSInt64()
        throws IOException
    {
        requireWireType(0);
        return input.readSInt64();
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
                int bytes = input.readUInt32();
                verifyPackedFixed64Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addDouble(input.readDouble());
                while(input.getTotalBytesRead() < endPos);
                break;

            case 1: // '\001'
                int nextTag;
                do
                {
                    plist.addDouble(input.readDouble());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                verifyPackedFixed64Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Double.valueOf(input.readDouble()));
                while(input.getTotalBytesRead() < endPos);
                break;

            case 1: // '\001'
                int nextTag;
                do
                {
                    target.add(Double.valueOf(input.readDouble()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                verifyPackedFixed32Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addFloat(input.readFloat());
                while(input.getTotalBytesRead() < endPos);
                break;

            case 5: // '\005'
                int nextTag;
                do
                {
                    plist.addFloat(input.readFloat());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                verifyPackedFixed32Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Float.valueOf(input.readFloat()));
                while(input.getTotalBytesRead() < endPos);
                break;

            case 5: // '\005'
                int nextTag;
                do
                {
                    target.add(Float.valueOf(input.readFloat()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addLong(input.readUInt64());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addLong(input.readUInt64());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Long.valueOf(input.readUInt64()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Long.valueOf(input.readUInt64()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addLong(input.readInt64());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addLong(input.readInt64());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Long.valueOf(input.readInt64()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Long.valueOf(input.readInt64()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addInt(input.readInt32());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addInt(input.readInt32());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Integer.valueOf(input.readInt32()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Integer.valueOf(input.readInt32()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                verifyPackedFixed64Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addLong(input.readFixed64());
                while(input.getTotalBytesRead() < endPos);
                break;

            case 1: // '\001'
                int nextTag;
                do
                {
                    plist.addLong(input.readFixed64());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                verifyPackedFixed64Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Long.valueOf(input.readFixed64()));
                while(input.getTotalBytesRead() < endPos);
                break;

            case 1: // '\001'
                int nextTag;
                do
                {
                    target.add(Long.valueOf(input.readFixed64()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                verifyPackedFixed32Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addInt(input.readFixed32());
                while(input.getTotalBytesRead() < endPos);
                break;

            case 5: // '\005'
                int nextTag;
                do
                {
                    plist.addInt(input.readFixed32());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                verifyPackedFixed32Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Integer.valueOf(input.readFixed32()));
                while(input.getTotalBytesRead() < endPos);
                break;

            case 5: // '\005'
                int nextTag;
                do
                {
                    target.add(Integer.valueOf(input.readFixed32()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addBoolean(input.readBool());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addBoolean(input.readBool());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Boolean.valueOf(input.readBool()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Boolean.valueOf(input.readBool()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
            int nextTag;
            do
            {
                lazyList.add(readBytes());
                if(input.isAtEnd())
                    return;
                nextTag = input.readTag();
            } while(nextTag == tag);
            this.nextTag = nextTag;
            return;
        }
        int nextTag;
        do
        {
            target.add(requireUtf8 ? ((Object) (readStringRequireUtf8())) : ((Object) (readString())));
            if(input.isAtEnd())
                return;
            nextTag = input.readTag();
        } while(nextTag == tag);
        this.nextTag = nextTag;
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
        int nextTag;
        do
        {
            target.add(readMessage(schema, extensionRegistry));
            if(input.isAtEnd() || this.nextTag != 0)
                return;
            nextTag = input.readTag();
        } while(nextTag == listTag);
        this.nextTag = nextTag;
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
        int nextTag;
        do
        {
            target.add(readGroup(schema, extensionRegistry));
            if(input.isAtEnd() || this.nextTag != 0)
                return;
            nextTag = input.readTag();
        } while(nextTag == listTag);
        this.nextTag = nextTag;
    }

    public void readBytesList(List target)
        throws IOException
    {
        if(WireFormat.getTagWireType(tag) != 2)
            throw InvalidProtocolBufferException.invalidWireType();
        int nextTag;
        do
        {
            target.add(readBytes());
            if(input.isAtEnd())
                return;
            nextTag = input.readTag();
        } while(nextTag == tag);
        this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addInt(input.readUInt32());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addInt(input.readUInt32());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Integer.valueOf(input.readUInt32()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Integer.valueOf(input.readUInt32()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addInt(input.readEnum());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addInt(input.readEnum());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Integer.valueOf(input.readEnum()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Integer.valueOf(input.readEnum()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                verifyPackedFixed32Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addInt(input.readSFixed32());
                while(input.getTotalBytesRead() < endPos);
                break;

            case 5: // '\005'
                int nextTag;
                do
                {
                    plist.addInt(input.readSFixed32());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                verifyPackedFixed32Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Integer.valueOf(input.readSFixed32()));
                while(input.getTotalBytesRead() < endPos);
                break;

            case 5: // '\005'
                int nextTag;
                do
                {
                    target.add(Integer.valueOf(input.readSFixed32()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                verifyPackedFixed64Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addLong(input.readSFixed64());
                while(input.getTotalBytesRead() < endPos);
                break;

            case 1: // '\001'
                int nextTag;
                do
                {
                    plist.addLong(input.readSFixed64());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                verifyPackedFixed64Length(bytes);
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Long.valueOf(input.readSFixed64()));
                while(input.getTotalBytesRead() < endPos);
                break;

            case 1: // '\001'
                int nextTag;
                do
                {
                    target.add(Long.valueOf(input.readSFixed64()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addInt(input.readSInt32());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addInt(input.readSInt32());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Integer.valueOf(input.readSInt32()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Integer.valueOf(input.readSInt32()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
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
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    plist.addLong(input.readSInt64());
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    plist.addLong(input.readSInt64());
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        } else
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 2: // '\002'
                int bytes = input.readUInt32();
                int endPos = input.getTotalBytesRead() + bytes;
                do
                    target.add(Long.valueOf(input.readSInt64()));
                while(input.getTotalBytesRead() < endPos);
                requirePosition(endPos);
                break;

            case 0: // '\0'
                int nextTag;
                do
                {
                    target.add(Long.valueOf(input.readSInt64()));
                    if(input.isAtEnd())
                        return;
                    nextTag = input.readTag();
                } while(nextTag == tag);
                this.nextTag = nextTag;
                return;

            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    private void verifyPackedFixed64Length(int bytes)
        throws IOException
    {
        if((bytes & 7) != 0)
            throw InvalidProtocolBufferException.parseFailure();
        else
            return;
    }

    public void readMap(Map target, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        int prevLimit;
        Object key;
        Object value;
        requireWireType(2);
        int size = input.readUInt32();
        prevLimit = input.pushLimit(size);
        key = metadata.defaultKey;
        value = metadata.defaultValue;
_L2:
        int number;
        number = getFieldNumber();
        if(number == 0x7fffffff || input.isAtEnd())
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
        input.popLimit(prevLimit);
        break MISSING_BLOCK_LABEL_207;
        Exception exception;
        exception;
        input.popLimit(prevLimit);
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
        throw new IllegalArgumentException("unsupported field type.");
    }

    private void verifyPackedFixed32Length(int bytes)
        throws IOException
    {
        if((bytes & 3) != 0)
            throw InvalidProtocolBufferException.parseFailure();
        else
            return;
    }

    private void requirePosition(int expectedPosition)
        throws IOException
    {
        if(input.getTotalBytesRead() != expectedPosition)
            throw InvalidProtocolBufferException.truncatedMessage();
        else
            return;
    }

    private static final int FIXED32_MULTIPLE_MASK = 3;
    private static final int FIXED64_MULTIPLE_MASK = 7;
    private static final int NEXT_TAG_UNSET = 0;
    private final CodedInputStream input;
    private int tag;
    private int endGroupTag;
    private int nextTag;
}
