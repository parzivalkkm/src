// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoAssemblyAllTypes.java

package soot.dotnet.proto;

import com.google.protobuf.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

public final class ProtoAssemblyAllTypes
{
    public static final class EventDefinition extends GeneratedMessageV3
        implements EventDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements EventDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_EventDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_EventDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$EventDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$EventDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!com.google.protobuf.GeneratedMessageV3.Builder.clear);
            }

            public Builder clear()
            {
                super.clear();
                accessibility_ = 0;
                if(addAccessorMethodBuilder_ == null)
                {
                    addAccessorMethod_ = null;
                } else
                {
                    addAccessorMethod_ = null;
                    addAccessorMethodBuilder_ = null;
                }
                canAdd_ = false;
                canInvoke_ = false;
                canRemove_ = false;
                fullName_ = "";
                if(invokeAccessorMethodBuilder_ == null)
                {
                    invokeAccessorMethod_ = null;
                } else
                {
                    invokeAccessorMethod_ = null;
                    invokeAccessorMethodBuilder_ = null;
                }
                name_ = "";
                if(removeAccessorMethodBuilder_ == null)
                {
                    removeAccessorMethod_ = null;
                } else
                {
                    removeAccessorMethod_ = null;
                    removeAccessorMethodBuilder_ = null;
                }
                peToken_ = 0;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_EventDefinition_descriptor;
            }

            public EventDefinition getDefaultInstanceForType()
            {
                return EventDefinition.getDefaultInstance();
            }

            public EventDefinition build()
            {
                EventDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public EventDefinition buildPartial()
            {
                EventDefinition result = new EventDefinition(this);
                result.accessibility_ = accessibility_;
                if(addAccessorMethodBuilder_ == null)
                    result.addAccessorMethod_ = addAccessorMethod_;
                else
                    result.addAccessorMethod_ = (MethodDefinition)addAccessorMethodBuilder_.build();
                result.canAdd_ = canAdd_;
                result.canInvoke_ = canInvoke_;
                result.canRemove_ = canRemove_;
                result.fullName_ = fullName_;
                if(invokeAccessorMethodBuilder_ == null)
                    result.invokeAccessorMethod_ = invokeAccessorMethod_;
                else
                    result.invokeAccessorMethod_ = (MethodDefinition)invokeAccessorMethodBuilder_.build();
                result.name_ = name_;
                if(removeAccessorMethodBuilder_ == null)
                    result.removeAccessorMethod_ = removeAccessorMethod_;
                else
                    result.removeAccessorMethod_ = (MethodDefinition)removeAccessorMethodBuilder_.build();
                result.peToken_ = peToken_;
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
                if(other instanceof EventDefinition)
                {
                    return mergeFrom((EventDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(EventDefinition other)
            {
                if(other == EventDefinition.getDefaultInstance())
                    return this;
                if(other.accessibility_ != 0)
                    setAccessibilityValue(other.getAccessibilityValue());
                if(other.hasAddAccessorMethod())
                    mergeAddAccessorMethod(other.getAddAccessorMethod());
                if(other.getCanAdd())
                    setCanAdd(other.getCanAdd());
                if(other.getCanInvoke())
                    setCanInvoke(other.getCanInvoke());
                if(other.getCanRemove())
                    setCanRemove(other.getCanRemove());
                if(!other.getFullName().isEmpty())
                {
                    fullName_ = other.fullName_;
                    onChanged();
                }
                if(other.hasInvokeAccessorMethod())
                    mergeInvokeAccessorMethod(other.getInvokeAccessorMethod());
                if(!other.getName().isEmpty())
                {
                    name_ = other.name_;
                    onChanged();
                }
                if(other.hasRemoveAccessorMethod())
                    mergeRemoveAccessorMethod(other.getRemoveAccessorMethod());
                if(other.getPeToken() != 0)
                    setPeToken(other.getPeToken());
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$20800);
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
                EventDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (EventDefinition)EventDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (EventDefinition)e.getUnfinishedMessage();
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

            public int getAccessibilityValue()
            {
                return accessibility_;
            }

            public Builder setAccessibilityValue(int value)
            {
                accessibility_ = value;
                onChanged();
                return this;
            }

            public Accessibility getAccessibility()
            {
                Accessibility result = Accessibility.valueOf(accessibility_);
                return result != null ? result : Accessibility.UNRECOGNIZED;
            }

            public Builder setAccessibility(Accessibility value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    accessibility_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearAccessibility()
            {
                accessibility_ = 0;
                onChanged();
                return this;
            }

            public boolean hasAddAccessorMethod()
            {
                return addAccessorMethodBuilder_ != null || addAccessorMethod_ != null;
            }

            public MethodDefinition getAddAccessorMethod()
            {
                if(addAccessorMethodBuilder_ == null)
                    return addAccessorMethod_ != null ? addAccessorMethod_ : MethodDefinition.getDefaultInstance();
                else
                    return (MethodDefinition)addAccessorMethodBuilder_.getMessage();
            }

            public Builder setAddAccessorMethod(MethodDefinition value)
            {
                if(addAccessorMethodBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    addAccessorMethod_ = value;
                    onChanged();
                } else
                {
                    addAccessorMethodBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setAddAccessorMethod(MethodDefinition.Builder builderForValue)
            {
                if(addAccessorMethodBuilder_ == null)
                {
                    addAccessorMethod_ = builderForValue.build();
                    onChanged();
                } else
                {
                    addAccessorMethodBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeAddAccessorMethod(MethodDefinition value)
            {
                if(addAccessorMethodBuilder_ == null)
                {
                    if(addAccessorMethod_ != null)
                        addAccessorMethod_ = MethodDefinition.newBuilder(addAccessorMethod_).mergeFrom(value).buildPartial();
                    else
                        addAccessorMethod_ = value;
                    onChanged();
                } else
                {
                    addAccessorMethodBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearAddAccessorMethod()
            {
                if(addAccessorMethodBuilder_ == null)
                {
                    addAccessorMethod_ = null;
                    onChanged();
                } else
                {
                    addAccessorMethod_ = null;
                    addAccessorMethodBuilder_ = null;
                }
                return this;
            }

            public MethodDefinition.Builder getAddAccessorMethodBuilder()
            {
                onChanged();
                return (MethodDefinition.Builder)getAddAccessorMethodFieldBuilder().getBuilder();
            }

            public MethodDefinitionOrBuilder getAddAccessorMethodOrBuilder()
            {
                if(addAccessorMethodBuilder_ != null)
                    return (MethodDefinitionOrBuilder)addAccessorMethodBuilder_.getMessageOrBuilder();
                else
                    return addAccessorMethod_ != null ? addAccessorMethod_ : MethodDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getAddAccessorMethodFieldBuilder()
            {
                if(addAccessorMethodBuilder_ == null)
                {
                    addAccessorMethodBuilder_ = new SingleFieldBuilderV3(getAddAccessorMethod(), getParentForChildren(), isClean());
                    addAccessorMethod_ = null;
                }
                return addAccessorMethodBuilder_;
            }

            public boolean getCanAdd()
            {
                return canAdd_;
            }

            public Builder setCanAdd(boolean value)
            {
                canAdd_ = value;
                onChanged();
                return this;
            }

            public Builder clearCanAdd()
            {
                canAdd_ = false;
                onChanged();
                return this;
            }

            public boolean getCanInvoke()
            {
                return canInvoke_;
            }

            public Builder setCanInvoke(boolean value)
            {
                canInvoke_ = value;
                onChanged();
                return this;
            }

            public Builder clearCanInvoke()
            {
                canInvoke_ = false;
                onChanged();
                return this;
            }

            public boolean getCanRemove()
            {
                return canRemove_;
            }

            public Builder setCanRemove(boolean value)
            {
                canRemove_ = value;
                onChanged();
                return this;
            }

            public Builder clearCanRemove()
            {
                canRemove_ = false;
                onChanged();
                return this;
            }

            public String getFullName()
            {
                Object ref = fullName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    fullName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getFullNameBytes()
            {
                Object ref = fullName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    fullName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setFullName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    fullName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearFullName()
            {
                fullName_ = EventDefinition.getDefaultInstance().getFullName();
                onChanged();
                return this;
            }

            public Builder setFullNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    EventDefinition.checkByteStringIsUtf8(value);
                    fullName_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean hasInvokeAccessorMethod()
            {
                return invokeAccessorMethodBuilder_ != null || invokeAccessorMethod_ != null;
            }

            public MethodDefinition getInvokeAccessorMethod()
            {
                if(invokeAccessorMethodBuilder_ == null)
                    return invokeAccessorMethod_ != null ? invokeAccessorMethod_ : MethodDefinition.getDefaultInstance();
                else
                    return (MethodDefinition)invokeAccessorMethodBuilder_.getMessage();
            }

            public Builder setInvokeAccessorMethod(MethodDefinition value)
            {
                if(invokeAccessorMethodBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    invokeAccessorMethod_ = value;
                    onChanged();
                } else
                {
                    invokeAccessorMethodBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setInvokeAccessorMethod(MethodDefinition.Builder builderForValue)
            {
                if(invokeAccessorMethodBuilder_ == null)
                {
                    invokeAccessorMethod_ = builderForValue.build();
                    onChanged();
                } else
                {
                    invokeAccessorMethodBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeInvokeAccessorMethod(MethodDefinition value)
            {
                if(invokeAccessorMethodBuilder_ == null)
                {
                    if(invokeAccessorMethod_ != null)
                        invokeAccessorMethod_ = MethodDefinition.newBuilder(invokeAccessorMethod_).mergeFrom(value).buildPartial();
                    else
                        invokeAccessorMethod_ = value;
                    onChanged();
                } else
                {
                    invokeAccessorMethodBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearInvokeAccessorMethod()
            {
                if(invokeAccessorMethodBuilder_ == null)
                {
                    invokeAccessorMethod_ = null;
                    onChanged();
                } else
                {
                    invokeAccessorMethod_ = null;
                    invokeAccessorMethodBuilder_ = null;
                }
                return this;
            }

            public MethodDefinition.Builder getInvokeAccessorMethodBuilder()
            {
                onChanged();
                return (MethodDefinition.Builder)getInvokeAccessorMethodFieldBuilder().getBuilder();
            }

            public MethodDefinitionOrBuilder getInvokeAccessorMethodOrBuilder()
            {
                if(invokeAccessorMethodBuilder_ != null)
                    return (MethodDefinitionOrBuilder)invokeAccessorMethodBuilder_.getMessageOrBuilder();
                else
                    return invokeAccessorMethod_ != null ? invokeAccessorMethod_ : MethodDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getInvokeAccessorMethodFieldBuilder()
            {
                if(invokeAccessorMethodBuilder_ == null)
                {
                    invokeAccessorMethodBuilder_ = new SingleFieldBuilderV3(getInvokeAccessorMethod(), getParentForChildren(), isClean());
                    invokeAccessorMethod_ = null;
                }
                return invokeAccessorMethodBuilder_;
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
                name_ = EventDefinition.getDefaultInstance().getName();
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
                    EventDefinition.checkByteStringIsUtf8(value);
                    name_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean hasRemoveAccessorMethod()
            {
                return removeAccessorMethodBuilder_ != null || removeAccessorMethod_ != null;
            }

            public MethodDefinition getRemoveAccessorMethod()
            {
                if(removeAccessorMethodBuilder_ == null)
                    return removeAccessorMethod_ != null ? removeAccessorMethod_ : MethodDefinition.getDefaultInstance();
                else
                    return (MethodDefinition)removeAccessorMethodBuilder_.getMessage();
            }

            public Builder setRemoveAccessorMethod(MethodDefinition value)
            {
                if(removeAccessorMethodBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    removeAccessorMethod_ = value;
                    onChanged();
                } else
                {
                    removeAccessorMethodBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setRemoveAccessorMethod(MethodDefinition.Builder builderForValue)
            {
                if(removeAccessorMethodBuilder_ == null)
                {
                    removeAccessorMethod_ = builderForValue.build();
                    onChanged();
                } else
                {
                    removeAccessorMethodBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeRemoveAccessorMethod(MethodDefinition value)
            {
                if(removeAccessorMethodBuilder_ == null)
                {
                    if(removeAccessorMethod_ != null)
                        removeAccessorMethod_ = MethodDefinition.newBuilder(removeAccessorMethod_).mergeFrom(value).buildPartial();
                    else
                        removeAccessorMethod_ = value;
                    onChanged();
                } else
                {
                    removeAccessorMethodBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearRemoveAccessorMethod()
            {
                if(removeAccessorMethodBuilder_ == null)
                {
                    removeAccessorMethod_ = null;
                    onChanged();
                } else
                {
                    removeAccessorMethod_ = null;
                    removeAccessorMethodBuilder_ = null;
                }
                return this;
            }

            public MethodDefinition.Builder getRemoveAccessorMethodBuilder()
            {
                onChanged();
                return (MethodDefinition.Builder)getRemoveAccessorMethodFieldBuilder().getBuilder();
            }

            public MethodDefinitionOrBuilder getRemoveAccessorMethodOrBuilder()
            {
                if(removeAccessorMethodBuilder_ != null)
                    return (MethodDefinitionOrBuilder)removeAccessorMethodBuilder_.getMessageOrBuilder();
                else
                    return removeAccessorMethod_ != null ? removeAccessorMethod_ : MethodDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getRemoveAccessorMethodFieldBuilder()
            {
                if(removeAccessorMethodBuilder_ == null)
                {
                    removeAccessorMethodBuilder_ = new SingleFieldBuilderV3(getRemoveAccessorMethod(), getParentForChildren(), isClean());
                    removeAccessorMethod_ = null;
                }
                return removeAccessorMethodBuilder_;
            }

            public int getPeToken()
            {
                return peToken_;
            }

            public Builder setPeToken(int value)
            {
                peToken_ = value;
                onChanged();
                return this;
            }

            public Builder clearPeToken()
            {
                peToken_ = 0;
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

            private int accessibility_;
            private MethodDefinition addAccessorMethod_;
            private SingleFieldBuilderV3 addAccessorMethodBuilder_;
            private boolean canAdd_;
            private boolean canInvoke_;
            private boolean canRemove_;
            private Object fullName_;
            private MethodDefinition invokeAccessorMethod_;
            private SingleFieldBuilderV3 invokeAccessorMethodBuilder_;
            private Object name_;
            private MethodDefinition removeAccessorMethod_;
            private SingleFieldBuilderV3 removeAccessorMethodBuilder_;
            private int peToken_;

            private Builder()
            {
                accessibility_ = 0;
                fullName_ = "";
                name_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                accessibility_ = 0;
                fullName_ = "";
                name_ = "";
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new EventDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_EventDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_EventDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$EventDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$EventDefinition$Builder);
        }

        public int getAccessibilityValue()
        {
            return accessibility_;
        }

        public Accessibility getAccessibility()
        {
            Accessibility result = Accessibility.valueOf(accessibility_);
            return result != null ? result : Accessibility.UNRECOGNIZED;
        }

        public boolean hasAddAccessorMethod()
        {
            return addAccessorMethod_ != null;
        }

        public MethodDefinition getAddAccessorMethod()
        {
            return addAccessorMethod_ != null ? addAccessorMethod_ : MethodDefinition.getDefaultInstance();
        }

        public MethodDefinitionOrBuilder getAddAccessorMethodOrBuilder()
        {
            return getAddAccessorMethod();
        }

        public boolean getCanAdd()
        {
            return canAdd_;
        }

        public boolean getCanInvoke()
        {
            return canInvoke_;
        }

        public boolean getCanRemove()
        {
            return canRemove_;
        }

        public String getFullName()
        {
            Object ref = fullName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                fullName_ = s;
                return s;
            }
        }

        public ByteString getFullNameBytes()
        {
            Object ref = fullName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                fullName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean hasInvokeAccessorMethod()
        {
            return invokeAccessorMethod_ != null;
        }

        public MethodDefinition getInvokeAccessorMethod()
        {
            return invokeAccessorMethod_ != null ? invokeAccessorMethod_ : MethodDefinition.getDefaultInstance();
        }

        public MethodDefinitionOrBuilder getInvokeAccessorMethodOrBuilder()
        {
            return getInvokeAccessorMethod();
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

        public boolean hasRemoveAccessorMethod()
        {
            return removeAccessorMethod_ != null;
        }

        public MethodDefinition getRemoveAccessorMethod()
        {
            return removeAccessorMethod_ != null ? removeAccessorMethod_ : MethodDefinition.getDefaultInstance();
        }

        public MethodDefinitionOrBuilder getRemoveAccessorMethodOrBuilder()
        {
            return getRemoveAccessorMethod();
        }

        public int getPeToken()
        {
            return peToken_;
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
            if(accessibility_ != Accessibility.NONE.getNumber())
                output.writeEnum(1, accessibility_);
            if(addAccessorMethod_ != null)
                output.writeMessage(2, getAddAccessorMethod());
            if(canAdd_)
                output.writeBool(3, canAdd_);
            if(canInvoke_)
                output.writeBool(4, canInvoke_);
            if(canRemove_)
                output.writeBool(5, canRemove_);
            if(!getFullNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 6, fullName_);
            if(invokeAccessorMethod_ != null)
                output.writeMessage(7, getInvokeAccessorMethod());
            if(!getNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 8, name_);
            if(removeAccessorMethod_ != null)
                output.writeMessage(9, getRemoveAccessorMethod());
            if(peToken_ != 0)
                output.writeInt32(10, peToken_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(accessibility_ != Accessibility.NONE.getNumber())
                size += CodedOutputStream.computeEnumSize(1, accessibility_);
            if(addAccessorMethod_ != null)
                size += CodedOutputStream.computeMessageSize(2, getAddAccessorMethod());
            if(canAdd_)
                size += CodedOutputStream.computeBoolSize(3, canAdd_);
            if(canInvoke_)
                size += CodedOutputStream.computeBoolSize(4, canInvoke_);
            if(canRemove_)
                size += CodedOutputStream.computeBoolSize(5, canRemove_);
            if(!getFullNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(6, fullName_);
            if(invokeAccessorMethod_ != null)
                size += CodedOutputStream.computeMessageSize(7, getInvokeAccessorMethod());
            if(!getNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(8, name_);
            if(removeAccessorMethod_ != null)
                size += CodedOutputStream.computeMessageSize(9, getRemoveAccessorMethod());
            if(peToken_ != 0)
                size += CodedOutputStream.computeInt32Size(10, peToken_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof EventDefinition))
                return super.equals(obj);
            EventDefinition other = (EventDefinition)obj;
            if(accessibility_ != other.accessibility_ || hasAddAccessorMethod() != other.hasAddAccessorMethod())
                return false;
            if(hasAddAccessorMethod() && !getAddAccessorMethod().equals(other.getAddAccessorMethod()))
                return false;
            if(getCanAdd() != other.getCanAdd() || getCanInvoke() != other.getCanInvoke() || getCanRemove() != other.getCanRemove() || !getFullName().equals(other.getFullName()))
                return false;
            if(hasInvokeAccessorMethod() != other.hasInvokeAccessorMethod())
                return false;
            if(hasInvokeAccessorMethod() && !getInvokeAccessorMethod().equals(other.getInvokeAccessorMethod()))
                return false;
            if(!getName().equals(other.getName()) || hasRemoveAccessorMethod() != other.hasRemoveAccessorMethod())
                return false;
            if(hasRemoveAccessorMethod() && !getRemoveAccessorMethod().equals(other.getRemoveAccessorMethod()))
                return false;
            return getPeToken() == other.getPeToken() && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            hash = 37 * hash + 1;
            hash = 53 * hash + accessibility_;
            if(hasAddAccessorMethod())
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getAddAccessorMethod().hashCode();
            }
            hash = 37 * hash + 3;
            hash = 53 * hash + Internal.hashBoolean(getCanAdd());
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getCanInvoke());
            hash = 37 * hash + 5;
            hash = 53 * hash + Internal.hashBoolean(getCanRemove());
            hash = 37 * hash + 6;
            hash = 53 * hash + getFullName().hashCode();
            if(hasInvokeAccessorMethod())
            {
                hash = 37 * hash + 7;
                hash = 53 * hash + getInvokeAccessorMethod().hashCode();
            }
            hash = 37 * hash + 8;
            hash = 53 * hash + getName().hashCode();
            if(hasRemoveAccessorMethod())
            {
                hash = 37 * hash + 9;
                hash = 53 * hash + getRemoveAccessorMethod().hashCode();
            }
            hash = 37 * hash + 10;
            hash = 53 * hash + getPeToken();
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static EventDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (EventDefinition)PARSER.parseFrom(data);
        }

        public static EventDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (EventDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static EventDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (EventDefinition)PARSER.parseFrom(data);
        }

        public static EventDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (EventDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static EventDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (EventDefinition)PARSER.parseFrom(data);
        }

        public static EventDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (EventDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static EventDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (EventDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static EventDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (EventDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static EventDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (EventDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static EventDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (EventDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static EventDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (EventDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static EventDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (EventDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(EventDefinition prototype)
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

        public static EventDefinition getDefaultInstance()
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

        public EventDefinition getDefaultInstanceForType()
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
        public static final int ACCESSIBILITY_FIELD_NUMBER = 1;
        private int accessibility_;
        public static final int ADD_ACCESSOR_METHOD_FIELD_NUMBER = 2;
        private MethodDefinition addAccessorMethod_;
        public static final int CAN_ADD_FIELD_NUMBER = 3;
        private boolean canAdd_;
        public static final int CAN_INVOKE_FIELD_NUMBER = 4;
        private boolean canInvoke_;
        public static final int CAN_REMOVE_FIELD_NUMBER = 5;
        private boolean canRemove_;
        public static final int FULL_NAME_FIELD_NUMBER = 6;
        private volatile Object fullName_;
        public static final int INVOKE_ACCESSOR_METHOD_FIELD_NUMBER = 7;
        private MethodDefinition invokeAccessorMethod_;
        public static final int NAME_FIELD_NUMBER = 8;
        private volatile Object name_;
        public static final int REMOVE_ACCESSOR_METHOD_FIELD_NUMBER = 9;
        private MethodDefinition removeAccessorMethod_;
        public static final int PE_TOKEN_FIELD_NUMBER = 10;
        private int peToken_;
        private byte memoizedIsInitialized;
        private static final EventDefinition DEFAULT_INSTANCE = new EventDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public EventDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new EventDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;




















        private EventDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private EventDefinition()
        {
            memoizedIsInitialized = -1;
            accessibility_ = 0;
            fullName_ = "";
            name_ = "";
        }

        private EventDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        accessibility_ = rawValue;
                        break;
                    }

                    case 18: // '\022'
                    {
                        MethodDefinition.Builder subBuilder = null;
                        if(addAccessorMethod_ != null)
                            subBuilder = addAccessorMethod_.toBuilder();
                        addAccessorMethod_ = (MethodDefinition)input.readMessage(MethodDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(addAccessorMethod_);
                            addAccessorMethod_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 24: // '\030'
                    {
                        canAdd_ = input.readBool();
                        break;
                    }

                    case 32: // ' '
                    {
                        canInvoke_ = input.readBool();
                        break;
                    }

                    case 40: // '('
                    {
                        canRemove_ = input.readBool();
                        break;
                    }

                    case 50: // '2'
                    {
                        String s = input.readStringRequireUtf8();
                        fullName_ = s;
                        break;
                    }

                    case 58: // ':'
                    {
                        MethodDefinition.Builder subBuilder = null;
                        if(invokeAccessorMethod_ != null)
                            subBuilder = invokeAccessorMethod_.toBuilder();
                        invokeAccessorMethod_ = (MethodDefinition)input.readMessage(MethodDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(invokeAccessorMethod_);
                            invokeAccessorMethod_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 66: // 'B'
                    {
                        String s = input.readStringRequireUtf8();
                        name_ = s;
                        break;
                    }

                    case 74: // 'J'
                    {
                        MethodDefinition.Builder subBuilder = null;
                        if(removeAccessorMethod_ != null)
                            subBuilder = removeAccessorMethod_.toBuilder();
                        removeAccessorMethod_ = (MethodDefinition)input.readMessage(MethodDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(removeAccessorMethod_);
                            removeAccessorMethod_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 80: // 'P'
                    {
                        peToken_ = input.readInt32();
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
            break MISSING_BLOCK_LABEL_489;
            Exception exception;
            exception;
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface EventDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getAccessibilityValue();

        public abstract Accessibility getAccessibility();

        public abstract boolean hasAddAccessorMethod();

        public abstract MethodDefinition getAddAccessorMethod();

        public abstract MethodDefinitionOrBuilder getAddAccessorMethodOrBuilder();

        public abstract boolean getCanAdd();

        public abstract boolean getCanInvoke();

        public abstract boolean getCanRemove();

        public abstract String getFullName();

        public abstract ByteString getFullNameBytes();

        public abstract boolean hasInvokeAccessorMethod();

        public abstract MethodDefinition getInvokeAccessorMethod();

        public abstract MethodDefinitionOrBuilder getInvokeAccessorMethodOrBuilder();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract boolean hasRemoveAccessorMethod();

        public abstract MethodDefinition getRemoveAccessorMethod();

        public abstract MethodDefinitionOrBuilder getRemoveAccessorMethodOrBuilder();

        public abstract int getPeToken();
    }

    public static final class AttributeArgumentDefinition extends GeneratedMessageV3
        implements AttributeArgumentDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements AttributeArgumentDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_AttributeArgumentDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_AttributeArgumentDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeArgumentDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeArgumentDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!maybeForceBuilderInitialization);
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
                valueString_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -2;
                valueInt32_ = AttributeArgumentDefinition.emptyIntList();
                bitField0_ = bitField0_ & -3;
                valueInt64_ = AttributeArgumentDefinition.emptyLongList();
                bitField0_ = bitField0_ & -5;
                valueDouble_ = AttributeArgumentDefinition.emptyDoubleList();
                bitField0_ = bitField0_ & -9;
                valueFloat_ = AttributeArgumentDefinition.emptyFloatList();
                bitField0_ = bitField0_ & 0xffffffef;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_AttributeArgumentDefinition_descriptor;
            }

            public AttributeArgumentDefinition getDefaultInstanceForType()
            {
                return AttributeArgumentDefinition.getDefaultInstance();
            }

            public AttributeArgumentDefinition build()
            {
                AttributeArgumentDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public AttributeArgumentDefinition buildPartial()
            {
                AttributeArgumentDefinition result = new AttributeArgumentDefinition(this);
                int from_bitField0_ = bitField0_;
                if(typeBuilder_ == null)
                    result.type_ = type_;
                else
                    result.type_ = (TypeDefinition)typeBuilder_.build();
                result.name_ = name_;
                if((bitField0_ & 1) != 0)
                {
                    valueString_ = valueString_.getUnmodifiableView();
                    bitField0_ = bitField0_ & -2;
                }
                result.valueString_ = valueString_;
                if((bitField0_ & 2) != 0)
                {
                    valueInt32_.makeImmutable();
                    bitField0_ = bitField0_ & -3;
                }
                result.valueInt32_ = valueInt32_;
                if((bitField0_ & 4) != 0)
                {
                    valueInt64_.makeImmutable();
                    bitField0_ = bitField0_ & -5;
                }
                result.valueInt64_ = valueInt64_;
                if((bitField0_ & 8) != 0)
                {
                    valueDouble_.makeImmutable();
                    bitField0_ = bitField0_ & -9;
                }
                result.valueDouble_ = valueDouble_;
                if((bitField0_ & 0x10) != 0)
                {
                    valueFloat_.makeImmutable();
                    bitField0_ = bitField0_ & 0xffffffef;
                }
                result.valueFloat_ = valueFloat_;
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
                if(other instanceof AttributeArgumentDefinition)
                {
                    return mergeFrom((AttributeArgumentDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(AttributeArgumentDefinition other)
            {
                if(other == AttributeArgumentDefinition.getDefaultInstance())
                    return this;
                if(other.hasType())
                    mergeType(other.getType());
                if(!other.getName().isEmpty())
                {
                    name_ = other.name_;
                    onChanged();
                }
                if(!other.valueString_.isEmpty())
                {
                    if(valueString_.isEmpty())
                    {
                        valueString_ = other.valueString_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureValueStringIsMutable();
                        valueString_.addAll(other.valueString_);
                    }
                    onChanged();
                }
                if(!other.valueInt32_.isEmpty())
                {
                    if(valueInt32_.isEmpty())
                    {
                        valueInt32_ = other.valueInt32_;
                        bitField0_ = bitField0_ & -3;
                    } else
                    {
                        ensureValueInt32IsMutable();
                        valueInt32_.addAll(other.valueInt32_);
                    }
                    onChanged();
                }
                if(!other.valueInt64_.isEmpty())
                {
                    if(valueInt64_.isEmpty())
                    {
                        valueInt64_ = other.valueInt64_;
                        bitField0_ = bitField0_ & -5;
                    } else
                    {
                        ensureValueInt64IsMutable();
                        valueInt64_.addAll(other.valueInt64_);
                    }
                    onChanged();
                }
                if(!other.valueDouble_.isEmpty())
                {
                    if(valueDouble_.isEmpty())
                    {
                        valueDouble_ = other.valueDouble_;
                        bitField0_ = bitField0_ & -9;
                    } else
                    {
                        ensureValueDoubleIsMutable();
                        valueDouble_.addAll(other.valueDouble_);
                    }
                    onChanged();
                }
                if(!other.valueFloat_.isEmpty())
                {
                    if(valueFloat_.isEmpty())
                    {
                        valueFloat_ = other.valueFloat_;
                        bitField0_ = bitField0_ & 0xffffffef;
                    } else
                    {
                        ensureValueFloatIsMutable();
                        valueFloat_.addAll(other.valueFloat_);
                    }
                    onChanged();
                }
                mergeUnknownFields(((Builder) (other)).valueString_);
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
                AttributeArgumentDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (AttributeArgumentDefinition)AttributeArgumentDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (AttributeArgumentDefinition)e.getUnfinishedMessage();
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

            public TypeDefinition getType()
            {
                if(typeBuilder_ == null)
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)typeBuilder_.getMessage();
            }

            public Builder setType(TypeDefinition value)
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

            public Builder setType(TypeDefinition.Builder builderForValue)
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

            public Builder mergeType(TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(type_ != null)
                        type_ = TypeDefinition.newBuilder(type_).mergeFrom(value).buildPartial();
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

            public TypeDefinition.Builder getTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getTypeOrBuilder()
            {
                if(typeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)typeBuilder_.getMessageOrBuilder();
                else
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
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
                name_ = AttributeArgumentDefinition.getDefaultInstance().getName();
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
                    AttributeArgumentDefinition.checkByteStringIsUtf8(value);
                    name_ = value;
                    onChanged();
                    return this;
                }
            }

            private void ensureValueStringIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    valueString_ = new LazyStringArrayList(valueString_);
                    bitField0_ |= 1;
                }
            }

            public ProtocolStringList getValueStringList()
            {
                return valueString_.getUnmodifiableView();
            }

            public int getValueStringCount()
            {
                return valueString_.size();
            }

            public String getValueString(int index)
            {
                return (String)valueString_.get(index);
            }

            public ByteString getValueStringBytes(int index)
            {
                return valueString_.getByteString(index);
            }

            public Builder setValueString(int index, String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureValueStringIsMutable();
                    valueString_.set(index, value);
                    onChanged();
                    return this;
                }
            }

            public Builder addValueString(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureValueStringIsMutable();
                    valueString_.add(value);
                    onChanged();
                    return this;
                }
            }

            public Builder addAllValueString(Iterable values)
            {
                ensureValueStringIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, valueString_);
                onChanged();
                return this;
            }

            public Builder clearValueString()
            {
                valueString_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -2;
                onChanged();
                return this;
            }

            public Builder addValueStringBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AttributeArgumentDefinition.checkByteStringIsUtf8(value);
                    ensureValueStringIsMutable();
                    valueString_.add(value);
                    onChanged();
                    return this;
                }
            }

            private void ensureValueInt32IsMutable()
            {
                if((bitField0_ & 2) == 0)
                {
                    valueInt32_ = AttributeArgumentDefinition.mutableCopy(valueInt32_);
                    bitField0_ |= 2;
                }
            }

            public List getValueInt32List()
            {
                return ((List) ((bitField0_ & 2) == 0 ? valueInt32_ : Collections.unmodifiableList(valueInt32_)));
            }

            public int getValueInt32Count()
            {
                return valueInt32_.size();
            }

            public int getValueInt32(int index)
            {
                return valueInt32_.getInt(index);
            }

            public Builder setValueInt32(int index, int value)
            {
                ensureValueInt32IsMutable();
                valueInt32_.setInt(index, value);
                onChanged();
                return this;
            }

            public Builder addValueInt32(int value)
            {
                ensureValueInt32IsMutable();
                valueInt32_.addInt(value);
                onChanged();
                return this;
            }

            public Builder addAllValueInt32(Iterable values)
            {
                ensureValueInt32IsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, valueInt32_);
                onChanged();
                return this;
            }

            public Builder clearValueInt32()
            {
                valueInt32_ = AttributeArgumentDefinition.emptyIntList();
                bitField0_ = bitField0_ & -3;
                onChanged();
                return this;
            }

            private void ensureValueInt64IsMutable()
            {
                if((bitField0_ & 4) == 0)
                {
                    valueInt64_ = AttributeArgumentDefinition.mutableCopy(valueInt64_);
                    bitField0_ |= 4;
                }
            }

            public List getValueInt64List()
            {
                return ((List) ((bitField0_ & 4) == 0 ? valueInt64_ : Collections.unmodifiableList(valueInt64_)));
            }

            public int getValueInt64Count()
            {
                return valueInt64_.size();
            }

            public long getValueInt64(int index)
            {
                return valueInt64_.getLong(index);
            }

            public Builder setValueInt64(int index, long value)
            {
                ensureValueInt64IsMutable();
                valueInt64_.setLong(index, value);
                onChanged();
                return this;
            }

            public Builder addValueInt64(long value)
            {
                ensureValueInt64IsMutable();
                valueInt64_.addLong(value);
                onChanged();
                return this;
            }

            public Builder addAllValueInt64(Iterable values)
            {
                ensureValueInt64IsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, valueInt64_);
                onChanged();
                return this;
            }

            public Builder clearValueInt64()
            {
                valueInt64_ = AttributeArgumentDefinition.emptyLongList();
                bitField0_ = bitField0_ & -5;
                onChanged();
                return this;
            }

            private void ensureValueDoubleIsMutable()
            {
                if((bitField0_ & 8) == 0)
                {
                    valueDouble_ = AttributeArgumentDefinition.mutableCopy(valueDouble_);
                    bitField0_ |= 8;
                }
            }

            public List getValueDoubleList()
            {
                return ((List) ((bitField0_ & 8) == 0 ? valueDouble_ : Collections.unmodifiableList(valueDouble_)));
            }

            public int getValueDoubleCount()
            {
                return valueDouble_.size();
            }

            public double getValueDouble(int index)
            {
                return valueDouble_.getDouble(index);
            }

            public Builder setValueDouble(int index, double value)
            {
                ensureValueDoubleIsMutable();
                valueDouble_.setDouble(index, value);
                onChanged();
                return this;
            }

            public Builder addValueDouble(double value)
            {
                ensureValueDoubleIsMutable();
                valueDouble_.addDouble(value);
                onChanged();
                return this;
            }

            public Builder addAllValueDouble(Iterable values)
            {
                ensureValueDoubleIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, valueDouble_);
                onChanged();
                return this;
            }

            public Builder clearValueDouble()
            {
                valueDouble_ = AttributeArgumentDefinition.emptyDoubleList();
                bitField0_ = bitField0_ & -9;
                onChanged();
                return this;
            }

            private void ensureValueFloatIsMutable()
            {
                if((bitField0_ & 0x10) == 0)
                {
                    valueFloat_ = AttributeArgumentDefinition.mutableCopy(valueFloat_);
                    bitField0_ |= 0x10;
                }
            }

            public List getValueFloatList()
            {
                return ((List) ((bitField0_ & 0x10) == 0 ? valueFloat_ : Collections.unmodifiableList(valueFloat_)));
            }

            public int getValueFloatCount()
            {
                return valueFloat_.size();
            }

            public float getValueFloat(int index)
            {
                return valueFloat_.getFloat(index);
            }

            public Builder setValueFloat(int index, float value)
            {
                ensureValueFloatIsMutable();
                valueFloat_.setFloat(index, value);
                onChanged();
                return this;
            }

            public Builder addValueFloat(float value)
            {
                ensureValueFloatIsMutable();
                valueFloat_.addFloat(value);
                onChanged();
                return this;
            }

            public Builder addAllValueFloat(Iterable values)
            {
                ensureValueFloatIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, valueFloat_);
                onChanged();
                return this;
            }

            public Builder clearValueFloat()
            {
                valueFloat_ = AttributeArgumentDefinition.emptyFloatList();
                bitField0_ = bitField0_ & 0xffffffef;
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

            public volatile List getValueStringList()
            {
                return getValueStringList();
            }

            private int bitField0_;
            private TypeDefinition type_;
            private SingleFieldBuilderV3 typeBuilder_;
            private Object name_;
            private LazyStringList valueString_;
            private com.google.protobuf.Internal.IntList valueInt32_;
            private com.google.protobuf.Internal.LongList valueInt64_;
            private com.google.protobuf.Internal.DoubleList valueDouble_;
            private com.google.protobuf.Internal.FloatList valueFloat_;

            private Builder()
            {
                name_ = "";
                valueString_ = LazyStringArrayList.EMPTY;
                valueInt32_ = AttributeArgumentDefinition.emptyIntList();
                valueInt64_ = AttributeArgumentDefinition.emptyLongList();
                valueDouble_ = AttributeArgumentDefinition.emptyDoubleList();
                valueFloat_ = AttributeArgumentDefinition.emptyFloatList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                name_ = "";
                valueString_ = LazyStringArrayList.EMPTY;
                valueInt32_ = AttributeArgumentDefinition.emptyIntList();
                valueInt64_ = AttributeArgumentDefinition.emptyLongList();
                valueDouble_ = AttributeArgumentDefinition.emptyDoubleList();
                valueFloat_ = AttributeArgumentDefinition.emptyFloatList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new AttributeArgumentDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_AttributeArgumentDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_AttributeArgumentDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeArgumentDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeArgumentDefinition$Builder);
        }

        public boolean hasType()
        {
            return type_ != null;
        }

        public TypeDefinition getType()
        {
            return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getTypeOrBuilder()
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

        public ProtocolStringList getValueStringList()
        {
            return valueString_;
        }

        public int getValueStringCount()
        {
            return valueString_.size();
        }

        public String getValueString(int index)
        {
            return (String)valueString_.get(index);
        }

        public ByteString getValueStringBytes(int index)
        {
            return valueString_.getByteString(index);
        }

        public List getValueInt32List()
        {
            return valueInt32_;
        }

        public int getValueInt32Count()
        {
            return valueInt32_.size();
        }

        public int getValueInt32(int index)
        {
            return valueInt32_.getInt(index);
        }

        public List getValueInt64List()
        {
            return valueInt64_;
        }

        public int getValueInt64Count()
        {
            return valueInt64_.size();
        }

        public long getValueInt64(int index)
        {
            return valueInt64_.getLong(index);
        }

        public List getValueDoubleList()
        {
            return valueDouble_;
        }

        public int getValueDoubleCount()
        {
            return valueDouble_.size();
        }

        public double getValueDouble(int index)
        {
            return valueDouble_.getDouble(index);
        }

        public List getValueFloatList()
        {
            return valueFloat_;
        }

        public int getValueFloatCount()
        {
            return valueFloat_.size();
        }

        public float getValueFloat(int index)
        {
            return valueFloat_.getFloat(index);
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
            getSerializedSize();
            if(type_ != null)
                output.writeMessage(1, getType());
            if(!getNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, name_);
            for(int i = 0; i < valueString_.size(); i++)
                GeneratedMessageV3.writeString(output, 3, valueString_.getRaw(i));

            if(getValueInt32List().size() > 0)
            {
                output.writeUInt32NoTag(34);
                output.writeUInt32NoTag(valueInt32MemoizedSerializedSize);
            }
            for(int i = 0; i < valueInt32_.size(); i++)
                output.writeInt32NoTag(valueInt32_.getInt(i));

            if(getValueInt64List().size() > 0)
            {
                output.writeUInt32NoTag(42);
                output.writeUInt32NoTag(valueInt64MemoizedSerializedSize);
            }
            for(int i = 0; i < valueInt64_.size(); i++)
                output.writeInt64NoTag(valueInt64_.getLong(i));

            if(getValueDoubleList().size() > 0)
            {
                output.writeUInt32NoTag(50);
                output.writeUInt32NoTag(valueDoubleMemoizedSerializedSize);
            }
            for(int i = 0; i < valueDouble_.size(); i++)
                output.writeDoubleNoTag(valueDouble_.getDouble(i));

            if(getValueFloatList().size() > 0)
            {
                output.writeUInt32NoTag(58);
                output.writeUInt32NoTag(valueFloatMemoizedSerializedSize);
            }
            for(int i = 0; i < valueFloat_.size(); i++)
                output.writeFloatNoTag(valueFloat_.getFloat(i));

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
            int dataSize = 0;
            for(int i = 0; i < valueString_.size(); i++)
                dataSize += computeStringSizeNoTag(valueString_.getRaw(i));

            size += dataSize;
            size += 1 * getValueStringList().size();
            dataSize = 0;
            for(int i = 0; i < valueInt32_.size(); i++)
                dataSize += CodedOutputStream.computeInt32SizeNoTag(valueInt32_.getInt(i));

            size += dataSize;
            if(!getValueInt32List().isEmpty())
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            valueInt32MemoizedSerializedSize = dataSize;
            dataSize = 0;
            for(int i = 0; i < valueInt64_.size(); i++)
                dataSize += CodedOutputStream.computeInt64SizeNoTag(valueInt64_.getLong(i));

            size += dataSize;
            if(!getValueInt64List().isEmpty())
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            valueInt64MemoizedSerializedSize = dataSize;
            dataSize = 0;
            dataSize = 8 * getValueDoubleList().size();
            size += dataSize;
            if(!getValueDoubleList().isEmpty())
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            valueDoubleMemoizedSerializedSize = dataSize;
            dataSize = 0;
            dataSize = 4 * getValueFloatList().size();
            size += dataSize;
            if(!getValueFloatList().isEmpty())
                size = ++size + CodedOutputStream.computeInt32SizeNoTag(dataSize);
            valueFloatMemoizedSerializedSize = dataSize;
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof AttributeArgumentDefinition))
                return super.equals(obj);
            AttributeArgumentDefinition other = (AttributeArgumentDefinition)obj;
            if(hasType() != other.hasType())
                return false;
            if(hasType() && !getType().equals(other.getType()))
                return false;
            if(!getName().equals(other.getName()) || !getValueStringList().equals(other.getValueStringList()) || !getValueInt32List().equals(other.getValueInt32List()) || !getValueInt64List().equals(other.getValueInt64List()))
                return false;
            return getValueDoubleList().equals(other.getValueDoubleList()) && getValueFloatList().equals(other.getValueFloatList()) && unknownFields.equals(other.unknownFields);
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
            if(getValueStringCount() > 0)
            {
                hash = 37 * hash + 3;
                hash = 53 * hash + getValueStringList().hashCode();
            }
            if(getValueInt32Count() > 0)
            {
                hash = 37 * hash + 4;
                hash = 53 * hash + getValueInt32List().hashCode();
            }
            if(getValueInt64Count() > 0)
            {
                hash = 37 * hash + 5;
                hash = 53 * hash + getValueInt64List().hashCode();
            }
            if(getValueDoubleCount() > 0)
            {
                hash = 37 * hash + 6;
                hash = 53 * hash + getValueDoubleList().hashCode();
            }
            if(getValueFloatCount() > 0)
            {
                hash = 37 * hash + 7;
                hash = 53 * hash + getValueFloatList().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static AttributeArgumentDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (AttributeArgumentDefinition)PARSER.parseFrom(data);
        }

        public static AttributeArgumentDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AttributeArgumentDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AttributeArgumentDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (AttributeArgumentDefinition)PARSER.parseFrom(data);
        }

        public static AttributeArgumentDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AttributeArgumentDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AttributeArgumentDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (AttributeArgumentDefinition)PARSER.parseFrom(data);
        }

        public static AttributeArgumentDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AttributeArgumentDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AttributeArgumentDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (AttributeArgumentDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AttributeArgumentDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AttributeArgumentDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static AttributeArgumentDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (AttributeArgumentDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static AttributeArgumentDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AttributeArgumentDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static AttributeArgumentDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (AttributeArgumentDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AttributeArgumentDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AttributeArgumentDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AttributeArgumentDefinition prototype)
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

        public static AttributeArgumentDefinition getDefaultInstance()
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

        public AttributeArgumentDefinition getDefaultInstanceForType()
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

        public volatile List getValueStringList()
        {
            return getValueStringList();
        }

        private static final long serialVersionUID = 0L;
        public static final int TYPE_FIELD_NUMBER = 1;
        private TypeDefinition type_;
        public static final int NAME_FIELD_NUMBER = 2;
        private volatile Object name_;
        public static final int VALUE_STRING_FIELD_NUMBER = 3;
        private LazyStringList valueString_;
        public static final int VALUE_INT32_FIELD_NUMBER = 4;
        private com.google.protobuf.Internal.IntList valueInt32_;
        private int valueInt32MemoizedSerializedSize;
        public static final int VALUE_INT64_FIELD_NUMBER = 5;
        private com.google.protobuf.Internal.LongList valueInt64_;
        private int valueInt64MemoizedSerializedSize;
        public static final int VALUE_DOUBLE_FIELD_NUMBER = 6;
        private com.google.protobuf.Internal.DoubleList valueDouble_;
        private int valueDoubleMemoizedSerializedSize;
        public static final int VALUE_FLOAT_FIELD_NUMBER = 7;
        private com.google.protobuf.Internal.FloatList valueFloat_;
        private int valueFloatMemoizedSerializedSize;
        private byte memoizedIsInitialized;
        private static final AttributeArgumentDefinition DEFAULT_INSTANCE = new AttributeArgumentDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public AttributeArgumentDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new AttributeArgumentDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;




































        private AttributeArgumentDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            valueInt32MemoizedSerializedSize = -1;
            valueInt64MemoizedSerializedSize = -1;
            valueDoubleMemoizedSerializedSize = -1;
            valueFloatMemoizedSerializedSize = -1;
            memoizedIsInitialized = -1;
        }

        private AttributeArgumentDefinition()
        {
            valueInt32MemoizedSerializedSize = -1;
            valueInt64MemoizedSerializedSize = -1;
            valueDoubleMemoizedSerializedSize = -1;
            valueFloatMemoizedSerializedSize = -1;
            memoizedIsInitialized = -1;
            name_ = "";
            valueString_ = LazyStringArrayList.EMPTY;
            valueInt32_ = emptyIntList();
            valueInt64_ = emptyLongList();
            valueDouble_ = emptyDoubleList();
            valueFloat_ = emptyFloatList();
        }

        private AttributeArgumentDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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

                    case 10: // '\n'
                    {
                        TypeDefinition.Builder subBuilder = null;
                        if(type_ != null)
                            subBuilder = type_.toBuilder();
                        type_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(type_);
                            type_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 18: // '\022'
                    {
                        String s = input.readStringRequireUtf8();
                        name_ = s;
                        break;
                    }

                    case 26: // '\032'
                    {
                        String s = input.readStringRequireUtf8();
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            valueString_ = new LazyStringArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        valueString_.add(s);
                        break;
                    }

                    case 32: // ' '
                    {
                        if((mutable_bitField0_ & 2) == 0)
                        {
                            valueInt32_ = newIntList();
                            mutable_bitField0_ |= 2;
                        }
                        valueInt32_.addInt(input.readInt32());
                        break;
                    }

                    case 34: // '"'
                    {
                        int length = input.readRawVarint32();
                        int limit = input.pushLimit(length);
                        if((mutable_bitField0_ & 2) == 0 && input.getBytesUntilLimit() > 0)
                        {
                            valueInt32_ = newIntList();
                            mutable_bitField0_ |= 2;
                        }
                        for(; input.getBytesUntilLimit() > 0; valueInt32_.addInt(input.readInt32()));
                        input.popLimit(limit);
                        break;
                    }

                    case 40: // '('
                    {
                        if((mutable_bitField0_ & 4) == 0)
                        {
                            valueInt64_ = newLongList();
                            mutable_bitField0_ |= 4;
                        }
                        valueInt64_.addLong(input.readInt64());
                        break;
                    }

                    case 42: // '*'
                    {
                        int length = input.readRawVarint32();
                        int limit = input.pushLimit(length);
                        if((mutable_bitField0_ & 4) == 0 && input.getBytesUntilLimit() > 0)
                        {
                            valueInt64_ = newLongList();
                            mutable_bitField0_ |= 4;
                        }
                        for(; input.getBytesUntilLimit() > 0; valueInt64_.addLong(input.readInt64()));
                        input.popLimit(limit);
                        break;
                    }

                    case 49: // '1'
                    {
                        if((mutable_bitField0_ & 8) == 0)
                        {
                            valueDouble_ = newDoubleList();
                            mutable_bitField0_ |= 8;
                        }
                        valueDouble_.addDouble(input.readDouble());
                        break;
                    }

                    case 50: // '2'
                    {
                        int length = input.readRawVarint32();
                        int limit = input.pushLimit(length);
                        if((mutable_bitField0_ & 8) == 0 && input.getBytesUntilLimit() > 0)
                        {
                            valueDouble_ = newDoubleList();
                            mutable_bitField0_ |= 8;
                        }
                        for(; input.getBytesUntilLimit() > 0; valueDouble_.addDouble(input.readDouble()));
                        input.popLimit(limit);
                        break;
                    }

                    case 61: // '='
                    {
                        if((mutable_bitField0_ & 0x10) == 0)
                        {
                            valueFloat_ = newFloatList();
                            mutable_bitField0_ |= 0x10;
                        }
                        valueFloat_.addFloat(input.readFloat());
                        break;
                    }

                    case 58: // ':'
                    {
                        int length = input.readRawVarint32();
                        int limit = input.pushLimit(length);
                        if((mutable_bitField0_ & 0x10) == 0 && input.getBytesUntilLimit() > 0)
                        {
                            valueFloat_ = newFloatList();
                            mutable_bitField0_ |= 0x10;
                        }
                        for(; input.getBytesUntilLimit() > 0; valueFloat_.addFloat(input.readFloat()));
                        input.popLimit(limit);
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
                valueString_ = valueString_.getUnmodifiableView();
            if((mutable_bitField0_ & 2) != 0)
                valueInt32_.makeImmutable();
            if((mutable_bitField0_ & 4) != 0)
                valueInt64_.makeImmutable();
            if((mutable_bitField0_ & 8) != 0)
                valueDouble_.makeImmutable();
            if((mutable_bitField0_ & 0x10) != 0)
                valueFloat_.makeImmutable();
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_928;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                valueString_ = valueString_.getUnmodifiableView();
            if((mutable_bitField0_ & 2) != 0)
                valueInt32_.makeImmutable();
            if((mutable_bitField0_ & 4) != 0)
                valueInt64_.makeImmutable();
            if((mutable_bitField0_ & 8) != 0)
                valueDouble_.makeImmutable();
            if((mutable_bitField0_ & 0x10) != 0)
                valueFloat_.makeImmutable();
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface AttributeArgumentDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasType();

        public abstract TypeDefinition getType();

        public abstract TypeDefinitionOrBuilder getTypeOrBuilder();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract List getValueStringList();

        public abstract int getValueStringCount();

        public abstract String getValueString(int i);

        public abstract ByteString getValueStringBytes(int i);

        public abstract List getValueInt32List();

        public abstract int getValueInt32Count();

        public abstract int getValueInt32(int i);

        public abstract List getValueInt64List();

        public abstract int getValueInt64Count();

        public abstract long getValueInt64(int i);

        public abstract List getValueDoubleList();

        public abstract int getValueDoubleCount();

        public abstract double getValueDouble(int i);

        public abstract List getValueFloatList();

        public abstract int getValueFloatCount();

        public abstract float getValueFloat(int i);
    }

    public static final class AttributeDefinition extends GeneratedMessageV3
        implements AttributeDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements AttributeDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_AttributeDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_AttributeDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoAssemblyAllTypes$AttributeDefinition)
                {
                    getFixedArgumentsFieldBuilder();
                    getNamedArgumentsFieldBuilder();
                }
            }

            public Builder clear()
            {
                super.clear();
                if(attributeTypeBuilder_ == null)
                {
                    attributeType_ = null;
                } else
                {
                    attributeType_ = null;
                    attributeTypeBuilder_ = null;
                }
                constructor_ = "";
                if(fixedArgumentsBuilder_ == null)
                {
                    fixedArguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    fixedArgumentsBuilder_.clear();
                }
                if(namedArgumentsBuilder_ == null)
                {
                    namedArguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                } else
                {
                    namedArgumentsBuilder_.clear();
                }
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_AttributeDefinition_descriptor;
            }

            public AttributeDefinition getDefaultInstanceForType()
            {
                return AttributeDefinition.getDefaultInstance();
            }

            public AttributeDefinition build()
            {
                AttributeDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public AttributeDefinition buildPartial()
            {
                AttributeDefinition result = new AttributeDefinition(this);
                int from_bitField0_ = bitField0_;
                if(attributeTypeBuilder_ == null)
                    result.attributeType_ = attributeType_;
                else
                    result.attributeType_ = (TypeDefinition)attributeTypeBuilder_.build();
                result.constructor_ = constructor_;
                if(fixedArgumentsBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        fixedArguments_ = Collections.unmodifiableList(fixedArguments_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.fixedArguments_ = fixedArguments_;
                } else
                {
                    result.fixedArguments_ = fixedArgumentsBuilder_.build();
                }
                if(namedArgumentsBuilder_ == null)
                {
                    if((bitField0_ & 2) != 0)
                    {
                        namedArguments_ = Collections.unmodifiableList(namedArguments_);
                        bitField0_ = bitField0_ & -3;
                    }
                    result.namedArguments_ = namedArguments_;
                } else
                {
                    result.namedArguments_ = namedArgumentsBuilder_.build();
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
                if(other instanceof AttributeDefinition)
                {
                    return mergeFrom((AttributeDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(AttributeDefinition other)
            {
                if(other == AttributeDefinition.getDefaultInstance())
                    return this;
                if(other.hasAttributeType())
                    mergeAttributeType(other.getAttributeType());
                if(!other.getConstructor().isEmpty())
                {
                    constructor_ = other.constructor_;
                    onChanged();
                }
                if(fixedArgumentsBuilder_ == null)
                {
                    if(!other.fixedArguments_.isEmpty())
                    {
                        if(fixedArguments_.isEmpty())
                        {
                            fixedArguments_ = other.fixedArguments_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureFixedArgumentsIsMutable();
                            fixedArguments_.addAll(other.fixedArguments_);
                        }
                        onChanged();
                    }
                } else
                if(!other.fixedArguments_.isEmpty())
                    if(fixedArgumentsBuilder_.isEmpty())
                    {
                        fixedArgumentsBuilder_.dispose();
                        fixedArgumentsBuilder_ = null;
                        fixedArguments_ = other.fixedArguments_;
                        bitField0_ = bitField0_ & -2;
                        fixedArgumentsBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$AttributeDefinition ? getFixedArgumentsFieldBuilder() : null;
                    } else
                    {
                        fixedArgumentsBuilder_.addAllMessages(other.fixedArguments_);
                    }
                if(namedArgumentsBuilder_ == null)
                {
                    if(!other.namedArguments_.isEmpty())
                    {
                        if(namedArguments_.isEmpty())
                        {
                            namedArguments_ = other.namedArguments_;
                            bitField0_ = bitField0_ & -3;
                        } else
                        {
                            ensureNamedArgumentsIsMutable();
                            namedArguments_.addAll(other.namedArguments_);
                        }
                        onChanged();
                    }
                } else
                if(!other.namedArguments_.isEmpty())
                    if(namedArgumentsBuilder_.isEmpty())
                    {
                        namedArgumentsBuilder_.dispose();
                        namedArgumentsBuilder_ = null;
                        namedArguments_ = other.namedArguments_;
                        bitField0_ = bitField0_ & -3;
                        namedArgumentsBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$AttributeDefinition ? getNamedArgumentsFieldBuilder() : null;
                    } else
                    {
                        namedArgumentsBuilder_.addAllMessages(other.namedArguments_);
                    }
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$15800);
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
                AttributeDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (AttributeDefinition)AttributeDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (AttributeDefinition)e.getUnfinishedMessage();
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

            public boolean hasAttributeType()
            {
                return attributeTypeBuilder_ != null || attributeType_ != null;
            }

            public TypeDefinition getAttributeType()
            {
                if(attributeTypeBuilder_ == null)
                    return attributeType_ != null ? attributeType_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)attributeTypeBuilder_.getMessage();
            }

            public Builder setAttributeType(TypeDefinition value)
            {
                if(attributeTypeBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    attributeType_ = value;
                    onChanged();
                } else
                {
                    attributeTypeBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setAttributeType(TypeDefinition.Builder builderForValue)
            {
                if(attributeTypeBuilder_ == null)
                {
                    attributeType_ = builderForValue.build();
                    onChanged();
                } else
                {
                    attributeTypeBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeAttributeType(TypeDefinition value)
            {
                if(attributeTypeBuilder_ == null)
                {
                    if(attributeType_ != null)
                        attributeType_ = TypeDefinition.newBuilder(attributeType_).mergeFrom(value).buildPartial();
                    else
                        attributeType_ = value;
                    onChanged();
                } else
                {
                    attributeTypeBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearAttributeType()
            {
                if(attributeTypeBuilder_ == null)
                {
                    attributeType_ = null;
                    onChanged();
                } else
                {
                    attributeType_ = null;
                    attributeTypeBuilder_ = null;
                }
                return this;
            }

            public TypeDefinition.Builder getAttributeTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getAttributeTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getAttributeTypeOrBuilder()
            {
                if(attributeTypeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)attributeTypeBuilder_.getMessageOrBuilder();
                else
                    return attributeType_ != null ? attributeType_ : TypeDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getAttributeTypeFieldBuilder()
            {
                if(attributeTypeBuilder_ == null)
                {
                    attributeTypeBuilder_ = new SingleFieldBuilderV3(getAttributeType(), getParentForChildren(), isClean());
                    attributeType_ = null;
                }
                return attributeTypeBuilder_;
            }

            public String getConstructor()
            {
                Object ref = constructor_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    constructor_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getConstructorBytes()
            {
                Object ref = constructor_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    constructor_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setConstructor(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    constructor_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearConstructor()
            {
                constructor_ = AttributeDefinition.getDefaultInstance().getConstructor();
                onChanged();
                return this;
            }

            public Builder setConstructorBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AttributeDefinition.checkByteStringIsUtf8(value);
                    constructor_ = value;
                    onChanged();
                    return this;
                }
            }

            private void ensureFixedArgumentsIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    fixedArguments_ = new ArrayList(fixedArguments_);
                    bitField0_ |= 1;
                }
            }

            public List getFixedArgumentsList()
            {
                if(fixedArgumentsBuilder_ == null)
                    return Collections.unmodifiableList(fixedArguments_);
                else
                    return fixedArgumentsBuilder_.getMessageList();
            }

            public int getFixedArgumentsCount()
            {
                if(fixedArgumentsBuilder_ == null)
                    return fixedArguments_.size();
                else
                    return fixedArgumentsBuilder_.getCount();
            }

            public AttributeArgumentDefinition getFixedArguments(int index)
            {
                if(fixedArgumentsBuilder_ == null)
                    return (AttributeArgumentDefinition)fixedArguments_.get(index);
                else
                    return (AttributeArgumentDefinition)fixedArgumentsBuilder_.getMessage(index);
            }

            public Builder setFixedArguments(int index, AttributeArgumentDefinition value)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.set(index, value);
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setFixedArguments(int index, AttributeArgumentDefinition.Builder builderForValue)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addFixedArguments(AttributeArgumentDefinition value)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.add(value);
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addFixedArguments(int index, AttributeArgumentDefinition value)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.add(index, value);
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addFixedArguments(AttributeArgumentDefinition.Builder builderForValue)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addFixedArguments(int index, AttributeArgumentDefinition.Builder builderForValue)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllFixedArguments(Iterable values)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    ensureFixedArgumentsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, fixedArguments_);
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearFixedArguments()
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    fixedArguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.clear();
                }
                return this;
            }

            public Builder removeFixedArguments(int index)
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    ensureFixedArgumentsIsMutable();
                    fixedArguments_.remove(index);
                    onChanged();
                } else
                {
                    fixedArgumentsBuilder_.remove(index);
                }
                return this;
            }

            public AttributeArgumentDefinition.Builder getFixedArgumentsBuilder(int index)
            {
                return (AttributeArgumentDefinition.Builder)getFixedArgumentsFieldBuilder().getBuilder(index);
            }

            public AttributeArgumentDefinitionOrBuilder getFixedArgumentsOrBuilder(int index)
            {
                if(fixedArgumentsBuilder_ == null)
                    return (AttributeArgumentDefinitionOrBuilder)fixedArguments_.get(index);
                else
                    return (AttributeArgumentDefinitionOrBuilder)fixedArgumentsBuilder_.getMessageOrBuilder(index);
            }

            public List getFixedArgumentsOrBuilderList()
            {
                if(fixedArgumentsBuilder_ != null)
                    return fixedArgumentsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(fixedArguments_);
            }

            public AttributeArgumentDefinition.Builder addFixedArgumentsBuilder()
            {
                return (AttributeArgumentDefinition.Builder)getFixedArgumentsFieldBuilder().addBuilder(AttributeArgumentDefinition.getDefaultInstance());
            }

            public AttributeArgumentDefinition.Builder addFixedArgumentsBuilder(int index)
            {
                return (AttributeArgumentDefinition.Builder)getFixedArgumentsFieldBuilder().addBuilder(index, AttributeArgumentDefinition.getDefaultInstance());
            }

            public List getFixedArgumentsBuilderList()
            {
                return getFixedArgumentsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getFixedArgumentsFieldBuilder()
            {
                if(fixedArgumentsBuilder_ == null)
                {
                    fixedArgumentsBuilder_ = new RepeatedFieldBuilderV3(fixedArguments_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    fixedArguments_ = null;
                }
                return fixedArgumentsBuilder_;
            }

            private void ensureNamedArgumentsIsMutable()
            {
                if((bitField0_ & 2) == 0)
                {
                    namedArguments_ = new ArrayList(namedArguments_);
                    bitField0_ |= 2;
                }
            }

            public List getNamedArgumentsList()
            {
                if(namedArgumentsBuilder_ == null)
                    return Collections.unmodifiableList(namedArguments_);
                else
                    return namedArgumentsBuilder_.getMessageList();
            }

            public int getNamedArgumentsCount()
            {
                if(namedArgumentsBuilder_ == null)
                    return namedArguments_.size();
                else
                    return namedArgumentsBuilder_.getCount();
            }

            public AttributeArgumentDefinition getNamedArguments(int index)
            {
                if(namedArgumentsBuilder_ == null)
                    return (AttributeArgumentDefinition)namedArguments_.get(index);
                else
                    return (AttributeArgumentDefinition)namedArgumentsBuilder_.getMessage(index);
            }

            public Builder setNamedArguments(int index, AttributeArgumentDefinition value)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.set(index, value);
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setNamedArguments(int index, AttributeArgumentDefinition.Builder builderForValue)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addNamedArguments(AttributeArgumentDefinition value)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.add(value);
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addNamedArguments(int index, AttributeArgumentDefinition value)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.add(index, value);
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addNamedArguments(AttributeArgumentDefinition.Builder builderForValue)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addNamedArguments(int index, AttributeArgumentDefinition.Builder builderForValue)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllNamedArguments(Iterable values)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    ensureNamedArgumentsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, namedArguments_);
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearNamedArguments()
            {
                if(namedArgumentsBuilder_ == null)
                {
                    namedArguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.clear();
                }
                return this;
            }

            public Builder removeNamedArguments(int index)
            {
                if(namedArgumentsBuilder_ == null)
                {
                    ensureNamedArgumentsIsMutable();
                    namedArguments_.remove(index);
                    onChanged();
                } else
                {
                    namedArgumentsBuilder_.remove(index);
                }
                return this;
            }

            public AttributeArgumentDefinition.Builder getNamedArgumentsBuilder(int index)
            {
                return (AttributeArgumentDefinition.Builder)getNamedArgumentsFieldBuilder().getBuilder(index);
            }

            public AttributeArgumentDefinitionOrBuilder getNamedArgumentsOrBuilder(int index)
            {
                if(namedArgumentsBuilder_ == null)
                    return (AttributeArgumentDefinitionOrBuilder)namedArguments_.get(index);
                else
                    return (AttributeArgumentDefinitionOrBuilder)namedArgumentsBuilder_.getMessageOrBuilder(index);
            }

            public List getNamedArgumentsOrBuilderList()
            {
                if(namedArgumentsBuilder_ != null)
                    return namedArgumentsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(namedArguments_);
            }

            public AttributeArgumentDefinition.Builder addNamedArgumentsBuilder()
            {
                return (AttributeArgumentDefinition.Builder)getNamedArgumentsFieldBuilder().addBuilder(AttributeArgumentDefinition.getDefaultInstance());
            }

            public AttributeArgumentDefinition.Builder addNamedArgumentsBuilder(int index)
            {
                return (AttributeArgumentDefinition.Builder)getNamedArgumentsFieldBuilder().addBuilder(index, AttributeArgumentDefinition.getDefaultInstance());
            }

            public List getNamedArgumentsBuilderList()
            {
                return getNamedArgumentsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getNamedArgumentsFieldBuilder()
            {
                if(namedArgumentsBuilder_ == null)
                {
                    namedArgumentsBuilder_ = new RepeatedFieldBuilderV3(namedArguments_, (bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    namedArguments_ = null;
                }
                return namedArgumentsBuilder_;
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
            private TypeDefinition attributeType_;
            private SingleFieldBuilderV3 attributeTypeBuilder_;
            private Object constructor_;
            private List fixedArguments_;
            private RepeatedFieldBuilderV3 fixedArgumentsBuilder_;
            private List namedArguments_;
            private RepeatedFieldBuilderV3 namedArgumentsBuilder_;

            private Builder()
            {
                constructor_ = "";
                fixedArguments_ = Collections.emptyList();
                namedArguments_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                constructor_ = "";
                fixedArguments_ = Collections.emptyList();
                namedArguments_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new AttributeDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_AttributeDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_AttributeDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$AttributeDefinition$Builder);
        }

        public boolean hasAttributeType()
        {
            return attributeType_ != null;
        }

        public TypeDefinition getAttributeType()
        {
            return attributeType_ != null ? attributeType_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getAttributeTypeOrBuilder()
        {
            return getAttributeType();
        }

        public String getConstructor()
        {
            Object ref = constructor_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                constructor_ = s;
                return s;
            }
        }

        public ByteString getConstructorBytes()
        {
            Object ref = constructor_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                constructor_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public List getFixedArgumentsList()
        {
            return fixedArguments_;
        }

        public List getFixedArgumentsOrBuilderList()
        {
            return fixedArguments_;
        }

        public int getFixedArgumentsCount()
        {
            return fixedArguments_.size();
        }

        public AttributeArgumentDefinition getFixedArguments(int index)
        {
            return (AttributeArgumentDefinition)fixedArguments_.get(index);
        }

        public AttributeArgumentDefinitionOrBuilder getFixedArgumentsOrBuilder(int index)
        {
            return (AttributeArgumentDefinitionOrBuilder)fixedArguments_.get(index);
        }

        public List getNamedArgumentsList()
        {
            return namedArguments_;
        }

        public List getNamedArgumentsOrBuilderList()
        {
            return namedArguments_;
        }

        public int getNamedArgumentsCount()
        {
            return namedArguments_.size();
        }

        public AttributeArgumentDefinition getNamedArguments(int index)
        {
            return (AttributeArgumentDefinition)namedArguments_.get(index);
        }

        public AttributeArgumentDefinitionOrBuilder getNamedArgumentsOrBuilder(int index)
        {
            return (AttributeArgumentDefinitionOrBuilder)namedArguments_.get(index);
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
            if(attributeType_ != null)
                output.writeMessage(1, getAttributeType());
            if(!getConstructorBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, constructor_);
            for(int i = 0; i < fixedArguments_.size(); i++)
                output.writeMessage(3, (MessageLite)fixedArguments_.get(i));

            for(int i = 0; i < namedArguments_.size(); i++)
                output.writeMessage(4, (MessageLite)namedArguments_.get(i));

            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(attributeType_ != null)
                size += CodedOutputStream.computeMessageSize(1, getAttributeType());
            if(!getConstructorBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, constructor_);
            for(int i = 0; i < fixedArguments_.size(); i++)
                size += CodedOutputStream.computeMessageSize(3, (MessageLite)fixedArguments_.get(i));

            for(int i = 0; i < namedArguments_.size(); i++)
                size += CodedOutputStream.computeMessageSize(4, (MessageLite)namedArguments_.get(i));

            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof AttributeDefinition))
                return super.equals(obj);
            AttributeDefinition other = (AttributeDefinition)obj;
            if(hasAttributeType() != other.hasAttributeType())
                return false;
            if(hasAttributeType() && !getAttributeType().equals(other.getAttributeType()))
                return false;
            return getConstructor().equals(other.getConstructor()) && getFixedArgumentsList().equals(other.getFixedArgumentsList()) && getNamedArgumentsList().equals(other.getNamedArgumentsList()) && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(hasAttributeType())
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getAttributeType().hashCode();
            }
            hash = 37 * hash + 2;
            hash = 53 * hash + getConstructor().hashCode();
            if(getFixedArgumentsCount() > 0)
            {
                hash = 37 * hash + 3;
                hash = 53 * hash + getFixedArgumentsList().hashCode();
            }
            if(getNamedArgumentsCount() > 0)
            {
                hash = 37 * hash + 4;
                hash = 53 * hash + getNamedArgumentsList().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static AttributeDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (AttributeDefinition)PARSER.parseFrom(data);
        }

        public static AttributeDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AttributeDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AttributeDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (AttributeDefinition)PARSER.parseFrom(data);
        }

        public static AttributeDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AttributeDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AttributeDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (AttributeDefinition)PARSER.parseFrom(data);
        }

        public static AttributeDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AttributeDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AttributeDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (AttributeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AttributeDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AttributeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static AttributeDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (AttributeDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static AttributeDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AttributeDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static AttributeDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (AttributeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AttributeDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AttributeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AttributeDefinition prototype)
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

        public static AttributeDefinition getDefaultInstance()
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

        public AttributeDefinition getDefaultInstanceForType()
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
        public static final int ATTRIBUTE_TYPE_FIELD_NUMBER = 1;
        private TypeDefinition attributeType_;
        public static final int CONSTRUCTOR_FIELD_NUMBER = 2;
        private volatile Object constructor_;
        public static final int FIXED_ARGUMENTS_FIELD_NUMBER = 3;
        private List fixedArguments_;
        public static final int NAMED_ARGUMENTS_FIELD_NUMBER = 4;
        private List namedArguments_;
        private byte memoizedIsInitialized;
        private static final AttributeDefinition DEFAULT_INSTANCE = new AttributeDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public AttributeDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new AttributeDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;















        private AttributeDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private AttributeDefinition()
        {
            memoizedIsInitialized = -1;
            constructor_ = "";
            fixedArguments_ = Collections.emptyList();
            namedArguments_ = Collections.emptyList();
        }

        private AttributeDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        TypeDefinition.Builder subBuilder = null;
                        if(attributeType_ != null)
                            subBuilder = attributeType_.toBuilder();
                        attributeType_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(attributeType_);
                            attributeType_ = subBuilder.buildPartial();
                        }
                        break;

                    case 18: // '\022'
                        String s = input.readStringRequireUtf8();
                        constructor_ = s;
                        break;

                    case 26: // '\032'
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            fixedArguments_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        fixedArguments_.add(input.readMessage(AttributeArgumentDefinition.parser(), extensionRegistry));
                        break;

                    case 34: // '"'
                        if((mutable_bitField0_ & 2) == 0)
                        {
                            namedArguments_ = new ArrayList();
                            mutable_bitField0_ |= 2;
                        }
                        namedArguments_.add(input.readMessage(AttributeArgumentDefinition.parser(), extensionRegistry));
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
                fixedArguments_ = Collections.unmodifiableList(fixedArguments_);
            if((mutable_bitField0_ & 2) != 0)
                namedArguments_ = Collections.unmodifiableList(namedArguments_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_400;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                fixedArguments_ = Collections.unmodifiableList(fixedArguments_);
            if((mutable_bitField0_ & 2) != 0)
                namedArguments_ = Collections.unmodifiableList(namedArguments_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface AttributeDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasAttributeType();

        public abstract TypeDefinition getAttributeType();

        public abstract TypeDefinitionOrBuilder getAttributeTypeOrBuilder();

        public abstract String getConstructor();

        public abstract ByteString getConstructorBytes();

        public abstract List getFixedArgumentsList();

        public abstract AttributeArgumentDefinition getFixedArguments(int i);

        public abstract int getFixedArgumentsCount();

        public abstract List getFixedArgumentsOrBuilderList();

        public abstract AttributeArgumentDefinitionOrBuilder getFixedArgumentsOrBuilder(int i);

        public abstract List getNamedArgumentsList();

        public abstract AttributeArgumentDefinition getNamedArguments(int i);

        public abstract int getNamedArgumentsCount();

        public abstract List getNamedArgumentsOrBuilderList();

        public abstract AttributeArgumentDefinitionOrBuilder getNamedArgumentsOrBuilder(int i);
    }

    public static final class PropertyDefinition extends GeneratedMessageV3
        implements PropertyDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements PropertyDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_PropertyDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_PropertyDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$PropertyDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$PropertyDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoAssemblyAllTypes$PropertyDefinition)
                    getAttributesFieldBuilder();
            }

            public Builder clear()
            {
                super.clear();
                accessibility_ = 0;
                canGet_ = false;
                canSet_ = false;
                isAbstract_ = false;
                isSealed_ = false;
                isExplicitInterfaceImplementation_ = false;
                isOverride_ = false;
                isVirtual_ = false;
                isStatic_ = false;
                isExtern_ = false;
                if(getterBuilder_ == null)
                {
                    getter_ = null;
                } else
                {
                    getter_ = null;
                    getterBuilder_ = null;
                }
                if(setterBuilder_ == null)
                {
                    setter_ = null;
                } else
                {
                    setter_ = null;
                    setterBuilder_ = null;
                }
                if(typeBuilder_ == null)
                {
                    type_ = null;
                } else
                {
                    type_ = null;
                    typeBuilder_ = null;
                }
                typeKind_ = 0;
                name_ = "";
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    attributesBuilder_.clear();
                }
                peToken_ = 0;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_PropertyDefinition_descriptor;
            }

            public PropertyDefinition getDefaultInstanceForType()
            {
                return PropertyDefinition.getDefaultInstance();
            }

            public PropertyDefinition build()
            {
                PropertyDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public PropertyDefinition buildPartial()
            {
                PropertyDefinition result = new PropertyDefinition(this);
                int from_bitField0_ = bitField0_;
                result.accessibility_ = accessibility_;
                result.canGet_ = canGet_;
                result.canSet_ = canSet_;
                result.isAbstract_ = isAbstract_;
                result.isSealed_ = isSealed_;
                result.isExplicitInterfaceImplementation_ = isExplicitInterfaceImplementation_;
                result.isOverride_ = isOverride_;
                result.isVirtual_ = isVirtual_;
                result.isStatic_ = isStatic_;
                result.isExtern_ = isExtern_;
                if(getterBuilder_ == null)
                    result.getter_ = getter_;
                else
                    result.getter_ = (MethodDefinition)getterBuilder_.build();
                if(setterBuilder_ == null)
                    result.setter_ = setter_;
                else
                    result.setter_ = (MethodDefinition)setterBuilder_.build();
                if(typeBuilder_ == null)
                    result.type_ = type_;
                else
                    result.type_ = (TypeDefinition)typeBuilder_.build();
                result.typeKind_ = typeKind_;
                result.name_ = name_;
                if(attributesBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        attributes_ = Collections.unmodifiableList(attributes_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.attributes_ = attributes_;
                } else
                {
                    result.attributes_ = attributesBuilder_.build();
                }
                result.peToken_ = peToken_;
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
                if(other instanceof PropertyDefinition)
                {
                    return mergeFrom((PropertyDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(PropertyDefinition other)
            {
                if(other == PropertyDefinition.getDefaultInstance())
                    return this;
                if(other.accessibility_ != 0)
                    setAccessibilityValue(other.getAccessibilityValue());
                if(other.getCanGet())
                    setCanGet(other.getCanGet());
                if(other.getCanSet())
                    setCanSet(other.getCanSet());
                if(other.getIsAbstract())
                    setIsAbstract(other.getIsAbstract());
                if(other.getIsSealed())
                    setIsSealed(other.getIsSealed());
                if(other.getIsExplicitInterfaceImplementation())
                    setIsExplicitInterfaceImplementation(other.getIsExplicitInterfaceImplementation());
                if(other.getIsOverride())
                    setIsOverride(other.getIsOverride());
                if(other.getIsVirtual())
                    setIsVirtual(other.getIsVirtual());
                if(other.getIsStatic())
                    setIsStatic(other.getIsStatic());
                if(other.getIsExtern())
                    setIsExtern(other.getIsExtern());
                if(other.hasGetter())
                    mergeGetter(other.getGetter());
                if(other.hasSetter())
                    mergeSetter(other.getSetter());
                if(other.hasType())
                    mergeType(other.getType());
                if(other.typeKind_ != 0)
                    setTypeKindValue(other.getTypeKindValue());
                if(!other.getName().isEmpty())
                {
                    name_ = other.name_;
                    onChanged();
                }
                if(attributesBuilder_ == null)
                {
                    if(!other.attributes_.isEmpty())
                    {
                        if(attributes_.isEmpty())
                        {
                            attributes_ = other.attributes_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureAttributesIsMutable();
                            attributes_.addAll(other.attributes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.attributes_.isEmpty())
                    if(attributesBuilder_.isEmpty())
                    {
                        attributesBuilder_.dispose();
                        attributesBuilder_ = null;
                        attributes_ = other.attributes_;
                        bitField0_ = bitField0_ & -2;
                        attributesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$PropertyDefinition ? getAttributesFieldBuilder() : null;
                    } else
                    {
                        attributesBuilder_.addAllMessages(other.attributes_);
                    }
                if(other.getPeToken() != 0)
                    setPeToken(other.getPeToken());
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$13000);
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
                PropertyDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (PropertyDefinition)PropertyDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (PropertyDefinition)e.getUnfinishedMessage();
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

            public int getAccessibilityValue()
            {
                return accessibility_;
            }

            public Builder setAccessibilityValue(int value)
            {
                accessibility_ = value;
                onChanged();
                return this;
            }

            public Accessibility getAccessibility()
            {
                Accessibility result = Accessibility.valueOf(accessibility_);
                return result != null ? result : Accessibility.UNRECOGNIZED;
            }

            public Builder setAccessibility(Accessibility value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    accessibility_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearAccessibility()
            {
                accessibility_ = 0;
                onChanged();
                return this;
            }

            public boolean getCanGet()
            {
                return canGet_;
            }

            public Builder setCanGet(boolean value)
            {
                canGet_ = value;
                onChanged();
                return this;
            }

            public Builder clearCanGet()
            {
                canGet_ = false;
                onChanged();
                return this;
            }

            public boolean getCanSet()
            {
                return canSet_;
            }

            public Builder setCanSet(boolean value)
            {
                canSet_ = value;
                onChanged();
                return this;
            }

            public Builder clearCanSet()
            {
                canSet_ = false;
                onChanged();
                return this;
            }

            public boolean getIsAbstract()
            {
                return isAbstract_;
            }

            public Builder setIsAbstract(boolean value)
            {
                isAbstract_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsAbstract()
            {
                isAbstract_ = false;
                onChanged();
                return this;
            }

            public boolean getIsSealed()
            {
                return isSealed_;
            }

            public Builder setIsSealed(boolean value)
            {
                isSealed_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsSealed()
            {
                isSealed_ = false;
                onChanged();
                return this;
            }

            public boolean getIsExplicitInterfaceImplementation()
            {
                return isExplicitInterfaceImplementation_;
            }

            public Builder setIsExplicitInterfaceImplementation(boolean value)
            {
                isExplicitInterfaceImplementation_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsExplicitInterfaceImplementation()
            {
                isExplicitInterfaceImplementation_ = false;
                onChanged();
                return this;
            }

            public boolean getIsOverride()
            {
                return isOverride_;
            }

            public Builder setIsOverride(boolean value)
            {
                isOverride_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsOverride()
            {
                isOverride_ = false;
                onChanged();
                return this;
            }

            public boolean getIsVirtual()
            {
                return isVirtual_;
            }

            public Builder setIsVirtual(boolean value)
            {
                isVirtual_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsVirtual()
            {
                isVirtual_ = false;
                onChanged();
                return this;
            }

            public boolean getIsStatic()
            {
                return isStatic_;
            }

            public Builder setIsStatic(boolean value)
            {
                isStatic_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsStatic()
            {
                isStatic_ = false;
                onChanged();
                return this;
            }

            public boolean getIsExtern()
            {
                return isExtern_;
            }

            public Builder setIsExtern(boolean value)
            {
                isExtern_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsExtern()
            {
                isExtern_ = false;
                onChanged();
                return this;
            }

            public boolean hasGetter()
            {
                return getterBuilder_ != null || getter_ != null;
            }

            public MethodDefinition getGetter()
            {
                if(getterBuilder_ == null)
                    return getter_ != null ? getter_ : MethodDefinition.getDefaultInstance();
                else
                    return (MethodDefinition)getterBuilder_.getMessage();
            }

            public Builder setGetter(MethodDefinition value)
            {
                if(getterBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    getter_ = value;
                    onChanged();
                } else
                {
                    getterBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setGetter(MethodDefinition.Builder builderForValue)
            {
                if(getterBuilder_ == null)
                {
                    getter_ = builderForValue.build();
                    onChanged();
                } else
                {
                    getterBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeGetter(MethodDefinition value)
            {
                if(getterBuilder_ == null)
                {
                    if(getter_ != null)
                        getter_ = MethodDefinition.newBuilder(getter_).mergeFrom(value).buildPartial();
                    else
                        getter_ = value;
                    onChanged();
                } else
                {
                    getterBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearGetter()
            {
                if(getterBuilder_ == null)
                {
                    getter_ = null;
                    onChanged();
                } else
                {
                    getter_ = null;
                    getterBuilder_ = null;
                }
                return this;
            }

            public MethodDefinition.Builder getGetterBuilder()
            {
                onChanged();
                return (MethodDefinition.Builder)getGetterFieldBuilder().getBuilder();
            }

            public MethodDefinitionOrBuilder getGetterOrBuilder()
            {
                if(getterBuilder_ != null)
                    return (MethodDefinitionOrBuilder)getterBuilder_.getMessageOrBuilder();
                else
                    return getter_ != null ? getter_ : MethodDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getGetterFieldBuilder()
            {
                if(getterBuilder_ == null)
                {
                    getterBuilder_ = new SingleFieldBuilderV3(getGetter(), getParentForChildren(), isClean());
                    getter_ = null;
                }
                return getterBuilder_;
            }

            public boolean hasSetter()
            {
                return setterBuilder_ != null || setter_ != null;
            }

            public MethodDefinition getSetter()
            {
                if(setterBuilder_ == null)
                    return setter_ != null ? setter_ : MethodDefinition.getDefaultInstance();
                else
                    return (MethodDefinition)setterBuilder_.getMessage();
            }

            public Builder setSetter(MethodDefinition value)
            {
                if(setterBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    setter_ = value;
                    onChanged();
                } else
                {
                    setterBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setSetter(MethodDefinition.Builder builderForValue)
            {
                if(setterBuilder_ == null)
                {
                    setter_ = builderForValue.build();
                    onChanged();
                } else
                {
                    setterBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeSetter(MethodDefinition value)
            {
                if(setterBuilder_ == null)
                {
                    if(setter_ != null)
                        setter_ = MethodDefinition.newBuilder(setter_).mergeFrom(value).buildPartial();
                    else
                        setter_ = value;
                    onChanged();
                } else
                {
                    setterBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearSetter()
            {
                if(setterBuilder_ == null)
                {
                    setter_ = null;
                    onChanged();
                } else
                {
                    setter_ = null;
                    setterBuilder_ = null;
                }
                return this;
            }

            public MethodDefinition.Builder getSetterBuilder()
            {
                onChanged();
                return (MethodDefinition.Builder)getSetterFieldBuilder().getBuilder();
            }

            public MethodDefinitionOrBuilder getSetterOrBuilder()
            {
                if(setterBuilder_ != null)
                    return (MethodDefinitionOrBuilder)setterBuilder_.getMessageOrBuilder();
                else
                    return setter_ != null ? setter_ : MethodDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getSetterFieldBuilder()
            {
                if(setterBuilder_ == null)
                {
                    setterBuilder_ = new SingleFieldBuilderV3(getSetter(), getParentForChildren(), isClean());
                    setter_ = null;
                }
                return setterBuilder_;
            }

            public boolean hasType()
            {
                return typeBuilder_ != null || type_ != null;
            }

            public TypeDefinition getType()
            {
                if(typeBuilder_ == null)
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)typeBuilder_.getMessage();
            }

            public Builder setType(TypeDefinition value)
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

            public Builder setType(TypeDefinition.Builder builderForValue)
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

            public Builder mergeType(TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(type_ != null)
                        type_ = TypeDefinition.newBuilder(type_).mergeFrom(value).buildPartial();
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

            public TypeDefinition.Builder getTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getTypeOrBuilder()
            {
                if(typeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)typeBuilder_.getMessageOrBuilder();
                else
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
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

            public int getTypeKindValue()
            {
                return typeKind_;
            }

            public Builder setTypeKindValue(int value)
            {
                typeKind_ = value;
                onChanged();
                return this;
            }

            public TypeKindDef getTypeKind()
            {
                TypeKindDef result = TypeKindDef.valueOf(typeKind_);
                return result != null ? result : TypeKindDef.UNRECOGNIZED;
            }

            public Builder setTypeKind(TypeKindDef value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    typeKind_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearTypeKind()
            {
                typeKind_ = 0;
                onChanged();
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
                name_ = PropertyDefinition.getDefaultInstance().getName();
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
                    PropertyDefinition.checkByteStringIsUtf8(value);
                    name_ = value;
                    onChanged();
                    return this;
                }
            }

            private void ensureAttributesIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    attributes_ = new ArrayList(attributes_);
                    bitField0_ |= 1;
                }
            }

            public List getAttributesList()
            {
                if(attributesBuilder_ == null)
                    return Collections.unmodifiableList(attributes_);
                else
                    return attributesBuilder_.getMessageList();
            }

            public int getAttributesCount()
            {
                if(attributesBuilder_ == null)
                    return attributes_.size();
                else
                    return attributesBuilder_.getCount();
            }

            public AttributeDefinition getAttributes(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinition)attributes_.get(index);
                else
                    return (AttributeDefinition)attributesBuilder_.getMessage(index);
            }

            public Builder setAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.set(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllAttributes(Iterable values)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, attributes_);
                    onChanged();
                } else
                {
                    attributesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearAttributes()
            {
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    attributesBuilder_.clear();
                }
                return this;
            }

            public Builder removeAttributes(int index)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.remove(index);
                    onChanged();
                } else
                {
                    attributesBuilder_.remove(index);
                }
                return this;
            }

            public AttributeDefinition.Builder getAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().getBuilder(index);
            }

            public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinitionOrBuilder)attributes_.get(index);
                else
                    return (AttributeDefinitionOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
            }

            public List getAttributesOrBuilderList()
            {
                if(attributesBuilder_ != null)
                    return attributesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(attributes_);
            }

            public AttributeDefinition.Builder addAttributesBuilder()
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(AttributeDefinition.getDefaultInstance());
            }

            public AttributeDefinition.Builder addAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(index, AttributeDefinition.getDefaultInstance());
            }

            public List getAttributesBuilderList()
            {
                return getAttributesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getAttributesFieldBuilder()
            {
                if(attributesBuilder_ == null)
                {
                    attributesBuilder_ = new RepeatedFieldBuilderV3(attributes_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    attributes_ = null;
                }
                return attributesBuilder_;
            }

            public int getPeToken()
            {
                return peToken_;
            }

            public Builder setPeToken(int value)
            {
                peToken_ = value;
                onChanged();
                return this;
            }

            public Builder clearPeToken()
            {
                peToken_ = 0;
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

            private int bitField0_;
            private int accessibility_;
            private boolean canGet_;
            private boolean canSet_;
            private boolean isAbstract_;
            private boolean isSealed_;
            private boolean isExplicitInterfaceImplementation_;
            private boolean isOverride_;
            private boolean isVirtual_;
            private boolean isStatic_;
            private boolean isExtern_;
            private MethodDefinition getter_;
            private SingleFieldBuilderV3 getterBuilder_;
            private MethodDefinition setter_;
            private SingleFieldBuilderV3 setterBuilder_;
            private TypeDefinition type_;
            private SingleFieldBuilderV3 typeBuilder_;
            private int typeKind_;
            private Object name_;
            private List attributes_;
            private RepeatedFieldBuilderV3 attributesBuilder_;
            private int peToken_;

            private Builder()
            {
                accessibility_ = 0;
                typeKind_ = 0;
                name_ = "";
                attributes_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                accessibility_ = 0;
                typeKind_ = 0;
                name_ = "";
                attributes_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new PropertyDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_PropertyDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_PropertyDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$PropertyDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$PropertyDefinition$Builder);
        }

        public int getAccessibilityValue()
        {
            return accessibility_;
        }

        public Accessibility getAccessibility()
        {
            Accessibility result = Accessibility.valueOf(accessibility_);
            return result != null ? result : Accessibility.UNRECOGNIZED;
        }

        public boolean getCanGet()
        {
            return canGet_;
        }

        public boolean getCanSet()
        {
            return canSet_;
        }

        public boolean getIsAbstract()
        {
            return isAbstract_;
        }

        public boolean getIsSealed()
        {
            return isSealed_;
        }

        public boolean getIsExplicitInterfaceImplementation()
        {
            return isExplicitInterfaceImplementation_;
        }

        public boolean getIsOverride()
        {
            return isOverride_;
        }

        public boolean getIsVirtual()
        {
            return isVirtual_;
        }

        public boolean getIsStatic()
        {
            return isStatic_;
        }

        public boolean getIsExtern()
        {
            return isExtern_;
        }

        public boolean hasGetter()
        {
            return getter_ != null;
        }

        public MethodDefinition getGetter()
        {
            return getter_ != null ? getter_ : MethodDefinition.getDefaultInstance();
        }

        public MethodDefinitionOrBuilder getGetterOrBuilder()
        {
            return getGetter();
        }

        public boolean hasSetter()
        {
            return setter_ != null;
        }

        public MethodDefinition getSetter()
        {
            return setter_ != null ? setter_ : MethodDefinition.getDefaultInstance();
        }

        public MethodDefinitionOrBuilder getSetterOrBuilder()
        {
            return getSetter();
        }

        public boolean hasType()
        {
            return type_ != null;
        }

        public TypeDefinition getType()
        {
            return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getTypeOrBuilder()
        {
            return getType();
        }

        public int getTypeKindValue()
        {
            return typeKind_;
        }

        public TypeKindDef getTypeKind()
        {
            TypeKindDef result = TypeKindDef.valueOf(typeKind_);
            return result != null ? result : TypeKindDef.UNRECOGNIZED;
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

        public List getAttributesList()
        {
            return attributes_;
        }

        public List getAttributesOrBuilderList()
        {
            return attributes_;
        }

        public int getAttributesCount()
        {
            return attributes_.size();
        }

        public AttributeDefinition getAttributes(int index)
        {
            return (AttributeDefinition)attributes_.get(index);
        }

        public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
        {
            return (AttributeDefinitionOrBuilder)attributes_.get(index);
        }

        public int getPeToken()
        {
            return peToken_;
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
            if(accessibility_ != Accessibility.NONE.getNumber())
                output.writeEnum(1, accessibility_);
            if(canGet_)
                output.writeBool(2, canGet_);
            if(canSet_)
                output.writeBool(3, canSet_);
            if(isAbstract_)
                output.writeBool(4, isAbstract_);
            if(isSealed_)
                output.writeBool(5, isSealed_);
            if(isExplicitInterfaceImplementation_)
                output.writeBool(6, isExplicitInterfaceImplementation_);
            if(isOverride_)
                output.writeBool(7, isOverride_);
            if(isVirtual_)
                output.writeBool(8, isVirtual_);
            if(isStatic_)
                output.writeBool(9, isStatic_);
            if(getter_ != null)
                output.writeMessage(10, getGetter());
            if(setter_ != null)
                output.writeMessage(11, getSetter());
            if(type_ != null)
                output.writeMessage(12, getType());
            if(!getNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 13, name_);
            if(typeKind_ != TypeKindDef.NO_TYPE.getNumber())
                output.writeEnum(14, typeKind_);
            if(isExtern_)
                output.writeBool(15, isExtern_);
            for(int i = 0; i < attributes_.size(); i++)
                output.writeMessage(16, (MessageLite)attributes_.get(i));

            if(peToken_ != 0)
                output.writeInt32(17, peToken_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(accessibility_ != Accessibility.NONE.getNumber())
                size += CodedOutputStream.computeEnumSize(1, accessibility_);
            if(canGet_)
                size += CodedOutputStream.computeBoolSize(2, canGet_);
            if(canSet_)
                size += CodedOutputStream.computeBoolSize(3, canSet_);
            if(isAbstract_)
                size += CodedOutputStream.computeBoolSize(4, isAbstract_);
            if(isSealed_)
                size += CodedOutputStream.computeBoolSize(5, isSealed_);
            if(isExplicitInterfaceImplementation_)
                size += CodedOutputStream.computeBoolSize(6, isExplicitInterfaceImplementation_);
            if(isOverride_)
                size += CodedOutputStream.computeBoolSize(7, isOverride_);
            if(isVirtual_)
                size += CodedOutputStream.computeBoolSize(8, isVirtual_);
            if(isStatic_)
                size += CodedOutputStream.computeBoolSize(9, isStatic_);
            if(getter_ != null)
                size += CodedOutputStream.computeMessageSize(10, getGetter());
            if(setter_ != null)
                size += CodedOutputStream.computeMessageSize(11, getSetter());
            if(type_ != null)
                size += CodedOutputStream.computeMessageSize(12, getType());
            if(!getNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(13, name_);
            if(typeKind_ != TypeKindDef.NO_TYPE.getNumber())
                size += CodedOutputStream.computeEnumSize(14, typeKind_);
            if(isExtern_)
                size += CodedOutputStream.computeBoolSize(15, isExtern_);
            for(int i = 0; i < attributes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(16, (MessageLite)attributes_.get(i));

            if(peToken_ != 0)
                size += CodedOutputStream.computeInt32Size(17, peToken_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof PropertyDefinition))
                return super.equals(obj);
            PropertyDefinition other = (PropertyDefinition)obj;
            if(accessibility_ != other.accessibility_ || getCanGet() != other.getCanGet() || getCanSet() != other.getCanSet() || getIsAbstract() != other.getIsAbstract())
                return false;
            if(getIsSealed() != other.getIsSealed() || getIsExplicitInterfaceImplementation() != other.getIsExplicitInterfaceImplementation() || getIsOverride() != other.getIsOverride() || getIsVirtual() != other.getIsVirtual())
                return false;
            if(getIsStatic() != other.getIsStatic() || getIsExtern() != other.getIsExtern() || hasGetter() != other.hasGetter())
                return false;
            if(hasGetter() && !getGetter().equals(other.getGetter()))
                return false;
            if(hasSetter() != other.hasSetter())
                return false;
            if(hasSetter() && !getSetter().equals(other.getSetter()))
                return false;
            if(hasType() != other.hasType())
                return false;
            if(hasType() && !getType().equals(other.getType()))
                return false;
            if(typeKind_ != other.typeKind_ || !getName().equals(other.getName()) || !getAttributesList().equals(other.getAttributesList()) || getPeToken() != other.getPeToken())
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
            hash = 53 * hash + accessibility_;
            hash = 37 * hash + 2;
            hash = 53 * hash + Internal.hashBoolean(getCanGet());
            hash = 37 * hash + 3;
            hash = 53 * hash + Internal.hashBoolean(getCanSet());
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getIsAbstract());
            hash = 37 * hash + 5;
            hash = 53 * hash + Internal.hashBoolean(getIsSealed());
            hash = 37 * hash + 6;
            hash = 53 * hash + Internal.hashBoolean(getIsExplicitInterfaceImplementation());
            hash = 37 * hash + 7;
            hash = 53 * hash + Internal.hashBoolean(getIsOverride());
            hash = 37 * hash + 8;
            hash = 53 * hash + Internal.hashBoolean(getIsVirtual());
            hash = 37 * hash + 9;
            hash = 53 * hash + Internal.hashBoolean(getIsStatic());
            hash = 37 * hash + 15;
            hash = 53 * hash + Internal.hashBoolean(getIsExtern());
            if(hasGetter())
            {
                hash = 37 * hash + 10;
                hash = 53 * hash + getGetter().hashCode();
            }
            if(hasSetter())
            {
                hash = 37 * hash + 11;
                hash = 53 * hash + getSetter().hashCode();
            }
            if(hasType())
            {
                hash = 37 * hash + 12;
                hash = 53 * hash + getType().hashCode();
            }
            hash = 37 * hash + 14;
            hash = 53 * hash + typeKind_;
            hash = 37 * hash + 13;
            hash = 53 * hash + getName().hashCode();
            if(getAttributesCount() > 0)
            {
                hash = 37 * hash + 16;
                hash = 53 * hash + getAttributesList().hashCode();
            }
            hash = 37 * hash + 17;
            hash = 53 * hash + getPeToken();
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static PropertyDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (PropertyDefinition)PARSER.parseFrom(data);
        }

        public static PropertyDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (PropertyDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static PropertyDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (PropertyDefinition)PARSER.parseFrom(data);
        }

        public static PropertyDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (PropertyDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static PropertyDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (PropertyDefinition)PARSER.parseFrom(data);
        }

        public static PropertyDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (PropertyDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static PropertyDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (PropertyDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static PropertyDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (PropertyDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static PropertyDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (PropertyDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static PropertyDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (PropertyDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static PropertyDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (PropertyDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static PropertyDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (PropertyDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(PropertyDefinition prototype)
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

        public static PropertyDefinition getDefaultInstance()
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

        public PropertyDefinition getDefaultInstanceForType()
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
        public static final int ACCESSIBILITY_FIELD_NUMBER = 1;
        private int accessibility_;
        public static final int CAN_GET_FIELD_NUMBER = 2;
        private boolean canGet_;
        public static final int CAN_SET_FIELD_NUMBER = 3;
        private boolean canSet_;
        public static final int IS_ABSTRACT_FIELD_NUMBER = 4;
        private boolean isAbstract_;
        public static final int IS_SEALED_FIELD_NUMBER = 5;
        private boolean isSealed_;
        public static final int IS_EXPLICIT_INTERFACE_IMPLEMENTATION_FIELD_NUMBER = 6;
        private boolean isExplicitInterfaceImplementation_;
        public static final int IS_OVERRIDE_FIELD_NUMBER = 7;
        private boolean isOverride_;
        public static final int IS_VIRTUAL_FIELD_NUMBER = 8;
        private boolean isVirtual_;
        public static final int IS_STATIC_FIELD_NUMBER = 9;
        private boolean isStatic_;
        public static final int IS_EXTERN_FIELD_NUMBER = 15;
        private boolean isExtern_;
        public static final int GETTER_FIELD_NUMBER = 10;
        private MethodDefinition getter_;
        public static final int SETTER_FIELD_NUMBER = 11;
        private MethodDefinition setter_;
        public static final int TYPE_FIELD_NUMBER = 12;
        private TypeDefinition type_;
        public static final int TYPE_KIND_FIELD_NUMBER = 14;
        private int typeKind_;
        public static final int NAME_FIELD_NUMBER = 13;
        private volatile Object name_;
        public static final int ATTRIBUTES_FIELD_NUMBER = 16;
        private List attributes_;
        public static final int PE_TOKEN_FIELD_NUMBER = 17;
        private int peToken_;
        private byte memoizedIsInitialized;
        private static final PropertyDefinition DEFAULT_INSTANCE = new PropertyDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public PropertyDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new PropertyDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;




























        private PropertyDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private PropertyDefinition()
        {
            memoizedIsInitialized = -1;
            accessibility_ = 0;
            typeKind_ = 0;
            name_ = "";
            attributes_ = Collections.emptyList();
        }

        private PropertyDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        accessibility_ = rawValue;
                        break;
                    }

                    case 16: // '\020'
                    {
                        canGet_ = input.readBool();
                        break;
                    }

                    case 24: // '\030'
                    {
                        canSet_ = input.readBool();
                        break;
                    }

                    case 32: // ' '
                    {
                        isAbstract_ = input.readBool();
                        break;
                    }

                    case 40: // '('
                    {
                        isSealed_ = input.readBool();
                        break;
                    }

                    case 48: // '0'
                    {
                        isExplicitInterfaceImplementation_ = input.readBool();
                        break;
                    }

                    case 56: // '8'
                    {
                        isOverride_ = input.readBool();
                        break;
                    }

                    case 64: // '@'
                    {
                        isVirtual_ = input.readBool();
                        break;
                    }

                    case 72: // 'H'
                    {
                        isStatic_ = input.readBool();
                        break;
                    }

                    case 82: // 'R'
                    {
                        MethodDefinition.Builder subBuilder = null;
                        if(getter_ != null)
                            subBuilder = getter_.toBuilder();
                        getter_ = (MethodDefinition)input.readMessage(MethodDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(getter_);
                            getter_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 90: // 'Z'
                    {
                        MethodDefinition.Builder subBuilder = null;
                        if(setter_ != null)
                            subBuilder = setter_.toBuilder();
                        setter_ = (MethodDefinition)input.readMessage(MethodDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(setter_);
                            setter_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 98: // 'b'
                    {
                        TypeDefinition.Builder subBuilder = null;
                        if(type_ != null)
                            subBuilder = type_.toBuilder();
                        type_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(type_);
                            type_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 106: // 'j'
                    {
                        String s = input.readStringRequireUtf8();
                        name_ = s;
                        break;
                    }

                    case 112: // 'p'
                    {
                        int rawValue = input.readEnum();
                        typeKind_ = rawValue;
                        break;
                    }

                    case 120: // 'x'
                    {
                        isExtern_ = input.readBool();
                        break;
                    }

                    case 130: 
                    {
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            attributes_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        attributes_.add(input.readMessage(AttributeDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 136: 
                    {
                        peToken_ = input.readInt32();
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
                attributes_ = Collections.unmodifiableList(attributes_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_690;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                attributes_ = Collections.unmodifiableList(attributes_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface PropertyDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getAccessibilityValue();

        public abstract Accessibility getAccessibility();

        public abstract boolean getCanGet();

        public abstract boolean getCanSet();

        public abstract boolean getIsAbstract();

        public abstract boolean getIsSealed();

        public abstract boolean getIsExplicitInterfaceImplementation();

        public abstract boolean getIsOverride();

        public abstract boolean getIsVirtual();

        public abstract boolean getIsStatic();

        public abstract boolean getIsExtern();

        public abstract boolean hasGetter();

        public abstract MethodDefinition getGetter();

        public abstract MethodDefinitionOrBuilder getGetterOrBuilder();

        public abstract boolean hasSetter();

        public abstract MethodDefinition getSetter();

        public abstract MethodDefinitionOrBuilder getSetterOrBuilder();

        public abstract boolean hasType();

        public abstract TypeDefinition getType();

        public abstract TypeDefinitionOrBuilder getTypeOrBuilder();

        public abstract int getTypeKindValue();

        public abstract TypeKindDef getTypeKind();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract List getAttributesList();

        public abstract AttributeDefinition getAttributes(int i);

        public abstract int getAttributesCount();

        public abstract List getAttributesOrBuilderList();

        public abstract AttributeDefinitionOrBuilder getAttributesOrBuilder(int i);

        public abstract int getPeToken();
    }

    public static final class FieldDefinition extends GeneratedMessageV3
        implements FieldDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements FieldDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_FieldDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_FieldDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$FieldDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$FieldDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoAssemblyAllTypes$FieldDefinition)
                    getAttributesFieldBuilder();
            }

            public Builder clear()
            {
                super.clear();
                accessibility_ = 0;
                isAbstract_ = false;
                isSealed_ = false;
                isExplicitInterfaceImplementation_ = false;
                isOverride_ = false;
                isVirtual_ = false;
                isConst_ = false;
                isReadOnly_ = false;
                isStatic_ = false;
                if(typeBuilder_ == null)
                {
                    type_ = null;
                } else
                {
                    type_ = null;
                    typeBuilder_ = null;
                }
                typeKind_ = 0;
                name_ = "";
                fullName_ = "";
                if(declaringTypeBuilder_ == null)
                {
                    declaringType_ = null;
                } else
                {
                    declaringType_ = null;
                    declaringTypeBuilder_ = null;
                }
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    attributesBuilder_.clear();
                }
                peToken_ = 0;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_FieldDefinition_descriptor;
            }

            public FieldDefinition getDefaultInstanceForType()
            {
                return FieldDefinition.getDefaultInstance();
            }

            public FieldDefinition build()
            {
                FieldDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public FieldDefinition buildPartial()
            {
                FieldDefinition result = new FieldDefinition(this);
                int from_bitField0_ = bitField0_;
                result.accessibility_ = accessibility_;
                result.isAbstract_ = isAbstract_;
                result.isSealed_ = isSealed_;
                result.isExplicitInterfaceImplementation_ = isExplicitInterfaceImplementation_;
                result.isOverride_ = isOverride_;
                result.isVirtual_ = isVirtual_;
                result.isConst_ = isConst_;
                result.isReadOnly_ = isReadOnly_;
                result.isStatic_ = isStatic_;
                if(typeBuilder_ == null)
                    result.type_ = type_;
                else
                    result.type_ = (TypeDefinition)typeBuilder_.build();
                result.typeKind_ = typeKind_;
                result.name_ = name_;
                result.fullName_ = fullName_;
                if(declaringTypeBuilder_ == null)
                    result.declaringType_ = declaringType_;
                else
                    result.declaringType_ = (TypeDefinition)declaringTypeBuilder_.build();
                if(attributesBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        attributes_ = Collections.unmodifiableList(attributes_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.attributes_ = attributes_;
                } else
                {
                    result.attributes_ = attributesBuilder_.build();
                }
                result.peToken_ = peToken_;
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
                if(other instanceof FieldDefinition)
                {
                    return mergeFrom((FieldDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(FieldDefinition other)
            {
                if(other == FieldDefinition.getDefaultInstance())
                    return this;
                if(other.accessibility_ != 0)
                    setAccessibilityValue(other.getAccessibilityValue());
                if(other.getIsAbstract())
                    setIsAbstract(other.getIsAbstract());
                if(other.getIsSealed())
                    setIsSealed(other.getIsSealed());
                if(other.getIsExplicitInterfaceImplementation())
                    setIsExplicitInterfaceImplementation(other.getIsExplicitInterfaceImplementation());
                if(other.getIsOverride())
                    setIsOverride(other.getIsOverride());
                if(other.getIsVirtual())
                    setIsVirtual(other.getIsVirtual());
                if(other.getIsConst())
                    setIsConst(other.getIsConst());
                if(other.getIsReadOnly())
                    setIsReadOnly(other.getIsReadOnly());
                if(other.getIsStatic())
                    setIsStatic(other.getIsStatic());
                if(other.hasType())
                    mergeType(other.getType());
                if(other.typeKind_ != 0)
                    setTypeKindValue(other.getTypeKindValue());
                if(!other.getName().isEmpty())
                {
                    name_ = other.name_;
                    onChanged();
                }
                if(!other.getFullName().isEmpty())
                {
                    fullName_ = other.fullName_;
                    onChanged();
                }
                if(other.hasDeclaringType())
                    mergeDeclaringType(other.getDeclaringType());
                if(attributesBuilder_ == null)
                {
                    if(!other.attributes_.isEmpty())
                    {
                        if(attributes_.isEmpty())
                        {
                            attributes_ = other.attributes_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureAttributesIsMutable();
                            attributes_.addAll(other.attributes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.attributes_.isEmpty())
                    if(attributesBuilder_.isEmpty())
                    {
                        attributesBuilder_.dispose();
                        attributesBuilder_ = null;
                        attributes_ = other.attributes_;
                        bitField0_ = bitField0_ & -2;
                        attributesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$FieldDefinition ? getAttributesFieldBuilder() : null;
                    } else
                    {
                        attributesBuilder_.addAllMessages(other.attributes_);
                    }
                if(other.getPeToken() != 0)
                    setPeToken(other.getPeToken());
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$10200);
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
                FieldDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (FieldDefinition)FieldDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (FieldDefinition)e.getUnfinishedMessage();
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

            public int getAccessibilityValue()
            {
                return accessibility_;
            }

            public Builder setAccessibilityValue(int value)
            {
                accessibility_ = value;
                onChanged();
                return this;
            }

            public Accessibility getAccessibility()
            {
                Accessibility result = Accessibility.valueOf(accessibility_);
                return result != null ? result : Accessibility.UNRECOGNIZED;
            }

            public Builder setAccessibility(Accessibility value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    accessibility_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearAccessibility()
            {
                accessibility_ = 0;
                onChanged();
                return this;
            }

            public boolean getIsAbstract()
            {
                return isAbstract_;
            }

            public Builder setIsAbstract(boolean value)
            {
                isAbstract_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsAbstract()
            {
                isAbstract_ = false;
                onChanged();
                return this;
            }

            public boolean getIsSealed()
            {
                return isSealed_;
            }

            public Builder setIsSealed(boolean value)
            {
                isSealed_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsSealed()
            {
                isSealed_ = false;
                onChanged();
                return this;
            }

            public boolean getIsExplicitInterfaceImplementation()
            {
                return isExplicitInterfaceImplementation_;
            }

            public Builder setIsExplicitInterfaceImplementation(boolean value)
            {
                isExplicitInterfaceImplementation_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsExplicitInterfaceImplementation()
            {
                isExplicitInterfaceImplementation_ = false;
                onChanged();
                return this;
            }

            public boolean getIsOverride()
            {
                return isOverride_;
            }

            public Builder setIsOverride(boolean value)
            {
                isOverride_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsOverride()
            {
                isOverride_ = false;
                onChanged();
                return this;
            }

            public boolean getIsVirtual()
            {
                return isVirtual_;
            }

            public Builder setIsVirtual(boolean value)
            {
                isVirtual_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsVirtual()
            {
                isVirtual_ = false;
                onChanged();
                return this;
            }

            public boolean getIsConst()
            {
                return isConst_;
            }

            public Builder setIsConst(boolean value)
            {
                isConst_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsConst()
            {
                isConst_ = false;
                onChanged();
                return this;
            }

            public boolean getIsReadOnly()
            {
                return isReadOnly_;
            }

            public Builder setIsReadOnly(boolean value)
            {
                isReadOnly_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsReadOnly()
            {
                isReadOnly_ = false;
                onChanged();
                return this;
            }

            public boolean getIsStatic()
            {
                return isStatic_;
            }

            public Builder setIsStatic(boolean value)
            {
                isStatic_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsStatic()
            {
                isStatic_ = false;
                onChanged();
                return this;
            }

            public boolean hasType()
            {
                return typeBuilder_ != null || type_ != null;
            }

            public TypeDefinition getType()
            {
                if(typeBuilder_ == null)
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)typeBuilder_.getMessage();
            }

            public Builder setType(TypeDefinition value)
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

            public Builder setType(TypeDefinition.Builder builderForValue)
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

            public Builder mergeType(TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(type_ != null)
                        type_ = TypeDefinition.newBuilder(type_).mergeFrom(value).buildPartial();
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

            public TypeDefinition.Builder getTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getTypeOrBuilder()
            {
                if(typeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)typeBuilder_.getMessageOrBuilder();
                else
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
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

            public int getTypeKindValue()
            {
                return typeKind_;
            }

            public Builder setTypeKindValue(int value)
            {
                typeKind_ = value;
                onChanged();
                return this;
            }

            public TypeKindDef getTypeKind()
            {
                TypeKindDef result = TypeKindDef.valueOf(typeKind_);
                return result != null ? result : TypeKindDef.UNRECOGNIZED;
            }

            public Builder setTypeKind(TypeKindDef value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    typeKind_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearTypeKind()
            {
                typeKind_ = 0;
                onChanged();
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
                name_ = FieldDefinition.getDefaultInstance().getName();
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
                    FieldDefinition.checkByteStringIsUtf8(value);
                    name_ = value;
                    onChanged();
                    return this;
                }
            }

            public String getFullName()
            {
                Object ref = fullName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    fullName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getFullNameBytes()
            {
                Object ref = fullName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    fullName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setFullName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    fullName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearFullName()
            {
                fullName_ = FieldDefinition.getDefaultInstance().getFullName();
                onChanged();
                return this;
            }

            public Builder setFullNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    FieldDefinition.checkByteStringIsUtf8(value);
                    fullName_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean hasDeclaringType()
            {
                return declaringTypeBuilder_ != null || declaringType_ != null;
            }

            public TypeDefinition getDeclaringType()
            {
                if(declaringTypeBuilder_ == null)
                    return declaringType_ != null ? declaringType_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)declaringTypeBuilder_.getMessage();
            }

            public Builder setDeclaringType(TypeDefinition value)
            {
                if(declaringTypeBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    declaringType_ = value;
                    onChanged();
                } else
                {
                    declaringTypeBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setDeclaringType(TypeDefinition.Builder builderForValue)
            {
                if(declaringTypeBuilder_ == null)
                {
                    declaringType_ = builderForValue.build();
                    onChanged();
                } else
                {
                    declaringTypeBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeDeclaringType(TypeDefinition value)
            {
                if(declaringTypeBuilder_ == null)
                {
                    if(declaringType_ != null)
                        declaringType_ = TypeDefinition.newBuilder(declaringType_).mergeFrom(value).buildPartial();
                    else
                        declaringType_ = value;
                    onChanged();
                } else
                {
                    declaringTypeBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearDeclaringType()
            {
                if(declaringTypeBuilder_ == null)
                {
                    declaringType_ = null;
                    onChanged();
                } else
                {
                    declaringType_ = null;
                    declaringTypeBuilder_ = null;
                }
                return this;
            }

            public TypeDefinition.Builder getDeclaringTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getDeclaringTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getDeclaringTypeOrBuilder()
            {
                if(declaringTypeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)declaringTypeBuilder_.getMessageOrBuilder();
                else
                    return declaringType_ != null ? declaringType_ : TypeDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getDeclaringTypeFieldBuilder()
            {
                if(declaringTypeBuilder_ == null)
                {
                    declaringTypeBuilder_ = new SingleFieldBuilderV3(getDeclaringType(), getParentForChildren(), isClean());
                    declaringType_ = null;
                }
                return declaringTypeBuilder_;
            }

            private void ensureAttributesIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    attributes_ = new ArrayList(attributes_);
                    bitField0_ |= 1;
                }
            }

            public List getAttributesList()
            {
                if(attributesBuilder_ == null)
                    return Collections.unmodifiableList(attributes_);
                else
                    return attributesBuilder_.getMessageList();
            }

            public int getAttributesCount()
            {
                if(attributesBuilder_ == null)
                    return attributes_.size();
                else
                    return attributesBuilder_.getCount();
            }

            public AttributeDefinition getAttributes(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinition)attributes_.get(index);
                else
                    return (AttributeDefinition)attributesBuilder_.getMessage(index);
            }

            public Builder setAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.set(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllAttributes(Iterable values)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, attributes_);
                    onChanged();
                } else
                {
                    attributesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearAttributes()
            {
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    attributesBuilder_.clear();
                }
                return this;
            }

            public Builder removeAttributes(int index)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.remove(index);
                    onChanged();
                } else
                {
                    attributesBuilder_.remove(index);
                }
                return this;
            }

            public AttributeDefinition.Builder getAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().getBuilder(index);
            }

            public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinitionOrBuilder)attributes_.get(index);
                else
                    return (AttributeDefinitionOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
            }

            public List getAttributesOrBuilderList()
            {
                if(attributesBuilder_ != null)
                    return attributesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(attributes_);
            }

            public AttributeDefinition.Builder addAttributesBuilder()
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(AttributeDefinition.getDefaultInstance());
            }

            public AttributeDefinition.Builder addAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(index, AttributeDefinition.getDefaultInstance());
            }

            public List getAttributesBuilderList()
            {
                return getAttributesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getAttributesFieldBuilder()
            {
                if(attributesBuilder_ == null)
                {
                    attributesBuilder_ = new RepeatedFieldBuilderV3(attributes_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    attributes_ = null;
                }
                return attributesBuilder_;
            }

            public int getPeToken()
            {
                return peToken_;
            }

            public Builder setPeToken(int value)
            {
                peToken_ = value;
                onChanged();
                return this;
            }

            public Builder clearPeToken()
            {
                peToken_ = 0;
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

            private int bitField0_;
            private int accessibility_;
            private boolean isAbstract_;
            private boolean isSealed_;
            private boolean isExplicitInterfaceImplementation_;
            private boolean isOverride_;
            private boolean isVirtual_;
            private boolean isConst_;
            private boolean isReadOnly_;
            private boolean isStatic_;
            private TypeDefinition type_;
            private SingleFieldBuilderV3 typeBuilder_;
            private int typeKind_;
            private Object name_;
            private Object fullName_;
            private TypeDefinition declaringType_;
            private SingleFieldBuilderV3 declaringTypeBuilder_;
            private List attributes_;
            private RepeatedFieldBuilderV3 attributesBuilder_;
            private int peToken_;

            private Builder()
            {
                accessibility_ = 0;
                typeKind_ = 0;
                name_ = "";
                fullName_ = "";
                attributes_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                accessibility_ = 0;
                typeKind_ = 0;
                name_ = "";
                fullName_ = "";
                attributes_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new FieldDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_FieldDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_FieldDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$FieldDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$FieldDefinition$Builder);
        }

        public int getAccessibilityValue()
        {
            return accessibility_;
        }

        public Accessibility getAccessibility()
        {
            Accessibility result = Accessibility.valueOf(accessibility_);
            return result != null ? result : Accessibility.UNRECOGNIZED;
        }

        public boolean getIsAbstract()
        {
            return isAbstract_;
        }

        public boolean getIsSealed()
        {
            return isSealed_;
        }

        public boolean getIsExplicitInterfaceImplementation()
        {
            return isExplicitInterfaceImplementation_;
        }

        public boolean getIsOverride()
        {
            return isOverride_;
        }

        public boolean getIsVirtual()
        {
            return isVirtual_;
        }

        public boolean getIsConst()
        {
            return isConst_;
        }

        public boolean getIsReadOnly()
        {
            return isReadOnly_;
        }

        public boolean getIsStatic()
        {
            return isStatic_;
        }

        public boolean hasType()
        {
            return type_ != null;
        }

        public TypeDefinition getType()
        {
            return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getTypeOrBuilder()
        {
            return getType();
        }

        public int getTypeKindValue()
        {
            return typeKind_;
        }

        public TypeKindDef getTypeKind()
        {
            TypeKindDef result = TypeKindDef.valueOf(typeKind_);
            return result != null ? result : TypeKindDef.UNRECOGNIZED;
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

        public String getFullName()
        {
            Object ref = fullName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                fullName_ = s;
                return s;
            }
        }

        public ByteString getFullNameBytes()
        {
            Object ref = fullName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                fullName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean hasDeclaringType()
        {
            return declaringType_ != null;
        }

        public TypeDefinition getDeclaringType()
        {
            return declaringType_ != null ? declaringType_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getDeclaringTypeOrBuilder()
        {
            return getDeclaringType();
        }

        public List getAttributesList()
        {
            return attributes_;
        }

        public List getAttributesOrBuilderList()
        {
            return attributes_;
        }

        public int getAttributesCount()
        {
            return attributes_.size();
        }

        public AttributeDefinition getAttributes(int index)
        {
            return (AttributeDefinition)attributes_.get(index);
        }

        public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
        {
            return (AttributeDefinitionOrBuilder)attributes_.get(index);
        }

        public int getPeToken()
        {
            return peToken_;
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
            if(accessibility_ != Accessibility.NONE.getNumber())
                output.writeEnum(1, accessibility_);
            if(isAbstract_)
                output.writeBool(2, isAbstract_);
            if(isSealed_)
                output.writeBool(3, isSealed_);
            if(isExplicitInterfaceImplementation_)
                output.writeBool(4, isExplicitInterfaceImplementation_);
            if(isOverride_)
                output.writeBool(5, isOverride_);
            if(isVirtual_)
                output.writeBool(6, isVirtual_);
            if(isConst_)
                output.writeBool(7, isConst_);
            if(isReadOnly_)
                output.writeBool(8, isReadOnly_);
            if(isStatic_)
                output.writeBool(9, isStatic_);
            if(type_ != null)
                output.writeMessage(10, getType());
            if(!getNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 11, name_);
            if(!getFullNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 12, fullName_);
            if(declaringType_ != null)
                output.writeMessage(13, getDeclaringType());
            if(typeKind_ != TypeKindDef.NO_TYPE.getNumber())
                output.writeEnum(14, typeKind_);
            for(int i = 0; i < attributes_.size(); i++)
                output.writeMessage(15, (MessageLite)attributes_.get(i));

            if(peToken_ != 0)
                output.writeInt32(16, peToken_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(accessibility_ != Accessibility.NONE.getNumber())
                size += CodedOutputStream.computeEnumSize(1, accessibility_);
            if(isAbstract_)
                size += CodedOutputStream.computeBoolSize(2, isAbstract_);
            if(isSealed_)
                size += CodedOutputStream.computeBoolSize(3, isSealed_);
            if(isExplicitInterfaceImplementation_)
                size += CodedOutputStream.computeBoolSize(4, isExplicitInterfaceImplementation_);
            if(isOverride_)
                size += CodedOutputStream.computeBoolSize(5, isOverride_);
            if(isVirtual_)
                size += CodedOutputStream.computeBoolSize(6, isVirtual_);
            if(isConst_)
                size += CodedOutputStream.computeBoolSize(7, isConst_);
            if(isReadOnly_)
                size += CodedOutputStream.computeBoolSize(8, isReadOnly_);
            if(isStatic_)
                size += CodedOutputStream.computeBoolSize(9, isStatic_);
            if(type_ != null)
                size += CodedOutputStream.computeMessageSize(10, getType());
            if(!getNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(11, name_);
            if(!getFullNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(12, fullName_);
            if(declaringType_ != null)
                size += CodedOutputStream.computeMessageSize(13, getDeclaringType());
            if(typeKind_ != TypeKindDef.NO_TYPE.getNumber())
                size += CodedOutputStream.computeEnumSize(14, typeKind_);
            for(int i = 0; i < attributes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(15, (MessageLite)attributes_.get(i));

            if(peToken_ != 0)
                size += CodedOutputStream.computeInt32Size(16, peToken_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof FieldDefinition))
                return super.equals(obj);
            FieldDefinition other = (FieldDefinition)obj;
            if(accessibility_ != other.accessibility_ || getIsAbstract() != other.getIsAbstract() || getIsSealed() != other.getIsSealed() || getIsExplicitInterfaceImplementation() != other.getIsExplicitInterfaceImplementation())
                return false;
            if(getIsOverride() != other.getIsOverride() || getIsVirtual() != other.getIsVirtual() || getIsConst() != other.getIsConst() || getIsReadOnly() != other.getIsReadOnly())
                return false;
            if(getIsStatic() != other.getIsStatic() || hasType() != other.hasType())
                return false;
            if(hasType() && !getType().equals(other.getType()))
                return false;
            if(typeKind_ != other.typeKind_ || !getName().equals(other.getName()) || !getFullName().equals(other.getFullName()) || hasDeclaringType() != other.hasDeclaringType())
                return false;
            if(hasDeclaringType() && !getDeclaringType().equals(other.getDeclaringType()))
                return false;
            if(!getAttributesList().equals(other.getAttributesList()))
                return false;
            if(getPeToken() != other.getPeToken())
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
            hash = 53 * hash + accessibility_;
            hash = 37 * hash + 2;
            hash = 53 * hash + Internal.hashBoolean(getIsAbstract());
            hash = 37 * hash + 3;
            hash = 53 * hash + Internal.hashBoolean(getIsSealed());
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getIsExplicitInterfaceImplementation());
            hash = 37 * hash + 5;
            hash = 53 * hash + Internal.hashBoolean(getIsOverride());
            hash = 37 * hash + 6;
            hash = 53 * hash + Internal.hashBoolean(getIsVirtual());
            hash = 37 * hash + 7;
            hash = 53 * hash + Internal.hashBoolean(getIsConst());
            hash = 37 * hash + 8;
            hash = 53 * hash + Internal.hashBoolean(getIsReadOnly());
            hash = 37 * hash + 9;
            hash = 53 * hash + Internal.hashBoolean(getIsStatic());
            if(hasType())
            {
                hash = 37 * hash + 10;
                hash = 53 * hash + getType().hashCode();
            }
            hash = 37 * hash + 14;
            hash = 53 * hash + typeKind_;
            hash = 37 * hash + 11;
            hash = 53 * hash + getName().hashCode();
            hash = 37 * hash + 12;
            hash = 53 * hash + getFullName().hashCode();
            if(hasDeclaringType())
            {
                hash = 37 * hash + 13;
                hash = 53 * hash + getDeclaringType().hashCode();
            }
            if(getAttributesCount() > 0)
            {
                hash = 37 * hash + 15;
                hash = 53 * hash + getAttributesList().hashCode();
            }
            hash = 37 * hash + 16;
            hash = 53 * hash + getPeToken();
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static FieldDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (FieldDefinition)PARSER.parseFrom(data);
        }

        public static FieldDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (FieldDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static FieldDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (FieldDefinition)PARSER.parseFrom(data);
        }

        public static FieldDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (FieldDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static FieldDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (FieldDefinition)PARSER.parseFrom(data);
        }

        public static FieldDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (FieldDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static FieldDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (FieldDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static FieldDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (FieldDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static FieldDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (FieldDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static FieldDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (FieldDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static FieldDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (FieldDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static FieldDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (FieldDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(FieldDefinition prototype)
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

        public static FieldDefinition getDefaultInstance()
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

        public FieldDefinition getDefaultInstanceForType()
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
        public static final int ACCESSIBILITY_FIELD_NUMBER = 1;
        private int accessibility_;
        public static final int IS_ABSTRACT_FIELD_NUMBER = 2;
        private boolean isAbstract_;
        public static final int IS_SEALED_FIELD_NUMBER = 3;
        private boolean isSealed_;
        public static final int IS_EXPLICIT_INTERFACE_IMPLEMENTATION_FIELD_NUMBER = 4;
        private boolean isExplicitInterfaceImplementation_;
        public static final int IS_OVERRIDE_FIELD_NUMBER = 5;
        private boolean isOverride_;
        public static final int IS_VIRTUAL_FIELD_NUMBER = 6;
        private boolean isVirtual_;
        public static final int IS_CONST_FIELD_NUMBER = 7;
        private boolean isConst_;
        public static final int IS_READ_ONLY_FIELD_NUMBER = 8;
        private boolean isReadOnly_;
        public static final int IS_STATIC_FIELD_NUMBER = 9;
        private boolean isStatic_;
        public static final int TYPE_FIELD_NUMBER = 10;
        private TypeDefinition type_;
        public static final int TYPE_KIND_FIELD_NUMBER = 14;
        private int typeKind_;
        public static final int NAME_FIELD_NUMBER = 11;
        private volatile Object name_;
        public static final int FULL_NAME_FIELD_NUMBER = 12;
        private volatile Object fullName_;
        public static final int DECLARING_TYPE_FIELD_NUMBER = 13;
        private TypeDefinition declaringType_;
        public static final int ATTRIBUTES_FIELD_NUMBER = 15;
        private List attributes_;
        public static final int PE_TOKEN_FIELD_NUMBER = 16;
        private int peToken_;
        private byte memoizedIsInitialized;
        private static final FieldDefinition DEFAULT_INSTANCE = new FieldDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public FieldDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new FieldDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;





























        private FieldDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private FieldDefinition()
        {
            memoizedIsInitialized = -1;
            accessibility_ = 0;
            typeKind_ = 0;
            name_ = "";
            fullName_ = "";
            attributes_ = Collections.emptyList();
        }

        private FieldDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        accessibility_ = rawValue;
                        break;
                    }

                    case 16: // '\020'
                    {
                        isAbstract_ = input.readBool();
                        break;
                    }

                    case 24: // '\030'
                    {
                        isSealed_ = input.readBool();
                        break;
                    }

                    case 32: // ' '
                    {
                        isExplicitInterfaceImplementation_ = input.readBool();
                        break;
                    }

                    case 40: // '('
                    {
                        isOverride_ = input.readBool();
                        break;
                    }

                    case 48: // '0'
                    {
                        isVirtual_ = input.readBool();
                        break;
                    }

                    case 56: // '8'
                    {
                        isConst_ = input.readBool();
                        break;
                    }

                    case 64: // '@'
                    {
                        isReadOnly_ = input.readBool();
                        break;
                    }

                    case 72: // 'H'
                    {
                        isStatic_ = input.readBool();
                        break;
                    }

                    case 82: // 'R'
                    {
                        TypeDefinition.Builder subBuilder = null;
                        if(type_ != null)
                            subBuilder = type_.toBuilder();
                        type_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(type_);
                            type_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 90: // 'Z'
                    {
                        String s = input.readStringRequireUtf8();
                        name_ = s;
                        break;
                    }

                    case 98: // 'b'
                    {
                        String s = input.readStringRequireUtf8();
                        fullName_ = s;
                        break;
                    }

                    case 106: // 'j'
                    {
                        TypeDefinition.Builder subBuilder = null;
                        if(declaringType_ != null)
                            subBuilder = declaringType_.toBuilder();
                        declaringType_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(declaringType_);
                            declaringType_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 112: // 'p'
                    {
                        int rawValue = input.readEnum();
                        typeKind_ = rawValue;
                        break;
                    }

                    case 122: // 'z'
                    {
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            attributes_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        attributes_.add(input.readMessage(AttributeDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 128: 
                    {
                        peToken_ = input.readInt32();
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
                attributes_ = Collections.unmodifiableList(attributes_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_625;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                attributes_ = Collections.unmodifiableList(attributes_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface FieldDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getAccessibilityValue();

        public abstract Accessibility getAccessibility();

        public abstract boolean getIsAbstract();

        public abstract boolean getIsSealed();

        public abstract boolean getIsExplicitInterfaceImplementation();

        public abstract boolean getIsOverride();

        public abstract boolean getIsVirtual();

        public abstract boolean getIsConst();

        public abstract boolean getIsReadOnly();

        public abstract boolean getIsStatic();

        public abstract boolean hasType();

        public abstract TypeDefinition getType();

        public abstract TypeDefinitionOrBuilder getTypeOrBuilder();

        public abstract int getTypeKindValue();

        public abstract TypeKindDef getTypeKind();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract String getFullName();

        public abstract ByteString getFullNameBytes();

        public abstract boolean hasDeclaringType();

        public abstract TypeDefinition getDeclaringType();

        public abstract TypeDefinitionOrBuilder getDeclaringTypeOrBuilder();

        public abstract List getAttributesList();

        public abstract AttributeDefinition getAttributes(int i);

        public abstract int getAttributesCount();

        public abstract List getAttributesOrBuilderList();

        public abstract AttributeDefinitionOrBuilder getAttributesOrBuilder(int i);

        public abstract int getPeToken();
    }

    public static final class ParameterDefinition extends GeneratedMessageV3
        implements ParameterDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements ParameterDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_ParameterDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_ParameterDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$ParameterDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$ParameterDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!com.google.protobuf.GeneratedMessageV3.Builder);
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
                parameterName_ = "";
                isRef_ = false;
                isOut_ = false;
                isIn_ = false;
                isOptional_ = false;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_ParameterDefinition_descriptor;
            }

            public ParameterDefinition getDefaultInstanceForType()
            {
                return ParameterDefinition.getDefaultInstance();
            }

            public ParameterDefinition build()
            {
                ParameterDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public ParameterDefinition buildPartial()
            {
                ParameterDefinition result = new ParameterDefinition(this);
                if(typeBuilder_ == null)
                    result.type_ = type_;
                else
                    result.type_ = (TypeDefinition)typeBuilder_.build();
                result.parameterName_ = parameterName_;
                result.isRef_ = isRef_;
                result.isOut_ = isOut_;
                result.isIn_ = isIn_;
                result.isOptional_ = isOptional_;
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
                if(other instanceof ParameterDefinition)
                {
                    return mergeFrom((ParameterDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(ParameterDefinition other)
            {
                if(other == ParameterDefinition.getDefaultInstance())
                    return this;
                if(other.hasType())
                    mergeType(other.getType());
                if(!other.getParameterName().isEmpty())
                {
                    parameterName_ = other.parameterName_;
                    onChanged();
                }
                if(other.getIsRef())
                    setIsRef(other.getIsRef());
                if(other.getIsOut())
                    setIsOut(other.getIsOut());
                if(other.getIsIn())
                    setIsIn(other.getIsIn());
                if(other.getIsOptional())
                    setIsOptional(other.getIsOptional());
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$8600);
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
                ParameterDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (ParameterDefinition)ParameterDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (ParameterDefinition)e.getUnfinishedMessage();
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

            public TypeDefinition getType()
            {
                if(typeBuilder_ == null)
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)typeBuilder_.getMessage();
            }

            public Builder setType(TypeDefinition value)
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

            public Builder setType(TypeDefinition.Builder builderForValue)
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

            public Builder mergeType(TypeDefinition value)
            {
                if(typeBuilder_ == null)
                {
                    if(type_ != null)
                        type_ = TypeDefinition.newBuilder(type_).mergeFrom(value).buildPartial();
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

            public TypeDefinition.Builder getTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getTypeOrBuilder()
            {
                if(typeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)typeBuilder_.getMessageOrBuilder();
                else
                    return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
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

            public String getParameterName()
            {
                Object ref = parameterName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    parameterName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getParameterNameBytes()
            {
                Object ref = parameterName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    parameterName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setParameterName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    parameterName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearParameterName()
            {
                parameterName_ = ParameterDefinition.getDefaultInstance().getParameterName();
                onChanged();
                return this;
            }

            public Builder setParameterNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ParameterDefinition.checkByteStringIsUtf8(value);
                    parameterName_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean getIsRef()
            {
                return isRef_;
            }

            public Builder setIsRef(boolean value)
            {
                isRef_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsRef()
            {
                isRef_ = false;
                onChanged();
                return this;
            }

            public boolean getIsOut()
            {
                return isOut_;
            }

            public Builder setIsOut(boolean value)
            {
                isOut_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsOut()
            {
                isOut_ = false;
                onChanged();
                return this;
            }

            public boolean getIsIn()
            {
                return isIn_;
            }

            public Builder setIsIn(boolean value)
            {
                isIn_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsIn()
            {
                isIn_ = false;
                onChanged();
                return this;
            }

            public boolean getIsOptional()
            {
                return isOptional_;
            }

            public Builder setIsOptional(boolean value)
            {
                isOptional_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsOptional()
            {
                isOptional_ = false;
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

            private TypeDefinition type_;
            private SingleFieldBuilderV3 typeBuilder_;
            private Object parameterName_;
            private boolean isRef_;
            private boolean isOut_;
            private boolean isIn_;
            private boolean isOptional_;

            private Builder()
            {
                parameterName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                parameterName_ = "";
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new ParameterDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_ParameterDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_ParameterDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$ParameterDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$ParameterDefinition$Builder);
        }

        public boolean hasType()
        {
            return type_ != null;
        }

        public TypeDefinition getType()
        {
            return type_ != null ? type_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getTypeOrBuilder()
        {
            return getType();
        }

        public String getParameterName()
        {
            Object ref = parameterName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                parameterName_ = s;
                return s;
            }
        }

        public ByteString getParameterNameBytes()
        {
            Object ref = parameterName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                parameterName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean getIsRef()
        {
            return isRef_;
        }

        public boolean getIsOut()
        {
            return isOut_;
        }

        public boolean getIsIn()
        {
            return isIn_;
        }

        public boolean getIsOptional()
        {
            return isOptional_;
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
            if(!getParameterNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, parameterName_);
            if(isRef_)
                output.writeBool(3, isRef_);
            if(isOut_)
                output.writeBool(4, isOut_);
            if(isIn_)
                output.writeBool(5, isIn_);
            if(isOptional_)
                output.writeBool(6, isOptional_);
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
            if(!getParameterNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, parameterName_);
            if(isRef_)
                size += CodedOutputStream.computeBoolSize(3, isRef_);
            if(isOut_)
                size += CodedOutputStream.computeBoolSize(4, isOut_);
            if(isIn_)
                size += CodedOutputStream.computeBoolSize(5, isIn_);
            if(isOptional_)
                size += CodedOutputStream.computeBoolSize(6, isOptional_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof ParameterDefinition))
                return super.equals(obj);
            ParameterDefinition other = (ParameterDefinition)obj;
            if(hasType() != other.hasType())
                return false;
            if(hasType() && !getType().equals(other.getType()))
                return false;
            if(!getParameterName().equals(other.getParameterName()) || getIsRef() != other.getIsRef() || getIsOut() != other.getIsOut() || getIsIn() != other.getIsIn())
                return false;
            return getIsOptional() == other.getIsOptional() && unknownFields.equals(other.unknownFields);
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
            hash = 53 * hash + getParameterName().hashCode();
            hash = 37 * hash + 3;
            hash = 53 * hash + Internal.hashBoolean(getIsRef());
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getIsOut());
            hash = 37 * hash + 5;
            hash = 53 * hash + Internal.hashBoolean(getIsIn());
            hash = 37 * hash + 6;
            hash = 53 * hash + Internal.hashBoolean(getIsOptional());
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static ParameterDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (ParameterDefinition)PARSER.parseFrom(data);
        }

        public static ParameterDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (ParameterDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static ParameterDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (ParameterDefinition)PARSER.parseFrom(data);
        }

        public static ParameterDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (ParameterDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static ParameterDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (ParameterDefinition)PARSER.parseFrom(data);
        }

        public static ParameterDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (ParameterDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static ParameterDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (ParameterDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static ParameterDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (ParameterDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static ParameterDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (ParameterDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static ParameterDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (ParameterDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static ParameterDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (ParameterDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static ParameterDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (ParameterDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(ParameterDefinition prototype)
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

        public static ParameterDefinition getDefaultInstance()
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

        public ParameterDefinition getDefaultInstanceForType()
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
        private TypeDefinition type_;
        public static final int PARAMETER_NAME_FIELD_NUMBER = 2;
        private volatile Object parameterName_;
        public static final int IS_REF_FIELD_NUMBER = 3;
        private boolean isRef_;
        public static final int IS_OUT_FIELD_NUMBER = 4;
        private boolean isOut_;
        public static final int IS_IN_FIELD_NUMBER = 5;
        private boolean isIn_;
        public static final int IS_OPTIONAL_FIELD_NUMBER = 6;
        private boolean isOptional_;
        private byte memoizedIsInitialized;
        private static final ParameterDefinition DEFAULT_INSTANCE = new ParameterDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public ParameterDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new ParameterDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;













        private ParameterDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private ParameterDefinition()
        {
            memoizedIsInitialized = -1;
            parameterName_ = "";
        }

        private ParameterDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        TypeDefinition.Builder subBuilder = null;
                        if(type_ != null)
                            subBuilder = type_.toBuilder();
                        type_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(type_);
                            type_ = subBuilder.buildPartial();
                        }
                        break;

                    case 18: // '\022'
                        String s = input.readStringRequireUtf8();
                        parameterName_ = s;
                        break;

                    case 24: // '\030'
                        isRef_ = input.readBool();
                        break;

                    case 32: // ' '
                        isOut_ = input.readBool();
                        break;

                    case 40: // '('
                        isIn_ = input.readBool();
                        break;

                    case 48: // '0'
                        isOptional_ = input.readBool();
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
            break MISSING_BLOCK_LABEL_305;
            Exception exception;
            exception;
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface ParameterDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasType();

        public abstract TypeDefinition getType();

        public abstract TypeDefinitionOrBuilder getTypeOrBuilder();

        public abstract String getParameterName();

        public abstract ByteString getParameterNameBytes();

        public abstract boolean getIsRef();

        public abstract boolean getIsOut();

        public abstract boolean getIsIn();

        public abstract boolean getIsOptional();
    }

    public static final class MethodDefinition extends GeneratedMessageV3
        implements MethodDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements MethodDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_MethodDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_MethodDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$MethodDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$MethodDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoAssemblyAllTypes$MethodDefinition)
                {
                    getParameterFieldBuilder();
                    getAttributesFieldBuilder();
                }
            }

            public Builder clear()
            {
                super.clear();
                accessibility_ = 0;
                name_ = "";
                hasBody_ = false;
                if(parameterBuilder_ == null)
                {
                    parameter_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    parameterBuilder_.clear();
                }
                isAbstract_ = false;
                isAccessor_ = false;
                isConstructor_ = false;
                isDestructor_ = false;
                isExplicitInterfaceImplementation_ = false;
                isStatic_ = false;
                isVirtual_ = false;
                isOperator_ = false;
                isExtern_ = false;
                isUnsafe_ = false;
                isSealed_ = false;
                if(returnTypeBuilder_ == null)
                {
                    returnType_ = null;
                } else
                {
                    returnType_ = null;
                    returnTypeBuilder_ = null;
                }
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                } else
                {
                    attributesBuilder_.clear();
                }
                fullName_ = "";
                if(declaringTypeBuilder_ == null)
                {
                    declaringType_ = null;
                } else
                {
                    declaringType_ = null;
                    declaringTypeBuilder_ = null;
                }
                peToken_ = 0;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_MethodDefinition_descriptor;
            }

            public MethodDefinition getDefaultInstanceForType()
            {
                return MethodDefinition.getDefaultInstance();
            }

            public MethodDefinition build()
            {
                MethodDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public MethodDefinition buildPartial()
            {
                MethodDefinition result = new MethodDefinition(this);
                int from_bitField0_ = bitField0_;
                result.accessibility_ = accessibility_;
                result.name_ = name_;
                result.hasBody_ = hasBody_;
                if(parameterBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        parameter_ = Collections.unmodifiableList(parameter_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.parameter_ = parameter_;
                } else
                {
                    result.parameter_ = parameterBuilder_.build();
                }
                result.isAbstract_ = isAbstract_;
                result.isAccessor_ = isAccessor_;
                result.isConstructor_ = isConstructor_;
                result.isDestructor_ = isDestructor_;
                result.isExplicitInterfaceImplementation_ = isExplicitInterfaceImplementation_;
                result.isStatic_ = isStatic_;
                result.isVirtual_ = isVirtual_;
                result.isOperator_ = isOperator_;
                result.isExtern_ = isExtern_;
                result.isUnsafe_ = isUnsafe_;
                result.isSealed_ = isSealed_;
                if(returnTypeBuilder_ == null)
                    result.returnType_ = returnType_;
                else
                    result.returnType_ = (TypeDefinition)returnTypeBuilder_.build();
                if(attributesBuilder_ == null)
                {
                    if((bitField0_ & 2) != 0)
                    {
                        attributes_ = Collections.unmodifiableList(attributes_);
                        bitField0_ = bitField0_ & -3;
                    }
                    result.attributes_ = attributes_;
                } else
                {
                    result.attributes_ = attributesBuilder_.build();
                }
                result.fullName_ = fullName_;
                if(declaringTypeBuilder_ == null)
                    result.declaringType_ = declaringType_;
                else
                    result.declaringType_ = (TypeDefinition)declaringTypeBuilder_.build();
                result.peToken_ = peToken_;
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
                if(other instanceof MethodDefinition)
                {
                    return mergeFrom((MethodDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(MethodDefinition other)
            {
                if(other == MethodDefinition.getDefaultInstance())
                    return this;
                if(other.accessibility_ != 0)
                    setAccessibilityValue(other.getAccessibilityValue());
                if(!other.getName().isEmpty())
                {
                    name_ = other.name_;
                    onChanged();
                }
                if(other.getHasBody())
                    setHasBody(other.getHasBody());
                if(parameterBuilder_ == null)
                {
                    if(!other.parameter_.isEmpty())
                    {
                        if(parameter_.isEmpty())
                        {
                            parameter_ = other.parameter_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureParameterIsMutable();
                            parameter_.addAll(other.parameter_);
                        }
                        onChanged();
                    }
                } else
                if(!other.parameter_.isEmpty())
                    if(parameterBuilder_.isEmpty())
                    {
                        parameterBuilder_.dispose();
                        parameterBuilder_ = null;
                        parameter_ = other.parameter_;
                        bitField0_ = bitField0_ & -2;
                        parameterBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$MethodDefinition ? getParameterFieldBuilder() : null;
                    } else
                    {
                        parameterBuilder_.addAllMessages(other.parameter_);
                    }
                if(other.getIsAbstract())
                    setIsAbstract(other.getIsAbstract());
                if(other.getIsAccessor())
                    setIsAccessor(other.getIsAccessor());
                if(other.getIsConstructor())
                    setIsConstructor(other.getIsConstructor());
                if(other.getIsDestructor())
                    setIsDestructor(other.getIsDestructor());
                if(other.getIsExplicitInterfaceImplementation())
                    setIsExplicitInterfaceImplementation(other.getIsExplicitInterfaceImplementation());
                if(other.getIsStatic())
                    setIsStatic(other.getIsStatic());
                if(other.getIsVirtual())
                    setIsVirtual(other.getIsVirtual());
                if(other.getIsOperator())
                    setIsOperator(other.getIsOperator());
                if(other.getIsExtern())
                    setIsExtern(other.getIsExtern());
                if(other.getIsUnsafe())
                    setIsUnsafe(other.getIsUnsafe());
                if(other.getIsSealed())
                    setIsSealed(other.getIsSealed());
                if(other.hasReturnType())
                    mergeReturnType(other.getReturnType());
                if(attributesBuilder_ == null)
                {
                    if(!other.attributes_.isEmpty())
                    {
                        if(attributes_.isEmpty())
                        {
                            attributes_ = other.attributes_;
                            bitField0_ = bitField0_ & -3;
                        } else
                        {
                            ensureAttributesIsMutable();
                            attributes_.addAll(other.attributes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.attributes_.isEmpty())
                    if(attributesBuilder_.isEmpty())
                    {
                        attributesBuilder_.dispose();
                        attributesBuilder_ = null;
                        attributes_ = other.attributes_;
                        bitField0_ = bitField0_ & -3;
                        attributesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$MethodDefinition ? getAttributesFieldBuilder() : null;
                    } else
                    {
                        attributesBuilder_.addAllMessages(other.attributes_);
                    }
                if(!other.getFullName().isEmpty())
                {
                    fullName_ = other.fullName_;
                    onChanged();
                }
                if(other.hasDeclaringType())
                    mergeDeclaringType(other.getDeclaringType());
                if(other.getPeToken() != 0)
                    setPeToken(other.getPeToken());
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$5300);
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
                MethodDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (MethodDefinition)MethodDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (MethodDefinition)e.getUnfinishedMessage();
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

            public int getAccessibilityValue()
            {
                return accessibility_;
            }

            public Builder setAccessibilityValue(int value)
            {
                accessibility_ = value;
                onChanged();
                return this;
            }

            public Accessibility getAccessibility()
            {
                Accessibility result = Accessibility.valueOf(accessibility_);
                return result != null ? result : Accessibility.UNRECOGNIZED;
            }

            public Builder setAccessibility(Accessibility value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    accessibility_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearAccessibility()
            {
                accessibility_ = 0;
                onChanged();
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
                name_ = MethodDefinition.getDefaultInstance().getName();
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
                    MethodDefinition.checkByteStringIsUtf8(value);
                    name_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean getHasBody()
            {
                return hasBody_;
            }

            public Builder setHasBody(boolean value)
            {
                hasBody_ = value;
                onChanged();
                return this;
            }

            public Builder clearHasBody()
            {
                hasBody_ = false;
                onChanged();
                return this;
            }

            private void ensureParameterIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    parameter_ = new ArrayList(parameter_);
                    bitField0_ |= 1;
                }
            }

            public List getParameterList()
            {
                if(parameterBuilder_ == null)
                    return Collections.unmodifiableList(parameter_);
                else
                    return parameterBuilder_.getMessageList();
            }

            public int getParameterCount()
            {
                if(parameterBuilder_ == null)
                    return parameter_.size();
                else
                    return parameterBuilder_.getCount();
            }

            public ParameterDefinition getParameter(int index)
            {
                if(parameterBuilder_ == null)
                    return (ParameterDefinition)parameter_.get(index);
                else
                    return (ParameterDefinition)parameterBuilder_.getMessage(index);
            }

            public Builder setParameter(int index, ParameterDefinition value)
            {
                if(parameterBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureParameterIsMutable();
                    parameter_.set(index, value);
                    onChanged();
                } else
                {
                    parameterBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setParameter(int index, ParameterDefinition.Builder builderForValue)
            {
                if(parameterBuilder_ == null)
                {
                    ensureParameterIsMutable();
                    parameter_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    parameterBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addParameter(ParameterDefinition value)
            {
                if(parameterBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureParameterIsMutable();
                    parameter_.add(value);
                    onChanged();
                } else
                {
                    parameterBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addParameter(int index, ParameterDefinition value)
            {
                if(parameterBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureParameterIsMutable();
                    parameter_.add(index, value);
                    onChanged();
                } else
                {
                    parameterBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addParameter(ParameterDefinition.Builder builderForValue)
            {
                if(parameterBuilder_ == null)
                {
                    ensureParameterIsMutable();
                    parameter_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    parameterBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addParameter(int index, ParameterDefinition.Builder builderForValue)
            {
                if(parameterBuilder_ == null)
                {
                    ensureParameterIsMutable();
                    parameter_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    parameterBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllParameter(Iterable values)
            {
                if(parameterBuilder_ == null)
                {
                    ensureParameterIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, parameter_);
                    onChanged();
                } else
                {
                    parameterBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearParameter()
            {
                if(parameterBuilder_ == null)
                {
                    parameter_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    parameterBuilder_.clear();
                }
                return this;
            }

            public Builder removeParameter(int index)
            {
                if(parameterBuilder_ == null)
                {
                    ensureParameterIsMutable();
                    parameter_.remove(index);
                    onChanged();
                } else
                {
                    parameterBuilder_.remove(index);
                }
                return this;
            }

            public ParameterDefinition.Builder getParameterBuilder(int index)
            {
                return (ParameterDefinition.Builder)getParameterFieldBuilder().getBuilder(index);
            }

            public ParameterDefinitionOrBuilder getParameterOrBuilder(int index)
            {
                if(parameterBuilder_ == null)
                    return (ParameterDefinitionOrBuilder)parameter_.get(index);
                else
                    return (ParameterDefinitionOrBuilder)parameterBuilder_.getMessageOrBuilder(index);
            }

            public List getParameterOrBuilderList()
            {
                if(parameterBuilder_ != null)
                    return parameterBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(parameter_);
            }

            public ParameterDefinition.Builder addParameterBuilder()
            {
                return (ParameterDefinition.Builder)getParameterFieldBuilder().addBuilder(ParameterDefinition.getDefaultInstance());
            }

            public ParameterDefinition.Builder addParameterBuilder(int index)
            {
                return (ParameterDefinition.Builder)getParameterFieldBuilder().addBuilder(index, ParameterDefinition.getDefaultInstance());
            }

            public List getParameterBuilderList()
            {
                return getParameterFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getParameterFieldBuilder()
            {
                if(parameterBuilder_ == null)
                {
                    parameterBuilder_ = new RepeatedFieldBuilderV3(parameter_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    parameter_ = null;
                }
                return parameterBuilder_;
            }

            public boolean getIsAbstract()
            {
                return isAbstract_;
            }

            public Builder setIsAbstract(boolean value)
            {
                isAbstract_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsAbstract()
            {
                isAbstract_ = false;
                onChanged();
                return this;
            }

            public boolean getIsAccessor()
            {
                return isAccessor_;
            }

            public Builder setIsAccessor(boolean value)
            {
                isAccessor_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsAccessor()
            {
                isAccessor_ = false;
                onChanged();
                return this;
            }

            public boolean getIsConstructor()
            {
                return isConstructor_;
            }

            public Builder setIsConstructor(boolean value)
            {
                isConstructor_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsConstructor()
            {
                isConstructor_ = false;
                onChanged();
                return this;
            }

            public boolean getIsDestructor()
            {
                return isDestructor_;
            }

            public Builder setIsDestructor(boolean value)
            {
                isDestructor_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsDestructor()
            {
                isDestructor_ = false;
                onChanged();
                return this;
            }

            public boolean getIsExplicitInterfaceImplementation()
            {
                return isExplicitInterfaceImplementation_;
            }

            public Builder setIsExplicitInterfaceImplementation(boolean value)
            {
                isExplicitInterfaceImplementation_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsExplicitInterfaceImplementation()
            {
                isExplicitInterfaceImplementation_ = false;
                onChanged();
                return this;
            }

            public boolean getIsStatic()
            {
                return isStatic_;
            }

            public Builder setIsStatic(boolean value)
            {
                isStatic_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsStatic()
            {
                isStatic_ = false;
                onChanged();
                return this;
            }

            public boolean getIsVirtual()
            {
                return isVirtual_;
            }

            public Builder setIsVirtual(boolean value)
            {
                isVirtual_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsVirtual()
            {
                isVirtual_ = false;
                onChanged();
                return this;
            }

            public boolean getIsOperator()
            {
                return isOperator_;
            }

            public Builder setIsOperator(boolean value)
            {
                isOperator_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsOperator()
            {
                isOperator_ = false;
                onChanged();
                return this;
            }

            public boolean getIsExtern()
            {
                return isExtern_;
            }

            public Builder setIsExtern(boolean value)
            {
                isExtern_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsExtern()
            {
                isExtern_ = false;
                onChanged();
                return this;
            }

            public boolean getIsUnsafe()
            {
                return isUnsafe_;
            }

            public Builder setIsUnsafe(boolean value)
            {
                isUnsafe_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsUnsafe()
            {
                isUnsafe_ = false;
                onChanged();
                return this;
            }

            public boolean getIsSealed()
            {
                return isSealed_;
            }

            public Builder setIsSealed(boolean value)
            {
                isSealed_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsSealed()
            {
                isSealed_ = false;
                onChanged();
                return this;
            }

            public boolean hasReturnType()
            {
                return returnTypeBuilder_ != null || returnType_ != null;
            }

            public TypeDefinition getReturnType()
            {
                if(returnTypeBuilder_ == null)
                    return returnType_ != null ? returnType_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)returnTypeBuilder_.getMessage();
            }

            public Builder setReturnType(TypeDefinition value)
            {
                if(returnTypeBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    returnType_ = value;
                    onChanged();
                } else
                {
                    returnTypeBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setReturnType(TypeDefinition.Builder builderForValue)
            {
                if(returnTypeBuilder_ == null)
                {
                    returnType_ = builderForValue.build();
                    onChanged();
                } else
                {
                    returnTypeBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeReturnType(TypeDefinition value)
            {
                if(returnTypeBuilder_ == null)
                {
                    if(returnType_ != null)
                        returnType_ = TypeDefinition.newBuilder(returnType_).mergeFrom(value).buildPartial();
                    else
                        returnType_ = value;
                    onChanged();
                } else
                {
                    returnTypeBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearReturnType()
            {
                if(returnTypeBuilder_ == null)
                {
                    returnType_ = null;
                    onChanged();
                } else
                {
                    returnType_ = null;
                    returnTypeBuilder_ = null;
                }
                return this;
            }

            public TypeDefinition.Builder getReturnTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getReturnTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getReturnTypeOrBuilder()
            {
                if(returnTypeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)returnTypeBuilder_.getMessageOrBuilder();
                else
                    return returnType_ != null ? returnType_ : TypeDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getReturnTypeFieldBuilder()
            {
                if(returnTypeBuilder_ == null)
                {
                    returnTypeBuilder_ = new SingleFieldBuilderV3(getReturnType(), getParentForChildren(), isClean());
                    returnType_ = null;
                }
                return returnTypeBuilder_;
            }

            private void ensureAttributesIsMutable()
            {
                if((bitField0_ & 2) == 0)
                {
                    attributes_ = new ArrayList(attributes_);
                    bitField0_ |= 2;
                }
            }

            public List getAttributesList()
            {
                if(attributesBuilder_ == null)
                    return Collections.unmodifiableList(attributes_);
                else
                    return attributesBuilder_.getMessageList();
            }

            public int getAttributesCount()
            {
                if(attributesBuilder_ == null)
                    return attributes_.size();
                else
                    return attributesBuilder_.getCount();
            }

            public AttributeDefinition getAttributes(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinition)attributes_.get(index);
                else
                    return (AttributeDefinition)attributesBuilder_.getMessage(index);
            }

            public Builder setAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.set(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllAttributes(Iterable values)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, attributes_);
                    onChanged();
                } else
                {
                    attributesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearAttributes()
            {
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                    onChanged();
                } else
                {
                    attributesBuilder_.clear();
                }
                return this;
            }

            public Builder removeAttributes(int index)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.remove(index);
                    onChanged();
                } else
                {
                    attributesBuilder_.remove(index);
                }
                return this;
            }

            public AttributeDefinition.Builder getAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().getBuilder(index);
            }

            public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinitionOrBuilder)attributes_.get(index);
                else
                    return (AttributeDefinitionOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
            }

            public List getAttributesOrBuilderList()
            {
                if(attributesBuilder_ != null)
                    return attributesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(attributes_);
            }

            public AttributeDefinition.Builder addAttributesBuilder()
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(AttributeDefinition.getDefaultInstance());
            }

            public AttributeDefinition.Builder addAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(index, AttributeDefinition.getDefaultInstance());
            }

            public List getAttributesBuilderList()
            {
                return getAttributesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getAttributesFieldBuilder()
            {
                if(attributesBuilder_ == null)
                {
                    attributesBuilder_ = new RepeatedFieldBuilderV3(attributes_, (bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    attributes_ = null;
                }
                return attributesBuilder_;
            }

            public String getFullName()
            {
                Object ref = fullName_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    fullName_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getFullNameBytes()
            {
                Object ref = fullName_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    fullName_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setFullName(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    fullName_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearFullName()
            {
                fullName_ = MethodDefinition.getDefaultInstance().getFullName();
                onChanged();
                return this;
            }

            public Builder setFullNameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    MethodDefinition.checkByteStringIsUtf8(value);
                    fullName_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean hasDeclaringType()
            {
                return declaringTypeBuilder_ != null || declaringType_ != null;
            }

            public TypeDefinition getDeclaringType()
            {
                if(declaringTypeBuilder_ == null)
                    return declaringType_ != null ? declaringType_ : TypeDefinition.getDefaultInstance();
                else
                    return (TypeDefinition)declaringTypeBuilder_.getMessage();
            }

            public Builder setDeclaringType(TypeDefinition value)
            {
                if(declaringTypeBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    declaringType_ = value;
                    onChanged();
                } else
                {
                    declaringTypeBuilder_.setMessage(value);
                }
                return this;
            }

            public Builder setDeclaringType(TypeDefinition.Builder builderForValue)
            {
                if(declaringTypeBuilder_ == null)
                {
                    declaringType_ = builderForValue.build();
                    onChanged();
                } else
                {
                    declaringTypeBuilder_.setMessage(builderForValue.build());
                }
                return this;
            }

            public Builder mergeDeclaringType(TypeDefinition value)
            {
                if(declaringTypeBuilder_ == null)
                {
                    if(declaringType_ != null)
                        declaringType_ = TypeDefinition.newBuilder(declaringType_).mergeFrom(value).buildPartial();
                    else
                        declaringType_ = value;
                    onChanged();
                } else
                {
                    declaringTypeBuilder_.mergeFrom(value);
                }
                return this;
            }

            public Builder clearDeclaringType()
            {
                if(declaringTypeBuilder_ == null)
                {
                    declaringType_ = null;
                    onChanged();
                } else
                {
                    declaringType_ = null;
                    declaringTypeBuilder_ = null;
                }
                return this;
            }

            public TypeDefinition.Builder getDeclaringTypeBuilder()
            {
                onChanged();
                return (TypeDefinition.Builder)getDeclaringTypeFieldBuilder().getBuilder();
            }

            public TypeDefinitionOrBuilder getDeclaringTypeOrBuilder()
            {
                if(declaringTypeBuilder_ != null)
                    return (TypeDefinitionOrBuilder)declaringTypeBuilder_.getMessageOrBuilder();
                else
                    return declaringType_ != null ? declaringType_ : TypeDefinition.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getDeclaringTypeFieldBuilder()
            {
                if(declaringTypeBuilder_ == null)
                {
                    declaringTypeBuilder_ = new SingleFieldBuilderV3(getDeclaringType(), getParentForChildren(), isClean());
                    declaringType_ = null;
                }
                return declaringTypeBuilder_;
            }

            public int getPeToken()
            {
                return peToken_;
            }

            public Builder setPeToken(int value)
            {
                peToken_ = value;
                onChanged();
                return this;
            }

            public Builder clearPeToken()
            {
                peToken_ = 0;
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

            private int bitField0_;
            private int accessibility_;
            private Object name_;
            private boolean hasBody_;
            private List parameter_;
            private RepeatedFieldBuilderV3 parameterBuilder_;
            private boolean isAbstract_;
            private boolean isAccessor_;
            private boolean isConstructor_;
            private boolean isDestructor_;
            private boolean isExplicitInterfaceImplementation_;
            private boolean isStatic_;
            private boolean isVirtual_;
            private boolean isOperator_;
            private boolean isExtern_;
            private boolean isUnsafe_;
            private boolean isSealed_;
            private TypeDefinition returnType_;
            private SingleFieldBuilderV3 returnTypeBuilder_;
            private List attributes_;
            private RepeatedFieldBuilderV3 attributesBuilder_;
            private Object fullName_;
            private TypeDefinition declaringType_;
            private SingleFieldBuilderV3 declaringTypeBuilder_;
            private int peToken_;

            private Builder()
            {
                accessibility_ = 0;
                name_ = "";
                parameter_ = Collections.emptyList();
                attributes_ = Collections.emptyList();
                fullName_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                accessibility_ = 0;
                name_ = "";
                parameter_ = Collections.emptyList();
                attributes_ = Collections.emptyList();
                fullName_ = "";
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new MethodDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_MethodDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_MethodDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$MethodDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$MethodDefinition$Builder);
        }

        public int getAccessibilityValue()
        {
            return accessibility_;
        }

        public Accessibility getAccessibility()
        {
            Accessibility result = Accessibility.valueOf(accessibility_);
            return result != null ? result : Accessibility.UNRECOGNIZED;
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

        public boolean getHasBody()
        {
            return hasBody_;
        }

        public List getParameterList()
        {
            return parameter_;
        }

        public List getParameterOrBuilderList()
        {
            return parameter_;
        }

        public int getParameterCount()
        {
            return parameter_.size();
        }

        public ParameterDefinition getParameter(int index)
        {
            return (ParameterDefinition)parameter_.get(index);
        }

        public ParameterDefinitionOrBuilder getParameterOrBuilder(int index)
        {
            return (ParameterDefinitionOrBuilder)parameter_.get(index);
        }

        public boolean getIsAbstract()
        {
            return isAbstract_;
        }

        public boolean getIsAccessor()
        {
            return isAccessor_;
        }

        public boolean getIsConstructor()
        {
            return isConstructor_;
        }

        public boolean getIsDestructor()
        {
            return isDestructor_;
        }

        public boolean getIsExplicitInterfaceImplementation()
        {
            return isExplicitInterfaceImplementation_;
        }

        public boolean getIsStatic()
        {
            return isStatic_;
        }

        public boolean getIsVirtual()
        {
            return isVirtual_;
        }

        public boolean getIsOperator()
        {
            return isOperator_;
        }

        public boolean getIsExtern()
        {
            return isExtern_;
        }

        public boolean getIsUnsafe()
        {
            return isUnsafe_;
        }

        public boolean getIsSealed()
        {
            return isSealed_;
        }

        public boolean hasReturnType()
        {
            return returnType_ != null;
        }

        public TypeDefinition getReturnType()
        {
            return returnType_ != null ? returnType_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getReturnTypeOrBuilder()
        {
            return getReturnType();
        }

        public List getAttributesList()
        {
            return attributes_;
        }

        public List getAttributesOrBuilderList()
        {
            return attributes_;
        }

        public int getAttributesCount()
        {
            return attributes_.size();
        }

        public AttributeDefinition getAttributes(int index)
        {
            return (AttributeDefinition)attributes_.get(index);
        }

        public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
        {
            return (AttributeDefinitionOrBuilder)attributes_.get(index);
        }

        public String getFullName()
        {
            Object ref = fullName_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                fullName_ = s;
                return s;
            }
        }

        public ByteString getFullNameBytes()
        {
            Object ref = fullName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                fullName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean hasDeclaringType()
        {
            return declaringType_ != null;
        }

        public TypeDefinition getDeclaringType()
        {
            return declaringType_ != null ? declaringType_ : TypeDefinition.getDefaultInstance();
        }

        public TypeDefinitionOrBuilder getDeclaringTypeOrBuilder()
        {
            return getDeclaringType();
        }

        public int getPeToken()
        {
            return peToken_;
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
            if(accessibility_ != Accessibility.NONE.getNumber())
                output.writeEnum(1, accessibility_);
            if(!getNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, name_);
            if(hasBody_)
                output.writeBool(3, hasBody_);
            for(int i = 0; i < parameter_.size(); i++)
                output.writeMessage(4, (MessageLite)parameter_.get(i));

            if(isAbstract_)
                output.writeBool(5, isAbstract_);
            if(isAccessor_)
                output.writeBool(6, isAccessor_);
            if(isConstructor_)
                output.writeBool(7, isConstructor_);
            if(isDestructor_)
                output.writeBool(8, isDestructor_);
            if(isExplicitInterfaceImplementation_)
                output.writeBool(9, isExplicitInterfaceImplementation_);
            if(isStatic_)
                output.writeBool(10, isStatic_);
            if(isVirtual_)
                output.writeBool(11, isVirtual_);
            if(returnType_ != null)
                output.writeMessage(12, getReturnType());
            for(int i = 0; i < attributes_.size(); i++)
                output.writeMessage(13, (MessageLite)attributes_.get(i));

            if(!getFullNameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 14, fullName_);
            if(declaringType_ != null)
                output.writeMessage(15, getDeclaringType());
            if(isOperator_)
                output.writeBool(16, isOperator_);
            if(isExtern_)
                output.writeBool(17, isExtern_);
            if(isUnsafe_)
                output.writeBool(18, isUnsafe_);
            if(isSealed_)
                output.writeBool(19, isSealed_);
            if(peToken_ != 0)
                output.writeInt32(20, peToken_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(accessibility_ != Accessibility.NONE.getNumber())
                size += CodedOutputStream.computeEnumSize(1, accessibility_);
            if(!getNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, name_);
            if(hasBody_)
                size += CodedOutputStream.computeBoolSize(3, hasBody_);
            for(int i = 0; i < parameter_.size(); i++)
                size += CodedOutputStream.computeMessageSize(4, (MessageLite)parameter_.get(i));

            if(isAbstract_)
                size += CodedOutputStream.computeBoolSize(5, isAbstract_);
            if(isAccessor_)
                size += CodedOutputStream.computeBoolSize(6, isAccessor_);
            if(isConstructor_)
                size += CodedOutputStream.computeBoolSize(7, isConstructor_);
            if(isDestructor_)
                size += CodedOutputStream.computeBoolSize(8, isDestructor_);
            if(isExplicitInterfaceImplementation_)
                size += CodedOutputStream.computeBoolSize(9, isExplicitInterfaceImplementation_);
            if(isStatic_)
                size += CodedOutputStream.computeBoolSize(10, isStatic_);
            if(isVirtual_)
                size += CodedOutputStream.computeBoolSize(11, isVirtual_);
            if(returnType_ != null)
                size += CodedOutputStream.computeMessageSize(12, getReturnType());
            for(int i = 0; i < attributes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(13, (MessageLite)attributes_.get(i));

            if(!getFullNameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(14, fullName_);
            if(declaringType_ != null)
                size += CodedOutputStream.computeMessageSize(15, getDeclaringType());
            if(isOperator_)
                size += CodedOutputStream.computeBoolSize(16, isOperator_);
            if(isExtern_)
                size += CodedOutputStream.computeBoolSize(17, isExtern_);
            if(isUnsafe_)
                size += CodedOutputStream.computeBoolSize(18, isUnsafe_);
            if(isSealed_)
                size += CodedOutputStream.computeBoolSize(19, isSealed_);
            if(peToken_ != 0)
                size += CodedOutputStream.computeInt32Size(20, peToken_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof MethodDefinition))
                return super.equals(obj);
            MethodDefinition other = (MethodDefinition)obj;
            if(accessibility_ != other.accessibility_ || !getName().equals(other.getName()) || getHasBody() != other.getHasBody() || !getParameterList().equals(other.getParameterList()))
                return false;
            if(getIsAbstract() != other.getIsAbstract() || getIsAccessor() != other.getIsAccessor() || getIsConstructor() != other.getIsConstructor() || getIsDestructor() != other.getIsDestructor())
                return false;
            if(getIsExplicitInterfaceImplementation() != other.getIsExplicitInterfaceImplementation() || getIsStatic() != other.getIsStatic() || getIsVirtual() != other.getIsVirtual() || getIsOperator() != other.getIsOperator())
                return false;
            if(getIsExtern() != other.getIsExtern() || getIsUnsafe() != other.getIsUnsafe() || getIsSealed() != other.getIsSealed() || hasReturnType() != other.hasReturnType())
                return false;
            if(hasReturnType() && !getReturnType().equals(other.getReturnType()))
                return false;
            if(!getAttributesList().equals(other.getAttributesList()))
                return false;
            if(!getFullName().equals(other.getFullName()))
                return false;
            if(hasDeclaringType() != other.hasDeclaringType())
                return false;
            if(hasDeclaringType() && !getDeclaringType().equals(other.getDeclaringType()))
                return false;
            if(getPeToken() != other.getPeToken())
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
            hash = 53 * hash + accessibility_;
            hash = 37 * hash + 2;
            hash = 53 * hash + getName().hashCode();
            hash = 37 * hash + 3;
            hash = 53 * hash + Internal.hashBoolean(getHasBody());
            if(getParameterCount() > 0)
            {
                hash = 37 * hash + 4;
                hash = 53 * hash + getParameterList().hashCode();
            }
            hash = 37 * hash + 5;
            hash = 53 * hash + Internal.hashBoolean(getIsAbstract());
            hash = 37 * hash + 6;
            hash = 53 * hash + Internal.hashBoolean(getIsAccessor());
            hash = 37 * hash + 7;
            hash = 53 * hash + Internal.hashBoolean(getIsConstructor());
            hash = 37 * hash + 8;
            hash = 53 * hash + Internal.hashBoolean(getIsDestructor());
            hash = 37 * hash + 9;
            hash = 53 * hash + Internal.hashBoolean(getIsExplicitInterfaceImplementation());
            hash = 37 * hash + 10;
            hash = 53 * hash + Internal.hashBoolean(getIsStatic());
            hash = 37 * hash + 11;
            hash = 53 * hash + Internal.hashBoolean(getIsVirtual());
            hash = 37 * hash + 16;
            hash = 53 * hash + Internal.hashBoolean(getIsOperator());
            hash = 37 * hash + 17;
            hash = 53 * hash + Internal.hashBoolean(getIsExtern());
            hash = 37 * hash + 18;
            hash = 53 * hash + Internal.hashBoolean(getIsUnsafe());
            hash = 37 * hash + 19;
            hash = 53 * hash + Internal.hashBoolean(getIsSealed());
            if(hasReturnType())
            {
                hash = 37 * hash + 12;
                hash = 53 * hash + getReturnType().hashCode();
            }
            if(getAttributesCount() > 0)
            {
                hash = 37 * hash + 13;
                hash = 53 * hash + getAttributesList().hashCode();
            }
            hash = 37 * hash + 14;
            hash = 53 * hash + getFullName().hashCode();
            if(hasDeclaringType())
            {
                hash = 37 * hash + 15;
                hash = 53 * hash + getDeclaringType().hashCode();
            }
            hash = 37 * hash + 20;
            hash = 53 * hash + getPeToken();
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static MethodDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (MethodDefinition)PARSER.parseFrom(data);
        }

        public static MethodDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (MethodDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static MethodDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (MethodDefinition)PARSER.parseFrom(data);
        }

        public static MethodDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (MethodDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static MethodDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (MethodDefinition)PARSER.parseFrom(data);
        }

        public static MethodDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (MethodDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static MethodDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (MethodDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static MethodDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (MethodDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static MethodDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (MethodDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static MethodDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (MethodDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static MethodDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (MethodDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static MethodDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (MethodDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(MethodDefinition prototype)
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

        public static MethodDefinition getDefaultInstance()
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

        public MethodDefinition getDefaultInstanceForType()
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
        public static final int ACCESSIBILITY_FIELD_NUMBER = 1;
        private int accessibility_;
        public static final int NAME_FIELD_NUMBER = 2;
        private volatile Object name_;
        public static final int HAS_BODY_FIELD_NUMBER = 3;
        private boolean hasBody_;
        public static final int PARAMETER_FIELD_NUMBER = 4;
        private List parameter_;
        public static final int IS_ABSTRACT_FIELD_NUMBER = 5;
        private boolean isAbstract_;
        public static final int IS_ACCESSOR_FIELD_NUMBER = 6;
        private boolean isAccessor_;
        public static final int IS_CONSTRUCTOR_FIELD_NUMBER = 7;
        private boolean isConstructor_;
        public static final int IS_DESTRUCTOR_FIELD_NUMBER = 8;
        private boolean isDestructor_;
        public static final int IS_EXPLICIT_INTERFACE_IMPLEMENTATION_FIELD_NUMBER = 9;
        private boolean isExplicitInterfaceImplementation_;
        public static final int IS_STATIC_FIELD_NUMBER = 10;
        private boolean isStatic_;
        public static final int IS_VIRTUAL_FIELD_NUMBER = 11;
        private boolean isVirtual_;
        public static final int IS_OPERATOR_FIELD_NUMBER = 16;
        private boolean isOperator_;
        public static final int IS_EXTERN_FIELD_NUMBER = 17;
        private boolean isExtern_;
        public static final int IS_UNSAFE_FIELD_NUMBER = 18;
        private boolean isUnsafe_;
        public static final int IS_SEALED_FIELD_NUMBER = 19;
        private boolean isSealed_;
        public static final int RETURN_TYPE_FIELD_NUMBER = 12;
        private TypeDefinition returnType_;
        public static final int ATTRIBUTES_FIELD_NUMBER = 13;
        private List attributes_;
        public static final int FULL_NAME_FIELD_NUMBER = 14;
        private volatile Object fullName_;
        public static final int DECLARING_TYPE_FIELD_NUMBER = 15;
        private TypeDefinition declaringType_;
        public static final int PE_TOKEN_FIELD_NUMBER = 20;
        private int peToken_;
        private byte memoizedIsInitialized;
        private static final MethodDefinition DEFAULT_INSTANCE = new MethodDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public MethodDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new MethodDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;


































        private MethodDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private MethodDefinition()
        {
            memoizedIsInitialized = -1;
            accessibility_ = 0;
            name_ = "";
            parameter_ = Collections.emptyList();
            attributes_ = Collections.emptyList();
            fullName_ = "";
        }

        private MethodDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        accessibility_ = rawValue;
                        break;
                    }

                    case 18: // '\022'
                    {
                        String s = input.readStringRequireUtf8();
                        name_ = s;
                        break;
                    }

                    case 24: // '\030'
                    {
                        hasBody_ = input.readBool();
                        break;
                    }

                    case 34: // '"'
                    {
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            parameter_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        parameter_.add(input.readMessage(ParameterDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 40: // '('
                    {
                        isAbstract_ = input.readBool();
                        break;
                    }

                    case 48: // '0'
                    {
                        isAccessor_ = input.readBool();
                        break;
                    }

                    case 56: // '8'
                    {
                        isConstructor_ = input.readBool();
                        break;
                    }

                    case 64: // '@'
                    {
                        isDestructor_ = input.readBool();
                        break;
                    }

                    case 72: // 'H'
                    {
                        isExplicitInterfaceImplementation_ = input.readBool();
                        break;
                    }

                    case 80: // 'P'
                    {
                        isStatic_ = input.readBool();
                        break;
                    }

                    case 88: // 'X'
                    {
                        isVirtual_ = input.readBool();
                        break;
                    }

                    case 98: // 'b'
                    {
                        TypeDefinition.Builder subBuilder = null;
                        if(returnType_ != null)
                            subBuilder = returnType_.toBuilder();
                        returnType_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(returnType_);
                            returnType_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 106: // 'j'
                    {
                        if((mutable_bitField0_ & 2) == 0)
                        {
                            attributes_ = new ArrayList();
                            mutable_bitField0_ |= 2;
                        }
                        attributes_.add(input.readMessage(AttributeDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 114: // 'r'
                    {
                        String s = input.readStringRequireUtf8();
                        fullName_ = s;
                        break;
                    }

                    case 122: // 'z'
                    {
                        TypeDefinition.Builder subBuilder = null;
                        if(declaringType_ != null)
                            subBuilder = declaringType_.toBuilder();
                        declaringType_ = (TypeDefinition)input.readMessage(TypeDefinition.parser(), extensionRegistry);
                        if(subBuilder != null)
                        {
                            subBuilder.mergeFrom(declaringType_);
                            declaringType_ = subBuilder.buildPartial();
                        }
                        break;
                    }

                    case 128: 
                    {
                        isOperator_ = input.readBool();
                        break;
                    }

                    case 136: 
                    {
                        isExtern_ = input.readBool();
                        break;
                    }

                    case 144: 
                    {
                        isUnsafe_ = input.readBool();
                        break;
                    }

                    case 152: 
                    {
                        isSealed_ = input.readBool();
                        break;
                    }

                    case 160: 
                    {
                        peToken_ = input.readInt32();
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
                parameter_ = Collections.unmodifiableList(parameter_);
            if((mutable_bitField0_ & 2) != 0)
                attributes_ = Collections.unmodifiableList(attributes_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_762;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                parameter_ = Collections.unmodifiableList(parameter_);
            if((mutable_bitField0_ & 2) != 0)
                attributes_ = Collections.unmodifiableList(attributes_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface MethodDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getAccessibilityValue();

        public abstract Accessibility getAccessibility();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract boolean getHasBody();

        public abstract List getParameterList();

        public abstract ParameterDefinition getParameter(int i);

        public abstract int getParameterCount();

        public abstract List getParameterOrBuilderList();

        public abstract ParameterDefinitionOrBuilder getParameterOrBuilder(int i);

        public abstract boolean getIsAbstract();

        public abstract boolean getIsAccessor();

        public abstract boolean getIsConstructor();

        public abstract boolean getIsDestructor();

        public abstract boolean getIsExplicitInterfaceImplementation();

        public abstract boolean getIsStatic();

        public abstract boolean getIsVirtual();

        public abstract boolean getIsOperator();

        public abstract boolean getIsExtern();

        public abstract boolean getIsUnsafe();

        public abstract boolean getIsSealed();

        public abstract boolean hasReturnType();

        public abstract TypeDefinition getReturnType();

        public abstract TypeDefinitionOrBuilder getReturnTypeOrBuilder();

        public abstract List getAttributesList();

        public abstract AttributeDefinition getAttributes(int i);

        public abstract int getAttributesCount();

        public abstract List getAttributesOrBuilderList();

        public abstract AttributeDefinitionOrBuilder getAttributesOrBuilder(int i);

        public abstract String getFullName();

        public abstract ByteString getFullNameBytes();

        public abstract boolean hasDeclaringType();

        public abstract TypeDefinition getDeclaringType();

        public abstract TypeDefinitionOrBuilder getDeclaringTypeOrBuilder();

        public abstract int getPeToken();
    }

    public static final class TypeDefinition extends GeneratedMessageV3
        implements TypeDefinitionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements TypeDefinitionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_TypeDefinition_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_TypeDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$TypeDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$TypeDefinition$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition)
                {
                    getDirectBaseTypesFieldBuilder();
                    getMethodsFieldBuilder();
                    getFieldsFieldBuilder();
                    getPropertiesFieldBuilder();
                    getNestedTypesFieldBuilder();
                    getAttributesFieldBuilder();
                    getGenericTypeArgumentsFieldBuilder();
                    getEventsFieldBuilder();
                }
            }

            public Builder clear()
            {
                super.clear();
                accessibility_ = 0;
                fullname_ = "";
                namespace_ = "";
                isAbstract_ = false;
                isReadOnly_ = false;
                isSealed_ = false;
                isStatic_ = false;
                declaringOuterClass_ = "";
                if(directBaseTypesBuilder_ == null)
                {
                    directBaseTypes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    directBaseTypesBuilder_.clear();
                }
                typeKind_ = 0;
                if(methodsBuilder_ == null)
                {
                    methods_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                } else
                {
                    methodsBuilder_.clear();
                }
                if(fieldsBuilder_ == null)
                {
                    fields_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                } else
                {
                    fieldsBuilder_.clear();
                }
                if(propertiesBuilder_ == null)
                {
                    properties_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -9;
                } else
                {
                    propertiesBuilder_.clear();
                }
                if(nestedTypesBuilder_ == null)
                {
                    nestedTypes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffef;
                } else
                {
                    nestedTypesBuilder_.clear();
                }
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffdf;
                } else
                {
                    attributesBuilder_.clear();
                }
                if(genericTypeArgumentsBuilder_ == null)
                {
                    genericTypeArguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffbf;
                } else
                {
                    genericTypeArgumentsBuilder_.clear();
                }
                arrayDimensions_ = 0;
                if(eventsBuilder_ == null)
                {
                    events_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffff7f;
                } else
                {
                    eventsBuilder_.clear();
                }
                peToken_ = 0;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_TypeDefinition_descriptor;
            }

            public TypeDefinition getDefaultInstanceForType()
            {
                return TypeDefinition.getDefaultInstance();
            }

            public TypeDefinition build()
            {
                TypeDefinition result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public TypeDefinition buildPartial()
            {
                TypeDefinition result = new TypeDefinition(this);
                int from_bitField0_ = bitField0_;
                result.accessibility_ = accessibility_;
                result.fullname_ = fullname_;
                result.namespace_ = namespace_;
                result.isAbstract_ = isAbstract_;
                result.isReadOnly_ = isReadOnly_;
                result.isSealed_ = isSealed_;
                result.isStatic_ = isStatic_;
                result.declaringOuterClass_ = declaringOuterClass_;
                if(directBaseTypesBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        directBaseTypes_ = Collections.unmodifiableList(directBaseTypes_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.directBaseTypes_ = directBaseTypes_;
                } else
                {
                    result.directBaseTypes_ = directBaseTypesBuilder_.build();
                }
                result.typeKind_ = typeKind_;
                if(methodsBuilder_ == null)
                {
                    if((bitField0_ & 2) != 0)
                    {
                        methods_ = Collections.unmodifiableList(methods_);
                        bitField0_ = bitField0_ & -3;
                    }
                    result.methods_ = methods_;
                } else
                {
                    result.methods_ = methodsBuilder_.build();
                }
                if(fieldsBuilder_ == null)
                {
                    if((bitField0_ & 4) != 0)
                    {
                        fields_ = Collections.unmodifiableList(fields_);
                        bitField0_ = bitField0_ & -5;
                    }
                    result.fields_ = fields_;
                } else
                {
                    result.fields_ = fieldsBuilder_.build();
                }
                if(propertiesBuilder_ == null)
                {
                    if((bitField0_ & 8) != 0)
                    {
                        properties_ = Collections.unmodifiableList(properties_);
                        bitField0_ = bitField0_ & -9;
                    }
                    result.properties_ = properties_;
                } else
                {
                    result.properties_ = propertiesBuilder_.build();
                }
                if(nestedTypesBuilder_ == null)
                {
                    if((bitField0_ & 0x10) != 0)
                    {
                        nestedTypes_ = Collections.unmodifiableList(nestedTypes_);
                        bitField0_ = bitField0_ & 0xffffffef;
                    }
                    result.nestedTypes_ = nestedTypes_;
                } else
                {
                    result.nestedTypes_ = nestedTypesBuilder_.build();
                }
                if(attributesBuilder_ == null)
                {
                    if((bitField0_ & 0x20) != 0)
                    {
                        attributes_ = Collections.unmodifiableList(attributes_);
                        bitField0_ = bitField0_ & 0xffffffdf;
                    }
                    result.attributes_ = attributes_;
                } else
                {
                    result.attributes_ = attributesBuilder_.build();
                }
                if(genericTypeArgumentsBuilder_ == null)
                {
                    if((bitField0_ & 0x40) != 0)
                    {
                        genericTypeArguments_ = Collections.unmodifiableList(genericTypeArguments_);
                        bitField0_ = bitField0_ & 0xffffffbf;
                    }
                    result.genericTypeArguments_ = genericTypeArguments_;
                } else
                {
                    result.genericTypeArguments_ = genericTypeArgumentsBuilder_.build();
                }
                result.arrayDimensions_ = arrayDimensions_;
                if(eventsBuilder_ == null)
                {
                    if((bitField0_ & 0x80) != 0)
                    {
                        events_ = Collections.unmodifiableList(events_);
                        bitField0_ = bitField0_ & 0xffffff7f;
                    }
                    result.events_ = events_;
                } else
                {
                    result.events_ = eventsBuilder_.build();
                }
                result.peToken_ = peToken_;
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
                if(other instanceof TypeDefinition)
                {
                    return mergeFrom((TypeDefinition)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(TypeDefinition other)
            {
                if(other == TypeDefinition.getDefaultInstance())
                    return this;
                if(other.accessibility_ != 0)
                    setAccessibilityValue(other.getAccessibilityValue());
                if(!other.getFullname().isEmpty())
                {
                    fullname_ = other.fullname_;
                    onChanged();
                }
                if(!other.getNamespace().isEmpty())
                {
                    namespace_ = other.namespace_;
                    onChanged();
                }
                if(other.getIsAbstract())
                    setIsAbstract(other.getIsAbstract());
                if(other.getIsReadOnly())
                    setIsReadOnly(other.getIsReadOnly());
                if(other.getIsSealed())
                    setIsSealed(other.getIsSealed());
                if(other.getIsStatic())
                    setIsStatic(other.getIsStatic());
                if(!other.getDeclaringOuterClass().isEmpty())
                {
                    declaringOuterClass_ = other.declaringOuterClass_;
                    onChanged();
                }
                if(directBaseTypesBuilder_ == null)
                {
                    if(!other.directBaseTypes_.isEmpty())
                    {
                        if(directBaseTypes_.isEmpty())
                        {
                            directBaseTypes_ = other.directBaseTypes_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureDirectBaseTypesIsMutable();
                            directBaseTypes_.addAll(other.directBaseTypes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.directBaseTypes_.isEmpty())
                    if(directBaseTypesBuilder_.isEmpty())
                    {
                        directBaseTypesBuilder_.dispose();
                        directBaseTypesBuilder_ = null;
                        directBaseTypes_ = other.directBaseTypes_;
                        bitField0_ = bitField0_ & -2;
                        directBaseTypesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getDirectBaseTypesFieldBuilder() : null;
                    } else
                    {
                        directBaseTypesBuilder_.addAllMessages(other.directBaseTypes_);
                    }
                if(other.typeKind_ != 0)
                    setTypeKindValue(other.getTypeKindValue());
                if(methodsBuilder_ == null)
                {
                    if(!other.methods_.isEmpty())
                    {
                        if(methods_.isEmpty())
                        {
                            methods_ = other.methods_;
                            bitField0_ = bitField0_ & -3;
                        } else
                        {
                            ensureMethodsIsMutable();
                            methods_.addAll(other.methods_);
                        }
                        onChanged();
                    }
                } else
                if(!other.methods_.isEmpty())
                    if(methodsBuilder_.isEmpty())
                    {
                        methodsBuilder_.dispose();
                        methodsBuilder_ = null;
                        methods_ = other.methods_;
                        bitField0_ = bitField0_ & -3;
                        methodsBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getMethodsFieldBuilder() : null;
                    } else
                    {
                        methodsBuilder_.addAllMessages(other.methods_);
                    }
                if(fieldsBuilder_ == null)
                {
                    if(!other.fields_.isEmpty())
                    {
                        if(fields_.isEmpty())
                        {
                            fields_ = other.fields_;
                            bitField0_ = bitField0_ & -5;
                        } else
                        {
                            ensureFieldsIsMutable();
                            fields_.addAll(other.fields_);
                        }
                        onChanged();
                    }
                } else
                if(!other.fields_.isEmpty())
                    if(fieldsBuilder_.isEmpty())
                    {
                        fieldsBuilder_.dispose();
                        fieldsBuilder_ = null;
                        fields_ = other.fields_;
                        bitField0_ = bitField0_ & -5;
                        fieldsBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getFieldsFieldBuilder() : null;
                    } else
                    {
                        fieldsBuilder_.addAllMessages(other.fields_);
                    }
                if(propertiesBuilder_ == null)
                {
                    if(!other.properties_.isEmpty())
                    {
                        if(properties_.isEmpty())
                        {
                            properties_ = other.properties_;
                            bitField0_ = bitField0_ & -9;
                        } else
                        {
                            ensurePropertiesIsMutable();
                            properties_.addAll(other.properties_);
                        }
                        onChanged();
                    }
                } else
                if(!other.properties_.isEmpty())
                    if(propertiesBuilder_.isEmpty())
                    {
                        propertiesBuilder_.dispose();
                        propertiesBuilder_ = null;
                        properties_ = other.properties_;
                        bitField0_ = bitField0_ & -9;
                        propertiesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getPropertiesFieldBuilder() : null;
                    } else
                    {
                        propertiesBuilder_.addAllMessages(other.properties_);
                    }
                if(nestedTypesBuilder_ == null)
                {
                    if(!other.nestedTypes_.isEmpty())
                    {
                        if(nestedTypes_.isEmpty())
                        {
                            nestedTypes_ = other.nestedTypes_;
                            bitField0_ = bitField0_ & 0xffffffef;
                        } else
                        {
                            ensureNestedTypesIsMutable();
                            nestedTypes_.addAll(other.nestedTypes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.nestedTypes_.isEmpty())
                    if(nestedTypesBuilder_.isEmpty())
                    {
                        nestedTypesBuilder_.dispose();
                        nestedTypesBuilder_ = null;
                        nestedTypes_ = other.nestedTypes_;
                        bitField0_ = bitField0_ & 0xffffffef;
                        nestedTypesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getNestedTypesFieldBuilder() : null;
                    } else
                    {
                        nestedTypesBuilder_.addAllMessages(other.nestedTypes_);
                    }
                if(attributesBuilder_ == null)
                {
                    if(!other.attributes_.isEmpty())
                    {
                        if(attributes_.isEmpty())
                        {
                            attributes_ = other.attributes_;
                            bitField0_ = bitField0_ & 0xffffffdf;
                        } else
                        {
                            ensureAttributesIsMutable();
                            attributes_.addAll(other.attributes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.attributes_.isEmpty())
                    if(attributesBuilder_.isEmpty())
                    {
                        attributesBuilder_.dispose();
                        attributesBuilder_ = null;
                        attributes_ = other.attributes_;
                        bitField0_ = bitField0_ & 0xffffffdf;
                        attributesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getAttributesFieldBuilder() : null;
                    } else
                    {
                        attributesBuilder_.addAllMessages(other.attributes_);
                    }
                if(genericTypeArgumentsBuilder_ == null)
                {
                    if(!other.genericTypeArguments_.isEmpty())
                    {
                        if(genericTypeArguments_.isEmpty())
                        {
                            genericTypeArguments_ = other.genericTypeArguments_;
                            bitField0_ = bitField0_ & 0xffffffbf;
                        } else
                        {
                            ensureGenericTypeArgumentsIsMutable();
                            genericTypeArguments_.addAll(other.genericTypeArguments_);
                        }
                        onChanged();
                    }
                } else
                if(!other.genericTypeArguments_.isEmpty())
                    if(genericTypeArgumentsBuilder_.isEmpty())
                    {
                        genericTypeArgumentsBuilder_.dispose();
                        genericTypeArgumentsBuilder_ = null;
                        genericTypeArguments_ = other.genericTypeArguments_;
                        bitField0_ = bitField0_ & 0xffffffbf;
                        genericTypeArgumentsBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getGenericTypeArgumentsFieldBuilder() : null;
                    } else
                    {
                        genericTypeArgumentsBuilder_.addAllMessages(other.genericTypeArguments_);
                    }
                if(other.getArrayDimensions() != 0)
                    setArrayDimensions(other.getArrayDimensions());
                if(eventsBuilder_ == null)
                {
                    if(!other.events_.isEmpty())
                    {
                        if(events_.isEmpty())
                        {
                            events_ = other.events_;
                            bitField0_ = bitField0_ & 0xffffff7f;
                        } else
                        {
                            ensureEventsIsMutable();
                            events_.addAll(other.events_);
                        }
                        onChanged();
                    }
                } else
                if(!other.events_.isEmpty())
                    if(eventsBuilder_.isEmpty())
                    {
                        eventsBuilder_.dispose();
                        eventsBuilder_ = null;
                        events_ = other.events_;
                        bitField0_ = bitField0_ & 0xffffff7f;
                        eventsBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$TypeDefinition ? getEventsFieldBuilder() : null;
                    } else
                    {
                        eventsBuilder_.addAllMessages(other.events_);
                    }
                if(other.getPeToken() != 0)
                    setPeToken(other.getPeToken());
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$1400);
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
                TypeDefinition parsedMessage = null;
                try
                {
                    parsedMessage = (TypeDefinition)TypeDefinition.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (TypeDefinition)e.getUnfinishedMessage();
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

            public int getAccessibilityValue()
            {
                return accessibility_;
            }

            public Builder setAccessibilityValue(int value)
            {
                accessibility_ = value;
                onChanged();
                return this;
            }

            public Accessibility getAccessibility()
            {
                Accessibility result = Accessibility.valueOf(accessibility_);
                return result != null ? result : Accessibility.UNRECOGNIZED;
            }

            public Builder setAccessibility(Accessibility value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    accessibility_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearAccessibility()
            {
                accessibility_ = 0;
                onChanged();
                return this;
            }

            public String getFullname()
            {
                Object ref = fullname_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    fullname_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getFullnameBytes()
            {
                Object ref = fullname_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    fullname_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setFullname(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    fullname_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearFullname()
            {
                fullname_ = TypeDefinition.getDefaultInstance().getFullname();
                onChanged();
                return this;
            }

            public Builder setFullnameBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    TypeDefinition.checkByteStringIsUtf8(value);
                    fullname_ = value;
                    onChanged();
                    return this;
                }
            }

            public String getNamespace()
            {
                Object ref = namespace_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    namespace_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getNamespaceBytes()
            {
                Object ref = namespace_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    namespace_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setNamespace(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    namespace_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearNamespace()
            {
                namespace_ = TypeDefinition.getDefaultInstance().getNamespace();
                onChanged();
                return this;
            }

            public Builder setNamespaceBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    TypeDefinition.checkByteStringIsUtf8(value);
                    namespace_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean getIsAbstract()
            {
                return isAbstract_;
            }

            public Builder setIsAbstract(boolean value)
            {
                isAbstract_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsAbstract()
            {
                isAbstract_ = false;
                onChanged();
                return this;
            }

            public boolean getIsReadOnly()
            {
                return isReadOnly_;
            }

            public Builder setIsReadOnly(boolean value)
            {
                isReadOnly_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsReadOnly()
            {
                isReadOnly_ = false;
                onChanged();
                return this;
            }

            public boolean getIsSealed()
            {
                return isSealed_;
            }

            public Builder setIsSealed(boolean value)
            {
                isSealed_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsSealed()
            {
                isSealed_ = false;
                onChanged();
                return this;
            }

            public boolean getIsStatic()
            {
                return isStatic_;
            }

            public Builder setIsStatic(boolean value)
            {
                isStatic_ = value;
                onChanged();
                return this;
            }

            public Builder clearIsStatic()
            {
                isStatic_ = false;
                onChanged();
                return this;
            }

            public String getDeclaringOuterClass()
            {
                Object ref = declaringOuterClass_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    declaringOuterClass_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getDeclaringOuterClassBytes()
            {
                Object ref = declaringOuterClass_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    declaringOuterClass_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setDeclaringOuterClass(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    declaringOuterClass_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearDeclaringOuterClass()
            {
                declaringOuterClass_ = TypeDefinition.getDefaultInstance().getDeclaringOuterClass();
                onChanged();
                return this;
            }

            public Builder setDeclaringOuterClassBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    TypeDefinition.checkByteStringIsUtf8(value);
                    declaringOuterClass_ = value;
                    onChanged();
                    return this;
                }
            }

            private void ensureDirectBaseTypesIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    directBaseTypes_ = new ArrayList(directBaseTypes_);
                    bitField0_ |= 1;
                }
            }

            public List getDirectBaseTypesList()
            {
                if(directBaseTypesBuilder_ == null)
                    return Collections.unmodifiableList(directBaseTypes_);
                else
                    return directBaseTypesBuilder_.getMessageList();
            }

            public int getDirectBaseTypesCount()
            {
                if(directBaseTypesBuilder_ == null)
                    return directBaseTypes_.size();
                else
                    return directBaseTypesBuilder_.getCount();
            }

            public TypeDefinition getDirectBaseTypes(int index)
            {
                if(directBaseTypesBuilder_ == null)
                    return (TypeDefinition)directBaseTypes_.get(index);
                else
                    return (TypeDefinition)directBaseTypesBuilder_.getMessage(index);
            }

            public Builder setDirectBaseTypes(int index, TypeDefinition value)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.set(index, value);
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setDirectBaseTypes(int index, Builder builderForValue)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addDirectBaseTypes(TypeDefinition value)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.add(value);
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addDirectBaseTypes(int index, TypeDefinition value)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.add(index, value);
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addDirectBaseTypes(Builder builderForValue)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addDirectBaseTypes(int index, Builder builderForValue)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllDirectBaseTypes(Iterable values)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    ensureDirectBaseTypesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, directBaseTypes_);
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearDirectBaseTypes()
            {
                if(directBaseTypesBuilder_ == null)
                {
                    directBaseTypes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.clear();
                }
                return this;
            }

            public Builder removeDirectBaseTypes(int index)
            {
                if(directBaseTypesBuilder_ == null)
                {
                    ensureDirectBaseTypesIsMutable();
                    directBaseTypes_.remove(index);
                    onChanged();
                } else
                {
                    directBaseTypesBuilder_.remove(index);
                }
                return this;
            }

            public Builder getDirectBaseTypesBuilder(int index)
            {
                return (Builder)getDirectBaseTypesFieldBuilder().getBuilder(index);
            }

            public TypeDefinitionOrBuilder getDirectBaseTypesOrBuilder(int index)
            {
                if(directBaseTypesBuilder_ == null)
                    return (TypeDefinitionOrBuilder)directBaseTypes_.get(index);
                else
                    return (TypeDefinitionOrBuilder)directBaseTypesBuilder_.getMessageOrBuilder(index);
            }

            public List getDirectBaseTypesOrBuilderList()
            {
                if(directBaseTypesBuilder_ != null)
                    return directBaseTypesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(directBaseTypes_);
            }

            public Builder addDirectBaseTypesBuilder()
            {
                return (Builder)getDirectBaseTypesFieldBuilder().addBuilder(TypeDefinition.getDefaultInstance());
            }

            public Builder addDirectBaseTypesBuilder(int index)
            {
                return (Builder)getDirectBaseTypesFieldBuilder().addBuilder(index, TypeDefinition.getDefaultInstance());
            }

            public List getDirectBaseTypesBuilderList()
            {
                return getDirectBaseTypesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getDirectBaseTypesFieldBuilder()
            {
                if(directBaseTypesBuilder_ == null)
                {
                    directBaseTypesBuilder_ = new RepeatedFieldBuilderV3(directBaseTypes_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    directBaseTypes_ = null;
                }
                return directBaseTypesBuilder_;
            }

            public int getTypeKindValue()
            {
                return typeKind_;
            }

            public Builder setTypeKindValue(int value)
            {
                typeKind_ = value;
                onChanged();
                return this;
            }

            public TypeKindDef getTypeKind()
            {
                TypeKindDef result = TypeKindDef.valueOf(typeKind_);
                return result != null ? result : TypeKindDef.UNRECOGNIZED;
            }

            public Builder setTypeKind(TypeKindDef value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    typeKind_ = value.getNumber();
                    onChanged();
                    return this;
                }
            }

            public Builder clearTypeKind()
            {
                typeKind_ = 0;
                onChanged();
                return this;
            }

            private void ensureMethodsIsMutable()
            {
                if((bitField0_ & 2) == 0)
                {
                    methods_ = new ArrayList(methods_);
                    bitField0_ |= 2;
                }
            }

            public List getMethodsList()
            {
                if(methodsBuilder_ == null)
                    return Collections.unmodifiableList(methods_);
                else
                    return methodsBuilder_.getMessageList();
            }

            public int getMethodsCount()
            {
                if(methodsBuilder_ == null)
                    return methods_.size();
                else
                    return methodsBuilder_.getCount();
            }

            public MethodDefinition getMethods(int index)
            {
                if(methodsBuilder_ == null)
                    return (MethodDefinition)methods_.get(index);
                else
                    return (MethodDefinition)methodsBuilder_.getMessage(index);
            }

            public Builder setMethods(int index, MethodDefinition value)
            {
                if(methodsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureMethodsIsMutable();
                    methods_.set(index, value);
                    onChanged();
                } else
                {
                    methodsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setMethods(int index, MethodDefinition.Builder builderForValue)
            {
                if(methodsBuilder_ == null)
                {
                    ensureMethodsIsMutable();
                    methods_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    methodsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addMethods(MethodDefinition value)
            {
                if(methodsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureMethodsIsMutable();
                    methods_.add(value);
                    onChanged();
                } else
                {
                    methodsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addMethods(int index, MethodDefinition value)
            {
                if(methodsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureMethodsIsMutable();
                    methods_.add(index, value);
                    onChanged();
                } else
                {
                    methodsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addMethods(MethodDefinition.Builder builderForValue)
            {
                if(methodsBuilder_ == null)
                {
                    ensureMethodsIsMutable();
                    methods_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    methodsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addMethods(int index, MethodDefinition.Builder builderForValue)
            {
                if(methodsBuilder_ == null)
                {
                    ensureMethodsIsMutable();
                    methods_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    methodsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllMethods(Iterable values)
            {
                if(methodsBuilder_ == null)
                {
                    ensureMethodsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, methods_);
                    onChanged();
                } else
                {
                    methodsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearMethods()
            {
                if(methodsBuilder_ == null)
                {
                    methods_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -3;
                    onChanged();
                } else
                {
                    methodsBuilder_.clear();
                }
                return this;
            }

            public Builder removeMethods(int index)
            {
                if(methodsBuilder_ == null)
                {
                    ensureMethodsIsMutable();
                    methods_.remove(index);
                    onChanged();
                } else
                {
                    methodsBuilder_.remove(index);
                }
                return this;
            }

            public MethodDefinition.Builder getMethodsBuilder(int index)
            {
                return (MethodDefinition.Builder)getMethodsFieldBuilder().getBuilder(index);
            }

            public MethodDefinitionOrBuilder getMethodsOrBuilder(int index)
            {
                if(methodsBuilder_ == null)
                    return (MethodDefinitionOrBuilder)methods_.get(index);
                else
                    return (MethodDefinitionOrBuilder)methodsBuilder_.getMessageOrBuilder(index);
            }

            public List getMethodsOrBuilderList()
            {
                if(methodsBuilder_ != null)
                    return methodsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(methods_);
            }

            public MethodDefinition.Builder addMethodsBuilder()
            {
                return (MethodDefinition.Builder)getMethodsFieldBuilder().addBuilder(MethodDefinition.getDefaultInstance());
            }

            public MethodDefinition.Builder addMethodsBuilder(int index)
            {
                return (MethodDefinition.Builder)getMethodsFieldBuilder().addBuilder(index, MethodDefinition.getDefaultInstance());
            }

            public List getMethodsBuilderList()
            {
                return getMethodsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getMethodsFieldBuilder()
            {
                if(methodsBuilder_ == null)
                {
                    methodsBuilder_ = new RepeatedFieldBuilderV3(methods_, (bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    methods_ = null;
                }
                return methodsBuilder_;
            }

            private void ensureFieldsIsMutable()
            {
                if((bitField0_ & 4) == 0)
                {
                    fields_ = new ArrayList(fields_);
                    bitField0_ |= 4;
                }
            }

            public List getFieldsList()
            {
                if(fieldsBuilder_ == null)
                    return Collections.unmodifiableList(fields_);
                else
                    return fieldsBuilder_.getMessageList();
            }

            public int getFieldsCount()
            {
                if(fieldsBuilder_ == null)
                    return fields_.size();
                else
                    return fieldsBuilder_.getCount();
            }

            public FieldDefinition getFields(int index)
            {
                if(fieldsBuilder_ == null)
                    return (FieldDefinition)fields_.get(index);
                else
                    return (FieldDefinition)fieldsBuilder_.getMessage(index);
            }

            public Builder setFields(int index, FieldDefinition value)
            {
                if(fieldsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFieldsIsMutable();
                    fields_.set(index, value);
                    onChanged();
                } else
                {
                    fieldsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setFields(int index, FieldDefinition.Builder builderForValue)
            {
                if(fieldsBuilder_ == null)
                {
                    ensureFieldsIsMutable();
                    fields_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    fieldsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addFields(FieldDefinition value)
            {
                if(fieldsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFieldsIsMutable();
                    fields_.add(value);
                    onChanged();
                } else
                {
                    fieldsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addFields(int index, FieldDefinition value)
            {
                if(fieldsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFieldsIsMutable();
                    fields_.add(index, value);
                    onChanged();
                } else
                {
                    fieldsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addFields(FieldDefinition.Builder builderForValue)
            {
                if(fieldsBuilder_ == null)
                {
                    ensureFieldsIsMutable();
                    fields_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    fieldsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addFields(int index, FieldDefinition.Builder builderForValue)
            {
                if(fieldsBuilder_ == null)
                {
                    ensureFieldsIsMutable();
                    fields_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    fieldsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllFields(Iterable values)
            {
                if(fieldsBuilder_ == null)
                {
                    ensureFieldsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, fields_);
                    onChanged();
                } else
                {
                    fieldsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearFields()
            {
                if(fieldsBuilder_ == null)
                {
                    fields_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                    onChanged();
                } else
                {
                    fieldsBuilder_.clear();
                }
                return this;
            }

            public Builder removeFields(int index)
            {
                if(fieldsBuilder_ == null)
                {
                    ensureFieldsIsMutable();
                    fields_.remove(index);
                    onChanged();
                } else
                {
                    fieldsBuilder_.remove(index);
                }
                return this;
            }

            public FieldDefinition.Builder getFieldsBuilder(int index)
            {
                return (FieldDefinition.Builder)getFieldsFieldBuilder().getBuilder(index);
            }

            public FieldDefinitionOrBuilder getFieldsOrBuilder(int index)
            {
                if(fieldsBuilder_ == null)
                    return (FieldDefinitionOrBuilder)fields_.get(index);
                else
                    return (FieldDefinitionOrBuilder)fieldsBuilder_.getMessageOrBuilder(index);
            }

            public List getFieldsOrBuilderList()
            {
                if(fieldsBuilder_ != null)
                    return fieldsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(fields_);
            }

            public FieldDefinition.Builder addFieldsBuilder()
            {
                return (FieldDefinition.Builder)getFieldsFieldBuilder().addBuilder(FieldDefinition.getDefaultInstance());
            }

            public FieldDefinition.Builder addFieldsBuilder(int index)
            {
                return (FieldDefinition.Builder)getFieldsFieldBuilder().addBuilder(index, FieldDefinition.getDefaultInstance());
            }

            public List getFieldsBuilderList()
            {
                return getFieldsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getFieldsFieldBuilder()
            {
                if(fieldsBuilder_ == null)
                {
                    fieldsBuilder_ = new RepeatedFieldBuilderV3(fields_, (bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    fields_ = null;
                }
                return fieldsBuilder_;
            }

            private void ensurePropertiesIsMutable()
            {
                if((bitField0_ & 8) == 0)
                {
                    properties_ = new ArrayList(properties_);
                    bitField0_ |= 8;
                }
            }

            public List getPropertiesList()
            {
                if(propertiesBuilder_ == null)
                    return Collections.unmodifiableList(properties_);
                else
                    return propertiesBuilder_.getMessageList();
            }

            public int getPropertiesCount()
            {
                if(propertiesBuilder_ == null)
                    return properties_.size();
                else
                    return propertiesBuilder_.getCount();
            }

            public PropertyDefinition getProperties(int index)
            {
                if(propertiesBuilder_ == null)
                    return (PropertyDefinition)properties_.get(index);
                else
                    return (PropertyDefinition)propertiesBuilder_.getMessage(index);
            }

            public Builder setProperties(int index, PropertyDefinition value)
            {
                if(propertiesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensurePropertiesIsMutable();
                    properties_.set(index, value);
                    onChanged();
                } else
                {
                    propertiesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setProperties(int index, PropertyDefinition.Builder builderForValue)
            {
                if(propertiesBuilder_ == null)
                {
                    ensurePropertiesIsMutable();
                    properties_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    propertiesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addProperties(PropertyDefinition value)
            {
                if(propertiesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensurePropertiesIsMutable();
                    properties_.add(value);
                    onChanged();
                } else
                {
                    propertiesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addProperties(int index, PropertyDefinition value)
            {
                if(propertiesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensurePropertiesIsMutable();
                    properties_.add(index, value);
                    onChanged();
                } else
                {
                    propertiesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addProperties(PropertyDefinition.Builder builderForValue)
            {
                if(propertiesBuilder_ == null)
                {
                    ensurePropertiesIsMutable();
                    properties_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    propertiesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addProperties(int index, PropertyDefinition.Builder builderForValue)
            {
                if(propertiesBuilder_ == null)
                {
                    ensurePropertiesIsMutable();
                    properties_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    propertiesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllProperties(Iterable values)
            {
                if(propertiesBuilder_ == null)
                {
                    ensurePropertiesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, properties_);
                    onChanged();
                } else
                {
                    propertiesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearProperties()
            {
                if(propertiesBuilder_ == null)
                {
                    properties_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -9;
                    onChanged();
                } else
                {
                    propertiesBuilder_.clear();
                }
                return this;
            }

            public Builder removeProperties(int index)
            {
                if(propertiesBuilder_ == null)
                {
                    ensurePropertiesIsMutable();
                    properties_.remove(index);
                    onChanged();
                } else
                {
                    propertiesBuilder_.remove(index);
                }
                return this;
            }

            public PropertyDefinition.Builder getPropertiesBuilder(int index)
            {
                return (PropertyDefinition.Builder)getPropertiesFieldBuilder().getBuilder(index);
            }

            public PropertyDefinitionOrBuilder getPropertiesOrBuilder(int index)
            {
                if(propertiesBuilder_ == null)
                    return (PropertyDefinitionOrBuilder)properties_.get(index);
                else
                    return (PropertyDefinitionOrBuilder)propertiesBuilder_.getMessageOrBuilder(index);
            }

            public List getPropertiesOrBuilderList()
            {
                if(propertiesBuilder_ != null)
                    return propertiesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(properties_);
            }

            public PropertyDefinition.Builder addPropertiesBuilder()
            {
                return (PropertyDefinition.Builder)getPropertiesFieldBuilder().addBuilder(PropertyDefinition.getDefaultInstance());
            }

            public PropertyDefinition.Builder addPropertiesBuilder(int index)
            {
                return (PropertyDefinition.Builder)getPropertiesFieldBuilder().addBuilder(index, PropertyDefinition.getDefaultInstance());
            }

            public List getPropertiesBuilderList()
            {
                return getPropertiesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getPropertiesFieldBuilder()
            {
                if(propertiesBuilder_ == null)
                {
                    propertiesBuilder_ = new RepeatedFieldBuilderV3(properties_, (bitField0_ & 8) != 0, getParentForChildren(), isClean());
                    properties_ = null;
                }
                return propertiesBuilder_;
            }

            private void ensureNestedTypesIsMutable()
            {
                if((bitField0_ & 0x10) == 0)
                {
                    nestedTypes_ = new ArrayList(nestedTypes_);
                    bitField0_ |= 0x10;
                }
            }

            public List getNestedTypesList()
            {
                if(nestedTypesBuilder_ == null)
                    return Collections.unmodifiableList(nestedTypes_);
                else
                    return nestedTypesBuilder_.getMessageList();
            }

            public int getNestedTypesCount()
            {
                if(nestedTypesBuilder_ == null)
                    return nestedTypes_.size();
                else
                    return nestedTypesBuilder_.getCount();
            }

            public TypeDefinition getNestedTypes(int index)
            {
                if(nestedTypesBuilder_ == null)
                    return (TypeDefinition)nestedTypes_.get(index);
                else
                    return (TypeDefinition)nestedTypesBuilder_.getMessage(index);
            }

            public Builder setNestedTypes(int index, TypeDefinition value)
            {
                if(nestedTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureNestedTypesIsMutable();
                    nestedTypes_.set(index, value);
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setNestedTypes(int index, Builder builderForValue)
            {
                if(nestedTypesBuilder_ == null)
                {
                    ensureNestedTypesIsMutable();
                    nestedTypes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addNestedTypes(TypeDefinition value)
            {
                if(nestedTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureNestedTypesIsMutable();
                    nestedTypes_.add(value);
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addNestedTypes(int index, TypeDefinition value)
            {
                if(nestedTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureNestedTypesIsMutable();
                    nestedTypes_.add(index, value);
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addNestedTypes(Builder builderForValue)
            {
                if(nestedTypesBuilder_ == null)
                {
                    ensureNestedTypesIsMutable();
                    nestedTypes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addNestedTypes(int index, Builder builderForValue)
            {
                if(nestedTypesBuilder_ == null)
                {
                    ensureNestedTypesIsMutable();
                    nestedTypes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllNestedTypes(Iterable values)
            {
                if(nestedTypesBuilder_ == null)
                {
                    ensureNestedTypesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, nestedTypes_);
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearNestedTypes()
            {
                if(nestedTypesBuilder_ == null)
                {
                    nestedTypes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffef;
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.clear();
                }
                return this;
            }

            public Builder removeNestedTypes(int index)
            {
                if(nestedTypesBuilder_ == null)
                {
                    ensureNestedTypesIsMutable();
                    nestedTypes_.remove(index);
                    onChanged();
                } else
                {
                    nestedTypesBuilder_.remove(index);
                }
                return this;
            }

            public Builder getNestedTypesBuilder(int index)
            {
                return (Builder)getNestedTypesFieldBuilder().getBuilder(index);
            }

            public TypeDefinitionOrBuilder getNestedTypesOrBuilder(int index)
            {
                if(nestedTypesBuilder_ == null)
                    return (TypeDefinitionOrBuilder)nestedTypes_.get(index);
                else
                    return (TypeDefinitionOrBuilder)nestedTypesBuilder_.getMessageOrBuilder(index);
            }

            public List getNestedTypesOrBuilderList()
            {
                if(nestedTypesBuilder_ != null)
                    return nestedTypesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(nestedTypes_);
            }

            public Builder addNestedTypesBuilder()
            {
                return (Builder)getNestedTypesFieldBuilder().addBuilder(TypeDefinition.getDefaultInstance());
            }

            public Builder addNestedTypesBuilder(int index)
            {
                return (Builder)getNestedTypesFieldBuilder().addBuilder(index, TypeDefinition.getDefaultInstance());
            }

            public List getNestedTypesBuilderList()
            {
                return getNestedTypesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getNestedTypesFieldBuilder()
            {
                if(nestedTypesBuilder_ == null)
                {
                    nestedTypesBuilder_ = new RepeatedFieldBuilderV3(nestedTypes_, (bitField0_ & 0x10) != 0, getParentForChildren(), isClean());
                    nestedTypes_ = null;
                }
                return nestedTypesBuilder_;
            }

            private void ensureAttributesIsMutable()
            {
                if((bitField0_ & 0x20) == 0)
                {
                    attributes_ = new ArrayList(attributes_);
                    bitField0_ |= 0x20;
                }
            }

            public List getAttributesList()
            {
                if(attributesBuilder_ == null)
                    return Collections.unmodifiableList(attributes_);
                else
                    return attributesBuilder_.getMessageList();
            }

            public int getAttributesCount()
            {
                if(attributesBuilder_ == null)
                    return attributes_.size();
                else
                    return attributesBuilder_.getCount();
            }

            public AttributeDefinition getAttributes(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinition)attributes_.get(index);
                else
                    return (AttributeDefinition)attributesBuilder_.getMessage(index);
            }

            public Builder setAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.set(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition value)
            {
                if(attributesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureAttributesIsMutable();
                    attributes_.add(index, value);
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addAttributes(AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addAttributes(int index, AttributeDefinition.Builder builderForValue)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    attributesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllAttributes(Iterable values)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, attributes_);
                    onChanged();
                } else
                {
                    attributesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearAttributes()
            {
                if(attributesBuilder_ == null)
                {
                    attributes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffdf;
                    onChanged();
                } else
                {
                    attributesBuilder_.clear();
                }
                return this;
            }

            public Builder removeAttributes(int index)
            {
                if(attributesBuilder_ == null)
                {
                    ensureAttributesIsMutable();
                    attributes_.remove(index);
                    onChanged();
                } else
                {
                    attributesBuilder_.remove(index);
                }
                return this;
            }

            public AttributeDefinition.Builder getAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().getBuilder(index);
            }

            public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
            {
                if(attributesBuilder_ == null)
                    return (AttributeDefinitionOrBuilder)attributes_.get(index);
                else
                    return (AttributeDefinitionOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
            }

            public List getAttributesOrBuilderList()
            {
                if(attributesBuilder_ != null)
                    return attributesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(attributes_);
            }

            public AttributeDefinition.Builder addAttributesBuilder()
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(AttributeDefinition.getDefaultInstance());
            }

            public AttributeDefinition.Builder addAttributesBuilder(int index)
            {
                return (AttributeDefinition.Builder)getAttributesFieldBuilder().addBuilder(index, AttributeDefinition.getDefaultInstance());
            }

            public List getAttributesBuilderList()
            {
                return getAttributesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getAttributesFieldBuilder()
            {
                if(attributesBuilder_ == null)
                {
                    attributesBuilder_ = new RepeatedFieldBuilderV3(attributes_, (bitField0_ & 0x20) != 0, getParentForChildren(), isClean());
                    attributes_ = null;
                }
                return attributesBuilder_;
            }

            private void ensureGenericTypeArgumentsIsMutable()
            {
                if((bitField0_ & 0x40) == 0)
                {
                    genericTypeArguments_ = new ArrayList(genericTypeArguments_);
                    bitField0_ |= 0x40;
                }
            }

            public List getGenericTypeArgumentsList()
            {
                if(genericTypeArgumentsBuilder_ == null)
                    return Collections.unmodifiableList(genericTypeArguments_);
                else
                    return genericTypeArgumentsBuilder_.getMessageList();
            }

            public int getGenericTypeArgumentsCount()
            {
                if(genericTypeArgumentsBuilder_ == null)
                    return genericTypeArguments_.size();
                else
                    return genericTypeArgumentsBuilder_.getCount();
            }

            public TypeDefinition getGenericTypeArguments(int index)
            {
                if(genericTypeArgumentsBuilder_ == null)
                    return (TypeDefinition)genericTypeArguments_.get(index);
                else
                    return (TypeDefinition)genericTypeArgumentsBuilder_.getMessage(index);
            }

            public Builder setGenericTypeArguments(int index, TypeDefinition value)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.set(index, value);
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setGenericTypeArguments(int index, Builder builderForValue)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addGenericTypeArguments(TypeDefinition value)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.add(value);
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addGenericTypeArguments(int index, TypeDefinition value)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.add(index, value);
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addGenericTypeArguments(Builder builderForValue)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addGenericTypeArguments(int index, Builder builderForValue)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllGenericTypeArguments(Iterable values)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    ensureGenericTypeArgumentsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, genericTypeArguments_);
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearGenericTypeArguments()
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    genericTypeArguments_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffbf;
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.clear();
                }
                return this;
            }

            public Builder removeGenericTypeArguments(int index)
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    ensureGenericTypeArgumentsIsMutable();
                    genericTypeArguments_.remove(index);
                    onChanged();
                } else
                {
                    genericTypeArgumentsBuilder_.remove(index);
                }
                return this;
            }

            public Builder getGenericTypeArgumentsBuilder(int index)
            {
                return (Builder)getGenericTypeArgumentsFieldBuilder().getBuilder(index);
            }

            public TypeDefinitionOrBuilder getGenericTypeArgumentsOrBuilder(int index)
            {
                if(genericTypeArgumentsBuilder_ == null)
                    return (TypeDefinitionOrBuilder)genericTypeArguments_.get(index);
                else
                    return (TypeDefinitionOrBuilder)genericTypeArgumentsBuilder_.getMessageOrBuilder(index);
            }

            public List getGenericTypeArgumentsOrBuilderList()
            {
                if(genericTypeArgumentsBuilder_ != null)
                    return genericTypeArgumentsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(genericTypeArguments_);
            }

            public Builder addGenericTypeArgumentsBuilder()
            {
                return (Builder)getGenericTypeArgumentsFieldBuilder().addBuilder(TypeDefinition.getDefaultInstance());
            }

            public Builder addGenericTypeArgumentsBuilder(int index)
            {
                return (Builder)getGenericTypeArgumentsFieldBuilder().addBuilder(index, TypeDefinition.getDefaultInstance());
            }

            public List getGenericTypeArgumentsBuilderList()
            {
                return getGenericTypeArgumentsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getGenericTypeArgumentsFieldBuilder()
            {
                if(genericTypeArgumentsBuilder_ == null)
                {
                    genericTypeArgumentsBuilder_ = new RepeatedFieldBuilderV3(genericTypeArguments_, (bitField0_ & 0x40) != 0, getParentForChildren(), isClean());
                    genericTypeArguments_ = null;
                }
                return genericTypeArgumentsBuilder_;
            }

            public int getArrayDimensions()
            {
                return arrayDimensions_;
            }

            public Builder setArrayDimensions(int value)
            {
                arrayDimensions_ = value;
                onChanged();
                return this;
            }

            public Builder clearArrayDimensions()
            {
                arrayDimensions_ = 0;
                onChanged();
                return this;
            }

            private void ensureEventsIsMutable()
            {
                if((bitField0_ & 0x80) == 0)
                {
                    events_ = new ArrayList(events_);
                    bitField0_ |= 0x80;
                }
            }

            public List getEventsList()
            {
                if(eventsBuilder_ == null)
                    return Collections.unmodifiableList(events_);
                else
                    return eventsBuilder_.getMessageList();
            }

            public int getEventsCount()
            {
                if(eventsBuilder_ == null)
                    return events_.size();
                else
                    return eventsBuilder_.getCount();
            }

            public EventDefinition getEvents(int index)
            {
                if(eventsBuilder_ == null)
                    return (EventDefinition)events_.get(index);
                else
                    return (EventDefinition)eventsBuilder_.getMessage(index);
            }

            public Builder setEvents(int index, EventDefinition value)
            {
                if(eventsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureEventsIsMutable();
                    events_.set(index, value);
                    onChanged();
                } else
                {
                    eventsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setEvents(int index, EventDefinition.Builder builderForValue)
            {
                if(eventsBuilder_ == null)
                {
                    ensureEventsIsMutable();
                    events_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    eventsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addEvents(EventDefinition value)
            {
                if(eventsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureEventsIsMutable();
                    events_.add(value);
                    onChanged();
                } else
                {
                    eventsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addEvents(int index, EventDefinition value)
            {
                if(eventsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureEventsIsMutable();
                    events_.add(index, value);
                    onChanged();
                } else
                {
                    eventsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addEvents(EventDefinition.Builder builderForValue)
            {
                if(eventsBuilder_ == null)
                {
                    ensureEventsIsMutable();
                    events_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    eventsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addEvents(int index, EventDefinition.Builder builderForValue)
            {
                if(eventsBuilder_ == null)
                {
                    ensureEventsIsMutable();
                    events_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    eventsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllEvents(Iterable values)
            {
                if(eventsBuilder_ == null)
                {
                    ensureEventsIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, events_);
                    onChanged();
                } else
                {
                    eventsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearEvents()
            {
                if(eventsBuilder_ == null)
                {
                    events_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffff7f;
                    onChanged();
                } else
                {
                    eventsBuilder_.clear();
                }
                return this;
            }

            public Builder removeEvents(int index)
            {
                if(eventsBuilder_ == null)
                {
                    ensureEventsIsMutable();
                    events_.remove(index);
                    onChanged();
                } else
                {
                    eventsBuilder_.remove(index);
                }
                return this;
            }

            public EventDefinition.Builder getEventsBuilder(int index)
            {
                return (EventDefinition.Builder)getEventsFieldBuilder().getBuilder(index);
            }

            public EventDefinitionOrBuilder getEventsOrBuilder(int index)
            {
                if(eventsBuilder_ == null)
                    return (EventDefinitionOrBuilder)events_.get(index);
                else
                    return (EventDefinitionOrBuilder)eventsBuilder_.getMessageOrBuilder(index);
            }

            public List getEventsOrBuilderList()
            {
                if(eventsBuilder_ != null)
                    return eventsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(events_);
            }

            public EventDefinition.Builder addEventsBuilder()
            {
                return (EventDefinition.Builder)getEventsFieldBuilder().addBuilder(EventDefinition.getDefaultInstance());
            }

            public EventDefinition.Builder addEventsBuilder(int index)
            {
                return (EventDefinition.Builder)getEventsFieldBuilder().addBuilder(index, EventDefinition.getDefaultInstance());
            }

            public List getEventsBuilderList()
            {
                return getEventsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getEventsFieldBuilder()
            {
                if(eventsBuilder_ == null)
                {
                    eventsBuilder_ = new RepeatedFieldBuilderV3(events_, (bitField0_ & 0x80) != 0, getParentForChildren(), isClean());
                    events_ = null;
                }
                return eventsBuilder_;
            }

            public int getPeToken()
            {
                return peToken_;
            }

            public Builder setPeToken(int value)
            {
                peToken_ = value;
                onChanged();
                return this;
            }

            public Builder clearPeToken()
            {
                peToken_ = 0;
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

            private int bitField0_;
            private int accessibility_;
            private Object fullname_;
            private Object namespace_;
            private boolean isAbstract_;
            private boolean isReadOnly_;
            private boolean isSealed_;
            private boolean isStatic_;
            private Object declaringOuterClass_;
            private List directBaseTypes_;
            private RepeatedFieldBuilderV3 directBaseTypesBuilder_;
            private int typeKind_;
            private List methods_;
            private RepeatedFieldBuilderV3 methodsBuilder_;
            private List fields_;
            private RepeatedFieldBuilderV3 fieldsBuilder_;
            private List properties_;
            private RepeatedFieldBuilderV3 propertiesBuilder_;
            private List nestedTypes_;
            private RepeatedFieldBuilderV3 nestedTypesBuilder_;
            private List attributes_;
            private RepeatedFieldBuilderV3 attributesBuilder_;
            private List genericTypeArguments_;
            private RepeatedFieldBuilderV3 genericTypeArgumentsBuilder_;
            private int arrayDimensions_;
            private List events_;
            private RepeatedFieldBuilderV3 eventsBuilder_;
            private int peToken_;

            private Builder()
            {
                accessibility_ = 0;
                fullname_ = "";
                namespace_ = "";
                declaringOuterClass_ = "";
                directBaseTypes_ = Collections.emptyList();
                typeKind_ = 0;
                methods_ = Collections.emptyList();
                fields_ = Collections.emptyList();
                properties_ = Collections.emptyList();
                nestedTypes_ = Collections.emptyList();
                attributes_ = Collections.emptyList();
                genericTypeArguments_ = Collections.emptyList();
                events_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                accessibility_ = 0;
                fullname_ = "";
                namespace_ = "";
                declaringOuterClass_ = "";
                directBaseTypes_ = Collections.emptyList();
                typeKind_ = 0;
                methods_ = Collections.emptyList();
                fields_ = Collections.emptyList();
                properties_ = Collections.emptyList();
                nestedTypes_ = Collections.emptyList();
                attributes_ = Collections.emptyList();
                genericTypeArguments_ = Collections.emptyList();
                events_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new TypeDefinition();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_TypeDefinition_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_TypeDefinition_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$TypeDefinition, soot/dotnet/proto/ProtoAssemblyAllTypes$TypeDefinition$Builder);
        }

        public int getAccessibilityValue()
        {
            return accessibility_;
        }

        public Accessibility getAccessibility()
        {
            Accessibility result = Accessibility.valueOf(accessibility_);
            return result != null ? result : Accessibility.UNRECOGNIZED;
        }

        public String getFullname()
        {
            Object ref = fullname_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                fullname_ = s;
                return s;
            }
        }

        public ByteString getFullnameBytes()
        {
            Object ref = fullname_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                fullname_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public String getNamespace()
        {
            Object ref = namespace_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                namespace_ = s;
                return s;
            }
        }

        public ByteString getNamespaceBytes()
        {
            Object ref = namespace_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                namespace_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean getIsAbstract()
        {
            return isAbstract_;
        }

        public boolean getIsReadOnly()
        {
            return isReadOnly_;
        }

        public boolean getIsSealed()
        {
            return isSealed_;
        }

        public boolean getIsStatic()
        {
            return isStatic_;
        }

        public String getDeclaringOuterClass()
        {
            Object ref = declaringOuterClass_;
            if(ref instanceof String)
            {
                return (String)ref;
            } else
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                declaringOuterClass_ = s;
                return s;
            }
        }

        public ByteString getDeclaringOuterClassBytes()
        {
            Object ref = declaringOuterClass_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                declaringOuterClass_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public List getDirectBaseTypesList()
        {
            return directBaseTypes_;
        }

        public List getDirectBaseTypesOrBuilderList()
        {
            return directBaseTypes_;
        }

        public int getDirectBaseTypesCount()
        {
            return directBaseTypes_.size();
        }

        public TypeDefinition getDirectBaseTypes(int index)
        {
            return (TypeDefinition)directBaseTypes_.get(index);
        }

        public TypeDefinitionOrBuilder getDirectBaseTypesOrBuilder(int index)
        {
            return (TypeDefinitionOrBuilder)directBaseTypes_.get(index);
        }

        public int getTypeKindValue()
        {
            return typeKind_;
        }

        public TypeKindDef getTypeKind()
        {
            TypeKindDef result = TypeKindDef.valueOf(typeKind_);
            return result != null ? result : TypeKindDef.UNRECOGNIZED;
        }

        public List getMethodsList()
        {
            return methods_;
        }

        public List getMethodsOrBuilderList()
        {
            return methods_;
        }

        public int getMethodsCount()
        {
            return methods_.size();
        }

        public MethodDefinition getMethods(int index)
        {
            return (MethodDefinition)methods_.get(index);
        }

        public MethodDefinitionOrBuilder getMethodsOrBuilder(int index)
        {
            return (MethodDefinitionOrBuilder)methods_.get(index);
        }

        public List getFieldsList()
        {
            return fields_;
        }

        public List getFieldsOrBuilderList()
        {
            return fields_;
        }

        public int getFieldsCount()
        {
            return fields_.size();
        }

        public FieldDefinition getFields(int index)
        {
            return (FieldDefinition)fields_.get(index);
        }

        public FieldDefinitionOrBuilder getFieldsOrBuilder(int index)
        {
            return (FieldDefinitionOrBuilder)fields_.get(index);
        }

        public List getPropertiesList()
        {
            return properties_;
        }

        public List getPropertiesOrBuilderList()
        {
            return properties_;
        }

        public int getPropertiesCount()
        {
            return properties_.size();
        }

        public PropertyDefinition getProperties(int index)
        {
            return (PropertyDefinition)properties_.get(index);
        }

        public PropertyDefinitionOrBuilder getPropertiesOrBuilder(int index)
        {
            return (PropertyDefinitionOrBuilder)properties_.get(index);
        }

        public List getNestedTypesList()
        {
            return nestedTypes_;
        }

        public List getNestedTypesOrBuilderList()
        {
            return nestedTypes_;
        }

        public int getNestedTypesCount()
        {
            return nestedTypes_.size();
        }

        public TypeDefinition getNestedTypes(int index)
        {
            return (TypeDefinition)nestedTypes_.get(index);
        }

        public TypeDefinitionOrBuilder getNestedTypesOrBuilder(int index)
        {
            return (TypeDefinitionOrBuilder)nestedTypes_.get(index);
        }

        public List getAttributesList()
        {
            return attributes_;
        }

        public List getAttributesOrBuilderList()
        {
            return attributes_;
        }

        public int getAttributesCount()
        {
            return attributes_.size();
        }

        public AttributeDefinition getAttributes(int index)
        {
            return (AttributeDefinition)attributes_.get(index);
        }

        public AttributeDefinitionOrBuilder getAttributesOrBuilder(int index)
        {
            return (AttributeDefinitionOrBuilder)attributes_.get(index);
        }

        public List getGenericTypeArgumentsList()
        {
            return genericTypeArguments_;
        }

        public List getGenericTypeArgumentsOrBuilderList()
        {
            return genericTypeArguments_;
        }

        public int getGenericTypeArgumentsCount()
        {
            return genericTypeArguments_.size();
        }

        public TypeDefinition getGenericTypeArguments(int index)
        {
            return (TypeDefinition)genericTypeArguments_.get(index);
        }

        public TypeDefinitionOrBuilder getGenericTypeArgumentsOrBuilder(int index)
        {
            return (TypeDefinitionOrBuilder)genericTypeArguments_.get(index);
        }

        public int getArrayDimensions()
        {
            return arrayDimensions_;
        }

        public List getEventsList()
        {
            return events_;
        }

        public List getEventsOrBuilderList()
        {
            return events_;
        }

        public int getEventsCount()
        {
            return events_.size();
        }

        public EventDefinition getEvents(int index)
        {
            return (EventDefinition)events_.get(index);
        }

        public EventDefinitionOrBuilder getEventsOrBuilder(int index)
        {
            return (EventDefinitionOrBuilder)events_.get(index);
        }

        public int getPeToken()
        {
            return peToken_;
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
            if(accessibility_ != Accessibility.NONE.getNumber())
                output.writeEnum(1, accessibility_);
            if(!getFullnameBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 2, fullname_);
            if(!getNamespaceBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 3, namespace_);
            if(isAbstract_)
                output.writeBool(4, isAbstract_);
            if(isReadOnly_)
                output.writeBool(5, isReadOnly_);
            if(isSealed_)
                output.writeBool(6, isSealed_);
            if(isStatic_)
                output.writeBool(7, isStatic_);
            if(!getDeclaringOuterClassBytes().isEmpty())
                GeneratedMessageV3.writeString(output, 8, declaringOuterClass_);
            for(int i = 0; i < directBaseTypes_.size(); i++)
                output.writeMessage(9, (MessageLite)directBaseTypes_.get(i));

            if(typeKind_ != TypeKindDef.NO_TYPE.getNumber())
                output.writeEnum(10, typeKind_);
            for(int i = 0; i < methods_.size(); i++)
                output.writeMessage(11, (MessageLite)methods_.get(i));

            for(int i = 0; i < fields_.size(); i++)
                output.writeMessage(12, (MessageLite)fields_.get(i));

            for(int i = 0; i < properties_.size(); i++)
                output.writeMessage(13, (MessageLite)properties_.get(i));

            for(int i = 0; i < nestedTypes_.size(); i++)
                output.writeMessage(14, (MessageLite)nestedTypes_.get(i));

            for(int i = 0; i < attributes_.size(); i++)
                output.writeMessage(15, (MessageLite)attributes_.get(i));

            for(int i = 0; i < genericTypeArguments_.size(); i++)
                output.writeMessage(16, (MessageLite)genericTypeArguments_.get(i));

            if(arrayDimensions_ != 0)
                output.writeInt32(17, arrayDimensions_);
            for(int i = 0; i < events_.size(); i++)
                output.writeMessage(18, (MessageLite)events_.get(i));

            if(peToken_ != 0)
                output.writeInt32(19, peToken_);
            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if(accessibility_ != Accessibility.NONE.getNumber())
                size += CodedOutputStream.computeEnumSize(1, accessibility_);
            if(!getFullnameBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(2, fullname_);
            if(!getNamespaceBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(3, namespace_);
            if(isAbstract_)
                size += CodedOutputStream.computeBoolSize(4, isAbstract_);
            if(isReadOnly_)
                size += CodedOutputStream.computeBoolSize(5, isReadOnly_);
            if(isSealed_)
                size += CodedOutputStream.computeBoolSize(6, isSealed_);
            if(isStatic_)
                size += CodedOutputStream.computeBoolSize(7, isStatic_);
            if(!getDeclaringOuterClassBytes().isEmpty())
                size += GeneratedMessageV3.computeStringSize(8, declaringOuterClass_);
            for(int i = 0; i < directBaseTypes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(9, (MessageLite)directBaseTypes_.get(i));

            if(typeKind_ != TypeKindDef.NO_TYPE.getNumber())
                size += CodedOutputStream.computeEnumSize(10, typeKind_);
            for(int i = 0; i < methods_.size(); i++)
                size += CodedOutputStream.computeMessageSize(11, (MessageLite)methods_.get(i));

            for(int i = 0; i < fields_.size(); i++)
                size += CodedOutputStream.computeMessageSize(12, (MessageLite)fields_.get(i));

            for(int i = 0; i < properties_.size(); i++)
                size += CodedOutputStream.computeMessageSize(13, (MessageLite)properties_.get(i));

            for(int i = 0; i < nestedTypes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(14, (MessageLite)nestedTypes_.get(i));

            for(int i = 0; i < attributes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(15, (MessageLite)attributes_.get(i));

            for(int i = 0; i < genericTypeArguments_.size(); i++)
                size += CodedOutputStream.computeMessageSize(16, (MessageLite)genericTypeArguments_.get(i));

            if(arrayDimensions_ != 0)
                size += CodedOutputStream.computeInt32Size(17, arrayDimensions_);
            for(int i = 0; i < events_.size(); i++)
                size += CodedOutputStream.computeMessageSize(18, (MessageLite)events_.get(i));

            if(peToken_ != 0)
                size += CodedOutputStream.computeInt32Size(19, peToken_);
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof TypeDefinition))
                return super.equals(obj);
            TypeDefinition other = (TypeDefinition)obj;
            if(accessibility_ != other.accessibility_ || !getFullname().equals(other.getFullname()) || !getNamespace().equals(other.getNamespace()) || getIsAbstract() != other.getIsAbstract())
                return false;
            if(getIsReadOnly() != other.getIsReadOnly() || getIsSealed() != other.getIsSealed() || getIsStatic() != other.getIsStatic() || !getDeclaringOuterClass().equals(other.getDeclaringOuterClass()))
                return false;
            if(!getDirectBaseTypesList().equals(other.getDirectBaseTypesList()) || typeKind_ != other.typeKind_ || !getMethodsList().equals(other.getMethodsList()) || !getFieldsList().equals(other.getFieldsList()))
                return false;
            if(!getPropertiesList().equals(other.getPropertiesList()) || !getNestedTypesList().equals(other.getNestedTypesList()) || !getAttributesList().equals(other.getAttributesList()) || !getGenericTypeArgumentsList().equals(other.getGenericTypeArgumentsList()))
                return false;
            if(getArrayDimensions() != other.getArrayDimensions())
                return false;
            if(!getEventsList().equals(other.getEventsList()))
                return false;
            if(getPeToken() != other.getPeToken())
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
            hash = 53 * hash + accessibility_;
            hash = 37 * hash + 2;
            hash = 53 * hash + getFullname().hashCode();
            hash = 37 * hash + 3;
            hash = 53 * hash + getNamespace().hashCode();
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getIsAbstract());
            hash = 37 * hash + 5;
            hash = 53 * hash + Internal.hashBoolean(getIsReadOnly());
            hash = 37 * hash + 6;
            hash = 53 * hash + Internal.hashBoolean(getIsSealed());
            hash = 37 * hash + 7;
            hash = 53 * hash + Internal.hashBoolean(getIsStatic());
            hash = 37 * hash + 8;
            hash = 53 * hash + getDeclaringOuterClass().hashCode();
            if(getDirectBaseTypesCount() > 0)
            {
                hash = 37 * hash + 9;
                hash = 53 * hash + getDirectBaseTypesList().hashCode();
            }
            hash = 37 * hash + 10;
            hash = 53 * hash + typeKind_;
            if(getMethodsCount() > 0)
            {
                hash = 37 * hash + 11;
                hash = 53 * hash + getMethodsList().hashCode();
            }
            if(getFieldsCount() > 0)
            {
                hash = 37 * hash + 12;
                hash = 53 * hash + getFieldsList().hashCode();
            }
            if(getPropertiesCount() > 0)
            {
                hash = 37 * hash + 13;
                hash = 53 * hash + getPropertiesList().hashCode();
            }
            if(getNestedTypesCount() > 0)
            {
                hash = 37 * hash + 14;
                hash = 53 * hash + getNestedTypesList().hashCode();
            }
            if(getAttributesCount() > 0)
            {
                hash = 37 * hash + 15;
                hash = 53 * hash + getAttributesList().hashCode();
            }
            if(getGenericTypeArgumentsCount() > 0)
            {
                hash = 37 * hash + 16;
                hash = 53 * hash + getGenericTypeArgumentsList().hashCode();
            }
            hash = 37 * hash + 17;
            hash = 53 * hash + getArrayDimensions();
            if(getEventsCount() > 0)
            {
                hash = 37 * hash + 18;
                hash = 53 * hash + getEventsList().hashCode();
            }
            hash = 37 * hash + 19;
            hash = 53 * hash + getPeToken();
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static TypeDefinition parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (TypeDefinition)PARSER.parseFrom(data);
        }

        public static TypeDefinition parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (TypeDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static TypeDefinition parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (TypeDefinition)PARSER.parseFrom(data);
        }

        public static TypeDefinition parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (TypeDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static TypeDefinition parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (TypeDefinition)PARSER.parseFrom(data);
        }

        public static TypeDefinition parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (TypeDefinition)PARSER.parseFrom(data, extensionRegistry);
        }

        public static TypeDefinition parseFrom(InputStream input)
            throws IOException
        {
            return (TypeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static TypeDefinition parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (TypeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static TypeDefinition parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (TypeDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static TypeDefinition parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (TypeDefinition)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static TypeDefinition parseFrom(CodedInputStream input)
            throws IOException
        {
            return (TypeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static TypeDefinition parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (TypeDefinition)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(TypeDefinition prototype)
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

        public static TypeDefinition getDefaultInstance()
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

        public TypeDefinition getDefaultInstanceForType()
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
        public static final int ACCESSIBILITY_FIELD_NUMBER = 1;
        private int accessibility_;
        public static final int FULLNAME_FIELD_NUMBER = 2;
        private volatile Object fullname_;
        public static final int NAMESPACE_FIELD_NUMBER = 3;
        private volatile Object namespace_;
        public static final int IS_ABSTRACT_FIELD_NUMBER = 4;
        private boolean isAbstract_;
        public static final int IS_READ_ONLY_FIELD_NUMBER = 5;
        private boolean isReadOnly_;
        public static final int IS_SEALED_FIELD_NUMBER = 6;
        private boolean isSealed_;
        public static final int IS_STATIC_FIELD_NUMBER = 7;
        private boolean isStatic_;
        public static final int DECLARING_OUTER_CLASS_FIELD_NUMBER = 8;
        private volatile Object declaringOuterClass_;
        public static final int DIRECT_BASE_TYPES_FIELD_NUMBER = 9;
        private List directBaseTypes_;
        public static final int TYPE_KIND_FIELD_NUMBER = 10;
        private int typeKind_;
        public static final int METHODS_FIELD_NUMBER = 11;
        private List methods_;
        public static final int FIELDS_FIELD_NUMBER = 12;
        private List fields_;
        public static final int PROPERTIES_FIELD_NUMBER = 13;
        private List properties_;
        public static final int NESTED_TYPES_FIELD_NUMBER = 14;
        private List nestedTypes_;
        public static final int ATTRIBUTES_FIELD_NUMBER = 15;
        private List attributes_;
        public static final int GENERIC_TYPE_ARGUMENTS_FIELD_NUMBER = 16;
        private List genericTypeArguments_;
        public static final int ARRAY_DIMENSIONS_FIELD_NUMBER = 17;
        private int arrayDimensions_;
        public static final int EVENTS_FIELD_NUMBER = 18;
        private List events_;
        public static final int PE_TOKEN_FIELD_NUMBER = 19;
        private int peToken_;
        private byte memoizedIsInitialized;
        private static final TypeDefinition DEFAULT_INSTANCE = new TypeDefinition();
        private static final Parser PARSER = new AbstractParser() {

            public TypeDefinition parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new TypeDefinition(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;
















































        private TypeDefinition(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private TypeDefinition()
        {
            memoizedIsInitialized = -1;
            accessibility_ = 0;
            fullname_ = "";
            namespace_ = "";
            declaringOuterClass_ = "";
            directBaseTypes_ = Collections.emptyList();
            typeKind_ = 0;
            methods_ = Collections.emptyList();
            fields_ = Collections.emptyList();
            properties_ = Collections.emptyList();
            nestedTypes_ = Collections.emptyList();
            attributes_ = Collections.emptyList();
            genericTypeArguments_ = Collections.emptyList();
            events_ = Collections.emptyList();
        }

        private TypeDefinition(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                        accessibility_ = rawValue;
                        break;
                    }

                    case 18: // '\022'
                    {
                        String s = input.readStringRequireUtf8();
                        fullname_ = s;
                        break;
                    }

                    case 26: // '\032'
                    {
                        String s = input.readStringRequireUtf8();
                        namespace_ = s;
                        break;
                    }

                    case 32: // ' '
                    {
                        isAbstract_ = input.readBool();
                        break;
                    }

                    case 40: // '('
                    {
                        isReadOnly_ = input.readBool();
                        break;
                    }

                    case 48: // '0'
                    {
                        isSealed_ = input.readBool();
                        break;
                    }

                    case 56: // '8'
                    {
                        isStatic_ = input.readBool();
                        break;
                    }

                    case 66: // 'B'
                    {
                        String s = input.readStringRequireUtf8();
                        declaringOuterClass_ = s;
                        break;
                    }

                    case 74: // 'J'
                    {
                        if((mutable_bitField0_ & 1) == 0)
                        {
                            directBaseTypes_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        directBaseTypes_.add(input.readMessage(parser(), extensionRegistry));
                        break;
                    }

                    case 80: // 'P'
                    {
                        int rawValue = input.readEnum();
                        typeKind_ = rawValue;
                        break;
                    }

                    case 90: // 'Z'
                    {
                        if((mutable_bitField0_ & 2) == 0)
                        {
                            methods_ = new ArrayList();
                            mutable_bitField0_ |= 2;
                        }
                        methods_.add(input.readMessage(MethodDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 98: // 'b'
                    {
                        if((mutable_bitField0_ & 4) == 0)
                        {
                            fields_ = new ArrayList();
                            mutable_bitField0_ |= 4;
                        }
                        fields_.add(input.readMessage(FieldDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 106: // 'j'
                    {
                        if((mutable_bitField0_ & 8) == 0)
                        {
                            properties_ = new ArrayList();
                            mutable_bitField0_ |= 8;
                        }
                        properties_.add(input.readMessage(PropertyDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 114: // 'r'
                    {
                        if((mutable_bitField0_ & 0x10) == 0)
                        {
                            nestedTypes_ = new ArrayList();
                            mutable_bitField0_ |= 0x10;
                        }
                        nestedTypes_.add(input.readMessage(parser(), extensionRegistry));
                        break;
                    }

                    case 122: // 'z'
                    {
                        if((mutable_bitField0_ & 0x20) == 0)
                        {
                            attributes_ = new ArrayList();
                            mutable_bitField0_ |= 0x20;
                        }
                        attributes_.add(input.readMessage(AttributeDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 130: 
                    {
                        if((mutable_bitField0_ & 0x40) == 0)
                        {
                            genericTypeArguments_ = new ArrayList();
                            mutable_bitField0_ |= 0x40;
                        }
                        genericTypeArguments_.add(input.readMessage(parser(), extensionRegistry));
                        break;
                    }

                    case 136: 
                    {
                        arrayDimensions_ = input.readInt32();
                        break;
                    }

                    case 146: 
                    {
                        if((mutable_bitField0_ & 0x80) == 0)
                        {
                            events_ = new ArrayList();
                            mutable_bitField0_ |= 0x80;
                        }
                        events_.add(input.readMessage(EventDefinition.parser(), extensionRegistry));
                        break;
                    }

                    case 152: 
                    {
                        peToken_ = input.readInt32();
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
                directBaseTypes_ = Collections.unmodifiableList(directBaseTypes_);
            if((mutable_bitField0_ & 2) != 0)
                methods_ = Collections.unmodifiableList(methods_);
            if((mutable_bitField0_ & 4) != 0)
                fields_ = Collections.unmodifiableList(fields_);
            if((mutable_bitField0_ & 8) != 0)
                properties_ = Collections.unmodifiableList(properties_);
            if((mutable_bitField0_ & 0x10) != 0)
                nestedTypes_ = Collections.unmodifiableList(nestedTypes_);
            if((mutable_bitField0_ & 0x20) != 0)
                attributes_ = Collections.unmodifiableList(attributes_);
            if((mutable_bitField0_ & 0x40) != 0)
                genericTypeArguments_ = Collections.unmodifiableList(genericTypeArguments_);
            if((mutable_bitField0_ & 0x80) != 0)
                events_ = Collections.unmodifiableList(events_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_1065;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                directBaseTypes_ = Collections.unmodifiableList(directBaseTypes_);
            if((mutable_bitField0_ & 2) != 0)
                methods_ = Collections.unmodifiableList(methods_);
            if((mutable_bitField0_ & 4) != 0)
                fields_ = Collections.unmodifiableList(fields_);
            if((mutable_bitField0_ & 8) != 0)
                properties_ = Collections.unmodifiableList(properties_);
            if((mutable_bitField0_ & 0x10) != 0)
                nestedTypes_ = Collections.unmodifiableList(nestedTypes_);
            if((mutable_bitField0_ & 0x20) != 0)
                attributes_ = Collections.unmodifiableList(attributes_);
            if((mutable_bitField0_ & 0x40) != 0)
                genericTypeArguments_ = Collections.unmodifiableList(genericTypeArguments_);
            if((mutable_bitField0_ & 0x80) != 0)
                events_ = Collections.unmodifiableList(events_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface TypeDefinitionOrBuilder
        extends MessageOrBuilder
    {

        public abstract int getAccessibilityValue();

        public abstract Accessibility getAccessibility();

        public abstract String getFullname();

        public abstract ByteString getFullnameBytes();

        public abstract String getNamespace();

        public abstract ByteString getNamespaceBytes();

        public abstract boolean getIsAbstract();

        public abstract boolean getIsReadOnly();

        public abstract boolean getIsSealed();

        public abstract boolean getIsStatic();

        public abstract String getDeclaringOuterClass();

        public abstract ByteString getDeclaringOuterClassBytes();

        public abstract List getDirectBaseTypesList();

        public abstract TypeDefinition getDirectBaseTypes(int i);

        public abstract int getDirectBaseTypesCount();

        public abstract List getDirectBaseTypesOrBuilderList();

        public abstract TypeDefinitionOrBuilder getDirectBaseTypesOrBuilder(int i);

        public abstract int getTypeKindValue();

        public abstract TypeKindDef getTypeKind();

        public abstract List getMethodsList();

        public abstract MethodDefinition getMethods(int i);

        public abstract int getMethodsCount();

        public abstract List getMethodsOrBuilderList();

        public abstract MethodDefinitionOrBuilder getMethodsOrBuilder(int i);

        public abstract List getFieldsList();

        public abstract FieldDefinition getFields(int i);

        public abstract int getFieldsCount();

        public abstract List getFieldsOrBuilderList();

        public abstract FieldDefinitionOrBuilder getFieldsOrBuilder(int i);

        public abstract List getPropertiesList();

        public abstract PropertyDefinition getProperties(int i);

        public abstract int getPropertiesCount();

        public abstract List getPropertiesOrBuilderList();

        public abstract PropertyDefinitionOrBuilder getPropertiesOrBuilder(int i);

        public abstract List getNestedTypesList();

        public abstract TypeDefinition getNestedTypes(int i);

        public abstract int getNestedTypesCount();

        public abstract List getNestedTypesOrBuilderList();

        public abstract TypeDefinitionOrBuilder getNestedTypesOrBuilder(int i);

        public abstract List getAttributesList();

        public abstract AttributeDefinition getAttributes(int i);

        public abstract int getAttributesCount();

        public abstract List getAttributesOrBuilderList();

        public abstract AttributeDefinitionOrBuilder getAttributesOrBuilder(int i);

        public abstract List getGenericTypeArgumentsList();

        public abstract TypeDefinition getGenericTypeArguments(int i);

        public abstract int getGenericTypeArgumentsCount();

        public abstract List getGenericTypeArgumentsOrBuilderList();

        public abstract TypeDefinitionOrBuilder getGenericTypeArgumentsOrBuilder(int i);

        public abstract int getArrayDimensions();

        public abstract List getEventsList();

        public abstract EventDefinition getEvents(int i);

        public abstract int getEventsCount();

        public abstract List getEventsOrBuilderList();

        public abstract EventDefinitionOrBuilder getEventsOrBuilder(int i);

        public abstract int getPeToken();
    }

    public static final class AssemblyAllTypes extends GeneratedMessageV3
        implements AssemblyAllTypesOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements AssemblyAllTypesOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return ProtoAssemblyAllTypes.internal_static_AssemblyAllTypes_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return ProtoAssemblyAllTypes.internal_static_AssemblyAllTypes_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$AssemblyAllTypes, soot/dotnet/proto/ProtoAssemblyAllTypes$AssemblyAllTypes$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(soot.dotnet.proto.ProtoAssemblyAllTypes$AssemblyAllTypes)
                    getListOfTypesFieldBuilder();
            }

            public Builder clear()
            {
                super.clear();
                if(listOfTypesBuilder_ == null)
                {
                    listOfTypes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                } else
                {
                    listOfTypesBuilder_.clear();
                }
                allReferencedModuleTypes_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -3;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return ProtoAssemblyAllTypes.internal_static_AssemblyAllTypes_descriptor;
            }

            public AssemblyAllTypes getDefaultInstanceForType()
            {
                return AssemblyAllTypes.getDefaultInstance();
            }

            public AssemblyAllTypes build()
            {
                AssemblyAllTypes result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public AssemblyAllTypes buildPartial()
            {
                AssemblyAllTypes result = new AssemblyAllTypes(this);
                int from_bitField0_ = bitField0_;
                if(listOfTypesBuilder_ == null)
                {
                    if((bitField0_ & 1) != 0)
                    {
                        listOfTypes_ = Collections.unmodifiableList(listOfTypes_);
                        bitField0_ = bitField0_ & -2;
                    }
                    result.listOfTypes_ = listOfTypes_;
                } else
                {
                    result.listOfTypes_ = listOfTypesBuilder_.build();
                }
                if((bitField0_ & 2) != 0)
                {
                    allReferencedModuleTypes_ = allReferencedModuleTypes_.getUnmodifiableView();
                    bitField0_ = bitField0_ & -3;
                }
                result.allReferencedModuleTypes_ = allReferencedModuleTypes_;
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
                if(other instanceof AssemblyAllTypes)
                {
                    return mergeFrom((AssemblyAllTypes)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(AssemblyAllTypes other)
            {
                if(other == AssemblyAllTypes.getDefaultInstance())
                    return this;
                if(listOfTypesBuilder_ == null)
                {
                    if(!other.listOfTypes_.isEmpty())
                    {
                        if(listOfTypes_.isEmpty())
                        {
                            listOfTypes_ = other.listOfTypes_;
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            ensureListOfTypesIsMutable();
                            listOfTypes_.addAll(other.listOfTypes_);
                        }
                        onChanged();
                    }
                } else
                if(!other.listOfTypes_.isEmpty())
                    if(listOfTypesBuilder_.isEmpty())
                    {
                        listOfTypesBuilder_.dispose();
                        listOfTypesBuilder_ = null;
                        listOfTypes_ = other.listOfTypes_;
                        bitField0_ = bitField0_ & -2;
                        listOfTypesBuilder_ = soot.dotnet.proto.ProtoAssemblyAllTypes$AssemblyAllTypes ? getListOfTypesFieldBuilder() : null;
                    } else
                    {
                        listOfTypesBuilder_.addAllMessages(other.listOfTypes_);
                    }
                if(!other.allReferencedModuleTypes_.isEmpty())
                {
                    if(allReferencedModuleTypes_.isEmpty())
                    {
                        allReferencedModuleTypes_ = other.allReferencedModuleTypes_;
                        bitField0_ = bitField0_ & -3;
                    } else
                    {
                        ensureAllReferencedModuleTypesIsMutable();
                        allReferencedModuleTypes_.addAll(other.allReferencedModuleTypes_);
                    }
                    onChanged();
                }
                mergeUnknownFields(((ProtoAssemblyAllTypes) (other)).access$100);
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
                AssemblyAllTypes parsedMessage = null;
                try
                {
                    parsedMessage = (AssemblyAllTypes)AssemblyAllTypes.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (AssemblyAllTypes)e.getUnfinishedMessage();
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

            private void ensureListOfTypesIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    listOfTypes_ = new ArrayList(listOfTypes_);
                    bitField0_ |= 1;
                }
            }

            public List getListOfTypesList()
            {
                if(listOfTypesBuilder_ == null)
                    return Collections.unmodifiableList(listOfTypes_);
                else
                    return listOfTypesBuilder_.getMessageList();
            }

            public int getListOfTypesCount()
            {
                if(listOfTypesBuilder_ == null)
                    return listOfTypes_.size();
                else
                    return listOfTypesBuilder_.getCount();
            }

            public TypeDefinition getListOfTypes(int index)
            {
                if(listOfTypesBuilder_ == null)
                    return (TypeDefinition)listOfTypes_.get(index);
                else
                    return (TypeDefinition)listOfTypesBuilder_.getMessage(index);
            }

            public Builder setListOfTypes(int index, TypeDefinition value)
            {
                if(listOfTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureListOfTypesIsMutable();
                    listOfTypes_.set(index, value);
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setListOfTypes(int index, TypeDefinition.Builder builderForValue)
            {
                if(listOfTypesBuilder_ == null)
                {
                    ensureListOfTypesIsMutable();
                    listOfTypes_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addListOfTypes(TypeDefinition value)
            {
                if(listOfTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureListOfTypesIsMutable();
                    listOfTypes_.add(value);
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addListOfTypes(int index, TypeDefinition value)
            {
                if(listOfTypesBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureListOfTypesIsMutable();
                    listOfTypes_.add(index, value);
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addListOfTypes(TypeDefinition.Builder builderForValue)
            {
                if(listOfTypesBuilder_ == null)
                {
                    ensureListOfTypesIsMutable();
                    listOfTypes_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addListOfTypes(int index, TypeDefinition.Builder builderForValue)
            {
                if(listOfTypesBuilder_ == null)
                {
                    ensureListOfTypesIsMutable();
                    listOfTypes_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllListOfTypes(Iterable values)
            {
                if(listOfTypesBuilder_ == null)
                {
                    ensureListOfTypesIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, listOfTypes_);
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearListOfTypes()
            {
                if(listOfTypesBuilder_ == null)
                {
                    listOfTypes_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -2;
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.clear();
                }
                return this;
            }

            public Builder removeListOfTypes(int index)
            {
                if(listOfTypesBuilder_ == null)
                {
                    ensureListOfTypesIsMutable();
                    listOfTypes_.remove(index);
                    onChanged();
                } else
                {
                    listOfTypesBuilder_.remove(index);
                }
                return this;
            }

            public TypeDefinition.Builder getListOfTypesBuilder(int index)
            {
                return (TypeDefinition.Builder)getListOfTypesFieldBuilder().getBuilder(index);
            }

            public TypeDefinitionOrBuilder getListOfTypesOrBuilder(int index)
            {
                if(listOfTypesBuilder_ == null)
                    return (TypeDefinitionOrBuilder)listOfTypes_.get(index);
                else
                    return (TypeDefinitionOrBuilder)listOfTypesBuilder_.getMessageOrBuilder(index);
            }

            public List getListOfTypesOrBuilderList()
            {
                if(listOfTypesBuilder_ != null)
                    return listOfTypesBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(listOfTypes_);
            }

            public TypeDefinition.Builder addListOfTypesBuilder()
            {
                return (TypeDefinition.Builder)getListOfTypesFieldBuilder().addBuilder(TypeDefinition.getDefaultInstance());
            }

            public TypeDefinition.Builder addListOfTypesBuilder(int index)
            {
                return (TypeDefinition.Builder)getListOfTypesFieldBuilder().addBuilder(index, TypeDefinition.getDefaultInstance());
            }

            public List getListOfTypesBuilderList()
            {
                return getListOfTypesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getListOfTypesFieldBuilder()
            {
                if(listOfTypesBuilder_ == null)
                {
                    listOfTypesBuilder_ = new RepeatedFieldBuilderV3(listOfTypes_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    listOfTypes_ = null;
                }
                return listOfTypesBuilder_;
            }

            private void ensureAllReferencedModuleTypesIsMutable()
            {
                if((bitField0_ & 2) == 0)
                {
                    allReferencedModuleTypes_ = new LazyStringArrayList(allReferencedModuleTypes_);
                    bitField0_ |= 2;
                }
            }

            public ProtocolStringList getAllReferencedModuleTypesList()
            {
                return allReferencedModuleTypes_.getUnmodifiableView();
            }

            public int getAllReferencedModuleTypesCount()
            {
                return allReferencedModuleTypes_.size();
            }

            public String getAllReferencedModuleTypes(int index)
            {
                return (String)allReferencedModuleTypes_.get(index);
            }

            public ByteString getAllReferencedModuleTypesBytes(int index)
            {
                return allReferencedModuleTypes_.getByteString(index);
            }

            public Builder setAllReferencedModuleTypes(int index, String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureAllReferencedModuleTypesIsMutable();
                    allReferencedModuleTypes_.set(index, value);
                    onChanged();
                    return this;
                }
            }

            public Builder addAllReferencedModuleTypes(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureAllReferencedModuleTypesIsMutable();
                    allReferencedModuleTypes_.add(value);
                    onChanged();
                    return this;
                }
            }

            public Builder addAllAllReferencedModuleTypes(Iterable values)
            {
                ensureAllReferencedModuleTypesIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, allReferencedModuleTypes_);
                onChanged();
                return this;
            }

            public Builder clearAllReferencedModuleTypes()
            {
                allReferencedModuleTypes_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -3;
                onChanged();
                return this;
            }

            public Builder addAllReferencedModuleTypesBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    AssemblyAllTypes.checkByteStringIsUtf8(value);
                    ensureAllReferencedModuleTypesIsMutable();
                    allReferencedModuleTypes_.add(value);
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

            public volatile List getAllReferencedModuleTypesList()
            {
                return getAllReferencedModuleTypesList();
            }

            private int bitField0_;
            private List listOfTypes_;
            private RepeatedFieldBuilderV3 listOfTypesBuilder_;
            private LazyStringList allReferencedModuleTypes_;

            private Builder()
            {
                listOfTypes_ = Collections.emptyList();
                allReferencedModuleTypes_ = LazyStringArrayList.EMPTY;
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                listOfTypes_ = Collections.emptyList();
                allReferencedModuleTypes_ = LazyStringArrayList.EMPTY;
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new AssemblyAllTypes();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return ProtoAssemblyAllTypes.internal_static_AssemblyAllTypes_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ProtoAssemblyAllTypes.internal_static_AssemblyAllTypes_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/dotnet/proto/ProtoAssemblyAllTypes$AssemblyAllTypes, soot/dotnet/proto/ProtoAssemblyAllTypes$AssemblyAllTypes$Builder);
        }

        public List getListOfTypesList()
        {
            return listOfTypes_;
        }

        public List getListOfTypesOrBuilderList()
        {
            return listOfTypes_;
        }

        public int getListOfTypesCount()
        {
            return listOfTypes_.size();
        }

        public TypeDefinition getListOfTypes(int index)
        {
            return (TypeDefinition)listOfTypes_.get(index);
        }

        public TypeDefinitionOrBuilder getListOfTypesOrBuilder(int index)
        {
            return (TypeDefinitionOrBuilder)listOfTypes_.get(index);
        }

        public ProtocolStringList getAllReferencedModuleTypesList()
        {
            return allReferencedModuleTypes_;
        }

        public int getAllReferencedModuleTypesCount()
        {
            return allReferencedModuleTypes_.size();
        }

        public String getAllReferencedModuleTypes(int index)
        {
            return (String)allReferencedModuleTypes_.get(index);
        }

        public ByteString getAllReferencedModuleTypesBytes(int index)
        {
            return allReferencedModuleTypes_.getByteString(index);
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
            for(int i = 0; i < listOfTypes_.size(); i++)
                output.writeMessage(1, (MessageLite)listOfTypes_.get(i));

            for(int i = 0; i < allReferencedModuleTypes_.size(); i++)
                GeneratedMessageV3.writeString(output, 2, allReferencedModuleTypes_.getRaw(i));

            unknownFields.writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            for(int i = 0; i < listOfTypes_.size(); i++)
                size += CodedOutputStream.computeMessageSize(1, (MessageLite)listOfTypes_.get(i));

            int dataSize = 0;
            for(int i = 0; i < allReferencedModuleTypes_.size(); i++)
                dataSize += computeStringSizeNoTag(allReferencedModuleTypes_.getRaw(i));

            size += dataSize;
            size += 1 * getAllReferencedModuleTypesList().size();
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof AssemblyAllTypes))
                return super.equals(obj);
            AssemblyAllTypes other = (AssemblyAllTypes)obj;
            return getListOfTypesList().equals(other.getListOfTypesList()) && getAllReferencedModuleTypesList().equals(other.getAllReferencedModuleTypesList()) && unknownFields.equals(other.unknownFields);
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(getListOfTypesCount() > 0)
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getListOfTypesList().hashCode();
            }
            if(getAllReferencedModuleTypesCount() > 0)
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getAllReferencedModuleTypesList().hashCode();
            }
            hash = 29 * hash + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static AssemblyAllTypes parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (AssemblyAllTypes)PARSER.parseFrom(data);
        }

        public static AssemblyAllTypes parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AssemblyAllTypes)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AssemblyAllTypes parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (AssemblyAllTypes)PARSER.parseFrom(data);
        }

        public static AssemblyAllTypes parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AssemblyAllTypes)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AssemblyAllTypes parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (AssemblyAllTypes)PARSER.parseFrom(data);
        }

        public static AssemblyAllTypes parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (AssemblyAllTypes)PARSER.parseFrom(data, extensionRegistry);
        }

        public static AssemblyAllTypes parseFrom(InputStream input)
            throws IOException
        {
            return (AssemblyAllTypes)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AssemblyAllTypes parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AssemblyAllTypes)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static AssemblyAllTypes parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (AssemblyAllTypes)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static AssemblyAllTypes parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AssemblyAllTypes)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static AssemblyAllTypes parseFrom(CodedInputStream input)
            throws IOException
        {
            return (AssemblyAllTypes)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static AssemblyAllTypes parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (AssemblyAllTypes)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AssemblyAllTypes prototype)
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

        public static AssemblyAllTypes getDefaultInstance()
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

        public AssemblyAllTypes getDefaultInstanceForType()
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

        public volatile List getAllReferencedModuleTypesList()
        {
            return getAllReferencedModuleTypesList();
        }

        private static final long serialVersionUID = 0L;
        public static final int LIST_OF_TYPES_FIELD_NUMBER = 1;
        private List listOfTypes_;
        public static final int ALL_REFERENCED_MODULE_TYPES_FIELD_NUMBER = 2;
        private LazyStringList allReferencedModuleTypes_;
        private byte memoizedIsInitialized;
        private static final AssemblyAllTypes DEFAULT_INSTANCE = new AssemblyAllTypes();
        private static final Parser PARSER = new AbstractParser() {

            public AssemblyAllTypes parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new AssemblyAllTypes(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;











        private AssemblyAllTypes(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private AssemblyAllTypes()
        {
            memoizedIsInitialized = -1;
            listOfTypes_ = Collections.emptyList();
            allReferencedModuleTypes_ = LazyStringArrayList.EMPTY;
        }

        private AssemblyAllTypes(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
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
                            listOfTypes_ = new ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        listOfTypes_.add(input.readMessage(TypeDefinition.parser(), extensionRegistry));
                        break;

                    case 18: // '\022'
                        String s = input.readStringRequireUtf8();
                        if((mutable_bitField0_ & 2) == 0)
                        {
                            allReferencedModuleTypes_ = new LazyStringArrayList();
                            mutable_bitField0_ |= 2;
                        }
                        allReferencedModuleTypes_.add(s);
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
                listOfTypes_ = Collections.unmodifiableList(listOfTypes_);
            if((mutable_bitField0_ & 2) != 0)
                allReferencedModuleTypes_ = allReferencedModuleTypes_.getUnmodifiableView();
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_312;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 1) != 0)
                listOfTypes_ = Collections.unmodifiableList(listOfTypes_);
            if((mutable_bitField0_ & 2) != 0)
                allReferencedModuleTypes_ = allReferencedModuleTypes_.getUnmodifiableView();
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface AssemblyAllTypesOrBuilder
        extends MessageOrBuilder
    {

        public abstract List getListOfTypesList();

        public abstract TypeDefinition getListOfTypes(int i);

        public abstract int getListOfTypesCount();

        public abstract List getListOfTypesOrBuilderList();

        public abstract TypeDefinitionOrBuilder getListOfTypesOrBuilder(int i);

        public abstract List getAllReferencedModuleTypesList();

        public abstract int getAllReferencedModuleTypesCount();

        public abstract String getAllReferencedModuleTypes(int i);

        public abstract ByteString getAllReferencedModuleTypesBytes(int i);
    }

    public static final class TypeKindDef extends Enum
        implements ProtocolMessageEnum
    {

        public static TypeKindDef[] values()
        {
            return (TypeKindDef[])$VALUES.clone();
        }

        public static TypeKindDef valueOf(String name)
        {
            return (TypeKindDef)Enum.valueOf(soot/dotnet/proto/ProtoAssemblyAllTypes$TypeKindDef, name);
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

        public static TypeKindDef valueOf(int value)
        {
            return forNumber(value);
        }

        public static TypeKindDef forNumber(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return NO_TYPE;

            case 1: // '\001'
                return OTHER;

            case 2: // '\002'
                return CLASS;

            case 3: // '\003'
                return INTERFACE;

            case 4: // '\004'
                return STRUCT;

            case 5: // '\005'
                return DELEGATE;

            case 6: // '\006'
                return ENUM;

            case 7: // '\007'
                return VOID;

            case 8: // '\b'
                return UNKNOWN;

            case 9: // '\t'
                return NULL;

            case 10: // '\n'
                return NONE_TYPE;

            case 11: // '\013'
                return DYNAMIC;

            case 12: // '\f'
                return UNBOUND_TYPE_ARG;

            case 13: // '\r'
                return TYPE_PARAMETER;

            case 14: // '\016'
                return ARRAY;

            case 15: // '\017'
                return POINTER;

            case 16: // '\020'
                return BY_REF;

            case 17: // '\021'
                return INTERSECTION;

            case 18: // '\022'
                return ARG_LIST;

            case 19: // '\023'
                return TUPLE;

            case 20: // '\024'
                return MOD_OPT;

            case 21: // '\025'
                return MOD_REQ;

            case 22: // '\026'
                return N_INT;

            case 23: // '\027'
                return N_UINT;

            case 24: // '\030'
                return FUNCTION_POINTER;

            case 25: // '\031'
                return BY_REF_AND_ARRAY;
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
            return (com.google.protobuf.Descriptors.EnumDescriptor)ProtoAssemblyAllTypes.getDescriptor().getEnumTypes().get(1);
        }

        public static TypeKindDef valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            if(desc.getIndex() == -1)
                return UNRECOGNIZED;
            else
                return VALUES[desc.getIndex()];
        }

        public static final TypeKindDef NO_TYPE;
        public static final TypeKindDef OTHER;
        public static final TypeKindDef CLASS;
        public static final TypeKindDef INTERFACE;
        public static final TypeKindDef STRUCT;
        public static final TypeKindDef DELEGATE;
        public static final TypeKindDef ENUM;
        public static final TypeKindDef VOID;
        public static final TypeKindDef UNKNOWN;
        public static final TypeKindDef NULL;
        public static final TypeKindDef NONE_TYPE;
        public static final TypeKindDef DYNAMIC;
        public static final TypeKindDef UNBOUND_TYPE_ARG;
        public static final TypeKindDef TYPE_PARAMETER;
        public static final TypeKindDef ARRAY;
        public static final TypeKindDef POINTER;
        public static final TypeKindDef BY_REF;
        public static final TypeKindDef INTERSECTION;
        public static final TypeKindDef ARG_LIST;
        public static final TypeKindDef TUPLE;
        public static final TypeKindDef MOD_OPT;
        public static final TypeKindDef MOD_REQ;
        public static final TypeKindDef N_INT;
        public static final TypeKindDef N_UINT;
        public static final TypeKindDef FUNCTION_POINTER;
        public static final TypeKindDef BY_REF_AND_ARRAY;
        public static final TypeKindDef UNRECOGNIZED;
        public static final int NO_TYPE_VALUE = 0;
        public static final int OTHER_VALUE = 1;
        public static final int CLASS_VALUE = 2;
        public static final int INTERFACE_VALUE = 3;
        public static final int STRUCT_VALUE = 4;
        public static final int DELEGATE_VALUE = 5;
        public static final int ENUM_VALUE = 6;
        public static final int VOID_VALUE = 7;
        public static final int UNKNOWN_VALUE = 8;
        public static final int NULL_VALUE = 9;
        public static final int NONE_TYPE_VALUE = 10;
        public static final int DYNAMIC_VALUE = 11;
        public static final int UNBOUND_TYPE_ARG_VALUE = 12;
        public static final int TYPE_PARAMETER_VALUE = 13;
        public static final int ARRAY_VALUE = 14;
        public static final int POINTER_VALUE = 15;
        public static final int BY_REF_VALUE = 16;
        public static final int INTERSECTION_VALUE = 17;
        public static final int ARG_LIST_VALUE = 18;
        public static final int TUPLE_VALUE = 19;
        public static final int MOD_OPT_VALUE = 20;
        public static final int MOD_REQ_VALUE = 21;
        public static final int N_INT_VALUE = 22;
        public static final int N_UINT_VALUE = 23;
        public static final int FUNCTION_POINTER_VALUE = 24;
        public static final int BY_REF_AND_ARRAY_VALUE = 25;
        private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

            public TypeKindDef findValueByNumber(int number)
            {
                return TypeKindDef.forNumber(number);
            }

            public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final TypeKindDef VALUES[] = values();
        private final int value;
        private static final TypeKindDef $VALUES[];

        static 
        {
            NO_TYPE = new TypeKindDef("NO_TYPE", 0, 0);
            OTHER = new TypeKindDef("OTHER", 1, 1);
            CLASS = new TypeKindDef("CLASS", 2, 2);
            INTERFACE = new TypeKindDef("INTERFACE", 3, 3);
            STRUCT = new TypeKindDef("STRUCT", 4, 4);
            DELEGATE = new TypeKindDef("DELEGATE", 5, 5);
            ENUM = new TypeKindDef("ENUM", 6, 6);
            VOID = new TypeKindDef("VOID", 7, 7);
            UNKNOWN = new TypeKindDef("UNKNOWN", 8, 8);
            NULL = new TypeKindDef("NULL", 9, 9);
            NONE_TYPE = new TypeKindDef("NONE_TYPE", 10, 10);
            DYNAMIC = new TypeKindDef("DYNAMIC", 11, 11);
            UNBOUND_TYPE_ARG = new TypeKindDef("UNBOUND_TYPE_ARG", 12, 12);
            TYPE_PARAMETER = new TypeKindDef("TYPE_PARAMETER", 13, 13);
            ARRAY = new TypeKindDef("ARRAY", 14, 14);
            POINTER = new TypeKindDef("POINTER", 15, 15);
            BY_REF = new TypeKindDef("BY_REF", 16, 16);
            INTERSECTION = new TypeKindDef("INTERSECTION", 17, 17);
            ARG_LIST = new TypeKindDef("ARG_LIST", 18, 18);
            TUPLE = new TypeKindDef("TUPLE", 19, 19);
            MOD_OPT = new TypeKindDef("MOD_OPT", 20, 20);
            MOD_REQ = new TypeKindDef("MOD_REQ", 21, 21);
            N_INT = new TypeKindDef("N_INT", 22, 22);
            N_UINT = new TypeKindDef("N_UINT", 23, 23);
            FUNCTION_POINTER = new TypeKindDef("FUNCTION_POINTER", 24, 24);
            BY_REF_AND_ARRAY = new TypeKindDef("BY_REF_AND_ARRAY", 25, 25);
            UNRECOGNIZED = new TypeKindDef("UNRECOGNIZED", 26, -1);
            $VALUES = (new TypeKindDef[] {
                NO_TYPE, OTHER, CLASS, INTERFACE, STRUCT, DELEGATE, ENUM, VOID, UNKNOWN, NULL, 
                NONE_TYPE, DYNAMIC, UNBOUND_TYPE_ARG, TYPE_PARAMETER, ARRAY, POINTER, BY_REF, INTERSECTION, ARG_LIST, TUPLE, 
                MOD_OPT, MOD_REQ, N_INT, N_UINT, FUNCTION_POINTER, BY_REF_AND_ARRAY, UNRECOGNIZED
            });
        }

        private TypeKindDef(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }

    public static final class Accessibility extends Enum
        implements ProtocolMessageEnum
    {

        public static Accessibility[] values()
        {
            return (Accessibility[])$VALUES.clone();
        }

        public static Accessibility valueOf(String name)
        {
            return (Accessibility)Enum.valueOf(soot/dotnet/proto/ProtoAssemblyAllTypes$Accessibility, name);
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

        public static Accessibility valueOf(int value)
        {
            return forNumber(value);
        }

        public static Accessibility forNumber(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return NONE;

            case 1: // '\001'
                return PRIVATE;

            case 2: // '\002'
                return PUBLIC;

            case 3: // '\003'
                return INTERNAL;

            case 4: // '\004'
                return PROTECTED;

            case 5: // '\005'
                return PROTECTED_AND_INTERNAL;

            case 6: // '\006'
                return PROTECTED_OR_INTERNAL;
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
            return (com.google.protobuf.Descriptors.EnumDescriptor)ProtoAssemblyAllTypes.getDescriptor().getEnumTypes().get(0);
        }

        public static Accessibility valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            if(desc.getIndex() == -1)
                return UNRECOGNIZED;
            else
                return VALUES[desc.getIndex()];
        }

        public static final Accessibility NONE;
        public static final Accessibility PRIVATE;
        public static final Accessibility PUBLIC;
        public static final Accessibility INTERNAL;
        public static final Accessibility PROTECTED;
        public static final Accessibility PROTECTED_AND_INTERNAL;
        public static final Accessibility PROTECTED_OR_INTERNAL;
        public static final Accessibility UNRECOGNIZED;
        public static final int NONE_VALUE = 0;
        public static final int PRIVATE_VALUE = 1;
        public static final int PUBLIC_VALUE = 2;
        public static final int INTERNAL_VALUE = 3;
        public static final int PROTECTED_VALUE = 4;
        public static final int PROTECTED_AND_INTERNAL_VALUE = 5;
        public static final int PROTECTED_OR_INTERNAL_VALUE = 6;
        private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

            public Accessibility findValueByNumber(int number)
            {
                return Accessibility.forNumber(number);
            }

            public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final Accessibility VALUES[] = values();
        private final int value;
        private static final Accessibility $VALUES[];

        static 
        {
            NONE = new Accessibility("NONE", 0, 0);
            PRIVATE = new Accessibility("PRIVATE", 1, 1);
            PUBLIC = new Accessibility("PUBLIC", 2, 2);
            INTERNAL = new Accessibility("INTERNAL", 3, 3);
            PROTECTED = new Accessibility("PROTECTED", 4, 4);
            PROTECTED_AND_INTERNAL = new Accessibility("PROTECTED_AND_INTERNAL", 5, 5);
            PROTECTED_OR_INTERNAL = new Accessibility("PROTECTED_OR_INTERNAL", 6, 6);
            UNRECOGNIZED = new Accessibility("UNRECOGNIZED", 7, -1);
            $VALUES = (new Accessibility[] {
                NONE, PRIVATE, PUBLIC, INTERNAL, PROTECTED, PROTECTED_AND_INTERNAL, PROTECTED_OR_INTERNAL, UNRECOGNIZED
            });
        }

        private Accessibility(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }


    private ProtoAssemblyAllTypes()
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

    private static final com.google.protobuf.Descriptors.Descriptor internal_static_AssemblyAllTypes_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_AssemblyAllTypes_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_TypeDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_TypeDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_MethodDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_MethodDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_ParameterDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_ParameterDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_FieldDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_FieldDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_PropertyDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_PropertyDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_AttributeDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_AttributeDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_AttributeArgumentDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_AttributeArgumentDefinition_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_EventDefinition_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_EventDefinition_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n\026AssemblyAllTypes.proto\"_\n\020AssemblyAllTypes\022&\n\rlist_of_types\030\001 \003(\0132\017.TypeDefinition\022#\n\033all_referenced_module_types\030\002 \003(\t\"\330\004\n\016TypeDefinition\022%\n\raccessibility\030\001 \001(\0162\016.Accessibility\022\020\n\bfullname\030\002 \001(\t\022\021\n\tnamespace\030\003 \001(\t\022\023\n\013is_abstract\030\004 \001(\b\022\024\n\fis_read_only\030\005 \001(\b\022\021\n\tis_sealed\030\006 \001(\b\022\021\n\tis_static\030\007 \001(\b\022\035\n\025declaring_outer_class\030\b \001(\t\022*\n\021direct_base_types\030\t \003(\0132\017.TypeDefinition\022\037\n\ttype_kind\030\n \001(\0162\f.TypeKindDef\022\"\n\007methods\030\013 \003(\0132\021.MethodDefinition\022 \n\006fields\030\f \003(\0132\020.FieldDefinition\022'\n\nproperties\030\r \003(\0132\023.PropertyDefinition\022%\n\fnested_types\030\016 \003(\0132\017.TypeDefinition\022(\n\nattributes\030\017 \003(\0132\024.AttributeDefinition\022/\n\026generic_type_arguments\030\020 \003(\0132\017.TypeDefinition\022\030\n\020array_dimensions\030\021 \001(\005\022 \n\006events\030\022 \003(\0132\020.EventDefinition\022\020\n\bpe_token\030\023 \001(\005\"\234\004\n\020MethodDefinition\022%\n\raccessibility\030\001 \001(\0162\016.Accessibility\022\f\n\004name\030\002 \001(\t\022\020\n\bhas_body\030\003 \001(\b\022'\n\tparameter\030\004 \003(\0132\024.ParameterDefinition\022\023\n\013is_abstract\030\005 \001(\b\022\023\n\013is_accessor\030\006 \001(\b\022\026\n\016is_constructor\030\007 \001(\b\022\025\n\ris_destructor\030\b \001(\b\022,\n$is_explicit_interface_implementation\030\t \001(\b\022\021\n\tis_static\030\n \001(\b\022\022\n\nis_virtual\030\013 \001(\b\022\023\n\013is_operator\030\020 \001(\b\022\021\n\tis_extern\030\021 \001(\b\022\021\n\tis_unsafe\030\022 \001(\b\022\021\n\tis_sealed\030\023 \001(\b\022$\n\013return_type\030\f \001(\0132\017.TypeDefinition\022(\n\nattributes\030\r \003(\0132\024.AttributeDefinition\022\021\n\tfull_name\030\016 \001(\t\022'\n\016declaring_type\030\017 \001(\0132\017.TypeDefinition\022\020\n\bpe_token\030\024 \001(\005\"\220\001\n\023ParameterDefinition\022\035\n\004type\030\001 \001(\0132\017.TypeDefinition\022\026\n\016parameter_name\030\002 \001(\t\022\016\n\006is_ref\030\003 \001(\b\022\016\n\006is_out\030\004 \001(\b\022\r\n\005is_in\030\005 \001(\b\022\023\n\013is_optional\030\006 \001(\b\"\270\003\n\017FieldDefinition\022%\n\raccessibility\030\001 \001(\0162\016.Accessibility\022\023\n\013is_abstract\030\002 \001(\b\022\021\n\tis_sealed\030\003 \001(\b\022,\n$is_explicit_interface_implementation\030\004 \001(\b\022\023\n\013is_override\030\005 \001(\b\022\022\n\nis_virtual\030\006 \001(\b\022\020\n\bis_const\030\007 \001(\b\022\024\n\fis_read_only\030\b \001(\b\022\021\n\tis_static\030\t \001(\b\022\035\n\004type\030\n \001(\0132\017.TypeDefinition\022\037\n\ttype_kind\030\016 \001(\0162\f.TypeKindDef\022\f\n\004name\030\013 \001(\t\022\021\n\tfull_name\030\f \001(\t\022'\n\016declaring_type\030\r \001(\0132\017.TypeDefinition\022(\n\nattributes\030\017 \003(\0132\024.AttributeDefinition\022\020\n\bpe_token\030\020 \001(\005\"\322\003\n\022PropertyDefinition\022%\n\raccessibility\030\001 \001(\0162\016.Accessibility\022\017\n\007can_get\030\002 \001(\b\022\017\n\007can_set\030\003 \001(\b\022\023\n\013is_abstract\030\004 \001(\b\022\021\n\tis_sealed\030\005 \001(\b\022,\n$is_explicit_interface_implementation\030\006 \001(\b\022\023\n\013is_override\030\007 \001(\b\022\022\n\nis_virtual\030\b \001(\b\022\021\n\tis_static\030\t \001(\b\022\021\n\tis_extern\030\017 \001(\b\022!\n\006getter\030\n \001(\0132\021.MethodDefinition\022!\n\006setter\030\013 \001(\0132\021.MethodDefinition\022\035\n\004type\030\f \001(\0132\017.TypeDefinition\022\037\n\ttype_kind\030\016 \001(\0162\f.TypeKindDef\022\f\n\004name\030\r \001(\t\022(\n\nattributes\030\020 \003(\0132\024.AttributeDefinition\022\020\n\bpe_token\030\021 \001(\005\"\301\001\n\023AttributeDefinition\022'\n\016attribute_type\030\001 \001(\0132\017.TypeDefinition\022\023\n\013constructor\030\002 \001(\t\0225\n\017fixed_arguments\030\003 \003(\0132\034.AttributeArgumentDefinition\0225\n\017named_arguments\030\004 \003(\0132\034.AttributeArgumentDefinition\"\265\001\n\033AttributeArgumentDefinition\022\035\n\004type\030\001 \001(\0132\017.TypeDefinition\022\f\n\004name\030\002 \001(\t\022\024\n\fvalue_string\030\003 \003(\t\022\023\n\013value_int32\030\004 \003(\005\022\023\n\013value_int64\030\005 \003(\003\022\024\n\fvalue_double\030\006 \003(\001\022\023\n\013value_float\030\007 \003(\002\"\272\002\n\017EventDefinition\022%\n\raccessibility\030\001 \001(\0162\016.Accessibility\022.\n\023add_accessor_method\030\002 \001(\0132\021.MethodDefinition\022\017\n\007can_add\030\003 \001(\b\022\022\n\ncan_invoke\030\004 \001(\b\022\022\n\ncan_remove\030\005 \001(\b\022\021\n\tfull_name\030\006 \001(\t\0221\n\026invoke_accessor_method\030\007 \001(\0132\021.MethodDefinition\022\f\n\004name\030\b \001(\t\0221\n\026remove_accessor_method\030\t \001(\0132\021.MethodDefinition\022\020\n\bpe_token\030\n \001(\005*\206\001\n\rAccessibility\022\b\n\004NONE\020\000\022\013\n\007PRIVATE\020\001\022\n\n\006PUBLIC\020\002\022\f\n\bINTERNAL\020\003\022\r\n\tPROTECTED\020\004\022\032\n\026PROTECTED_AND_INTERNAL\020\005\022\031\n\025PROTECTED_OR_INTERNAL\020\006*\366\002\n\013TypeKindDef\022\013\n\007NO_TYPE\020\000\022\t\n\005OTHER\020\001\022\t\n\005CLASS\020\002\022\r\n\tINTERFACE\020\003\022\n\n\006STRUCT\020\004\022\f\n\bDELEGATE\020\005\022\b\n\004ENUM\020\006\022\b\n\004VOID\020\007\022\013\n\007UNKNOWN\020\b\022\b\n\004NULL\020\t\022\r\n\tNONE_TYPE\020\n\022\013\n\007DYNAMIC\020\013\022\024\n\020UNBOUND_TYPE_ARG\020\f\022\022\n\016TYPE_PARAMETER\020\r\022\t\n\005ARRAY\020\016\022\013\n\007POINTER\020\017\022\n\n\006BY_REF\020\020\022\020\n\fINTERSECTION\020\021\022\f\n\bARG_LIST\020\022\022\t\n\005TUPLE\020\023\022\013\n\007MOD_OPT\020\024\022\013\n\007MOD_REQ\020\025\022\t\n\005N_INT\020\026\022\n\n\006N_UINT\020\027\022\024\n\020FUNCTION_POINTER\020\030\022\024\n\020BY_REF_AND_ARRAY\020\031BS\n\021soot.dotnet.protoB\025ProtoAssemblyAllTypes\252\002&Soot.Dotnet.Decompiler.Models.Protobufb\006proto3"
        };
        descriptor = com.google.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.protobuf.Descriptors.FileDescriptor[0]);
        internal_static_AssemblyAllTypes_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_AssemblyAllTypes_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_AssemblyAllTypes_descriptor, new String[] {
            "ListOfTypes", "AllReferencedModuleTypes"
        });
        internal_static_TypeDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(1);
        internal_static_TypeDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_TypeDefinition_descriptor, new String[] {
            "Accessibility", "Fullname", "Namespace", "IsAbstract", "IsReadOnly", "IsSealed", "IsStatic", "DeclaringOuterClass", "DirectBaseTypes", "TypeKind", 
            "Methods", "Fields", "Properties", "NestedTypes", "Attributes", "GenericTypeArguments", "ArrayDimensions", "Events", "PeToken"
        });
        internal_static_MethodDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(2);
        internal_static_MethodDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_MethodDefinition_descriptor, new String[] {
            "Accessibility", "Name", "HasBody", "Parameter", "IsAbstract", "IsAccessor", "IsConstructor", "IsDestructor", "IsExplicitInterfaceImplementation", "IsStatic", 
            "IsVirtual", "IsOperator", "IsExtern", "IsUnsafe", "IsSealed", "ReturnType", "Attributes", "FullName", "DeclaringType", "PeToken"
        });
        internal_static_ParameterDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(3);
        internal_static_ParameterDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_ParameterDefinition_descriptor, new String[] {
            "Type", "ParameterName", "IsRef", "IsOut", "IsIn", "IsOptional"
        });
        internal_static_FieldDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(4);
        internal_static_FieldDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_FieldDefinition_descriptor, new String[] {
            "Accessibility", "IsAbstract", "IsSealed", "IsExplicitInterfaceImplementation", "IsOverride", "IsVirtual", "IsConst", "IsReadOnly", "IsStatic", "Type", 
            "TypeKind", "Name", "FullName", "DeclaringType", "Attributes", "PeToken"
        });
        internal_static_PropertyDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(5);
        internal_static_PropertyDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_PropertyDefinition_descriptor, new String[] {
            "Accessibility", "CanGet", "CanSet", "IsAbstract", "IsSealed", "IsExplicitInterfaceImplementation", "IsOverride", "IsVirtual", "IsStatic", "IsExtern", 
            "Getter", "Setter", "Type", "TypeKind", "Name", "Attributes", "PeToken"
        });
        internal_static_AttributeDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(6);
        internal_static_AttributeDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_AttributeDefinition_descriptor, new String[] {
            "AttributeType", "Constructor", "FixedArguments", "NamedArguments"
        });
        internal_static_AttributeArgumentDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(7);
        internal_static_AttributeArgumentDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_AttributeArgumentDefinition_descriptor, new String[] {
            "Type", "Name", "ValueString", "ValueInt32", "ValueInt64", "ValueDouble", "ValueFloat"
        });
        internal_static_EventDefinition_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(8);
        internal_static_EventDefinition_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_EventDefinition_descriptor, new String[] {
            "Accessibility", "AddAccessorMethod", "CanAdd", "CanInvoke", "CanRemove", "FullName", "InvokeAccessorMethod", "Name", "RemoveAccessorMethod", "PeToken"
        });
    }


















}
