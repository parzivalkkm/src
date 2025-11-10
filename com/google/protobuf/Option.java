// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, OptionOrBuilder, Any, 
//            InvalidProtocolBufferException, TypeProto, CodedOutputStream, UnknownFieldSet, 
//            Parser, Descriptors, Message, MessageLite, 
//            AnyOrBuilder, ExtensionRegistryLite, CodedInputStream, SingleFieldBuilderV3, 
//            AbstractMessageLite, AbstractMessage, AbstractParser, UninitializedMessageException

public final class Option extends GeneratedMessageV3
    implements OptionOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements OptionOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return TypeProto.internal_static_google_protobuf_Option_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return TypeProto.internal_static_google_protobuf_Option_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Option, com/google/protobuf/Option$Builder);
        }

        public Builder clear()
        {
            super.clear();
            name_ = "";
            if(valueBuilder_ == null)
            {
                value_ = null;
            } else
            {
                value_ = null;
                valueBuilder_ = null;
            }
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return TypeProto.internal_static_google_protobuf_Option_descriptor;
        }

        public Option getDefaultInstanceForType()
        {
            return Option.getDefaultInstance();
        }

        public Option build()
        {
            Option result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Option buildPartial()
        {
            Option result = new Option(this);
            result.name_ = name_;
            if(valueBuilder_ == null)
                result.value_ = value_;
            else
                result.value_ = (Any)valueBuilder_.build();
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
            if(other instanceof Option)
            {
                return mergeFrom((Option)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Option other)
        {
            if(other == Option.getDefaultInstance())
                return this;
            if(!other.getName().isEmpty())
            {
                name_ = other.name_;
                onChanged();
            }
            if(other.hasValue())
                mergeValue(other.getValue());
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
                        name_ = input.readStringRequireUtf8();
                        break;

                    case 18: // '\022'
                        input.readMessage(getValueFieldBuilder().getBuilder(), extensionRegistry);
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
            break MISSING_BLOCK_LABEL_129;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        public String getName()
        {
            Object ref = name_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                name_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getNameBytes()
        {
            Object ref = name_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                name_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setName(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                name_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearName()
        {
            name_ = Option.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                name_ = value;
                onChanged();
                return this;
            }
        }

        public boolean hasValue()
        {
            return valueBuilder_ != null || value_ != null;
        }

        public Any getValue()
        {
            if(valueBuilder_ == null)
                return value_ != null ? value_ : Any.getDefaultInstance();
            else
                return (Any)valueBuilder_.getMessage();
        }

        public Builder setValue(Any value)
        {
            if(valueBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                value_ = value;
                onChanged();
            } else
            {
                valueBuilder_.setMessage(value);
            }
            return this;
        }

        public Builder setValue(Any.Builder builderForValue)
        {
            if(valueBuilder_ == null)
            {
                value_ = builderForValue.build();
                onChanged();
            } else
            {
                valueBuilder_.setMessage(builderForValue.build());
            }
            return this;
        }

        public Builder mergeValue(Any value)
        {
            if(valueBuilder_ == null)
            {
                if(value_ != null)
                    value_ = Any.newBuilder(value_).mergeFrom(value).buildPartial();
                else
                    value_ = value;
                onChanged();
            } else
            {
                valueBuilder_.mergeFrom(value);
            }
            return this;
        }

        public Builder clearValue()
        {
            if(valueBuilder_ == null)
            {
                value_ = null;
                onChanged();
            } else
            {
                value_ = null;
                valueBuilder_ = null;
            }
            return this;
        }

        public Any.Builder getValueBuilder()
        {
            onChanged();
            return (Any.Builder)getValueFieldBuilder().getBuilder();
        }

        public AnyOrBuilder getValueOrBuilder()
        {
            if(valueBuilder_ != null)
                return (AnyOrBuilder)valueBuilder_.getMessageOrBuilder();
            else
                return value_ != null ? value_ : Any.getDefaultInstance();
        }

        private SingleFieldBuilderV3 getValueFieldBuilder()
        {
            if(valueBuilder_ == null)
            {
                valueBuilder_ = new SingleFieldBuilderV3(getValue(), getParentForChildren(), isClean());
                value_ = null;
            }
            return valueBuilder_;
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

        private Object name_;
        private Any value_;
        private SingleFieldBuilderV3 valueBuilder_;

        private Builder()
        {
            name_ = "";
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            name_ = "";
        }


    }


    private Option(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Option()
    {
        memoizedIsInitialized = -1;
        name_ = "";
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Option();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return TypeProto.internal_static_google_protobuf_Option_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return TypeProto.internal_static_google_protobuf_Option_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Option, com/google/protobuf/Option$Builder);
    }

    public String getName()
    {
        Object ref = name_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            name_ = s;
            return s;
        }
    }

    public ByteString getNameBytes()
    {
        Object ref = name_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            name_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
    }

    public boolean hasValue()
    {
        return value_ != null;
    }

    public Any getValue()
    {
        return value_ != null ? value_ : Any.getDefaultInstance();
    }

    public AnyOrBuilder getValueOrBuilder()
    {
        return getValue();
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
        if(!GeneratedMessageV3.isStringEmpty(name_))
            GeneratedMessageV3.writeString(output, 1, name_);
        if(value_ != null)
            output.writeMessage(2, getValue());
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(!GeneratedMessageV3.isStringEmpty(name_))
            size += GeneratedMessageV3.computeStringSize(1, name_);
        if(value_ != null)
            size += CodedOutputStream.computeMessageSize(2, getValue());
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Option))
            return super.equals(obj);
        Option other = (Option)obj;
        if(!getName().equals(other.getName()))
            return false;
        if(hasValue() != other.hasValue())
            return false;
        if(hasValue() && !getValue().equals(other.getValue()))
            return false;
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
            return memoizedHashCode;
        int hash = 41;
        hash = 19 * hash + getDescriptor().hashCode();
        hash = 37 * hash + 1;
        hash = 53 * hash + getName().hashCode();
        if(hasValue())
        {
            hash = 37 * hash + 2;
            hash = 53 * hash + getValue().hashCode();
        }
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Option parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Option)PARSER.parseFrom(data);
    }

    public static Option parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Option)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Option parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Option)PARSER.parseFrom(data);
    }

    public static Option parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Option)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Option parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Option)PARSER.parseFrom(data);
    }

    public static Option parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Option)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Option parseFrom(InputStream input)
        throws IOException
    {
        return (Option)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Option parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Option)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Option parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Option)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Option parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Option)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Option parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Option)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Option parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Option)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Option prototype)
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

    public static Option getDefaultInstance()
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

    public Option getDefaultInstanceForType()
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
    public static final int NAME_FIELD_NUMBER = 1;
    private volatile Object name_;
    public static final int VALUE_FIELD_NUMBER = 2;
    private Any value_;
    private byte memoizedIsInitialized;
    private static final Option DEFAULT_INSTANCE = new Option();
    private static final Parser PARSER = new AbstractParser() {

        public Option parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Option.newBuilder();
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
