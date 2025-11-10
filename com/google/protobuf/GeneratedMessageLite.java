// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneratedMessageLite.java

package com.google.protobuf;

import java.io.*;
import java.lang.reflect.*;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package com.google.protobuf:
//            AbstractMessageLite, Parser, WireFormat, RawMessageInfo, 
//            AbstractProtobufList, InvalidProtocolBufferException, UninitializedMessageException, CodedInputStream, 
//            ExtensionRegistryLite, ByteString, UnknownFieldSetLite, MessageLiteToString, 
//            Protobuf, Schema, CodedOutputStreamWriter, UnsafeUtil, 
//            ExtensionLite, IntArrayList, LongArrayList, FloatArrayList, 
//            DoubleArrayList, BooleanArrayList, ProtobufArrayList, CodedInputStreamReader, 
//            ArrayDecoders, Internal, MessageLite, CodedOutputStream, 
//            AbstractParser, FieldSet, MessageLiteOrBuilder

public abstract class GeneratedMessageLite extends AbstractMessageLite
{
    protected static class DefaultInstanceBasedParser extends AbstractParser
    {

        public GeneratedMessageLite parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return GeneratedMessageLite.parsePartialFrom(defaultInstance, input, extensionRegistry);
        }

        public GeneratedMessageLite parsePartialFrom(byte input[], int offset, int length, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return GeneratedMessageLite.parsePartialFrom(defaultInstance, input, offset, length, extensionRegistry);
        }

