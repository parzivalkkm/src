// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapEntry.java

package com.google.protobuf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractMessage, InvalidProtocolBufferException, MessageLite, CodedInputStream, 
//            ExtensionRegistryLite, MapEntryLite, Descriptors, UnknownFieldSet, 
//            WireFormat, Message, CodedOutputStream, Parser, 
//            AbstractMessageLite, AbstractParser

public final class MapEntry extends AbstractMessage
{
    public static class Builder extends AbstractMessage.Builder
    {

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        public Builder setKey(Object key)
        {
            this.key = key;
            hasKey = true;
            return this;
        }

        public Builder clearKey()
        {
            key = metadata.defaultKey;
            hasKey = false;
            return this;
        }

        public Builder setValue(Object value)
        {
            this.value = value;
            hasValue = true;
            return this;
        }

        public Builder clearValue()
        {
            value = metadata.defaultValue;
            hasValue = false;
            return this;
        }

        public MapEntry build()
        {
            MapEntry result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public MapEntry buildPartial()
        {
            return new MapEntry(metadata, key, value);
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return metadata.descriptor;
        }

        private void checkFieldDescriptor(Descriptors.FieldDescriptor field)
        {
            if(field.getContainingType() != metadata.descriptor)
                throw new RuntimeException((new StringBuilder()).append("Wrong FieldDescriptor \"").append(field.getFullName()).append("\" used in message \"").append(metadata.descriptor.getFullName()).toString());
            else
                return;
        }

        public Message.Builder newBuilderForField(Descriptors.FieldDescriptor field)
        {
            checkFieldDescriptor(field);
            if(field.getNumber() != 2 || field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                throw new RuntimeException((new StringBuilder()).append("\"").append(field.getFullName()).append("\" is not a message value field.").toString());
            else
                return ((Message)value).newBuilderForType();
        }

        public Builder setField(Descriptors.FieldDescriptor field, Object value)
        {
            checkFieldDescriptor(field);
            if(value == null)
                throw new NullPointerException((new StringBuilder()).append(field.getFullName()).append(" is null").toString());
            if(field.getNumber() == 1)
            {
                setKey(value);
            } else
            {
                if(field.getType() == Descriptors.FieldDescriptor.Type.ENUM)
                    value = Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber());
                else
                if(field.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !metadata.defaultValue.getClass().isInstance(value))
                    value = ((Message)metadata.defaultValue).toBuilder().mergeFrom((Message)value).build();
                setValue(value);
            }
            return this;
        }

        public Builder clearField(Descriptors.FieldDescriptor field)
        {
            checkFieldDescriptor(field);
            if(field.getNumber() == 1)
                clearKey();
            else
                clearValue();
            return this;
        }

        public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFields)
        {
            return this;
        }

        public MapEntry getDefaultInstanceForType()
        {
            return new MapEntry(metadata, metadata.defaultKey, metadata.defaultValue);
        }

        public boolean isInitialized()
        {
            return MapEntry.isInitialized(metadata, value);
        }

        public Map getAllFields()
        {
            TreeMap result = new TreeMap();
            Iterator iterator = metadata.descriptor.getFields().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
                if(hasField(field))
                    result.put(field, getField(field));
            } while(true);
            return Collections.unmodifiableMap(result);
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            checkFieldDescriptor(field);
            return field.getNumber() != 1 ? hasValue : hasKey;
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            checkFieldDescriptor(field);
            Object result = field.getNumber() != 1 ? getValue() : getKey();
            if(field.getType() == Descriptors.FieldDescriptor.Type.ENUM)
                result = field.getEnumType().findValueByNumberCreatingIfUnknown(((Integer)result).intValue());
            return result;
        }

