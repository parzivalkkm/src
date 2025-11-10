// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceContext.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, SourceContextOrBuilder, InvalidProtocolBufferException, 
//            SourceContextProto, UnknownFieldSet, Parser, Descriptors, 
//            Message, MessageLite, CodedOutputStream, ExtensionRegistryLite, 
//            CodedInputStream, AbstractMessageLite, AbstractMessage, AbstractParser, 
//            UninitializedMessageException

public final class SourceContext extends GeneratedMessageV3
    implements SourceContextOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements SourceContextOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return SourceContextProto.internal_static_google_protobuf_SourceContext_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return SourceContextProto.internal_static_google_protobuf_SourceContext_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/SourceContext, com/google/protobuf/SourceContext$Builder);
        }

        public Builder clear()
        {
            super.clear();
            fileName_ = "";
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return SourceContextProto.internal_static_google_protobuf_SourceContext_descriptor;
        }

        public SourceContext getDefaultInstanceForType()
        {
            return SourceContext.getDefaultInstance();
        }

        public SourceContext build()
        {
            SourceContext result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public SourceContext buildPartial()
        {
            SourceContext result = new SourceContext(this);
            result.fileName_ = fileName_;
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
            if(other instanceof SourceContext)
            {
                return mergeFrom((SourceContext)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(SourceContext other)
        {
            if(other == SourceContext.getDefaultInstance())
                return this;
            if(!other.getFileName().isEmpty())
            {
                fileName_ = other.fileName_;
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
                        fileName_ = input.readStringRequireUtf8();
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
            break MISSING_BLOCK_LABEL_106;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        public String getFileName()
        {
            Object ref = fileName_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                fileName_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getFileNameBytes()
        {
            Object ref = fileName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                fileName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setFileName(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                fileName_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearFileName()
        {
            fileName_ = SourceContext.getDefaultInstance().getFileName();
            onChanged();
            return this;
        }

        public Builder setFileNameBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                fileName_ = value;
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

        private Object fileName_;

        private Builder()
        {
            fileName_ = "";
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            fileName_ = "";
        }


    }


    private SourceContext(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private SourceContext()
    {
        memoizedIsInitialized = -1;
        fileName_ = "";
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new SourceContext();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return SourceContextProto.internal_static_google_protobuf_SourceContext_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return SourceContextProto.internal_static_google_protobuf_SourceContext_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/SourceContext, com/google/protobuf/SourceContext$Builder);
    }

    public String getFileName()
    {
        Object ref = fileName_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            fileName_ = s;
            return s;
        }
    }

    public ByteString getFileNameBytes()
    {
        Object ref = fileName_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            fileName_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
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
        if(!GeneratedMessageV3.isStringEmpty(fileName_))
            GeneratedMessageV3.writeString(output, 1, fileName_);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(!GeneratedMessageV3.isStringEmpty(fileName_))
            size += GeneratedMessageV3.computeStringSize(1, fileName_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof SourceContext))
            return super.equals(obj);
        SourceContext other = (SourceContext)obj;
        if(!getFileName().equals(other.getFileName()))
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
            hash = 53 * hash + getFileName().hashCode();
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
            return hash;
        }
    }

    public static SourceContext parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (SourceContext)PARSER.parseFrom(data);
    }

    public static SourceContext parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (SourceContext)PARSER.parseFrom(data, extensionRegistry);
    }

    public static SourceContext parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (SourceContext)PARSER.parseFrom(data);
    }

    public static SourceContext parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (SourceContext)PARSER.parseFrom(data, extensionRegistry);
    }

    public static SourceContext parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (SourceContext)PARSER.parseFrom(data);
    }

    public static SourceContext parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (SourceContext)PARSER.parseFrom(data, extensionRegistry);
    }

    public static SourceContext parseFrom(InputStream input)
        throws IOException
    {
        return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static SourceContext parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static SourceContext parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (SourceContext)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static SourceContext parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (SourceContext)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static SourceContext parseFrom(CodedInputStream input)
        throws IOException
    {
        return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static SourceContext parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(SourceContext prototype)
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

    public static SourceContext getDefaultInstance()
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

    public SourceContext getDefaultInstanceForType()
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
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private volatile Object fileName_;
    private byte memoizedIsInitialized;
    private static final SourceContext DEFAULT_INSTANCE = new SourceContext();
    private static final Parser PARSER = new AbstractParser() {

        public SourceContext parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = SourceContext.newBuilder();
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
