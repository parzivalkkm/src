// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListValue.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, Value, ValueOrBuilder, MessageLite, 
//            ListValueOrBuilder, InvalidProtocolBufferException, StructProto, CodedOutputStream, 
//            UnknownFieldSet, Parser, Descriptors, Message, 
//            ExtensionRegistryLite, ByteString, CodedInputStream, RepeatedFieldBuilderV3, 
//            AbstractMessage, AbstractMessageLite, AbstractParser, UninitializedMessageException

public final class ListValue extends GeneratedMessageV3
    implements ListValueOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements ListValueOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return StructProto.internal_static_google_protobuf_ListValue_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/ListValue, com/google/protobuf/ListValue$Builder);
        }

        public Builder clear()
        {
            super.clear();
            if(valuesBuilder_ == null)
            {
                values_ = Collections.emptyList();
            } else
            {
                values_ = null;
                valuesBuilder_.clear();
            }
            bitField0_ = bitField0_ & -2;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return StructProto.internal_static_google_protobuf_ListValue_descriptor;
        }

        public ListValue getDefaultInstanceForType()
        {
            return ListValue.getDefaultInstance();
        }

        public ListValue build()
        {
            ListValue result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public ListValue buildPartial()
        {
            ListValue result = new ListValue(this);
            int from_bitField0_ = bitField0_;
            if(valuesBuilder_ == null)
            {
                if((bitField0_ & 1) != 0)
                {
                    values_ = Collections.unmodifiableList(values_);
                    bitField0_ = bitField0_ & -2;
                }
                result.values_ = values_;
            } else
            {
                result.values_ = valuesBuilder_.build();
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
            if(other instanceof ListValue)
            {
                return mergeFrom((ListValue)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(ListValue other)
        {
            if(other == ListValue.getDefaultInstance())
                return this;
            if(valuesBuilder_ == null)
            {
                if(!other.values_.isEmpty())
                {
                    if(values_.isEmpty())
                    {
                        values_ = other.values_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureValuesIsMutable();
                        values_.addAll(other.values_);
                    }
                    onChanged();
                }
            } else
            if(!other.values_.isEmpty())
                if(valuesBuilder_.isEmpty())
                {
                    valuesBuilder_.dispose();
                    valuesBuilder_ = null;
                    values_ = other.values_;
                    bitField0_ = bitField0_ & -2;
                    valuesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getValuesFieldBuilder() : null;
                } else
                {
                    valuesBuilder_.addAllMessages(other.values_);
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
                        Value m = (Value)input.readMessage(Value.parser(), extensionRegistry);
                        if(valuesBuilder_ == null)
                        {
                            ensureValuesIsMutable();
                            values_.add(m);
                        } else
                        {
                            valuesBuilder_.addMessage(m);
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
            break MISSING_BLOCK_LABEL_147;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        private void ensureValuesIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                values_ = new ArrayList(values_);
                bitField0_ |= 1;
            }
        }

        public List getValuesList()
        {
            if(valuesBuilder_ == null)
                return Collections.unmodifiableList(values_);
            else
                return valuesBuilder_.getMessageList();
        }

        public int getValuesCount()
        {
            if(valuesBuilder_ == null)
                return values_.size();
            else
                return valuesBuilder_.getCount();
        }

        public Value getValues(int index)
        {
            if(valuesBuilder_ == null)
                return (Value)values_.get(index);
            else
                return (Value)valuesBuilder_.getMessage(index);
        }

        public Builder setValues(int index, Value value)
        {
            if(valuesBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureValuesIsMutable();
                values_.set(index, value);
                onChanged();
            } else
            {
                valuesBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setValues(int index, Value.Builder builderForValue)
        {
            if(valuesBuilder_ == null)
            {
                ensureValuesIsMutable();
                values_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                valuesBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addValues(Value value)
        {
            if(valuesBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureValuesIsMutable();
                values_.add(value);
                onChanged();
            } else
            {
                valuesBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addValues(int index, Value value)
        {
            if(valuesBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureValuesIsMutable();
                values_.add(index, value);
                onChanged();
            } else
            {
                valuesBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addValues(Value.Builder builderForValue)
        {
            if(valuesBuilder_ == null)
            {
                ensureValuesIsMutable();
                values_.add(builderForValue.build());
                onChanged();
            } else
            {
                valuesBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addValues(int index, Value.Builder builderForValue)
        {
            if(valuesBuilder_ == null)
            {
                ensureValuesIsMutable();
                values_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                valuesBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllValues(Iterable values)
        {
            if(valuesBuilder_ == null)
            {
                ensureValuesIsMutable();
                AbstractMessageLite.Builder.addAll(values, values_);
                onChanged();
            } else
            {
                valuesBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearValues()
        {
            if(valuesBuilder_ == null)
            {
                values_ = Collections.emptyList();
                bitField0_ = bitField0_ & -2;
                onChanged();
            } else
            {
                valuesBuilder_.clear();
            }
            return this;
        }

        public Builder removeValues(int index)
        {
            if(valuesBuilder_ == null)
            {
                ensureValuesIsMutable();
                values_.remove(index);
                onChanged();
            } else
            {
                valuesBuilder_.remove(index);
            }
            return this;
        }

        public Value.Builder getValuesBuilder(int index)
        {
            return (Value.Builder)getValuesFieldBuilder().getBuilder(index);
        }

        public ValueOrBuilder getValuesOrBuilder(int index)
        {
            if(valuesBuilder_ == null)
                return (ValueOrBuilder)values_.get(index);
            else
                return (ValueOrBuilder)valuesBuilder_.getMessageOrBuilder(index);
        }

        public List getValuesOrBuilderList()
        {
            if(valuesBuilder_ != null)
                return valuesBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(values_);
        }

        public Value.Builder addValuesBuilder()
        {
            return (Value.Builder)getValuesFieldBuilder().addBuilder(Value.getDefaultInstance());
        }

        public Value.Builder addValuesBuilder(int index)
        {
            return (Value.Builder)getValuesFieldBuilder().addBuilder(index, Value.getDefaultInstance());
        }

        public List getValuesBuilderList()
        {
            return getValuesFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getValuesFieldBuilder()
        {
            if(valuesBuilder_ == null)
            {
                valuesBuilder_ = new RepeatedFieldBuilderV3(values_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                values_ = null;
            }
            return valuesBuilder_;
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
        private List values_;
        private RepeatedFieldBuilderV3 valuesBuilder_;

        private Builder()
        {
            values_ = Collections.emptyList();
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            values_ = Collections.emptyList();
        }


    }


    private ListValue(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private ListValue()
    {
        memoizedIsInitialized = -1;
        values_ = Collections.emptyList();
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new ListValue();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return StructProto.internal_static_google_protobuf_ListValue_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/ListValue, com/google/protobuf/ListValue$Builder);
    }

    public List getValuesList()
    {
        return values_;
    }

    public List getValuesOrBuilderList()
    {
        return values_;
    }

    public int getValuesCount()
    {
        return values_.size();
    }

    public Value getValues(int index)
    {
        return (Value)values_.get(index);
    }

    public ValueOrBuilder getValuesOrBuilder(int index)
    {
        return (ValueOrBuilder)values_.get(index);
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
        for(int i = 0; i < values_.size(); i++)
            output.writeMessage(1, (MessageLite)values_.get(i));

        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        for(int i = 0; i < values_.size(); i++)
            size += CodedOutputStream.computeMessageSize(1, (MessageLite)values_.get(i));

        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ListValue))
            return super.equals(obj);
        ListValue other = (ListValue)obj;
        if(!getValuesList().equals(other.getValuesList()))
            return false;
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
            return memoizedHashCode;
        int hash = 41;
        hash = 19 * hash + getDescriptor().hashCode();
        if(getValuesCount() > 0)
        {
            hash = 37 * hash + 1;
            hash = 53 * hash + getValuesList().hashCode();
        }
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static ListValue parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (ListValue)PARSER.parseFrom(data);
    }

    public static ListValue parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (ListValue)PARSER.parseFrom(data, extensionRegistry);
    }

    public static ListValue parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (ListValue)PARSER.parseFrom(data);
    }

    public static ListValue parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (ListValue)PARSER.parseFrom(data, extensionRegistry);
    }

    public static ListValue parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (ListValue)PARSER.parseFrom(data);
    }

    public static ListValue parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (ListValue)PARSER.parseFrom(data, extensionRegistry);
    }

    public static ListValue parseFrom(InputStream input)
        throws IOException
    {
        return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static ListValue parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static ListValue parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (ListValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static ListValue parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (ListValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static ListValue parseFrom(CodedInputStream input)
        throws IOException
    {
        return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static ListValue parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(ListValue prototype)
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

    public static ListValue getDefaultInstance()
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

    public ListValue getDefaultInstanceForType()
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
    public static final int VALUES_FIELD_NUMBER = 1;
    private List values_;
    private byte memoizedIsInitialized;
    private static final ListValue DEFAULT_INSTANCE = new ListValue();
    private static final Parser PARSER = new AbstractParser() {

        public ListValue parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = ListValue.newBuilder();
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
