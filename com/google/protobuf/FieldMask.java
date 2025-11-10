// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMask.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, FieldMaskOrBuilder, InvalidProtocolBufferException, LazyStringArrayList, 
//            FieldMaskProto, LazyStringList, UnknownFieldSet, ProtocolStringList, 
//            Parser, Descriptors, Message, MessageLite, 
//            ByteString, CodedOutputStream, ExtensionRegistryLite, CodedInputStream, 
//            AbstractMessageLite, AbstractMessage, AbstractParser, UninitializedMessageException

public final class FieldMask extends GeneratedMessageV3
    implements FieldMaskOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements FieldMaskOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return FieldMaskProto.internal_static_google_protobuf_FieldMask_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return FieldMaskProto.internal_static_google_protobuf_FieldMask_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/FieldMask, com/google/protobuf/FieldMask$Builder);
        }

        public Builder clear()
        {
            super.clear();
            paths_ = LazyStringArrayList.EMPTY;
            bitField0_ = bitField0_ & -2;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return FieldMaskProto.internal_static_google_protobuf_FieldMask_descriptor;
        }

        public FieldMask getDefaultInstanceForType()
        {
            return FieldMask.getDefaultInstance();
        }

        public FieldMask build()
        {
            FieldMask result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public FieldMask buildPartial()
        {
            FieldMask result = new FieldMask(this);
            int from_bitField0_ = bitField0_;
            if((bitField0_ & 1) != 0)
            {
                paths_ = paths_.getUnmodifiableView();
                bitField0_ = bitField0_ & -2;
            }
            result.paths_ = paths_;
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
            if(other instanceof FieldMask)
            {
                return mergeFrom((FieldMask)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(FieldMask other)
        {
            if(other == FieldMask.getDefaultInstance())
                return this;
            if(!other.paths_.isEmpty())
            {
                if(paths_.isEmpty())
                {
                    paths_ = other.paths_;
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    ensurePathsIsMutable();
                    paths_.addAll(other.paths_);
                }
                onChanged();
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
                        String s = input.readStringRequireUtf8();
                        ensurePathsIsMutable();
                        paths_.add(s);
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
            break MISSING_BLOCK_LABEL_120;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        private void ensurePathsIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                paths_ = new LazyStringArrayList(paths_);
                bitField0_ |= 1;
            }
        }

        public ProtocolStringList getPathsList()
        {
            return paths_.getUnmodifiableView();
        }

        public int getPathsCount()
        {
            return paths_.size();
        }

        public String getPaths(int index)
        {
            return (String)paths_.get(index);
        }

        public ByteString getPathsBytes(int index)
        {
            return paths_.getByteString(index);
        }

        public Builder setPaths(int index, String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                ensurePathsIsMutable();
                paths_.set(index, value);
                onChanged();
                return this;
            }
        }

        public Builder addPaths(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                ensurePathsIsMutable();
                paths_.add(value);
                onChanged();
                return this;
            }
        }

        public Builder addAllPaths(Iterable values)
        {
            ensurePathsIsMutable();
            AbstractMessageLite.Builder.addAll(values, paths_);
            onChanged();
            return this;
        }

        public Builder clearPaths()
        {
            paths_ = LazyStringArrayList.EMPTY;
            bitField0_ = bitField0_ & -2;
            onChanged();
            return this;
        }

        public Builder addPathsBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                ensurePathsIsMutable();
                paths_.add(value);
                onChanged();
                return this;
            }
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

        public volatile List getPathsList()
        {
            return getPathsList();
        }

        private int bitField0_;
        private LazyStringList paths_;

        private Builder()
        {
            paths_ = LazyStringArrayList.EMPTY;
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            paths_ = LazyStringArrayList.EMPTY;
        }


    }


    private FieldMask(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private FieldMask()
    {
        memoizedIsInitialized = -1;
        paths_ = LazyStringArrayList.EMPTY;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new FieldMask();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return FieldMaskProto.internal_static_google_protobuf_FieldMask_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return FieldMaskProto.internal_static_google_protobuf_FieldMask_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/FieldMask, com/google/protobuf/FieldMask$Builder);
    }

    public ProtocolStringList getPathsList()
    {
        return paths_;
    }

    public int getPathsCount()
    {
        return paths_.size();
    }

    public String getPaths(int index)
    {
        return (String)paths_.get(index);
    }

    public ByteString getPathsBytes(int index)
    {
        return paths_.getByteString(index);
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
        for(int i = 0; i < paths_.size(); i++)
            GeneratedMessageV3.writeString(output, 1, paths_.getRaw(i));

        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        int dataSize = 0;
        for(int i = 0; i < paths_.size(); i++)
            dataSize += computeStringSizeNoTag(paths_.getRaw(i));

        size += dataSize;
        size += 1 * getPathsList().size();
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof FieldMask))
            return super.equals(obj);
        FieldMask other = (FieldMask)obj;
        if(!getPathsList().equals(other.getPathsList()))
            return false;
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
            return memoizedHashCode;
        int hash = 41;
        hash = 19 * hash + getDescriptor().hashCode();
        if(getPathsCount() > 0)
        {
            hash = 37 * hash + 1;
            hash = 53 * hash + getPathsList().hashCode();
        }
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static FieldMask parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (FieldMask)PARSER.parseFrom(data);
    }

    public static FieldMask parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (FieldMask)PARSER.parseFrom(data, extensionRegistry);
    }

    public static FieldMask parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (FieldMask)PARSER.parseFrom(data);
    }

    public static FieldMask parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (FieldMask)PARSER.parseFrom(data, extensionRegistry);
    }

    public static FieldMask parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (FieldMask)PARSER.parseFrom(data);
    }

    public static FieldMask parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (FieldMask)PARSER.parseFrom(data, extensionRegistry);
    }

    public static FieldMask parseFrom(InputStream input)
        throws IOException
    {
        return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static FieldMask parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static FieldMask parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (FieldMask)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static FieldMask parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (FieldMask)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static FieldMask parseFrom(CodedInputStream input)
        throws IOException
    {
        return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static FieldMask parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(FieldMask prototype)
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

    public static FieldMask getDefaultInstance()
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

    public FieldMask getDefaultInstanceForType()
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

    public volatile List getPathsList()
    {
        return getPathsList();
    }


    private static final long serialVersionUID = 0L;
    public static final int PATHS_FIELD_NUMBER = 1;
    private LazyStringList paths_;
    private byte memoizedIsInitialized;
    private static final FieldMask DEFAULT_INSTANCE = new FieldMask();
    private static final Parser PARSER = new AbstractParser() {

        public FieldMask parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = FieldMask.newBuilder();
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
