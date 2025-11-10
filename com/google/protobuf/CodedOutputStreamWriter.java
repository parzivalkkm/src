// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodedOutputStreamWriter.java

package com.google.protobuf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            WireFormat, CodedOutputStream, MessageLite, ByteString, 
//            LazyStringList, Writer, Internal, MapEntryLite, 
//            Schema

final class CodedOutputStreamWriter
    implements Writer
{

    public static CodedOutputStreamWriter forCodedOutput(CodedOutputStream output)
    {
        if(output.wrapper != null)
            return output.wrapper;
        else
            return new CodedOutputStreamWriter(output);
    }

    private CodedOutputStreamWriter(CodedOutputStream output)
    {
        this.output = (CodedOutputStream)Internal.checkNotNull(output, "output");
        this.output.wrapper = this;
    }

    public Writer.FieldOrder fieldOrder()
    {
        return Writer.FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten()
    {
        return output.getTotalBytesWritten();
    }

    public void writeSFixed32(int fieldNumber, int value)
        throws IOException
    {
        output.writeSFixed32(fieldNumber, value);
    }

    public void writeInt64(int fieldNumber, long value)
        throws IOException
    {
        output.writeInt64(fieldNumber, value);
    }

    public void writeSFixed64(int fieldNumber, long value)
        throws IOException
    {
        output.writeSFixed64(fieldNumber, value);
    }

    public void writeFloat(int fieldNumber, float value)
        throws IOException
    {
        output.writeFloat(fieldNumber, value);
    }

    public void writeDouble(int fieldNumber, double value)
        throws IOException
    {
        output.writeDouble(fieldNumber, value);
    }

    public void writeEnum(int fieldNumber, int value)
        throws IOException
    {
        output.writeEnum(fieldNumber, value);
    }

    public void writeUInt64(int fieldNumber, long value)
        throws IOException
    {
        output.writeUInt64(fieldNumber, value);
    }

    public void writeInt32(int fieldNumber, int value)
        throws IOException
    {
        output.writeInt32(fieldNumber, value);
    }

    public void writeFixed64(int fieldNumber, long value)
        throws IOException
    {
        output.writeFixed64(fieldNumber, value);
    }

    public void writeFixed32(int fieldNumber, int value)
        throws IOException
    {
        output.writeFixed32(fieldNumber, value);
    }

    public void writeBool(int fieldNumber, boolean value)
        throws IOException
    {
        output.writeBool(fieldNumber, value);
    }

    public void writeString(int fieldNumber, String value)
        throws IOException
    {
        output.writeString(fieldNumber, value);
    }

    public void writeBytes(int fieldNumber, ByteString value)
        throws IOException
    {
        output.writeBytes(fieldNumber, value);
    }

    public void writeUInt32(int fieldNumber, int value)
        throws IOException
    {
        output.writeUInt32(fieldNumber, value);
    }

    public void writeSInt32(int fieldNumber, int value)
        throws IOException
    {
        output.writeSInt32(fieldNumber, value);
    }

    public void writeSInt64(int fieldNumber, long value)
        throws IOException
    {
        output.writeSInt64(fieldNumber, value);
    }

    public void writeMessage(int fieldNumber, Object value)
        throws IOException
    {
        output.writeMessage(fieldNumber, (MessageLite)value);
    }

    public void writeMessage(int fieldNumber, Object value, Schema schema)
        throws IOException
    {
        output.writeMessage(fieldNumber, (MessageLite)value, schema);
    }

    /**
     * @deprecated Method writeGroup is deprecated
     */

    public void writeGroup(int fieldNumber, Object value)
        throws IOException
    {
        output.writeGroup(fieldNumber, (MessageLite)value);
    }

    public void writeGroup(int fieldNumber, Object value, Schema schema)
        throws IOException
    {
        output.writeGroup(fieldNumber, (MessageLite)value, schema);
    }

    /**
     * @deprecated Method writeStartGroup is deprecated
     */

    public void writeStartGroup(int fieldNumber)
        throws IOException
    {
        output.writeTag(fieldNumber, 3);
    }

    /**
     * @deprecated Method writeEndGroup is deprecated
     */

    public void writeEndGroup(int fieldNumber)
        throws IOException
    {
        output.writeTag(fieldNumber, 4);
    }

    public final void writeMessageSetItem(int fieldNumber, Object value)
        throws IOException
    {
        if(value instanceof ByteString)
            output.writeRawMessageSetExtension(fieldNumber, (ByteString)value);
        else
            output.writeMessageSetExtension(fieldNumber, (MessageLite)value);
    }

    public void writeInt32List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeInt32SizeNoTag(((Integer)value.get(i)).intValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeInt32NoTag(((Integer)value.get(i)).intValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeInt32(fieldNumber, ((Integer)value.get(i)).intValue());

        }
    }

    public void writeFixed32List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeFixed32SizeNoTag(((Integer)value.get(i)).intValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeFixed32NoTag(((Integer)value.get(i)).intValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeFixed32(fieldNumber, ((Integer)value.get(i)).intValue());

        }
    }

    public void writeInt64List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeInt64SizeNoTag(((Long)value.get(i)).longValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeInt64NoTag(((Long)value.get(i)).longValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeInt64(fieldNumber, ((Long)value.get(i)).longValue());

        }
    }

    public void writeUInt64List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeUInt64SizeNoTag(((Long)value.get(i)).longValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeUInt64NoTag(((Long)value.get(i)).longValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeUInt64(fieldNumber, ((Long)value.get(i)).longValue());

        }
    }

    public void writeFixed64List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeFixed64SizeNoTag(((Long)value.get(i)).longValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeFixed64NoTag(((Long)value.get(i)).longValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeFixed64(fieldNumber, ((Long)value.get(i)).longValue());

        }
    }

    public void writeFloatList(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeFloatSizeNoTag(((Float)value.get(i)).floatValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeFloatNoTag(((Float)value.get(i)).floatValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeFloat(fieldNumber, ((Float)value.get(i)).floatValue());

        }
    }

    public void writeDoubleList(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeDoubleSizeNoTag(((Double)value.get(i)).doubleValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeDoubleNoTag(((Double)value.get(i)).doubleValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeDouble(fieldNumber, ((Double)value.get(i)).doubleValue());

        }
    }

    public void writeEnumList(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeEnumSizeNoTag(((Integer)value.get(i)).intValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeEnumNoTag(((Integer)value.get(i)).intValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeEnum(fieldNumber, ((Integer)value.get(i)).intValue());

        }
    }

    public void writeBoolList(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeBoolSizeNoTag(((Boolean)value.get(i)).booleanValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeBoolNoTag(((Boolean)value.get(i)).booleanValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeBool(fieldNumber, ((Boolean)value.get(i)).booleanValue());

        }
    }

    public void writeStringList(int fieldNumber, List value)
        throws IOException
    {
        if(value instanceof LazyStringList)
        {
            LazyStringList lazyList = (LazyStringList)value;
            for(int i = 0; i < value.size(); i++)
                writeLazyString(fieldNumber, lazyList.getRaw(i));

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeString(fieldNumber, (String)value.get(i));

        }
    }

    private void writeLazyString(int fieldNumber, Object value)
        throws IOException
    {
        if(value instanceof String)
            output.writeString(fieldNumber, (String)value);
        else
            output.writeBytes(fieldNumber, (ByteString)value);
    }

    public void writeBytesList(int fieldNumber, List value)
        throws IOException
    {
        for(int i = 0; i < value.size(); i++)
            output.writeBytes(fieldNumber, (ByteString)value.get(i));

    }

    public void writeUInt32List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeUInt32SizeNoTag(((Integer)value.get(i)).intValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeUInt32NoTag(((Integer)value.get(i)).intValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeUInt32(fieldNumber, ((Integer)value.get(i)).intValue());

        }
    }

    public void writeSFixed32List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeSFixed32SizeNoTag(((Integer)value.get(i)).intValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeSFixed32NoTag(((Integer)value.get(i)).intValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeSFixed32(fieldNumber, ((Integer)value.get(i)).intValue());

        }
    }

    public void writeSFixed64List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeSFixed64SizeNoTag(((Long)value.get(i)).longValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeSFixed64NoTag(((Long)value.get(i)).longValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeSFixed64(fieldNumber, ((Long)value.get(i)).longValue());

        }
    }

    public void writeSInt32List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeSInt32SizeNoTag(((Integer)value.get(i)).intValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeSInt32NoTag(((Integer)value.get(i)).intValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeSInt32(fieldNumber, ((Integer)value.get(i)).intValue());

        }
    }

    public void writeSInt64List(int fieldNumber, List value, boolean packed)
        throws IOException
    {
        if(packed)
        {
            output.writeTag(fieldNumber, 2);
            int dataSize = 0;
            for(int i = 0; i < value.size(); i++)
                dataSize += CodedOutputStream.computeSInt64SizeNoTag(((Long)value.get(i)).longValue());

            output.writeUInt32NoTag(dataSize);
            for(int i = 0; i < value.size(); i++)
                output.writeSInt64NoTag(((Long)value.get(i)).longValue());

        } else
        {
            for(int i = 0; i < value.size(); i++)
                output.writeSInt64(fieldNumber, ((Long)value.get(i)).longValue());

        }
    }

    public void writeMessageList(int fieldNumber, List value)
        throws IOException
    {
        for(int i = 0; i < value.size(); i++)
            writeMessage(fieldNumber, value.get(i));

    }

    public void writeMessageList(int fieldNumber, List value, Schema schema)
        throws IOException
    {
        for(int i = 0; i < value.size(); i++)
            writeMessage(fieldNumber, value.get(i), schema);

    }

    /**
     * @deprecated Method writeGroupList is deprecated
     */

    public void writeGroupList(int fieldNumber, List value)
        throws IOException
    {
        for(int i = 0; i < value.size(); i++)
            writeGroup(fieldNumber, value.get(i));

    }

    public void writeGroupList(int fieldNumber, List value, Schema schema)
        throws IOException
    {
        for(int i = 0; i < value.size(); i++)
            writeGroup(fieldNumber, value.get(i), schema);

    }

    public void writeMap(int fieldNumber, MapEntryLite.Metadata metadata, Map map)
        throws IOException
    {
        if(output.isSerializationDeterministic())
        {
            writeDeterministicMap(fieldNumber, metadata, map);
            return;
        }
        java.util.Map.Entry entry;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); MapEntryLite.writeTo(output, metadata, entry.getKey(), entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            output.writeTag(fieldNumber, 2);
            output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
        }

    }

    private void writeDeterministicMap(int fieldNumber, MapEntryLite.Metadata metadata, Map map)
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
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 5;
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
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[metadata.keyType.ordinal()])
        {
        case 1: // '\001'
            Object value;
            if((value = map.get(Boolean.FALSE)) != null)
                writeDeterministicBooleanMapEntry(fieldNumber, false, value, metadata);
            if((value = map.get(Boolean.TRUE)) != null)
                writeDeterministicBooleanMapEntry(fieldNumber, true, value, metadata);
            break;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
            writeDeterministicIntegerMap(fieldNumber, metadata, map);
            break;

        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
            writeDeterministicLongMap(fieldNumber, metadata, map);
            break;

        case 12: // '\f'
            writeDeterministicStringMap(fieldNumber, metadata, map);
            break;

        default:
            throw new IllegalArgumentException((new StringBuilder()).append("does not support key type: ").append(metadata.keyType).toString());
        }
    }

    private void writeDeterministicBooleanMapEntry(int fieldNumber, boolean key, Object value, MapEntryLite.Metadata metadata)
        throws IOException
    {
        output.writeTag(fieldNumber, 2);
        output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Boolean.valueOf(key), value));
        MapEntryLite.writeTo(output, metadata, Boolean.valueOf(key), value);
    }

    private void writeDeterministicIntegerMap(int fieldNumber, MapEntryLite.Metadata metadata, Map map)
        throws IOException
    {
        int keys[] = new int[map.size()];
        int index = 0;
        for(Iterator iterator = map.keySet().iterator(); iterator.hasNext();)
        {
            int k = ((Integer)iterator.next()).intValue();
            keys[index++] = k;
        }

        Arrays.sort(keys);
        int ai[] = keys;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int key = ai[j];
            Object value = map.get(Integer.valueOf(key));
            output.writeTag(fieldNumber, 2);
            output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(key), value));
            MapEntryLite.writeTo(output, metadata, Integer.valueOf(key), value);
        }

    }

    private void writeDeterministicLongMap(int fieldNumber, MapEntryLite.Metadata metadata, Map map)
        throws IOException
    {
        long keys[] = new long[map.size()];
        int index = 0;
        for(Iterator iterator = map.keySet().iterator(); iterator.hasNext();)
        {
            long k = ((Long)iterator.next()).longValue();
            keys[index++] = k;
        }

        Arrays.sort(keys);
        long al[] = keys;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            long key = al[j];
            Object value = map.get(Long.valueOf(key));
            output.writeTag(fieldNumber, 2);
            output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(key), value));
            MapEntryLite.writeTo(output, metadata, Long.valueOf(key), value);
        }

    }

    private void writeDeterministicStringMap(int fieldNumber, MapEntryLite.Metadata metadata, Map map)
        throws IOException
    {
        String keys[] = new String[map.size()];
        int index = 0;
        for(Iterator iterator = map.keySet().iterator(); iterator.hasNext();)
        {
            String k = (String)iterator.next();
            keys[index++] = k;
        }

        Arrays.sort(keys);
        String as[] = keys;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String key = as[j];
            Object value = map.get(key);
            output.writeTag(fieldNumber, 2);
            output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, key, value));
            MapEntryLite.writeTo(output, metadata, key, value);
        }

    }

    private final CodedOutputStream output;
}
