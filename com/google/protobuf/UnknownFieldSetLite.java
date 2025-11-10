// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownFieldSetLite.java

package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

// Referenced classes of package com.google.protobuf:
//            ByteString, WireFormat, CodedOutputStream, InvalidProtocolBufferException, 
//            Writer, MessageLiteToString, CodedInputStream

public final class UnknownFieldSetLite
{

    public static UnknownFieldSetLite getDefaultInstance()
    {
        return DEFAULT_INSTANCE;
    }

    static UnknownFieldSetLite newInstance()
    {
        return new UnknownFieldSetLite();
    }

    static UnknownFieldSetLite mutableCopyOf(UnknownFieldSetLite first, UnknownFieldSetLite second)
    {
        int count = first.count + second.count;
        int tags[] = Arrays.copyOf(first.tags, count);
        System.arraycopy(second.tags, 0, tags, first.count, second.count);
        Object objects[] = Arrays.copyOf(first.objects, count);
        System.arraycopy(((Object) (second.objects)), 0, ((Object) (objects)), first.count, second.count);
        return new UnknownFieldSetLite(count, tags, objects, true);
    }

    private UnknownFieldSetLite()
    {
        this(0, new int[8], new Object[8], true);
    }

    private UnknownFieldSetLite(int count, int tags[], Object objects[], boolean isMutable)
    {
        memoizedSerializedSize = -1;
        this.count = count;
        this.tags = tags;
        this.objects = objects;
        this.isMutable = isMutable;
    }

    public void makeImmutable()
    {
        isMutable = false;
    }

