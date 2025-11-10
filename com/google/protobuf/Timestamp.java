// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timestamp.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, TimestampOrBuilder, InvalidProtocolBufferException, TimestampProto, 
//            CodedOutputStream, UnknownFieldSet, Internal, Parser, 
//            Descriptors, Message, MessageLite, ExtensionRegistryLite, 
//            ByteString, CodedInputStream, AbstractMessage, AbstractMessageLite, 
//            AbstractParser, UninitializedMessageException

public final class Timestamp extends GeneratedMessageV3
    implements TimestampOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements TimestampOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return TimestampProto.internal_static_google_protobuf_Timestamp_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return TimestampProto.internal_static_google_protobuf_Timestamp_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Timestamp, com/google/protobuf/Timestamp$Builder);
        }

        public Builder clear()
        {
            super.clear();
            seconds_ = 0L;
            nanos_ = 0;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return TimestampProto.internal_static_google_protobuf_Timestamp_descriptor;
        }

        public Timestamp getDefaultInstanceForType()
        {
            return Timestamp.getDefaultInstance();
        }

        public Timestamp build()
        {
            Timestamp result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Timestamp buildPartial()
        {
            Timestamp result = new Timestamp(this);
            result.seconds_ = seconds_;
            result.nanos_ = nanos_;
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
            if(other instanceof Timestamp)
            {
                return mergeFrom((Timestamp)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Timestamp other)
        {
            if(other == Timestamp.getDefaultInstance())
                return this;
            if(other.getSeconds() != 0L)
                setSeconds(other.getSeconds());
            if(other.getNanos() != 0)
                setNanos(other.getNanos());
            mergeUnknownFields(other.getUnknownFields());
            onChanged();
            return this;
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

                    case 8: // '\b'
                        seconds_ = input.readInt64();
                        break;

                    case 16: // '\020'
                        nanos_ = input.readInt32();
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
            break MISSING_BLOCK_LABEL_125;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        public long getSeconds()
        {
            return seconds_;
        }

        public Builder setSeconds(long value)
        {
            seconds_ = value;
            onChanged();
            return this;
        }

        public Builder clearSeconds()
        {
            seconds_ = 0L;
            onChanged();
            return this;
        }

        public int getNanos()
        {
            return nanos_;
        }

        public Builder setNanos(int value)
        {
            nanos_ = value;
            onChanged();
            return this;
        }

        public Builder clearNanos()
        {
            nanos_ = 0;
            onChanged();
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

        private long seconds_;
        private int nanos_;

        private Builder()
        {
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
        }


    }


    private Timestamp(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Timestamp()
    {
        memoizedIsInitialized = -1;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Timestamp();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return TimestampProto.internal_static_google_protobuf_Timestamp_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return TimestampProto.internal_static_google_protobuf_Timestamp_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Timestamp, com/google/protobuf/Timestamp$Builder);
    }

    public long getSeconds()
    {
        return seconds_;
    }

    public int getNanos()
    {
        return nanos_;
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
        if(seconds_ != 0L)
            output.writeInt64(1, seconds_);
        if(nanos_ != 0)
            output.writeInt32(2, nanos_);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(seconds_ != 0L)
            size += CodedOutputStream.computeInt64Size(1, seconds_);
        if(nanos_ != 0)
            size += CodedOutputStream.computeInt32Size(2, nanos_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Timestamp))
            return super.equals(obj);
        Timestamp other = (Timestamp)obj;
        if(getSeconds() != other.getSeconds())
            return false;
        if(getNanos() != other.getNanos())
            return false;
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
        {
            return memoizedHashCode;
        } else
        {
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + Internal.hashLong(getSeconds());
            hash = 37 * hash + 2;
            hash = 53 * hash + getNanos();
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
            return hash;
        }
    }

    public static Timestamp parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Timestamp)PARSER.parseFrom(data);
    }

    public static Timestamp parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Timestamp)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Timestamp parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Timestamp)PARSER.parseFrom(data);
    }

    public static Timestamp parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Timestamp)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Timestamp parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Timestamp)PARSER.parseFrom(data);
    }

    public static Timestamp parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Timestamp)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Timestamp parseFrom(InputStream input)
        throws IOException
    {
        return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Timestamp parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Timestamp parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Timestamp)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Timestamp parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Timestamp)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Timestamp parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Timestamp parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Timestamp prototype)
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

    public static Timestamp getDefaultInstance()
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

    public Timestamp getDefaultInstanceForType()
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
    public static final int SECONDS_FIELD_NUMBER = 1;
    private long seconds_;
    public static final int NANOS_FIELD_NUMBER = 2;
    private int nanos_;
    private byte memoizedIsInitialized;
    private static final Timestamp DEFAULT_INSTANCE = new Timestamp();
    private static final Parser PARSER = new AbstractParser() {

        public Timestamp parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Timestamp.newBuilder();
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
