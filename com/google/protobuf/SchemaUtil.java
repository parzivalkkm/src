// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SchemaUtil.java

package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, ByteString, LazyFieldLite, LongArrayList, 
//            IntArrayList, WireFormat, LazyStringList, MessageLite, 
//            UnknownFieldSchema, UnknownFieldSetLiteSchema, FieldSet, Writer, 
//            CodedOutputStream, FieldInfo, UnsafeUtil, MapFieldSchema, 
//            ExtensionSchema, Internal, Schema

final class SchemaUtil
{

    private SchemaUtil()
    {
    }

    public static void requireGeneratedMessage(Class messageType)
    {
        if(!com/google/protobuf/GeneratedMessageLite.isAssignableFrom(messageType) && GENERATED_MESSAGE_CLASS != null && !GENERATED_MESSAGE_CLASS.isAssignableFrom(messageType))
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        else
            return;
    }

    public static void writeDouble(int fieldNumber, double value, Writer writer)
        throws IOException
    {
        if(Double.doubleToRawLongBits(value) != 0L)
            writer.writeDouble(fieldNumber, value);
    }

    public static void writeFloat(int fieldNumber, float value, Writer writer)
        throws IOException
    {
        if(Float.floatToRawIntBits(value) != 0)
            writer.writeFloat(fieldNumber, value);
    }

    public static void writeInt64(int fieldNumber, long value, Writer writer)
        throws IOException
    {
        if(value != 0L)
            writer.writeInt64(fieldNumber, value);
    }

    public static void writeUInt64(int fieldNumber, long value, Writer writer)
        throws IOException
    {
        if(value != 0L)
            writer.writeUInt64(fieldNumber, value);
    }

    public static void writeSInt64(int fieldNumber, long value, Writer writer)
        throws IOException
    {
        if(value != 0L)
            writer.writeSInt64(fieldNumber, value);
    }

    public static void writeFixed64(int fieldNumber, long value, Writer writer)
        throws IOException
    {
        if(value != 0L)
            writer.writeFixed64(fieldNumber, value);
    }

    public static void writeSFixed64(int fieldNumber, long value, Writer writer)
        throws IOException
    {
        if(value != 0L)
            writer.writeSFixed64(fieldNumber, value);
    }

    public static void writeInt32(int fieldNumber, int value, Writer writer)
        throws IOException
    {
        if(value != 0)
            writer.writeInt32(fieldNumber, value);
    }

    public static void writeUInt32(int fieldNumber, int value, Writer writer)
        throws IOException
    {
        if(value != 0)
            writer.writeUInt32(fieldNumber, value);
    }

    public static void writeSInt32(int fieldNumber, int value, Writer writer)
        throws IOException
    {
        if(value != 0)
            writer.writeSInt32(fieldNumber, value);
    }

    public static void writeFixed32(int fieldNumber, int value, Writer writer)
        throws IOException
    {
        if(value != 0)
            writer.writeFixed32(fieldNumber, value);
    }

    public static void writeSFixed32(int fieldNumber, int value, Writer writer)
        throws IOException
    {
        if(value != 0)
            writer.writeSFixed32(fieldNumber, value);
    }

    public static void writeEnum(int fieldNumber, int value, Writer writer)
        throws IOException
    {
        if(value != 0)
            writer.writeEnum(fieldNumber, value);
    }

    public static void writeBool(int fieldNumber, boolean value, Writer writer)
        throws IOException
    {
        if(value)
            writer.writeBool(fieldNumber, true);
    }

    public static void writeString(int fieldNumber, Object value, Writer writer)
        throws IOException
    {
        if(value instanceof String)
            writeStringInternal(fieldNumber, (String)value, writer);
        else
            writeBytes(fieldNumber, (ByteString)value, writer);
    }

    private static void writeStringInternal(int fieldNumber, String value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeString(fieldNumber, value);
    }

    public static void writeBytes(int fieldNumber, ByteString value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeBytes(fieldNumber, value);
    }

    public static void writeMessage(int fieldNumber, Object value, Writer writer)
        throws IOException
    {
        if(value != null)
            writer.writeMessage(fieldNumber, value);
    }