    void checkMutable()
    {
        if(!isMutable)
            throw new UnsupportedOperationException();
        else
            return;
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        for(int i = 0; i < count; i++)
        {
            int tag = tags[i];
            int fieldNumber = WireFormat.getTagFieldNumber(tag);
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                output.writeUInt64(fieldNumber, ((Long)objects[i]).longValue());
                break;

            case 5: // '\005'
                output.writeFixed32(fieldNumber, ((Integer)objects[i]).intValue());
                break;

            case 1: // '\001'
                output.writeFixed64(fieldNumber, ((Long)objects[i]).longValue());
                break;

            case 2: // '\002'
                output.writeBytes(fieldNumber, (ByteString)objects[i]);
                break;

            case 3: // '\003'
                output.writeTag(fieldNumber, 3);
                ((UnknownFieldSetLite)objects[i]).writeTo(output);
                output.writeTag(fieldNumber, 4);
                break;

            case 4: // '\004'
            default:
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

    }

    public void writeAsMessageSetTo(CodedOutputStream output)
        throws IOException
    {
        for(int i = 0; i < count; i++)
        {
            int fieldNumber = WireFormat.getTagFieldNumber(tags[i]);
            output.writeRawMessageSetExtension(fieldNumber, (ByteString)objects[i]);
        }

    }

    void writeAsMessageSetTo(Writer writer)
        throws IOException
    {
        if(writer.fieldOrder() == Writer.FieldOrder.DESCENDING)
        {
            for(int i = count - 1; i >= 0; i--)
            {
                int fieldNumber = WireFormat.getTagFieldNumber(tags[i]);
                writer.writeMessageSetItem(fieldNumber, objects[i]);
            }

        } else
        {
            for(int i = 0; i < count; i++)
            {
                int fieldNumber = WireFormat.getTagFieldNumber(tags[i]);
                writer.writeMessageSetItem(fieldNumber, objects[i]);
            }

        }
    }

    public void writeTo(Writer writer)
        throws IOException
    {
        if(count == 0)
            return;
        if(writer.fieldOrder() == Writer.FieldOrder.ASCENDING)
        {
            for(int i = 0; i < count; i++)
                writeField(tags[i], objects[i], writer);

        } else
        {
            for(int i = count - 1; i >= 0; i--)
                writeField(tags[i], objects[i], writer);

        }
    }

    private static void writeField(int tag, Object object, Writer writer)
        throws IOException
    {
        int fieldNumber = WireFormat.getTagFieldNumber(tag);
        switch(WireFormat.getTagWireType(tag))
        {
        case 0: // '\0'
            writer.writeInt64(fieldNumber, ((Long)object).longValue());
            break;

        case 5: // '\005'
            writer.writeFixed32(fieldNumber, ((Integer)object).intValue());
            break;

        case 1: // '\001'
            writer.writeFixed64(fieldNumber, ((Long)object).longValue());
            break;

        case 2: // '\002'
            writer.writeBytes(fieldNumber, (ByteString)object);
            break;

        case 3: // '\003'
            if(writer.fieldOrder() == Writer.FieldOrder.ASCENDING)
            {
                writer.writeStartGroup(fieldNumber);
                ((UnknownFieldSetLite)object).writeTo(writer);
                writer.writeEndGroup(fieldNumber);
            } else
            {
                writer.writeEndGroup(fieldNumber);
                ((UnknownFieldSetLite)object).writeTo(writer);
                writer.writeStartGroup(fieldNumber);
            }
            break;

        case 4: // '\004'
        default:
            throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
        }
    }

    public int getSerializedSizeAsMessageSet()
    {
        int size = memoizedSerializedSize;
        if(size != -1)
            return size;
        size = 0;
        for(int i = 0; i < count; i++)
        {
            int tag = tags[i];
            int fieldNumber = WireFormat.getTagFieldNumber(tag);
            size += CodedOutputStream.computeRawMessageSetExtensionSize(fieldNumber, (ByteString)objects[i]);
        }

        memoizedSerializedSize = size;
        return size;
    }

    public int getSerializedSize()
    {
        int size = memoizedSerializedSize;
        if(size != -1)
            return size;
        size = 0;
        for(int i = 0; i < count; i++)
        {
            int tag = tags[i];
            int fieldNumber = WireFormat.getTagFieldNumber(tag);
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                size += CodedOutputStream.computeUInt64Size(fieldNumber, ((Long)objects[i]).longValue());
                break;

            case 5: // '\005'
                size += CodedOutputStream.computeFixed32Size(fieldNumber, ((Integer)objects[i]).intValue());
                break;

            case 1: // '\001'
                size += CodedOutputStream.computeFixed64Size(fieldNumber, ((Long)objects[i]).longValue());
                break;

            case 2: // '\002'
                size += CodedOutputStream.computeBytesSize(fieldNumber, (ByteString)objects[i]);
                break;

            case 3: // '\003'
                size += CodedOutputStream.computeTagSize(fieldNumber) * 2 + ((UnknownFieldSetLite)objects[i]).getSerializedSize();
                break;

            case 4: // '\004'
            default:
                throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
            }
        }

        memoizedSerializedSize = size;
        return size;
    }

    private static boolean tagsEquals(int tags1[], int tags2[], int count)
    {
        for(int i = 0; i < count; i++)
            if(tags1[i] != tags2[i])
                return false;

        return true;
    }

    private static boolean objectsEquals(Object objects1[], Object objects2[], int count)
    {
        for(int i = 0; i < count; i++)
            if(!objects1[i].equals(objects2[i]))
                return false;

        return true;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(!(obj instanceof UnknownFieldSetLite))
            return false;
        UnknownFieldSetLite other = (UnknownFieldSetLite)obj;
        return count == other.count && tagsEquals(tags, other.tags, count) && objectsEquals(objects, other.objects, count);
    }

    private static int hashCode(int tags[], int count)
    {
        int hashCode = 17;
        for(int i = 0; i < count; i++)
            hashCode = 31 * hashCode + tags[i];

        return hashCode;
    }

    private static int hashCode(Object objects[], int count)
    {
        int hashCode = 17;
        for(int i = 0; i < count; i++)
            hashCode = 31 * hashCode + objects[i].hashCode();

        return hashCode;
    }

