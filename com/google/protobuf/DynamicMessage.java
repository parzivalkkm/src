// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicMessage.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractMessage, InvalidProtocolBufferException, Descriptors, FieldSet, 
//            UnknownFieldSet, Message, MessageLite, DescriptorProtos, 
//            CodedInputStream, ExtensionRegistry, ByteString, CodedOutputStream, 
//            Parser, LazyField, UninitializedMessageException, Internal, 
//            AbstractMessageLite, WireFormat, AbstractParser, ExtensionRegistryLite

public final class DynamicMessage extends AbstractMessage
{
    public static final class Builder extends AbstractMessage.Builder
    {

        public Builder clear()
        {
            fields = FieldSet.newBuilder();
            unknownFields = UnknownFieldSet.getDefaultInstance();
            return this;
        }

        public Builder mergeFrom(Message other)
        {
            if(other instanceof DynamicMessage)
            {
                DynamicMessage otherDynamicMessage = (DynamicMessage)other;
                if(otherDynamicMessage.type != type)
                    throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
                fields.mergeFrom(otherDynamicMessage.fields);
                mergeUnknownFields(otherDynamicMessage.unknownFields);
                for(int i = 0; i < oneofCases.length; i++)
                {
                    if(oneofCases[i] == null)
                    {
                        oneofCases[i] = otherDynamicMessage.oneofCases[i];
                        continue;
                    }
                    if(otherDynamicMessage.oneofCases[i] != null && oneofCases[i] != otherDynamicMessage.oneofCases[i])
                    {
                        fields.clearField(oneofCases[i]);
                        oneofCases[i] = otherDynamicMessage.oneofCases[i];
                    }
                }

                return this;
            } else
            {
                return (Builder)super.mergeFrom(other);
            }
        }

        public DynamicMessage build()
        {
            if(!isInitialized())
                throw newUninitializedMessageException(new DynamicMessage(type, fields.build(), (Descriptors.FieldDescriptor[])Arrays.copyOf(oneofCases, oneofCases.length), unknownFields));
            else
                return buildPartial();
        }

        private DynamicMessage buildParsed()
            throws InvalidProtocolBufferException
        {
            if(!isInitialized())
                throw newUninitializedMessageException(new DynamicMessage(type, fields.build(), (Descriptors.FieldDescriptor[])Arrays.copyOf(oneofCases, oneofCases.length), unknownFields)).asInvalidProtocolBufferException();
            else
                return buildPartial();
        }

        public DynamicMessage buildPartial()
        {
            if(type.getOptions().getMapEntry())
            {
                Iterator iterator = type.getFields().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
                    if(field.isOptional() && !fields.hasField(field))
                        if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                            fields.setField(field, DynamicMessage.getDefaultInstance(field.getMessageType()));
                        else
                            fields.setField(field, field.getDefaultValue());
                } while(true);
            }
            DynamicMessage result = new DynamicMessage(type, fields.buildPartial(), (Descriptors.FieldDescriptor[])Arrays.copyOf(oneofCases, oneofCases.length), unknownFields);
            return result;
        }

        public Builder clone()
        {
            Builder result = new Builder(type);
            result.fields.mergeFrom(fields.build());
            result.mergeUnknownFields(unknownFields);
            System.arraycopy(oneofCases, 0, result.oneofCases, 0, oneofCases.length);
            return result;
        }

        public boolean isInitialized()
        {
            for(Iterator iterator = type.getFields().iterator(); iterator.hasNext();)
            {
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
                if(field.isRequired() && !fields.hasField(field))
                    return false;
            }

            return fields.isInitialized();
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return type;
        }

        public DynamicMessage getDefaultInstanceForType()
        {
            return DynamicMessage.getDefaultInstance(type);
        }

        public Map getAllFields()
        {
            return fields.getAllFields();
        }

        public Builder newBuilderForField(Descriptors.FieldDescriptor field)
        {
            verifyContainingType(field);
            if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
            else
                return new Builder(field.getMessageType());
        }

        public boolean hasOneof(Descriptors.OneofDescriptor oneof)
        {
            verifyOneofContainingType(oneof);
            Descriptors.FieldDescriptor field = oneofCases[oneof.getIndex()];
            return field != null;
        }

        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
        {
            verifyOneofContainingType(oneof);
            return oneofCases[oneof.getIndex()];
        }

        public Builder clearOneof(Descriptors.OneofDescriptor oneof)
        {
            verifyOneofContainingType(oneof);
            Descriptors.FieldDescriptor field = oneofCases[oneof.getIndex()];
            if(field != null)
                clearField(field);
            return this;
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            verifyContainingType(field);
            return fields.hasField(field);
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            verifyContainingType(field);
            Object result = fields.getField(field);
            if(result == null)
                if(field.isRepeated())
                    result = Collections.emptyList();
                else
                if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    result = DynamicMessage.getDefaultInstance(field.getMessageType());
                else
                    result = field.getDefaultValue();
            return result;
        }

