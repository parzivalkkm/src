// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Struct.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, Value, StructOrBuilder, InvalidProtocolBufferException, 
//            StructProto, MapField, UnknownFieldSet, MapEntry, 
//            CodedOutputStream, Parser, Descriptors, Message, 
//            MessageLite, ExtensionRegistryLite, ByteString, CodedInputStream, 
//            AbstractMessage, AbstractMessageLite, AbstractParser, UninitializedMessageException, 
//            WireFormat

public final class Struct extends GeneratedMessageV3
    implements StructOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements StructOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return StructProto.internal_static_google_protobuf_Struct_descriptor;
        }

        protected MapField internalGetMapField(int number)
        {
            switch(number)
            {
            case 1: // '\001'
                return internalGetFields();
            }
            throw new RuntimeException((new StringBuilder()).append("Invalid map field number: ").append(number).toString());
        }

        protected MapField internalGetMutableMapField(int number)
        {
            switch(number)
            {
            case 1: // '\001'
                return internalGetMutableFields();
            }
            throw new RuntimeException((new StringBuilder()).append("Invalid map field number: ").append(number).toString());
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return StructProto.internal_static_google_protobuf_Struct_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Struct, com/google/protobuf/Struct$Builder);
        }

        public Builder clear()
        {
            super.clear();
            internalGetMutableFields().clear();
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return StructProto.internal_static_google_protobuf_Struct_descriptor;
        }

        public Struct getDefaultInstanceForType()
        {
            return Struct.getDefaultInstance();
        }

        public Struct build()
        {
            Struct result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Struct buildPartial()
        {
            Struct result = new Struct(this);
            int from_bitField0_ = bitField0_;
            result.fields_ = internalGetFields();
            result.fields_.makeImmutable();
            onBuilt();
            return result;
        }

        public Builder clone()
        {
            return (Builder)super.clone();
        }

        public Builder setField(Descriptors.FieldDescriptor field, Object value)
        {
            return (Builder)super.setField(field, value);
        }

        public Builder clearField(Descriptors.FieldDescriptor field)
        {
            return (Builder)super.clearField(field);
        }

        public Builder clearOneof(Descriptors.OneofDescriptor oneof)
        {
            return (Builder)super.clearOneof(oneof);
        }

        public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            return (Builder)super.setRepeatedField(field, index, value);
        }

        public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            return (Builder)super.addRepeatedField(field, value);
        }

        public Builder mergeFrom(Message other)
        {
            if(other instanceof Struct)
            {
                return mergeFrom((Struct)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Struct other)
        {
            if(other == Struct.getDefaultInstance())
            {
                return this;
            } else
            {
                internalGetMutableFields().mergeFrom(other.internalGetFields());
                mergeUnknownFields(other.getUnknownFields());
                onChanged();
                return this;
            }
        }

        public final boolean isInitialized()
        {
            return true;
        }

        public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            if(extensionRegistry == null)
                throw new NullPointerException();
            try
            {
                boolean done = false;
                do
                {
                    if(done)
                        break;
                    int tag = input.readTag();
                    switch(tag)
                    {
                    case 0: // '\0'
                        done = true;
                        break;

                    case 10: // '\n'
                        MapEntry fields__ = (MapEntry)input.readMessage(FieldsDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistry);
                        internalGetMutableFields().getMutableMap().put(fields__.getKey(), fields__.getValue());
                        break;

                    default:
                        if(!super.parseUnknownField(input, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.unwrapIOException();
            }
            onChanged();
            break MISSING_BLOCK_LABEL_137;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        private MapField internalGetFields()
        {
            if(fields_ == null)
                return MapField.emptyMapField(FieldsDefaultEntryHolder.defaultEntry);
            else
                return fields_;
        }

        private MapField internalGetMutableFields()
        {
            onChanged();
            if(fields_ == null)
                fields_ = MapField.newMapField(FieldsDefaultEntryHolder.defaultEntry);
            if(!fields_.isMutable())
                fields_ = fields_.copy();
            return fields_;
        }

        public int getFieldsCount()
        {
            return internalGetFields().getMap().size();
        }

        public boolean containsFields(String key)
        {
            if(key == null)
                throw new NullPointerException("map key");
            else
                return internalGetFields().getMap().containsKey(key);
        }

        /**
         * @deprecated Method getFields is deprecated
         */

        public Map getFields()
        {
            return getFieldsMap();
        }

        public Map getFieldsMap()
        {
            return internalGetFields().getMap();
        }

        public Value getFieldsOrDefault(String key, Value defaultValue)
        {
            if(key == null)
            {
                throw new NullPointerException("map key");
            } else
            {
                Map map = internalGetFields().getMap();
                return map.containsKey(key) ? (Value)map.get(key) : defaultValue;
            }
        }

        public Value getFieldsOrThrow(String key)
        {
            if(key == null)
                throw new NullPointerException("map key");
            Map map = internalGetFields().getMap();
            if(!map.containsKey(key))
                throw new IllegalArgumentException();
            else
                return (Value)map.get(key);
        }

        public Builder clearFields()
        {
            internalGetMutableFields().getMutableMap().clear();
            return this;
        }

        public Builder removeFields(String key)
        {
            if(key == null)
            {
                throw new NullPointerException("map key");
            } else
            {
                internalGetMutableFields().getMutableMap().remove(key);
                return this;
            }
        }

        /**
         * @deprecated Method getMutableFields is deprecated
         */

        public Map getMutableFields()
        {
            return internalGetMutableFields().getMutableMap();
        }

        public Builder putFields(String key, Value value)
        {
            if(key == null)
                throw new NullPointerException("map key");
            if(value == null)
            {
                throw new NullPointerException("map value");
            } else
            {
                internalGetMutableFields().getMutableMap().put(key, value);
                return this;
            }
        }

        public Builder putAllFields(Map values)
        {
            internalGetMutableFields().getMutableMap().putAll(values);
            return this;
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFields)
        {
            return (Builder)super.setUnknownFields(unknownFields);
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
        {
            return (Builder)super.mergeUnknownFields(unknownFields);
        }

        public volatile GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return setUnknownFields(unknownfieldset);
        }

        public volatile GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile GeneratedMessageV3.Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile GeneratedMessageV3.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile GeneratedMessageV3.Builder clear()
        {
            return clear();
        }

        public volatile GeneratedMessageV3.Builder clone()
        {
            return clone();
        }

        public volatile AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile AbstractMessage.Builder mergeFrom(Message message)
        {
            return mergeFrom(message);
        }

        public volatile AbstractMessage.Builder clear()
        {
            return clear();
        }

        public volatile AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile AbstractMessage.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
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

        public volatile Message.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile Message.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile Message.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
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

        public volatile Message.Builder mergeFrom(Message message)
        {
            return mergeFrom(message);
        }

        public volatile Message.Builder clear()
        {
            return clear();
        }

        public volatile MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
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

        public volatile MessageLite.Builder clear()
        {
            return clear();
        }

        public volatile MessageLite getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile Message getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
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

        private int bitField0_;
        private MapField fields_;

        private Builder()
        {
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
        }


    }

    private static final class FieldsDefaultEntryHolder
    {

        static final MapEntry defaultEntry;

        static 
        {
            defaultEntry = MapEntry.newDefaultInstance(StructProto.internal_static_google_protobuf_Struct_FieldsEntry_descriptor, WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.getDefaultInstance());
        }

        private FieldsDefaultEntryHolder()
        {
        }
    }


    private Struct(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Struct()
    {
        memoizedIsInitialized = -1;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Struct();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return StructProto.internal_static_google_protobuf_Struct_descriptor;
    }

    protected MapField internalGetMapField(int number)
    {
        switch(number)
        {
        case 1: // '\001'
            return internalGetFields();
        }
        throw new RuntimeException((new StringBuilder()).append("Invalid map field number: ").append(number).toString());
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return StructProto.internal_static_google_protobuf_Struct_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Struct, com/google/protobuf/Struct$Builder);
    }

    private MapField internalGetFields()
    {
        if(fields_ == null)
            return MapField.emptyMapField(FieldsDefaultEntryHolder.defaultEntry);
        else
            return fields_;
    }

    public int getFieldsCount()
    {
        return internalGetFields().getMap().size();
    }

    public boolean containsFields(String key)
    {
        if(key == null)
            throw new NullPointerException("map key");
        else
            return internalGetFields().getMap().containsKey(key);
    }

    /**
     * @deprecated Method getFields is deprecated
     */

    public Map getFields()
    {
        return getFieldsMap();
    }

    public Map getFieldsMap()
    {
        return internalGetFields().getMap();
    }

    public Value getFieldsOrDefault(String key, Value defaultValue)
    {
        if(key == null)
        {
            throw new NullPointerException("map key");
        } else
        {
            Map map = internalGetFields().getMap();
            return map.containsKey(key) ? (Value)map.get(key) : defaultValue;
        }
    }

    public Value getFieldsOrThrow(String key)
    {
        if(key == null)
            throw new NullPointerException("map key");
        Map map = internalGetFields().getMap();
        if(!map.containsKey(key))
            throw new IllegalArgumentException();
        else
            return (Value)map.get(key);
    }

    public final boolean isInitialized()
    {
        byte isInitialized = memoizedIsInitialized;
        if(isInitialized == 1)
            return true;
        if(isInitialized == 0)
        {
            return false;
        } else
        {
            memoizedIsInitialized = 1;
            return true;
        }
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        GeneratedMessageV3.serializeStringMapTo(output, internalGetFields(), FieldsDefaultEntryHolder.defaultEntry, 1);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        for(Iterator iterator = internalGetFields().getMap().entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            MapEntry fields__ = FieldsDefaultEntryHolder.defaultEntry.newBuilderForType().setKey(entry.getKey()).setValue(entry.getValue()).build();
            size += CodedOutputStream.computeMessageSize(1, fields__);
        }

        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Struct))
            return super.equals(obj);
        Struct other = (Struct)obj;
        if(!internalGetFields().equals(other.internalGetFields()))
            return false;
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
            return memoizedHashCode;
        int hash = 41;
        hash = 19 * hash + getDescriptor().hashCode();
        if(!internalGetFields().getMap().isEmpty())
        {
            hash = 37 * hash + 1;
            hash = 53 * hash + internalGetFields().hashCode();
        }
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Struct parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Struct)PARSER.parseFrom(data);
    }

    public static Struct parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Struct)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Struct parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Struct)PARSER.parseFrom(data);
    }

    public static Struct parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Struct)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Struct parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Struct)PARSER.parseFrom(data);
    }

    public static Struct parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Struct)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Struct parseFrom(InputStream input)
        throws IOException
    {
        return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Struct parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Struct parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Struct)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Struct parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Struct)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Struct parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Struct parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Struct prototype)
    {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    public Builder toBuilder()
    {
        return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
    }

    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent parent)
    {
        Builder builder = new Builder(parent);
        return builder;
    }

    public static Struct getDefaultInstance()
    {
        return DEFAULT_INSTANCE;
    }

    public static Parser parser()
    {
        return PARSER;
    }

    public Parser getParserForType()
    {
        return PARSER;
    }

    public Struct getDefaultInstanceForType()
    {
        return DEFAULT_INSTANCE;
    }

    protected volatile Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderparent)
    {
        return newBuilderForType(builderparent);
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


    private static final long serialVersionUID = 0L;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private MapField fields_;
    private byte memoizedIsInitialized;
    private static final Struct DEFAULT_INSTANCE = new Struct();
    private static final Parser PARSER = new AbstractParser() {

        public Struct parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Struct.newBuilder();
            try
            {
                builder.mergeFrom(input, extensionRegistry);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(builder.buildPartial());
            }
            catch(UninitializedMessageException e)
            {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(builder.buildPartial());
            }
            return builder.buildPartial();
        }

        public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return parsePartialFrom(codedinputstream, extensionregistrylite);
        }

    }
;




}