    public int hashCode()
    {
        int hashCode = 17;
        hashCode = 31 * hashCode + count;
        hashCode = 31 * hashCode + hashCode(tags, count);
        hashCode = 31 * hashCode + hashCode(objects, count);
        return hashCode;
    }

    final void printWithIndent(StringBuilder buffer, int indent)
    {
        for(int i = 0; i < count; i++)
        {
            int fieldNumber = WireFormat.getTagFieldNumber(tags[i]);
            MessageLiteToString.printField(buffer, indent, String.valueOf(fieldNumber), objects[i]);
        }

    }

    void storeField(int tag, Object value)
    {
        checkMutable();
        ensureCapacity(count + 1);
        tags[count] = tag;
        objects[count] = value;
        count++;
    }

    private void ensureCapacity(int minCapacity)
    {
        if(minCapacity > tags.length)
        {
            int newCapacity = count + count / 2;
            if(newCapacity < minCapacity)
                newCapacity = minCapacity;
            if(newCapacity < 8)
                newCapacity = 8;
            tags = Arrays.copyOf(tags, newCapacity);
            objects = Arrays.copyOf(objects, newCapacity);
        }
    }

    boolean mergeFieldFrom(int tag, CodedInputStream input)
        throws IOException
    {
        checkMutable();
        int fieldNumber = WireFormat.getTagFieldNumber(tag);
        switch(WireFormat.getTagWireType(tag))
        {
        case 0: // '\0'
            storeField(tag, Long.valueOf(input.readInt64()));
            return true;

        case 5: // '\005'
            storeField(tag, Integer.valueOf(input.readFixed32()));
            return true;

        case 1: // '\001'
            storeField(tag, Long.valueOf(input.readFixed64()));
            return true;

        case 2: // '\002'
            storeField(tag, input.readBytes());
            return true;

        case 3: // '\003'
            UnknownFieldSetLite subFieldSet = new UnknownFieldSetLite();
            subFieldSet.mergeFrom(input);
            input.checkLastTagWas(WireFormat.makeTag(fieldNumber, 4));
            storeField(tag, subFieldSet);
            return true;

        case 4: // '\004'
            return false;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    UnknownFieldSetLite mergeVarintField(int fieldNumber, int value)
    {
        checkMutable();
        if(fieldNumber == 0)
        {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        } else
        {
            storeField(WireFormat.makeTag(fieldNumber, 0), Long.valueOf(value));
            return this;
        }
    }

    UnknownFieldSetLite mergeLengthDelimitedField(int fieldNumber, ByteString value)
    {
        checkMutable();
        if(fieldNumber == 0)
        {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        } else
        {
            storeField(WireFormat.makeTag(fieldNumber, 2), value);
            return this;
        }
    }

    private UnknownFieldSetLite mergeFrom(CodedInputStream input)
        throws IOException
    {
        int tag;
        do
            tag = input.readTag();
        while(tag != 0 && mergeFieldFrom(tag, input));
        return this;
    }

    UnknownFieldSetLite mergeFrom(UnknownFieldSetLite other)
    {
        if(other.equals(getDefaultInstance()))
        {
            return this;
        } else
        {
            checkMutable();
            int newCount = count + other.count;
            ensureCapacity(newCount);
            System.arraycopy(other.tags, 0, tags, count, other.count);
            System.arraycopy(((Object) (other.objects)), 0, ((Object) (objects)), count, other.count);
            count = newCount;
            return this;
        }
    }

    private static final int MIN_CAPACITY = 8;
    private static final UnknownFieldSetLite DEFAULT_INSTANCE = new UnknownFieldSetLite(0, new int[0], new Object[0], false);
    private int count;
    private int tags[];
    private Object objects[];
    private int memoizedSerializedSize;
    private boolean isMutable;

}