        public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
        {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
        {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        public UnknownFieldSet getUnknownFields()
        {
            return UnknownFieldSet.getDefaultInstance();
        }

        public Builder clone()
        {
            return new Builder(metadata, key, value, hasKey, hasValue);
        }

        public volatile AbstractMessage.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return setUnknownFields(unknownfieldset);
        }

        public volatile Message.Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile Message.Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile Message.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile Message.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile Message.Builder clone()
        {
            return clone();
        }

        public volatile Message buildPartial()
        {
            return buildPartial();
        }

        public volatile Message build()
        {
            return build();
        }

        public volatile MessageLite.Builder clone()
        {
            return clone();
        }

        public volatile MessageLite buildPartial()
        {
            return buildPartial();
        }

        public volatile MessageLite build()
        {
            return build();
        }

        public volatile MessageLite getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile Message getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile AbstractMessageLite.Builder clone()
        {
            return clone();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        private final Metadata metadata;
        private Object key;
        private Object value;
        private boolean hasKey;
        private boolean hasValue;

        private Builder(Metadata metadata)
        {
            this(metadata, metadata.defaultKey, metadata.defaultValue, false, false);
        }

        private Builder(Metadata metadata, Object key, Object value, boolean hasKey, boolean hasValue)
        {
            this.metadata = metadata;
            this.key = key;
            this.value = value;
            this.hasKey = hasKey;
            this.hasValue = hasValue;
        }


    }

    private static final class Metadata extends MapEntryLite.Metadata
    {

        public final Descriptors.Descriptor descriptor;
        public final Parser parser = new AbstractParser() {

            public MapEntry parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new MapEntry(Metadata.this, input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

            final Metadata this$0;

                
                {
                    this.this$0 = Metadata.this;
                    super();
                }
        }
;

        public Metadata(Descriptors.Descriptor descriptor, MapEntry defaultInstance, WireFormat.FieldType keyType, WireFormat.FieldType valueType)
        {
            super(keyType, defaultInstance.key, valueType, defaultInstance.value);
            this.descriptor = descriptor;
        }
    }


    private MapEntry(Descriptors.Descriptor descriptor, WireFormat.FieldType keyType, Object defaultKey, WireFormat.FieldType valueType, Object defaultValue)
    {
        cachedSerializedSize = -1;
        key = defaultKey;
        value = defaultValue;
        metadata = new Metadata(descriptor, this, keyType, valueType);
    }

    private MapEntry(Metadata metadata, Object key, Object value)
    {
        cachedSerializedSize = -1;
        this.key = key;
        this.value = value;
        this.metadata = metadata;
    }

    private MapEntry(Metadata metadata, CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        cachedSerializedSize = -1;
        try
        {
            this.metadata = metadata;
            java.util.Map.Entry entry = MapEntryLite.parseEntry(input, metadata, extensionRegistry);
            key = entry.getKey();
            value = entry.getValue();
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.setUnfinishedMessage(this);
        }
        catch(IOException e)
        {
            throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
        }
    }

    public static MapEntry newDefaultInstance(Descriptors.Descriptor descriptor, WireFormat.FieldType keyType, Object defaultKey, WireFormat.FieldType valueType, Object defaultValue)
    {
        return new MapEntry(descriptor, keyType, defaultKey, valueType, defaultValue);
    }

    public Object getKey()
    {
        return key;
    }

    public Object getValue()
    {
        return value;
    }

    public int getSerializedSize()
    {
        if(cachedSerializedSize != -1)
        {
            return cachedSerializedSize;
        } else
        {
            int size = MapEntryLite.computeSerializedSize(metadata, key, value);
            cachedSerializedSize = size;
            return size;
        }
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        MapEntryLite.writeTo(output, metadata, key, value);
    }

    public boolean isInitialized()
    {
        return isInitialized(metadata, value);
    }

    public Parser getParserForType()
    {
        return metadata.parser;
    }

    public Builder newBuilderForType()
    {
        return new Builder(metadata);
    }

    public Builder toBuilder()
    {
        return new Builder(metadata, key, value, true, true);
    }

    public MapEntry getDefaultInstanceForType()
    {
        return new MapEntry(metadata, metadata.defaultKey, metadata.defaultValue);
    }

    public Descriptors.Descriptor getDescriptorForType()
    {
        return metadata.descriptor;
    }

    public Map getAllFields()
    {
        TreeMap result = new TreeMap();
        Iterator iterator = metadata.descriptor.getFields().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
            if(hasField(field))
                result.put(field, getField(field));
        } while(true);
        return Collections.unmodifiableMap(result);
    }

    private void checkFieldDescriptor(Descriptors.FieldDescriptor field)
    {
        if(field.getContainingType() != metadata.descriptor)
            throw new RuntimeException((new StringBuilder()).append("Wrong FieldDescriptor \"").append(field.getFullName()).append("\" used in message \"").append(metadata.descriptor.getFullName()).toString());
        else
            return;
    }

    public boolean hasField(Descriptors.FieldDescriptor field)
    {
        checkFieldDescriptor(field);
        return true;
    }

    public Object getField(Descriptors.FieldDescriptor field)
    {
        checkFieldDescriptor(field);
        Object result = field.getNumber() != 1 ? getValue() : getKey();
        if(field.getType() == Descriptors.FieldDescriptor.Type.ENUM)
            result = field.getEnumType().findValueByNumberCreatingIfUnknown(((Integer)result).intValue());
        return result;
    }

    public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
    {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
    {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    public UnknownFieldSet getUnknownFields()
    {
        return UnknownFieldSet.getDefaultInstance();
    }

    private static boolean isInitialized(Metadata metadata, Object value)
    {
        if(metadata.valueType.getJavaType() == WireFormat.JavaType.MESSAGE)
            return ((MessageLite)value).isInitialized();
        else
            return true;
    }

    final Metadata getMetadata()
    {
        return metadata;
    }

    public volatile Message.Builder toBuilder()
    {
        return toBuilder();
    }

    public volatile Message.Builder newBuilderForType()
    {
        return newBuilderForType();
    }

    public volatile MessageLite.Builder toBuilder()
    {
        return toBuilder();
    }

    public volatile MessageLite.Builder newBuilderForType()
    {
        return newBuilderForType();
    }

    public volatile MessageLite getDefaultInstanceForType()
    {
        return getDefaultInstanceForType();
    }

    public volatile Message getDefaultInstanceForType()
    {
        return getDefaultInstanceForType();
    }



    private final Object key;
    private final Object value;
    private final Metadata metadata;
    private volatile int cachedSerializedSize;



}
