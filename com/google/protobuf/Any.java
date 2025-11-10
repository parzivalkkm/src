// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Any.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, Message, InvalidProtocolBufferException, ByteString, 
//            AnyOrBuilder, AnyProto, Internal, Parser, 
//            CodedOutputStream, UnknownFieldSet, Descriptors, MessageLite, 
//            ExtensionRegistryLite, CodedInputStream, AbstractMessageLite, AbstractMessage, 
//            AbstractParser, UninitializedMessageException

public final class Any extends GeneratedMessageV3
    implements AnyOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements AnyOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return AnyProto.internal_static_google_protobuf_Any_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return AnyProto.internal_static_google_protobuf_Any_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Any, com/google/protobuf/Any$Builder);
        }

        public Builder clear()
        {
            super.clear();
            typeUrl_ = "";
            value_ = ByteString.EMPTY;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return AnyProto.internal_static_google_protobuf_Any_descriptor;
        }

        public Any getDefaultInstanceForType()
        {
            return Any.getDefaultInstance();
        }

        public Any build()
        {
            Any result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Any buildPartial()
        {
            Any result = new Any(this);
            result.typeUrl_ = typeUrl_;
            result.value_ = value_;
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
            if(other instanceof Any)
            {
                return mergeFrom((Any)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Any other)
        {
            if(other == Any.getDefaultInstance())
                return this;
            if(!other.getTypeUrl().isEmpty())
            {
                typeUrl_ = other.typeUrl_;
                onChanged();
            }
            if(other.getValue() != ByteString.EMPTY)
                setValue(other.getValue());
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

                    case 10: // '\n'
                        typeUrl_ = input.readStringRequireUtf8();
                        break;

                    case 18: // '\022'
                        value_ = input.readBytes();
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

        public String getTypeUrl()
        {
            Object ref = typeUrl_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                typeUrl_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getTypeUrlBytes()
        {
            Object ref = typeUrl_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                typeUrl_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setTypeUrl(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                typeUrl_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearTypeUrl()
        {
            typeUrl_ = Any.getDefaultInstance().getTypeUrl();
            onChanged();
            return this;
        }

        public Builder setTypeUrlBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                typeUrl_ = value;
                onChanged();
                return this;
            }
        }

        public ByteString getValue()
        {
            return value_;
        }

        public Builder setValue(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                value_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearValue()
        {
            value_ = Any.getDefaultInstance().getValue();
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

        private Object typeUrl_;
        private ByteString value_;

        private Builder()
        {
            typeUrl_ = "";
            value_ = ByteString.EMPTY;
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            typeUrl_ = "";
            value_ = ByteString.EMPTY;
        }


    }


    private Any(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Any()
    {
        memoizedIsInitialized = -1;
        typeUrl_ = "";
        value_ = ByteString.EMPTY;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Any();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return AnyProto.internal_static_google_protobuf_Any_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return AnyProto.internal_static_google_protobuf_Any_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Any, com/google/protobuf/Any$Builder);
    }

    private static String getTypeUrl(String typeUrlPrefix, Descriptors.Descriptor descriptor)
    {
        return typeUrlPrefix.endsWith("/") ? (new StringBuilder()).append(typeUrlPrefix).append(descriptor.getFullName()).toString() : (new StringBuilder()).append(typeUrlPrefix).append("/").append(descriptor.getFullName()).toString();
    }

    private static String getTypeNameFromTypeUrl(String typeUrl)
    {
        int pos = typeUrl.lastIndexOf('/');
        return pos != -1 ? typeUrl.substring(pos + 1) : "";
    }

    public static Any pack(Message message)
    {
        return newBuilder().setTypeUrl(getTypeUrl("type.googleapis.com", message.getDescriptorForType())).setValue(message.toByteString()).build();
    }

    public static Any pack(Message message, String typeUrlPrefix)
    {
        return newBuilder().setTypeUrl(getTypeUrl(typeUrlPrefix, message.getDescriptorForType())).setValue(message.toByteString()).build();
    }

    public boolean is(Class clazz)
    {
        Message defaultInstance = (Message)Internal.getDefaultInstance(clazz);
        return getTypeNameFromTypeUrl(getTypeUrl()).equals(defaultInstance.getDescriptorForType().getFullName());
    }

    public Message unpack(Class clazz)
        throws InvalidProtocolBufferException
    {
        boolean invalidClazz = false;
        if(cachedUnpackValue != null)
        {
            if(cachedUnpackValue.getClass() == clazz)
                return cachedUnpackValue;
            invalidClazz = true;
        }
        if(invalidClazz || !is(clazz))
        {
            throw new InvalidProtocolBufferException("Type of the Any message does not match the given class.");
        } else
        {
            Message defaultInstance = (Message)Internal.getDefaultInstance(clazz);
            Message result = (Message)defaultInstance.getParserForType().parseFrom(getValue());
            cachedUnpackValue = result;
            return result;
        }
    }

    public String getTypeUrl()
    {
        Object ref = typeUrl_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            typeUrl_ = s;
            return s;
        }
    }

    public ByteString getTypeUrlBytes()
    {
        Object ref = typeUrl_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            typeUrl_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
    }

    public ByteString getValue()
    {
        return value_;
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
        if(!GeneratedMessageV3.isStringEmpty(typeUrl_))
            GeneratedMessageV3.writeString(output, 1, typeUrl_);
        if(!value_.isEmpty())
            output.writeBytes(2, value_);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(!GeneratedMessageV3.isStringEmpty(typeUrl_))
            size += GeneratedMessageV3.computeStringSize(1, typeUrl_);
        if(!value_.isEmpty())
            size += CodedOutputStream.computeBytesSize(2, value_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Any))
            return super.equals(obj);
        Any other = (Any)obj;
        if(!getTypeUrl().equals(other.getTypeUrl()))
            return false;
        if(!getValue().equals(other.getValue()))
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
            hash = 53 * hash + getTypeUrl().hashCode();
            hash = 37 * hash + 2;
            hash = 53 * hash + getValue().hashCode();
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
            return hash;
        }
    }

    public static Any parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Any)PARSER.parseFrom(data);
    }

    public static Any parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Any)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Any parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Any)PARSER.parseFrom(data);
    }

    public static Any parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Any)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Any parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Any)PARSER.parseFrom(data);
    }

    public static Any parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Any)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Any parseFrom(InputStream input)
        throws IOException
    {
        return (Any)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Any parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Any)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Any parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Any)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Any parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Any)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Any parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Any)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Any parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Any)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Any prototype)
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

    public static Any getDefaultInstance()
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

    public Any getDefaultInstanceForType()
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
    private volatile Message cachedUnpackValue;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    private volatile Object typeUrl_;
    public static final int VALUE_FIELD_NUMBER = 2;
    private ByteString value_;
    private byte memoizedIsInitialized;
    private static final Any DEFAULT_INSTANCE = new Any();
    private static final Parser PARSER = new AbstractParser() {

        public Any parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Any.newBuilder();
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
