// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapEntryLite.java

package com.google.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            MessageLite, WireFormat, MapFieldLite, CodedInputStream, 
//            ExtensionRegistryLite, FieldSet, CodedOutputStream, ByteString

public class MapEntryLite
{
    static class Metadata
    {

        public final WireFormat.FieldType keyType;
        public final Object defaultKey;
        public final WireFormat.FieldType valueType;
        public final Object defaultValue;

        public Metadata(WireFormat.FieldType keyType, Object defaultKey, WireFormat.FieldType valueType, Object defaultValue)
        {
            this.keyType = keyType;
            this.defaultKey = defaultKey;
            this.valueType = valueType;
            this.defaultValue = defaultValue;
        }
    }


    private MapEntryLite(WireFormat.FieldType keyType, Object defaultKey, WireFormat.FieldType valueType, Object defaultValue)
    {
        metadata = new Metadata(keyType, defaultKey, valueType, defaultValue);
        key = defaultKey;
        value = defaultValue;
    }

    private MapEntryLite(Metadata metadata, Object key, Object value)
    {
        this.metadata = metadata;
        this.key = key;
        this.value = value;
    }

    public Object getKey()
    {
        return key;
    }

    public Object getValue()
    {
        return value;
    }

    public static MapEntryLite newDefaultInstance(WireFormat.FieldType keyType, Object defaultKey, WireFormat.FieldType valueType, Object defaultValue)
    {
        return new MapEntryLite(keyType, defaultKey, valueType, defaultValue);
    }

    static void writeTo(CodedOutputStream output, Metadata metadata, Object key, Object value)
        throws IOException
    {
        FieldSet.writeElement(output, metadata.keyType, 1, key);
        FieldSet.writeElement(output, metadata.valueType, 2, value);
    }

    static int computeSerializedSize(Metadata metadata, Object key, Object value)
    {
        return FieldSet.computeElementSize(metadata.keyType, 1, key) + FieldSet.computeElementSize(metadata.valueType, 2, value);
    }

    static Object parseField(CodedInputStream input, ExtensionRegistryLite extensionRegistry, WireFormat.FieldType type, Object value)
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
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[type.ordinal()])
        {
        case 1: // '\001'
            MessageLite.Builder subBuilder = ((MessageLite)value).toBuilder();
            input.readMessage(subBuilder, extensionRegistry);
            return subBuilder.buildPartial();

        case 2: // '\002'
            return Integer.valueOf(input.readEnum());

        case 3: // '\003'
            throw new RuntimeException("Groups are not allowed in maps.");
        }
        return FieldSet.readPrimitiveField(input, type, true);
    }

    public void serializeTo(CodedOutputStream output, int fieldNumber, Object key, Object value)
        throws IOException
    {
        output.writeTag(fieldNumber, 2);
        output.writeUInt32NoTag(computeSerializedSize(metadata, key, value));
        writeTo(output, metadata, key, value);
    }

    public int computeMessageSize(int fieldNumber, Object key, Object value)
    {
        return CodedOutputStream.computeTagSize(fieldNumber) + CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(metadata, key, value));
    }

    public java.util.Map.Entry parseEntry(ByteString bytes, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return parseEntry(bytes.newCodedInput(), metadata, extensionRegistry);
    }

    static java.util.Map.Entry parseEntry(CodedInputStream input, Metadata metadata, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        Object key = metadata.defaultKey;
        Object value = metadata.defaultValue;
        int tag;
label0:
        do
            do
            {
                tag = input.readTag();
                if(tag == 0)
                    break label0;
                if(tag == WireFormat.makeTag(1, metadata.keyType.getWireType()))
                {
                    key = parseField(input, extensionRegistry, metadata.keyType, key);
                } else
                {
                    if(tag != WireFormat.makeTag(2, metadata.valueType.getWireType()))
                        continue label0;
                    value = parseField(input, extensionRegistry, metadata.valueType, value);
                }
            } while(true);
        while(input.skipField(tag));
        return new java.util.AbstractMap.SimpleImmutableEntry(key, value);
    }

    public void parseInto(MapFieldLite map, CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        int length = input.readRawVarint32();
        int oldLimit = input.pushLimit(length);
        Object key = metadata.defaultKey;
        Object value = metadata.defaultValue;
        int tag;
label0:
        do
            do
            {
                tag = input.readTag();
                if(tag == 0)
                    break label0;
                if(tag == WireFormat.makeTag(1, metadata.keyType.getWireType()))
                {
                    key = parseField(input, extensionRegistry, metadata.keyType, key);
                } else
                {
                    if(tag != WireFormat.makeTag(2, metadata.valueType.getWireType()))
                        continue label0;
                    value = parseField(input, extensionRegistry, metadata.valueType, value);
                }
            } while(true);
        while(input.skipField(tag));
        input.checkLastTagWas(0);
        input.popLimit(oldLimit);
        map.put(key, value);
    }

    Metadata getMetadata()
    {
        return metadata;
    }

    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final Metadata metadata;
    private final Object key;
    private final Object value;
}
