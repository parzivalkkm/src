// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageReflection.java

package com.google.protobuf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            Message, MessageOrBuilder, ExtensionRegistry, LazyField, 
//            UnknownFieldSet, CodedInputStream, ExtensionRegistryLite, ByteString, 
//            Descriptors, CodedOutputStream, FieldSet, WireFormat, 
//            DescriptorProtos, MessageLite, GeneratedMessage

class MessageReflection
{
    static class ExtensionBuilderAdapter
        implements MergeTarget
    {

        public Descriptors.Descriptor getDescriptorForType()
        {
            throw new UnsupportedOperationException("getDescriptorForType() called on FieldSet object");
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            return extensions.getField(field);
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            return extensions.hasField(field);
        }

        public MergeTarget setField(Descriptors.FieldDescriptor field, Object value)
        {
            extensions.setField(field, value);
            return this;
        }

        public MergeTarget clearField(Descriptors.FieldDescriptor field)
        {
            extensions.clearField(field);
            return this;
        }

        public MergeTarget setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            extensions.setRepeatedField(field, index, value);
            return this;
        }

        public MergeTarget addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            extensions.addRepeatedField(field, value);
            return this;
        }

        public boolean hasOneof(Descriptors.OneofDescriptor oneof)
        {
            return false;
        }

        public MergeTarget clearOneof(Descriptors.OneofDescriptor oneof)
        {
            return this;
        }

        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
        {
            return null;
        }

        public MergeTarget.ContainerType getContainerType()
        {
            return MergeTarget.ContainerType.EXTENSION_SET;
        }

        public ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry registry, String name)
        {
            return registry.findImmutableExtensionByName(name);
        }

        public ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry registry, Descriptors.Descriptor containingType, int fieldNumber)
        {
            return registry.findImmutableExtensionByNumber(containingType, fieldNumber);
        }

        public Object parseGroup(CodedInputStream input, ExtensionRegistryLite registry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            input.readGroup(field.getNumber(), subBuilder, registry);
            return subBuilder.buildPartial();
        }

        public Object parseMessage(CodedInputStream input, ExtensionRegistryLite registry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            input.readMessage(subBuilder, registry);
            return subBuilder.buildPartial();
        }

        public void mergeGroup(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            if(!field.isRepeated())
            {
                if(hasField(field))
                {
                    Object fieldOrBuilder = extensions.getFieldAllowBuilders(field);
                    MessageLite.Builder subBuilder;
                    if(fieldOrBuilder instanceof MessageLite.Builder)
                    {
                        subBuilder = (MessageLite.Builder)fieldOrBuilder;
                    } else
                    {
                        subBuilder = ((MessageLite)fieldOrBuilder).toBuilder();
                        extensions.setField(field, subBuilder);
                    }
                    input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                    return;
                }
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                MergeTarget mergetarget = setField(field, subBuilder);
            } else
            {
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                MergeTarget mergetarget1 = addRepeatedField(field, subBuilder.buildPartial());
            }
        }

        public void mergeMessage(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            if(!field.isRepeated())
            {
                if(hasField(field))
                {
                    Object fieldOrBuilder = extensions.getFieldAllowBuilders(field);
                    MessageLite.Builder subBuilder;
                    if(fieldOrBuilder instanceof MessageLite.Builder)
                    {
                        subBuilder = (MessageLite.Builder)fieldOrBuilder;
                    } else
                    {
                        subBuilder = ((MessageLite)fieldOrBuilder).toBuilder();
                        extensions.setField(field, subBuilder);
                    }
                    input.readMessage(subBuilder, extensionRegistry);
                    return;
                }
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readMessage(subBuilder, extensionRegistry);
                MergeTarget mergetarget = setField(field, subBuilder);
            } else
            {
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readMessage(subBuilder, extensionRegistry);
                MergeTarget mergetarget1 = addRepeatedField(field, subBuilder.buildPartial());
            }
        }

        public Object parseMessageFromBytes(ByteString bytes, ExtensionRegistryLite registry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            subBuilder.mergeFrom(bytes, registry);
            return subBuilder.buildPartial();
        }

        public MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor descriptor, Message defaultInstance)
        {
            throw new UnsupportedOperationException("newMergeTargetForField() called on FieldSet object");
        }

        public MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor descriptor, Message defaultInstance)
        {
            throw new UnsupportedOperationException("newEmptyTargetForField() called on FieldSet object");
        }

        public WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor descriptor)
        {
            if(descriptor.needsUtf8Check())
                return WireFormat.Utf8Validation.STRICT;
            else
                return WireFormat.Utf8Validation.LOOSE;
        }

        public Object finish()
        {
            throw new UnsupportedOperationException("finish() called on FieldSet object");
        }

        private final FieldSet.Builder extensions;

        ExtensionBuilderAdapter(FieldSet.Builder extensions)
        {
            this.extensions = extensions;
        }
    }

    static class ExtensionAdapter
        implements MergeTarget
    {

        public Descriptors.Descriptor getDescriptorForType()
        {
            throw new UnsupportedOperationException("getDescriptorForType() called on FieldSet object");
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            return extensions.getField(field);
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            return extensions.hasField(field);
        }

        public MergeTarget setField(Descriptors.FieldDescriptor field, Object value)
        {
            extensions.setField(field, value);
            return this;
        }

        public MergeTarget clearField(Descriptors.FieldDescriptor field)
        {
            extensions.clearField(field);
            return this;
        }

        public MergeTarget setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            extensions.setRepeatedField(field, index, value);
            return this;
        }

        public MergeTarget addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            extensions.addRepeatedField(field, value);
            return this;
        }

        public boolean hasOneof(Descriptors.OneofDescriptor oneof)
        {
            return false;
        }

        public MergeTarget clearOneof(Descriptors.OneofDescriptor oneof)
        {
            return this;
        }

        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
        {
            return null;
        }

        public MergeTarget.ContainerType getContainerType()
        {
            return MergeTarget.ContainerType.EXTENSION_SET;
        }

        public ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry registry, String name)
        {
            return registry.findImmutableExtensionByName(name);
        }

        public ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry registry, Descriptors.Descriptor containingType, int fieldNumber)
        {
            return registry.findImmutableExtensionByNumber(containingType, fieldNumber);
        }

        public Object parseGroup(CodedInputStream input, ExtensionRegistryLite registry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            input.readGroup(field.getNumber(), subBuilder, registry);
            return subBuilder.buildPartial();
        }

        public Object parseMessage(CodedInputStream input, ExtensionRegistryLite registry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            input.readMessage(subBuilder, registry);
            return subBuilder.buildPartial();
        }

        public void mergeGroup(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            if(!field.isRepeated())
            {
                if(hasField(field))
                {
                    MessageLite.Builder current = ((MessageLite)getField(field)).toBuilder();
                    input.readGroup(field.getNumber(), current, extensionRegistry);
                    Object unused = setField(field, current.buildPartial());
                    return;
                }
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                MergeTarget mergetarget = setField(field, subBuilder.buildPartial());
            } else
            {
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                MergeTarget mergetarget1 = addRepeatedField(field, subBuilder.buildPartial());
            }
        }

        public void mergeMessage(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            if(!field.isRepeated())
            {
                if(hasField(field))
                {
                    MessageLite.Builder current = ((MessageLite)getField(field)).toBuilder();
                    input.readMessage(current, extensionRegistry);
                    Object unused = setField(field, current.buildPartial());
                    return;
                }
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readMessage(subBuilder, extensionRegistry);
                MergeTarget mergetarget = setField(field, subBuilder.buildPartial());
            } else
            {
                Message.Builder subBuilder = defaultInstance.newBuilderForType();
                input.readMessage(subBuilder, extensionRegistry);
                MergeTarget mergetarget1 = addRepeatedField(field, subBuilder.buildPartial());
            }
        }

        public Object parseMessageFromBytes(ByteString bytes, ExtensionRegistryLite registry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            subBuilder.mergeFrom(bytes, registry);
            return subBuilder.buildPartial();
        }

        public MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor descriptor, Message defaultInstance)
        {
            throw new UnsupportedOperationException("newMergeTargetForField() called on FieldSet object");
        }

        public MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor descriptor, Message defaultInstance)
        {
            throw new UnsupportedOperationException("newEmptyTargetForField() called on FieldSet object");
        }

        public WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor descriptor)
        {
            if(descriptor.needsUtf8Check())
                return WireFormat.Utf8Validation.STRICT;
            else
                return WireFormat.Utf8Validation.LOOSE;
        }

        public Object finish()
        {
            throw new UnsupportedOperationException("finish() called on FieldSet object");
        }

        private final FieldSet extensions;

        ExtensionAdapter(FieldSet extensions)
        {
            this.extensions = extensions;
        }
    }

    static class BuilderAdapter
        implements MergeTarget
    {

        public Descriptors.Descriptor getDescriptorForType()
        {
            return builder.getDescriptorForType();
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            return builder.getField(field);
        }

        private Message.Builder getFieldBuilder(Descriptors.FieldDescriptor field)
        {
            if(hasNestedBuilders)
                try
                {
                    return builder.getFieldBuilder(field);
                }
                catch(UnsupportedOperationException e)
                {
                    hasNestedBuilders = false;
                }
            return null;
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            return builder.hasField(field);
        }

        public MergeTarget setField(Descriptors.FieldDescriptor field, Object value)
        {
            if(!field.isRepeated() && (value instanceof MessageLite.Builder))
            {
                if(value != getFieldBuilder(field))
                    builder.setField(field, ((MessageLite.Builder)value).buildPartial());
                return this;
            } else
            {
                builder.setField(field, value);
                return this;
            }
        }

        public MergeTarget clearField(Descriptors.FieldDescriptor field)
        {
            builder.clearField(field);
            return this;
        }

        public MergeTarget setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            if(value instanceof MessageLite.Builder)
                value = ((MessageLite.Builder)value).buildPartial();
            builder.setRepeatedField(field, index, value);
            return this;
        }

        public MergeTarget addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            if(value instanceof MessageLite.Builder)
                value = ((MessageLite.Builder)value).buildPartial();
            builder.addRepeatedField(field, value);
            return this;
        }

        public boolean hasOneof(Descriptors.OneofDescriptor oneof)
        {
            return builder.hasOneof(oneof);
        }

        public MergeTarget clearOneof(Descriptors.OneofDescriptor oneof)
        {
            builder.clearOneof(oneof);
            return this;
        }

        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
        {
            return builder.getOneofFieldDescriptor(oneof);
        }

        public MergeTarget.ContainerType getContainerType()
        {
            return MergeTarget.ContainerType.MESSAGE;
        }

        public ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry registry, String name)
        {
            return registry.findImmutableExtensionByName(name);
        }

        public ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry registry, Descriptors.Descriptor containingType, int fieldNumber)
        {
            return registry.findImmutableExtensionByNumber(containingType, fieldNumber);
        }

        public Object parseGroup(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder;
            if(defaultInstance != null)
                subBuilder = defaultInstance.newBuilderForType();
            else
                subBuilder = builder.newBuilderForField(field);
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
            return subBuilder.buildPartial();
        }

        public Object parseMessage(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder;
            if(defaultInstance != null)
                subBuilder = defaultInstance.newBuilderForType();
            else
                subBuilder = builder.newBuilderForField(field);
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            input.readMessage(subBuilder, extensionRegistry);
            return subBuilder.buildPartial();
        }

        public Object parseMessageFromBytes(ByteString bytes, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            Message.Builder subBuilder;
            if(defaultInstance != null)
                subBuilder = defaultInstance.newBuilderForType();
            else
                subBuilder = builder.newBuilderForField(field);
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            subBuilder.mergeFrom(bytes, extensionRegistry);
            return subBuilder.buildPartial();
        }

        public void mergeGroup(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            if(!field.isRepeated())
            {
                Message.Builder subBuilder;
                if(hasField(field))
                {
                    subBuilder = getFieldBuilder(field);
                    if(subBuilder != null)
                    {
                        input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                        return;
                    }
                    subBuilder = newMessageFieldInstance(field, defaultInstance);
                    subBuilder.mergeFrom((Message)getField(field));
                } else
                {
                    subBuilder = newMessageFieldInstance(field, defaultInstance);
                }
                input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                MergeTarget mergetarget = setField(field, subBuilder.buildPartial());
            } else
            {
                Message.Builder subBuilder = newMessageFieldInstance(field, defaultInstance);
                input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
                MergeTarget mergetarget1 = addRepeatedField(field, subBuilder.buildPartial());
            }
        }

        public void mergeMessage(CodedInputStream input, ExtensionRegistryLite extensionRegistry, Descriptors.FieldDescriptor field, Message defaultInstance)
            throws IOException
        {
            if(!field.isRepeated())
            {
                Message.Builder subBuilder;
                if(hasField(field))
                {
                    subBuilder = getFieldBuilder(field);
                    if(subBuilder != null)
                    {
                        input.readMessage(subBuilder, extensionRegistry);
                        return;
                    }
                    subBuilder = newMessageFieldInstance(field, defaultInstance);
                    subBuilder.mergeFrom((Message)getField(field));
                } else
                {
                    subBuilder = newMessageFieldInstance(field, defaultInstance);
                }
                input.readMessage(subBuilder, extensionRegistry);
                MergeTarget mergetarget = setField(field, subBuilder.buildPartial());
            } else
            {
                Message.Builder subBuilder = newMessageFieldInstance(field, defaultInstance);
                input.readMessage(subBuilder, extensionRegistry);
                MergeTarget mergetarget1 = addRepeatedField(field, subBuilder.buildPartial());
            }
        }

        private Message.Builder newMessageFieldInstance(Descriptors.FieldDescriptor field, Message defaultInstance)
        {
            if(defaultInstance != null)
                return defaultInstance.newBuilderForType();
            else
                return builder.newBuilderForField(field);
        }

        public MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor field, Message defaultInstance)
        {
            Message.Builder subBuilder;
            if(!field.isRepeated() && hasField(field))
            {
                subBuilder = getFieldBuilder(field);
                if(subBuilder != null)
                    return new BuilderAdapter(subBuilder);
            }
            subBuilder = newMessageFieldInstance(field, defaultInstance);
            if(!field.isRepeated())
            {
                Message originalMessage = (Message)getField(field);
                if(originalMessage != null)
                    subBuilder.mergeFrom(originalMessage);
            }
            return new BuilderAdapter(subBuilder);
        }

        public MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor field, Message defaultInstance)
        {
            Message.Builder subBuilder;
            if(defaultInstance != null)
                subBuilder = defaultInstance.newBuilderForType();
            else
                subBuilder = builder.newBuilderForField(field);
            return new BuilderAdapter(subBuilder);
        }

        public WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor descriptor)
        {
            if(descriptor.needsUtf8Check())
                return WireFormat.Utf8Validation.STRICT;
            if(!descriptor.isRepeated() && (builder instanceof GeneratedMessage.Builder))
                return WireFormat.Utf8Validation.LAZY;
            else
                return WireFormat.Utf8Validation.LOOSE;
        }

        public Object finish()
        {
            return builder;
        }

        private final Message.Builder builder;
        private boolean hasNestedBuilders;

        public BuilderAdapter(Message.Builder builder)
        {
            hasNestedBuilders = true;
            this.builder = builder;
        }
    }

    static interface MergeTarget
    {

        public abstract Descriptors.Descriptor getDescriptorForType();

        public abstract ContainerType getContainerType();

        public abstract ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry extensionregistry, String s);

        public abstract ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry extensionregistry, Descriptors.Descriptor descriptor, int i);

        public abstract Object getField(Descriptors.FieldDescriptor fielddescriptor);

        public abstract boolean hasField(Descriptors.FieldDescriptor fielddescriptor);

        public abstract MergeTarget setField(Descriptors.FieldDescriptor fielddescriptor, Object obj);

        public abstract MergeTarget clearField(Descriptors.FieldDescriptor fielddescriptor);

        public abstract MergeTarget setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj);

        public abstract MergeTarget addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj);

        public abstract boolean hasOneof(Descriptors.OneofDescriptor oneofdescriptor);

        public abstract MergeTarget clearOneof(Descriptors.OneofDescriptor oneofdescriptor);

        public abstract Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofdescriptor);

        public abstract Object parseGroup(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite, Descriptors.FieldDescriptor fielddescriptor, Message message)
            throws IOException;

        public abstract Object parseMessage(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite, Descriptors.FieldDescriptor fielddescriptor, Message message)
            throws IOException;

        public abstract Object parseMessageFromBytes(ByteString bytestring, ExtensionRegistryLite extensionregistrylite, Descriptors.FieldDescriptor fielddescriptor, Message message)
            throws IOException;

        public abstract void mergeGroup(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite, Descriptors.FieldDescriptor fielddescriptor, Message message)
            throws IOException;

        public abstract void mergeMessage(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite, Descriptors.FieldDescriptor fielddescriptor, Message message)
            throws IOException;

        public abstract WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor fielddescriptor);

        public abstract MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor fielddescriptor, Message message);

        public abstract MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor fielddescriptor, Message message);

        public abstract Object finish();
    }


    MessageReflection()
    {
    }

    static void writeMessageTo(Message message, Map fields, CodedOutputStream output, boolean alwaysWriteRequiredFields)
        throws IOException
    {
        boolean isMessageSet = message.getDescriptorForType().getOptions().getMessageSetWireFormat();
        if(alwaysWriteRequiredFields)
        {
            fields = new TreeMap(fields);
            Iterator iterator = message.getDescriptorForType().getFields().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
                if(field.isRequired() && !fields.containsKey(field))
                    fields.put(field, message.getField(field));
            } while(true);
        }
        for(Iterator iterator1 = fields.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)entry.getKey();
            Object value = entry.getValue();
            if(isMessageSet && field.isExtension() && field.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !field.isRepeated())
                output.writeMessageSetExtension(field.getNumber(), (Message)value);
            else
                FieldSet.writeField(field, value, output);
        }

        UnknownFieldSet unknownFields = message.getUnknownFields();
        if(isMessageSet)
            unknownFields.writeAsMessageSetTo(output);
        else
            unknownFields.writeTo(output);
    }

    static int getSerializedSize(Message message, Map fields)
    {
        int size = 0;
        boolean isMessageSet = message.getDescriptorForType().getOptions().getMessageSetWireFormat();
        for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)entry.getKey();
            Object value = entry.getValue();
            if(isMessageSet && field.isExtension() && field.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !field.isRepeated())
                size += CodedOutputStream.computeMessageSetExtensionSize(field.getNumber(), (Message)value);
            else
                size += FieldSet.computeFieldSize(field, value);
        }

        UnknownFieldSet unknownFields = message.getUnknownFields();
        if(isMessageSet)
            size += unknownFields.getSerializedSizeAsMessageSet();
        else
            size += unknownFields.getSerializedSize();
        return size;
    }

    static String delimitWithCommas(List parts)
    {
        StringBuilder result = new StringBuilder();
        String part;
        for(Iterator iterator = parts.iterator(); iterator.hasNext(); result.append(part))
        {
            part = (String)iterator.next();
            if(result.length() > 0)
                result.append(", ");
        }

        return result.toString();
    }

    static boolean isInitialized(MessageOrBuilder message)
    {
        for(Iterator iterator = message.getDescriptorForType().getFields().iterator(); iterator.hasNext();)
        {
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
            if(field.isRequired() && !message.hasField(field))
                return false;
        }

        Iterator iterator1 = message.getAllFields().entrySet().iterator();
label0:
        do
        {
            java.util.Map.Entry entry;
label1:
            do
                if(iterator1.hasNext())
                {
                    entry = (java.util.Map.Entry)iterator1.next();
                    Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)entry.getKey();
                    if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                        continue;
                    if(!field.isRepeated())
                        continue label0;
                    Iterator iterator2 = ((List)entry.getValue()).iterator();
                    Message element;
                    do
                    {
                        if(!iterator2.hasNext())
                            continue label1;
                        element = (Message)iterator2.next();
                    } while(element.isInitialized());
                    break;
                } else
                {
                    return true;
                }
            while(true);
            return false;
        } while(((Message)entry.getValue()).isInitialized());
        return false;
    }

    private static String subMessagePrefix(String prefix, Descriptors.FieldDescriptor field, int index)
    {
        StringBuilder result = new StringBuilder(prefix);
        if(field.isExtension())
            result.append('(').append(field.getFullName()).append(')');
        else
            result.append(field.getName());
        if(index != -1)
            result.append('[').append(index).append(']');
        result.append('.');
        return result.toString();
    }

    private static void findMissingFields(MessageOrBuilder message, String prefix, List results)
    {
        Iterator iterator = message.getDescriptorForType().getFields().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
            if(field.isRequired() && !message.hasField(field))
                results.add((new StringBuilder()).append(prefix).append(field.getName()).toString());
        } while(true);
        iterator = message.getAllFields().entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)entry.getKey();
            Object value = entry.getValue();
            if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                if(field.isRepeated())
                {
                    int i = 0;
                    Iterator iterator1 = ((List)value).iterator();
                    while(iterator1.hasNext()) 
                    {
                        Object element = iterator1.next();
                        findMissingFields((MessageOrBuilder)element, subMessagePrefix(prefix, field, i++), results);
                    }
                } else
                if(message.hasField(field))
                    findMissingFields((MessageOrBuilder)value, subMessagePrefix(prefix, field, -1), results);
        } while(true);
    }

    static List findMissingFields(MessageOrBuilder message)
    {
        List results = new ArrayList();
        findMissingFields(message, "", results);
        return results;
    }

    static boolean mergeFieldFrom(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, Descriptors.Descriptor type, MergeTarget target, int tag)
        throws IOException
    {
        if(type.getOptions().getMessageSetWireFormat() && tag == WireFormat.MESSAGE_SET_ITEM_TAG)
        {
            mergeMessageSetExtensionFromCodedStream(input, unknownFields, extensionRegistry, type, target);
            return true;
        }
        int wireType = WireFormat.getTagWireType(tag);
        int fieldNumber = WireFormat.getTagFieldNumber(tag);
        Message defaultInstance = null;
        Descriptors.FieldDescriptor field;
        if(type.isExtensionNumber(fieldNumber))
        {
            if(extensionRegistry instanceof ExtensionRegistry)
            {
                ExtensionRegistry.ExtensionInfo extension = target.findExtensionByNumber((ExtensionRegistry)extensionRegistry, type, fieldNumber);
                if(extension == null)
                {
                    field = null;
                } else
                {
                    field = extension.descriptor;
                    defaultInstance = extension.defaultInstance;
                    if(defaultInstance == null && field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                        throw new IllegalStateException((new StringBuilder()).append("Message-typed extension lacked default instance: ").append(field.getFullName()).toString());
                }
            } else
            {
                field = null;
            }
        } else
        if(target.getContainerType() == MergeTarget.ContainerType.MESSAGE)
            field = type.findFieldByNumber(fieldNumber);
        else
            field = null;
        boolean unknown = false;
        boolean packed = false;
        if(field == null)
            unknown = true;
        else
        if(wireType == FieldSet.getWireFormatForFieldType(field.getLiteType(), false))
            packed = false;
        else
        if(field.isPackable() && wireType == FieldSet.getWireFormatForFieldType(field.getLiteType(), true))
            packed = true;
        else
            unknown = true;
        if(unknown)
            if(unknownFields != null)
                return unknownFields.mergeFieldFrom(tag, input);
            else
                return input.skipField(tag);
        if(packed)
        {
            int length = input.readRawVarint32();
            int limit = input.pushLimit(length);
            if(field.getLiteType() == WireFormat.FieldType.ENUM)
            {
                do
                {
                    if(input.getBytesUntilLimit() <= 0)
                        break;
                    int rawValue = input.readEnum();
                    if(field.getFile().supportsUnknownEnumValue())
                    {
                        target.addRepeatedField(field, field.getEnumType().findValueByNumberCreatingIfUnknown(rawValue));
                    } else
                    {
                        Object value = field.getEnumType().findValueByNumber(rawValue);
                        if(value == null)
                        {
                            if(unknownFields != null)
                                unknownFields.mergeVarintField(fieldNumber, rawValue);
                        } else
                        {
                            target.addRepeatedField(field, value);
                        }
                    }
                } while(true);
            } else
            {
                Object value;
                for(; input.getBytesUntilLimit() > 0; target.addRepeatedField(field, value))
                    value = WireFormat.readPrimitiveField(input, field.getLiteType(), target.getUtf8Validation(field));

            }
            input.popLimit(limit);
        } else
        {
            static class _cls1
            {

                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[Descriptors.FieldDescriptor.Type.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                }
            }

            Object value;
            switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[field.getType().ordinal()])
            {
            case 1: // '\001'
                target.mergeGroup(input, extensionRegistry, field, defaultInstance);
                return true;

            case 2: // '\002'
                target.mergeMessage(input, extensionRegistry, field, defaultInstance);
                return true;

            case 3: // '\003'
                int rawValue = input.readEnum();
                if(field.getFile().supportsUnknownEnumValue())
                {
                    value = field.getEnumType().findValueByNumberCreatingIfUnknown(rawValue);
                } else
                {
                    value = field.getEnumType().findValueByNumber(rawValue);
                    if(value == null)
                    {
                        if(unknownFields != null)
                            unknownFields.mergeVarintField(fieldNumber, rawValue);
                        return true;
                    }
                }
                break;

            default:
                value = WireFormat.readPrimitiveField(input, field.getLiteType(), target.getUtf8Validation(field));
                break;
            }
            if(field.isRepeated())
                target.addRepeatedField(field, value);
            else
                target.setField(field, value);
        }
        return true;
    }

    static void mergeMessageFrom(Message.Builder target, UnknownFieldSet.Builder unknownFields, CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        BuilderAdapter builderAdapter = new BuilderAdapter(target);
        Descriptors.Descriptor descriptorForType = target.getDescriptorForType();
        int tag;
        do
            tag = input.readTag();
        while(tag != 0 && mergeFieldFrom(input, unknownFields, extensionRegistry, descriptorForType, builderAdapter, tag));
    }

    private static void mergeMessageSetExtensionFromCodedStream(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, Descriptors.Descriptor type, MergeTarget target)
        throws IOException
    {
        int typeId = 0;
        ByteString rawBytes = null;
        ExtensionRegistry.ExtensionInfo extension = null;
        int tag;
label0:
        do
            do
            {
                tag = input.readTag();
                if(tag == 0)
                    break label0;
                if(tag == WireFormat.MESSAGE_SET_TYPE_ID_TAG)
                {
                    typeId = input.readUInt32();
                    if(typeId != 0 && (extensionRegistry instanceof ExtensionRegistry))
                        extension = target.findExtensionByNumber((ExtensionRegistry)extensionRegistry, type, typeId);
                } else
                {
                    if(tag != WireFormat.MESSAGE_SET_MESSAGE_TAG)
                        continue label0;
                    if(typeId != 0 && extension != null && ExtensionRegistryLite.isEagerlyParseMessageSets())
                    {
                        eagerlyMergeMessageSetExtension(input, extension, extensionRegistry, target);
                        rawBytes = null;
                    } else
                    {
                        rawBytes = input.readBytes();
                    }
                }
            } while(true);
        while(input.skipField(tag));
        input.checkLastTagWas(WireFormat.MESSAGE_SET_ITEM_END_TAG);
        if(rawBytes != null && typeId != 0)
            if(extension != null)
                mergeMessageSetExtensionFromBytes(rawBytes, extension, extensionRegistry, target);
            else
            if(rawBytes != null && unknownFields != null)
                unknownFields.mergeField(typeId, UnknownFieldSet.Field.newBuilder().addLengthDelimited(rawBytes).build());
    }

    private static void mergeMessageSetExtensionFromBytes(ByteString rawBytes, ExtensionRegistry.ExtensionInfo extension, ExtensionRegistryLite extensionRegistry, MergeTarget target)
        throws IOException
    {
        Descriptors.FieldDescriptor field = extension.descriptor;
        boolean hasOriginalValue = target.hasField(field);
        if(hasOriginalValue || ExtensionRegistryLite.isEagerlyParseMessageSets())
        {
            Object value = target.parseMessageFromBytes(rawBytes, extensionRegistry, field, extension.defaultInstance);
            target.setField(field, value);
        } else
        {
            LazyField lazyField = new LazyField(extension.defaultInstance, extensionRegistry, rawBytes);
            target.setField(field, lazyField);
        }
    }

    private static void eagerlyMergeMessageSetExtension(CodedInputStream input, ExtensionRegistry.ExtensionInfo extension, ExtensionRegistryLite extensionRegistry, MergeTarget target)
        throws IOException
    {
        Descriptors.FieldDescriptor field = extension.descriptor;
        Object value = target.parseMessage(input, extensionRegistry, field, extension.defaultInstance);
        target.setField(field, value);
    }
}
