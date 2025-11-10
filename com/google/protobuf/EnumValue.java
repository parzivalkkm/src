// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumValue.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, Option, OptionOrBuilder, 
//            MessageLite, EnumValueOrBuilder, InvalidProtocolBufferException, TypeProto, 
//            CodedOutputStream, UnknownFieldSet, Parser, Descriptors, 
//            Message, ExtensionRegistryLite, CodedInputStream, RepeatedFieldBuilderV3, 
//            AbstractMessageLite, AbstractMessage, AbstractParser, UninitializedMessageException

public final class EnumValue extends GeneratedMessageV3
    implements EnumValueOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements EnumValueOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return TypeProto.internal_static_google_protobuf_EnumValue_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return TypeProto.internal_static_google_protobuf_EnumValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/EnumValue, com/google/protobuf/EnumValue$Builder);
        }

        public Builder clear()
        {
            super.clear();
            name_ = "";
            number_ = 0;
            if(optionsBuilder_ == null)
            {
                options_ = Collections.emptyList();
            } else
            {
                options_ = null;
                optionsBuilder_.clear();
            }
            bitField0_ = bitField0_ & -2;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return TypeProto.internal_static_google_protobuf_EnumValue_descriptor;
        }

        public EnumValue getDefaultInstanceForType()
        {
            return EnumValue.getDefaultInstance();
        }

        public EnumValue build()
        {
            EnumValue result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public EnumValue buildPartial()
        {
            EnumValue result = new EnumValue(this);
            int from_bitField0_ = bitField0_;
            result.name_ = name_;
            result.number_ = number_;
            if(optionsBuilder_ == null)
            {
                if((bitField0_ & 1) != 0)
                {
                    options_ = Collections.unmodifiableList(options_);
                    bitField0_ = bitField0_ & -2;
                }
                result.options_ = options_;
            } else
            {
                result.options_ = optionsBuilder_.build();
            }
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
            if(other instanceof EnumValue)
            {
                return mergeFrom((EnumValue)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(EnumValue other)
        {
            if(other == EnumValue.getDefaultInstance())
                return this;
            if(!other.getName().isEmpty())
            {
                name_ = other.name_;
                onChanged();
            }
            if(other.getNumber() != 0)
                setNumber(other.getNumber());
            if(optionsBuilder_ == null)
            {
                if(!other.options_.isEmpty())
                {
                    if(options_.isEmpty())
                    {
                        options_ = other.options_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureOptionsIsMutable();
                        options_.addAll(other.options_);
                    }
                    onChanged();
                }
            } else
            if(!other.options_.isEmpty())
                if(optionsBuilder_.isEmpty())
                {
                    optionsBuilder_.dispose();
                    optionsBuilder_ = null;
                    options_ = other.options_;
                    bitField0_ = bitField0_ & -2;
                    optionsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getOptionsFieldBuilder() : null;
                } else
                {
                    optionsBuilder_.addAllMessages(other.options_);
                }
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

                    case 16: // '\020'
                        number_ = input.readInt32();
                        break;

                    case 26: // '\032'
                        Option m = (Option)input.readMessage(Option.parser(), extensionRegistry);
                        if(optionsBuilder_ == null)
                        {
                            ensureOptionsIsMutable();
                            options_.add(m);
                        } else
                        {
                            optionsBuilder_.addMessage(m);
                        }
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
            break MISSING_BLOCK_LABEL_185;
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
            name_ = EnumValue.getDefaultInstance().getName();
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

        public int getNumber()
        {
            return number_;
        }

        public Builder setNumber(int value)
        {
            number_ = value;
            onChanged();
            return this;
        }

        public Builder clearNumber()
        {
            number_ = 0;
            onChanged();
            return this;
        }

        private void ensureOptionsIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                options_ = new ArrayList(options_);
                bitField0_ |= 1;
            }
        }

        public List getOptionsList()
        {
            if(optionsBuilder_ == null)
                return Collections.unmodifiableList(options_);
            else
                return optionsBuilder_.getMessageList();
        }

        public int getOptionsCount()
        {
            if(optionsBuilder_ == null)
                return options_.size();
            else
                return optionsBuilder_.getCount();
        }

        public Option getOptions(int index)
        {
            if(optionsBuilder_ == null)
                return (Option)options_.get(index);
            else
                return (Option)optionsBuilder_.getMessage(index);
        }

        public Builder setOptions(int index, Option value)
        {
            if(optionsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureOptionsIsMutable();
                options_.set(index, value);
                onChanged();
            } else
            {
                optionsBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setOptions(int index, Option.Builder builderForValue)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                optionsBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addOptions(Option value)
        {
            if(optionsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureOptionsIsMutable();
                options_.add(value);
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addOptions(int index, Option value)
        {
            if(optionsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureOptionsIsMutable();
                options_.add(index, value);
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addOptions(Option.Builder builderForValue)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.add(builderForValue.build());
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addOptions(int index, Option.Builder builderForValue)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllOptions(Iterable values)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                AbstractMessageLite.Builder.addAll(values, options_);
                onChanged();
            } else
            {
                optionsBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearOptions()
        {
            if(optionsBuilder_ == null)
            {
                options_ = Collections.emptyList();
                bitField0_ = bitField0_ & -2;
                onChanged();
            } else
            {
                optionsBuilder_.clear();
            }
            return this;
        }

        public Builder removeOptions(int index)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.remove(index);
                onChanged();
            } else
            {
                optionsBuilder_.remove(index);
            }
            return this;
        }

        public Option.Builder getOptionsBuilder(int index)
        {
            return (Option.Builder)getOptionsFieldBuilder().getBuilder(index);
        }

        public OptionOrBuilder getOptionsOrBuilder(int index)
        {
            if(optionsBuilder_ == null)
                return (OptionOrBuilder)options_.get(index);
            else
                return (OptionOrBuilder)optionsBuilder_.getMessageOrBuilder(index);
        }

        public List getOptionsOrBuilderList()
        {
            if(optionsBuilder_ != null)
                return optionsBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(options_);
        }

        public Option.Builder addOptionsBuilder()
        {
            return (Option.Builder)getOptionsFieldBuilder().addBuilder(Option.getDefaultInstance());
        }

        public Option.Builder addOptionsBuilder(int index)
        {
            return (Option.Builder)getOptionsFieldBuilder().addBuilder(index, Option.getDefaultInstance());
        }

        public List getOptionsBuilderList()
        {
            return getOptionsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder()
        {
            if(optionsBuilder_ == null)
            {
                optionsBuilder_ = new RepeatedFieldBuilderV3(options_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                options_ = null;
            }
            return optionsBuilder_;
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
        private Object name_;
        private int number_;
        private List options_;
        private RepeatedFieldBuilderV3 optionsBuilder_;

        private Builder()
        {
            name_ = "";
            options_ = Collections.emptyList();
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            name_ = "";
            options_ = Collections.emptyList();
        }


    }


    private EnumValue(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private EnumValue()
    {
        memoizedIsInitialized = -1;
        name_ = "";
        options_ = Collections.emptyList();
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new EnumValue();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return TypeProto.internal_static_google_protobuf_EnumValue_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return TypeProto.internal_static_google_protobuf_EnumValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/EnumValue, com/google/protobuf/EnumValue$Builder);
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

    public int getNumber()
    {
        return number_;
    }

    public List getOptionsList()
    {
        return options_;
    }

    public List getOptionsOrBuilderList()
    {
        return options_;
    }

    public int getOptionsCount()
    {
        return options_.size();
    }

    public Option getOptions(int index)
    {
        return (Option)options_.get(index);
    }

    public OptionOrBuilder getOptionsOrBuilder(int index)
    {
        return (OptionOrBuilder)options_.get(index);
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
        if(number_ != 0)
            output.writeInt32(2, number_);
        for(int i = 0; i < options_.size(); i++)
            output.writeMessage(3, (MessageLite)options_.get(i));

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
        if(number_ != 0)
            size += CodedOutputStream.computeInt32Size(2, number_);
        for(int i = 0; i < options_.size(); i++)
            size += CodedOutputStream.computeMessageSize(3, (MessageLite)options_.get(i));

        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof EnumValue))
            return super.equals(obj);
        EnumValue other = (EnumValue)obj;
        if(!getName().equals(other.getName()))
            return false;
        if(getNumber() != other.getNumber())
            return false;
        if(!getOptionsList().equals(other.getOptionsList()))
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
        hash = 37 * hash + 2;
        hash = 53 * hash + getNumber();
        if(getOptionsCount() > 0)
        {
            hash = 37 * hash + 3;
            hash = 53 * hash + getOptionsList().hashCode();
        }
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static EnumValue parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (EnumValue)PARSER.parseFrom(data);
    }

    public static EnumValue parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (EnumValue)PARSER.parseFrom(data, extensionRegistry);
    }

    public static EnumValue parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (EnumValue)PARSER.parseFrom(data);
    }

    public static EnumValue parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (EnumValue)PARSER.parseFrom(data, extensionRegistry);
    }

    public static EnumValue parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (EnumValue)PARSER.parseFrom(data);
    }

    public static EnumValue parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (EnumValue)PARSER.parseFrom(data, extensionRegistry);
    }

    public static EnumValue parseFrom(InputStream input)
        throws IOException
    {
        return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static EnumValue parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static EnumValue parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (EnumValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static EnumValue parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (EnumValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static EnumValue parseFrom(CodedInputStream input)
        throws IOException
    {
        return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static EnumValue parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(EnumValue prototype)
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

    public static EnumValue getDefaultInstance()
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

    public EnumValue getDefaultInstanceForType()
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
    public static final int NUMBER_FIELD_NUMBER = 2;
    private int number_;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private List options_;
    private byte memoizedIsInitialized;
    private static final EnumValue DEFAULT_INSTANCE = new EnumValue();
    private static final Parser PARSER = new AbstractParser() {

        public EnumValue parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = EnumValue.newBuilder();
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