        public Builder setField(Descriptors.FieldDescriptor field, Object value)
        {
            verifyContainingType(field);
            verifyType(field, value);
            Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
            if(oneofDescriptor != null)
            {
                int index = oneofDescriptor.getIndex();
                Descriptors.FieldDescriptor oldField = oneofCases[index];
                if(oldField != null && oldField != field)
                    fields.clearField(oldField);
                oneofCases[index] = field;
            } else
            if(field.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO3 && !field.isRepeated() && field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE && value.equals(field.getDefaultValue()))
            {
                fields.clearField(field);
                return this;
            }
            fields.setField(field, value);
            return this;
        }

        public Builder clearField(Descriptors.FieldDescriptor field)
        {
            verifyContainingType(field);
            Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
            if(oneofDescriptor != null)
            {
                int index = oneofDescriptor.getIndex();
                if(oneofCases[index] == field)
                    oneofCases[index] = null;
            }
            fields.clearField(field);
            return this;
        }

        public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
        {
            verifyContainingType(field);
            return fields.getRepeatedFieldCount(field);
        }

        public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
        {
            verifyContainingType(field);
            return fields.getRepeatedField(field, index);
        }

        public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            verifyContainingType(field);
            verifySingularValueType(field, value);
            fields.setRepeatedField(field, index, value);
            return this;
        }

        public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            verifyContainingType(field);
            verifySingularValueType(field, value);
            fields.addRepeatedField(field, value);
            return this;
        }

        public UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFields)
        {
            this.unknownFields = unknownFields;
            return this;
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFields)
        {
            this.unknownFields = UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFields).build();
            return this;
        }

        private void verifyContainingType(Descriptors.FieldDescriptor field)
        {
            if(field.getContainingType() != type)
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            else
                return;
        }

        private void verifyOneofContainingType(Descriptors.OneofDescriptor oneof)
        {
            if(oneof.getContainingType() != type)
                throw new IllegalArgumentException("OneofDescriptor does not match message type.");
            else
                return;
        }

        private void verifySingularValueType(Descriptors.FieldDescriptor field, Object value)
        {
            static class _cls2
            {

                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[Descriptors.FieldDescriptor.Type.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                }
            }

            switch(_cls2..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[field.getType().ordinal()])
            {
            default:
                break;

            case 1: // '\001'
                Internal.checkNotNull(value);
                if(!(value instanceof Descriptors.EnumValueDescriptor))
                    throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                break;

            case 2: // '\002'
                if(value instanceof Message.Builder)
                    throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[] {
                        Integer.valueOf(field.getNumber()), field.getLiteType().getJavaType(), value.getClass().getName()
                    }));
                break;
            }
        }

        private void verifyType(Descriptors.FieldDescriptor field, Object value)
        {
            if(field.isRepeated())
            {
                Object item;
                for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); verifySingularValueType(field, item))
                    item = iterator.next();

            } else
            {
                verifySingularValueType(field, value);
            }
        }

        public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor field)
        {
            verifyContainingType(field);
            if(field.isMapField())
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            } else
            {
                Object existingValue = fields.getFieldAllowBuilders(field);
                Message.Builder builder = ((Message.Builder) (existingValue != null ? toMessageBuilder(existingValue) : ((Message.Builder) (new Builder(field.getMessageType())))));
                fields.setField(field, builder);
                return builder;
            }
        }

        public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor field, int index)
        {
            verifyContainingType(field);
            if(field.isMapField())
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            } else
            {
                Message.Builder builder = toMessageBuilder(fields.getRepeatedFieldAllowBuilders(field, index));
                fields.setRepeatedField(field, index, builder);
                return builder;
            }
        }

        private static Message.Builder toMessageBuilder(Object o)
        {
            if(o instanceof Message.Builder)
                return (Message.Builder)o;
            if(o instanceof LazyField)
                o = ((LazyField)o).getValue();
            if(o instanceof Message)
                return ((Message)o).toBuilder();
            else
                throw new IllegalArgumentException(String.format("Cannot convert %s to Message.Builder", new Object[] {
                    o.getClass()
                }));
        }

        public volatile AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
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

        public volatile Message.Builder newBuilderForField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return newBuilderForField(fielddescriptor);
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

        public volatile AbstractMessageLite.Builder clone()
        {
            return clone();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        private final Descriptors.Descriptor type;
        private FieldSet.Builder fields;
        private final Descriptors.FieldDescriptor oneofCases[];
        private UnknownFieldSet unknownFields;


        private Builder(Descriptors.Descriptor type)
        {
            this.type = type;
            fields = FieldSet.newBuilder();
            unknownFields = UnknownFieldSet.getDefaultInstance();
            oneofCases = new Descriptors.FieldDescriptor[type.toProto().getOneofDeclCount()];
        }

    }


    DynamicMessage(Descriptors.Descriptor type, FieldSet fields, Descriptors.FieldDescriptor oneofCases[], UnknownFieldSet unknownFields)
    {
        memoizedSize = -1;
        this.type = type;
        this.fields = fields;
        this.oneofCases = oneofCases;
        this.unknownFields = unknownFields;
    }

    public static DynamicMessage getDefaultInstance(Descriptors.Descriptor type)
    {
        int oneofDeclCount = type.toProto().getOneofDeclCount();
        Descriptors.FieldDescriptor oneofCases[] = new Descriptors.FieldDescriptor[oneofDeclCount];
        return new DynamicMessage(type, FieldSet.emptySet(), oneofCases, UnknownFieldSet.getDefaultInstance());
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, CodedInputStream input)
        throws IOException
    {
        return ((Builder)newBuilder(type).mergeFrom(input)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, CodedInputStream input, ExtensionRegistry extensionRegistry)
        throws IOException
    {
        return ((Builder)newBuilder(type).mergeFrom(input, extensionRegistry)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, ByteString data)
        throws InvalidProtocolBufferException
    {
        return ((Builder)newBuilder(type).mergeFrom(data)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, ByteString data, ExtensionRegistry extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return ((Builder)newBuilder(type).mergeFrom(data, extensionRegistry)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, byte data[])
        throws InvalidProtocolBufferException
    {
        return ((Builder)newBuilder(type).mergeFrom(data)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, byte data[], ExtensionRegistry extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return ((Builder)newBuilder(type).mergeFrom(data, extensionRegistry)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, InputStream input)
        throws IOException
    {
        return ((Builder)newBuilder(type).mergeFrom(input)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptors.Descriptor type, InputStream input, ExtensionRegistry extensionRegistry)
        throws IOException
    {
        return ((Builder)newBuilder(type).mergeFrom(input, extensionRegistry)).buildParsed();
    }

    public static Builder newBuilder(Descriptors.Descriptor type)
    {
        return new Builder(type);
    }

    public static Builder newBuilder(Message prototype)
    {
        return (new Builder(prototype.getDescriptorForType())).mergeFrom(prototype);
    }

    public Descriptors.Descriptor getDescriptorForType()
    {
        return type;
    }

    public DynamicMessage getDefaultInstanceForType()
    {
        return getDefaultInstance(type);
    }

    public Map getAllFields()
    {
        return fields.getAllFields();
    }

    public boolean hasOneof(Descriptors.OneofDescriptor oneof)
    {
        verifyOneofContainingType(oneof);
        Descriptors.FieldDescriptor field = oneofCases[oneof.getIndex()];
        return field != null;
    }

    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
    {
        verifyOneofContainingType(oneof);
        return oneofCases[oneof.getIndex()];
    }

    public boolean hasField(Descriptors.FieldDescriptor field)
    {
        verifyContainingType(field);
        return fields.hasField(field);
    }

    public Object getField(Descriptors.FieldDescriptor field)
    {
        verifyContainingType(field);
        Object result = fields.getField(field);
        if(result == null)
            if(field.isRepeated())
                result = Collections.emptyList();
            else
            if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                result = getDefaultInstance(field.getMessageType());
            else
                result = field.getDefaultValue();
        return result;
    }

    public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
    {
        verifyContainingType(field);
        return fields.getRepeatedFieldCount(field);
    }

    public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
    {
        verifyContainingType(field);
        return fields.getRepeatedField(field, index);
    }

    public UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    static boolean isInitialized(Descriptors.Descriptor type, FieldSet fields)
    {
        for(Iterator iterator = type.getFields().iterator(); iterator.hasNext();)
        {
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
            if(field.isRequired() && !fields.hasField(field))
                return false;
        }

        return fields.isInitialized();
    }

    public boolean isInitialized()
    {
        return isInitialized(type, fields);
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        if(type.getOptions().getMessageSetWireFormat())
        {
            fields.writeMessageSetTo(output);
            unknownFields.writeAsMessageSetTo(output);
        } else
        {
            fields.writeTo(output);
            unknownFields.writeTo(output);
        }
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        if(type.getOptions().getMessageSetWireFormat())
        {
            size = fields.getMessageSetSerializedSize();
            size += unknownFields.getSerializedSizeAsMessageSet();
        } else
        {
            size = fields.getSerializedSize();
            size += unknownFields.getSerializedSize();
        }
        memoizedSize = size;
        return size;
    }

    public Builder newBuilderForType()
    {
        return new Builder(type);
    }

    public Builder toBuilder()
    {
        return newBuilderForType().mergeFrom(this);
    }

    public Parser getParserForType()
    {
        return new AbstractParser() {

            public DynamicMessage parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                Builder builder = DynamicMessage.newBuilder(type);
                try
                {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.setUnfinishedMessage(builder.buildPartial());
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

            final DynamicMessage this$0;

            
            {
                this.this$0 = DynamicMessage.this;
                super();
            }
        }
;
    }

    private void verifyContainingType(Descriptors.FieldDescriptor field)
    {
        if(field.getContainingType() != type)
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        else
            return;
    }

    private void verifyOneofContainingType(Descriptors.OneofDescriptor oneof)
    {
        if(oneof.getContainingType() != type)
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        else
            return;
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

    private final Descriptors.Descriptor type;
    private final FieldSet fields;
    private final Descriptors.FieldDescriptor oneofCases[];
    private final UnknownFieldSet unknownFields;
    private int memoizedSize;




}