        public volatile MessageLite parsePartialFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return parsePartialFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile Object parsePartialFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return parsePartialFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return parsePartialFrom(codedinputstream, extensionregistrylite);
        }

        private final GeneratedMessageLite defaultInstance;

        public DefaultInstanceBasedParser(GeneratedMessageLite defaultInstance)
        {
            this.defaultInstance = defaultInstance;
        }
    }

    protected static final class SerializedForm
        implements Serializable
    {

        public static SerializedForm of(MessageLite message)
        {
            return new SerializedForm(message);
        }

        protected Object readResolve()
            throws ObjectStreamException
        {
            try
            {
                Class messageClass = resolveMessageClass();
                Field defaultInstanceField = messageClass.getDeclaredField("DEFAULT_INSTANCE");
                defaultInstanceField.setAccessible(true);
                MessageLite defaultInstance = (MessageLite)defaultInstanceField.get(null);
                return defaultInstance.newBuilderForType().mergeFrom(asBytes).buildPartial();
            }
            catch(ClassNotFoundException e)
            {
                throw new RuntimeException((new StringBuilder()).append("Unable to find proto buffer class: ").append(messageClassName).toString(), e);
            }
            catch(NoSuchFieldException e)
            {
                return readResolveFallback();
            }
            catch(SecurityException e)
            {
                throw new RuntimeException((new StringBuilder()).append("Unable to call DEFAULT_INSTANCE in ").append(messageClassName).toString(), e);
            }
            catch(IllegalAccessException e)
            {
                throw new RuntimeException("Unable to call parsePartialFrom", e);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw new RuntimeException("Unable to understand proto buffer", e);
            }
        }

        /**
         * @deprecated Method readResolveFallback is deprecated
         */

        private Object readResolveFallback()
            throws ObjectStreamException
        {
            try
            {
                Class messageClass = resolveMessageClass();
                Field defaultInstanceField = messageClass.getDeclaredField("defaultInstance");
                defaultInstanceField.setAccessible(true);
                MessageLite defaultInstance = (MessageLite)defaultInstanceField.get(null);
                return defaultInstance.newBuilderForType().mergeFrom(asBytes).buildPartial();
            }
            catch(ClassNotFoundException e)
            {
                throw new RuntimeException((new StringBuilder()).append("Unable to find proto buffer class: ").append(messageClassName).toString(), e);
            }
            catch(NoSuchFieldException e)
            {
                throw new RuntimeException((new StringBuilder()).append("Unable to find defaultInstance in ").append(messageClassName).toString(), e);
            }
            catch(SecurityException e)
            {
                throw new RuntimeException((new StringBuilder()).append("Unable to call defaultInstance in ").append(messageClassName).toString(), e);
            }
            catch(IllegalAccessException e)
            {
                throw new RuntimeException("Unable to call parsePartialFrom", e);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw new RuntimeException("Unable to understand proto buffer", e);
            }
        }

        private Class resolveMessageClass()
            throws ClassNotFoundException
        {
            return messageClass == null ? Class.forName(messageClassName) : messageClass;
        }

        private static final long serialVersionUID = 0L;
        private final Class messageClass;
        private final String messageClassName;
        private final byte asBytes[];

        SerializedForm(MessageLite regularForm)
        {
            messageClass = regularForm.getClass();
            messageClassName = messageClass.getName();
            asBytes = regularForm.toByteArray();
        }
    }

    public static class GeneratedExtension extends ExtensionLite
    {

        public MessageLite getContainingTypeDefaultInstance()
        {
            return containingTypeDefaultInstance;
        }

        public int getNumber()
        {
            return descriptor.getNumber();
        }

        public MessageLite getMessageDefaultInstance()
        {
            return messageDefaultInstance;
        }

        Object fromFieldSetType(Object value)
        {
            if(descriptor.isRepeated())
            {
                if(descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM)
                {
                    List result = new ArrayList();
                    Object element;
                    for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); result.add(singularFromFieldSetType(element)))
                        element = iterator.next();

                    return result;
                } else
                {
                    return value;
                }
            } else
            {
                return singularFromFieldSetType(value);
            }
        }

        Object singularFromFieldSetType(Object value)
        {
            if(descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM)
                return descriptor.enumTypeMap.findValueByNumber(((Integer)value).intValue());
            else
                return value;
        }

        Object toFieldSetType(Object value)
        {
            if(descriptor.isRepeated())
            {
                if(descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM)
                {
                    List result = new ArrayList();
                    Object element;
                    for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); result.add(singularToFieldSetType(element)))
                        element = iterator.next();

                    return result;
                } else
                {
                    return value;
                }
            } else
            {
                return singularToFieldSetType(value);
            }
        }

        Object singularToFieldSetType(Object value)
        {
            if(descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM)
                return Integer.valueOf(((Internal.EnumLite)value).getNumber());
            else
                return value;
        }

        public WireFormat.FieldType getLiteType()
        {
            return descriptor.getLiteType();
        }

        public boolean isRepeated()
        {
            return descriptor.isRepeated;
        }

        public Object getDefaultValue()
        {
            return defaultValue;
        }

        final MessageLite containingTypeDefaultInstance;
        final Object defaultValue;
        final MessageLite messageDefaultInstance;
        final ExtensionDescriptor descriptor;

        GeneratedExtension(MessageLite containingTypeDefaultInstance, Object defaultValue, MessageLite messageDefaultInstance, ExtensionDescriptor descriptor, Class singularType)
        {
            if(containingTypeDefaultInstance == null)
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            if(descriptor.getLiteType() == WireFormat.FieldType.MESSAGE && messageDefaultInstance == null)
            {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            } else
            {
                this.containingTypeDefaultInstance = containingTypeDefaultInstance;
                this.defaultValue = defaultValue;
                this.messageDefaultInstance = messageDefaultInstance;
                this.descriptor = descriptor;
                return;
            }
        }
    }

    static final class ExtensionDescriptor
        implements FieldSet.FieldDescriptorLite
    {

        public int getNumber()
        {
            return number;
        }

        public WireFormat.FieldType getLiteType()
        {
            return type;
        }

        public WireFormat.JavaType getLiteJavaType()
        {
            return type.getJavaType();
        }

        public boolean isRepeated()
        {
            return isRepeated;
        }

        public boolean isPacked()
        {
            return isPacked;
        }

        public Internal.EnumLiteMap getEnumType()
        {
            return enumTypeMap;
        }

        public MessageLite.Builder internalMergeFrom(MessageLite.Builder to, MessageLite from)
        {
            return ((Builder)to).mergeFrom((GeneratedMessageLite)from);
        }

        public int compareTo(ExtensionDescriptor other)
        {
            return number - other.number;
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((ExtensionDescriptor)obj);
        }

        final Internal.EnumLiteMap enumTypeMap;
        final int number;
        final WireFormat.FieldType type;
        final boolean isRepeated;
        final boolean isPacked;

        ExtensionDescriptor(Internal.EnumLiteMap enumTypeMap, int number, WireFormat.FieldType type, boolean isRepeated, boolean isPacked)
        {
            this.enumTypeMap = enumTypeMap;
            this.number = number;
            this.type = type;
            this.isRepeated = isRepeated;
            this.isPacked = isPacked;
        }
    }

    public static abstract class ExtendableBuilder extends Builder
        implements ExtendableMessageOrBuilder
    {

        void internalSetExtensionSet(FieldSet extensions)
        {
            copyOnWrite();
            ((ExtendableMessage)instance).extensions = extensions;
        }

        protected void copyOnWriteInternal()
        {
            super.copyOnWriteInternal();
            if(((ExtendableMessage)instance).extensions != FieldSet.emptySet())
                ((ExtendableMessage)instance).extensions = ((ExtendableMessage)instance).extensions.clone();
        }

        private FieldSet ensureExtensionsAreMutable()
        {
            FieldSet extensions = ((ExtendableMessage)instance).extensions;
            if(extensions.isImmutable())
            {
                extensions = extensions.clone();
                ((ExtendableMessage)instance).extensions = extensions;
            }
            return extensions;
        }

        public final ExtendableMessage buildPartial()
        {
            if(!((ExtendableMessage)instance).isMutable())
            {
                return (ExtendableMessage)instance;
            } else
            {
                ((ExtendableMessage)instance).extensions.makeImmutable();
                return (ExtendableMessage)super.buildPartial();
            }
        }

        private void verifyExtensionContainingType(GeneratedExtension extension)
        {
            if(extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType())
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            else
                return;
        }

        public final boolean hasExtension(ExtensionLite extension)
        {
            return ((ExtendableMessage)instance).hasExtension(extension);
        }

        public final int getExtensionCount(ExtensionLite extension)
        {
            return ((ExtendableMessage)instance).getExtensionCount(extension);
        }

        public final Object getExtension(ExtensionLite extension)
        {
            return ((ExtendableMessage)instance).getExtension(extension);
        }

        public final Object getExtension(ExtensionLite extension, int index)
        {
            return ((ExtendableMessage)instance).getExtension(extension, index);
        }

        public final ExtendableBuilder setExtension(ExtensionLite extension, Object value)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setField(extensionLite.descriptor, extensionLite.toFieldSetType(value));
            return this;
        }

        public final ExtendableBuilder setExtension(ExtensionLite extension, int index, Object value)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setRepeatedField(extensionLite.descriptor, index, extensionLite.singularToFieldSetType(value));
            return this;
        }

        public final ExtendableBuilder addExtension(ExtensionLite extension, Object value)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().addRepeatedField(extensionLite.descriptor, extensionLite.singularToFieldSetType(value));
            return this;
        }

        public final ExtendableBuilder clearExtension(ExtensionLite extension)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().clearField(extensionLite.descriptor);
            return this;
        }

        public volatile GeneratedMessageLite buildPartial()
        {
            return buildPartial();
        }

        public volatile MessageLite buildPartial()
        {
            return buildPartial();
        }

        protected ExtendableBuilder(ExtendableMessage defaultInstance)
        {
            super(defaultInstance);
        }
    }

    public static abstract class ExtendableMessage extends GeneratedMessageLite
        implements ExtendableMessageOrBuilder
    {
        protected class ExtensionWriter
        {

            public void writeUntil(int end, CodedOutputStream output)
                throws IOException
            {
                while(next != null && ((ExtensionDescriptor)next.getKey()).getNumber() < end) 
                {
                    ExtensionDescriptor extension = (ExtensionDescriptor)next.getKey();
                    if(messageSetWireFormat && extension.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !extension.isRepeated())
                        output.writeMessageSetExtension(extension.getNumber(), (MessageLite)next.getValue());
                    else
                        FieldSet.writeField(extension, next.getValue(), output);
                    if(iter.hasNext())
                        next = (java.util.Map.Entry)iter.next();
                    else
                        next = null;
                }
            }

            private final Iterator iter;
            private java.util.Map.Entry next;
            private final boolean messageSetWireFormat;
            final ExtendableMessage this$0;

            private ExtensionWriter(boolean messageSetWireFormat)
            {
                this.this$0 = ExtendableMessage.this;
                super();
                iter = extensions.iterator();
                if(iter.hasNext())
                    next = (java.util.Map.Entry)iter.next();
                this.messageSetWireFormat = messageSetWireFormat;
            }

        }


        protected final void mergeExtensionFields(ExtendableMessage other)
        {
            if(extensions.isImmutable())
                extensions = extensions.clone();
            extensions.mergeFrom(other.extensions);
        }

        protected boolean parseUnknownField(MessageLite defaultInstance, CodedInputStream input, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            int fieldNumber = WireFormat.getTagFieldNumber(tag);
            GeneratedExtension extension = extensionRegistry.findLiteExtensionByNumber(defaultInstance, fieldNumber);
            return parseExtension(input, extensionRegistry, extension, tag, fieldNumber);
        }

        private boolean parseExtension(CodedInputStream input, ExtensionRegistryLite extensionRegistry, GeneratedExtension extension, int tag, int fieldNumber)
            throws IOException
        {
            int wireType = WireFormat.getTagWireType(tag);
            boolean unknown = false;
            boolean packed = false;
            if(extension == null)
                unknown = true;
            else
            if(wireType == FieldSet.getWireFormatForFieldType(extension.descriptor.getLiteType(), false))
                packed = false;
            else
            if(extension.descriptor.isRepeated && extension.descriptor.type.isPackable() && wireType == FieldSet.getWireFormatForFieldType(extension.descriptor.getLiteType(), true))
                packed = true;
            else
                unknown = true;
            if(unknown)
                return parseUnknownField(tag, input);
            FieldSet unused = ensureExtensionsAreMutable();
            if(packed)
            {
                int length = input.readRawVarint32();
                int limit = input.pushLimit(length);
                if(extension.descriptor.getLiteType() == WireFormat.FieldType.ENUM)
                {
                    Object value;
                    for(; input.getBytesUntilLimit() > 0; extensions.addRepeatedField(extension.descriptor, extension.singularToFieldSetType(value)))
                    {
                        int rawValue = input.readEnum();
                        value = extension.descriptor.getEnumType().findValueByNumber(rawValue);
                        if(value == null)
                            return true;
                    }

                } else
                {
                    Object value;
                    for(; input.getBytesUntilLimit() > 0; extensions.addRepeatedField(extension.descriptor, value))
                        value = FieldSet.readPrimitiveField(input, extension.descriptor.getLiteType(), false);

                }
                input.popLimit(limit);
            } else
            {
                static class _cls1
                {

                    static final int $SwitchMap$com$google$protobuf$WireFormat$JavaType[];

                    static 
                    {
                        $SwitchMap$com$google$protobuf$WireFormat$JavaType = new int[WireFormat.JavaType.values().length];
                        try
                        {
                            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                    }
                }

                Object value;
                switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.JavaType[extension.descriptor.getLiteJavaType().ordinal()])
                {
                case 1: // '\001'
                    MessageLite.Builder subBuilder = null;
                    if(!extension.descriptor.isRepeated())
                    {
                        MessageLite existingValue = (MessageLite)extensions.getField(extension.descriptor);
                        if(existingValue != null)
                            subBuilder = existingValue.toBuilder();
                    }
                    if(subBuilder == null)
                        subBuilder = extension.getMessageDefaultInstance().newBuilderForType();
                    if(extension.descriptor.getLiteType() == WireFormat.FieldType.GROUP)
                        input.readGroup(extension.getNumber(), subBuilder, extensionRegistry);
                    else
                        input.readMessage(subBuilder, extensionRegistry);
                    value = subBuilder.build();
                    break;

                case 2: // '\002'
                    int rawValue = input.readEnum();
                    value = extension.descriptor.getEnumType().findValueByNumber(rawValue);
                    if(value == null)
                    {
                        mergeVarintField(fieldNumber, rawValue);
                        return true;
                    }
                    break;

                default:
                    value = FieldSet.readPrimitiveField(input, extension.descriptor.getLiteType(), false);
                    break;
                }
                if(extension.descriptor.isRepeated())
                    extensions.addRepeatedField(extension.descriptor, extension.singularToFieldSetType(value));
                else
                    extensions.setField(extension.descriptor, extension.singularToFieldSetType(value));
            }
            return true;
        }

        protected boolean parseUnknownFieldAsMessageSet(MessageLite defaultInstance, CodedInputStream input, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            if(tag == WireFormat.MESSAGE_SET_ITEM_TAG)
            {
                mergeMessageSetExtensionFromCodedStream(defaultInstance, input, extensionRegistry);
                return true;
            }
            int wireType = WireFormat.getTagWireType(tag);
            if(wireType == 2)
                return parseUnknownField(defaultInstance, input, extensionRegistry, tag);
            else
                return input.skipField(tag);
        }

        private void mergeMessageSetExtensionFromCodedStream(MessageLite defaultInstance, CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int typeId = 0;
            ByteString rawBytes = null;
            GeneratedExtension extension = null;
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
                        if(typeId != 0)
                            extension = extensionRegistry.findLiteExtensionByNumber(defaultInstance, typeId);
                    } else
                    {
                        if(tag != WireFormat.MESSAGE_SET_MESSAGE_TAG)
                            continue label0;
                        if(typeId != 0 && extension != null)
                        {
                            eagerlyMergeMessageSetExtension(input, extension, extensionRegistry, typeId);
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
                    mergeMessageSetExtensionFromBytes(rawBytes, extensionRegistry, extension);
                else
                if(rawBytes != null)
                    mergeLengthDelimitedField(typeId, rawBytes);
        }

        private void eagerlyMergeMessageSetExtension(CodedInputStream input, GeneratedExtension extension, ExtensionRegistryLite extensionRegistry, int typeId)
            throws IOException
        {
            int fieldNumber = typeId;
            int tag = WireFormat.makeTag(typeId, 2);
            boolean unused = parseExtension(input, extensionRegistry, extension, tag, fieldNumber);
        }

        private void mergeMessageSetExtensionFromBytes(ByteString rawBytes, ExtensionRegistryLite extensionRegistry, GeneratedExtension extension)
            throws IOException
        {
            MessageLite.Builder subBuilder = null;
            MessageLite existingValue = (MessageLite)extensions.getField(extension.descriptor);
            if(existingValue != null)
                subBuilder = existingValue.toBuilder();
            if(subBuilder == null)
                subBuilder = extension.getMessageDefaultInstance().newBuilderForType();
            subBuilder.mergeFrom(rawBytes, extensionRegistry);
            MessageLite value = subBuilder.build();
            ensureExtensionsAreMutable().setField(extension.descriptor, extension.singularToFieldSetType(value));
        }

        FieldSet ensureExtensionsAreMutable()
        {
            if(extensions.isImmutable())
                extensions = extensions.clone();
            return extensions;
        }

        private void verifyExtensionContainingType(GeneratedExtension extension)
        {
            if(extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType())
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            else
                return;
        }

        public final boolean hasExtension(ExtensionLite extension)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            return extensions.hasField(extensionLite.descriptor);
        }

        public final int getExtensionCount(ExtensionLite extension)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            return extensions.getRepeatedFieldCount(extensionLite.descriptor);
        }

        public final Object getExtension(ExtensionLite extension)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            Object value = extensions.getField(extensionLite.descriptor);
            if(value == null)
                return extensionLite.defaultValue;
            else
                return extensionLite.fromFieldSetType(value);
        }

        public final Object getExtension(ExtensionLite extension, int index)
        {
            GeneratedExtension extensionLite = GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            return extensionLite.singularFromFieldSetType(extensions.getRepeatedField(extensionLite.descriptor, index));
        }

        protected boolean extensionsAreInitialized()
        {
            return extensions.isInitialized();
        }

        protected ExtensionWriter newExtensionWriter()
        {
            return new ExtensionWriter(false, null);
        }

        protected ExtensionWriter newMessageSetExtensionWriter()
        {
            return new ExtensionWriter(true, null);
        }

        protected int extensionsSerializedSize()
        {
            return extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet()
        {
            return extensions.getMessageSetSerializedSize();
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

        protected FieldSet extensions;

        public ExtendableMessage()
        {
            extensions = FieldSet.emptySet();
        }
    }

    public static interface ExtendableMessageOrBuilder
        extends MessageLiteOrBuilder
    {

        public abstract boolean hasExtension(ExtensionLite extensionlite);

        public abstract int getExtensionCount(ExtensionLite extensionlite);

        public abstract Object getExtension(ExtensionLite extensionlite);

        public abstract Object getExtension(ExtensionLite extensionlite, int i);
    }

    public static abstract class Builder extends AbstractMessageLite.Builder
    {

        private GeneratedMessageLite newMutableInstance()
        {
            return defaultInstance.newMutableInstance();
        }

        protected final void copyOnWrite()
        {
            if(!instance.isMutable())
                copyOnWriteInternal();
        }

        protected void copyOnWriteInternal()
        {
            GeneratedMessageLite newInstance = newMutableInstance();
            mergeFromInstance(newInstance, instance);
            instance = newInstance;
        }

        public final boolean isInitialized()
        {
            return GeneratedMessageLite.isInitialized(instance, false);
        }

        public final Builder clear()
        {
            if(defaultInstance.isMutable())
            {
                throw new IllegalArgumentException("Default instance must be immutable.");
            } else
            {
                instance = newMutableInstance();
                return this;
            }
        }

        public Builder clone()
        {
            Builder builder = getDefaultInstanceForType().newBuilderForType();
            builder.instance = buildPartial();
            return builder;
        }

        public GeneratedMessageLite buildPartial()
        {
            if(!instance.isMutable())
            {
                return instance;
            } else
            {
                instance.makeImmutable();
                return instance;
            }
        }

        public final GeneratedMessageLite build()
        {
            GeneratedMessageLite result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        protected Builder internalMergeFrom(GeneratedMessageLite message)
        {
            return mergeFrom(message);
        }

        public Builder mergeFrom(GeneratedMessageLite message)
        {
            if(getDefaultInstanceForType().equals(message))
            {
                return this;
            } else
            {
                copyOnWrite();
                mergeFromInstance(instance, message);
                return this;
            }
        }

        private static void mergeFromInstance(Object dest, Object src)
        {
            Protobuf.getInstance().schemaFor(dest).mergeFrom(dest, src);
        }

        public GeneratedMessageLite getDefaultInstanceForType()
        {
            return defaultInstance;
        }

        public Builder mergeFrom(byte input[], int offset, int length, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            copyOnWrite();
            try
            {
                Protobuf.getInstance().schemaFor(instance).mergeFrom(instance, input, offset, offset + length, new ArrayDecoders.Registers(extensionRegistry));
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IndexOutOfBoundsException e)
            {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            catch(IOException e)
            {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e);
            }
            return this;
        }

        public Builder mergeFrom(byte input[], int offset, int length)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(input, offset, length, ExtensionRegistryLite.getEmptyRegistry());
        }

        public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            copyOnWrite();
            try
            {
                Protobuf.getInstance().schemaFor(instance).mergeFrom(instance, CodedInputStreamReader.forCodedInput(input), extensionRegistry);
            }
            catch(RuntimeException e)
            {
                if(e.getCause() instanceof IOException)
                    throw (IOException)e.getCause();
                else
                    throw e;
            }
            return this;
        }

        protected volatile AbstractMessageLite.Builder internalMergeFrom(AbstractMessageLite abstractmessagelite)
        {
            return internalMergeFrom((GeneratedMessageLite)abstractmessagelite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j);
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

        public volatile MessageLite.Builder mergeFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile MessageLite.Builder mergeFrom(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j);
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

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        private final GeneratedMessageLite defaultInstance;
        protected GeneratedMessageLite instance;

        protected Builder(GeneratedMessageLite defaultInstance)
        {
            this.defaultInstance = defaultInstance;
            if(defaultInstance.isMutable())
            {
                throw new IllegalArgumentException("Default instance must be immutable.");
            } else
            {
                instance = newMutableInstance();
                return;
            }
        }
    }

    public static final class MethodToInvoke extends Enum
    {

        public static MethodToInvoke[] values()
        {
            return (MethodToInvoke[])$VALUES.clone();
        }

        public static MethodToInvoke valueOf(String name)
        {
            return (MethodToInvoke)Enum.valueOf(com/google/protobuf/GeneratedMessageLite$MethodToInvoke, name);
        }

        public static final MethodToInvoke GET_MEMOIZED_IS_INITIALIZED;
        public static final MethodToInvoke SET_MEMOIZED_IS_INITIALIZED;
        public static final MethodToInvoke BUILD_MESSAGE_INFO;
        public static final MethodToInvoke NEW_MUTABLE_INSTANCE;
        public static final MethodToInvoke NEW_BUILDER;
        public static final MethodToInvoke GET_DEFAULT_INSTANCE;
        public static final MethodToInvoke GET_PARSER;
        private static final MethodToInvoke $VALUES[];

        static 
        {
            GET_MEMOIZED_IS_INITIALIZED = new MethodToInvoke("GET_MEMOIZED_IS_INITIALIZED", 0);
            SET_MEMOIZED_IS_INITIALIZED = new MethodToInvoke("SET_MEMOIZED_IS_INITIALIZED", 1);
            BUILD_MESSAGE_INFO = new MethodToInvoke("BUILD_MESSAGE_INFO", 2);
            NEW_MUTABLE_INSTANCE = new MethodToInvoke("NEW_MUTABLE_INSTANCE", 3);
            NEW_BUILDER = new MethodToInvoke("NEW_BUILDER", 4);
            GET_DEFAULT_INSTANCE = new MethodToInvoke("GET_DEFAULT_INSTANCE", 5);
            GET_PARSER = new MethodToInvoke("GET_PARSER", 6);
            $VALUES = (new MethodToInvoke[] {
                GET_MEMOIZED_IS_INITIALIZED, SET_MEMOIZED_IS_INITIALIZED, BUILD_MESSAGE_INFO, NEW_MUTABLE_INSTANCE, NEW_BUILDER, GET_DEFAULT_INSTANCE, GET_PARSER
            });
        }

        private MethodToInvoke(String s, int i)
        {
            super(s, i);
        }
    }


    public GeneratedMessageLite()
    {
        memoizedSerializedSize = -1;
        unknownFields = UnknownFieldSetLite.getDefaultInstance();
    }

    boolean isMutable()
    {
        return (memoizedSerializedSize & 0x80000000) != 0;
    }

    void markImmutable()
    {
        memoizedSerializedSize &= 0x7fffffff;
    }

    int getMemoizedHashCode()
    {
        return memoizedHashCode;
    }

    void setMemoizedHashCode(int value)
    {
        memoizedHashCode = value;
    }

    void clearMemoizedHashCode()
    {
        memoizedHashCode = 0;
    }

    boolean hashCodeIsNotMemoized()
    {
        return 0 == getMemoizedHashCode();
    }

    public final Parser getParserForType()
    {
        return (Parser)dynamicMethod(MethodToInvoke.GET_PARSER);
    }

    public final GeneratedMessageLite getDefaultInstanceForType()
    {
        return (GeneratedMessageLite)dynamicMethod(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public final Builder newBuilderForType()
    {
        return (Builder)dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    GeneratedMessageLite newMutableInstance()
    {
        return (GeneratedMessageLite)dynamicMethod(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public String toString()
    {
        return MessageLiteToString.toString(this, super.toString());
    }

    public int hashCode()
    {
        if(isMutable())
            return computeHashCode();
        if(hashCodeIsNotMemoized())
            setMemoizedHashCode(computeHashCode());
        return getMemoizedHashCode();
    }

    int computeHashCode()
    {
        return Protobuf.getInstance().schemaFor(this).hashCode(this);
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other == null)
            return false;
        if(getClass() != other.getClass())
            return false;
        else
            return Protobuf.getInstance().schemaFor(this).equals(this, (GeneratedMessageLite)other);
    }

    private final void ensureUnknownFieldsInitialized()
    {
        if(unknownFields == UnknownFieldSetLite.getDefaultInstance())
            unknownFields = UnknownFieldSetLite.newInstance();
    }

    protected boolean parseUnknownField(int tag, CodedInputStream input)
        throws IOException
    {
        if(WireFormat.getTagWireType(tag) == 4)
        {
            return false;
        } else
        {
            ensureUnknownFieldsInitialized();
            return unknownFields.mergeFieldFrom(tag, input);
        }
    }

    protected void mergeVarintField(int tag, int value)
    {
        ensureUnknownFieldsInitialized();
        unknownFields.mergeVarintField(tag, value);
    }

    protected void mergeLengthDelimitedField(int fieldNumber, ByteString value)
    {
        ensureUnknownFieldsInitialized();
        unknownFields.mergeLengthDelimitedField(fieldNumber, value);
    }

    protected void makeImmutable()
    {
        Protobuf.getInstance().schemaFor(this).makeImmutable(this);
        markImmutable();
    }

    protected final Builder createBuilder()
    {
        return (Builder)dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    protected final Builder createBuilder(GeneratedMessageLite prototype)
    {
        return createBuilder().mergeFrom(prototype);
    }

    public final boolean isInitialized()
    {
        return isInitialized(this, Boolean.TRUE.booleanValue());
    }

    public final Builder toBuilder()
    {
        Builder builder = (Builder)dynamicMethod(MethodToInvoke.NEW_BUILDER);
        return builder.mergeFrom(this);
    }

    protected abstract Object dynamicMethod(MethodToInvoke methodtoinvoke, Object obj, Object obj1);

    protected Object dynamicMethod(MethodToInvoke method, Object arg0)
    {
        return dynamicMethod(method, arg0, null);
    }

    protected Object dynamicMethod(MethodToInvoke method)
    {
        return dynamicMethod(method, null, null);
    }

    void clearMemoizedSerializedSize()
    {
        setMemoizedSerializedSize(0x7fffffff);
    }

    int getMemoizedSerializedSize()
    {
        return memoizedSerializedSize & 0x7fffffff;
    }

    void setMemoizedSerializedSize(int size)
    {
        if(size < 0)
        {
            throw new IllegalStateException((new StringBuilder()).append("serialized size must be non-negative, was ").append(size).toString());
        } else
        {
            memoizedSerializedSize = memoizedSerializedSize & 0x80000000 | size & 0x7fffffff;
            return;
        }
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        Protobuf.getInstance().schemaFor(this).writeTo(this, CodedOutputStreamWriter.forCodedOutput(output));
    }

    int getSerializedSize(Schema schema)
    {
        if(isMutable())
        {
            int size = computeSerializedSize(schema);
            if(size < 0)
                throw new IllegalStateException((new StringBuilder()).append("serialized size must be non-negative, was ").append(size).toString());
            else
                return size;
        }
        if(getMemoizedSerializedSize() != 0x7fffffff)
        {
            return getMemoizedSerializedSize();
        } else
        {
            int size = computeSerializedSize(schema);
            setMemoizedSerializedSize(size);
            return size;
        }
    }

    public int getSerializedSize()
    {
        return getSerializedSize(null);
    }

    private int computeSerializedSize(Schema nullableSchema)
    {
        if(nullableSchema == null)
            return Protobuf.getInstance().schemaFor(this).getSerializedSize(this);
        else
            return nullableSchema.getSerializedSize(this);
    }

    Object buildMessageInfo()
        throws Exception
    {
        return dynamicMethod(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    static GeneratedMessageLite getDefaultInstance(Class clazz)
    {
        GeneratedMessageLite result = (GeneratedMessageLite)defaultInstanceMap.get(clazz);
        if(result == null)
        {
            try
            {
                Class.forName(clazz.getName(), true, clazz.getClassLoader());
            }
            catch(ClassNotFoundException e)
            {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
            result = (GeneratedMessageLite)defaultInstanceMap.get(clazz);
        }
        if(result == null)
        {
            result = ((GeneratedMessageLite)UnsafeUtil.allocateInstance(clazz)).getDefaultInstanceForType();
            if(result == null)
                throw new IllegalStateException();
            defaultInstanceMap.put(clazz, result);
        }
        return result;
    }

    protected static void registerDefaultInstance(Class clazz, GeneratedMessageLite defaultInstance)
    {
        defaultInstanceMap.put(clazz, defaultInstance);
        defaultInstance.makeImmutable();
    }

    protected static Object newMessageInfo(MessageLite defaultInstance, String info, Object objects[])
    {
        return new RawMessageInfo(defaultInstance, info, objects);
    }

    protected final void mergeUnknownFields(UnknownFieldSetLite unknownFields)
    {
        this.unknownFields = UnknownFieldSetLite.mutableCopyOf(this.unknownFields, unknownFields);
    }

    public static GeneratedExtension newSingularGeneratedExtension(MessageLite containingTypeDefaultInstance, Object defaultValue, MessageLite messageDefaultInstance, Internal.EnumLiteMap enumTypeMap, int number, WireFormat.FieldType type, Class singularType)
    {
        return new GeneratedExtension(containingTypeDefaultInstance, defaultValue, messageDefaultInstance, new ExtensionDescriptor(enumTypeMap, number, type, false, false), singularType);
    }

    public static GeneratedExtension newRepeatedGeneratedExtension(MessageLite containingTypeDefaultInstance, MessageLite messageDefaultInstance, Internal.EnumLiteMap enumTypeMap, int number, WireFormat.FieldType type, boolean isPacked, Class singularType)
    {
        Object emptyList = Collections.emptyList();
        return new GeneratedExtension(containingTypeDefaultInstance, emptyList, messageDefaultInstance, new ExtensionDescriptor(enumTypeMap, number, type, true, isPacked), singularType);
    }

    static transient Method getMethodOrDie(Class clazz, String name, Class params[])
    {
        try
        {
            return clazz.getMethod(name, params);
        }
        catch(NoSuchMethodException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Generated message class \"").append(clazz.getName()).append("\" missing method \"").append(name).append("\".").toString(), e);
        }
    }

    static transient Object invokeOrDie(Method method, Object object, Object params[])
    {
        try
        {
            return method.invoke(object, params);
        }
        catch(IllegalAccessException e)
        {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        }
        catch(InvocationTargetException e)
        {
            Throwable cause = e.getCause();
            if(cause instanceof RuntimeException)
                throw (RuntimeException)cause;
            if(cause instanceof Error)
                throw (Error)cause;
            else
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    private static GeneratedExtension checkIsLite(ExtensionLite extension)
    {
        if(!extension.isLite())
            throw new IllegalArgumentException("Expected a lite extension.");
        else
            return (GeneratedExtension)extension;
    }

    protected static final boolean isInitialized(GeneratedMessageLite message, boolean shouldMemoize)
    {
        byte memoizedIsInitialized = ((Byte)message.dynamicMethod(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if(memoizedIsInitialized == 1)
            return true;
        if(memoizedIsInitialized == 0)
            return false;
        boolean isInitialized = Protobuf.getInstance().schemaFor(message).isInitialized(message);
        Object obj;
        if(shouldMemoize)
            obj = message.dynamicMethod(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? ((Object) (message)) : null);
        return isInitialized;
    }

    protected static Internal.IntList emptyIntList()
    {
        return IntArrayList.emptyList();
    }

    protected static Internal.IntList mutableCopy(Internal.IntList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.LongList emptyLongList()
    {
        return LongArrayList.emptyList();
    }

    protected static Internal.LongList mutableCopy(Internal.LongList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.FloatList emptyFloatList()
    {
        return FloatArrayList.emptyList();
    }

    protected static Internal.FloatList mutableCopy(Internal.FloatList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.DoubleList emptyDoubleList()
    {
        return DoubleArrayList.emptyList();
    }

    protected static Internal.DoubleList mutableCopy(Internal.DoubleList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.BooleanList emptyBooleanList()
    {
        return BooleanArrayList.emptyList();
    }

    protected static Internal.BooleanList mutableCopy(Internal.BooleanList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.ProtobufList emptyProtobufList()
    {
        return ProtobufArrayList.emptyList();
    }

    protected static Internal.ProtobufList mutableCopy(Internal.ProtobufList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite instance, CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        GeneratedMessageLite result = instance.newMutableInstance();
        try
        {
            Schema schema = Protobuf.getInstance().schemaFor(result);
            schema.mergeFrom(result, CodedInputStreamReader.forCodedInput(input), extensionRegistry);
            schema.makeImmutable(result);
        }
        catch(InvalidProtocolBufferException e)
        {
            if(e.getThrownFromInputStream())
                e = new InvalidProtocolBufferException(e);
            throw e.setUnfinishedMessage(result);
        }
        catch(UninitializedMessageException e)
        {
            throw e.asInvalidProtocolBufferException().setUnfinishedMessage(result);
        }
        catch(IOException e)
        {
            if(e.getCause() instanceof InvalidProtocolBufferException)
                throw (InvalidProtocolBufferException)e.getCause();
            else
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(result);
        }
        catch(RuntimeException e)
        {
            if(e.getCause() instanceof InvalidProtocolBufferException)
                throw (InvalidProtocolBufferException)e.getCause();
            else
                throw e;
        }
        return result;
    }

    private static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite instance, byte input[], int offset, int length, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        GeneratedMessageLite result = instance.newMutableInstance();
        try
        {
            Schema schema = Protobuf.getInstance().schemaFor(result);
            schema.mergeFrom(result, input, offset, offset + length, new ArrayDecoders.Registers(extensionRegistry));
            schema.makeImmutable(result);
        }
        catch(InvalidProtocolBufferException e)
        {
            if(e.getThrownFromInputStream())
                e = new InvalidProtocolBufferException(e);
            throw e.setUnfinishedMessage(result);
        }
        catch(UninitializedMessageException e)
        {
            throw e.asInvalidProtocolBufferException().setUnfinishedMessage(result);
        }
        catch(IOException e)
        {
            if(e.getCause() instanceof InvalidProtocolBufferException)
                throw (InvalidProtocolBufferException)e.getCause();
            else
                throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(result);
        }
        catch(IndexOutOfBoundsException e)
        {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(result);
        }
        return result;
    }

    protected static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite defaultInstance, CodedInputStream input)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(defaultInstance, input, ExtensionRegistryLite.getEmptyRegistry());
    }

    private static GeneratedMessageLite checkMessageInitialized(GeneratedMessageLite message)
        throws InvalidProtocolBufferException
    {
        if(message != null && !message.isInitialized())
            throw message.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(message);
        else
            return message;
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parseFrom(defaultInstance, CodedInputStream.newInstance(data), extensionRegistry));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return parseFrom(defaultInstance, data, ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, ByteString data)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parseFrom(defaultInstance, data, ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(defaultInstance, data, extensionRegistry));
    }

    private static GeneratedMessageLite parsePartialFrom(GeneratedMessageLite defaultInstance, ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        CodedInputStream input = data.newCodedInput();
        GeneratedMessageLite message = parsePartialFrom(defaultInstance, input, extensionRegistry);
        try
        {
            input.checkLastTagWas(0);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.setUnfinishedMessage(message);
        }
        return message;
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, byte data[])
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(defaultInstance, data, 0, data.length, ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(defaultInstance, data, 0, data.length, extensionRegistry));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, InputStream input)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(defaultInstance, CodedInputStream.newInstance(input), ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, InputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(defaultInstance, CodedInputStream.newInstance(input), extensionRegistry));
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, CodedInputStream input)
        throws InvalidProtocolBufferException
    {
        return parseFrom(defaultInstance, input, ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static GeneratedMessageLite parseFrom(GeneratedMessageLite defaultInstance, CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(defaultInstance, input, extensionRegistry));
    }

    protected static GeneratedMessageLite parseDelimitedFrom(GeneratedMessageLite defaultInstance, InputStream input)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialDelimitedFrom(defaultInstance, input, ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static GeneratedMessageLite parseDelimitedFrom(GeneratedMessageLite defaultInstance, InputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialDelimitedFrom(defaultInstance, input, extensionRegistry));
    }

    private static GeneratedMessageLite parsePartialDelimitedFrom(GeneratedMessageLite defaultInstance, InputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        int size;
        int firstByte;
        try
        {
            firstByte = input.read();
            if(firstByte == -1)
                return null;
        }
        catch(InvalidProtocolBufferException e)
        {
            if(e.getThrownFromInputStream())
                e = new InvalidProtocolBufferException(e);
            throw e;
        }
        catch(IOException e)
        {
            throw new InvalidProtocolBufferException(e);
        }
        size = CodedInputStream.readRawVarint32(firstByte, input);
        InputStream limitedInput = new AbstractMessageLite.Builder.LimitedInputStream(input, size);
        CodedInputStream codedInput = CodedInputStream.newInstance(limitedInput);
        GeneratedMessageLite message = parsePartialFrom(defaultInstance, codedInput, extensionRegistry);
        try
        {
            codedInput.checkLastTagWas(0);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.setUnfinishedMessage(message);
        }
        return message;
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

    static final int UNINITIALIZED_SERIALIZED_SIZE = 0x7fffffff;
    private static final int MUTABLE_FLAG_MASK = 0x80000000;
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = 0x7fffffff;
    private int memoizedSerializedSize;
    static final int UNINITIALIZED_HASH_CODE = 0;
    protected UnknownFieldSetLite unknownFields;
    private static Map defaultInstanceMap = new ConcurrentHashMap();



}