    public static void writeDoubleList(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeDoubleList(fieldNumber, value, packed);
    }

    public static void writeFloatList(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeFloatList(fieldNumber, value, packed);
    }

    public static void writeInt64List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeInt64List(fieldNumber, value, packed);
    }

    public static void writeUInt64List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeUInt64List(fieldNumber, value, packed);
    }

    public static void writeSInt64List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeSInt64List(fieldNumber, value, packed);
    }

    public static void writeFixed64List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeFixed64List(fieldNumber, value, packed);
    }

    public static void writeSFixed64List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeSFixed64List(fieldNumber, value, packed);
    }

    public static void writeInt32List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeInt32List(fieldNumber, value, packed);
    }

    public static void writeUInt32List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeUInt32List(fieldNumber, value, packed);
    }

    public static void writeSInt32List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeSInt32List(fieldNumber, value, packed);
    }

    public static void writeFixed32List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeFixed32List(fieldNumber, value, packed);
    }

    public static void writeSFixed32List(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeSFixed32List(fieldNumber, value, packed);
    }

    public static void writeEnumList(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeEnumList(fieldNumber, value, packed);
    }

    public static void writeBoolList(int fieldNumber, List value, Writer writer, boolean packed)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeBoolList(fieldNumber, value, packed);
    }

    public static void writeStringList(int fieldNumber, List value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeStringList(fieldNumber, value);
    }

    public static void writeBytesList(int fieldNumber, List value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeBytesList(fieldNumber, value);
    }

    public static void writeMessageList(int fieldNumber, List value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeMessageList(fieldNumber, value);
    }

    public static void writeMessageList(int fieldNumber, List value, Writer writer, Schema schema)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeMessageList(fieldNumber, value, schema);
    }

    public static void writeLazyFieldList(int fieldNumber, List value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
        {
            Object item;
            for(Iterator iterator = value.iterator(); iterator.hasNext(); ((LazyFieldLite)item).writeTo(writer, fieldNumber))
                item = iterator.next();

        }
    }

    public static void writeGroupList(int fieldNumber, List value, Writer writer)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeGroupList(fieldNumber, value);
    }

    public static void writeGroupList(int fieldNumber, List value, Writer writer, Schema schema)
        throws IOException
    {
        if(value != null && !value.isEmpty())
            writer.writeGroupList(fieldNumber, value, schema);
    }

    static int computeSizeInt64ListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof LongArrayList)
        {
            LongArrayList primitiveList = (LongArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeInt64SizeNoTag(primitiveList.getLong(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeInt64SizeNoTag(((Long)list.get(i)).longValue());

        }
        return size;
    }

    static int computeSizeInt64List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeInt64ListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + list.size() * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeUInt64ListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof LongArrayList)
        {
            LongArrayList primitiveList = (LongArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeUInt64SizeNoTag(primitiveList.getLong(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeUInt64SizeNoTag(((Long)list.get(i)).longValue());

        }
        return size;
    }

    static int computeSizeUInt64List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeUInt64ListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + length * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeSInt64ListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof LongArrayList)
        {
            LongArrayList primitiveList = (LongArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeSInt64SizeNoTag(primitiveList.getLong(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeSInt64SizeNoTag(((Long)list.get(i)).longValue());

        }
        return size;
    }

    static int computeSizeSInt64List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeSInt64ListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + length * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeEnumListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof IntArrayList)
        {
            IntArrayList primitiveList = (IntArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeEnumSizeNoTag(primitiveList.getInt(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeEnumSizeNoTag(((Integer)list.get(i)).intValue());

        }
        return size;
    }

    static int computeSizeEnumList(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeEnumListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + length * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeInt32ListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof IntArrayList)
        {
            IntArrayList primitiveList = (IntArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeInt32SizeNoTag(primitiveList.getInt(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeInt32SizeNoTag(((Integer)list.get(i)).intValue());

        }
        return size;
    }

    static int computeSizeInt32List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeInt32ListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + length * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeUInt32ListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof IntArrayList)
        {
            IntArrayList primitiveList = (IntArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeUInt32SizeNoTag(primitiveList.getInt(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeUInt32SizeNoTag(((Integer)list.get(i)).intValue());

        }
        return size;
    }

    static int computeSizeUInt32List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeUInt32ListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + length * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeSInt32ListNoTag(List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        if(list instanceof IntArrayList)
        {
            IntArrayList primitiveList = (IntArrayList)list;
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeSInt32SizeNoTag(primitiveList.getInt(i));

        } else
        {
            for(int i = 0; i < length; i++)
                size += CodedOutputStream.computeSInt32SizeNoTag(((Integer)list.get(i)).intValue());

        }
        return size;
    }

    static int computeSizeSInt32List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = computeSizeSInt32ListNoTag(list);
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(size);
        else
            return size + length * CodedOutputStream.computeTagSize(fieldNumber);
    }

    static int computeSizeFixed32ListNoTag(List list)
    {
        return list.size() * 4;
    }

    static int computeSizeFixed32List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        if(packed)
        {
            int dataSize = length * 4;
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(dataSize);
        } else
        {
            return length * CodedOutputStream.computeFixed32Size(fieldNumber, 0);
        }
    }

    static int computeSizeFixed64ListNoTag(List list)
    {
        return list.size() * 8;
    }

    static int computeSizeFixed64List(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        if(packed)
        {
            int dataSize = length * 8;
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(dataSize);
        } else
        {
            return length * CodedOutputStream.computeFixed64Size(fieldNumber, 0L);
        }
    }

    static int computeSizeBoolListNoTag(List list)
    {
        return list.size();
    }

    static int computeSizeBoolList(int fieldNumber, List list, boolean packed)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        if(packed)
            return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(length);
        else
            return length * CodedOutputStream.computeBoolSize(fieldNumber, true);
    }

    static int computeSizeStringList(int fieldNumber, List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = length * CodedOutputStream.computeTagSize(fieldNumber);
        if(list instanceof LazyStringList)
        {
            LazyStringList lazyList = (LazyStringList)list;
            for(int i = 0; i < length; i++)
            {
                Object value = lazyList.getRaw(i);
                if(value instanceof ByteString)
                    size += CodedOutputStream.computeBytesSizeNoTag((ByteString)value);
                else
                    size += CodedOutputStream.computeStringSizeNoTag((String)value);
            }

        } else
        {
            for(int i = 0; i < length; i++)
            {
                Object value = list.get(i);
                if(value instanceof ByteString)
                    size += CodedOutputStream.computeBytesSizeNoTag((ByteString)value);
                else
                    size += CodedOutputStream.computeStringSizeNoTag((String)value);
            }

        }
        return size;
    }

    static int computeSizeMessage(int fieldNumber, Object value, Schema schema)
    {
        if(value instanceof LazyFieldLite)
            return CodedOutputStream.computeLazyFieldSize(fieldNumber, (LazyFieldLite)value);
        else
            return CodedOutputStream.computeMessageSize(fieldNumber, (MessageLite)value, schema);
    }

    static int computeSizeMessageList(int fieldNumber, List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = length * CodedOutputStream.computeTagSize(fieldNumber);
        for(int i = 0; i < length; i++)
        {
            Object value = list.get(i);
            if(value instanceof LazyFieldLite)
                size += CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite)value);
            else
                size += CodedOutputStream.computeMessageSizeNoTag((MessageLite)value);
        }

        return size;
    }

    static int computeSizeMessageList(int fieldNumber, List list, Schema schema)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = length * CodedOutputStream.computeTagSize(fieldNumber);
        for(int i = 0; i < length; i++)
        {
            Object value = list.get(i);
            if(value instanceof LazyFieldLite)
                size += CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite)value);
            else
                size += CodedOutputStream.computeMessageSizeNoTag((MessageLite)value, schema);
        }

        return size;
    }

    static int computeSizeByteStringList(int fieldNumber, List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = length * CodedOutputStream.computeTagSize(fieldNumber);
        for(int i = 0; i < list.size(); i++)
            size += CodedOutputStream.computeBytesSizeNoTag((ByteString)list.get(i));

        return size;
    }

    static int computeSizeGroupList(int fieldNumber, List list)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        for(int i = 0; i < length; i++)
            size += CodedOutputStream.computeGroupSize(fieldNumber, (MessageLite)list.get(i));

        return size;
    }

    static int computeSizeGroupList(int fieldNumber, List list, Schema schema)
    {
        int length = list.size();
        if(length == 0)
            return 0;
        int size = 0;
        for(int i = 0; i < length; i++)
            size += CodedOutputStream.computeGroupSize(fieldNumber, (MessageLite)list.get(i), schema);

        return size;
    }

    public static boolean shouldUseTableSwitch(FieldInfo fields[])
    {
        if(fields.length == 0)
        {
            return false;
        } else
        {
            int lo = fields[0].getFieldNumber();
            int hi = fields[fields.length - 1].getFieldNumber();
            return shouldUseTableSwitch(lo, hi, fields.length);
        }
    }

    public static boolean shouldUseTableSwitch(int lo, int hi, int numFields)
    {
        if(hi < 40)
        {
            return true;
        } else
        {
            long tableSpaceCost = ((long)hi - (long)lo) + 1L;
            long tableTimeCost = 3L;
            long lookupSpaceCost = 3L + 2L * (long)numFields;
            long lookupTimeCost = 3L + (long)numFields;
            return tableSpaceCost + 3L * tableTimeCost <= lookupSpaceCost + 3L * lookupTimeCost;
        }
    }

    public static UnknownFieldSchema proto2UnknownFieldSetSchema()
    {
        return PROTO2_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static UnknownFieldSchema proto3UnknownFieldSetSchema()
    {
        return PROTO3_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static UnknownFieldSchema unknownFieldSetLiteSchema()
    {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    private static UnknownFieldSchema getUnknownFieldSetSchema(boolean proto3)
    {
        Class clz;
        try
        {
            clz = getUnknownFieldSetSchemaClass();
            if(clz == null)
                return null;
        }
        catch(Throwable t)
        {
            return null;
        }
        return (UnknownFieldSchema)clz.getConstructor(new Class[] {
            Boolean.TYPE
        }).newInstance(new Object[] {
            Boolean.valueOf(proto3)
        });
    }

    private static Class getGeneratedMessageClass()
    {
        try
        {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    private static Class getUnknownFieldSetSchemaClass()
    {
        try
        {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    static Object getMapDefaultEntry(Class clazz, String name)
    {
        try
        {
            Class holder = Class.forName((new StringBuilder()).append(clazz.getName()).append("$").append(toCamelCase(name, true)).append("DefaultEntryHolder").toString());
            java.lang.reflect.Field fields[] = holder.getDeclaredFields();
            if(fields.length != 1)
                throw new IllegalStateException((new StringBuilder()).append("Unable to look up map field default entry holder class for ").append(name).append(" in ").append(clazz.getName()).toString());
            else
                return UnsafeUtil.getStaticObject(fields[0]);
        }
        catch(Throwable t)
        {
            throw new RuntimeException(t);
        }
    }

    static String toCamelCase(String name, boolean capNext)
    {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < name.length(); i++)
        {
            char c = name.charAt(i);
            if('a' <= c && c <= 'z')
            {
                if(capNext)
                    sb.append((char)(c + -32));
                else
                    sb.append(c);
                capNext = false;
                continue;
            }
            if('A' <= c && c <= 'Z')
            {
                if(i == 0 && !capNext)
                    sb.append((char)(c - -32));
                else
                    sb.append(c);
                capNext = false;
                continue;
            }
            if('0' <= c && c <= '9')
            {
                sb.append(c);
                capNext = true;
            } else
            {
                capNext = true;
            }
        }

        return sb.toString();
    }

    static boolean safeEquals(Object a, Object b)
    {
        return a == b || a != null && a.equals(b);
    }

    static void mergeMap(MapFieldSchema mapFieldSchema, Object message, Object o, long offset)
    {
        Object merged = mapFieldSchema.mergeFrom(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(o, offset));
        UnsafeUtil.putObject(message, offset, merged);
    }

    static void mergeExtensions(ExtensionSchema schema, Object message, Object other)
    {
        FieldSet otherExtensions = schema.getExtensions(other);
        if(!otherExtensions.isEmpty())
        {
            FieldSet messageExtensions = schema.getMutableExtensions(message);
            messageExtensions.mergeFrom(otherExtensions);
        }
    }

    static void mergeUnknownFields(UnknownFieldSchema schema, Object message, Object other)
    {
        Object messageUnknowns = schema.getFromMessage(message);
        Object otherUnknowns = schema.getFromMessage(other);
        Object merged = schema.merge(messageUnknowns, otherUnknowns);
        schema.setToMessage(message, merged);
    }

    static Object filterUnknownEnumList(Object containerMessage, int number, List enumList, Internal.EnumLiteMap enumMap, Object unknownFields, UnknownFieldSchema unknownFieldSchema)
    {
        if(enumMap == null)
            return unknownFields;
        if(enumList instanceof RandomAccess)
        {
            int writePos = 0;
            int size = enumList.size();
            for(int readPos = 0; readPos < size; readPos++)
            {
                int enumValue = ((Integer)enumList.get(readPos)).intValue();
                if(enumMap.findValueByNumber(enumValue) != null)
                {
                    if(readPos != writePos)
                        enumList.set(writePos, Integer.valueOf(enumValue));
                    writePos++;
                } else
                {
                    unknownFields = storeUnknownEnum(containerMessage, number, enumValue, unknownFields, unknownFieldSchema);
                }
            }

            if(writePos != size)
                enumList.subList(writePos, size).clear();
        } else
        {
            Iterator it = enumList.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                int enumValue = ((Integer)it.next()).intValue();
                if(enumMap.findValueByNumber(enumValue) == null)
                {
                    unknownFields = storeUnknownEnum(containerMessage, number, enumValue, unknownFields, unknownFieldSchema);
                    it.remove();
                }
            } while(true);
        }
        return unknownFields;
    }

    static Object filterUnknownEnumList(Object containerMessage, int number, List enumList, Internal.EnumVerifier enumVerifier, Object unknownFields, UnknownFieldSchema unknownFieldSchema)
    {
        if(enumVerifier == null)
            return unknownFields;
        if(enumList instanceof RandomAccess)
        {
            int writePos = 0;
            int size = enumList.size();
            for(int readPos = 0; readPos < size; readPos++)
            {
                int enumValue = ((Integer)enumList.get(readPos)).intValue();
                if(enumVerifier.isInRange(enumValue))
                {
                    if(readPos != writePos)
                        enumList.set(writePos, Integer.valueOf(enumValue));
                    writePos++;
                } else
                {
                    unknownFields = storeUnknownEnum(containerMessage, number, enumValue, unknownFields, unknownFieldSchema);
                }
            }

            if(writePos != size)
                enumList.subList(writePos, size).clear();
        } else
        {
            Iterator it = enumList.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                int enumValue = ((Integer)it.next()).intValue();
                if(!enumVerifier.isInRange(enumValue))
                {
                    unknownFields = storeUnknownEnum(containerMessage, number, enumValue, unknownFields, unknownFieldSchema);
                    it.remove();
                }
            } while(true);
        }
        return unknownFields;
    }

    static Object storeUnknownEnum(Object containerMessage, int number, int enumValue, Object unknownFields, UnknownFieldSchema unknownFieldSchema)
    {
        if(unknownFields == null)
            unknownFields = unknownFieldSchema.getBuilderFromMessage(containerMessage);
        unknownFieldSchema.addVarint(unknownFields, number, enumValue);
        return unknownFields;
    }

    private static final Class GENERATED_MESSAGE_CLASS = getGeneratedMessageClass();
    private static final UnknownFieldSchema PROTO2_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(false);
    private static final UnknownFieldSchema PROTO3_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(true);
    private static final UnknownFieldSchema UNKNOWN_FIELD_SET_LITE_SCHEMA = new UnknownFieldSetLiteSchema();
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;

}
