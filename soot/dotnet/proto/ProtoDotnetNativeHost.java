// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoDotnetNativeHost.java

package soot.dotnet.proto;

import com.google.protobuf.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class ProtoDotnetNativeHost
{
    public static final class AnalyzerParamsMsg extends GeneratedMessageV3
        implements AnalyzerParamsMsgOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements AnalyzerParamsMsgOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoDotnetNativeHost.internal_static_AnalyzerParamsMsg_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoDotnetNativeHost.internal_static_AnalyzerParamsMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoDotnetNativeHost$AnalyzerParamsMsg, soot/dotnet/proto/ProtoDotnetNativeHost$AnalyzerParamsMsg$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!eventAccessorType_);
            }

            public Builder clear()
            {
                super.clear();
                analyzerMethodCall_ = 0;
                assemblyFileAbsolutePath_ = "";
                typeReflectionName_ = "";
                methodName_ = "";
                methodNameSuffix_ = "";
                methodPeToken_ = 0;
                propertyName_ = "";
                propertyIsSetter_ = false;
                eventName_ = "";
                eventAccessorType_ = 0;
                debugMode_ = false;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoDotnetNativeHost.internal_static_AnalyzerParamsMsg_descriptor;
            }

            public AnalyzerParamsMsg getDefaultInstanceForType()
            {
                return AnalyzerParamsMsg.getDefaultInstance();
            }

            public AnalyzerParamsMsg build()
            {
                AnalyzerParamsMsg result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public AnalyzerParamsMsg buildPartial()
            {
                AnalyzerParamsMsg result = new AnalyzerParamsMsg(this);
                result.analyzerMethodCall_ = analyzerMethodCall_;
                result.assemblyFileAbsolutePath_ = assemblyFileAbsolutePath_;
                result.typeReflectionName_ = typeReflectionName_;
                result.methodName_ = methodName_;
                result.methodNameSuffix_ = methodNameSuffix_;
                result.methodPeToken_ = methodPeToken_;
                result.propertyName_ = propertyName_;
                result.propertyIsSetter_ = propertyIsSetter_;
                result.eventName_ = eventName_;
                result.eventAccessorType_ = eventAccessorType_;
                result.debugMode_ = debugMode_;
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
                if(other instanceof AnalyzerParamsMsg)
                {
                    return mergeFrom((AnalyzerParamsMsg)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(AnalyzerParamsMsg other)
            {
                if(other == AnalyzerParamsMsg.getDefaultInstance())
                    return this;
                if(other.analyzerMethodCall_ != 0)
                    setAnalyzerMethodCallValue(other.getAnalyzerMethodCallValue());
                if(!other.getAssemblyFileAbsolutePath().isEmpty())
                {
                    assemblyFileAbsolutePath_ = other.assemblyFileAbsolutePath_;
                    onChanged();
                }
                if(!other.getTypeReflectionName().isEmpty())
                {
                    typeReflectionName_ = other.typeReflectionName_;
                    onChanged();
                }
                if(!other.getMethodName().isEmpty())
                {
                    methodName_ = other.methodName_;
                    onChanged();
                }
                if(!other.getMethodNameSuffix().isEmpty())
                {
                    methodNameSuffix_ = other.methodNameSuffix_;
                    onChanged();
                }
                if(other.getMethodPeToken() != 0)
                    setMethodPeToken(other.getMethodPeToken());
                if(!other.getPropertyName().isEmpty())
                {
                    propertyName_ = other.propertyName_;
                    onChanged();
                }
                if(other.getPropertyIsSetter())
                    setPropertyIsSetter(other.getPropertyIsSetter());
                if(!other.getEventName().isEmpty())
                {
                    eventName_ = other.eventName_;
                    onChanged();
                }
                if(other.eventAccessorType_ != 0)
                    setEventAccessorTypeValue(other.getEventAccessorTypeValue());
                if(other.getDebugMode())
                    setDebugMode(other.getDebugMode());
                mergeUnknownFields(((ProtoDotnetNativeHost) (other)).access$100);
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
                AnalyzerParamsMsg parsedMessage = null;
                try
                {
                    parsedMessage = (AnalyzerParamsMsg)AnalyzerParamsMsg.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (AnalyzerParamsMsg)e.getUnfinishedMessage();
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

            public int getAnalyzerMethodCallValue()
            {
                return analyzerMethodCall_;
            }

            public Builder setAnalyzerMethodCallValue(int value)
            {
                analyzerMethodCall_ = value;
                onChanged();
                return this;
            }

            public AnalyzerMethodCall getAnalyzerMethodCall()
            {
                AnalyzerMethodCall result = AnalyzerMethodCall.valueOf(analyzerMethodCall_);
                return result != null ? result : AnalyzerMethodCall.UNRECOGNIZED;
            }

            public Builder setAnalyzerMethodCall(AnalyzerMethodCall value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    analyzerMethodCall_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearAnalyzerMethodCall()
            {
                analyzerMethodCall_ = 0;
                onChanged();
                return this;
            }

            public String getAssemblyFileAbsolutePath()
            {
                Object ref = assemblyFileAbsolutePath_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    assemblyFileAbsolutePath_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getAssemblyFileAbsolutePathBytes()
            {
                Object ref = assemblyFileAbsolutePath_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    assemblyFileAbsolutePath_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setAssemblyFileAbsolutePath(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    assemblyFileAbsolutePath_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearAssemblyFileAbsolutePath()
            {
                assemblyFileAbsolutePath_ = AnalyzerParamsMsg.getDefaultInstance().getAssemblyFileAbsolutePath();
                onChanged();
                return this;
            }

            public Builder setAssemblyFileAbsolutePathBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AnalyzerParamsMsg.checkByteStringIsUtf8(value);
                    assemblyFileAbsolutePath_ = value;
                    onChanged();
                    return this;
                }
            }

            public String getTypeReflectionName()
            {
                Object ref = typeReflectionName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    typeReflectionName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getTypeReflectionNameBytes()
            {
                Object ref = typeReflectionName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    typeReflectionName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setTypeReflectionName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    typeReflectionName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearTypeReflectionName()
            {
                typeReflectionName_ = AnalyzerParamsMsg.getDefaultInstance().getTypeReflectionName();
                onChanged();
                return this;
            }

            public Builder setTypeReflectionNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AnalyzerParamsMsg.checkByteStringIsUtf8(value);
                    typeReflectionName_ = value;
                    onChanged();
                    return this;
                }
            }

            public String getMethodName()
            {
                Object ref = methodName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    methodName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getMethodNameBytes()
            {
                Object ref = methodName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    methodName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setMethodName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    methodName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearMethodName()
            {
                methodName_ = AnalyzerParamsMsg.getDefaultInstance().getMethodName();
                onChanged();
                return this;
            }

            public Builder setMethodNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AnalyzerParamsMsg.checkByteStringIsUtf8(value);
                    methodName_ = value;
                    onChanged();
                    return this;
                }
            }

            public String getMethodNameSuffix()
            {
                Object ref = methodNameSuffix_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    methodNameSuffix_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getMethodNameSuffixBytes()
            {
                Object ref = methodNameSuffix_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    methodNameSuffix_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setMethodNameSuffix(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    methodNameSuffix_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearMethodNameSuffix()
            {
                methodNameSuffix_ = AnalyzerParamsMsg.getDefaultInstance().getMethodNameSuffix();
                onChanged();
                return this;
            }

            public Builder setMethodNameSuffixBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AnalyzerParamsMsg.checkByteStringIsUtf8(value);
                    methodNameSuffix_ = value;
                    onChanged();
                    return this;
                }
            }

            public int getMethodPeToken()
            {
                return methodPeToken_;
            }

            public Builder setMethodPeToken(int value)
            {
                methodPeToken_ = value;
                onChanged();
                return this;
            }

            public Builder clearMethodPeToken()
            {
                methodPeToken_ = 0;
                onChanged();
                return this;
            }

            public String getPropertyName()
            {
                Object ref = propertyName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    propertyName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getPropertyNameBytes()
            {
                Object ref = propertyName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    propertyName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setPropertyName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    propertyName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearPropertyName()
            {
                propertyName_ = AnalyzerParamsMsg.getDefaultInstance().getPropertyName();
                onChanged();
                return this;
            }

            public Builder setPropertyNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AnalyzerParamsMsg.checkByteStringIsUtf8(value);
                    propertyName_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean getPropertyIsSetter()
            {
                return propertyIsSetter_;
            }

            public Builder setPropertyIsSetter(boolean value)
            {
                propertyIsSetter_ = value;
                onChanged();
                return this;
            }

            public Builder clearPropertyIsSetter()
            {
                propertyIsSetter_ = false;
                onChanged();
                return this;
            }

            public String getEventName()
            {
                Object ref = eventName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    eventName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getEventNameBytes()
            {
                Object ref = eventName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    eventName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setEventName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    eventName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearEventName()
            {
                eventName_ = AnalyzerParamsMsg.getDefaultInstance().getEventName();
                onChanged();
                return this;
            }

            public Builder setEventNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AnalyzerParamsMsg.checkByteStringIsUtf8(value);
                    eventName_ = value;
                    onChanged();
                    return this;
                }
            }

            public int getEventAccessorTypeValue()
            {
                return eventAccessorType_;
            }

            public Builder setEventAccessorTypeValue(int value)
            {
                eventAccessorType_ = value;
                onChanged();
                return this;
            }

            public EventAccessorType getEventAccessorType()
            {
                EventAccessorType result = EventAccessorType.valueOf(eventAccessorType_);
                return result != null ? result : EventAccessorType.UNRECOGNIZED;
            }

            public Builder setEventAccessorType(EventAccessorType value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    eventAccessorType_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearEventAccessorType()
            {
                eventAccessorType_ = 0;
                onChanged();
                return this;
            }

            public boolean getDebugMode()
            {
                return debugMode_;
            }

            public Builder setDebugMode(boolean value)
            {
                debugMode_ = value;
                onChanged();
                return this;
            }

            public Builder clearDebugMode()
            {
                debugMode_ = false;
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

            private int analyzerMethodCall_;
            private Object assemblyFileAbsolutePath_;
            private Object typeReflectionName_;
            private Object methodName_;
            private Object methodNameSuffix_;
            private int methodPeToken_;
            private Object propertyName_;
            private boolean propertyIsSetter_;
            private Object eventName_;
            private int eventAccessorType_;
            private boolean debugMode_;

            private Builder()
            {
                analyzerMethodCall_ = 0;
                assemblyFileAbsolutePath_ = "";
                typeReflectionName_ = "";
                methodName_ = "";
                methodNameSuffix_ = "";
                propertyName_ = "";
                eventName_ = "";
                eventAccessorType_ = 0;
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                analyzerMethodCall_ = 0;
                assemblyFileAbsolutePath_ = "";
                typeReflectionName_ = "";
                methodName_ = "";
                methodNameSuffix_ = "";
                propertyName_ = "";
                eventName_ = "";
                eventAccessorType_ = 0;
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new AnalyzerParamsMsg();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoDotnetNativeHost.internal_static_AnalyzerParamsMsg_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoDotnetNativeHost.internal_static_AnalyzerParamsMsg_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoDotnetNativeHost$AnalyzerParamsMsg, soot/dotnet/proto/ProtoDotnetNativeHost$AnalyzerParamsMsg$Builder);
        }

        public int getAnalyzerMethodCallValue()
        {
            return analyzerMethodCall_;
        }

        public AnalyzerMethodCall getAnalyzerMethodCall()
        {
            AnalyzerMethodCall result = AnalyzerMethodCall.valueOf(analyzerMethodCall_);
            return result != null ? result : AnalyzerMethodCall.UNRECOGNIZED;
        }

        public String getAssemblyFileAbsolutePath()
        {
            Object ref = assemblyFileAbsolutePath_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                assemblyFileAbsolutePath_ = s;
                return s;
            }
        }

        public ByteString getAssemblyFileAbsolutePathBytes()
        {
            Object ref = assemblyFileAbsolutePath_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                assemblyFileAbsolutePath_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public String getTypeReflectionName()
        {
            Object ref = typeReflectionName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                typeReflectionName_ = s;
                return s;
            }
        }

        public ByteString getTypeReflectionNameBytes()
        {
            Object ref = typeReflectionName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                typeReflectionName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public String getMethodName()
        {
            Object ref = methodName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                methodName_ = s;
                return s;
            }
        }

        public ByteString getMethodNameBytes()
        {
            Object ref = methodName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                methodName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public String getMethodNameSuffix()
        {
            Object ref = methodNameSuffix_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                methodNameSuffix_ = s;
                return s;
            }
        }

        public ByteString getMethodNameSuffixBytes()
        {
            Object ref = methodNameSuffix_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                methodNameSuffix_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public int getMethodPeToken()
        {
            return methodPeToken_;
        }

        public String getPropertyName()
        {
            Object ref = propertyName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                propertyName_ = s;
                return s;
            }
        }

        public ByteString getPropertyNameBytes()
        {
            Object ref = propertyName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                propertyName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean getPropertyIsSetter()
        {
            return propertyIsSetter_;
        }

        public String getEventName()
        {
            Object ref = eventName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                eventName_ = s;
                return s;
            }
        }

        public ByteString getEventNameBytes()
        {
            Object ref = eventName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                eventName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public int getEventAccessorTypeValue()
        {
            return eventAccessorType_;
        }

        public EventAccessorType getEventAccessorType()
        {
            EventAccessorType result = EventAccessorType.valueOf(eventAccessorType_);
            return result != null ? result : EventAccessorType.UNRECOGNIZED;
        }

        public boolean getDebugMode()
        {
            return debugMode_;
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
            if(analyzerMethodCall_ != AnalyzerMethodCall.NO_CALL.getNumber())
                output.writeEnum(1, analyzerMethodCall_);
            if(!getAssemblyFileAbsolutePathBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, assemblyFileAbsolutePath_);
            if(!getTypeReflectionNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 3, typeReflectionName_);
            if(!getMethodNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 4, methodName_);
            if(!getPropertyNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 6, propertyName_);
            if(propertyIsSetter_)
                output.writeBool(7, propertyIsSetter_);
            if(!getEventNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 8, eventName_);
            if(eventAccessorType_ != EventAccessorType.NO_EVENT_METHOD.getNumber())
                output.writeEnum(9, eventAccessorType_);
            if(debugMode_)
                output.writeBool(10, debugMode_);
            if(!getMethodNameSuffixBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 11, methodNameSuffix_);
            if(methodPeToken_ != 0)
                output.writeInt32(12, methodPeToken_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(analyzerMethodCall_ != AnalyzerMethodCall.NO_CALL.getNumber())
                size += CodedOutputStream.computeEnumSize(1, analyzerMethodCall_);
            if(!getAssemblyFileAbsolutePathBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, assemblyFileAbsolutePath_);
            if(!getTypeReflectionNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(3, typeReflectionName_);
            if(!getMethodNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(4, methodName_);
            if(!getPropertyNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(6, propertyName_);
            if(propertyIsSetter_)
                size += CodedOutputStream.computeBoolSize(7, propertyIsSetter_);
            if(!getEventNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(8, eventName_);
            if(eventAccessorType_ != EventAccessorType.NO_EVENT_METHOD.getNumber())
                size += CodedOutputStream.computeEnumSize(9, eventAccessorType_);
            if(debugMode_)
                size += CodedOutputStream.computeBoolSize(10, debugMode_);
            if(!getMethodNameSuffixBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(11, methodNameSuffix_);
            if(methodPeToken_ != 0)
                size += CodedOutputStream.computeInt32Size(12, methodPeToken_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof AnalyzerParamsMsg))
                return super.equals(obj);
            AnalyzerParamsMsg other = (AnalyzerParamsMsg)obj;
            if(analyzerMethodCall_ != other.analyzerMethodCall_ || !getAssemblyFileAbsolutePath().equals(other.getAssemblyFileAbsolutePath()) || !getTypeReflectionName().equals(other.getTypeReflectionName()) || !getMethodName().equals(other.getMethodName()))
                return false;
            if(!getMethodNameSuffix().equals(other.getMethodNameSuffix()) || getMethodPeToken() != other.getMethodPeToken() || !getPropertyName().equals(other.getPropertyName()) || getPropertyIsSetter() != other.getPropertyIsSetter())
                return false;
            return getEventName().equals(other.getEventName()) && eventAccessorType_ == other.eventAccessorType_ && getDebugMode() == other.getDebugMode() && unknownFields.equals(other.unknownFields);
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
                hash = 53 * hash + analyzerMethodCall_;
                hash = 37 * hash + 2;
                hash = 53 * hash + getAssemblyFileAbsolutePath().hashCode();
                hash = 37 * hash + 3;
                hash = 53 * hash + getTypeReflectionName().hashCode();
                hash = 37 * hash + 4;
                hash = 53 * hash + getMethodName().hashCode();
                hash = 37 * hash + 11;
                hash = 53 * hash + getMethodNameSuffix().hashCode();
                hash = 37 * hash + 12;
                hash = 53 * hash + getMethodPeToken();
                hash = 37 * hash + 6;
                hash = 53 * hash + getPropertyName().hashCode();
                hash = 37 * hash + 7;
                hash = 53 * hash + Internal.hashBoolean(getPropertyIsSetter());
                hash = 37 * hash + 8;
                hash = 53 * hash + getEventName().hashCode();
                hash = 37 * hash + 9;
                hash = 53 * hash + eventAccessorType_;
                hash = 37 * hash + 10;
                hash = 53 * hash + Internal.hashBoolean(getDebugMode());
                hash = 29 * hash + unknownFields.hashCode();
                memoizedHashCode = hash;
                return hash;
            }
        }

        public static AnalyzerParamsMsg parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (AnalyzerParamsMsg)PARSER.parseFrom(data);
        }

        public static AnalyzerParamsMsg parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AnalyzerParamsMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AnalyzerParamsMsg parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (AnalyzerParamsMsg)PARSER.parseFrom(data);
        }

        public static AnalyzerParamsMsg parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AnalyzerParamsMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AnalyzerParamsMsg parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (AnalyzerParamsMsg)PARSER.parseFrom(data);
        }

        public static AnalyzerParamsMsg parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AnalyzerParamsMsg)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AnalyzerParamsMsg parseFrom(InputStream input)
            throws IOException
        {
            return (AnalyzerParamsMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AnalyzerParamsMsg parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AnalyzerParamsMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static AnalyzerParamsMsg parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (AnalyzerParamsMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static AnalyzerParamsMsg parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AnalyzerParamsMsg)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static AnalyzerParamsMsg parseFrom(CodedInputStream input)
            throws IOException
        {
            return (AnalyzerParamsMsg)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AnalyzerParamsMsg parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AnalyzerParamsMsg)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AnalyzerParamsMsg prototype)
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

        public static AnalyzerParamsMsg getDefaultInstance()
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

        public AnalyzerParamsMsg getDefaultInstanceForType()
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
        public static final int ANALYZER_METHOD_CALL_FIELD_NUMBER = 1;
        private int analyzerMethodCall_;
        public static final int ASSEMBLY_FILE_ABSOLUTE_PATH_FIELD_NUMBER = 2;
        private volatile Object assemblyFileAbsolutePath_;
        public static final int TYPE_REFLECTION_NAME_FIELD_NUMBER = 3;
        private volatile Object typeReflectionName_;
        public static final int METHOD_NAME_FIELD_NUMBER = 4;
        private volatile Object methodName_;
        public static final int METHOD_NAME_SUFFIX_FIELD_NUMBER = 11;
        private volatile Object methodNameSuffix_;
        public static final int METHOD_PE_TOKEN_FIELD_NUMBER = 12;
        private int methodPeToken_;
        public static final int PROPERTY_NAME_FIELD_NUMBER = 6;
        private volatile Object propertyName_;
        public static final int PROPERTY_IS_SETTER_FIELD_NUMBER = 7;
        private boolean propertyIsSetter_;
        public static final int EVENT_NAME_FIELD_NUMBER = 8;
        private volatile Object eventName_;
        public static final int EVENT_ACCESSOR_TYPE_FIELD_NUMBER = 9;
        private int eventAccessorType_;
        public static final int DEBUG_MODE_FIELD_NUMBER = 10;
        private boolean debugMode_;
        private byte memoizedIsInitialized;
        private static final AnalyzerParamsMsg DEFAULT_INSTANCE = new AnalyzerParamsMsg();
        private static final Parser PARSER = new AbstractParser() {

            public AnalyzerParamsMsg parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new AnalyzerParamsMsg(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;






























        private AnalyzerParamsMsg(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private AnalyzerParamsMsg()
        {
            memoizedIsInitialized = -1;
            analyzerMethodCall_ = 0;
            assemblyFileAbsolutePath_ = "";
            typeReflectionName_ = "";
            methodName_ = "";
            methodNameSuffix_ = "";
            propertyName_ = "";
            eventName_ = "";
            eventAccessorType_ = 0;
        }

        private AnalyzerParamsMsg(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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

                    case 8: // '\b'
                    {
                        int rawValue = input.readEnum();
                        analyzerMethodCall_ = rawValue;
                        break;
                    }

                    case 18: // '\022'
                    {
                        String s = input.readStringRequireUtf8();
                        assemblyFileAbsolutePath_ = s;
                        break;
                    }

                    case 26: // '\032'
                    {
                        String s = input.readStringRequireUtf8();
                        typeReflectionName_ = s;
                        break;
                    }

                    case 34: // '"'
                    {
                        String s = input.readStringRequireUtf8();
                        methodName_ = s;
                        break;
                    }

                    case 50: // '2'
                    {
                        String s = input.readStringRequireUtf8();
                        propertyName_ = s;
                        break;
                    }

                    case 56: // '8'
                    {
                        propertyIsSetter_ = input.readBool();
                        break;
                    }

                    case 66: // 'B'
                    {
                        String s = input.readStringRequireUtf8();
                        eventName_ = s;
                        break;
                    }

                    case 72: // 'H'
                    {
                        int rawValue = input.readEnum();
                        eventAccessorType_ = rawValue;
                        break;
                    }

                    case 80: // 'P'
                    {
                        debugMode_ = input.readBool();
                        break;
                    }

                    case 90: // 'Z'
                    {
                        String s = input.readStringRequireUtf8();
                        methodNameSuffix_ = s;
                        break;
                    }

                    case 96: // '`'
                    {
                        methodPeToken_ = input.readInt32();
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
            break MISSING_BLOCK_LABEL_378;
            Exception exception;
            exception;
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface AnalyzerParamsMsgOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getAnalyzerMethodCallValue();

        public abstract AnalyzerMethodCall getAnalyzerMethodCall();

        public abstract String getAssemblyFileAbsolutePath();

        public abstract ByteString getAssemblyFileAbsolutePathBytes();

        public abstract String getTypeReflectionName();

        public abstract ByteString getTypeReflectionNameBytes();

        public abstract String getMethodName();

        public abstract ByteString getMethodNameBytes();

        public abstract String getMethodNameSuffix();

        public abstract ByteString getMethodNameSuffixBytes();

        public abstract int getMethodPeToken();

        public abstract String getPropertyName();

        public abstract ByteString getPropertyNameBytes();

        public abstract boolean getPropertyIsSetter();

        public abstract String getEventName();

        public abstract ByteString getEventNameBytes();

        public abstract int getEventAccessorTypeValue();

        public abstract EventAccessorType getEventAccessorType();

        public abstract boolean getDebugMode();
    }

    public static final class EventAccessorType extends Enum
        implements ProtocolMessageEnum
    {

        public static EventAccessorType[] values()
        {
            return (EventAccessorType[])$VALUES.clone();
        }

        public static EventAccessorType valueOf(String name)
        {
            return (EventAccessorType)Enum.valueOf(soot/dotnet/proto/ProtoDotnetNativeHost$EventAccessorType, name);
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

        public static EventAccessorType valueOf(int value)
        {
            return forNumber(value);
        }

        public static EventAccessorType forNumber(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return NO_EVENT_METHOD;

            case 1: // '\001'
                return ADD_ACCESSOR;

            case 2: // '\002'
                return INVOKE_ACCESSOR;

            case 3: // '\003'
                return REMOVE_ACCESSOR;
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
            return (com.google.protobuf.Descriptors.EnumDescriptor)ProtoDotnetNativeHost.getDescriptor().getEnumTypes().get(1);
        }

        public static EventAccessorType valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            if(desc.getIndex() == -1)
                return UNRECOGNIZED;
            else
                return VALUES[desc.getIndex()];
        }

        public static final EventAccessorType NO_EVENT_METHOD;
        public static final EventAccessorType ADD_ACCESSOR;
        public static final EventAccessorType INVOKE_ACCESSOR;
        public static final EventAccessorType REMOVE_ACCESSOR;
        public static final EventAccessorType UNRECOGNIZED;
        public static final int NO_EVENT_METHOD_VALUE = 0;
        public static final int ADD_ACCESSOR_VALUE = 1;
        public static final int INVOKE_ACCESSOR_VALUE = 2;
        public static final int REMOVE_ACCESSOR_VALUE = 3;
        private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

            public EventAccessorType findValueByNumber(int number)
            {
                return EventAccessorType.forNumber(number);
            }

            public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final EventAccessorType VALUES[] = values();
        private final int value;
        private static final EventAccessorType $VALUES[];

        static 
        {
            NO_EVENT_METHOD = new EventAccessorType("NO_EVENT_METHOD", 0, 0);
            ADD_ACCESSOR = new EventAccessorType("ADD_ACCESSOR", 1, 1);
            INVOKE_ACCESSOR = new EventAccessorType("INVOKE_ACCESSOR", 2, 2);
            REMOVE_ACCESSOR = new EventAccessorType("REMOVE_ACCESSOR", 3, 3);
            UNRECOGNIZED = new EventAccessorType("UNRECOGNIZED", 4, -1);
            $VALUES = (new EventAccessorType[] {
                NO_EVENT_METHOD, ADD_ACCESSOR, INVOKE_ACCESSOR, REMOVE_ACCESSOR, UNRECOGNIZED
            });
        }

        private EventAccessorType(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }

    public static final class AnalyzerMethodCall extends Enum
        implements ProtocolMessageEnum
    {

        public static AnalyzerMethodCall[] values()
        {
            return (AnalyzerMethodCall[])$VALUES.clone();
        }

        public static AnalyzerMethodCall valueOf(String name)
        {
            return (AnalyzerMethodCall)Enum.valueOf(soot/dotnet/proto/ProtoDotnetNativeHost$AnalyzerMethodCall, name);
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

        public static AnalyzerMethodCall valueOf(int value)
        {
            return forNumber(value);
        }

        public static AnalyzerMethodCall forNumber(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return NO_CALL;

            case 1: // '\001'
                return GET_ALL_TYPES;

            case 2: // '\002'
                return GET_METHOD_BODY;

            case 3: // '\003'
                return GET_METHOD_BODY_OF_PROPERTY;

            case 4: // '\004'
                return GET_METHOD_BODY_OF_EVENT;

            case 5: // '\005'
                return GET_TYPE_DEF;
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
            return (com.google.protobuf.Descriptors.EnumDescriptor)ProtoDotnetNativeHost.getDescriptor().getEnumTypes().get(0);
        }

        public static AnalyzerMethodCall valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            if(desc.getIndex() == -1)
                return UNRECOGNIZED;
            else
                return VALUES[desc.getIndex()];
        }

        public static final AnalyzerMethodCall NO_CALL;
        public static final AnalyzerMethodCall GET_ALL_TYPES;
        public static final AnalyzerMethodCall GET_METHOD_BODY;
        public static final AnalyzerMethodCall GET_METHOD_BODY_OF_PROPERTY;
        public static final AnalyzerMethodCall GET_METHOD_BODY_OF_EVENT;
        public static final AnalyzerMethodCall GET_TYPE_DEF;
        public static final AnalyzerMethodCall UNRECOGNIZED;
        public static final int NO_CALL_VALUE = 0;
        public static final int GET_ALL_TYPES_VALUE = 1;
        public static final int GET_METHOD_BODY_VALUE = 2;
        public static final int GET_METHOD_BODY_OF_PROPERTY_VALUE = 3;
        public static final int GET_METHOD_BODY_OF_EVENT_VALUE = 4;
        public static final int GET_TYPE_DEF_VALUE = 5;
        private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

            public AnalyzerMethodCall findValueByNumber(int number)
            {
                return AnalyzerMethodCall.forNumber(number);
            }

            public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final AnalyzerMethodCall VALUES[] = values();
        private final int value;
        private static final AnalyzerMethodCall $VALUES[];

        static 
        {
            NO_CALL = new AnalyzerMethodCall("NO_CALL", 0, 0);
            GET_ALL_TYPES = new AnalyzerMethodCall("GET_ALL_TYPES", 1, 1);
            GET_METHOD_BODY = new AnalyzerMethodCall("GET_METHOD_BODY", 2, 2);
            GET_METHOD_BODY_OF_PROPERTY = new AnalyzerMethodCall("GET_METHOD_BODY_OF_PROPERTY", 3, 3);
            GET_METHOD_BODY_OF_EVENT = new AnalyzerMethodCall("GET_METHOD_BODY_OF_EVENT", 4, 4);
            GET_TYPE_DEF = new AnalyzerMethodCall("GET_TYPE_DEF", 5, 5);
            UNRECOGNIZED = new AnalyzerMethodCall("UNRECOGNIZED", 6, -1);
            $VALUES = (new AnalyzerMethodCall[] {
                NO_CALL, GET_ALL_TYPES, GET_METHOD_BODY, GET_METHOD_BODY_OF_PROPERTY, GET_METHOD_BODY_OF_EVENT, GET_TYPE_DEF, UNRECOGNIZED
            });
        }

        private AnalyzerMethodCall(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }


    private ProtoDotnetNativeHost()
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

    private static final com.google.protobuf.Descriptors.Descriptor internal_static_AnalyzerParamsMsg_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_AnalyzerParamsMsg_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n\026DotnetNativeHost.proto\"\337\002\n\021AnalyzerParamsMsg\0221\n\024analyzer_method_call\030\001 \001(\0162\023.AnalyzerMethodCall\022#\n\033assembly_file_absolute_path\030\002 \001(\t\022\034\n\024type_reflection_name\030\003 \001(\t\022\023\n\013method_name\030\004 \001(\t\022\032\n\022method_name_suffix\030\013 \001(\t\022\027\n\017method_pe_token\030\f \001(\005\022\025\n\rproperty_name\030\006 \001(\t\022\032\n\022property_is_setter\030\007 \001(\b\022\022\n\nevent_name\030\b \001(\t\022/\n\023event_accessor_type\030\t \001(\0162\022.EventAccessorType\022\022\n\ndebug_mode\030\n \001(\b*\232\001\n\022AnalyzerMethodCall\022\013\n\007NO_CALL\020\000\022\021\n\rGET_ALL_TYPES\020\001\022\023\n\017GET_METHOD_BODY\020\002\022\037\n\033GET_METHOD_BODY_OF_PROPERTY\020\003\022\034\n\030GET_METHOD_BODY_OF_EVENT\020\004\022\020\n\fGET_TYPE_DEF\020\005*d\n\021EventAccessorType\022\023\n\017NO_EVENT_METHOD\020\000\022\020\n\fADD_ACCESSOR\020\001\022\023\n\017INVOKE_ACCESSOR\020\002\022\023\n\017REMOVE_ACCESSOR\020\003BS\n\021soot.dotnet.protoB\025ProtoDotnetNativeHost\252\002&Soot.Dotnet.Decompiler.Models.Protobufb\006proto3"
        };
        descriptor = com.google.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.protobuf.Descriptors.FileDescriptor[0]);
        internal_static_AnalyzerParamsMsg_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_AnalyzerParamsMsg_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_AnalyzerParamsMsg_descriptor, new String[] {
            "AnalyzerMethodCall", "AssemblyFileAbsolutePath", "TypeReflectionName", "MethodName", "MethodNameSuffix", "MethodPeToken", "PropertyName", "PropertyIsSetter", "EventName", "EventAccessorType", 
            "DebugMode"
        });
    }


}
