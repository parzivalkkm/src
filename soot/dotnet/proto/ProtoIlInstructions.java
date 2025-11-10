// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoIlInstructions.java

package soot.dotnet.proto;

import com.google.protobuf.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package soot.dotnet.proto:
//            ProtoAssemblyAllTypes

public final class ProtoIlInstructions
{
    public static final class IlSwitchSectionMsg extends GeneratedMessageV3
        implements IlSwitchSectionMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlSwitchSectionMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlSwitchSectionMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlSwitchSectionMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlSwitchSectionMsg, soot/dotnet/proto/ProtoIlInstructions$IlSwitchSectionMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!com.google.protobuf.GeneratedMessageV3.FieldAccessorTable.ensureFieldAccessorsInitialized);
            }

            public Builder clear()
            {
                super.clear();
                label_ = 0L;
                if(targetInstrBuilder_ == null)
                {
                    targetInstr_ = null;
                } else
                {
                    targetInstr_ = null;
                    targetInstrBuilder_ = null;
                }
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlSwitchSectionMsg_descriptor;
            }

            public IlSwitchSectionMsg getDefaultInstanceForType()
            {
                return IlSwitchSectionMsg.getDefaultInstance();
            }

            public IlSwitchSectionMsg build()
            {
                IlSwitchSectionMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlSwitchSectionMsg buildPartial()
            {
                IlSwitchSectionMsg result = new IlSwitchSectionMsg(this);
                result.label_ = label_;
                if(targetInstrBuilder_ == null)
                    result.targetInstr_ = targetInstr_;
                else
                    result.targetInstr_ = (IlInstructionMsg)targetInstrBuilder_.build();
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlSwitchSectionMsg)
                {
                    return mergeFrom((IlSwitchSectionMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlSwitchSectionMsg other)
            {
                if(other == IlSwitchSectionMsg.getDefaultInstance())
                    return this;
                if(other.getLabel() != 0L)
                    setLabel(other.getLabel());
                if(other.hasTargetInstr())
                    mergeTargetInstr(other.getTargetInstr());
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$11500);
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
                IlSwitchSectionMsg parsedMessage = null;
                try
                {
                    parsedMessage = (IlSwitchSectionMsg)IlSwitchSectionMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlSwitchSectionMsg)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public long getLabel()
            {
                return label_;
            }

            public Builder setLabel(long value)
            {
                label_ = value;
                onChanged();
                return this;
            }

            public Builder clearLabel()
            {
                label_ = 0L;
                onChanged();
                return this;
            }

            public boolean hasTargetInstr()
            {
                return targetInstrBuilder_ != null || targetInstr_ != null;
            }

            public IlInstructionMsg getTargetInstr()
            {
                if(targetInstrBuilder_ == null)
                    return targetInstr_ != null ? targetInstr_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)targetInstrBuilder_.getMessage();
            }

            public Builder setTargetInstr(IlInstructionMsg value)
            {
                if(targetInstrBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    targetInstr_ = value;
                    onChanged();
                } else
                {
                    targetInstrBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setTargetInstr(IlInstructionMsg.Builder builderForValue)
            {
                if(targetInstrBuilder_ == null)
                {
                    targetInstr_ = builderForValue.build();
                    onChanged();
                } else
                {
                    targetInstrBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeTargetInstr(IlInstructionMsg value)
            {
                if(targetInstrBuilder_ == null)
                {
                    if(targetInstr_ != null)
                        targetInstr_ = IlInstructionMsg.newBuilder(targetInstr_).mergeFrom(value).buildPartial();
                    else
                        targetInstr_ = value;
                    onChanged();
                } else
                {
                    targetInstrBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearTargetInstr()
            {
                if(targetInstrBuilder_ == null)
                {
                    targetInstr_ = null;
                    onChanged();
                } else
                {
                    targetInstr_ = null;
                    targetInstrBuilder_ = null;
                }
                return this;
            }

            public IlInstructionMsg.Builder getTargetInstrBuilder()
            {
                onChanged();
                return (IlInstructionMsg.Builder)getTargetInstrFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getTargetInstrOrBuilder()
            {
                if(targetInstrBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)targetInstrBuilder_.getMessageOrBuilder();
                else
                    return targetInstr_ != null ? targetInstr_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getTargetInstrFieldBuilder()
            {
                if(targetInstrBuilder_ == null)
                {
                    targetInstrBuilder_ = new SingleFieldBuilderV3(getTargetInstr(), getParentForChildren(), isClean());
                    targetInstr_ = null;
                }
                return targetInstrBuilder_;
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private long label_;
            private IlInstructionMsg targetInstr_;
            private SingleFieldBuilderV3 targetInstrBuilder_;

            private Builder()
            {
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlSwitchSectionMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlSwitchSectionMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlSwitchSectionMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlSwitchSectionMsg, soot/dotnet/proto/ProtoIlInstructions$IlSwitchSectionMsg$Builder);
        }

        public long getLabel()
        {
            return label_;
        }

        public boolean hasTargetInstr()
        {
            return targetInstr_ != null;
        }

        public IlInstructionMsg getTargetInstr()
        {
            return targetInstr_ != null ? targetInstr_ : IlInstructionMsg.getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getTargetInstrOrBuilder()
        {
            return getTargetInstr();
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
            if(label_ != 0L)
                output.writeInt64(1, label_);
            if(targetInstr_ != null)
                output.writeMessage(2, getTargetInstr());
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(label_ != 0L)
                size += CodedOutputStream.computeInt64Size(1, label_);
            if(targetInstr_ != null)
                size += CodedOutputStream.computeMessageSize(2, getTargetInstr());
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlSwitchSectionMsg))
                return super.equals(obj);
            IlSwitchSectionMsg other = (IlSwitchSectionMsg)obj;
            if(getLabel() != other.getLabel() || hasTargetInstr() != other.hasTargetInstr())
                return false;
            if(hasTargetInstr() && !getTargetInstr().equals(other.getTargetInstr()))
                return false;
            return unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + Internal.hashLong(getLabel());
            if(hasTargetInstr())
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getTargetInstr().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlSwitchSectionMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlSwitchSectionMsg)PARSER.parseFrom(data);
        }

        public static IlSwitchSectionMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlSwitchSectionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlSwitchSectionMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlSwitchSectionMsg)PARSER.parseFrom(data);
        }

        public static IlSwitchSectionMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlSwitchSectionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlSwitchSectionMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlSwitchSectionMsg)PARSER.parseFrom(data);
        }

        public static IlSwitchSectionMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlSwitchSectionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlSwitchSectionMsg parseFrom(InputStream input)
            throws IOException
        {
            return (IlSwitchSectionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlSwitchSectionMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlSwitchSectionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlSwitchSectionMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlSwitchSectionMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlSwitchSectionMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlSwitchSectionMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlSwitchSectionMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlSwitchSectionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlSwitchSectionMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlSwitchSectionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlSwitchSectionMsg prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlSwitchSectionMsg getDefaultInstance()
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

        public IlSwitchSectionMsg getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int LABEL_FIELD_NUMBER = 1;
        private long label_;
        public static final int TARGET_INSTR_FIELD_NUMBER = 2;
        private IlInstructionMsg targetInstr_;
        private byte memoizedIsInitialized;
        private static final IlSwitchSectionMsg DEFAULT_INSTANCE = new IlSwitchSectionMsg();
        private static final Parser PARSER = new AbstractParser() {

            public IlSwitchSectionMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlSwitchSectionMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;







        private IlSwitchSectionMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlSwitchSectionMsg()
        {
            memoizedIsInitialized = -1;
        }

        private IlSwitchSectionMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            unknownFields = UnknownFieldSet.newBuilder();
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
                        label_ = input.readInt64();
                        break;

                    case 18: // '\022'
                        IlInstructionMsg.Builder subBuilder = null;
                        if(targetInstr_ != null)
                            subBuilder = targetInstr_.toBuilder();
                        targetInstr_ = (IlInstructionMsg)input.readMessage(IlInstructionMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(targetInstr_);
                            targetInstr_ = subBuilder.buildPartial();
                        }
                        break;

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_225;
            Exception exception;
            exception;
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlSwitchSectionMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract long getLabel();

        public abstract boolean hasTargetInstr();

        public abstract IlInstructionMsg getTargetInstr();

        public abstract IlInstructionMsgOrBuilder getTargetInstrOrBuilder();
    }

    public static final class IlTryCatchHandlerMsg extends GeneratedMessageV3
        implements IlTryCatchHandlerMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlTryCatchHandlerMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlTryCatchHandlerMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlTryCatchHandlerMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlTryCatchHandlerMsg, soot/dotnet/proto/ProtoIlInstructions$IlTryCatchHandlerMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!maybeForceBuilderInitialization);
            }

            public Builder clear()
            {
                super.clear();
                if(bodyBuilder_ == null)
                {
                    body_ = null;
                } else
                {
                    body_ = null;
                    bodyBuilder_ = null;
                }
                if(variableBuilder_ == null)
                {
                    variable_ = null;
                } else
                {
                    variable_ = null;
                    variableBuilder_ = null;
                }
                if(filterBuilder_ == null)
                {
                    filter_ = null;
                } else
                {
                    filter_ = null;
                    filterBuilder_ = null;
                }
                hasFilter_ = false;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlTryCatchHandlerMsg_descriptor;
            }

            public IlTryCatchHandlerMsg getDefaultInstanceForType()
            {
                return IlTryCatchHandlerMsg.getDefaultInstance();
            }

            public IlTryCatchHandlerMsg build()
            {
                IlTryCatchHandlerMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlTryCatchHandlerMsg buildPartial()
            {
                IlTryCatchHandlerMsg result = new IlTryCatchHandlerMsg(this);
                if(bodyBuilder_ == null)
                    result.body_ = body_;
                else
                    result.body_ = (IlBlockContainerMsg)bodyBuilder_.build();
                if(variableBuilder_ == null)
                    result.variable_ = variable_;
                else
                    result.variable_ = (IlVariableMsg)variableBuilder_.build();
                if(filterBuilder_ == null)
                    result.filter_ = filter_;
                else
                    result.filter_ = (IlBlockContainerMsg)filterBuilder_.build();
                result.hasFilter_ = hasFilter_;
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlTryCatchHandlerMsg)
                {
                    return mergeFrom((IlTryCatchHandlerMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlTryCatchHandlerMsg other)
            {
                if(other == IlTryCatchHandlerMsg.getDefaultInstance())
                    return this;
                if(other.hasBody())
                    mergeBody(other.getBody());
                if(other.hasVariable())
                    mergeVariable(other.getVariable());
                if(other.hasFilter())
                    mergeFilter(other.getFilter());
                if(other.getHasFilter())
                    setHasFilter(other.getHasFilter());
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$10200);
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
                IlTryCatchHandlerMsg parsedMessage = null;
                try
                {
                    parsedMessage = (IlTryCatchHandlerMsg)IlTryCatchHandlerMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlTryCatchHandlerMsg)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public boolean hasBody()
            {
                return bodyBuilder_ != null || body_ != null;
            }

            public IlBlockContainerMsg getBody()
            {
                if(bodyBuilder_ == null)
                    return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)bodyBuilder_.getMessage();
            }

            public Builder setBody(IlBlockContainerMsg value)
            {
                if(bodyBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    body_ = value;
                    onChanged();
                } else
                {
                    bodyBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setBody(IlBlockContainerMsg.Builder builderForValue)
            {
                if(bodyBuilder_ == null)
                {
                    body_ = builderForValue.build();
                    onChanged();
                } else
                {
                    bodyBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeBody(IlBlockContainerMsg value)
            {
                if(bodyBuilder_ == null)
                {
                    if(body_ != null)
                        body_ = IlBlockContainerMsg.newBuilder(body_).mergeFrom(value).buildPartial();
                    else
                        body_ = value;
                    onChanged();
                } else
                {
                    bodyBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearBody()
            {
                if(bodyBuilder_ == null)
                {
                    body_ = null;
                    onChanged();
                } else
                {
                    body_ = null;
                    bodyBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getBodyBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getBodyFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getBodyOrBuilder()
            {
                if(bodyBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)bodyBuilder_.getMessageOrBuilder();
                else
                    return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getBodyFieldBuilder()
            {
                if(bodyBuilder_ == null)
                {
                    bodyBuilder_ = new SingleFieldBuilderV3(getBody(), getParentForChildren(), isClean());
                    body_ = null;
                }
                return bodyBuilder_;
            }

            public boolean hasVariable()
            {
                return variableBuilder_ != null || variable_ != null;
            }

            public IlVariableMsg getVariable()
            {
                if(variableBuilder_ == null)
                    return variable_ != null ? variable_ : IlVariableMsg.getDefaultInstance();
                else
                    return (IlVariableMsg)variableBuilder_.getMessage();
            }

            public Builder setVariable(IlVariableMsg value)
            {
                if(variableBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    variable_ = value;
                    onChanged();
                } else
                {
                    variableBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setVariable(IlVariableMsg.Builder builderForValue)
            {
                if(variableBuilder_ == null)
                {
                    variable_ = builderForValue.build();
                    onChanged();
                } else
                {
                    variableBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeVariable(IlVariableMsg value)
            {
                if(variableBuilder_ == null)
                {
                    if(variable_ != null)
                        variable_ = IlVariableMsg.newBuilder(variable_).mergeFrom(value).buildPartial();
                    else
                        variable_ = value;
                    onChanged();
                } else
                {
                    variableBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearVariable()
            {
                if(variableBuilder_ == null)
                {
                    variable_ = null;
                    onChanged();
                } else
                {
                    variable_ = null;
                    variableBuilder_ = null;
                }
                return this;
            }

            public IlVariableMsg.Builder getVariableBuilder()
            {
                onChanged();
                return (IlVariableMsg.Builder)getVariableFieldBuilder().getBuilder();
            }

            public IlVariableMsgOrBuilder getVariableOrBuilder()
            {
                if(variableBuilder_ != null)
                    return (IlVariableMsgOrBuilder)variableBuilder_.getMessageOrBuilder();
                else
                    return variable_ != null ? variable_ : IlVariableMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getVariableFieldBuilder()
            {
                if(variableBuilder_ == null)
                {
                    variableBuilder_ = new SingleFieldBuilderV3(getVariable(), getParentForChildren(), isClean());
                    variable_ = null;
                }
                return variableBuilder_;
            }

            public boolean hasFilter()
            {
                return filterBuilder_ != null || filter_ != null;
            }

            public IlBlockContainerMsg getFilter()
            {
                if(filterBuilder_ == null)
                    return filter_ != null ? filter_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)filterBuilder_.getMessage();
            }

            public Builder setFilter(IlBlockContainerMsg value)
            {
                if(filterBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    filter_ = value;
                    onChanged();
                } else
                {
                    filterBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setFilter(IlBlockContainerMsg.Builder builderForValue)
            {
                if(filterBuilder_ == null)
                {
                    filter_ = builderForValue.build();
                    onChanged();
                } else
                {
                    filterBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeFilter(IlBlockContainerMsg value)
            {
                if(filterBuilder_ == null)
                {
                    if(filter_ != null)
                        filter_ = IlBlockContainerMsg.newBuilder(filter_).mergeFrom(value).buildPartial();
                    else
                        filter_ = value;
                    onChanged();
                } else
                {
                    filterBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearFilter()
            {
                if(filterBuilder_ == null)
                {
                    filter_ = null;
                    onChanged();
                } else
                {
                    filter_ = null;
                    filterBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getFilterBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getFilterFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getFilterOrBuilder()
            {
                if(filterBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)filterBuilder_.getMessageOrBuilder();
                else
                    return filter_ != null ? filter_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getFilterFieldBuilder()
            {
                if(filterBuilder_ == null)
                {
                    filterBuilder_ = new SingleFieldBuilderV3(getFilter(), getParentForChildren(), isClean());
                    filter_ = null;
                }
                return filterBuilder_;
            }

            public boolean getHasFilter()
            {
                return hasFilter_;
            }

            public Builder setHasFilter(boolean value)
            {
                hasFilter_ = value;
                onChanged();
                return this;
            }

            public Builder clearHasFilter()
            {
                hasFilter_ = false;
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

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private IlBlockContainerMsg body_;
            private SingleFieldBuilderV3 bodyBuilder_;
            private IlVariableMsg variable_;
            private SingleFieldBuilderV3 variableBuilder_;
            private IlBlockContainerMsg filter_;
            private SingleFieldBuilderV3 filterBuilder_;
            private boolean hasFilter_;

            private Builder()
            {
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlTryCatchHandlerMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlTryCatchHandlerMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlTryCatchHandlerMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlTryCatchHandlerMsg, soot/dotnet/proto/ProtoIlInstructions$IlTryCatchHandlerMsg$Builder);
        }

        public boolean hasBody()
        {
            return body_ != null;
        }

        public IlBlockContainerMsg getBody()
        {
            return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getBodyOrBuilder()
        {
            return getBody();
        }

        public boolean hasVariable()
        {
            return variable_ != null;
        }

        public IlVariableMsg getVariable()
        {
            return variable_ != null ? variable_ : IlVariableMsg.getDefaultInstance();
        }

        public IlVariableMsgOrBuilder getVariableOrBuilder()
        {
            return getVariable();
        }

        public boolean hasFilter()
        {
            return filter_ != null;
        }

        public IlBlockContainerMsg getFilter()
        {
            return filter_ != null ? filter_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getFilterOrBuilder()
        {
            return getFilter();
        }

        public boolean getHasFilter()
        {
            return hasFilter_;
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
            if(body_ != null)
                output.writeMessage(1, getBody());
            if(variable_ != null)
                output.writeMessage(2, getVariable());
            if(filter_ != null)
                output.writeMessage(3, getFilter());
            if(hasFilter_)
                output.writeBool(4, hasFilter_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(body_ != null)
                size += CodedOutputStream.computeMessageSize(1, getBody());
            if(variable_ != null)
                size += CodedOutputStream.computeMessageSize(2, getVariable());
            if(filter_ != null)
                size += CodedOutputStream.computeMessageSize(3, getFilter());
            if(hasFilter_)
                size += CodedOutputStream.computeBoolSize(4, hasFilter_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlTryCatchHandlerMsg))
                return super.equals(obj);
            IlTryCatchHandlerMsg other = (IlTryCatchHandlerMsg)obj;
            if(hasBody() != other.hasBody())
                return false;
            if(hasBody() && !getBody().equals(other.getBody()))
                return false;
            if(hasVariable() != other.hasVariable())
                return false;
            if(hasVariable() && !getVariable().equals(other.getVariable()))
                return false;
            if(hasFilter() != other.hasFilter())
                return false;
            if(hasFilter() && !getFilter().equals(other.getFilter()))
                return false;
            return getHasFilter() == other.getHasFilter() && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(hasBody())
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getBody().hashCode();
            }
            if(hasVariable())
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getVariable().hashCode();
            }
            if(hasFilter())
            {
                hash = 37 * hash + 3;
                hash = 53 * hash + getFilter().hashCode();
            }
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getHasFilter());
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlTryCatchHandlerMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlTryCatchHandlerMsg)PARSER.parseFrom(data);
        }

        public static IlTryCatchHandlerMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlTryCatchHandlerMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlTryCatchHandlerMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlTryCatchHandlerMsg)PARSER.parseFrom(data);
        }

        public static IlTryCatchHandlerMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlTryCatchHandlerMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlTryCatchHandlerMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlTryCatchHandlerMsg)PARSER.parseFrom(data);
        }

        public static IlTryCatchHandlerMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlTryCatchHandlerMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlTryCatchHandlerMsg parseFrom(InputStream input)
            throws IOException
        {
            return (IlTryCatchHandlerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlTryCatchHandlerMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlTryCatchHandlerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlTryCatchHandlerMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlTryCatchHandlerMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlTryCatchHandlerMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlTryCatchHandlerMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlTryCatchHandlerMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlTryCatchHandlerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlTryCatchHandlerMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlTryCatchHandlerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlTryCatchHandlerMsg prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlTryCatchHandlerMsg getDefaultInstance()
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

        public IlTryCatchHandlerMsg getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int BODY_FIELD_NUMBER = 1;
        private IlBlockContainerMsg body_;
        public static final int VARIABLE_FIELD_NUMBER = 2;
        private IlVariableMsg variable_;
        public static final int FILTER_FIELD_NUMBER = 3;
        private IlBlockContainerMsg filter_;
        public static final int HAS_FILTER_FIELD_NUMBER = 4;
        private boolean hasFilter_;
        private byte memoizedIsInitialized;
        private static final IlTryCatchHandlerMsg DEFAULT_INSTANCE = new IlTryCatchHandlerMsg();
        private static final Parser PARSER = new AbstractParser() {

            public IlTryCatchHandlerMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlTryCatchHandlerMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;









        private IlTryCatchHandlerMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlTryCatchHandlerMsg()
        {
            memoizedIsInitialized = -1;
        }

        private IlTryCatchHandlerMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            unknownFields = UnknownFieldSet.newBuilder();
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
                    {
                        done = true;
                        break;
                    }

                    case 10: // '\n'
                    {
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(body_ != null)
                            subBuilder = body_.toBuilder();
                        body_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(body_);
                            body_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 18: // '\022'
                    {
                        IlVariableMsg.Builder subBuilder = null;
                        if(variable_ != null)
                            subBuilder = variable_.toBuilder();
                        variable_ = (IlVariableMsg)input.readMessage(IlVariableMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(variable_);
                            variable_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 26: // '\032'
                    {
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(filter_ != null)
                            subBuilder = filter_.toBuilder();
                        filter_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(filter_);
                            filter_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 32: // ' '
                    {
                        hasFilter_ = input.readBool();
                        break;
                    }

                    default:
                    {
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_363;
            Exception exception;
            exception;
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlTryCatchHandlerMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasBody();

        public abstract IlBlockContainerMsg getBody();

        public abstract IlBlockContainerMsgOrBuilder getBodyOrBuilder();

        public abstract boolean hasVariable();

        public abstract IlVariableMsg getVariable();

        public abstract IlVariableMsgOrBuilder getVariableOrBuilder();

        public abstract boolean hasFilter();

        public abstract IlBlockContainerMsg getFilter();

        public abstract IlBlockContainerMsgOrBuilder getFilterOrBuilder();

        public abstract boolean getHasFilter();
    }

    public static final class IlVariableMsg extends GeneratedMessageV3
        implements IlVariableMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlVariableMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlVariableMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlVariableMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlVariableMsg, soot/dotnet/proto/ProtoIlInstructions$IlVariableMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!name_);
            }

            public Builder clear()
            {
                super.clear();
                if(typeBuilder_ == null)
                {
                    type_ = null;
                } else
                {
                    type_ = null;
                    typeBuilder_ = null;
                }
                name_ = "";
                hasInitialValue_ = false;
                variableKind_ = 0;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlVariableMsg_descriptor;
            }

            public IlVariableMsg getDefaultInstanceForType()
            {
                return IlVariableMsg.getDefaultInstance();
            }

            public IlVariableMsg build()
            {
                IlVariableMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlVariableMsg buildPartial()
            {
                IlVariableMsg result = new IlVariableMsg(this);
                if(typeBuilder_ == null)
                    result.type_ = type_;
                else
                    result.type_ = (ProtoAssemblyAllTypes.TypeDefinition)typeBuilder_.build();
                result.name_ = name_;
                result.hasInitialValue_ = hasInitialValue_;
                result.variableKind_ = variableKind_;
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlVariableMsg)
                {
                    return mergeFrom((IlVariableMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlVariableMsg other)
            {
                if(other == IlVariableMsg.getDefaultInstance())
                    return this;
                if(other.hasType())
                    mergeType(other.getType());
                if(!other.getName().isEmpty())
                {
                    name_ = other.name_;
                    onChanged();
                }
                if(other.getHasInitialValue())
                    setHasInitialValue(other.getHasInitialValue());
                if(other.variableKind_ != 0)
                    setVariableKindValue(other.getVariableKindValue());
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$8900);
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
                IlVariableMsg parsedMessage = null;
                try
                {
                    parsedMessage = (IlVariableMsg)IlVariableMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlVariableMsg)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public boolean hasType()
            {
                return typeBuilder_ != null || type_ != null;
            }

            public ProtoAssemblyAllTypes.TypeDefinition getType()
            {
                if(typeBuilder_ == null)
                    return type_ != null ? type_ : ProtoAssemblyAllTypes.TypeDefinition.getDefaultInstance();
                else
                    return (ProtoAssemblyAllTypes.TypeDefinition)typeBuilder_.getMessage();
            }

            public Builder setType(ProtoAssemblyAllTypes.TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    type_ = value;
                    onChanged();
                } else
                {
                    typeBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setType(ProtoAssemblyAllTypes.TypeDefinition.Builder builderForValue)
            {
                if(typeBuilder_ == null)
                {
                    type_ = builderForValue.build();
                    onChanged();
                } else
                {
                    typeBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeType(ProtoAssemblyAllTypes.TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(type_ != null)
                        type_ = ProtoAssemblyAllTypes.TypeDefinition.newBuilder(type_).mergeFrom(value).buildPartial();
                    else
                        type_ = value;
                    onChanged();
                } else
                {
                    typeBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearType()
            {
                if(typeBuilder_ == null)
                {
                    type_ = null;
                    onChanged();
                } else
                {
                    type_ = null;
                    typeBuilder_ = null;
                }
                return this;
            }

            public ProtoAssemblyAllTypes.TypeDefinition.Builder getTypeBuilder()
            {
                onChanged();
                return (ProtoAssemblyAllTypes.TypeDefinition.Builder)getTypeFieldBuilder().getBuilder();
            }

            public ProtoAssemblyAllTypes.TypeDefinitionOrBuilder getTypeOrBuilder()
            {
                if(typeBuilder_ != null)
                    return (ProtoAssemblyAllTypes.TypeDefinitionOrBuilder)typeBuilder_.getMessageOrBuilder();
                else
                    return type_ != null ? type_ : ProtoAssemblyAllTypes.TypeDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getTypeFieldBuilder()
            {
                if(typeBuilder_ == null)
                {
                    typeBuilder_ = new SingleFieldBuilderV3(getType(), getParentForChildren(), isClean());
                    type_ = null;
                }
                return typeBuilder_;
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
                name_ = IlVariableMsg.getDefaultInstance().getName();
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
                    IlVariableMsg.checkByteStringIsUtf8(value);
                    name_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean getHasInitialValue()
            {
                return hasInitialValue_;
            }

            public Builder setHasInitialValue(boolean value)
            {
                hasInitialValue_ = value;
                onChanged();
                return this;
            }

            public Builder clearHasInitialValue()
            {
                hasInitialValue_ = false;
                onChanged();
                return this;
            }

            public int getVariableKindValue()
            {
                return variableKind_;
            }

            public Builder setVariableKindValue(int value)
            {
                variableKind_ = value;
                onChanged();
                return this;
            }

            public IlVariableKind getVariableKind()
            {
                IlVariableKind result = IlVariableKind.valueOf(variableKind_);
                return result != null ? result : IlVariableKind.UNRECOGNIZED;
            }

            public Builder setVariableKind(IlVariableKind value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    variableKind_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearVariableKind()
            {
                variableKind_ = 0;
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

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private ProtoAssemblyAllTypes.TypeDefinition type_;
            private SingleFieldBuilderV3 typeBuilder_;
            private Object name_;
            private boolean hasInitialValue_;
            private int variableKind_;

            private Builder()
            {
                name_ = "";
                variableKind_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                name_ = "";
                variableKind_ = 0;
                maybeForceBuilderInitialization();
            }


        }

        public static final class IlVariableKind extends Enum
            implements ProtocolMessageEnum
        {

            public static IlVariableKind[] values()
            {
                return (IlVariableKind[])$VALUES.clone();
            }

            public static IlVariableKind valueOf(String name)
            {
                return (IlVariableKind)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlVariableMsg$IlVariableKind, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlVariableKind valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlVariableKind forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE;

                case 1: // '\001'
                    return LOCAL;

                case 2: // '\002'
                    return PINNED_LOCAL;

                case 3: // '\003'
                    return PINNED_REGION_LOCAL;

                case 4: // '\004'
                    return USING_LOCAL;

                case 5: // '\005'
                    return FOREACH_LOCAL;

                case 6: // '\006'
                    return INITIALIZER_TARGET;

                case 7: // '\007'
                    return PARAMETER;

                case 8: // '\b'
                    return EXCEPTION_STACK_SLOT;

                case 9: // '\t'
                    return EXCEPTION_LOCAL;

                case 10: // '\n'
                    return STACKSLOT;

                case 11: // '\013'
                    return NAMED_ARGUMENT;

                case 12: // '\f'
                    return DISPLAY_CLASS_LOCAL;

                case 13: // '\r'
                    return PATTERN_LOCAL;

                case 14: // '\016'
                    return DECONSTRUCTION_INIT_TEMPORARY;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlVariableMsg.getDescriptor().getEnumTypes().get(0);
            }

            public static IlVariableKind valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlVariableKind NONE;
            public static final IlVariableKind LOCAL;
            public static final IlVariableKind PINNED_LOCAL;
            public static final IlVariableKind PINNED_REGION_LOCAL;
            public static final IlVariableKind USING_LOCAL;
            public static final IlVariableKind FOREACH_LOCAL;
            public static final IlVariableKind INITIALIZER_TARGET;
            public static final IlVariableKind PARAMETER;
            public static final IlVariableKind EXCEPTION_STACK_SLOT;
            public static final IlVariableKind EXCEPTION_LOCAL;
            public static final IlVariableKind STACKSLOT;
            public static final IlVariableKind NAMED_ARGUMENT;
            public static final IlVariableKind DISPLAY_CLASS_LOCAL;
            public static final IlVariableKind PATTERN_LOCAL;
            public static final IlVariableKind DECONSTRUCTION_INIT_TEMPORARY;
            public static final IlVariableKind UNRECOGNIZED;
            public static final int NONE_VALUE = 0;
            public static final int LOCAL_VALUE = 1;
            public static final int PINNED_LOCAL_VALUE = 2;
            public static final int PINNED_REGION_LOCAL_VALUE = 3;
            public static final int USING_LOCAL_VALUE = 4;
            public static final int FOREACH_LOCAL_VALUE = 5;
            public static final int INITIALIZER_TARGET_VALUE = 6;
            public static final int PARAMETER_VALUE = 7;
            public static final int EXCEPTION_STACK_SLOT_VALUE = 8;
            public static final int EXCEPTION_LOCAL_VALUE = 9;
            public static final int STACKSLOT_VALUE = 10;
            public static final int NAMED_ARGUMENT_VALUE = 11;
            public static final int DISPLAY_CLASS_LOCAL_VALUE = 12;
            public static final int PATTERN_LOCAL_VALUE = 13;
            public static final int DECONSTRUCTION_INIT_TEMPORARY_VALUE = 14;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlVariableKind findValueByNumber(int number)
                {
                    return IlVariableKind.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlVariableKind VALUES[] = values();
            private final int value;
            private static final IlVariableKind $VALUES[];

            static 
            {
                NONE = new IlVariableKind("NONE", 0, 0);
                LOCAL = new IlVariableKind("LOCAL", 1, 1);
                PINNED_LOCAL = new IlVariableKind("PINNED_LOCAL", 2, 2);
                PINNED_REGION_LOCAL = new IlVariableKind("PINNED_REGION_LOCAL", 3, 3);
                USING_LOCAL = new IlVariableKind("USING_LOCAL", 4, 4);
                FOREACH_LOCAL = new IlVariableKind("FOREACH_LOCAL", 5, 5);
                INITIALIZER_TARGET = new IlVariableKind("INITIALIZER_TARGET", 6, 6);
                PARAMETER = new IlVariableKind("PARAMETER", 7, 7);
                EXCEPTION_STACK_SLOT = new IlVariableKind("EXCEPTION_STACK_SLOT", 8, 8);
                EXCEPTION_LOCAL = new IlVariableKind("EXCEPTION_LOCAL", 9, 9);
                STACKSLOT = new IlVariableKind("STACKSLOT", 10, 10);
                NAMED_ARGUMENT = new IlVariableKind("NAMED_ARGUMENT", 11, 11);
                DISPLAY_CLASS_LOCAL = new IlVariableKind("DISPLAY_CLASS_LOCAL", 12, 12);
                PATTERN_LOCAL = new IlVariableKind("PATTERN_LOCAL", 13, 13);
                DECONSTRUCTION_INIT_TEMPORARY = new IlVariableKind("DECONSTRUCTION_INIT_TEMPORARY", 14, 14);
                UNRECOGNIZED = new IlVariableKind("UNRECOGNIZED", 15, -1);
                $VALUES = (new IlVariableKind[] {
                    NONE, LOCAL, PINNED_LOCAL, PINNED_REGION_LOCAL, USING_LOCAL, FOREACH_LOCAL, INITIALIZER_TARGET, PARAMETER, EXCEPTION_STACK_SLOT, EXCEPTION_LOCAL, 
                    STACKSLOT, NAMED_ARGUMENT, DISPLAY_CLASS_LOCAL, PATTERN_LOCAL, DECONSTRUCTION_INIT_TEMPORARY, UNRECOGNIZED
                });
            }

            private IlVariableKind(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlVariableMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlVariableMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlVariableMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlVariableMsg, soot/dotnet/proto/ProtoIlInstructions$IlVariableMsg$Builder);
        }

        public boolean hasType()
        {
            return type_ != null;
        }

        public ProtoAssemblyAllTypes.TypeDefinition getType()
        {
            return type_ != null ? type_ : ProtoAssemblyAllTypes.TypeDefinition.getDefaultInstance();
        }

        public ProtoAssemblyAllTypes.TypeDefinitionOrBuilder getTypeOrBuilder()
        {
            return getType();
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

        public boolean getHasInitialValue()
        {
            return hasInitialValue_;
        }

        public int getVariableKindValue()
        {
            return variableKind_;
        }

        public IlVariableKind getVariableKind()
        {
            IlVariableKind result = IlVariableKind.valueOf(variableKind_);
            return result != null ? result : IlVariableKind.UNRECOGNIZED;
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
            if(type_ != null)
                output.writeMessage(1, getType());
            if(!getNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, name_);
            if(hasInitialValue_)
                output.writeBool(3, hasInitialValue_);
            if(variableKind_ != IlVariableKind.NONE.getNumber())
                output.writeEnum(4, variableKind_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(type_ != null)
                size += CodedOutputStream.computeMessageSize(1, getType());
            if(!getNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, name_);
            if(hasInitialValue_)
                size += CodedOutputStream.computeBoolSize(3, hasInitialValue_);
            if(variableKind_ != IlVariableKind.NONE.getNumber())
                size += CodedOutputStream.computeEnumSize(4, variableKind_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlVariableMsg))
                return super.equals(obj);
            IlVariableMsg other = (IlVariableMsg)obj;
            if(hasType() != other.hasType())
                return false;
            if(hasType() && !getType().equals(other.getType()))
                return false;
            return getName().equals(other.getName()) && getHasInitialValue() == other.getHasInitialValue() && variableKind_ == other.variableKind_ && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(hasType())
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getType().hashCode();
            }
            hash = 37 * hash + 2;
            hash = 53 * hash + getName().hashCode();
            hash = 37 * hash + 3;
            hash = 53 * hash + Internal.hashBoolean(getHasInitialValue());
            hash = 37 * hash + 4;
            hash = 53 * hash + variableKind_;
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlVariableMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlVariableMsg)PARSER.parseFrom(data);
        }

        public static IlVariableMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlVariableMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlVariableMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlVariableMsg)PARSER.parseFrom(data);
        }

        public static IlVariableMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlVariableMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlVariableMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlVariableMsg)PARSER.parseFrom(data);
        }

        public static IlVariableMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlVariableMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlVariableMsg parseFrom(InputStream input)
            throws IOException
        {
            return (IlVariableMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlVariableMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlVariableMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlVariableMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlVariableMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlVariableMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlVariableMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlVariableMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlVariableMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlVariableMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlVariableMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlVariableMsg prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlVariableMsg getDefaultInstance()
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

        public IlVariableMsg getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int TYPE_FIELD_NUMBER = 1;
        private ProtoAssemblyAllTypes.TypeDefinition type_;
        public static final int NAME_FIELD_NUMBER = 2;
        private volatile Object name_;
        public static final int HAS_INITIAL_VALUE_FIELD_NUMBER = 3;
        private boolean hasInitialValue_;
        public static final int VARIABLE_KIND_FIELD_NUMBER = 4;
        private int variableKind_;
        private byte memoizedIsInitialized;
        private static final IlVariableMsg DEFAULT_INSTANCE = new IlVariableMsg();
        private static final Parser PARSER = new AbstractParser() {

            public IlVariableMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlVariableMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;












        private IlVariableMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlVariableMsg()
        {
            memoizedIsInitialized = -1;
            name_ = "";
            variableKind_ = 0;
        }

        private IlVariableMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            unknownFields = UnknownFieldSet.newBuilder();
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
                        ProtoAssemblyAllTypes.TypeDefinition.Builder subBuilder = null;
                        if(type_ != null)
                            subBuilder = type_.toBuilder();
                        type_ = (ProtoAssemblyAllTypes.TypeDefinition)input.readMessage(ProtoAssemblyAllTypes.TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(type_);
                            type_ = subBuilder.buildPartial();
                        }
                        break;

                    case 18: // '\022'
                        String s = input.readStringRequireUtf8();
                        name_ = s;
                        break;

                    case 24: // '\030'
                        hasInitialValue_ = input.readBool();
                        break;

                    case 32: // ' '
                        int rawValue = input.readEnum();
                        variableKind_ = rawValue;
                        break;

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_271;
            Exception exception;
            exception;
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlVariableMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasType();

        public abstract ProtoAssemblyAllTypes.TypeDefinition getType();

        public abstract ProtoAssemblyAllTypes.TypeDefinitionOrBuilder getTypeOrBuilder();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract boolean getHasInitialValue();

        public abstract int getVariableKindValue();

        public abstract IlVariableMsg.IlVariableKind getVariableKind();
    }

    public static final class IlInstructionMsg extends GeneratedMessageV3
        implements IlInstructionMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlInstructionMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlInstructionMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlInstructionMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg, soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoIlInstructions$IlInstructionMsg)
                {
                    getArgumentsFieldBuilder();
                    getIndicesFieldBuilder();
                    getHandlersFieldBuilder();
                    getSwitchSectionsFieldBuilder();
                }
            }

            public Builder clear()
            {
                super.clear();
                opCode_ = 0;
                if(methodBuilder_ == null)
                {
                    method_ = null;
                } else
                {
                    method_ = null;
                    methodBuilder_ = null;
                }
                if(argumentsBuilder_ == null)
                {
                    arguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    argumentsBuilder_.clear();
                }
                if(valueInstructionBuilder_ == null)
                {
                    valueInstruction_ = null;
                } else
                {
                    valueInstruction_ = null;
                    valueInstructionBuilder_ = null;
                }
                valueConstantString_ = "";
                valueConstantInt32_ = 0;
                valueConstantInt64_ = 0L;
                valueConstantFloat_ = 0.0F;
                valueConstantDouble_ = 0.0D;
                if(targetBuilder_ == null)
                {
                    target_ = null;
                } else
                {
                    target_ = null;
                    targetBuilder_ = null;
                }
                if(typeBuilder_ == null)
                {
                    type_ = null;
                } else
                {
                    type_ = null;
                    typeBuilder_ = null;
                }
                if(fieldBuilder_ == null)
                {
                    field_ = null;
                } else
                {
                    field_ = null;
                    fieldBuilder_ = null;
                }
                if(variableBuilder_ == null)
                {
                    variable_ = null;
                } else
                {
                    variable_ = null;
                    variableBuilder_ = null;
                }
                operator_ = 0;
                sign_ = 0;
                if(leftBuilder_ == null)
                {
                    left_ = null;
                } else
                {
                    left_ = null;
                    leftBuilder_ = null;
                }
                if(rightBuilder_ == null)
                {
                    right_ = null;
                } else
                {
                    right_ = null;
                    rightBuilder_ = null;
                }
                targetLabel_ = "";
                comparisonKind_ = 0;
                if(conditionBuilder_ == null)
                {
                    condition_ = null;
                } else
                {
                    condition_ = null;
                    conditionBuilder_ = null;
                }
                if(trueInstBuilder_ == null)
                {
                    trueInst_ = null;
                } else
                {
                    trueInst_ = null;
                    trueInstBuilder_ = null;
                }
                if(falseInstBuilder_ == null)
                {
                    falseInst_ = null;
                } else
                {
                    falseInst_ = null;
                    falseInstBuilder_ = null;
                }
                if(arrayBuilder_ == null)
                {
                    array_ = null;
                } else
                {
                    array_ = null;
                    arrayBuilder_ = null;
                }
                conversionKind_ = 0;
                inputType_ = 0;
                targetType_ = 0;
                if(argumentBuilder_ == null)
                {
                    argument_ = null;
                } else
                {
                    argument_ = null;
                    argumentBuilder_ = null;
                }
                resultType_ = 0;
                if(indicesBuilder_ == null)
                {
                    indices_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                } else
                {
                    indicesBuilder_.clear();
                }
                if(tryBlockBuilder_ == null)
                {
                    tryBlock_ = null;
                } else
                {
                    tryBlock_ = null;
                    tryBlockBuilder_ = null;
                }
                if(handlersBuilder_ == null)
                {
                    handlers_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                } else
                {
                    handlersBuilder_.clear();
                }
                if(finallyBlockBuilder_ == null)
                {
                    finallyBlock_ = null;
                } else
                {
                    finallyBlock_ = null;
                    finallyBlockBuilder_ = null;
                }
                if(faultBlockBuilder_ == null)
                {
                    faultBlock_ = null;
                } else
                {
                    faultBlock_ = null;
                    faultBlockBuilder_ = null;
                }
                if(bodyBuilder_ == null)
                {
                    body_ = null;
                } else
                {
                    body_ = null;
                    bodyBuilder_ = null;
                }
                if(keyInstrBuilder_ == null)
                {
                    keyInstr_ = null;
                } else
                {
                    keyInstr_ = null;
                    keyInstrBuilder_ = null;
                }
                if(defaultInstBuilder_ == null)
                {
                    defaultInst_ = null;
                } else
                {
                    defaultInst_ = null;
                    defaultInstBuilder_ = null;
                }
                if(switchSectionsBuilder_ == null)
                {
                    switchSections_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -9;
                } else
                {
                    switchSectionsBuilder_.clear();
                }
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlInstructionMsg_descriptor;
            }

            public IlInstructionMsg getDefaultInstanceForType()
            {
                return IlInstructionMsg.getDefaultInstance();
            }

            public IlInstructionMsg build()
            {
                IlInstructionMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlInstructionMsg buildPartial()
            {
                IlInstructionMsg result = new IlInstructionMsg(this);
                int from_bitField0_ = bitField0_;
                result.opCode_ = opCode_;
                if(methodBuilder_ == null)
                    result.method_ = method_;
                else
                    result.method_ = (ProtoAssemblyAllTypes.MethodDefinition)methodBuilder_.build();
                if(argumentsBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        arguments_ = Collections.unmodifiableList(arguments_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.arguments_ = arguments_;
                } else
                {
                    result.arguments_ = argumentsBuilder_.build();
                }
                if(valueInstructionBuilder_ == null)
                    result.valueInstruction_ = valueInstruction_;
                else
                    result.valueInstruction_ = (IlInstructionMsg)valueInstructionBuilder_.build();
                result.valueConstantString_ = valueConstantString_;
                result.valueConstantInt32_ = valueConstantInt32_;
                result.valueConstantInt64_ = valueConstantInt64_;
                result.valueConstantFloat_ = valueConstantFloat_;
                result.valueConstantDouble_ = valueConstantDouble_;
                if(targetBuilder_ == null)
                    result.target_ = target_;
                else
                    result.target_ = (IlInstructionMsg)targetBuilder_.build();
                if(typeBuilder_ == null)
                    result.type_ = type_;
                else
                    result.type_ = (ProtoAssemblyAllTypes.TypeDefinition)typeBuilder_.build();
                if(fieldBuilder_ == null)
                    result.field_ = field_;
                else
                    result.field_ = (ProtoAssemblyAllTypes.FieldDefinition)fieldBuilder_.build();
                if(variableBuilder_ == null)
                    result.variable_ = variable_;
                else
                    result.variable_ = (IlVariableMsg)variableBuilder_.build();
                result.operator_ = operator_;
                result.sign_ = sign_;
                if(leftBuilder_ == null)
                    result.left_ = left_;
                else
                    result.left_ = (IlInstructionMsg)leftBuilder_.build();
                if(rightBuilder_ == null)
                    result.right_ = right_;
                else
                    result.right_ = (IlInstructionMsg)rightBuilder_.build();
                result.targetLabel_ = targetLabel_;
                result.comparisonKind_ = comparisonKind_;
                if(conditionBuilder_ == null)
                    result.condition_ = condition_;
                else
                    result.condition_ = (IlInstructionMsg)conditionBuilder_.build();
                if(trueInstBuilder_ == null)
                    result.trueInst_ = trueInst_;
                else
                    result.trueInst_ = (IlInstructionMsg)trueInstBuilder_.build();
                if(falseInstBuilder_ == null)
                    result.falseInst_ = falseInst_;
                else
                    result.falseInst_ = (IlInstructionMsg)falseInstBuilder_.build();
                if(arrayBuilder_ == null)
                    result.array_ = array_;
                else
                    result.array_ = (IlInstructionMsg)arrayBuilder_.build();
                result.conversionKind_ = conversionKind_;
                result.inputType_ = inputType_;
                result.targetType_ = targetType_;
                if(argumentBuilder_ == null)
                    result.argument_ = argument_;
                else
                    result.argument_ = (IlInstructionMsg)argumentBuilder_.build();
                result.resultType_ = resultType_;
                if(indicesBuilder_ == null)
                {
                    if((bitField0_ & 2) != 0)
                    {
                        indices_ = Collections.unmodifiableList(indices_);
                        bitField0_ = bitField0_ & -3;
                    }
                    result.indices_ = indices_;
                } else
                {
                    result.indices_ = indicesBuilder_.build();
                }
                if(tryBlockBuilder_ == null)
                    result.tryBlock_ = tryBlock_;
                else
                    result.tryBlock_ = (IlBlockContainerMsg)tryBlockBuilder_.build();
                if(handlersBuilder_ == null)
                {
                    if((bitField0_ & 4) != 0)
                    {
                        handlers_ = Collections.unmodifiableList(handlers_);
                        bitField0_ = bitField0_ & -5;
                    }
                    result.handlers_ = handlers_;
                } else
                {
                    result.handlers_ = handlersBuilder_.build();
                }
                if(finallyBlockBuilder_ == null)
                    result.finallyBlock_ = finallyBlock_;
                else
                    result.finallyBlock_ = (IlBlockContainerMsg)finallyBlockBuilder_.build();
                if(faultBlockBuilder_ == null)
                    result.faultBlock_ = faultBlock_;
                else
                    result.faultBlock_ = (IlBlockContainerMsg)faultBlockBuilder_.build();
                if(bodyBuilder_ == null)
                    result.body_ = body_;
                else
                    result.body_ = (IlBlockContainerMsg)bodyBuilder_.build();
                if(keyInstrBuilder_ == null)
                    result.keyInstr_ = keyInstr_;
                else
                    result.keyInstr_ = (IlInstructionMsg)keyInstrBuilder_.build();
                if(defaultInstBuilder_ == null)
                    result.defaultInst_ = defaultInst_;
                else
                    result.defaultInst_ = (IlInstructionMsg)defaultInstBuilder_.build();
                if(switchSectionsBuilder_ == null)
                {
                    if((bitField0_ & 8) != 0)
                    {
                        switchSections_ = Collections.unmodifiableList(switchSections_);
                        bitField0_ = bitField0_ & -9;
                    }
                    result.switchSections_ = switchSections_;
                } else
                {
                    result.switchSections_ = switchSectionsBuilder_.build();
                }
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlInstructionMsg)
                {
                    return mergeFrom((IlInstructionMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlInstructionMsg other)
            {
                if(other == IlInstructionMsg.getDefaultInstance())
                    return this;
                if(other.opCode_ != 0)
                    setOpCodeValue(other.getOpCodeValue());
                if(other.hasMethod())
                    mergeMethod(other.getMethod());
                if(argumentsBuilder_ == null)
                {
                    if(!other.arguments_.isEmpty())
                    {
                        if(arguments_.isEmpty())
                        {
                            arguments_ = other.arguments_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureArgumentsIsMutable();
                            arguments_.addAll(other.arguments_);
                        }
                        onChanged();
                    }
                } else
                if(!other.arguments_.isEmpty())
                    if(argumentsBuilder_.isEmpty())
                    {
                        argumentsBuilder_.dispose();
                        argumentsBuilder_ = null;
                        arguments_ = other.arguments_;
                        bitField0_ = bitField0_ & -2;
                        argumentsBuilder_ = soot.dotnet.proto.ProtoIlInstructions$IlInstructionMsg ? getArgumentsFieldBuilder() : null;
                    } else
                    {
                        argumentsBuilder_.addAllMessages(other.arguments_);
                    }
                if(other.hasValueInstruction())
                    mergeValueInstruction(other.getValueInstruction());
                if(!other.getValueConstantString().isEmpty())
                {
                    valueConstantString_ = other.valueConstantString_;
                    onChanged();
                }
                if(other.getValueConstantInt32() != 0)
                    setValueConstantInt32(other.getValueConstantInt32());
                if(other.getValueConstantInt64() != 0L)
                    setValueConstantInt64(other.getValueConstantInt64());
                if(other.getValueConstantFloat() != 0.0F)
                    setValueConstantFloat(other.getValueConstantFloat());
                if(other.getValueConstantDouble() != 0.0D)
                    setValueConstantDouble(other.getValueConstantDouble());
                if(other.hasTarget())
                    mergeTarget(other.getTarget());
                if(other.hasType())
                    mergeType(other.getType());
                if(other.hasField())
                    mergeField(other.getField());
                if(other.hasVariable())
                    mergeVariable(other.getVariable());
                if(other.operator_ != 0)
                    setOperatorValue(other.getOperatorValue());
                if(other.sign_ != 0)
                    setSignValue(other.getSignValue());
                if(other.hasLeft())
                    mergeLeft(other.getLeft());
                if(other.hasRight())
                    mergeRight(other.getRight());
                if(!other.getTargetLabel().isEmpty())
                {
                    targetLabel_ = other.targetLabel_;
                    onChanged();
                }
                if(other.comparisonKind_ != 0)
                    setComparisonKindValue(other.getComparisonKindValue());
                if(other.hasCondition())
                    mergeCondition(other.getCondition());
                if(other.hasTrueInst())
                    mergeTrueInst(other.getTrueInst());
                if(other.hasFalseInst())
                    mergeFalseInst(other.getFalseInst());
                if(other.hasArray())
                    mergeArray(other.getArray());
                if(other.conversionKind_ != 0)
                    setConversionKindValue(other.getConversionKindValue());
                if(other.inputType_ != 0)
                    setInputTypeValue(other.getInputTypeValue());
                if(other.targetType_ != 0)
                    setTargetTypeValue(other.getTargetTypeValue());
                if(other.hasArgument())
                    mergeArgument(other.getArgument());
                if(other.resultType_ != 0)
                    setResultTypeValue(other.getResultTypeValue());
                if(indicesBuilder_ == null)
                {
                    if(!other.indices_.isEmpty())
                    {
                        if(indices_.isEmpty())
                        {
                            indices_ = other.indices_;
                            bitField0_ = bitField0_ & -3;
                        } else
                        {
                            ensureIndicesIsMutable();
                            indices_.addAll(other.indices_);
                        }
                        onChanged();
                    }
                } else
                if(!other.indices_.isEmpty())
                    if(indicesBuilder_.isEmpty())
                    {
                        indicesBuilder_.dispose();
                        indicesBuilder_ = null;
                        indices_ = other.indices_;
                        bitField0_ = bitField0_ & -3;
                        indicesBuilder_ = soot.dotnet.proto.ProtoIlInstructions$IlInstructionMsg ? getIndicesFieldBuilder() : null;
                    } else
                    {
                        indicesBuilder_.addAllMessages(other.indices_);
                    }
                if(other.hasTryBlock())
                    mergeTryBlock(other.getTryBlock());
                if(handlersBuilder_ == null)
                {
                    if(!other.handlers_.isEmpty())
                    {
                        if(handlers_.isEmpty())
                        {
                            handlers_ = other.handlers_;
                            bitField0_ = bitField0_ & -5;
                        } else
                        {
                            ensureHandlersIsMutable();
                            handlers_.addAll(other.handlers_);
                        }
                        onChanged();
                    }
                } else
                if(!other.handlers_.isEmpty())
                    if(handlersBuilder_.isEmpty())
                    {
                        handlersBuilder_.dispose();
                        handlersBuilder_ = null;
                        handlers_ = other.handlers_;
                        bitField0_ = bitField0_ & -5;
                        handlersBuilder_ = soot.dotnet.proto.ProtoIlInstructions$IlInstructionMsg ? getHandlersFieldBuilder() : null;
                    } else
                    {
                        handlersBuilder_.addAllMessages(other.handlers_);
                    }
                if(other.hasFinallyBlock())
                    mergeFinallyBlock(other.getFinallyBlock());
                if(other.hasFaultBlock())
                    mergeFaultBlock(other.getFaultBlock());
                if(other.hasBody())
                    mergeBody(other.getBody());
                if(other.hasKeyInstr())
                    mergeKeyInstr(other.getKeyInstr());
                if(other.hasDefaultInst())
                    mergeDefaultInst(other.getDefaultInst());
                if(switchSectionsBuilder_ == null)
                {
                    if(!other.switchSections_.isEmpty())
                    {
                        if(switchSections_.isEmpty())
                        {
                            switchSections_ = other.switchSections_;
                            bitField0_ = bitField0_ & -9;
                        } else
                        {
                            ensureSwitchSectionsIsMutable();
                            switchSections_.addAll(other.switchSections_);
                        }
                        onChanged();
                    }
                } else
                if(!other.switchSections_.isEmpty())
                    if(switchSectionsBuilder_.isEmpty())
                    {
                        switchSectionsBuilder_.dispose();
                        switchSectionsBuilder_ = null;
                        switchSections_ = other.switchSections_;
                        bitField0_ = bitField0_ & -9;
                        switchSectionsBuilder_ = soot.dotnet.proto.ProtoIlInstructions$IlInstructionMsg ? getSwitchSectionsFieldBuilder() : null;
                    } else
                    {
                        switchSectionsBuilder_.addAllMessages(other.switchSections_);
                    }
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$3700);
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
                IlInstructionMsg parsedMessage = null;
                try
                {
                    parsedMessage = (IlInstructionMsg)IlInstructionMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlInstructionMsg)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public int getOpCodeValue()
            {
                return opCode_;
            }

            public Builder setOpCodeValue(int value)
            {
                opCode_ = value;
                onChanged();
                return this;
            }

            public IlOpCode getOpCode()
            {
                IlOpCode result = IlOpCode.valueOf(opCode_);
                return result != null ? result : IlOpCode.UNRECOGNIZED;
            }

            public Builder setOpCode(IlOpCode value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    opCode_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearOpCode()
            {
                opCode_ = 0;
                onChanged();
                return this;
            }

            public boolean hasMethod()
            {
                return methodBuilder_ != null || method_ != null;
            }

            public ProtoAssemblyAllTypes.MethodDefinition getMethod()
            {
                if(methodBuilder_ == null)
                    return method_ != null ? method_ : ProtoAssemblyAllTypes.MethodDefinition.getDefaultInstance();
                else
                    return (ProtoAssemblyAllTypes.MethodDefinition)methodBuilder_.getMessage();
            }

            public Builder setMethod(ProtoAssemblyAllTypes.MethodDefinition value)
            {
                if(methodBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    method_ = value;
                    onChanged();
                } else
                {
                    methodBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setMethod(ProtoAssemblyAllTypes.MethodDefinition.Builder builderForValue)
            {
                if(methodBuilder_ == null)
                {
                    method_ = builderForValue.build();
                    onChanged();
                } else
                {
                    methodBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeMethod(ProtoAssemblyAllTypes.MethodDefinition value)
            {
                if(methodBuilder_ == null)
                {
                    if(method_ != null)
                        method_ = ProtoAssemblyAllTypes.MethodDefinition.newBuilder(method_).mergeFrom(value).buildPartial();
                    else
                        method_ = value;
                    onChanged();
                } else
                {
                    methodBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearMethod()
            {
                if(methodBuilder_ == null)
                {
                    method_ = null;
                    onChanged();
                } else
                {
                    method_ = null;
                    methodBuilder_ = null;
                }
                return this;
            }

            public ProtoAssemblyAllTypes.MethodDefinition.Builder getMethodBuilder()
            {
                onChanged();
                return (ProtoAssemblyAllTypes.MethodDefinition.Builder)getMethodFieldBuilder().getBuilder();
            }

            public ProtoAssemblyAllTypes.MethodDefinitionOrBuilder getMethodOrBuilder()
            {
                if(methodBuilder_ != null)
                    return (ProtoAssemblyAllTypes.MethodDefinitionOrBuilder)methodBuilder_.getMessageOrBuilder();
                else
                    return method_ != null ? method_ : ProtoAssemblyAllTypes.MethodDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getMethodFieldBuilder()
            {
                if(methodBuilder_ == null)
                {
                    methodBuilder_ = new SingleFieldBuilderV3(getMethod(), getParentForChildren(), isClean());
                    method_ = null;
                }
                return methodBuilder_;
            }

            private void ensureArgumentsIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    arguments_ = new ArrayList(arguments_);
                    bitField0_ |= 1;
                }
            }

            public List getArgumentsList()
            {
                if(argumentsBuilder_ == null)
                    return Collections.unmodifiableList(arguments_);
                else
                    return argumentsBuilder_.getMessageList();
            }

            public int getArgumentsCount()
            {
                if(argumentsBuilder_ == null)
                    return arguments_.size();
                else
                    return argumentsBuilder_.getCount();
            }

            public IlInstructionMsg getArguments(int index)
            {
                if(argumentsBuilder_ == null)
                    return (IlInstructionMsg)arguments_.get(index);
                else
                    return (IlInstructionMsg)argumentsBuilder_.getMessage(index);
            }

            public Builder setArguments(int index, IlInstructionMsg value)
            {
                if(argumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureArgumentsIsMutable();
                    arguments_.set(index, value);
                    onChanged();
                } else
                {
                    argumentsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setArguments(int index, Builder builderForValue)
            {
                if(argumentsBuilder_ == null)
                {
                    ensureArgumentsIsMutable();
                    arguments_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    argumentsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addArguments(IlInstructionMsg value)
            {
                if(argumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureArgumentsIsMutable();
                    arguments_.add(value);
                    onChanged();
                } else
                {
                    argumentsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addArguments(int index, IlInstructionMsg value)
            {
                if(argumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureArgumentsIsMutable();
                    arguments_.add(index, value);
                    onChanged();
                } else
                {
                    argumentsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addArguments(Builder builderForValue)
            {
                if(argumentsBuilder_ == null)
                {
                    ensureArgumentsIsMutable();
                    arguments_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    argumentsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addArguments(int index, Builder builderForValue)
            {
                if(argumentsBuilder_ == null)
                {
                    ensureArgumentsIsMutable();
                    arguments_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    argumentsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllArguments(Iterable values)
            {
                if(argumentsBuilder_ == null)
                {
                    ensureArgumentsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, arguments_);
                    onChanged();
                } else
                {
                    argumentsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearArguments()
            {
                if(argumentsBuilder_ == null)
                {
                    arguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    argumentsBuilder_.clear();
                }
                return this;
            }

            public Builder removeArguments(int index)
            {
                if(argumentsBuilder_ == null)
                {
                    ensureArgumentsIsMutable();
                    arguments_.remove(index);
                    onChanged();
                } else
                {
                    argumentsBuilder_.remove(index);
                }
                return this;
            }

            public Builder getArgumentsBuilder(int index)
            {
                return (Builder)getArgumentsFieldBuilder().getBuilder(index);
            }

            public IlInstructionMsgOrBuilder getArgumentsOrBuilder(int index)
            {
                if(argumentsBuilder_ == null)
                    return (IlInstructionMsgOrBuilder)arguments_.get(index);
                else
                    return (IlInstructionMsgOrBuilder)argumentsBuilder_.getMessageOrBuilder(index);
            }

            public List getArgumentsOrBuilderList()
            {
                if(argumentsBuilder_ != null)
                    return argumentsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(arguments_);
            }

            public Builder addArgumentsBuilder()
            {
                return (Builder)getArgumentsFieldBuilder().addBuilder(IlInstructionMsg.getDefaultInstance());
            }

            public Builder addArgumentsBuilder(int index)
            {
                return (Builder)getArgumentsFieldBuilder().addBuilder(index, IlInstructionMsg.getDefaultInstance());
            }

            public List getArgumentsBuilderList()
            {
                return getArgumentsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getArgumentsFieldBuilder()
            {
                if(argumentsBuilder_ == null)
                {
                    argumentsBuilder_ = new RepeatedFieldBuilderV3(arguments_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    arguments_ = null;
                }
                return argumentsBuilder_;
            }

            public boolean hasValueInstruction()
            {
                return valueInstructionBuilder_ != null || valueInstruction_ != null;
            }

            public IlInstructionMsg getValueInstruction()
            {
                if(valueInstructionBuilder_ == null)
                    return valueInstruction_ != null ? valueInstruction_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)valueInstructionBuilder_.getMessage();
            }

            public Builder setValueInstruction(IlInstructionMsg value)
            {
                if(valueInstructionBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    valueInstruction_ = value;
                    onChanged();
                } else
                {
                    valueInstructionBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setValueInstruction(Builder builderForValue)
            {
                if(valueInstructionBuilder_ == null)
                {
                    valueInstruction_ = builderForValue.build();
                    onChanged();
                } else
                {
                    valueInstructionBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeValueInstruction(IlInstructionMsg value)
            {
                if(valueInstructionBuilder_ == null)
                {
                    if(valueInstruction_ != null)
                        valueInstruction_ = IlInstructionMsg.newBuilder(valueInstruction_).mergeFrom(value).buildPartial();
                    else
                        valueInstruction_ = value;
                    onChanged();
                } else
                {
                    valueInstructionBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearValueInstruction()
            {
                if(valueInstructionBuilder_ == null)
                {
                    valueInstruction_ = null;
                    onChanged();
                } else
                {
                    valueInstruction_ = null;
                    valueInstructionBuilder_ = null;
                }
                return this;
            }

            public Builder getValueInstructionBuilder()
            {
                onChanged();
                return (Builder)getValueInstructionFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getValueInstructionOrBuilder()
            {
                if(valueInstructionBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)valueInstructionBuilder_.getMessageOrBuilder();
                else
                    return valueInstruction_ != null ? valueInstruction_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getValueInstructionFieldBuilder()
            {
                if(valueInstructionBuilder_ == null)
                {
                    valueInstructionBuilder_ = new SingleFieldBuilderV3(getValueInstruction(), getParentForChildren(), isClean());
                    valueInstruction_ = null;
                }
                return valueInstructionBuilder_;
            }

            public String getValueConstantString()
            {
                Object ref = valueConstantString_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    valueConstantString_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getValueConstantStringBytes()
            {
                Object ref = valueConstantString_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    valueConstantString_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setValueConstantString(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    valueConstantString_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearValueConstantString()
            {
                valueConstantString_ = IlInstructionMsg.getDefaultInstance().getValueConstantString();
                onChanged();
                return this;
            }

            public Builder setValueConstantStringBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    IlInstructionMsg.checkByteStringIsUtf8(value);
                    valueConstantString_ = value;
                    onChanged();
                    return this;
                }
            }

            public int getValueConstantInt32()
            {
                return valueConstantInt32_;
            }

            public Builder setValueConstantInt32(int value)
            {
                valueConstantInt32_ = value;
                onChanged();
                return this;
            }

            public Builder clearValueConstantInt32()
            {
                valueConstantInt32_ = 0;
                onChanged();
                return this;
            }

            public long getValueConstantInt64()
            {
                return valueConstantInt64_;
            }

            public Builder setValueConstantInt64(long value)
            {
                valueConstantInt64_ = value;
                onChanged();
                return this;
            }

            public Builder clearValueConstantInt64()
            {
                valueConstantInt64_ = 0L;
                onChanged();
                return this;
            }

            public float getValueConstantFloat()
            {
                return valueConstantFloat_;
            }

            public Builder setValueConstantFloat(float value)
            {
                valueConstantFloat_ = value;
                onChanged();
                return this;
            }

            public Builder clearValueConstantFloat()
            {
                valueConstantFloat_ = 0.0F;
                onChanged();
                return this;
            }

            public double getValueConstantDouble()
            {
                return valueConstantDouble_;
            }

            public Builder setValueConstantDouble(double value)
            {
                valueConstantDouble_ = value;
                onChanged();
                return this;
            }

            public Builder clearValueConstantDouble()
            {
                valueConstantDouble_ = 0.0D;
                onChanged();
                return this;
            }

            public boolean hasTarget()
            {
                return targetBuilder_ != null || target_ != null;
            }

            public IlInstructionMsg getTarget()
            {
                if(targetBuilder_ == null)
                    return target_ != null ? target_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)targetBuilder_.getMessage();
            }

            public Builder setTarget(IlInstructionMsg value)
            {
                if(targetBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    target_ = value;
                    onChanged();
                } else
                {
                    targetBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setTarget(Builder builderForValue)
            {
                if(targetBuilder_ == null)
                {
                    target_ = builderForValue.build();
                    onChanged();
                } else
                {
                    targetBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeTarget(IlInstructionMsg value)
            {
                if(targetBuilder_ == null)
                {
                    if(target_ != null)
                        target_ = IlInstructionMsg.newBuilder(target_).mergeFrom(value).buildPartial();
                    else
                        target_ = value;
                    onChanged();
                } else
                {
                    targetBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearTarget()
            {
                if(targetBuilder_ == null)
                {
                    target_ = null;
                    onChanged();
                } else
                {
                    target_ = null;
                    targetBuilder_ = null;
                }
                return this;
            }

            public Builder getTargetBuilder()
            {
                onChanged();
                return (Builder)getTargetFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getTargetOrBuilder()
            {
                if(targetBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)targetBuilder_.getMessageOrBuilder();
                else
                    return target_ != null ? target_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getTargetFieldBuilder()
            {
                if(targetBuilder_ == null)
                {
                    targetBuilder_ = new SingleFieldBuilderV3(getTarget(), getParentForChildren(), isClean());
                    target_ = null;
                }
                return targetBuilder_;
            }

            public boolean hasType()
            {
                return typeBuilder_ != null || type_ != null;
            }

            public ProtoAssemblyAllTypes.TypeDefinition getType()
            {
                if(typeBuilder_ == null)
                    return type_ != null ? type_ : ProtoAssemblyAllTypes.TypeDefinition.getDefaultInstance();
                else
                    return (ProtoAssemblyAllTypes.TypeDefinition)typeBuilder_.getMessage();
            }

            public Builder setType(ProtoAssemblyAllTypes.TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    type_ = value;
                    onChanged();
                } else
                {
                    typeBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setType(ProtoAssemblyAllTypes.TypeDefinition.Builder builderForValue)
            {
                if(typeBuilder_ == null)
                {
                    type_ = builderForValue.build();
                    onChanged();
                } else
                {
                    typeBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeType(ProtoAssemblyAllTypes.TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(type_ != null)
                        type_ = ProtoAssemblyAllTypes.TypeDefinition.newBuilder(type_).mergeFrom(value).buildPartial();
                    else
                        type_ = value;
                    onChanged();
                } else
                {
                    typeBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearType()
            {
                if(typeBuilder_ == null)
                {
                    type_ = null;
                    onChanged();
                } else
                {
                    type_ = null;
                    typeBuilder_ = null;
                }
                return this;
            }

            public ProtoAssemblyAllTypes.TypeDefinition.Builder getTypeBuilder()
            {
                onChanged();
                return (ProtoAssemblyAllTypes.TypeDefinition.Builder)getTypeFieldBuilder().getBuilder();
            }

            public ProtoAssemblyAllTypes.TypeDefinitionOrBuilder getTypeOrBuilder()
            {
                if(typeBuilder_ != null)
                    return (ProtoAssemblyAllTypes.TypeDefinitionOrBuilder)typeBuilder_.getMessageOrBuilder();
                else
                    return type_ != null ? type_ : ProtoAssemblyAllTypes.TypeDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getTypeFieldBuilder()
            {
                if(typeBuilder_ == null)
                {
                    typeBuilder_ = new SingleFieldBuilderV3(getType(), getParentForChildren(), isClean());
                    type_ = null;
                }
                return typeBuilder_;
            }

            public boolean hasField()
            {
                return fieldBuilder_ != null || field_ != null;
            }

            public ProtoAssemblyAllTypes.FieldDefinition getField()
            {
                if(fieldBuilder_ == null)
                    return field_ != null ? field_ : ProtoAssemblyAllTypes.FieldDefinition.getDefaultInstance();
                else
                    return (ProtoAssemblyAllTypes.FieldDefinition)fieldBuilder_.getMessage();
            }

            public Builder setField(ProtoAssemblyAllTypes.FieldDefinition value)
            {
                if(fieldBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    field_ = value;
                    onChanged();
                } else
                {
                    fieldBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setField(ProtoAssemblyAllTypes.FieldDefinition.Builder builderForValue)
            {
                if(fieldBuilder_ == null)
                {
                    field_ = builderForValue.build();
                    onChanged();
                } else
                {
                    fieldBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeField(ProtoAssemblyAllTypes.FieldDefinition value)
            {
                if(fieldBuilder_ == null)
                {
                    if(field_ != null)
                        field_ = ProtoAssemblyAllTypes.FieldDefinition.newBuilder(field_).mergeFrom(value).buildPartial();
                    else
                        field_ = value;
                    onChanged();
                } else
                {
                    fieldBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearField()
            {
                if(fieldBuilder_ == null)
                {
                    field_ = null;
                    onChanged();
                } else
                {
                    field_ = null;
                    fieldBuilder_ = null;
                }
                return this;
            }

            public ProtoAssemblyAllTypes.FieldDefinition.Builder getFieldBuilder()
            {
                onChanged();
                return (ProtoAssemblyAllTypes.FieldDefinition.Builder)getFieldFieldBuilder().getBuilder();
            }

            public ProtoAssemblyAllTypes.FieldDefinitionOrBuilder getFieldOrBuilder()
            {
                if(fieldBuilder_ != null)
                    return (ProtoAssemblyAllTypes.FieldDefinitionOrBuilder)fieldBuilder_.getMessageOrBuilder();
                else
                    return field_ != null ? field_ : ProtoAssemblyAllTypes.FieldDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getFieldFieldBuilder()
            {
                if(fieldBuilder_ == null)
                {
                    fieldBuilder_ = new SingleFieldBuilderV3(getField(), getParentForChildren(), isClean());
                    field_ = null;
                }
                return fieldBuilder_;
            }

            public boolean hasVariable()
            {
                return variableBuilder_ != null || variable_ != null;
            }

            public IlVariableMsg getVariable()
            {
                if(variableBuilder_ == null)
                    return variable_ != null ? variable_ : IlVariableMsg.getDefaultInstance();
                else
                    return (IlVariableMsg)variableBuilder_.getMessage();
            }

            public Builder setVariable(IlVariableMsg value)
            {
                if(variableBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    variable_ = value;
                    onChanged();
                } else
                {
                    variableBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setVariable(IlVariableMsg.Builder builderForValue)
            {
                if(variableBuilder_ == null)
                {
                    variable_ = builderForValue.build();
                    onChanged();
                } else
                {
                    variableBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeVariable(IlVariableMsg value)
            {
                if(variableBuilder_ == null)
                {
                    if(variable_ != null)
                        variable_ = IlVariableMsg.newBuilder(variable_).mergeFrom(value).buildPartial();
                    else
                        variable_ = value;
                    onChanged();
                } else
                {
                    variableBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearVariable()
            {
                if(variableBuilder_ == null)
                {
                    variable_ = null;
                    onChanged();
                } else
                {
                    variable_ = null;
                    variableBuilder_ = null;
                }
                return this;
            }

            public IlVariableMsg.Builder getVariableBuilder()
            {
                onChanged();
                return (IlVariableMsg.Builder)getVariableFieldBuilder().getBuilder();
            }

            public IlVariableMsgOrBuilder getVariableOrBuilder()
            {
                if(variableBuilder_ != null)
                    return (IlVariableMsgOrBuilder)variableBuilder_.getMessageOrBuilder();
                else
                    return variable_ != null ? variable_ : IlVariableMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getVariableFieldBuilder()
            {
                if(variableBuilder_ == null)
                {
                    variableBuilder_ = new SingleFieldBuilderV3(getVariable(), getParentForChildren(), isClean());
                    variable_ = null;
                }
                return variableBuilder_;
            }

            public int getOperatorValue()
            {
                return operator_;
            }

            public Builder setOperatorValue(int value)
            {
                operator_ = value;
                onChanged();
                return this;
            }

            public IlBinaryNumericOperator getOperator()
            {
                IlBinaryNumericOperator result = IlBinaryNumericOperator.valueOf(operator_);
                return result != null ? result : IlBinaryNumericOperator.UNRECOGNIZED;
            }

            public Builder setOperator(IlBinaryNumericOperator value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    operator_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearOperator()
            {
                operator_ = 0;
                onChanged();
                return this;
            }

            public int getSignValue()
            {
                return sign_;
            }

            public Builder setSignValue(int value)
            {
                sign_ = value;
                onChanged();
                return this;
            }

            public IlSign getSign()
            {
                IlSign result = IlSign.valueOf(sign_);
                return result != null ? result : IlSign.UNRECOGNIZED;
            }

            public Builder setSign(IlSign value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    sign_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearSign()
            {
                sign_ = 0;
                onChanged();
                return this;
            }

            public boolean hasLeft()
            {
                return leftBuilder_ != null || left_ != null;
            }

            public IlInstructionMsg getLeft()
            {
                if(leftBuilder_ == null)
                    return left_ != null ? left_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)leftBuilder_.getMessage();
            }

            public Builder setLeft(IlInstructionMsg value)
            {
                if(leftBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    left_ = value;
                    onChanged();
                } else
                {
                    leftBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setLeft(Builder builderForValue)
            {
                if(leftBuilder_ == null)
                {
                    left_ = builderForValue.build();
                    onChanged();
                } else
                {
                    leftBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeLeft(IlInstructionMsg value)
            {
                if(leftBuilder_ == null)
                {
                    if(left_ != null)
                        left_ = IlInstructionMsg.newBuilder(left_).mergeFrom(value).buildPartial();
                    else
                        left_ = value;
                    onChanged();
                } else
                {
                    leftBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearLeft()
            {
                if(leftBuilder_ == null)
                {
                    left_ = null;
                    onChanged();
                } else
                {
                    left_ = null;
                    leftBuilder_ = null;
                }
                return this;
            }

            public Builder getLeftBuilder()
            {
                onChanged();
                return (Builder)getLeftFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getLeftOrBuilder()
            {
                if(leftBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)leftBuilder_.getMessageOrBuilder();
                else
                    return left_ != null ? left_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getLeftFieldBuilder()
            {
                if(leftBuilder_ == null)
                {
                    leftBuilder_ = new SingleFieldBuilderV3(getLeft(), getParentForChildren(), isClean());
                    left_ = null;
                }
                return leftBuilder_;
            }

            public boolean hasRight()
            {
                return rightBuilder_ != null || right_ != null;
            }

            public IlInstructionMsg getRight()
            {
                if(rightBuilder_ == null)
                    return right_ != null ? right_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)rightBuilder_.getMessage();
            }

            public Builder setRight(IlInstructionMsg value)
            {
                if(rightBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    right_ = value;
                    onChanged();
                } else
                {
                    rightBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setRight(Builder builderForValue)
            {
                if(rightBuilder_ == null)
                {
                    right_ = builderForValue.build();
                    onChanged();
                } else
                {
                    rightBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeRight(IlInstructionMsg value)
            {
                if(rightBuilder_ == null)
                {
                    if(right_ != null)
                        right_ = IlInstructionMsg.newBuilder(right_).mergeFrom(value).buildPartial();
                    else
                        right_ = value;
                    onChanged();
                } else
                {
                    rightBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearRight()
            {
                if(rightBuilder_ == null)
                {
                    right_ = null;
                    onChanged();
                } else
                {
                    right_ = null;
                    rightBuilder_ = null;
                }
                return this;
            }

            public Builder getRightBuilder()
            {
                onChanged();
                return (Builder)getRightFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getRightOrBuilder()
            {
                if(rightBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)rightBuilder_.getMessageOrBuilder();
                else
                    return right_ != null ? right_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getRightFieldBuilder()
            {
                if(rightBuilder_ == null)
                {
                    rightBuilder_ = new SingleFieldBuilderV3(getRight(), getParentForChildren(), isClean());
                    right_ = null;
                }
                return rightBuilder_;
            }

            public String getTargetLabel()
            {
                Object ref = targetLabel_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    targetLabel_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getTargetLabelBytes()
            {
                Object ref = targetLabel_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    targetLabel_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setTargetLabel(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    targetLabel_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearTargetLabel()
            {
                targetLabel_ = IlInstructionMsg.getDefaultInstance().getTargetLabel();
                onChanged();
                return this;
            }

            public Builder setTargetLabelBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    IlInstructionMsg.checkByteStringIsUtf8(value);
                    targetLabel_ = value;
                    onChanged();
                    return this;
                }
            }

            public int getComparisonKindValue()
            {
                return comparisonKind_;
            }

            public Builder setComparisonKindValue(int value)
            {
                comparisonKind_ = value;
                onChanged();
                return this;
            }

            public IlComparisonKind getComparisonKind()
            {
                IlComparisonKind result = IlComparisonKind.valueOf(comparisonKind_);
                return result != null ? result : IlComparisonKind.UNRECOGNIZED;
            }

            public Builder setComparisonKind(IlComparisonKind value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    comparisonKind_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearComparisonKind()
            {
                comparisonKind_ = 0;
                onChanged();
                return this;
            }

            public boolean hasCondition()
            {
                return conditionBuilder_ != null || condition_ != null;
            }

            public IlInstructionMsg getCondition()
            {
                if(conditionBuilder_ == null)
                    return condition_ != null ? condition_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)conditionBuilder_.getMessage();
            }

            public Builder setCondition(IlInstructionMsg value)
            {
                if(conditionBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    condition_ = value;
                    onChanged();
                } else
                {
                    conditionBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setCondition(Builder builderForValue)
            {
                if(conditionBuilder_ == null)
                {
                    condition_ = builderForValue.build();
                    onChanged();
                } else
                {
                    conditionBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeCondition(IlInstructionMsg value)
            {
                if(conditionBuilder_ == null)
                {
                    if(condition_ != null)
                        condition_ = IlInstructionMsg.newBuilder(condition_).mergeFrom(value).buildPartial();
                    else
                        condition_ = value;
                    onChanged();
                } else
                {
                    conditionBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearCondition()
            {
                if(conditionBuilder_ == null)
                {
                    condition_ = null;
                    onChanged();
                } else
                {
                    condition_ = null;
                    conditionBuilder_ = null;
                }
                return this;
            }

            public Builder getConditionBuilder()
            {
                onChanged();
                return (Builder)getConditionFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getConditionOrBuilder()
            {
                if(conditionBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)conditionBuilder_.getMessageOrBuilder();
                else
                    return condition_ != null ? condition_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getConditionFieldBuilder()
            {
                if(conditionBuilder_ == null)
                {
                    conditionBuilder_ = new SingleFieldBuilderV3(getCondition(), getParentForChildren(), isClean());
                    condition_ = null;
                }
                return conditionBuilder_;
            }

            public boolean hasTrueInst()
            {
                return trueInstBuilder_ != null || trueInst_ != null;
            }

            public IlInstructionMsg getTrueInst()
            {
                if(trueInstBuilder_ == null)
                    return trueInst_ != null ? trueInst_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)trueInstBuilder_.getMessage();
            }

            public Builder setTrueInst(IlInstructionMsg value)
            {
                if(trueInstBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    trueInst_ = value;
                    onChanged();
                } else
                {
                    trueInstBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setTrueInst(Builder builderForValue)
            {
                if(trueInstBuilder_ == null)
                {
                    trueInst_ = builderForValue.build();
                    onChanged();
                } else
                {
                    trueInstBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeTrueInst(IlInstructionMsg value)
            {
                if(trueInstBuilder_ == null)
                {
                    if(trueInst_ != null)
                        trueInst_ = IlInstructionMsg.newBuilder(trueInst_).mergeFrom(value).buildPartial();
                    else
                        trueInst_ = value;
                    onChanged();
                } else
                {
                    trueInstBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearTrueInst()
            {
                if(trueInstBuilder_ == null)
                {
                    trueInst_ = null;
                    onChanged();
                } else
                {
                    trueInst_ = null;
                    trueInstBuilder_ = null;
                }
                return this;
            }

            public Builder getTrueInstBuilder()
            {
                onChanged();
                return (Builder)getTrueInstFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getTrueInstOrBuilder()
            {
                if(trueInstBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)trueInstBuilder_.getMessageOrBuilder();
                else
                    return trueInst_ != null ? trueInst_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getTrueInstFieldBuilder()
            {
                if(trueInstBuilder_ == null)
                {
                    trueInstBuilder_ = new SingleFieldBuilderV3(getTrueInst(), getParentForChildren(), isClean());
                    trueInst_ = null;
                }
                return trueInstBuilder_;
            }

            public boolean hasFalseInst()
            {
                return falseInstBuilder_ != null || falseInst_ != null;
            }

            public IlInstructionMsg getFalseInst()
            {
                if(falseInstBuilder_ == null)
                    return falseInst_ != null ? falseInst_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)falseInstBuilder_.getMessage();
            }

            public Builder setFalseInst(IlInstructionMsg value)
            {
                if(falseInstBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    falseInst_ = value;
                    onChanged();
                } else
                {
                    falseInstBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setFalseInst(Builder builderForValue)
            {
                if(falseInstBuilder_ == null)
                {
                    falseInst_ = builderForValue.build();
                    onChanged();
                } else
                {
                    falseInstBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeFalseInst(IlInstructionMsg value)
            {
                if(falseInstBuilder_ == null)
                {
                    if(falseInst_ != null)
                        falseInst_ = IlInstructionMsg.newBuilder(falseInst_).mergeFrom(value).buildPartial();
                    else
                        falseInst_ = value;
                    onChanged();
                } else
                {
                    falseInstBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearFalseInst()
            {
                if(falseInstBuilder_ == null)
                {
                    falseInst_ = null;
                    onChanged();
                } else
                {
                    falseInst_ = null;
                    falseInstBuilder_ = null;
                }
                return this;
            }

            public Builder getFalseInstBuilder()
            {
                onChanged();
                return (Builder)getFalseInstFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getFalseInstOrBuilder()
            {
                if(falseInstBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)falseInstBuilder_.getMessageOrBuilder();
                else
                    return falseInst_ != null ? falseInst_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getFalseInstFieldBuilder()
            {
                if(falseInstBuilder_ == null)
                {
                    falseInstBuilder_ = new SingleFieldBuilderV3(getFalseInst(), getParentForChildren(), isClean());
                    falseInst_ = null;
                }
                return falseInstBuilder_;
            }

            public boolean hasArray()
            {
                return arrayBuilder_ != null || array_ != null;
            }

            public IlInstructionMsg getArray()
            {
                if(arrayBuilder_ == null)
                    return array_ != null ? array_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)arrayBuilder_.getMessage();
            }

            public Builder setArray(IlInstructionMsg value)
            {
                if(arrayBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    array_ = value;
                    onChanged();
                } else
                {
                    arrayBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setArray(Builder builderForValue)
            {
                if(arrayBuilder_ == null)
                {
                    array_ = builderForValue.build();
                    onChanged();
                } else
                {
                    arrayBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeArray(IlInstructionMsg value)
            {
                if(arrayBuilder_ == null)
                {
                    if(array_ != null)
                        array_ = IlInstructionMsg.newBuilder(array_).mergeFrom(value).buildPartial();
                    else
                        array_ = value;
                    onChanged();
                } else
                {
                    arrayBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearArray()
            {
                if(arrayBuilder_ == null)
                {
                    array_ = null;
                    onChanged();
                } else
                {
                    array_ = null;
                    arrayBuilder_ = null;
                }
                return this;
            }

            public Builder getArrayBuilder()
            {
                onChanged();
                return (Builder)getArrayFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getArrayOrBuilder()
            {
                if(arrayBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)arrayBuilder_.getMessageOrBuilder();
                else
                    return array_ != null ? array_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getArrayFieldBuilder()
            {
                if(arrayBuilder_ == null)
                {
                    arrayBuilder_ = new SingleFieldBuilderV3(getArray(), getParentForChildren(), isClean());
                    array_ = null;
                }
                return arrayBuilder_;
            }

            public int getConversionKindValue()
            {
                return conversionKind_;
            }

            public Builder setConversionKindValue(int value)
            {
                conversionKind_ = value;
                onChanged();
                return this;
            }

            public IlConversionKind getConversionKind()
            {
                IlConversionKind result = IlConversionKind.valueOf(conversionKind_);
                return result != null ? result : IlConversionKind.UNRECOGNIZED;
            }

            public Builder setConversionKind(IlConversionKind value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    conversionKind_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearConversionKind()
            {
                conversionKind_ = 0;
                onChanged();
                return this;
            }

            public int getInputTypeValue()
            {
                return inputType_;
            }

            public Builder setInputTypeValue(int value)
            {
                inputType_ = value;
                onChanged();
                return this;
            }

            public IlStackType getInputType()
            {
                IlStackType result = IlStackType.valueOf(inputType_);
                return result != null ? result : IlStackType.UNRECOGNIZED;
            }

            public Builder setInputType(IlStackType value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    inputType_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearInputType()
            {
                inputType_ = 0;
                onChanged();
                return this;
            }

            public int getTargetTypeValue()
            {
                return targetType_;
            }

            public Builder setTargetTypeValue(int value)
            {
                targetType_ = value;
                onChanged();
                return this;
            }

            public IlPrimitiveType getTargetType()
            {
                IlPrimitiveType result = IlPrimitiveType.valueOf(targetType_);
                return result != null ? result : IlPrimitiveType.UNRECOGNIZED;
            }

            public Builder setTargetType(IlPrimitiveType value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    targetType_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearTargetType()
            {
                targetType_ = 0;
                onChanged();
                return this;
            }

            public boolean hasArgument()
            {
                return argumentBuilder_ != null || argument_ != null;
            }

            public IlInstructionMsg getArgument()
            {
                if(argumentBuilder_ == null)
                    return argument_ != null ? argument_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)argumentBuilder_.getMessage();
            }

            public Builder setArgument(IlInstructionMsg value)
            {
                if(argumentBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    argument_ = value;
                    onChanged();
                } else
                {
                    argumentBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setArgument(Builder builderForValue)
            {
                if(argumentBuilder_ == null)
                {
                    argument_ = builderForValue.build();
                    onChanged();
                } else
                {
                    argumentBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeArgument(IlInstructionMsg value)
            {
                if(argumentBuilder_ == null)
                {
                    if(argument_ != null)
                        argument_ = IlInstructionMsg.newBuilder(argument_).mergeFrom(value).buildPartial();
                    else
                        argument_ = value;
                    onChanged();
                } else
                {
                    argumentBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearArgument()
            {
                if(argumentBuilder_ == null)
                {
                    argument_ = null;
                    onChanged();
                } else
                {
                    argument_ = null;
                    argumentBuilder_ = null;
                }
                return this;
            }

            public Builder getArgumentBuilder()
            {
                onChanged();
                return (Builder)getArgumentFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getArgumentOrBuilder()
            {
                if(argumentBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)argumentBuilder_.getMessageOrBuilder();
                else
                    return argument_ != null ? argument_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getArgumentFieldBuilder()
            {
                if(argumentBuilder_ == null)
                {
                    argumentBuilder_ = new SingleFieldBuilderV3(getArgument(), getParentForChildren(), isClean());
                    argument_ = null;
                }
                return argumentBuilder_;
            }

            public int getResultTypeValue()
            {
                return resultType_;
            }

            public Builder setResultTypeValue(int value)
            {
                resultType_ = value;
                onChanged();
                return this;
            }

            public IlStackType getResultType()
            {
                IlStackType result = IlStackType.valueOf(resultType_);
                return result != null ? result : IlStackType.UNRECOGNIZED;
            }

            public Builder setResultType(IlStackType value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    resultType_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearResultType()
            {
                resultType_ = 0;
                onChanged();
                return this;
            }

            private void ensureIndicesIsMutable()
            {
                if((bitField0_ & 2) == 0)
                {
                    indices_ = new ArrayList(indices_);
                    bitField0_ |= 2;
                }
            }

            public List getIndicesList()
            {
                if(indicesBuilder_ == null)
                    return Collections.unmodifiableList(indices_);
                else
                    return indicesBuilder_.getMessageList();
            }

            public int getIndicesCount()
            {
                if(indicesBuilder_ == null)
                    return indices_.size();
                else
                    return indicesBuilder_.getCount();
            }

            public IlInstructionMsg getIndices(int index)
            {
                if(indicesBuilder_ == null)
                    return (IlInstructionMsg)indices_.get(index);
                else
                    return (IlInstructionMsg)indicesBuilder_.getMessage(index);
            }

            public Builder setIndices(int index, IlInstructionMsg value)
            {
                if(indicesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureIndicesIsMutable();
                    indices_.set(index, value);
                    onChanged();
                } else
                {
                    indicesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setIndices(int index, Builder builderForValue)
            {
                if(indicesBuilder_ == null)
                {
                    ensureIndicesIsMutable();
                    indices_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    indicesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addIndices(IlInstructionMsg value)
            {
                if(indicesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureIndicesIsMutable();
                    indices_.add(value);
                    onChanged();
                } else
                {
                    indicesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addIndices(int index, IlInstructionMsg value)
            {
                if(indicesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureIndicesIsMutable();
                    indices_.add(index, value);
                    onChanged();
                } else
                {
                    indicesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addIndices(Builder builderForValue)
            {
                if(indicesBuilder_ == null)
                {
                    ensureIndicesIsMutable();
                    indices_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    indicesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addIndices(int index, Builder builderForValue)
            {
                if(indicesBuilder_ == null)
                {
                    ensureIndicesIsMutable();
                    indices_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    indicesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllIndices(Iterable values)
            {
                if(indicesBuilder_ == null)
                {
                    ensureIndicesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, indices_);
                    onChanged();
                } else
                {
                    indicesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearIndices()
            {
                if(indicesBuilder_ == null)
                {
                    indices_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                    onChanged();
                } else
                {
                    indicesBuilder_.clear();
                }
                return this;
            }

            public Builder removeIndices(int index)
            {
                if(indicesBuilder_ == null)
                {
                    ensureIndicesIsMutable();
                    indices_.remove(index);
                    onChanged();
                } else
                {
                    indicesBuilder_.remove(index);
                }
                return this;
            }

            public Builder getIndicesBuilder(int index)
            {
                return (Builder)getIndicesFieldBuilder().getBuilder(index);
            }

            public IlInstructionMsgOrBuilder getIndicesOrBuilder(int index)
            {
                if(indicesBuilder_ == null)
                    return (IlInstructionMsgOrBuilder)indices_.get(index);
                else
                    return (IlInstructionMsgOrBuilder)indicesBuilder_.getMessageOrBuilder(index);
            }

            public List getIndicesOrBuilderList()
            {
                if(indicesBuilder_ != null)
                    return indicesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(indices_);
            }

            public Builder addIndicesBuilder()
            {
                return (Builder)getIndicesFieldBuilder().addBuilder(IlInstructionMsg.getDefaultInstance());
            }

            public Builder addIndicesBuilder(int index)
            {
                return (Builder)getIndicesFieldBuilder().addBuilder(index, IlInstructionMsg.getDefaultInstance());
            }

            public List getIndicesBuilderList()
            {
                return getIndicesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getIndicesFieldBuilder()
            {
                if(indicesBuilder_ == null)
                {
                    indicesBuilder_ = new RepeatedFieldBuilderV3(indices_, (bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    indices_ = null;
                }
                return indicesBuilder_;
            }

            public boolean hasTryBlock()
            {
                return tryBlockBuilder_ != null || tryBlock_ != null;
            }

            public IlBlockContainerMsg getTryBlock()
            {
                if(tryBlockBuilder_ == null)
                    return tryBlock_ != null ? tryBlock_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)tryBlockBuilder_.getMessage();
            }

            public Builder setTryBlock(IlBlockContainerMsg value)
            {
                if(tryBlockBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    tryBlock_ = value;
                    onChanged();
                } else
                {
                    tryBlockBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setTryBlock(IlBlockContainerMsg.Builder builderForValue)
            {
                if(tryBlockBuilder_ == null)
                {
                    tryBlock_ = builderForValue.build();
                    onChanged();
                } else
                {
                    tryBlockBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeTryBlock(IlBlockContainerMsg value)
            {
                if(tryBlockBuilder_ == null)
                {
                    if(tryBlock_ != null)
                        tryBlock_ = IlBlockContainerMsg.newBuilder(tryBlock_).mergeFrom(value).buildPartial();
                    else
                        tryBlock_ = value;
                    onChanged();
                } else
                {
                    tryBlockBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearTryBlock()
            {
                if(tryBlockBuilder_ == null)
                {
                    tryBlock_ = null;
                    onChanged();
                } else
                {
                    tryBlock_ = null;
                    tryBlockBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getTryBlockBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getTryBlockFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getTryBlockOrBuilder()
            {
                if(tryBlockBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)tryBlockBuilder_.getMessageOrBuilder();
                else
                    return tryBlock_ != null ? tryBlock_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getTryBlockFieldBuilder()
            {
                if(tryBlockBuilder_ == null)
                {
                    tryBlockBuilder_ = new SingleFieldBuilderV3(getTryBlock(), getParentForChildren(), isClean());
                    tryBlock_ = null;
                }
                return tryBlockBuilder_;
            }

            private void ensureHandlersIsMutable()
            {
                if((bitField0_ & 4) == 0)
                {
                    handlers_ = new ArrayList(handlers_);
                    bitField0_ |= 4;
                }
            }

            public List getHandlersList()
            {
                if(handlersBuilder_ == null)
                    return Collections.unmodifiableList(handlers_);
                else
                    return handlersBuilder_.getMessageList();
            }

            public int getHandlersCount()
            {
                if(handlersBuilder_ == null)
                    return handlers_.size();
                else
                    return handlersBuilder_.getCount();
            }

            public IlTryCatchHandlerMsg getHandlers(int index)
            {
                if(handlersBuilder_ == null)
                    return (IlTryCatchHandlerMsg)handlers_.get(index);
                else
                    return (IlTryCatchHandlerMsg)handlersBuilder_.getMessage(index);
            }

            public Builder setHandlers(int index, IlTryCatchHandlerMsg value)
            {
                if(handlersBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureHandlersIsMutable();
                    handlers_.set(index, value);
                    onChanged();
                } else
                {
                    handlersBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setHandlers(int index, IlTryCatchHandlerMsg.Builder builderForValue)
            {
                if(handlersBuilder_ == null)
                {
                    ensureHandlersIsMutable();
                    handlers_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    handlersBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addHandlers(IlTryCatchHandlerMsg value)
            {
                if(handlersBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureHandlersIsMutable();
                    handlers_.add(value);
                    onChanged();
                } else
                {
                    handlersBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addHandlers(int index, IlTryCatchHandlerMsg value)
            {
                if(handlersBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureHandlersIsMutable();
                    handlers_.add(index, value);
                    onChanged();
                } else
                {
                    handlersBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addHandlers(IlTryCatchHandlerMsg.Builder builderForValue)
            {
                if(handlersBuilder_ == null)
                {
                    ensureHandlersIsMutable();
                    handlers_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    handlersBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addHandlers(int index, IlTryCatchHandlerMsg.Builder builderForValue)
            {
                if(handlersBuilder_ == null)
                {
                    ensureHandlersIsMutable();
                    handlers_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    handlersBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllHandlers(Iterable values)
            {
                if(handlersBuilder_ == null)
                {
                    ensureHandlersIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, handlers_);
                    onChanged();
                } else
                {
                    handlersBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearHandlers()
            {
                if(handlersBuilder_ == null)
                {
                    handlers_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                    onChanged();
                } else
                {
                    handlersBuilder_.clear();
                }
                return this;
            }

            public Builder removeHandlers(int index)
            {
                if(handlersBuilder_ == null)
                {
                    ensureHandlersIsMutable();
                    handlers_.remove(index);
                    onChanged();
                } else
                {
                    handlersBuilder_.remove(index);
                }
                return this;
            }

            public IlTryCatchHandlerMsg.Builder getHandlersBuilder(int index)
            {
                return (IlTryCatchHandlerMsg.Builder)getHandlersFieldBuilder().getBuilder(index);
            }

            public IlTryCatchHandlerMsgOrBuilder getHandlersOrBuilder(int index)
            {
                if(handlersBuilder_ == null)
                    return (IlTryCatchHandlerMsgOrBuilder)handlers_.get(index);
                else
                    return (IlTryCatchHandlerMsgOrBuilder)handlersBuilder_.getMessageOrBuilder(index);
            }

            public List getHandlersOrBuilderList()
            {
                if(handlersBuilder_ != null)
                    return handlersBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(handlers_);
            }

            public IlTryCatchHandlerMsg.Builder addHandlersBuilder()
            {
                return (IlTryCatchHandlerMsg.Builder)getHandlersFieldBuilder().addBuilder(IlTryCatchHandlerMsg.getDefaultInstance());
            }

            public IlTryCatchHandlerMsg.Builder addHandlersBuilder(int index)
            {
                return (IlTryCatchHandlerMsg.Builder)getHandlersFieldBuilder().addBuilder(index, IlTryCatchHandlerMsg.getDefaultInstance());
            }

            public List getHandlersBuilderList()
            {
                return getHandlersFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getHandlersFieldBuilder()
            {
                if(handlersBuilder_ == null)
                {
                    handlersBuilder_ = new RepeatedFieldBuilderV3(handlers_, (bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    handlers_ = null;
                }
                return handlersBuilder_;
            }

            public boolean hasFinallyBlock()
            {
                return finallyBlockBuilder_ != null || finallyBlock_ != null;
            }

            public IlBlockContainerMsg getFinallyBlock()
            {
                if(finallyBlockBuilder_ == null)
                    return finallyBlock_ != null ? finallyBlock_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)finallyBlockBuilder_.getMessage();
            }

            public Builder setFinallyBlock(IlBlockContainerMsg value)
            {
                if(finallyBlockBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    finallyBlock_ = value;
                    onChanged();
                } else
                {
                    finallyBlockBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setFinallyBlock(IlBlockContainerMsg.Builder builderForValue)
            {
                if(finallyBlockBuilder_ == null)
                {
                    finallyBlock_ = builderForValue.build();
                    onChanged();
                } else
                {
                    finallyBlockBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeFinallyBlock(IlBlockContainerMsg value)
            {
                if(finallyBlockBuilder_ == null)
                {
                    if(finallyBlock_ != null)
                        finallyBlock_ = IlBlockContainerMsg.newBuilder(finallyBlock_).mergeFrom(value).buildPartial();
                    else
                        finallyBlock_ = value;
                    onChanged();
                } else
                {
                    finallyBlockBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearFinallyBlock()
            {
                if(finallyBlockBuilder_ == null)
                {
                    finallyBlock_ = null;
                    onChanged();
                } else
                {
                    finallyBlock_ = null;
                    finallyBlockBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getFinallyBlockBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getFinallyBlockFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getFinallyBlockOrBuilder()
            {
                if(finallyBlockBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)finallyBlockBuilder_.getMessageOrBuilder();
                else
                    return finallyBlock_ != null ? finallyBlock_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getFinallyBlockFieldBuilder()
            {
                if(finallyBlockBuilder_ == null)
                {
                    finallyBlockBuilder_ = new SingleFieldBuilderV3(getFinallyBlock(), getParentForChildren(), isClean());
                    finallyBlock_ = null;
                }
                return finallyBlockBuilder_;
            }

            public boolean hasFaultBlock()
            {
                return faultBlockBuilder_ != null || faultBlock_ != null;
            }

            public IlBlockContainerMsg getFaultBlock()
            {
                if(faultBlockBuilder_ == null)
                    return faultBlock_ != null ? faultBlock_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)faultBlockBuilder_.getMessage();
            }

            public Builder setFaultBlock(IlBlockContainerMsg value)
            {
                if(faultBlockBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    faultBlock_ = value;
                    onChanged();
                } else
                {
                    faultBlockBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setFaultBlock(IlBlockContainerMsg.Builder builderForValue)
            {
                if(faultBlockBuilder_ == null)
                {
                    faultBlock_ = builderForValue.build();
                    onChanged();
                } else
                {
                    faultBlockBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeFaultBlock(IlBlockContainerMsg value)
            {
                if(faultBlockBuilder_ == null)
                {
                    if(faultBlock_ != null)
                        faultBlock_ = IlBlockContainerMsg.newBuilder(faultBlock_).mergeFrom(value).buildPartial();
                    else
                        faultBlock_ = value;
                    onChanged();
                } else
                {
                    faultBlockBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearFaultBlock()
            {
                if(faultBlockBuilder_ == null)
                {
                    faultBlock_ = null;
                    onChanged();
                } else
                {
                    faultBlock_ = null;
                    faultBlockBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getFaultBlockBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getFaultBlockFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getFaultBlockOrBuilder()
            {
                if(faultBlockBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)faultBlockBuilder_.getMessageOrBuilder();
                else
                    return faultBlock_ != null ? faultBlock_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getFaultBlockFieldBuilder()
            {
                if(faultBlockBuilder_ == null)
                {
                    faultBlockBuilder_ = new SingleFieldBuilderV3(getFaultBlock(), getParentForChildren(), isClean());
                    faultBlock_ = null;
                }
                return faultBlockBuilder_;
            }

            public boolean hasBody()
            {
                return bodyBuilder_ != null || body_ != null;
            }

            public IlBlockContainerMsg getBody()
            {
                if(bodyBuilder_ == null)
                    return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)bodyBuilder_.getMessage();
            }

            public Builder setBody(IlBlockContainerMsg value)
            {
                if(bodyBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    body_ = value;
                    onChanged();
                } else
                {
                    bodyBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setBody(IlBlockContainerMsg.Builder builderForValue)
            {
                if(bodyBuilder_ == null)
                {
                    body_ = builderForValue.build();
                    onChanged();
                } else
                {
                    bodyBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeBody(IlBlockContainerMsg value)
            {
                if(bodyBuilder_ == null)
                {
                    if(body_ != null)
                        body_ = IlBlockContainerMsg.newBuilder(body_).mergeFrom(value).buildPartial();
                    else
                        body_ = value;
                    onChanged();
                } else
                {
                    bodyBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearBody()
            {
                if(bodyBuilder_ == null)
                {
                    body_ = null;
                    onChanged();
                } else
                {
                    body_ = null;
                    bodyBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getBodyBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getBodyFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getBodyOrBuilder()
            {
                if(bodyBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)bodyBuilder_.getMessageOrBuilder();
                else
                    return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getBodyFieldBuilder()
            {
                if(bodyBuilder_ == null)
                {
                    bodyBuilder_ = new SingleFieldBuilderV3(getBody(), getParentForChildren(), isClean());
                    body_ = null;
                }
                return bodyBuilder_;
            }

            public boolean hasKeyInstr()
            {
                return keyInstrBuilder_ != null || keyInstr_ != null;
            }

            public IlInstructionMsg getKeyInstr()
            {
                if(keyInstrBuilder_ == null)
                    return keyInstr_ != null ? keyInstr_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)keyInstrBuilder_.getMessage();
            }

            public Builder setKeyInstr(IlInstructionMsg value)
            {
                if(keyInstrBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    keyInstr_ = value;
                    onChanged();
                } else
                {
                    keyInstrBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setKeyInstr(Builder builderForValue)
            {
                if(keyInstrBuilder_ == null)
                {
                    keyInstr_ = builderForValue.build();
                    onChanged();
                } else
                {
                    keyInstrBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeKeyInstr(IlInstructionMsg value)
            {
                if(keyInstrBuilder_ == null)
                {
                    if(keyInstr_ != null)
                        keyInstr_ = IlInstructionMsg.newBuilder(keyInstr_).mergeFrom(value).buildPartial();
                    else
                        keyInstr_ = value;
                    onChanged();
                } else
                {
                    keyInstrBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearKeyInstr()
            {
                if(keyInstrBuilder_ == null)
                {
                    keyInstr_ = null;
                    onChanged();
                } else
                {
                    keyInstr_ = null;
                    keyInstrBuilder_ = null;
                }
                return this;
            }

            public Builder getKeyInstrBuilder()
            {
                onChanged();
                return (Builder)getKeyInstrFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getKeyInstrOrBuilder()
            {
                if(keyInstrBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)keyInstrBuilder_.getMessageOrBuilder();
                else
                    return keyInstr_ != null ? keyInstr_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getKeyInstrFieldBuilder()
            {
                if(keyInstrBuilder_ == null)
                {
                    keyInstrBuilder_ = new SingleFieldBuilderV3(getKeyInstr(), getParentForChildren(), isClean());
                    keyInstr_ = null;
                }
                return keyInstrBuilder_;
            }

            public boolean hasDefaultInst()
            {
                return defaultInstBuilder_ != null || defaultInst_ != null;
            }

            public IlInstructionMsg getDefaultInst()
            {
                if(defaultInstBuilder_ == null)
                    return defaultInst_ != null ? defaultInst_ : IlInstructionMsg.getDefaultInstance();
                else
                    return (IlInstructionMsg)defaultInstBuilder_.getMessage();
            }

            public Builder setDefaultInst(IlInstructionMsg value)
            {
                if(defaultInstBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    defaultInst_ = value;
                    onChanged();
                } else
                {
                    defaultInstBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setDefaultInst(Builder builderForValue)
            {
                if(defaultInstBuilder_ == null)
                {
                    defaultInst_ = builderForValue.build();
                    onChanged();
                } else
                {
                    defaultInstBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeDefaultInst(IlInstructionMsg value)
            {
                if(defaultInstBuilder_ == null)
                {
                    if(defaultInst_ != null)
                        defaultInst_ = IlInstructionMsg.newBuilder(defaultInst_).mergeFrom(value).buildPartial();
                    else
                        defaultInst_ = value;
                    onChanged();
                } else
                {
                    defaultInstBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearDefaultInst()
            {
                if(defaultInstBuilder_ == null)
                {
                    defaultInst_ = null;
                    onChanged();
                } else
                {
                    defaultInst_ = null;
                    defaultInstBuilder_ = null;
                }
                return this;
            }

            public Builder getDefaultInstBuilder()
            {
                onChanged();
                return (Builder)getDefaultInstFieldBuilder().getBuilder();
            }

            public IlInstructionMsgOrBuilder getDefaultInstOrBuilder()
            {
                if(defaultInstBuilder_ != null)
                    return (IlInstructionMsgOrBuilder)defaultInstBuilder_.getMessageOrBuilder();
                else
                    return defaultInst_ != null ? defaultInst_ : IlInstructionMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getDefaultInstFieldBuilder()
            {
                if(defaultInstBuilder_ == null)
                {
                    defaultInstBuilder_ = new SingleFieldBuilderV3(getDefaultInst(), getParentForChildren(), isClean());
                    defaultInst_ = null;
                }
                return defaultInstBuilder_;
            }

            private void ensureSwitchSectionsIsMutable()
            {
                if((bitField0_ & 8) == 0)
                {
                    switchSections_ = new ArrayList(switchSections_);
                    bitField0_ |= 8;
                }
            }

            public List getSwitchSectionsList()
            {
                if(switchSectionsBuilder_ == null)
                    return Collections.unmodifiableList(switchSections_);
                else
                    return switchSectionsBuilder_.getMessageList();
            }

            public int getSwitchSectionsCount()
            {
                if(switchSectionsBuilder_ == null)
                    return switchSections_.size();
                else
                    return switchSectionsBuilder_.getCount();
            }

            public IlSwitchSectionMsg getSwitchSections(int index)
            {
                if(switchSectionsBuilder_ == null)
                    return (IlSwitchSectionMsg)switchSections_.get(index);
                else
                    return (IlSwitchSectionMsg)switchSectionsBuilder_.getMessage(index);
            }

            public Builder setSwitchSections(int index, IlSwitchSectionMsg value)
            {
                if(switchSectionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureSwitchSectionsIsMutable();
                    switchSections_.set(index, value);
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setSwitchSections(int index, IlSwitchSectionMsg.Builder builderForValue)
            {
                if(switchSectionsBuilder_ == null)
                {
                    ensureSwitchSectionsIsMutable();
                    switchSections_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addSwitchSections(IlSwitchSectionMsg value)
            {
                if(switchSectionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureSwitchSectionsIsMutable();
                    switchSections_.add(value);
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addSwitchSections(int index, IlSwitchSectionMsg value)
            {
                if(switchSectionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureSwitchSectionsIsMutable();
                    switchSections_.add(index, value);
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addSwitchSections(IlSwitchSectionMsg.Builder builderForValue)
            {
                if(switchSectionsBuilder_ == null)
                {
                    ensureSwitchSectionsIsMutable();
                    switchSections_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addSwitchSections(int index, IlSwitchSectionMsg.Builder builderForValue)
            {
                if(switchSectionsBuilder_ == null)
                {
                    ensureSwitchSectionsIsMutable();
                    switchSections_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllSwitchSections(Iterable values)
            {
                if(switchSectionsBuilder_ == null)
                {
                    ensureSwitchSectionsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, switchSections_);
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearSwitchSections()
            {
                if(switchSectionsBuilder_ == null)
                {
                    switchSections_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -9;
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.clear();
                }
                return this;
            }

            public Builder removeSwitchSections(int index)
            {
                if(switchSectionsBuilder_ == null)
                {
                    ensureSwitchSectionsIsMutable();
                    switchSections_.remove(index);
                    onChanged();
                } else
                {
                    switchSectionsBuilder_.remove(index);
                }
                return this;
            }

            public IlSwitchSectionMsg.Builder getSwitchSectionsBuilder(int index)
            {
                return (IlSwitchSectionMsg.Builder)getSwitchSectionsFieldBuilder().getBuilder(index);
            }

            public IlSwitchSectionMsgOrBuilder getSwitchSectionsOrBuilder(int index)
            {
                if(switchSectionsBuilder_ == null)
                    return (IlSwitchSectionMsgOrBuilder)switchSections_.get(index);
                else
                    return (IlSwitchSectionMsgOrBuilder)switchSectionsBuilder_.getMessageOrBuilder(index);
            }

            public List getSwitchSectionsOrBuilderList()
            {
                if(switchSectionsBuilder_ != null)
                    return switchSectionsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(switchSections_);
            }

            public IlSwitchSectionMsg.Builder addSwitchSectionsBuilder()
            {
                return (IlSwitchSectionMsg.Builder)getSwitchSectionsFieldBuilder().addBuilder(IlSwitchSectionMsg.getDefaultInstance());
            }

            public IlSwitchSectionMsg.Builder addSwitchSectionsBuilder(int index)
            {
                return (IlSwitchSectionMsg.Builder)getSwitchSectionsFieldBuilder().addBuilder(index, IlSwitchSectionMsg.getDefaultInstance());
            }

            public List getSwitchSectionsBuilderList()
            {
                return getSwitchSectionsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getSwitchSectionsFieldBuilder()
            {
                if(switchSectionsBuilder_ == null)
                {
                    switchSectionsBuilder_ = new RepeatedFieldBuilderV3(switchSections_, (bitField0_ & 8) != 0, getParentForChildren(), isClean());
                    switchSections_ = null;
                }
                return switchSectionsBuilder_;
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private int bitField0_;
            private int opCode_;
            private ProtoAssemblyAllTypes.MethodDefinition method_;
            private SingleFieldBuilderV3 methodBuilder_;
            private List arguments_;
            private RepeatedFieldBuilderV3 argumentsBuilder_;
            private IlInstructionMsg valueInstruction_;
            private SingleFieldBuilderV3 valueInstructionBuilder_;
            private Object valueConstantString_;
            private int valueConstantInt32_;
            private long valueConstantInt64_;
            private float valueConstantFloat_;
            private double valueConstantDouble_;
            private IlInstructionMsg target_;
            private SingleFieldBuilderV3 targetBuilder_;
            private ProtoAssemblyAllTypes.TypeDefinition type_;
            private SingleFieldBuilderV3 typeBuilder_;
            private ProtoAssemblyAllTypes.FieldDefinition field_;
            private SingleFieldBuilderV3 fieldBuilder_;
            private IlVariableMsg variable_;
            private SingleFieldBuilderV3 variableBuilder_;
            private int operator_;
            private int sign_;
            private IlInstructionMsg left_;
            private SingleFieldBuilderV3 leftBuilder_;
            private IlInstructionMsg right_;
            private SingleFieldBuilderV3 rightBuilder_;
            private Object targetLabel_;
            private int comparisonKind_;
            private IlInstructionMsg condition_;
            private SingleFieldBuilderV3 conditionBuilder_;
            private IlInstructionMsg trueInst_;
            private SingleFieldBuilderV3 trueInstBuilder_;
            private IlInstructionMsg falseInst_;
            private SingleFieldBuilderV3 falseInstBuilder_;
            private IlInstructionMsg array_;
            private SingleFieldBuilderV3 arrayBuilder_;
            private int conversionKind_;
            private int inputType_;
            private int targetType_;
            private IlInstructionMsg argument_;
            private SingleFieldBuilderV3 argumentBuilder_;
            private int resultType_;
            private List indices_;
            private RepeatedFieldBuilderV3 indicesBuilder_;
            private IlBlockContainerMsg tryBlock_;
            private SingleFieldBuilderV3 tryBlockBuilder_;
            private List handlers_;
            private RepeatedFieldBuilderV3 handlersBuilder_;
            private IlBlockContainerMsg finallyBlock_;
            private SingleFieldBuilderV3 finallyBlockBuilder_;
            private IlBlockContainerMsg faultBlock_;
            private SingleFieldBuilderV3 faultBlockBuilder_;
            private IlBlockContainerMsg body_;
            private SingleFieldBuilderV3 bodyBuilder_;
            private IlInstructionMsg keyInstr_;
            private SingleFieldBuilderV3 keyInstrBuilder_;
            private IlInstructionMsg defaultInst_;
            private SingleFieldBuilderV3 defaultInstBuilder_;
            private List switchSections_;
            private RepeatedFieldBuilderV3 switchSectionsBuilder_;

            private Builder()
            {
                opCode_ = 0;
                arguments_ = Collections.emptyList();
                valueConstantString_ = "";
                operator_ = 0;
                sign_ = 0;
                targetLabel_ = "";
                comparisonKind_ = 0;
                conversionKind_ = 0;
                inputType_ = 0;
                targetType_ = 0;
                resultType_ = 0;
                indices_ = Collections.emptyList();
                handlers_ = Collections.emptyList();
                switchSections_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                opCode_ = 0;
                arguments_ = Collections.emptyList();
                valueConstantString_ = "";
                operator_ = 0;
                sign_ = 0;
                targetLabel_ = "";
                comparisonKind_ = 0;
                conversionKind_ = 0;
                inputType_ = 0;
                targetType_ = 0;
                resultType_ = 0;
                indices_ = Collections.emptyList();
                handlers_ = Collections.emptyList();
                switchSections_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }

        public static final class IlPrimitiveType extends Enum
            implements ProtocolMessageEnum
        {

            public static IlPrimitiveType[] values()
            {
                return (IlPrimitiveType[])$VALUES.clone();
            }

            public static IlPrimitiveType valueOf(String name)
            {
                return (IlPrimitiveType)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlPrimitiveType valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlPrimitiveType forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_PRIMITIVE_TYPE;

                case 1: // '\001'
                    return None;

                case 2: // '\002'
                    return I1;

                case 3: // '\003'
                    return I2;

                case 4: // '\004'
                    return I4;

                case 5: // '\005'
                    return I8;

                case 6: // '\006'
                    return R4;

                case 7: // '\007'
                    return R8;

                case 8: // '\b'
                    return U1;

                case 9: // '\t'
                    return U2;

                case 10: // '\n'
                    return U4;

                case 11: // '\013'
                    return U8;

                case 12: // '\f'
                    return I;

                case 13: // '\r'
                    return U;

                case 14: // '\016'
                    return Ref;

                case 15: // '\017'
                    return R;

                case 16: // '\020'
                    return Unknown;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(6);
            }

            public static IlPrimitiveType valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlPrimitiveType NONE_PRIMITIVE_TYPE;
            public static final IlPrimitiveType None;
            public static final IlPrimitiveType I1;
            public static final IlPrimitiveType I2;
            public static final IlPrimitiveType I4;
            public static final IlPrimitiveType I8;
            public static final IlPrimitiveType R4;
            public static final IlPrimitiveType R8;
            public static final IlPrimitiveType U1;
            public static final IlPrimitiveType U2;
            public static final IlPrimitiveType U4;
            public static final IlPrimitiveType U8;
            public static final IlPrimitiveType I;
            public static final IlPrimitiveType U;
            public static final IlPrimitiveType Ref;
            public static final IlPrimitiveType R;
            public static final IlPrimitiveType Unknown;
            public static final IlPrimitiveType UNRECOGNIZED;
            public static final int NONE_PRIMITIVE_TYPE_VALUE = 0;
            public static final int None_VALUE = 1;
            public static final int I1_VALUE = 2;
            public static final int I2_VALUE = 3;
            public static final int I4_VALUE = 4;
            public static final int I8_VALUE = 5;
            public static final int R4_VALUE = 6;
            public static final int R8_VALUE = 7;
            public static final int U1_VALUE = 8;
            public static final int U2_VALUE = 9;
            public static final int U4_VALUE = 10;
            public static final int U8_VALUE = 11;
            public static final int I_VALUE = 12;
            public static final int U_VALUE = 13;
            public static final int Ref_VALUE = 14;
            public static final int R_VALUE = 15;
            public static final int Unknown_VALUE = 16;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlPrimitiveType findValueByNumber(int number)
                {
                    return IlPrimitiveType.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlPrimitiveType VALUES[] = values();
            private final int value;
            private static final IlPrimitiveType $VALUES[];

            static 
            {
                NONE_PRIMITIVE_TYPE = new IlPrimitiveType("NONE_PRIMITIVE_TYPE", 0, 0);
                None = new IlPrimitiveType("None", 1, 1);
                I1 = new IlPrimitiveType("I1", 2, 2);
                I2 = new IlPrimitiveType("I2", 3, 3);
                I4 = new IlPrimitiveType("I4", 4, 4);
                I8 = new IlPrimitiveType("I8", 5, 5);
                R4 = new IlPrimitiveType("R4", 6, 6);
                R8 = new IlPrimitiveType("R8", 7, 7);
                U1 = new IlPrimitiveType("U1", 8, 8);
                U2 = new IlPrimitiveType("U2", 9, 9);
                U4 = new IlPrimitiveType("U4", 10, 10);
                U8 = new IlPrimitiveType("U8", 11, 11);
                I = new IlPrimitiveType("I", 12, 12);
                U = new IlPrimitiveType("U", 13, 13);
                Ref = new IlPrimitiveType("Ref", 14, 14);
                R = new IlPrimitiveType("R", 15, 15);
                Unknown = new IlPrimitiveType("Unknown", 16, 16);
                UNRECOGNIZED = new IlPrimitiveType("UNRECOGNIZED", 17, -1);
                $VALUES = (new IlPrimitiveType[] {
                    NONE_PRIMITIVE_TYPE, None, I1, I2, I4, I8, R4, R8, U1, U2, 
                    U4, U8, I, U, Ref, R, Unknown, UNRECOGNIZED
                });
            }

            private IlPrimitiveType(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }

        public static final class IlStackType extends Enum
            implements ProtocolMessageEnum
        {

            public static IlStackType[] values()
            {
                return (IlStackType[])$VALUES.clone();
            }

            public static IlStackType valueOf(String name)
            {
                return (IlStackType)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlStackType, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlStackType valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlStackType forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_STACK_TYPE;

                case 1: // '\001'
                    return Unknown_STACK;

                case 2: // '\002'
                    return I4_STACK;

                case 3: // '\003'
                    return I_STACK;

                case 4: // '\004'
                    return I8_STACK;

                case 5: // '\005'
                    return F4;

                case 6: // '\006'
                    return F8;

                case 7: // '\007'
                    return O;

                case 8: // '\b'
                    return Ref_STACK;

                case 9: // '\t'
                    return Void;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(5);
            }

            public static IlStackType valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlStackType NONE_STACK_TYPE;
            public static final IlStackType Unknown_STACK;
            public static final IlStackType I4_STACK;
            public static final IlStackType I_STACK;
            public static final IlStackType I8_STACK;
            public static final IlStackType F4;
            public static final IlStackType F8;
            public static final IlStackType O;
            public static final IlStackType Ref_STACK;
            public static final IlStackType Void;
            public static final IlStackType UNRECOGNIZED;
            public static final int NONE_STACK_TYPE_VALUE = 0;
            public static final int Unknown_STACK_VALUE = 1;
            public static final int I4_STACK_VALUE = 2;
            public static final int I_STACK_VALUE = 3;
            public static final int I8_STACK_VALUE = 4;
            public static final int F4_VALUE = 5;
            public static final int F8_VALUE = 6;
            public static final int O_VALUE = 7;
            public static final int Ref_STACK_VALUE = 8;
            public static final int Void_VALUE = 9;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlStackType findValueByNumber(int number)
                {
                    return IlStackType.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlStackType VALUES[] = values();
            private final int value;
            private static final IlStackType $VALUES[];

            static 
            {
                NONE_STACK_TYPE = new IlStackType("NONE_STACK_TYPE", 0, 0);
                Unknown_STACK = new IlStackType("Unknown_STACK", 1, 1);
                I4_STACK = new IlStackType("I4_STACK", 2, 2);
                I_STACK = new IlStackType("I_STACK", 3, 3);
                I8_STACK = new IlStackType("I8_STACK", 4, 4);
                F4 = new IlStackType("F4", 5, 5);
                F8 = new IlStackType("F8", 6, 6);
                O = new IlStackType("O", 7, 7);
                Ref_STACK = new IlStackType("Ref_STACK", 8, 8);
                Void = new IlStackType("Void", 9, 9);
                UNRECOGNIZED = new IlStackType("UNRECOGNIZED", 10, -1);
                $VALUES = (new IlStackType[] {
                    NONE_STACK_TYPE, Unknown_STACK, I4_STACK, I_STACK, I8_STACK, F4, F8, O, Ref_STACK, Void, 
                    UNRECOGNIZED
                });
            }

            private IlStackType(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }

        public static final class IlConversionKind extends Enum
            implements ProtocolMessageEnum
        {

            public static IlConversionKind[] values()
            {
                return (IlConversionKind[])$VALUES.clone();
            }

            public static IlConversionKind valueOf(String name)
            {
                return (IlConversionKind)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlConversionKind, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlConversionKind valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlConversionKind forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_CONVERSION;

                case 1: // '\001'
                    return Invalid;

                case 2: // '\002'
                    return Nop;

                case 3: // '\003'
                    return IntToFloat;

                case 4: // '\004'
                    return FloatToInt;

                case 5: // '\005'
                    return FloatPrecisionChange;

                case 6: // '\006'
                    return SignExtend;

                case 7: // '\007'
                    return ZeroExtend;

                case 8: // '\b'
                    return Truncate;

                case 9: // '\t'
                    return StopGCTracking;

                case 10: // '\n'
                    return StartGCTracking;

                case 11: // '\013'
                    return ObjectInterior;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(4);
            }

            public static IlConversionKind valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlConversionKind NONE_CONVERSION;
            public static final IlConversionKind Invalid;
            public static final IlConversionKind Nop;
            public static final IlConversionKind IntToFloat;
            public static final IlConversionKind FloatToInt;
            public static final IlConversionKind FloatPrecisionChange;
            public static final IlConversionKind SignExtend;
            public static final IlConversionKind ZeroExtend;
            public static final IlConversionKind Truncate;
            public static final IlConversionKind StopGCTracking;
            public static final IlConversionKind StartGCTracking;
            public static final IlConversionKind ObjectInterior;
            public static final IlConversionKind UNRECOGNIZED;
            public static final int NONE_CONVERSION_VALUE = 0;
            public static final int Invalid_VALUE = 1;
            public static final int Nop_VALUE = 2;
            public static final int IntToFloat_VALUE = 3;
            public static final int FloatToInt_VALUE = 4;
            public static final int FloatPrecisionChange_VALUE = 5;
            public static final int SignExtend_VALUE = 6;
            public static final int ZeroExtend_VALUE = 7;
            public static final int Truncate_VALUE = 8;
            public static final int StopGCTracking_VALUE = 9;
            public static final int StartGCTracking_VALUE = 10;
            public static final int ObjectInterior_VALUE = 11;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlConversionKind findValueByNumber(int number)
                {
                    return IlConversionKind.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlConversionKind VALUES[] = values();
            private final int value;
            private static final IlConversionKind $VALUES[];

            static 
            {
                NONE_CONVERSION = new IlConversionKind("NONE_CONVERSION", 0, 0);
                Invalid = new IlConversionKind("Invalid", 1, 1);
                Nop = new IlConversionKind("Nop", 2, 2);
                IntToFloat = new IlConversionKind("IntToFloat", 3, 3);
                FloatToInt = new IlConversionKind("FloatToInt", 4, 4);
                FloatPrecisionChange = new IlConversionKind("FloatPrecisionChange", 5, 5);
                SignExtend = new IlConversionKind("SignExtend", 6, 6);
                ZeroExtend = new IlConversionKind("ZeroExtend", 7, 7);
                Truncate = new IlConversionKind("Truncate", 8, 8);
                StopGCTracking = new IlConversionKind("StopGCTracking", 9, 9);
                StartGCTracking = new IlConversionKind("StartGCTracking", 10, 10);
                ObjectInterior = new IlConversionKind("ObjectInterior", 11, 11);
                UNRECOGNIZED = new IlConversionKind("UNRECOGNIZED", 12, -1);
                $VALUES = (new IlConversionKind[] {
                    NONE_CONVERSION, Invalid, Nop, IntToFloat, FloatToInt, FloatPrecisionChange, SignExtend, ZeroExtend, Truncate, StopGCTracking, 
                    StartGCTracking, ObjectInterior, UNRECOGNIZED
                });
            }

            private IlConversionKind(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }

        public static final class IlComparisonKind extends Enum
            implements ProtocolMessageEnum
        {

            public static IlComparisonKind[] values()
            {
                return (IlComparisonKind[])$VALUES.clone();
            }

            public static IlComparisonKind valueOf(String name)
            {
                return (IlComparisonKind)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlComparisonKind, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlComparisonKind valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlComparisonKind forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_KIND;

                case 1: // '\001'
                    return Equality;

                case 2: // '\002'
                    return Inequality;

                case 3: // '\003'
                    return LessThan;

                case 4: // '\004'
                    return LessThanOrEqual;

                case 5: // '\005'
                    return GreaterThan;

                case 6: // '\006'
                    return GreaterThanOrEqual;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(3);
            }

            public static IlComparisonKind valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlComparisonKind NONE_KIND;
            public static final IlComparisonKind Equality;
            public static final IlComparisonKind Inequality;
            public static final IlComparisonKind LessThan;
            public static final IlComparisonKind LessThanOrEqual;
            public static final IlComparisonKind GreaterThan;
            public static final IlComparisonKind GreaterThanOrEqual;
            public static final IlComparisonKind UNRECOGNIZED;
            public static final int NONE_KIND_VALUE = 0;
            public static final int Equality_VALUE = 1;
            public static final int Inequality_VALUE = 2;
            public static final int LessThan_VALUE = 3;
            public static final int LessThanOrEqual_VALUE = 4;
            public static final int GreaterThan_VALUE = 5;
            public static final int GreaterThanOrEqual_VALUE = 6;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlComparisonKind findValueByNumber(int number)
                {
                    return IlComparisonKind.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlComparisonKind VALUES[] = values();
            private final int value;
            private static final IlComparisonKind $VALUES[];

            static 
            {
                NONE_KIND = new IlComparisonKind("NONE_KIND", 0, 0);
                Equality = new IlComparisonKind("Equality", 1, 1);
                Inequality = new IlComparisonKind("Inequality", 2, 2);
                LessThan = new IlComparisonKind("LessThan", 3, 3);
                LessThanOrEqual = new IlComparisonKind("LessThanOrEqual", 4, 4);
                GreaterThan = new IlComparisonKind("GreaterThan", 5, 5);
                GreaterThanOrEqual = new IlComparisonKind("GreaterThanOrEqual", 6, 6);
                UNRECOGNIZED = new IlComparisonKind("UNRECOGNIZED", 7, -1);
                $VALUES = (new IlComparisonKind[] {
                    NONE_KIND, Equality, Inequality, LessThan, LessThanOrEqual, GreaterThan, GreaterThanOrEqual, UNRECOGNIZED
                });
            }

            private IlComparisonKind(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }

        public static final class IlSign extends Enum
            implements ProtocolMessageEnum
        {

            public static IlSign[] values()
            {
                return (IlSign[])$VALUES.clone();
            }

            public static IlSign valueOf(String name)
            {
                return (IlSign)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlSign, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlSign valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlSign forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_SIGN;

                case 1: // '\001'
                    return Signed;

                case 2: // '\002'
                    return Unsigned;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(2);
            }

            public static IlSign valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlSign NONE_SIGN;
            public static final IlSign Signed;
            public static final IlSign Unsigned;
            public static final IlSign UNRECOGNIZED;
            public static final int NONE_SIGN_VALUE = 0;
            public static final int Signed_VALUE = 1;
            public static final int Unsigned_VALUE = 2;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlSign findValueByNumber(int number)
                {
                    return IlSign.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlSign VALUES[] = values();
            private final int value;
            private static final IlSign $VALUES[];

            static 
            {
                NONE_SIGN = new IlSign("NONE_SIGN", 0, 0);
                Signed = new IlSign("Signed", 1, 1);
                Unsigned = new IlSign("Unsigned", 2, 2);
                UNRECOGNIZED = new IlSign("UNRECOGNIZED", 3, -1);
                $VALUES = (new IlSign[] {
                    NONE_SIGN, Signed, Unsigned, UNRECOGNIZED
                });
            }

            private IlSign(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }

        public static final class IlBinaryNumericOperator extends Enum
            implements ProtocolMessageEnum
        {

            public static IlBinaryNumericOperator[] values()
            {
                return (IlBinaryNumericOperator[])$VALUES.clone();
            }

            public static IlBinaryNumericOperator valueOf(String name)
            {
                return (IlBinaryNumericOperator)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlBinaryNumericOperator valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlBinaryNumericOperator forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_BINARY;

                case 1: // '\001'
                    return Add;

                case 2: // '\002'
                    return Sub;

                case 3: // '\003'
                    return Mul;

                case 4: // '\004'
                    return Div;

                case 5: // '\005'
                    return Rem;

                case 6: // '\006'
                    return BitAnd;

                case 7: // '\007'
                    return BitOr;

                case 8: // '\b'
                    return BitXor;

                case 9: // '\t'
                    return ShiftLeft;

                case 10: // '\n'
                    return ShiftRight;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(1);
            }

            public static IlBinaryNumericOperator valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlBinaryNumericOperator NONE_BINARY;
            public static final IlBinaryNumericOperator Add;
            public static final IlBinaryNumericOperator Sub;
            public static final IlBinaryNumericOperator Mul;
            public static final IlBinaryNumericOperator Div;
            public static final IlBinaryNumericOperator Rem;
            public static final IlBinaryNumericOperator BitAnd;
            public static final IlBinaryNumericOperator BitOr;
            public static final IlBinaryNumericOperator BitXor;
            public static final IlBinaryNumericOperator ShiftLeft;
            public static final IlBinaryNumericOperator ShiftRight;
            public static final IlBinaryNumericOperator UNRECOGNIZED;
            public static final int NONE_BINARY_VALUE = 0;
            public static final int Add_VALUE = 1;
            public static final int Sub_VALUE = 2;
            public static final int Mul_VALUE = 3;
            public static final int Div_VALUE = 4;
            public static final int Rem_VALUE = 5;
            public static final int BitAnd_VALUE = 6;
            public static final int BitOr_VALUE = 7;
            public static final int BitXor_VALUE = 8;
            public static final int ShiftLeft_VALUE = 9;
            public static final int ShiftRight_VALUE = 10;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlBinaryNumericOperator findValueByNumber(int number)
                {
                    return IlBinaryNumericOperator.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlBinaryNumericOperator VALUES[] = values();
            private final int value;
            private static final IlBinaryNumericOperator $VALUES[];

            static 
            {
                NONE_BINARY = new IlBinaryNumericOperator("NONE_BINARY", 0, 0);
                Add = new IlBinaryNumericOperator("Add", 1, 1);
                Sub = new IlBinaryNumericOperator("Sub", 2, 2);
                Mul = new IlBinaryNumericOperator("Mul", 3, 3);
                Div = new IlBinaryNumericOperator("Div", 4, 4);
                Rem = new IlBinaryNumericOperator("Rem", 5, 5);
                BitAnd = new IlBinaryNumericOperator("BitAnd", 6, 6);
                BitOr = new IlBinaryNumericOperator("BitOr", 7, 7);
                BitXor = new IlBinaryNumericOperator("BitXor", 8, 8);
                ShiftLeft = new IlBinaryNumericOperator("ShiftLeft", 9, 9);
                ShiftRight = new IlBinaryNumericOperator("ShiftRight", 10, 10);
                UNRECOGNIZED = new IlBinaryNumericOperator("UNRECOGNIZED", 11, -1);
                $VALUES = (new IlBinaryNumericOperator[] {
                    NONE_BINARY, Add, Sub, Mul, Div, Rem, BitAnd, BitOr, BitXor, ShiftLeft, 
                    ShiftRight, UNRECOGNIZED
                });
            }

            private IlBinaryNumericOperator(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }

        public static final class IlOpCode extends Enum
            implements ProtocolMessageEnum
        {

            public static IlOpCode[] values()
            {
                return (IlOpCode[])$VALUES.clone();
            }

            public static IlOpCode valueOf(String name)
            {
                return (IlOpCode)Enum.valueOf(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$IlOpCode, name);
            }

            public final int getNumber()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                else
                    return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static IlOpCode valueOf(int value)
            {
                return forNumber(value);
            }

            public static IlOpCode forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return NONE_OP;

                case 1: // '\001'
                    return NOP;

                case 4: // '\004'
                    return CALL;

                case 5: // '\005'
                    return LEAVE;

                case 6: // '\006'
                    return LDSTR;

                case 7: // '\007'
                    return STOBJ;

                case 8: // '\b'
                    return LDFLDA;

                case 9: // '\t'
                    return LDC_I4;

                case 10: // '\n'
                    return LDLOC;

                case 11: // '\013'
                    return LDOBJ;

                case 12: // '\f'
                    return STLOC;

                case 13: // '\r'
                    return NEWOBJ;

                case 14: // '\016'
                    return CALLVIRT;

                case 15: // '\017'
                    return BINARY_NUMERIC_INSTRUCTION;

                case 16: // '\020'
                    return BRANCH;

                case 17: // '\021'
                    return COMP;

                case 18: // '\022'
                    return IF_INSTRUCTION;

                case 19: // '\023'
                    return LDSFLDA;

                case 20: // '\024'
                    return LDNULL;

                case 21: // '\025'
                    return LDLEN;

                case 22: // '\026'
                    return CONV;

                case 23: // '\027'
                    return NEWARR;

                case 24: // '\030'
                    return LDELEMA;

                case 25: // '\031'
                    return CASTCLASS;

                case 26: // '\032'
                    return ISINST;

                case 27: // '\033'
                    return BOX;

                case 28: // '\034'
                    return UNBOXANY;

                case 29: // '\035'
                    return UNBOX;

                case 30: // '\036'
                    return TRY_CATCH;

                case 31: // '\037'
                    return LDLOCA;

                case 32: // ' '
                    return DEFAULT_VALUE;

                case 33: // '!'
                    return NOT;

                case 34: // '"'
                    return TRY_FINALLY;

                case 35: // '#'
                    return TRY_FAULT;

                case 36: // '$'
                    return BLOCK_CONTAINER;

                case 37: // '%'
                    return BLOCK;

                case 38: // '&'
                    return TRY_CATCH_HANDLER;

                case 39: // '\''
                    return RETHROW;

                case 40: // '('
                    return THROW;

                case 41: // ')'
                    return DEBUG_BREAK;

                case 42: // '*'
                    return CK_FINITE;

                case 44: // ','
                    return CP_BLK;

                case 45: // '-'
                    return CP_OBJ;

                case 46: // '.'
                    return DUP;

                case 47: // '/'
                    return INIT_BLK;

                case 48: // '0'
                    return INIT_OBJ;

                case 49: // '1'
                    return LDC_I8;

                case 50: // '2'
                    return LDC_R4;

                case 51: // '3'
                    return LDC_R8;

                case 52: // '4'
                    return LD_FLD;

                case 53: // '5'
                    return LD_FTN;

                case 54: // '6'
                    return LD_SFLD;

                case 55: // '7'
                    return LD_TOKEN;

                case 56: // '8'
                    return LD_VIRT_FTN;

                case 57: // '9'
                    return LOC_ALLOC;

                case 58: // ':'
                    return MK_REF_ANY;

                case 59: // ';'
                    return NO;

                case 60: // '<'
                    return READONLY;

                case 61: // '='
                    return REF_ANY_TYPE;

                case 62: // '>'
                    return REF_ANY_VAL;

                case 63: // '?'
                    return SIZE_OF;

                case 64: // '@'
                    return ST_SFLD;

                case 65: // 'A'
                    return SWITCH;

                case 66: // 'B'
                    return TAIL;

                case 67: // 'C'
                    return UNALIGNED;

                case 68: // 'D'
                    return VOLATILE;

                case 69: // 'E'
                    return LD_MEMBER_TOKEN;

                case 70: // 'F'
                    return LD_TYPE_TOKEN;

                case 71: // 'G'
                    return INVALID_BRANCH;

                case 72: // 'H'
                    return CALL_INDIRECT;

                case 2: // '\002'
                case 3: // '\003'
                case 43: // '+'
                default:
                    return null;
                }
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                if(this == UNRECOGNIZED)
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                else
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)IlInstructionMsg.getDescriptor().getEnumTypes().get(0);
            }

            public static IlOpCode valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                if(desc.getIndex() == -1)
                    return UNRECOGNIZED;
                else
                    return VALUES[desc.getIndex()];
            }

            public static final IlOpCode NONE_OP;
            public static final IlOpCode NOP;
            public static final IlOpCode CALL;
            public static final IlOpCode LEAVE;
            public static final IlOpCode LDSTR;
            public static final IlOpCode STOBJ;
            public static final IlOpCode LDFLDA;
            public static final IlOpCode LDC_I4;
            public static final IlOpCode LDLOC;
            public static final IlOpCode LDOBJ;
            public static final IlOpCode STLOC;
            public static final IlOpCode NEWOBJ;
            public static final IlOpCode CALLVIRT;
            public static final IlOpCode BINARY_NUMERIC_INSTRUCTION;
            public static final IlOpCode BRANCH;
            public static final IlOpCode COMP;
            public static final IlOpCode IF_INSTRUCTION;
            public static final IlOpCode LDSFLDA;
            public static final IlOpCode LDNULL;
            public static final IlOpCode LDLEN;
            public static final IlOpCode CONV;
            public static final IlOpCode NEWARR;
            public static final IlOpCode LDELEMA;
            public static final IlOpCode CASTCLASS;
            public static final IlOpCode ISINST;
            public static final IlOpCode BOX;
            public static final IlOpCode UNBOXANY;
            public static final IlOpCode UNBOX;
            public static final IlOpCode TRY_CATCH;
            public static final IlOpCode LDLOCA;
            public static final IlOpCode DEFAULT_VALUE;
            public static final IlOpCode NOT;
            public static final IlOpCode TRY_FINALLY;
            public static final IlOpCode TRY_FAULT;
            public static final IlOpCode BLOCK_CONTAINER;
            public static final IlOpCode BLOCK;
            public static final IlOpCode TRY_CATCH_HANDLER;
            public static final IlOpCode RETHROW;
            public static final IlOpCode THROW;
            public static final IlOpCode DEBUG_BREAK;
            public static final IlOpCode CK_FINITE;
            public static final IlOpCode CP_BLK;
            public static final IlOpCode CP_OBJ;
            public static final IlOpCode DUP;
            public static final IlOpCode INIT_BLK;
            public static final IlOpCode INIT_OBJ;
            public static final IlOpCode LDC_I8;
            public static final IlOpCode LDC_R4;
            public static final IlOpCode LDC_R8;
            public static final IlOpCode LD_FLD;
            public static final IlOpCode LD_FTN;
            public static final IlOpCode LD_SFLD;
            public static final IlOpCode LD_TOKEN;
            public static final IlOpCode LD_VIRT_FTN;
            public static final IlOpCode LOC_ALLOC;
            public static final IlOpCode MK_REF_ANY;
            public static final IlOpCode NO;
            public static final IlOpCode READONLY;
            public static final IlOpCode REF_ANY_TYPE;
            public static final IlOpCode REF_ANY_VAL;
            public static final IlOpCode SIZE_OF;
            public static final IlOpCode ST_SFLD;
            public static final IlOpCode SWITCH;
            public static final IlOpCode TAIL;
            public static final IlOpCode UNALIGNED;
            public static final IlOpCode VOLATILE;
            public static final IlOpCode LD_MEMBER_TOKEN;
            public static final IlOpCode LD_TYPE_TOKEN;
            public static final IlOpCode INVALID_BRANCH;
            public static final IlOpCode CALL_INDIRECT;
            public static final IlOpCode UNRECOGNIZED;
            public static final int NONE_OP_VALUE = 0;
            public static final int NOP_VALUE = 1;
            public static final int CALL_VALUE = 4;
            public static final int LEAVE_VALUE = 5;
            public static final int LDSTR_VALUE = 6;
            public static final int STOBJ_VALUE = 7;
            public static final int LDFLDA_VALUE = 8;
            public static final int LDC_I4_VALUE = 9;
            public static final int LDLOC_VALUE = 10;
            public static final int LDOBJ_VALUE = 11;
            public static final int STLOC_VALUE = 12;
            public static final int NEWOBJ_VALUE = 13;
            public static final int CALLVIRT_VALUE = 14;
            public static final int BINARY_NUMERIC_INSTRUCTION_VALUE = 15;
            public static final int BRANCH_VALUE = 16;
            public static final int COMP_VALUE = 17;
            public static final int IF_INSTRUCTION_VALUE = 18;
            public static final int LDSFLDA_VALUE = 19;
            public static final int LDNULL_VALUE = 20;
            public static final int LDLEN_VALUE = 21;
            public static final int CONV_VALUE = 22;
            public static final int NEWARR_VALUE = 23;
            public static final int LDELEMA_VALUE = 24;
            public static final int CASTCLASS_VALUE = 25;
            public static final int ISINST_VALUE = 26;
            public static final int BOX_VALUE = 27;
            public static final int UNBOXANY_VALUE = 28;
            public static final int UNBOX_VALUE = 29;
            public static final int TRY_CATCH_VALUE = 30;
            public static final int LDLOCA_VALUE = 31;
            public static final int DEFAULT_VALUE_VALUE = 32;
            public static final int NOT_VALUE = 33;
            public static final int TRY_FINALLY_VALUE = 34;
            public static final int TRY_FAULT_VALUE = 35;
            public static final int BLOCK_CONTAINER_VALUE = 36;
            public static final int BLOCK_VALUE = 37;
            public static final int TRY_CATCH_HANDLER_VALUE = 38;
            public static final int RETHROW_VALUE = 39;
            public static final int THROW_VALUE = 40;
            public static final int DEBUG_BREAK_VALUE = 41;
            public static final int CK_FINITE_VALUE = 42;
            public static final int CP_BLK_VALUE = 44;
            public static final int CP_OBJ_VALUE = 45;
            public static final int DUP_VALUE = 46;
            public static final int INIT_BLK_VALUE = 47;
            public static final int INIT_OBJ_VALUE = 48;
            public static final int LDC_I8_VALUE = 49;
            public static final int LDC_R4_VALUE = 50;
            public static final int LDC_R8_VALUE = 51;
            public static final int LD_FLD_VALUE = 52;
            public static final int LD_FTN_VALUE = 53;
            public static final int LD_SFLD_VALUE = 54;
            public static final int LD_TOKEN_VALUE = 55;
            public static final int LD_VIRT_FTN_VALUE = 56;
            public static final int LOC_ALLOC_VALUE = 57;
            public static final int MK_REF_ANY_VALUE = 58;
            public static final int NO_VALUE = 59;
            public static final int READONLY_VALUE = 60;
            public static final int REF_ANY_TYPE_VALUE = 61;
            public static final int REF_ANY_VAL_VALUE = 62;
            public static final int SIZE_OF_VALUE = 63;
            public static final int ST_SFLD_VALUE = 64;
            public static final int SWITCH_VALUE = 65;
            public static final int TAIL_VALUE = 66;
            public static final int UNALIGNED_VALUE = 67;
            public static final int VOLATILE_VALUE = 68;
            public static final int LD_MEMBER_TOKEN_VALUE = 69;
            public static final int LD_TYPE_TOKEN_VALUE = 70;
            public static final int INVALID_BRANCH_VALUE = 71;
            public static final int CALL_INDIRECT_VALUE = 72;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public IlOpCode findValueByNumber(int number)
                {
                    return IlOpCode.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final IlOpCode VALUES[] = values();
            private final int value;
            private static final IlOpCode $VALUES[];

            static 
            {
                NONE_OP = new IlOpCode("NONE_OP", 0, 0);
                NOP = new IlOpCode("NOP", 1, 1);
                CALL = new IlOpCode("CALL", 2, 4);
                LEAVE = new IlOpCode("LEAVE", 3, 5);
                LDSTR = new IlOpCode("LDSTR", 4, 6);
                STOBJ = new IlOpCode("STOBJ", 5, 7);
                LDFLDA = new IlOpCode("LDFLDA", 6, 8);
                LDC_I4 = new IlOpCode("LDC_I4", 7, 9);
                LDLOC = new IlOpCode("LDLOC", 8, 10);
                LDOBJ = new IlOpCode("LDOBJ", 9, 11);
                STLOC = new IlOpCode("STLOC", 10, 12);
                NEWOBJ = new IlOpCode("NEWOBJ", 11, 13);
                CALLVIRT = new IlOpCode("CALLVIRT", 12, 14);
                BINARY_NUMERIC_INSTRUCTION = new IlOpCode("BINARY_NUMERIC_INSTRUCTION", 13, 15);
                BRANCH = new IlOpCode("BRANCH", 14, 16);
                COMP = new IlOpCode("COMP", 15, 17);
                IF_INSTRUCTION = new IlOpCode("IF_INSTRUCTION", 16, 18);
                LDSFLDA = new IlOpCode("LDSFLDA", 17, 19);
                LDNULL = new IlOpCode("LDNULL", 18, 20);
                LDLEN = new IlOpCode("LDLEN", 19, 21);
                CONV = new IlOpCode("CONV", 20, 22);
                NEWARR = new IlOpCode("NEWARR", 21, 23);
                LDELEMA = new IlOpCode("LDELEMA", 22, 24);
                CASTCLASS = new IlOpCode("CASTCLASS", 23, 25);
                ISINST = new IlOpCode("ISINST", 24, 26);
                BOX = new IlOpCode("BOX", 25, 27);
                UNBOXANY = new IlOpCode("UNBOXANY", 26, 28);
                UNBOX = new IlOpCode("UNBOX", 27, 29);
                TRY_CATCH = new IlOpCode("TRY_CATCH", 28, 30);
                LDLOCA = new IlOpCode("LDLOCA", 29, 31);
                DEFAULT_VALUE = new IlOpCode("DEFAULT_VALUE", 30, 32);
                NOT = new IlOpCode("NOT", 31, 33);
                TRY_FINALLY = new IlOpCode("TRY_FINALLY", 32, 34);
                TRY_FAULT = new IlOpCode("TRY_FAULT", 33, 35);
                BLOCK_CONTAINER = new IlOpCode("BLOCK_CONTAINER", 34, 36);
                BLOCK = new IlOpCode("BLOCK", 35, 37);
                TRY_CATCH_HANDLER = new IlOpCode("TRY_CATCH_HANDLER", 36, 38);
                RETHROW = new IlOpCode("RETHROW", 37, 39);
                THROW = new IlOpCode("THROW", 38, 40);
                DEBUG_BREAK = new IlOpCode("DEBUG_BREAK", 39, 41);
                CK_FINITE = new IlOpCode("CK_FINITE", 40, 42);
                CP_BLK = new IlOpCode("CP_BLK", 41, 44);
                CP_OBJ = new IlOpCode("CP_OBJ", 42, 45);
                DUP = new IlOpCode("DUP", 43, 46);
                INIT_BLK = new IlOpCode("INIT_BLK", 44, 47);
                INIT_OBJ = new IlOpCode("INIT_OBJ", 45, 48);
                LDC_I8 = new IlOpCode("LDC_I8", 46, 49);
                LDC_R4 = new IlOpCode("LDC_R4", 47, 50);
                LDC_R8 = new IlOpCode("LDC_R8", 48, 51);
                LD_FLD = new IlOpCode("LD_FLD", 49, 52);
                LD_FTN = new IlOpCode("LD_FTN", 50, 53);
                LD_SFLD = new IlOpCode("LD_SFLD", 51, 54);
                LD_TOKEN = new IlOpCode("LD_TOKEN", 52, 55);
                LD_VIRT_FTN = new IlOpCode("LD_VIRT_FTN", 53, 56);
                LOC_ALLOC = new IlOpCode("LOC_ALLOC", 54, 57);
                MK_REF_ANY = new IlOpCode("MK_REF_ANY", 55, 58);
                NO = new IlOpCode("NO", 56, 59);
                READONLY = new IlOpCode("READONLY", 57, 60);
                REF_ANY_TYPE = new IlOpCode("REF_ANY_TYPE", 58, 61);
                REF_ANY_VAL = new IlOpCode("REF_ANY_VAL", 59, 62);
                SIZE_OF = new IlOpCode("SIZE_OF", 60, 63);
                ST_SFLD = new IlOpCode("ST_SFLD", 61, 64);
                SWITCH = new IlOpCode("SWITCH", 62, 65);
                TAIL = new IlOpCode("TAIL", 63, 66);
                UNALIGNED = new IlOpCode("UNALIGNED", 64, 67);
                VOLATILE = new IlOpCode("VOLATILE", 65, 68);
                LD_MEMBER_TOKEN = new IlOpCode("LD_MEMBER_TOKEN", 66, 69);
                LD_TYPE_TOKEN = new IlOpCode("LD_TYPE_TOKEN", 67, 70);
                INVALID_BRANCH = new IlOpCode("INVALID_BRANCH", 68, 71);
                CALL_INDIRECT = new IlOpCode("CALL_INDIRECT", 69, 72);
                UNRECOGNIZED = new IlOpCode("UNRECOGNIZED", 70, -1);
                $VALUES = (new IlOpCode[] {
                    NONE_OP, NOP, CALL, LEAVE, LDSTR, STOBJ, LDFLDA, LDC_I4, LDLOC, LDOBJ, 
                    STLOC, NEWOBJ, CALLVIRT, BINARY_NUMERIC_INSTRUCTION, BRANCH, COMP, IF_INSTRUCTION, LDSFLDA, LDNULL, LDLEN, 
                    CONV, NEWARR, LDELEMA, CASTCLASS, ISINST, BOX, UNBOXANY, UNBOX, TRY_CATCH, LDLOCA, 
                    DEFAULT_VALUE, NOT, TRY_FINALLY, TRY_FAULT, BLOCK_CONTAINER, BLOCK, TRY_CATCH_HANDLER, RETHROW, THROW, DEBUG_BREAK, 
                    CK_FINITE, CP_BLK, CP_OBJ, DUP, INIT_BLK, INIT_OBJ, LDC_I8, LDC_R4, LDC_R8, LD_FLD, 
                    LD_FTN, LD_SFLD, LD_TOKEN, LD_VIRT_FTN, LOC_ALLOC, MK_REF_ANY, NO, READONLY, REF_ANY_TYPE, REF_ANY_VAL, 
                    SIZE_OF, ST_SFLD, SWITCH, TAIL, UNALIGNED, VOLATILE, LD_MEMBER_TOKEN, LD_TYPE_TOKEN, INVALID_BRANCH, CALL_INDIRECT, 
                    UNRECOGNIZED
                });
            }

            private IlOpCode(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlInstructionMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlInstructionMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlInstructionMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg, soot/dotnet/proto/ProtoIlInstructions$IlInstructionMsg$Builder);
        }

        public int getOpCodeValue()
        {
            return opCode_;
        }

        public IlOpCode getOpCode()
        {
            IlOpCode result = IlOpCode.valueOf(opCode_);
            return result != null ? result : IlOpCode.UNRECOGNIZED;
        }

        public boolean hasMethod()
        {
            return method_ != null;
        }

        public ProtoAssemblyAllTypes.MethodDefinition getMethod()
        {
            return method_ != null ? method_ : ProtoAssemblyAllTypes.MethodDefinition.getDefaultInstance();
        }

        public ProtoAssemblyAllTypes.MethodDefinitionOrBuilder getMethodOrBuilder()
        {
            return getMethod();
        }

        public List getArgumentsList()
        {
            return arguments_;
        }

        public List getArgumentsOrBuilderList()
        {
            return arguments_;
        }

        public int getArgumentsCount()
        {
            return arguments_.size();
        }

        public IlInstructionMsg getArguments(int index)
        {
            return (IlInstructionMsg)arguments_.get(index);
        }

        public IlInstructionMsgOrBuilder getArgumentsOrBuilder(int index)
        {
            return (IlInstructionMsgOrBuilder)arguments_.get(index);
        }

        public boolean hasValueInstruction()
        {
            return valueInstruction_ != null;
        }

        public IlInstructionMsg getValueInstruction()
        {
            return valueInstruction_ != null ? valueInstruction_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getValueInstructionOrBuilder()
        {
            return getValueInstruction();
        }

        public String getValueConstantString()
        {
            Object ref = valueConstantString_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                valueConstantString_ = s;
                return s;
            }
        }

        public ByteString getValueConstantStringBytes()
        {
            Object ref = valueConstantString_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                valueConstantString_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public int getValueConstantInt32()
        {
            return valueConstantInt32_;
        }

        public long getValueConstantInt64()
        {
            return valueConstantInt64_;
        }

        public float getValueConstantFloat()
        {
            return valueConstantFloat_;
        }

        public double getValueConstantDouble()
        {
            return valueConstantDouble_;
        }

        public boolean hasTarget()
        {
            return target_ != null;
        }

        public IlInstructionMsg getTarget()
        {
            return target_ != null ? target_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getTargetOrBuilder()
        {
            return getTarget();
        }

        public boolean hasType()
        {
            return type_ != null;
        }

        public ProtoAssemblyAllTypes.TypeDefinition getType()
        {
            return type_ != null ? type_ : ProtoAssemblyAllTypes.TypeDefinition.getDefaultInstance();
        }

        public ProtoAssemblyAllTypes.TypeDefinitionOrBuilder getTypeOrBuilder()
        {
            return getType();
        }

        public boolean hasField()
        {
            return field_ != null;
        }

        public ProtoAssemblyAllTypes.FieldDefinition getField()
        {
            return field_ != null ? field_ : ProtoAssemblyAllTypes.FieldDefinition.getDefaultInstance();
        }

        public ProtoAssemblyAllTypes.FieldDefinitionOrBuilder getFieldOrBuilder()
        {
            return getField();
        }

        public boolean hasVariable()
        {
            return variable_ != null;
        }

        public IlVariableMsg getVariable()
        {
            return variable_ != null ? variable_ : IlVariableMsg.getDefaultInstance();
        }

        public IlVariableMsgOrBuilder getVariableOrBuilder()
        {
            return getVariable();
        }

        public int getOperatorValue()
        {
            return operator_;
        }

        public IlBinaryNumericOperator getOperator()
        {
            IlBinaryNumericOperator result = IlBinaryNumericOperator.valueOf(operator_);
            return result != null ? result : IlBinaryNumericOperator.UNRECOGNIZED;
        }

        public int getSignValue()
        {
            return sign_;
        }

        public IlSign getSign()
        {
            IlSign result = IlSign.valueOf(sign_);
            return result != null ? result : IlSign.UNRECOGNIZED;
        }

        public boolean hasLeft()
        {
            return left_ != null;
        }

        public IlInstructionMsg getLeft()
        {
            return left_ != null ? left_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getLeftOrBuilder()
        {
            return getLeft();
        }

        public boolean hasRight()
        {
            return right_ != null;
        }

        public IlInstructionMsg getRight()
        {
            return right_ != null ? right_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getRightOrBuilder()
        {
            return getRight();
        }

        public String getTargetLabel()
        {
            Object ref = targetLabel_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                targetLabel_ = s;
                return s;
            }
        }

        public ByteString getTargetLabelBytes()
        {
            Object ref = targetLabel_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                targetLabel_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public int getComparisonKindValue()
        {
            return comparisonKind_;
        }

        public IlComparisonKind getComparisonKind()
        {
            IlComparisonKind result = IlComparisonKind.valueOf(comparisonKind_);
            return result != null ? result : IlComparisonKind.UNRECOGNIZED;
        }

        public boolean hasCondition()
        {
            return condition_ != null;
        }

        public IlInstructionMsg getCondition()
        {
            return condition_ != null ? condition_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getConditionOrBuilder()
        {
            return getCondition();
        }

        public boolean hasTrueInst()
        {
            return trueInst_ != null;
        }

        public IlInstructionMsg getTrueInst()
        {
            return trueInst_ != null ? trueInst_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getTrueInstOrBuilder()
        {
            return getTrueInst();
        }

        public boolean hasFalseInst()
        {
            return falseInst_ != null;
        }

        public IlInstructionMsg getFalseInst()
        {
            return falseInst_ != null ? falseInst_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getFalseInstOrBuilder()
        {
            return getFalseInst();
        }

        public boolean hasArray()
        {
            return array_ != null;
        }

        public IlInstructionMsg getArray()
        {
            return array_ != null ? array_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getArrayOrBuilder()
        {
            return getArray();
        }

        public int getConversionKindValue()
        {
            return conversionKind_;
        }

        public IlConversionKind getConversionKind()
        {
            IlConversionKind result = IlConversionKind.valueOf(conversionKind_);
            return result != null ? result : IlConversionKind.UNRECOGNIZED;
        }

        public int getInputTypeValue()
        {
            return inputType_;
        }

        public IlStackType getInputType()
        {
            IlStackType result = IlStackType.valueOf(inputType_);
            return result != null ? result : IlStackType.UNRECOGNIZED;
        }

        public int getTargetTypeValue()
        {
            return targetType_;
        }

        public IlPrimitiveType getTargetType()
        {
            IlPrimitiveType result = IlPrimitiveType.valueOf(targetType_);
            return result != null ? result : IlPrimitiveType.UNRECOGNIZED;
        }

        public boolean hasArgument()
        {
            return argument_ != null;
        }

        public IlInstructionMsg getArgument()
        {
            return argument_ != null ? argument_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getArgumentOrBuilder()
        {
            return getArgument();
        }

        public int getResultTypeValue()
        {
            return resultType_;
        }

        public IlStackType getResultType()
        {
            IlStackType result = IlStackType.valueOf(resultType_);
            return result != null ? result : IlStackType.UNRECOGNIZED;
        }

        public List getIndicesList()
        {
            return indices_;
        }

        public List getIndicesOrBuilderList()
        {
            return indices_;
        }

        public int getIndicesCount()
        {
            return indices_.size();
        }

        public IlInstructionMsg getIndices(int index)
        {
            return (IlInstructionMsg)indices_.get(index);
        }

        public IlInstructionMsgOrBuilder getIndicesOrBuilder(int index)
        {
            return (IlInstructionMsgOrBuilder)indices_.get(index);
        }

        public boolean hasTryBlock()
        {
            return tryBlock_ != null;
        }

        public IlBlockContainerMsg getTryBlock()
        {
            return tryBlock_ != null ? tryBlock_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getTryBlockOrBuilder()
        {
            return getTryBlock();
        }

        public List getHandlersList()
        {
            return handlers_;
        }

        public List getHandlersOrBuilderList()
        {
            return handlers_;
        }

        public int getHandlersCount()
        {
            return handlers_.size();
        }

        public IlTryCatchHandlerMsg getHandlers(int index)
        {
            return (IlTryCatchHandlerMsg)handlers_.get(index);
        }

        public IlTryCatchHandlerMsgOrBuilder getHandlersOrBuilder(int index)
        {
            return (IlTryCatchHandlerMsgOrBuilder)handlers_.get(index);
        }

        public boolean hasFinallyBlock()
        {
            return finallyBlock_ != null;
        }

        public IlBlockContainerMsg getFinallyBlock()
        {
            return finallyBlock_ != null ? finallyBlock_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getFinallyBlockOrBuilder()
        {
            return getFinallyBlock();
        }

        public boolean hasFaultBlock()
        {
            return faultBlock_ != null;
        }

        public IlBlockContainerMsg getFaultBlock()
        {
            return faultBlock_ != null ? faultBlock_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getFaultBlockOrBuilder()
        {
            return getFaultBlock();
        }

        public boolean hasBody()
        {
            return body_ != null;
        }

        public IlBlockContainerMsg getBody()
        {
            return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getBodyOrBuilder()
        {
            return getBody();
        }

        public boolean hasKeyInstr()
        {
            return keyInstr_ != null;
        }

        public IlInstructionMsg getKeyInstr()
        {
            return keyInstr_ != null ? keyInstr_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getKeyInstrOrBuilder()
        {
            return getKeyInstr();
        }

        public boolean hasDefaultInst()
        {
            return defaultInst_ != null;
        }

        public IlInstructionMsg getDefaultInst()
        {
            return defaultInst_ != null ? defaultInst_ : getDefaultInstance();
        }

        public IlInstructionMsgOrBuilder getDefaultInstOrBuilder()
        {
            return getDefaultInst();
        }

        public List getSwitchSectionsList()
        {
            return switchSections_;
        }

        public List getSwitchSectionsOrBuilderList()
        {
            return switchSections_;
        }

        public int getSwitchSectionsCount()
        {
            return switchSections_.size();
        }

        public IlSwitchSectionMsg getSwitchSections(int index)
        {
            return (IlSwitchSectionMsg)switchSections_.get(index);
        }

        public IlSwitchSectionMsgOrBuilder getSwitchSectionsOrBuilder(int index)
        {
            return (IlSwitchSectionMsgOrBuilder)switchSections_.get(index);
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
            if(opCode_ != IlOpCode.NONE_OP.getNumber())
                output.writeEnum(1, opCode_);
            if(method_ != null)
                output.writeMessage(4, getMethod());
            for(int i = 0; i < arguments_.size(); i++)
                output.writeMessage(5, (MessageLite)arguments_.get(i));

            if(valueInstruction_ != null)
                output.writeMessage(6, getValueInstruction());
            if(!getValueConstantStringBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 7, valueConstantString_);
            if(target_ != null)
                output.writeMessage(8, getTarget());
            if(type_ != null)
                output.writeMessage(9, getType());
            if(field_ != null)
                output.writeMessage(10, getField());
            if(variable_ != null)
                output.writeMessage(11, getVariable());
            if(operator_ != IlBinaryNumericOperator.NONE_BINARY.getNumber())
                output.writeEnum(12, operator_);
            if(left_ != null)
                output.writeMessage(14, getLeft());
            if(right_ != null)
                output.writeMessage(15, getRight());
            if(valueConstantInt32_ != 0)
                output.writeInt32(16, valueConstantInt32_);
            if(!getTargetLabelBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 18, targetLabel_);
            if(sign_ != IlSign.NONE_SIGN.getNumber())
                output.writeEnum(20, sign_);
            if(comparisonKind_ != IlComparisonKind.NONE_KIND.getNumber())
                output.writeEnum(21, comparisonKind_);
            if(condition_ != null)
                output.writeMessage(22, getCondition());
            if(trueInst_ != null)
                output.writeMessage(23, getTrueInst());
            if(falseInst_ != null)
                output.writeMessage(24, getFalseInst());
            if(conversionKind_ != IlConversionKind.NONE_CONVERSION.getNumber())
                output.writeEnum(25, conversionKind_);
            if(inputType_ != IlStackType.NONE_STACK_TYPE.getNumber())
                output.writeEnum(26, inputType_);
            if(resultType_ != IlStackType.NONE_STACK_TYPE.getNumber())
                output.writeEnum(27, resultType_);
            if(targetType_ != IlPrimitiveType.NONE_PRIMITIVE_TYPE.getNumber())
                output.writeEnum(28, targetType_);
            if(argument_ != null)
                output.writeMessage(29, getArgument());
            if(array_ != null)
                output.writeMessage(30, getArray());
            for(int i = 0; i < indices_.size(); i++)
                output.writeMessage(31, (MessageLite)indices_.get(i));

            if(tryBlock_ != null)
                output.writeMessage(32, getTryBlock());
            for(int i = 0; i < handlers_.size(); i++)
                output.writeMessage(33, (MessageLite)handlers_.get(i));

            if(finallyBlock_ != null)
                output.writeMessage(34, getFinallyBlock());
            if(faultBlock_ != null)
                output.writeMessage(35, getFaultBlock());
            if(body_ != null)
                output.writeMessage(37, getBody());
            if(valueConstantInt64_ != 0L)
                output.writeInt64(38, valueConstantInt64_);
            if(valueConstantFloat_ != 0.0F)
                output.writeFloat(39, valueConstantFloat_);
            if(valueConstantDouble_ != 0.0D)
                output.writeDouble(40, valueConstantDouble_);
            if(keyInstr_ != null)
                output.writeMessage(41, getKeyInstr());
            if(defaultInst_ != null)
                output.writeMessage(42, getDefaultInst());
            for(int i = 0; i < switchSections_.size(); i++)
                output.writeMessage(43, (MessageLite)switchSections_.get(i));

            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(opCode_ != IlOpCode.NONE_OP.getNumber())
                size += CodedOutputStream.computeEnumSize(1, opCode_);
            if(method_ != null)
                size += CodedOutputStream.computeMessageSize(4, getMethod());
            for(int i = 0; i < arguments_.size(); i++)
                size += CodedOutputStream.computeMessageSize(5, (MessageLite)arguments_.get(i));

            if(valueInstruction_ != null)
                size += CodedOutputStream.computeMessageSize(6, getValueInstruction());
            if(!getValueConstantStringBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(7, valueConstantString_);
            if(target_ != null)
                size += CodedOutputStream.computeMessageSize(8, getTarget());
            if(type_ != null)
                size += CodedOutputStream.computeMessageSize(9, getType());
            if(field_ != null)
                size += CodedOutputStream.computeMessageSize(10, getField());
            if(variable_ != null)
                size += CodedOutputStream.computeMessageSize(11, getVariable());
            if(operator_ != IlBinaryNumericOperator.NONE_BINARY.getNumber())
                size += CodedOutputStream.computeEnumSize(12, operator_);
            if(left_ != null)
                size += CodedOutputStream.computeMessageSize(14, getLeft());
            if(right_ != null)
                size += CodedOutputStream.computeMessageSize(15, getRight());
            if(valueConstantInt32_ != 0)
                size += CodedOutputStream.computeInt32Size(16, valueConstantInt32_);
            if(!getTargetLabelBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(18, targetLabel_);
            if(sign_ != IlSign.NONE_SIGN.getNumber())
                size += CodedOutputStream.computeEnumSize(20, sign_);
            if(comparisonKind_ != IlComparisonKind.NONE_KIND.getNumber())
                size += CodedOutputStream.computeEnumSize(21, comparisonKind_);
            if(condition_ != null)
                size += CodedOutputStream.computeMessageSize(22, getCondition());
            if(trueInst_ != null)
                size += CodedOutputStream.computeMessageSize(23, getTrueInst());
            if(falseInst_ != null)
                size += CodedOutputStream.computeMessageSize(24, getFalseInst());
            if(conversionKind_ != IlConversionKind.NONE_CONVERSION.getNumber())
                size += CodedOutputStream.computeEnumSize(25, conversionKind_);
            if(inputType_ != IlStackType.NONE_STACK_TYPE.getNumber())
                size += CodedOutputStream.computeEnumSize(26, inputType_);
            if(resultType_ != IlStackType.NONE_STACK_TYPE.getNumber())
                size += CodedOutputStream.computeEnumSize(27, resultType_);
            if(targetType_ != IlPrimitiveType.NONE_PRIMITIVE_TYPE.getNumber())
                size += CodedOutputStream.computeEnumSize(28, targetType_);
            if(argument_ != null)
                size += CodedOutputStream.computeMessageSize(29, getArgument());
            if(array_ != null)
                size += CodedOutputStream.computeMessageSize(30, getArray());
            for(int i = 0; i < indices_.size(); i++)
                size += CodedOutputStream.computeMessageSize(31, (MessageLite)indices_.get(i));

            if(tryBlock_ != null)
                size += CodedOutputStream.computeMessageSize(32, getTryBlock());
            for(int i = 0; i < handlers_.size(); i++)
                size += CodedOutputStream.computeMessageSize(33, (MessageLite)handlers_.get(i));

            if(finallyBlock_ != null)
                size += CodedOutputStream.computeMessageSize(34, getFinallyBlock());
            if(faultBlock_ != null)
                size += CodedOutputStream.computeMessageSize(35, getFaultBlock());
            if(body_ != null)
                size += CodedOutputStream.computeMessageSize(37, getBody());
            if(valueConstantInt64_ != 0L)
                size += CodedOutputStream.computeInt64Size(38, valueConstantInt64_);
            if(valueConstantFloat_ != 0.0F)
                size += CodedOutputStream.computeFloatSize(39, valueConstantFloat_);
            if(valueConstantDouble_ != 0.0D)
                size += CodedOutputStream.computeDoubleSize(40, valueConstantDouble_);
            if(keyInstr_ != null)
                size += CodedOutputStream.computeMessageSize(41, getKeyInstr());
            if(defaultInst_ != null)
                size += CodedOutputStream.computeMessageSize(42, getDefaultInst());
            for(int i = 0; i < switchSections_.size(); i++)
                size += CodedOutputStream.computeMessageSize(43, (MessageLite)switchSections_.get(i));

            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlInstructionMsg))
                return super.equals(obj);
            IlInstructionMsg other = (IlInstructionMsg)obj;
            if(opCode_ != other.opCode_ || hasMethod() != other.hasMethod())
                return false;
            if(hasMethod() && !getMethod().equals(other.getMethod()))
                return false;
            if(!getArgumentsList().equals(other.getArgumentsList()) || hasValueInstruction() != other.hasValueInstruction())
                return false;
            if(hasValueInstruction() && !getValueInstruction().equals(other.getValueInstruction()))
                return false;
            if(!getValueConstantString().equals(other.getValueConstantString()) || getValueConstantInt32() != other.getValueConstantInt32() || getValueConstantInt64() != other.getValueConstantInt64() || Float.floatToIntBits(getValueConstantFloat()) != Float.floatToIntBits(other.getValueConstantFloat()))
                return false;
            if(Double.doubleToLongBits(getValueConstantDouble()) != Double.doubleToLongBits(other.getValueConstantDouble()))
                return false;
            if(hasTarget() != other.hasTarget())
                return false;
            if(hasTarget() && !getTarget().equals(other.getTarget()))
                return false;
            if(hasType() != other.hasType())
                return false;
            if(hasType() && !getType().equals(other.getType()))
                return false;
            if(hasField() != other.hasField())
                return false;
            if(hasField() && !getField().equals(other.getField()))
                return false;
            if(hasVariable() != other.hasVariable())
                return false;
            if(hasVariable() && !getVariable().equals(other.getVariable()))
                return false;
            if(operator_ != other.operator_)
                return false;
            if(sign_ != other.sign_)
                return false;
            if(hasLeft() != other.hasLeft())
                return false;
            if(hasLeft() && !getLeft().equals(other.getLeft()))
                return false;
            if(hasRight() != other.hasRight())
                return false;
            if(hasRight() && !getRight().equals(other.getRight()))
                return false;
            if(!getTargetLabel().equals(other.getTargetLabel()))
                return false;
            if(comparisonKind_ != other.comparisonKind_)
                return false;
            if(hasCondition() != other.hasCondition())
                return false;
            if(hasCondition() && !getCondition().equals(other.getCondition()))
                return false;
            if(hasTrueInst() != other.hasTrueInst())
                return false;
            if(hasTrueInst() && !getTrueInst().equals(other.getTrueInst()))
                return false;
            if(hasFalseInst() != other.hasFalseInst())
                return false;
            if(hasFalseInst() && !getFalseInst().equals(other.getFalseInst()))
                return false;
            if(hasArray() != other.hasArray())
                return false;
            if(hasArray() && !getArray().equals(other.getArray()))
                return false;
            if(conversionKind_ != other.conversionKind_)
                return false;
            if(inputType_ != other.inputType_)
                return false;
            if(targetType_ != other.targetType_)
                return false;
            if(hasArgument() != other.hasArgument())
                return false;
            if(hasArgument() && !getArgument().equals(other.getArgument()))
                return false;
            if(resultType_ != other.resultType_)
                return false;
            if(!getIndicesList().equals(other.getIndicesList()))
                return false;
            if(hasTryBlock() != other.hasTryBlock())
                return false;
            if(hasTryBlock() && !getTryBlock().equals(other.getTryBlock()))
                return false;
            if(!getHandlersList().equals(other.getHandlersList()))
                return false;
            if(hasFinallyBlock() != other.hasFinallyBlock())
                return false;
            if(hasFinallyBlock() && !getFinallyBlock().equals(other.getFinallyBlock()))
                return false;
            if(hasFaultBlock() != other.hasFaultBlock())
                return false;
            if(hasFaultBlock() && !getFaultBlock().equals(other.getFaultBlock()))
                return false;
            if(hasBody() != other.hasBody())
                return false;
            if(hasBody() && !getBody().equals(other.getBody()))
                return false;
            if(hasKeyInstr() != other.hasKeyInstr())
                return false;
            if(hasKeyInstr() && !getKeyInstr().equals(other.getKeyInstr()))
                return false;
            if(hasDefaultInst() != other.hasDefaultInst())
                return false;
            if(hasDefaultInst() && !getDefaultInst().equals(other.getDefaultInst()))
                return false;
            if(!getSwitchSectionsList().equals(other.getSwitchSectionsList()))
                return false;
            return unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + opCode_;
            if(hasMethod())
            {
                hash = 37 * hash + 4;
                hash = 53 * hash + getMethod().hashCode();
            }
            if(getArgumentsCount() > 0)
            {
                hash = 37 * hash + 5;
                hash = 53 * hash + getArgumentsList().hashCode();
            }
            if(hasValueInstruction())
            {
                hash = 37 * hash + 6;
                hash = 53 * hash + getValueInstruction().hashCode();
            }
            hash = 37 * hash + 7;
            hash = 53 * hash + getValueConstantString().hashCode();
            hash = 37 * hash + 16;
            hash = 53 * hash + getValueConstantInt32();
            hash = 37 * hash + 38;
            hash = 53 * hash + Internal.hashLong(getValueConstantInt64());
            hash = 37 * hash + 39;
            hash = 53 * hash + Float.floatToIntBits(getValueConstantFloat());
            hash = 37 * hash + 40;
            hash = 53 * hash + Internal.hashLong(Double.doubleToLongBits(getValueConstantDouble()));
            if(hasTarget())
            {
                hash = 37 * hash + 8;
                hash = 53 * hash + getTarget().hashCode();
            }
            if(hasType())
            {
                hash = 37 * hash + 9;
                hash = 53 * hash + getType().hashCode();
            }
            if(hasField())
            {
                hash = 37 * hash + 10;
                hash = 53 * hash + getField().hashCode();
            }
            if(hasVariable())
            {
                hash = 37 * hash + 11;
                hash = 53 * hash + getVariable().hashCode();
            }
            hash = 37 * hash + 12;
            hash = 53 * hash + operator_;
            hash = 37 * hash + 20;
            hash = 53 * hash + sign_;
            if(hasLeft())
            {
                hash = 37 * hash + 14;
                hash = 53 * hash + getLeft().hashCode();
            }
            if(hasRight())
            {
                hash = 37 * hash + 15;
                hash = 53 * hash + getRight().hashCode();
            }
            hash = 37 * hash + 18;
            hash = 53 * hash + getTargetLabel().hashCode();
            hash = 37 * hash + 21;
            hash = 53 * hash + comparisonKind_;
            if(hasCondition())
            {
                hash = 37 * hash + 22;
                hash = 53 * hash + getCondition().hashCode();
            }
            if(hasTrueInst())
            {
                hash = 37 * hash + 23;
                hash = 53 * hash + getTrueInst().hashCode();
            }
            if(hasFalseInst())
            {
                hash = 37 * hash + 24;
                hash = 53 * hash + getFalseInst().hashCode();
            }
            if(hasArray())
            {
                hash = 37 * hash + 30;
                hash = 53 * hash + getArray().hashCode();
            }
            hash = 37 * hash + 25;
            hash = 53 * hash + conversionKind_;
            hash = 37 * hash + 26;
            hash = 53 * hash + inputType_;
            hash = 37 * hash + 28;
            hash = 53 * hash + targetType_;
            if(hasArgument())
            {
                hash = 37 * hash + 29;
                hash = 53 * hash + getArgument().hashCode();
            }
            hash = 37 * hash + 27;
            hash = 53 * hash + resultType_;
            if(getIndicesCount() > 0)
            {
                hash = 37 * hash + 31;
                hash = 53 * hash + getIndicesList().hashCode();
            }
            if(hasTryBlock())
            {
                hash = 37 * hash + 32;
                hash = 53 * hash + getTryBlock().hashCode();
            }
            if(getHandlersCount() > 0)
            {
                hash = 37 * hash + 33;
                hash = 53 * hash + getHandlersList().hashCode();
            }
            if(hasFinallyBlock())
            {
                hash = 37 * hash + 34;
                hash = 53 * hash + getFinallyBlock().hashCode();
            }
            if(hasFaultBlock())
            {
                hash = 37 * hash + 35;
                hash = 53 * hash + getFaultBlock().hashCode();
            }
            if(hasBody())
            {
                hash = 37 * hash + 37;
                hash = 53 * hash + getBody().hashCode();
            }
            if(hasKeyInstr())
            {
                hash = 37 * hash + 41;
                hash = 53 * hash + getKeyInstr().hashCode();
            }
            if(hasDefaultInst())
            {
                hash = 37 * hash + 42;
                hash = 53 * hash + getDefaultInst().hashCode();
            }
            if(getSwitchSectionsCount() > 0)
            {
                hash = 37 * hash + 43;
                hash = 53 * hash + getSwitchSectionsList().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlInstructionMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlInstructionMsg)PARSER.parseFrom(data);
        }

        public static IlInstructionMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlInstructionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlInstructionMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlInstructionMsg)PARSER.parseFrom(data);
        }

        public static IlInstructionMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlInstructionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlInstructionMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlInstructionMsg)PARSER.parseFrom(data);
        }

        public static IlInstructionMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlInstructionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlInstructionMsg parseFrom(InputStream input)
            throws IOException
        {
            return (IlInstructionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlInstructionMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlInstructionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlInstructionMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlInstructionMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlInstructionMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlInstructionMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlInstructionMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlInstructionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlInstructionMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlInstructionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlInstructionMsg prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlInstructionMsg getDefaultInstance()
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

        public IlInstructionMsg getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int OP_CODE_FIELD_NUMBER = 1;
        private int opCode_;
        public static final int METHOD_FIELD_NUMBER = 4;
        private ProtoAssemblyAllTypes.MethodDefinition method_;
        public static final int ARGUMENTS_FIELD_NUMBER = 5;
        private List arguments_;
        public static final int VALUE_INSTRUCTION_FIELD_NUMBER = 6;
        private IlInstructionMsg valueInstruction_;
        public static final int VALUE_CONSTANT_STRING_FIELD_NUMBER = 7;
        private volatile Object valueConstantString_;
        public static final int VALUE_CONSTANT_INT32_FIELD_NUMBER = 16;
        private int valueConstantInt32_;
        public static final int VALUE_CONSTANT_INT64_FIELD_NUMBER = 38;
        private long valueConstantInt64_;
        public static final int VALUE_CONSTANT_FLOAT_FIELD_NUMBER = 39;
        private float valueConstantFloat_;
        public static final int VALUE_CONSTANT_DOUBLE_FIELD_NUMBER = 40;
        private double valueConstantDouble_;
        public static final int TARGET_FIELD_NUMBER = 8;
        private IlInstructionMsg target_;
        public static final int TYPE_FIELD_NUMBER = 9;
        private ProtoAssemblyAllTypes.TypeDefinition type_;
        public static final int FIELD_FIELD_NUMBER = 10;
        private ProtoAssemblyAllTypes.FieldDefinition field_;
        public static final int VARIABLE_FIELD_NUMBER = 11;
        private IlVariableMsg variable_;
        public static final int OPERATOR_FIELD_NUMBER = 12;
        private int operator_;
        public static final int SIGN_FIELD_NUMBER = 20;
        private int sign_;
        public static final int LEFT_FIELD_NUMBER = 14;
        private IlInstructionMsg left_;
        public static final int RIGHT_FIELD_NUMBER = 15;
        private IlInstructionMsg right_;
        public static final int TARGET_LABEL_FIELD_NUMBER = 18;
        private volatile Object targetLabel_;
        public static final int COMPARISON_KIND_FIELD_NUMBER = 21;
        private int comparisonKind_;
        public static final int CONDITION_FIELD_NUMBER = 22;
        private IlInstructionMsg condition_;
        public static final int TRUE_INST_FIELD_NUMBER = 23;
        private IlInstructionMsg trueInst_;
        public static final int FALSE_INST_FIELD_NUMBER = 24;
        private IlInstructionMsg falseInst_;
        public static final int ARRAY_FIELD_NUMBER = 30;
        private IlInstructionMsg array_;
        public static final int CONVERSION_KIND_FIELD_NUMBER = 25;
        private int conversionKind_;
        public static final int INPUT_TYPE_FIELD_NUMBER = 26;
        private int inputType_;
        public static final int TARGET_TYPE_FIELD_NUMBER = 28;
        private int targetType_;
        public static final int ARGUMENT_FIELD_NUMBER = 29;
        private IlInstructionMsg argument_;
        public static final int RESULT_TYPE_FIELD_NUMBER = 27;
        private int resultType_;
        public static final int INDICES_FIELD_NUMBER = 31;
        private List indices_;
        public static final int TRY_BLOCK_FIELD_NUMBER = 32;
        private IlBlockContainerMsg tryBlock_;
        public static final int HANDLERS_FIELD_NUMBER = 33;
        private List handlers_;
        public static final int FINALLY_BLOCK_FIELD_NUMBER = 34;
        private IlBlockContainerMsg finallyBlock_;
        public static final int FAULT_BLOCK_FIELD_NUMBER = 35;
        private IlBlockContainerMsg faultBlock_;
        public static final int BODY_FIELD_NUMBER = 37;
        private IlBlockContainerMsg body_;
        public static final int KEY_INSTR_FIELD_NUMBER = 41;
        private IlInstructionMsg keyInstr_;
        public static final int DEFAULT_INST_FIELD_NUMBER = 42;
        private IlInstructionMsg defaultInst_;
        public static final int SWITCH_SECTIONS_FIELD_NUMBER = 43;
        private List switchSections_;
        private byte memoizedIsInitialized;
        private static final IlInstructionMsg DEFAULT_INSTANCE = new IlInstructionMsg();
        private static final Parser PARSER = new AbstractParser() {

            public IlInstructionMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlInstructionMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;






























































        private IlInstructionMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlInstructionMsg()
        {
            memoizedIsInitialized = -1;
            opCode_ = 0;
            arguments_ = Collections.emptyList();
            valueConstantString_ = "";
            operator_ = 0;
            sign_ = 0;
            targetLabel_ = "";
            comparisonKind_ = 0;
            conversionKind_ = 0;
            inputType_ = 0;
            targetType_ = 0;
            resultType_ = 0;
            indices_ = Collections.emptyList();
            handlers_ = Collections.emptyList();
            switchSections_ = Collections.emptyList();
        }

        private IlInstructionMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            int mutable_bitField0_;
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            mutable_bitField0_ = 0;
            unknownFields = UnknownFieldSet.newBuilder();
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
                    {
                        done = true;
                        break;
                    }

                    case 8: // '\b'
                    {
                        int rawValue = input.readEnum();
                        opCode_ = rawValue;
                        break;
                    }

                    case 34: // '"'
                    {
                        ProtoAssemblyAllTypes.MethodDefinition.Builder subBuilder = null;
                        if(method_ != null)
                            subBuilder = method_.toBuilder();
                        method_ = (ProtoAssemblyAllTypes.MethodDefinition)input.readMessage(ProtoAssemblyAllTypes.MethodDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(method_);
                            method_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 42: // '*'
                    {
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            arguments_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        arguments_.add(input.readMessage(parser(), extensionRegistry));
                        break;
                    }

                    case 50: // '2'
                    {
                        Builder subBuilder = null;
                        if(valueInstruction_ != null)
                            subBuilder = valueInstruction_.toBuilder();
                        valueInstruction_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(valueInstruction_);
                            valueInstruction_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 58: // ':'
                    {
                        String s = input.readStringRequireUtf8();
                        valueConstantString_ = s;
                        break;
                    }

                    case 66: // 'B'
                    {
                        Builder subBuilder = null;
                        if(target_ != null)
                            subBuilder = target_.toBuilder();
                        target_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(target_);
                            target_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 74: // 'J'
                    {
                        ProtoAssemblyAllTypes.TypeDefinition.Builder subBuilder = null;
                        if(type_ != null)
                            subBuilder = type_.toBuilder();
                        type_ = (ProtoAssemblyAllTypes.TypeDefinition)input.readMessage(ProtoAssemblyAllTypes.TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(type_);
                            type_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 82: // 'R'
                    {
                        ProtoAssemblyAllTypes.FieldDefinition.Builder subBuilder = null;
                        if(field_ != null)
                            subBuilder = field_.toBuilder();
                        field_ = (ProtoAssemblyAllTypes.FieldDefinition)input.readMessage(ProtoAssemblyAllTypes.FieldDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(field_);
                            field_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 90: // 'Z'
                    {
                        IlVariableMsg.Builder subBuilder = null;
                        if(variable_ != null)
                            subBuilder = variable_.toBuilder();
                        variable_ = (IlVariableMsg)input.readMessage(IlVariableMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(variable_);
                            variable_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 96: // '`'
                    {
                        int rawValue = input.readEnum();
                        operator_ = rawValue;
                        break;
                    }

                    case 114: // 'r'
                    {
                        Builder subBuilder = null;
                        if(left_ != null)
                            subBuilder = left_.toBuilder();
                        left_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(left_);
                            left_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 122: // 'z'
                    {
                        Builder subBuilder = null;
                        if(right_ != null)
                            subBuilder = right_.toBuilder();
                        right_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(right_);
                            right_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 128: 
                    {
                        valueConstantInt32_ = input.readInt32();
                        break;
                    }

                    case 146: 
                    {
                        String s = input.readStringRequireUtf8();
                        targetLabel_ = s;
                        break;
                    }

                    case 160: 
                    {
                        int rawValue = input.readEnum();
                        sign_ = rawValue;
                        break;
                    }

                    case 168: 
                    {
                        int rawValue = input.readEnum();
                        comparisonKind_ = rawValue;
                        break;
                    }

                    case 178: 
                    {
                        Builder subBuilder = null;
                        if(condition_ != null)
                            subBuilder = condition_.toBuilder();
                        condition_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(condition_);
                            condition_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 186: 
                    {
                        Builder subBuilder = null;
                        if(trueInst_ != null)
                            subBuilder = trueInst_.toBuilder();
                        trueInst_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(trueInst_);
                            trueInst_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 194: 
                    {
                        Builder subBuilder = null;
                        if(falseInst_ != null)
                            subBuilder = falseInst_.toBuilder();
                        falseInst_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(falseInst_);
                            falseInst_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 200: 
                    {
                        int rawValue = input.readEnum();
                        conversionKind_ = rawValue;
                        break;
                    }

                    case 208: 
                    {
                        int rawValue = input.readEnum();
                        inputType_ = rawValue;
                        break;
                    }

                    case 216: 
                    {
                        int rawValue = input.readEnum();
                        resultType_ = rawValue;
                        break;
                    }

                    case 224: 
                    {
                        int rawValue = input.readEnum();
                        targetType_ = rawValue;
                        break;
                    }

                    case 234: 
                    {
                        Builder subBuilder = null;
                        if(argument_ != null)
                            subBuilder = argument_.toBuilder();
                        argument_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(argument_);
                            argument_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 242: 
                    {
                        Builder subBuilder = null;
                        if(array_ != null)
                            subBuilder = array_.toBuilder();
                        array_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(array_);
                            array_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 250: 
                    {
                        if((mutable_bitField0_ & 2) == 0)
                        {
                            indices_ = new ArrayList();
                            mutable_bitField0_ |= 2;
                        }
                        indices_.add(input.readMessage(parser(), extensionRegistry));
                        break;
                    }

                    case 258: 
                    {
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(tryBlock_ != null)
                            subBuilder = tryBlock_.toBuilder();
                        tryBlock_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(tryBlock_);
                            tryBlock_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 266: 
                    {
                        if((mutable_bitField0_ & 4) == 0)
                        {
                            handlers_ = new ArrayList();
                            mutable_bitField0_ |= 4;
                        }
                        handlers_.add(input.readMessage(IlTryCatchHandlerMsg.parser(), extensionRegistry));
                        break;
                    }

                    case 274: 
                    {
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(finallyBlock_ != null)
                            subBuilder = finallyBlock_.toBuilder();
                        finallyBlock_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(finallyBlock_);
                            finallyBlock_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 282: 
                    {
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(faultBlock_ != null)
                            subBuilder = faultBlock_.toBuilder();
                        faultBlock_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(faultBlock_);
                            faultBlock_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 298: 
                    {
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(body_ != null)
                            subBuilder = body_.toBuilder();
                        body_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(body_);
                            body_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 304: 
                    {
                        valueConstantInt64_ = input.readInt64();
                        break;
                    }

                    case 317: 
                    {
                        valueConstantFloat_ = input.readFloat();
                        break;
                    }

                    case 321: 
                    {
                        valueConstantDouble_ = input.readDouble();
                        break;
                    }

                    case 330: 
                    {
                        Builder subBuilder = null;
                        if(keyInstr_ != null)
                            subBuilder = keyInstr_.toBuilder();
                        keyInstr_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(keyInstr_);
                            keyInstr_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 338: 
                    {
                        Builder subBuilder = null;
                        if(defaultInst_ != null)
                            subBuilder = defaultInst_.toBuilder();
                        defaultInst_ = (IlInstructionMsg)input.readMessage(parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(defaultInst_);
                            defaultInst_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 346: 
                    {
                        if((mutable_bitField0_ & 8) == 0)
                        {
                            switchSections_ = new ArrayList();
                            mutable_bitField0_ |= 8;
                        }
                        switchSections_.add(input.readMessage(IlSwitchSectionMsg.parser(), extensionRegistry));
                        break;
                    }

                    default:
                    {
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            if((mutable_bitField0_ & 1) != 0)
                arguments_ = Collections.unmodifiableList(arguments_);
            if((mutable_bitField0_ & 2) != 0)
                indices_ = Collections.unmodifiableList(indices_);
            if((mutable_bitField0_ & 4) != 0)
                handlers_ = Collections.unmodifiableList(handlers_);
            if((mutable_bitField0_ & 8) != 0)
                switchSections_ = Collections.unmodifiableList(switchSections_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_2097;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                arguments_ = Collections.unmodifiableList(arguments_);
            if((mutable_bitField0_ & 2) != 0)
                indices_ = Collections.unmodifiableList(indices_);
            if((mutable_bitField0_ & 4) != 0)
                handlers_ = Collections.unmodifiableList(handlers_);
            if((mutable_bitField0_ & 8) != 0)
                switchSections_ = Collections.unmodifiableList(switchSections_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlInstructionMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getOpCodeValue();

        public abstract IlInstructionMsg.IlOpCode getOpCode();

        public abstract boolean hasMethod();

        public abstract ProtoAssemblyAllTypes.MethodDefinition getMethod();

        public abstract ProtoAssemblyAllTypes.MethodDefinitionOrBuilder getMethodOrBuilder();

        public abstract List getArgumentsList();

        public abstract IlInstructionMsg getArguments(int i);

        public abstract int getArgumentsCount();

        public abstract List getArgumentsOrBuilderList();

        public abstract IlInstructionMsgOrBuilder getArgumentsOrBuilder(int i);

        public abstract boolean hasValueInstruction();

        public abstract IlInstructionMsg getValueInstruction();

        public abstract IlInstructionMsgOrBuilder getValueInstructionOrBuilder();

        public abstract String getValueConstantString();

        public abstract ByteString getValueConstantStringBytes();

        public abstract int getValueConstantInt32();

        public abstract long getValueConstantInt64();

        public abstract float getValueConstantFloat();

        public abstract double getValueConstantDouble();

        public abstract boolean hasTarget();

        public abstract IlInstructionMsg getTarget();

        public abstract IlInstructionMsgOrBuilder getTargetOrBuilder();

        public abstract boolean hasType();

        public abstract ProtoAssemblyAllTypes.TypeDefinition getType();

        public abstract ProtoAssemblyAllTypes.TypeDefinitionOrBuilder getTypeOrBuilder();

        public abstract boolean hasField();

        public abstract ProtoAssemblyAllTypes.FieldDefinition getField();

        public abstract ProtoAssemblyAllTypes.FieldDefinitionOrBuilder getFieldOrBuilder();

        public abstract boolean hasVariable();

        public abstract IlVariableMsg getVariable();

        public abstract IlVariableMsgOrBuilder getVariableOrBuilder();

        public abstract int getOperatorValue();

        public abstract IlInstructionMsg.IlBinaryNumericOperator getOperator();

        public abstract int getSignValue();

        public abstract IlInstructionMsg.IlSign getSign();

        public abstract boolean hasLeft();

        public abstract IlInstructionMsg getLeft();

        public abstract IlInstructionMsgOrBuilder getLeftOrBuilder();

        public abstract boolean hasRight();

        public abstract IlInstructionMsg getRight();

        public abstract IlInstructionMsgOrBuilder getRightOrBuilder();

        public abstract String getTargetLabel();

        public abstract ByteString getTargetLabelBytes();

        public abstract int getComparisonKindValue();

        public abstract IlInstructionMsg.IlComparisonKind getComparisonKind();

        public abstract boolean hasCondition();

        public abstract IlInstructionMsg getCondition();

        public abstract IlInstructionMsgOrBuilder getConditionOrBuilder();

        public abstract boolean hasTrueInst();

        public abstract IlInstructionMsg getTrueInst();

        public abstract IlInstructionMsgOrBuilder getTrueInstOrBuilder();

        public abstract boolean hasFalseInst();

        public abstract IlInstructionMsg getFalseInst();

        public abstract IlInstructionMsgOrBuilder getFalseInstOrBuilder();

        public abstract boolean hasArray();

        public abstract IlInstructionMsg getArray();

        public abstract IlInstructionMsgOrBuilder getArrayOrBuilder();

        public abstract int getConversionKindValue();

        public abstract IlInstructionMsg.IlConversionKind getConversionKind();

        public abstract int getInputTypeValue();

        public abstract IlInstructionMsg.IlStackType getInputType();

        public abstract int getTargetTypeValue();

        public abstract IlInstructionMsg.IlPrimitiveType getTargetType();

        public abstract boolean hasArgument();

        public abstract IlInstructionMsg getArgument();

        public abstract IlInstructionMsgOrBuilder getArgumentOrBuilder();

        public abstract int getResultTypeValue();

        public abstract IlInstructionMsg.IlStackType getResultType();

        public abstract List getIndicesList();

        public abstract IlInstructionMsg getIndices(int i);

        public abstract int getIndicesCount();

        public abstract List getIndicesOrBuilderList();

        public abstract IlInstructionMsgOrBuilder getIndicesOrBuilder(int i);

        public abstract boolean hasTryBlock();

        public abstract IlBlockContainerMsg getTryBlock();

        public abstract IlBlockContainerMsgOrBuilder getTryBlockOrBuilder();

        public abstract List getHandlersList();

        public abstract IlTryCatchHandlerMsg getHandlers(int i);

        public abstract int getHandlersCount();

        public abstract List getHandlersOrBuilderList();

        public abstract IlTryCatchHandlerMsgOrBuilder getHandlersOrBuilder(int i);

        public abstract boolean hasFinallyBlock();

        public abstract IlBlockContainerMsg getFinallyBlock();

        public abstract IlBlockContainerMsgOrBuilder getFinallyBlockOrBuilder();

        public abstract boolean hasFaultBlock();

        public abstract IlBlockContainerMsg getFaultBlock();

        public abstract IlBlockContainerMsgOrBuilder getFaultBlockOrBuilder();

        public abstract boolean hasBody();

        public abstract IlBlockContainerMsg getBody();

        public abstract IlBlockContainerMsgOrBuilder getBodyOrBuilder();

        public abstract boolean hasKeyInstr();

        public abstract IlInstructionMsg getKeyInstr();

        public abstract IlInstructionMsgOrBuilder getKeyInstrOrBuilder();

        public abstract boolean hasDefaultInst();

        public abstract IlInstructionMsg getDefaultInst();

        public abstract IlInstructionMsgOrBuilder getDefaultInstOrBuilder();

        public abstract List getSwitchSectionsList();

        public abstract IlSwitchSectionMsg getSwitchSections(int i);

        public abstract int getSwitchSectionsCount();

        public abstract List getSwitchSectionsOrBuilderList();

        public abstract IlSwitchSectionMsgOrBuilder getSwitchSectionsOrBuilder(int i);
    }

    public static final class IlBlock extends GeneratedMessageV3
        implements IlBlockOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlBlockOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlBlock_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlBlock_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlBlock, soot/dotnet/proto/ProtoIlInstructions$IlBlock$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoIlInstructions$IlBlock)
                    getListOfIlInstructionsFieldBuilder();
            }

            public Builder clear()
            {
                super.clear();
                if(listOfIlInstructionsBuilder_ == null)
                {
                    listOfIlInstructions_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    listOfIlInstructionsBuilder_.clear();
                }
                blockName_ = "";
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlBlock_descriptor;
            }

            public IlBlock getDefaultInstanceForType()
            {
                return IlBlock.getDefaultInstance();
            }

            public IlBlock build()
            {
                IlBlock result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlBlock buildPartial()
            {
                IlBlock result = new IlBlock(this);
                int from_bitField0_ = bitField0_;
                if(listOfIlInstructionsBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        listOfIlInstructions_ = Collections.unmodifiableList(listOfIlInstructions_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.listOfIlInstructions_ = listOfIlInstructions_;
                } else
                {
                    result.listOfIlInstructions_ = listOfIlInstructionsBuilder_.build();
                }
                result.blockName_ = blockName_;
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlBlock)
                {
                    return mergeFrom((IlBlock)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlBlock other)
            {
                if(other == IlBlock.getDefaultInstance())
                    return this;
                if(listOfIlInstructionsBuilder_ == null)
                {
                    if(!other.listOfIlInstructions_.isEmpty())
                    {
                        if(listOfIlInstructions_.isEmpty())
                        {
                            listOfIlInstructions_ = other.listOfIlInstructions_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureListOfIlInstructionsIsMutable();
                            listOfIlInstructions_.addAll(other.listOfIlInstructions_);
                        }
                        onChanged();
                    }
                } else
                if(!other.listOfIlInstructions_.isEmpty())
                    if(listOfIlInstructionsBuilder_.isEmpty())
                    {
                        listOfIlInstructionsBuilder_.dispose();
                        listOfIlInstructionsBuilder_ = null;
                        listOfIlInstructions_ = other.listOfIlInstructions_;
                        bitField0_ = bitField0_ & -2;
                        listOfIlInstructionsBuilder_ = soot.dotnet.proto.ProtoIlInstructions$IlBlock ? getListOfIlInstructionsFieldBuilder() : null;
                    } else
                    {
                        listOfIlInstructionsBuilder_.addAllMessages(other.listOfIlInstructions_);
                    }
                if(!other.getBlockName().isEmpty())
                {
                    blockName_ = other.blockName_;
                    onChanged();
                }
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$2400);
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
                IlBlock parsedMessage = null;
                try
                {
                    parsedMessage = (IlBlock)IlBlock.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlBlock)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            private void ensureListOfIlInstructionsIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    listOfIlInstructions_ = new ArrayList(listOfIlInstructions_);
                    bitField0_ |= 1;
                }
            }

            public List getListOfIlInstructionsList()
            {
                if(listOfIlInstructionsBuilder_ == null)
                    return Collections.unmodifiableList(listOfIlInstructions_);
                else
                    return listOfIlInstructionsBuilder_.getMessageList();
            }

            public int getListOfIlInstructionsCount()
            {
                if(listOfIlInstructionsBuilder_ == null)
                    return listOfIlInstructions_.size();
                else
                    return listOfIlInstructionsBuilder_.getCount();
            }

            public IlInstructionMsg getListOfIlInstructions(int index)
            {
                if(listOfIlInstructionsBuilder_ == null)
                    return (IlInstructionMsg)listOfIlInstructions_.get(index);
                else
                    return (IlInstructionMsg)listOfIlInstructionsBuilder_.getMessage(index);
            }

            public Builder setListOfIlInstructions(int index, IlInstructionMsg value)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.set(index, value);
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setListOfIlInstructions(int index, IlInstructionMsg.Builder builderForValue)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addListOfIlInstructions(IlInstructionMsg value)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.add(value);
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addListOfIlInstructions(int index, IlInstructionMsg value)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.add(index, value);
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addListOfIlInstructions(IlInstructionMsg.Builder builderForValue)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addListOfIlInstructions(int index, IlInstructionMsg.Builder builderForValue)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllListOfIlInstructions(Iterable values)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    ensureListOfIlInstructionsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, listOfIlInstructions_);
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearListOfIlInstructions()
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    listOfIlInstructions_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.clear();
                }
                return this;
            }

            public Builder removeListOfIlInstructions(int index)
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    ensureListOfIlInstructionsIsMutable();
                    listOfIlInstructions_.remove(index);
                    onChanged();
                } else
                {
                    listOfIlInstructionsBuilder_.remove(index);
                }
                return this;
            }

            public IlInstructionMsg.Builder getListOfIlInstructionsBuilder(int index)
            {
                return (IlInstructionMsg.Builder)getListOfIlInstructionsFieldBuilder().getBuilder(index);
            }

            public IlInstructionMsgOrBuilder getListOfIlInstructionsOrBuilder(int index)
            {
                if(listOfIlInstructionsBuilder_ == null)
                    return (IlInstructionMsgOrBuilder)listOfIlInstructions_.get(index);
                else
                    return (IlInstructionMsgOrBuilder)listOfIlInstructionsBuilder_.getMessageOrBuilder(index);
            }

            public List getListOfIlInstructionsOrBuilderList()
            {
                if(listOfIlInstructionsBuilder_ != null)
                    return listOfIlInstructionsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(listOfIlInstructions_);
            }

            public IlInstructionMsg.Builder addListOfIlInstructionsBuilder()
            {
                return (IlInstructionMsg.Builder)getListOfIlInstructionsFieldBuilder().addBuilder(IlInstructionMsg.getDefaultInstance());
            }

            public IlInstructionMsg.Builder addListOfIlInstructionsBuilder(int index)
            {
                return (IlInstructionMsg.Builder)getListOfIlInstructionsFieldBuilder().addBuilder(index, IlInstructionMsg.getDefaultInstance());
            }

            public List getListOfIlInstructionsBuilderList()
            {
                return getListOfIlInstructionsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getListOfIlInstructionsFieldBuilder()
            {
                if(listOfIlInstructionsBuilder_ == null)
                {
                    listOfIlInstructionsBuilder_ = new RepeatedFieldBuilderV3(listOfIlInstructions_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    listOfIlInstructions_ = null;
                }
                return listOfIlInstructionsBuilder_;
            }

            public String getBlockName()
            {
                Object ref = blockName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    blockName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getBlockNameBytes()
            {
                Object ref = blockName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    blockName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setBlockName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    blockName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearBlockName()
            {
                blockName_ = IlBlock.getDefaultInstance().getBlockName();
                onChanged();
                return this;
            }

            public Builder setBlockNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    IlBlock.checkByteStringIsUtf8(value);
                    blockName_ = value;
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

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private int bitField0_;
            private List listOfIlInstructions_;
            private RepeatedFieldBuilderV3 listOfIlInstructionsBuilder_;
            private Object blockName_;

            private Builder()
            {
                listOfIlInstructions_ = Collections.emptyList();
                blockName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                listOfIlInstructions_ = Collections.emptyList();
                blockName_ = "";
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlBlock();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlBlock_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlBlock_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlBlock, soot/dotnet/proto/ProtoIlInstructions$IlBlock$Builder);
        }

        public List getListOfIlInstructionsList()
        {
            return listOfIlInstructions_;
        }

        public List getListOfIlInstructionsOrBuilderList()
        {
            return listOfIlInstructions_;
        }

        public int getListOfIlInstructionsCount()
        {
            return listOfIlInstructions_.size();
        }

        public IlInstructionMsg getListOfIlInstructions(int index)
        {
            return (IlInstructionMsg)listOfIlInstructions_.get(index);
        }

        public IlInstructionMsgOrBuilder getListOfIlInstructionsOrBuilder(int index)
        {
            return (IlInstructionMsgOrBuilder)listOfIlInstructions_.get(index);
        }

        public String getBlockName()
        {
            Object ref = blockName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                blockName_ = s;
                return s;
            }
        }

        public ByteString getBlockNameBytes()
        {
            Object ref = blockName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                blockName_ = b;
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
            for(int i = 0; i < listOfIlInstructions_.size(); i++)
                output.writeMessage(1, (MessageLite)listOfIlInstructions_.get(i));

            if(!getBlockNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, blockName_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            for(int i = 0; i < listOfIlInstructions_.size(); i++)
                size += CodedOutputStream.computeMessageSize(1, (MessageLite)listOfIlInstructions_.get(i));

            if(!getBlockNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, blockName_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlBlock))
                return super.equals(obj);
            IlBlock other = (IlBlock)obj;
            return getListOfIlInstructionsList().equals(other.getListOfIlInstructionsList()) && getBlockName().equals(other.getBlockName()) && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(getListOfIlInstructionsCount() > 0)
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getListOfIlInstructionsList().hashCode();
            }
            hash = 37 * hash + 2;
            hash = 53 * hash + getBlockName().hashCode();
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlBlock parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlBlock)PARSER.parseFrom(data);
        }

        public static IlBlock parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlBlock)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlBlock parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlBlock)PARSER.parseFrom(data);
        }

        public static IlBlock parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlBlock)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlBlock parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlBlock)PARSER.parseFrom(data);
        }

        public static IlBlock parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlBlock)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlBlock parseFrom(InputStream input)
            throws IOException
        {
            return (IlBlock)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlBlock parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlBlock)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlBlock parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlBlock)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlBlock parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlBlock)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlBlock parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlBlock)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlBlock parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlBlock)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlBlock prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlBlock getDefaultInstance()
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

        public IlBlock getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int LIST_OF_IL_INSTRUCTIONS_FIELD_NUMBER = 1;
        private List listOfIlInstructions_;
        public static final int BLOCK_NAME_FIELD_NUMBER = 2;
        private volatile Object blockName_;
        private byte memoizedIsInitialized;
        private static final IlBlock DEFAULT_INSTANCE = new IlBlock();
        private static final Parser PARSER = new AbstractParser() {

            public IlBlock parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlBlock(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;











        private IlBlock(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlBlock()
        {
            memoizedIsInitialized = -1;
            listOfIlInstructions_ = Collections.emptyList();
            blockName_ = "";
        }

        private IlBlock(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            int mutable_bitField0_;
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            mutable_bitField0_ = 0;
            unknownFields = UnknownFieldSet.newBuilder();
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
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            listOfIlInstructions_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        listOfIlInstructions_.add(input.readMessage(IlInstructionMsg.parser(), extensionRegistry));
                        break;

                    case 18: // '\022'
                        String s = input.readStringRequireUtf8();
                        blockName_ = s;
                        break;

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            if((mutable_bitField0_ & 1) != 0)
                listOfIlInstructions_ = Collections.unmodifiableList(listOfIlInstructions_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_247;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                listOfIlInstructions_ = Collections.unmodifiableList(listOfIlInstructions_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlBlockOrBuilder
        extends MessageOrBuilder
    {

        public abstract List getListOfIlInstructionsList();

        public abstract IlInstructionMsg getListOfIlInstructions(int i);

        public abstract int getListOfIlInstructionsCount();

        public abstract List getListOfIlInstructionsOrBuilderList();

        public abstract IlInstructionMsgOrBuilder getListOfIlInstructionsOrBuilder(int i);

        public abstract String getBlockName();

        public abstract ByteString getBlockNameBytes();
    }

    public static final class IlBlockContainerMsg extends GeneratedMessageV3
        implements IlBlockContainerMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlBlockContainerMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlBlockContainerMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlBlockContainerMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlBlockContainerMsg, soot/dotnet/proto/ProtoIlInstructions$IlBlockContainerMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(ProtoIlInstructions.access$1300)
                    getBlocksFieldBuilder();
            }

            public Builder clear()
            {
                super.clear();
                if(blocksBuilder_ == null)
                {
                    blocks_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    blocksBuilder_.clear();
                }
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlBlockContainerMsg_descriptor;
            }

            public IlBlockContainerMsg getDefaultInstanceForType()
            {
                return IlBlockContainerMsg.getDefaultInstance();
            }

            public IlBlockContainerMsg build()
            {
                IlBlockContainerMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlBlockContainerMsg buildPartial()
            {
                IlBlockContainerMsg result = new IlBlockContainerMsg(this);
                int from_bitField0_ = bitField0_;
                if(blocksBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        blocks_ = Collections.unmodifiableList(blocks_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.blocks_ = blocks_;
                } else
                {
                    result.blocks_ = blocksBuilder_.build();
                }
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlBlockContainerMsg)
                {
                    return mergeFrom((IlBlockContainerMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlBlockContainerMsg other)
            {
                if(other == IlBlockContainerMsg.getDefaultInstance())
                    return this;
                if(blocksBuilder_ == null)
                {
                    if(!other.blocks_.isEmpty())
                    {
                        if(blocks_.isEmpty())
                        {
                            blocks_ = other.blocks_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureBlocksIsMutable();
                            blocks_.addAll(other.blocks_);
                        }
                        onChanged();
                    }
                } else
                if(!other.blocks_.isEmpty())
                    if(blocksBuilder_.isEmpty())
                    {
                        blocksBuilder_.dispose();
                        blocksBuilder_ = null;
                        blocks_ = other.blocks_;
                        bitField0_ = bitField0_ & -2;
                        blocksBuilder_ = ProtoIlInstructions.access$1300 ? getBlocksFieldBuilder() : null;
                    } else
                    {
                        blocksBuilder_.addAllMessages(other.blocks_);
                    }
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$1200);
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
                IlBlockContainerMsg parsedMessage = null;
                try
                {
                    parsedMessage = (IlBlockContainerMsg)IlBlockContainerMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlBlockContainerMsg)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            private void ensureBlocksIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    blocks_ = new ArrayList(blocks_);
                    bitField0_ |= 1;
                }
            }

            public List getBlocksList()
            {
                if(blocksBuilder_ == null)
                    return Collections.unmodifiableList(blocks_);
                else
                    return blocksBuilder_.getMessageList();
            }

            public int getBlocksCount()
            {
                if(blocksBuilder_ == null)
                    return blocks_.size();
                else
                    return blocksBuilder_.getCount();
            }

            public IlBlock getBlocks(int index)
            {
                if(blocksBuilder_ == null)
                    return (IlBlock)blocks_.get(index);
                else
                    return (IlBlock)blocksBuilder_.getMessage(index);
            }

            public Builder setBlocks(int index, IlBlock value)
            {
                if(blocksBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureBlocksIsMutable();
                    blocks_.set(index, value);
                    onChanged();
                } else
                {
                    blocksBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setBlocks(int index, IlBlock.Builder builderForValue)
            {
                if(blocksBuilder_ == null)
                {
                    ensureBlocksIsMutable();
                    blocks_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    blocksBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addBlocks(IlBlock value)
            {
                if(blocksBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureBlocksIsMutable();
                    blocks_.add(value);
                    onChanged();
                } else
                {
                    blocksBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addBlocks(int index, IlBlock value)
            {
                if(blocksBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureBlocksIsMutable();
                    blocks_.add(index, value);
                    onChanged();
                } else
                {
                    blocksBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addBlocks(IlBlock.Builder builderForValue)
            {
                if(blocksBuilder_ == null)
                {
                    ensureBlocksIsMutable();
                    blocks_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    blocksBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addBlocks(int index, IlBlock.Builder builderForValue)
            {
                if(blocksBuilder_ == null)
                {
                    ensureBlocksIsMutable();
                    blocks_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    blocksBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllBlocks(Iterable values)
            {
                if(blocksBuilder_ == null)
                {
                    ensureBlocksIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, blocks_);
                    onChanged();
                } else
                {
                    blocksBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearBlocks()
            {
                if(blocksBuilder_ == null)
                {
                    blocks_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    blocksBuilder_.clear();
                }
                return this;
            }

            public Builder removeBlocks(int index)
            {
                if(blocksBuilder_ == null)
                {
                    ensureBlocksIsMutable();
                    blocks_.remove(index);
                    onChanged();
                } else
                {
                    blocksBuilder_.remove(index);
                }
                return this;
            }

            public IlBlock.Builder getBlocksBuilder(int index)
            {
                return (IlBlock.Builder)getBlocksFieldBuilder().getBuilder(index);
            }

            public IlBlockOrBuilder getBlocksOrBuilder(int index)
            {
                if(blocksBuilder_ == null)
                    return (IlBlockOrBuilder)blocks_.get(index);
                else
                    return (IlBlockOrBuilder)blocksBuilder_.getMessageOrBuilder(index);
            }

            public List getBlocksOrBuilderList()
            {
                if(blocksBuilder_ != null)
                    return blocksBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(blocks_);
            }

            public IlBlock.Builder addBlocksBuilder()
            {
                return (IlBlock.Builder)getBlocksFieldBuilder().addBuilder(IlBlock.getDefaultInstance());
            }

            public IlBlock.Builder addBlocksBuilder(int index)
            {
                return (IlBlock.Builder)getBlocksFieldBuilder().addBuilder(index, IlBlock.getDefaultInstance());
            }

            public List getBlocksBuilderList()
            {
                return getBlocksFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getBlocksFieldBuilder()
            {
                if(blocksBuilder_ == null)
                {
                    blocksBuilder_ = new RepeatedFieldBuilderV3(blocks_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    blocks_ = null;
                }
                return blocksBuilder_;
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private int bitField0_;
            private List blocks_;
            private RepeatedFieldBuilderV3 blocksBuilder_;

            private Builder()
            {
                blocks_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                blocks_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlBlockContainerMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlBlockContainerMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlBlockContainerMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlBlockContainerMsg, soot/dotnet/proto/ProtoIlInstructions$IlBlockContainerMsg$Builder);
        }

        public List getBlocksList()
        {
            return blocks_;
        }

        public List getBlocksOrBuilderList()
        {
            return blocks_;
        }

        public int getBlocksCount()
        {
            return blocks_.size();
        }

        public IlBlock getBlocks(int index)
        {
            return (IlBlock)blocks_.get(index);
        }

        public IlBlockOrBuilder getBlocksOrBuilder(int index)
        {
            return (IlBlockOrBuilder)blocks_.get(index);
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
            for(int i = 0; i < blocks_.size(); i++)
                output.writeMessage(1, (MessageLite)blocks_.get(i));

            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            for(int i = 0; i < blocks_.size(); i++)
                size += CodedOutputStream.computeMessageSize(1, (MessageLite)blocks_.get(i));

            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlBlockContainerMsg))
                return super.equals(obj);
            IlBlockContainerMsg other = (IlBlockContainerMsg)obj;
            return getBlocksList().equals(other.getBlocksList()) && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(getBlocksCount() > 0)
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getBlocksList().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlBlockContainerMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlBlockContainerMsg)PARSER.parseFrom(data);
        }

        public static IlBlockContainerMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlBlockContainerMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlBlockContainerMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlBlockContainerMsg)PARSER.parseFrom(data);
        }

        public static IlBlockContainerMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlBlockContainerMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlBlockContainerMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlBlockContainerMsg)PARSER.parseFrom(data);
        }

        public static IlBlockContainerMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlBlockContainerMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlBlockContainerMsg parseFrom(InputStream input)
            throws IOException
        {
            return (IlBlockContainerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlBlockContainerMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlBlockContainerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlBlockContainerMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlBlockContainerMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlBlockContainerMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlBlockContainerMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlBlockContainerMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlBlockContainerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlBlockContainerMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlBlockContainerMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlBlockContainerMsg prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlBlockContainerMsg getDefaultInstance()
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

        public IlBlockContainerMsg getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int BLOCKS_FIELD_NUMBER = 1;
        private List blocks_;
        private byte memoizedIsInitialized;
        private static final IlBlockContainerMsg DEFAULT_INSTANCE = new IlBlockContainerMsg();
        private static final Parser PARSER = new AbstractParser() {

            public IlBlockContainerMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlBlockContainerMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;








        private IlBlockContainerMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlBlockContainerMsg()
        {
            memoizedIsInitialized = -1;
            blocks_ = Collections.emptyList();
        }

        private IlBlockContainerMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            int mutable_bitField0_;
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            mutable_bitField0_ = 0;
            unknownFields = UnknownFieldSet.newBuilder();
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
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            blocks_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        blocks_.add(input.readMessage(IlBlock.parser(), extensionRegistry));
                        break;

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            if((mutable_bitField0_ & 1) != 0)
                blocks_ = Collections.unmodifiableList(blocks_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_224;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                blocks_ = Collections.unmodifiableList(blocks_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlBlockContainerMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract List getBlocksList();

        public abstract IlBlock getBlocks(int i);

        public abstract int getBlocksCount();

        public abstract List getBlocksOrBuilderList();

        public abstract IlBlockOrBuilder getBlocksOrBuilder(int i);
    }

    public static final class IlFunctionMsg extends GeneratedMessageV3
        implements IlFunctionMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements IlFunctionMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoIlInstructions.internal_static_IlFunctionMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoIlInstructions.internal_static_IlFunctionMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlFunctionMsg, soot/dotnet/proto/ProtoIlInstructions$IlFunctionMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(ProtoIlInstructions.access$100)
                    getVariablesFieldBuilder();
            }

            public Builder clear()
            {
                super.clear();
                if(bodyBuilder_ == null)
                {
                    body_ = null;
                } else
                {
                    body_ = null;
                    bodyBuilder_ = null;
                }
                if(variablesBuilder_ == null)
                {
                    variables_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    variablesBuilder_.clear();
                }
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoIlInstructions.internal_static_IlFunctionMsg_descriptor;
            }

            public IlFunctionMsg getDefaultInstanceForType()
            {
                return IlFunctionMsg.getDefaultInstance();
            }

            public IlFunctionMsg build()
            {
                IlFunctionMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public IlFunctionMsg buildPartial()
            {
                IlFunctionMsg result = new IlFunctionMsg(this);
                int from_bitField0_ = bitField0_;
                if(bodyBuilder_ == null)
                    result.body_ = body_;
                else
                    result.body_ = (IlBlockContainerMsg)bodyBuilder_.build();
                if(variablesBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        variables_ = Collections.unmodifiableList(variables_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.variables_ = variables_;
                } else
                {
                    result.variables_ = variablesBuilder_.build();
                }
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof IlFunctionMsg)
                {
                    return mergeFrom((IlFunctionMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(IlFunctionMsg other)
            {
                if(other == IlFunctionMsg.getDefaultInstance())
                    return this;
                if(other.hasBody())
                    mergeBody(other.getBody());
                if(variablesBuilder_ == null)
                {
                    if(!other.variables_.isEmpty())
                    {
                        if(variables_.isEmpty())
                        {
                            variables_ = other.variables_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureVariablesIsMutable();
                            variables_.addAll(other.variables_);
                        }
                        onChanged();
                    }
                } else
                if(!other.variables_.isEmpty())
                    if(variablesBuilder_.isEmpty())
                    {
                        variablesBuilder_.dispose();
                        variablesBuilder_ = null;
                        variables_ = other.variables_;
                        bitField0_ = bitField0_ & -2;
                        variablesBuilder_ = ProtoIlInstructions.access$100 ? getVariablesFieldBuilder() : null;
                    } else
                    {
                        variablesBuilder_.addAllMessages(other.variables_);
                    }
                mergeUnknownFields(((ProtoIlInstructions) (other)).access$000);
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
                IlFunctionMsg parsedMessage = null;
                try
                {
                    parsedMessage = (IlFunctionMsg)IlFunctionMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (IlFunctionMsg)e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_61;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public boolean hasBody()
            {
                return bodyBuilder_ != null || body_ != null;
            }

            public IlBlockContainerMsg getBody()
            {
                if(bodyBuilder_ == null)
                    return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
                else
                    return (IlBlockContainerMsg)bodyBuilder_.getMessage();
            }

            public Builder setBody(IlBlockContainerMsg value)
            {
                if(bodyBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    body_ = value;
                    onChanged();
                } else
                {
                    bodyBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setBody(IlBlockContainerMsg.Builder builderForValue)
            {
                if(bodyBuilder_ == null)
                {
                    body_ = builderForValue.build();
                    onChanged();
                } else
                {
                    bodyBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeBody(IlBlockContainerMsg value)
            {
                if(bodyBuilder_ == null)
                {
                    if(body_ != null)
                        body_ = IlBlockContainerMsg.newBuilder(body_).mergeFrom(value).buildPartial();
                    else
                        body_ = value;
                    onChanged();
                } else
                {
                    bodyBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearBody()
            {
                if(bodyBuilder_ == null)
                {
                    body_ = null;
                    onChanged();
                } else
                {
                    body_ = null;
                    bodyBuilder_ = null;
                }
                return this;
            }

            public IlBlockContainerMsg.Builder getBodyBuilder()
            {
                onChanged();
                return (IlBlockContainerMsg.Builder)getBodyFieldBuilder().getBuilder();
            }

            public IlBlockContainerMsgOrBuilder getBodyOrBuilder()
            {
                if(bodyBuilder_ != null)
                    return (IlBlockContainerMsgOrBuilder)bodyBuilder_.getMessageOrBuilder();
                else
                    return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getBodyFieldBuilder()
            {
                if(bodyBuilder_ == null)
                {
                    bodyBuilder_ = new SingleFieldBuilderV3(getBody(), getParentForChildren(), isClean());
                    body_ = null;
                }
                return bodyBuilder_;
            }

            private void ensureVariablesIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    variables_ = new ArrayList(variables_);
                    bitField0_ |= 1;
                }
            }

            public List getVariablesList()
            {
                if(variablesBuilder_ == null)
                    return Collections.unmodifiableList(variables_);
                else
                    return variablesBuilder_.getMessageList();
            }

            public int getVariablesCount()
            {
                if(variablesBuilder_ == null)
                    return variables_.size();
                else
                    return variablesBuilder_.getCount();
            }

            public IlVariableMsg getVariables(int index)
            {
                if(variablesBuilder_ == null)
                    return (IlVariableMsg)variables_.get(index);
                else
                    return (IlVariableMsg)variablesBuilder_.getMessage(index);
            }

            public Builder setVariables(int index, IlVariableMsg value)
            {
                if(variablesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureVariablesIsMutable();
                    variables_.set(index, value);
                    onChanged();
                } else
                {
                    variablesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setVariables(int index, IlVariableMsg.Builder builderForValue)
            {
                if(variablesBuilder_ == null)
                {
                    ensureVariablesIsMutable();
                    variables_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    variablesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addVariables(IlVariableMsg value)
            {
                if(variablesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureVariablesIsMutable();
                    variables_.add(value);
                    onChanged();
                } else
                {
                    variablesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addVariables(int index, IlVariableMsg value)
            {
                if(variablesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureVariablesIsMutable();
                    variables_.add(index, value);
                    onChanged();
                } else
                {
                    variablesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addVariables(IlVariableMsg.Builder builderForValue)
            {
                if(variablesBuilder_ == null)
                {
                    ensureVariablesIsMutable();
                    variables_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    variablesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addVariables(int index, IlVariableMsg.Builder builderForValue)
            {
                if(variablesBuilder_ == null)
                {
                    ensureVariablesIsMutable();
                    variables_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    variablesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllVariables(Iterable values)
            {
                if(variablesBuilder_ == null)
                {
                    ensureVariablesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, variables_);
                    onChanged();
                } else
                {
                    variablesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearVariables()
            {
                if(variablesBuilder_ == null)
                {
                    variables_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    variablesBuilder_.clear();
                }
                return this;
            }

            public Builder removeVariables(int index)
            {
                if(variablesBuilder_ == null)
                {
                    ensureVariablesIsMutable();
                    variables_.remove(index);
                    onChanged();
                } else
                {
                    variablesBuilder_.remove(index);
                }
                return this;
            }

            public IlVariableMsg.Builder getVariablesBuilder(int index)
            {
                return (IlVariableMsg.Builder)getVariablesFieldBuilder().getBuilder(index);
            }

            public IlVariableMsgOrBuilder getVariablesOrBuilder(int index)
            {
                if(variablesBuilder_ == null)
                    return (IlVariableMsgOrBuilder)variables_.get(index);
                else
                    return (IlVariableMsgOrBuilder)variablesBuilder_.getMessageOrBuilder(index);
            }

            public List getVariablesOrBuilderList()
            {
                if(variablesBuilder_ != null)
                    return variablesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(variables_);
            }

            public IlVariableMsg.Builder addVariablesBuilder()
            {
                return (IlVariableMsg.Builder)getVariablesFieldBuilder().addBuilder(IlVariableMsg.getDefaultInstance());
            }

            public IlVariableMsg.Builder addVariablesBuilder(int index)
            {
                return (IlVariableMsg.Builder)getVariablesFieldBuilder().addBuilder(index, IlVariableMsg.getDefaultInstance());
            }

            public List getVariablesBuilderList()
            {
                return getVariablesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getVariablesFieldBuilder()
            {
                if(variablesBuilder_ == null)
                {
                    variablesBuilder_ = new RepeatedFieldBuilderV3(variables_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    variables_ = null;
                }
                return variablesBuilder_;
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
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

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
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

            public volatile com.google.protobuf.MessageLite.Builder clear()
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

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private int bitField0_;
            private IlBlockContainerMsg body_;
            private SingleFieldBuilderV3 bodyBuilder_;
            private List variables_;
            private RepeatedFieldBuilderV3 variablesBuilder_;

            private Builder()
            {
                variables_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                variables_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new IlFunctionMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoIlInstructions.internal_static_IlFunctionMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoIlInstructions.internal_static_IlFunctionMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoIlInstructions$IlFunctionMsg, soot/dotnet/proto/ProtoIlInstructions$IlFunctionMsg$Builder);
        }

        public boolean hasBody()
        {
            return body_ != null;
        }

        public IlBlockContainerMsg getBody()
        {
            return body_ != null ? body_ : IlBlockContainerMsg.getDefaultInstance();
        }

        public IlBlockContainerMsgOrBuilder getBodyOrBuilder()
        {
            return getBody();
        }

        public List getVariablesList()
        {
            return variables_;
        }

        public List getVariablesOrBuilderList()
        {
            return variables_;
        }

        public int getVariablesCount()
        {
            return variables_.size();
        }

        public IlVariableMsg getVariables(int index)
        {
            return (IlVariableMsg)variables_.get(index);
        }

        public IlVariableMsgOrBuilder getVariablesOrBuilder(int index)
        {
            return (IlVariableMsgOrBuilder)variables_.get(index);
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
            if(body_ != null)
                output.writeMessage(1, getBody());
            for(int i = 0; i < variables_.size(); i++)
                output.writeMessage(2, (MessageLite)variables_.get(i));

            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(body_ != null)
                size += CodedOutputStream.computeMessageSize(1, getBody());
            for(int i = 0; i < variables_.size(); i++)
                size += CodedOutputStream.computeMessageSize(2, (MessageLite)variables_.get(i));

            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof IlFunctionMsg))
                return super.equals(obj);
            IlFunctionMsg other = (IlFunctionMsg)obj;
            if(hasBody() != other.hasBody())
                return false;
            if(hasBody() && !getBody().equals(other.getBody()))
                return false;
            return getVariablesList().equals(other.getVariablesList()) && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(hasBody())
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getBody().hashCode();
            }
            if(getVariablesCount() > 0)
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getVariablesList().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static IlFunctionMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (IlFunctionMsg)PARSER.parseFrom(data);
        }

        public static IlFunctionMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlFunctionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlFunctionMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (IlFunctionMsg)PARSER.parseFrom(data);
        }

        public static IlFunctionMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlFunctionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlFunctionMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (IlFunctionMsg)PARSER.parseFrom(data);
        }

        public static IlFunctionMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (IlFunctionMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static IlFunctionMsg parseFrom(InputStream input)
            throws IOException
        {
            return (IlFunctionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlFunctionMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlFunctionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlFunctionMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (IlFunctionMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static IlFunctionMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlFunctionMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static IlFunctionMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (IlFunctionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static IlFunctionMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (IlFunctionMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(IlFunctionMsg prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static IlFunctionMsg getDefaultInstance()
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

        public IlFunctionMsg getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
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
        public static final int BODY_FIELD_NUMBER = 1;
        private IlBlockContainerMsg body_;
        public static final int VARIABLES_FIELD_NUMBER = 2;
        private List variables_;
        private byte memoizedIsInitialized;
        private static final IlFunctionMsg DEFAULT_INSTANCE = new IlFunctionMsg();
        private static final Parser PARSER = new AbstractParser() {

            public IlFunctionMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new IlFunctionMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;









        private IlFunctionMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private IlFunctionMsg()
        {
            memoizedIsInitialized = -1;
            variables_ = Collections.emptyList();
        }

        private IlFunctionMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            int mutable_bitField0_;
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            this();
            if(extensionRegistry == null)
                throw new NullPointerException();
            mutable_bitField0_ = 0;
            unknownFields = UnknownFieldSet.newBuilder();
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
                        IlBlockContainerMsg.Builder subBuilder = null;
                        if(body_ != null)
                            subBuilder = body_.toBuilder();
                        body_ = (IlBlockContainerMsg)input.readMessage(IlBlockContainerMsg.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(body_);
                            body_ = subBuilder.buildPartial();
                        }
                        break;

                    case 18: // '\022'
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            variables_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        variables_.add(input.readMessage(IlVariableMsg.parser(), extensionRegistry));
                        break;

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
            }
            if((mutable_bitField0_ & 1) != 0)
                variables_ = Collections.unmodifiableList(variables_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_293;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                variables_ = Collections.unmodifiableList(variables_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface IlFunctionMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasBody();

        public abstract IlBlockContainerMsg getBody();

        public abstract IlBlockContainerMsgOrBuilder getBodyOrBuilder();

        public abstract List getVariablesList();

        public abstract IlVariableMsg getVariables(int i);

        public abstract int getVariablesCount();

        public abstract List getVariablesOrBuilderList();

        public abstract IlVariableMsgOrBuilder getVariablesOrBuilder(int i);
    }


    private ProtoIlInstructions()
    {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionregistrylite)
    {
    }

    public static void registerAllExtensions(ExtensionRegistry registry)
    {
        registerAllExtensions(((ExtensionRegistryLite) (registry)));
    }

    public static com.google.protobuf.Descriptors.FileDescriptor getDescriptor()
    {
        return descriptor;
    }

    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlFunctionMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlFunctionMsg_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlBlockContainerMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlBlockContainerMsg_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlBlock_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlBlock_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlInstructionMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlInstructionMsg_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlVariableMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlVariableMsg_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlTryCatchHandlerMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlTryCatchHandlerMsg_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_IlSwitchSectionMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_IlSwitchSectionMsg_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n\024IlInstructions.proto\032\026AssemblyAllTypes.proto\"V\n\rIlFunctionMsg\022\"\n\004body\030\001 \001(\0132\024.IlBlockContainerMsg\022!\n\tvariables\030\002 \003(\0132\016.IlVariableMsg\"/\n\023IlBlockContainerMsg\022\030\n\006blocks\030\001 \003(\0132\b.IlBlock\"Q\n\007IlBlock\0222\n\027list_of_il_instructions\030\001 \003(\0132\021.IlInstructionMsg\022\022\n\nblock_name\030\002 \001(\t\"\246\032\n\020IlInstructionMsg\022+\n\007op_code\030\001 \001(\0162\032.IlInstructionMsg.IlOpCode\022!\n\006method\030\004 \001(\0132\021.MethodDefinition\022$\n\targuments\030\005 \003(\0132\021.IlInstructionMsg\022,\n\021value_instruction\030\006 \001(\0132\021.IlInstructionMsg\022\035\n\025value_constant_string\030\007 \001(\t\022\034\n\024value_constant_int32\030\020 \001(\005\022\034\n\024value_constant_int64\030& \001(\003\022\034\n\024value_constant_float\030' \001(\002\022\035\n\025value_constant_double\030( \001(\001\022!\n\006target\030\b \001(\0132\021.IlInstructionMsg\022\035\n\004type\030\t \001(\0132\017.TypeDefinition\022\037\n\005field\030\n \001(\0132\020.FieldDefinition\022 \n\bvariable\030\013 \001(\0132\016.IlVariableMsg\022;\n\boperator\030\f \001(\0162).IlInstructionMsg.IlBinaryNumericOperator\022&\n\004sign\030\024 \001(\0162\030.IlInstructionMsg.IlSign\022\037\n\004left\030\016 \001(\0132\021.IlInstructionMsg\022 \n\005right\030\017 \001(\0132\021.IlInstructionMsg\022\024\n\ftarget_label\030\022 \001(\t\022;\n\017comparison_kind\030\025 \001(\0162\".IlInstructionMsg.IlComparisonKind\022$\n\tcondition\030\026 \001(\0132\021.IlInstructionMsg\022$\n\ttrue_inst\030\027 \001(\0132\021.IlInstructionMsg\022%\n\nfalse_inst\030\030 \001(\0132\021.IlInstructionMsg\022 \n\005array\030\036 \001(\0132\021.IlInstructionMsg\022;\n\017conversion_kind\030\031 \001(\0162\".IlInstructionMsg.IlConversionKind\0221\n\ninput_type\030\032 \001(\0162\035.IlInstructionMsg.IlStackType\0226\n\013target_type\030\034 \001(\0162!.IlInstructionMsg.IlPrimitiveType\022#\n\bargument\030\035 \001(\0132\021.IlInstructionMsg\0222\n\013result_type\030\033 \001(\0162\035.IlInstructionMsg.IlStackType\022\"\n\007indices\030\037 \003(\0132\021.IlInstructionMsg\022'\n\ttry_block\030  \001(\0132\024.IlBlockContainerMsg\022'\n\bhandlers\030! \003(\0132\025.IlTryCatchHandlerMsg\022+\n\rfinally_block\030\" \001(\0132\024.IlBlockContainerMsg\022)\n\013fault_block\030# \001(\0132\024.IlBlockContainerMsg\022\"\n\004body\030% \001(\0132\024.IlBlockContainerMsg\022$\n\tkey_instr\030) \001(\0132\021.IlInstructionMsg\022'\n\fdefault_inst\030* \001(\0132\021.IlInstructionMsg\022,\n\017switch_sections\030+ \003(\0132\023.IlSwitchSectionMsg\"\313\007\n\bIlOpCode\022\013\n\007NONE_OP\020\000\022\007\n\003NOP\020\001\022\b\n\004CALL\020\004\022\t\n\005LEAVE\020\005\022\t\n\005LDSTR\020\006\022\t\n\005STOBJ\020\007\022\n\n\006LDFLDA\020\b\022\n\n\006LDC_I4\020\t\022\t\n\005LDLOC\020\n\022\t\n\005LDOBJ\020\013\022\t\n\005STLOC\020\f\022\n\n\006NEWOBJ\020\r\022\f\n\bCALLVIRT\020\016\022\036\n\032BINARY_NUMERIC_INSTRUCTION\020\017\022\n\n\006BRANCH\020\020\022\b\n\004COMP\020\021\022\022\n\016IF_INSTRUCTION\020\022\022\013\n\007LDSFLDA\020\023\022\n\n\006LDNULL\020\024\022\t\n\005LDLEN\020\025\022\b\n\004CONV\020\026\022\n\n\006NEWARR\020\027\022\013\n\007LDELEMA\020\030\022\r\n\tCASTCLASS\020\031\022\n\n\006ISINST\020\032\022\007\n\003BOX\020\033\022\f\n\bUNBOXANY\020\034\022\t\n\005UNBOX\020\035\022\r\n\tTRY_CATCH\020\036\022\n\n\006LDLOCA\020\037\022\021\n\rDEFAULT_VALUE\020 \022\007\n\003NOT\020!\022\017\n\013TRY_FINALLY\020\"\022\r\n\tTRY_FAULT\020#\022\023\n\017BLOCK_CONTAINER\020$\022\t\n\005BLOCK\020%\022\025\n\021TRY_CATCH_HANDLER\020&\022\013\n\007RETHROW\020'\022\t\n\005THROW\020(\022\017\n\013DEBUG_BREAK\020)\022\r\n\tCK_FINITE\020*\022\n\n\006CP_BLK\020,\022\n\n\006CP_OBJ\020-\022\007\n\003DUP\020.\022\f\n\bINIT_BLK\020/\022\f\n\bINIT_OBJ\0200\022\n\n\006LDC_I8\0201\022\n\n\006LDC_R4\0202\022\n\n\006LDC_R8\0203\022\n\n\006LD_FLD\0204\022\n\n\006LD_FTN\0205\022\013\n\007LD_SFLD\0206\022\f\n\bLD_TOKEN\0207\022\017\n\013LD_VIRT_FTN\0208\022\r\n\tLOC_ALLOC\0209\022\016\n\nMK_REF_ANY\020:\022\006\n\002NO\020;\022\f\n\bREADONLY\020<\022\020\n\fREF_ANY_TYPE\020=\022\017\n\013REF_ANY_VAL\020>\022\013\n\007SIZE_OF\020?\022\013\n\007ST_SFLD\020@\022\n\n\006SWITCH\020A\022\b\n\004TAIL\020B\022\r\n\tUNALIGNED\020C\022\f\n\bVOLATILE\020D\022\023\n\017LD_MEMBER_TOKEN\020E\022\021\n\rLD_TYPE_TOKEN\020F\022\022\n\016INVALID_BRANCH\020G\022\021\n\rCALL_INDIRECT\020H\"\231\001\n\027IlBinaryNumericOperator\022\017\n\013NONE_BINARY\020\000\022\007\n\003Add\020\001\022\007\n\003Sub\020\002\022\007\n\003Mul\020\003\022\007\n\003Div\020\004\022\007\n\003Rem\020\005\022\n\n\006BitAnd\020\006\022\t\n\005BitOr\020\007\022\n\n\006BitXor\020\b\022\r\n\tShiftLeft\020\t\022\016\n\nShiftRight\020\n\"1\n\006IlSign\022\r\n\tNONE_SIGN\020\000\022\n\n\006Signed\020\001\022\f\n\bUnsigned\020\002\"\213\001\n\020IlComparisonKind\022\r\n\tNONE_KIND\020\000\022\f\n\bEquality\020\001\022\016\n\nInequality\020\002\022\f\n\bLessThan\020\003\022\023\n\017LessThanOrEqual\020\004\022\017\n\013GreaterThan\020\005\022\026\n\022GreaterThanOrEqual\020\006\"\342\001\n\020IlConversionKind\022\023\n\017NONE_CONVERSION\020\000\022\013\n\007Invalid\020\001\022\007\n\003Nop\020\002\022\016\n\nIntToFloat\020\003\022\016\n\nFloatToInt\020\004\022\030\n\024FloatPrecisionChange\020\005\022\016\n\nSignExtend\020\006\022\016\n\nZeroExtend\020\007\022\f\n\bTruncate\020\b\022\022\n\016StopGCTracking\020\t\022\023\n\017StartGCTracking\020\n\022\022\n\016ObjectInterior\020\013\"\216\001\n\013IlStackType\022\023\n\017NONE_STACK_TYPE\020\000\022\021\n\rUnknown_STACK\020\001\022\f\n\bI4_STACK\020\002\022\013\n\007I_STACK\020\003\022\f\n\bI8_STACK\020\004\022\006\n\002F4\020\005\022\006\n\002F8\020\006\022\005\n\001O\020\007\022\r\n\tRef_STACK\020\b\022\b\n\004Void\020\t\"\257\001\n\017IlPrimitiveType\022\027\n\023NONE_PRIMITIVE_TYPE\020\000\022\b\n\004None\020\001\022\006\n\002I1\020\002\022\006\n\002I2\020\003\022\006\n\002I4\020\004\022\006\n\002I8\020\005\022\006\n\002R4\020\006\022\006\n\002R8\020\007\022\006\n\002U1\020\b\022\006\n\002U2\020\t\022\006\n\002U4\020\n\022\006\n\002U8\020\013\022\005\n\001I\020\f\022\005\n\001U\020\r\022\007\n\003Ref\020\016\022\005\n\001R\020\017\022\013\n\007Unknown\020\020\"\314\003\n\rIlVariableMsg\022\035\n\004type\030\001 \001(\0132\017.TypeDefinition\022\f\n\004name\030\002 \001(\t\022\031\n\021has_initial_value\030\003 \001(\b\0224\n\rvariable_kind\030\004 \001(\0162\035.IlVariableMsg.IlVariableKind\"\274\002\n\016IlVariableKind\022\b\n\004NONE\020\000\022\t\n\005LOCAL\020\001\022\020\n\fPINNED_LOCAL\020\002\022\027\n\023PINNED_REGION_LOCAL\020\003\022\017\n\013USING_LOCAL\020\004\022\021\n\rFOREACH_LOCAL\020\005\022\026\n\022INITIALIZER_TARGET\020\006\022\r\n\tPARAMETER\020\007\022\030\n\024EXCEPTION_STACK_SLOT\020\b\022\023\n\017EXCEPTION_LOCAL\020\t\022\r\n\tSTACKSLOT\020\n\022\022\n\016NAMED_ARGUMENT\020\013\022\027\n\023DISPLAY_CLASS_LOCAL\020\f\022\021\n\rPATTERN_LOCAL\020\r\022!\n\035DECONSTRUCTION_INIT_TEMPORARY\020\016\"\226\001\n\024IlTryCatchHandlerMsg\022\"\n\004body\030\001 \001(\0132\024.IlBlockContainerMsg\022 \n\bvariable\030\002 \001(\0132\016.IlVariableMsg\022$\n\006filter\030\003 \001(\0132\024.IlBlockContainerMsg\022\022\n\nhas_filter\030\004 \001(\b\"L\n\022IlSwitchSectionMsg\022\r\n\005label\030\001 \001(\003\022'\n\ftarget_instr\030\002 \001(\0132\021.IlInstructionMsgBQ\n\021soot.dotnet.protoB\023ProtoIlInstructions\252\002&Soot.Dotnet.Decompiler.Models.Protobufb\006proto3"
        };
        descriptor = com.google.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.protobuf.Descriptors.FileDescriptor[] {
            ProtoAssemblyAllTypes.getDescriptor()
        });
        internal_static_IlFunctionMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_IlFunctionMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlFunctionMsg_descriptor, new String[] {
            "Body", "Variables"
        });
        internal_static_IlBlockContainerMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(1);
        internal_static_IlBlockContainerMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlBlockContainerMsg_descriptor, new String[] {
            "Blocks"
        });
        internal_static_IlBlock_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(2);
        internal_static_IlBlock_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlBlock_descriptor, new String[] {
            "ListOfIlInstructions", "BlockName"
        });
        internal_static_IlInstructionMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(3);
        internal_static_IlInstructionMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlInstructionMsg_descriptor, new String[] {
            "OpCode", "Method", "Arguments", "ValueInstruction", "ValueConstantString", "ValueConstantInt32", "ValueConstantInt64", "ValueConstantFloat", "ValueConstantDouble", "Target", 
            "Type", "Field", "Variable", "Operator", "Sign", "Left", "Right", "TargetLabel", "ComparisonKind", "Condition", 
            "TrueInst", "FalseInst", "Array", "ConversionKind", "InputType", "TargetType", "Argument", "ResultType", "Indices", "TryBlock", 
            "Handlers", "FinallyBlock", "FaultBlock", "Body", "KeyInstr", "DefaultInst", "SwitchSections"
        });
        internal_static_IlVariableMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(4);
        internal_static_IlVariableMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlVariableMsg_descriptor, new String[] {
            "Type", "Name", "HasInitialValue", "VariableKind"
        });
        internal_static_IlTryCatchHandlerMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(5);
        internal_static_IlTryCatchHandlerMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlTryCatchHandlerMsg_descriptor, new String[] {
            "Body", "Variable", "Filter", "HasFilter"
        });
        internal_static_IlSwitchSectionMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(6);
        internal_static_IlSwitchSectionMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_IlSwitchSectionMsg_descriptor, new String[] {
            "Label", "TargetInstr"
        });
        ProtoAssemblyAllTypes.getDescriptor();
    }














}
