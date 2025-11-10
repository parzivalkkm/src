// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMessage.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractMessageLite, Message, ByteString, MessageReflection, 
//            TextFormat, UnknownFieldSet, Descriptors, MapFieldLite, 
//            Internal, CodedOutputStream, UninitializedMessageException, InvalidProtocolBufferException, 
//            ExtensionRegistry, CodedInputStream, MessageLite, ExtensionRegistryLite

public abstract class AbstractMessage extends AbstractMessageLite
    implements Message
{
    public static abstract class Builder extends AbstractMessageLite.Builder
        implements Message.Builder
    {

        public Builder clone()
        {
            throw new UnsupportedOperationException("clone() should be implemented in subclasses.");
        }

        public boolean hasOneof(Descriptors.OneofDescriptor oneof)
        {
            throw new UnsupportedOperationException("hasOneof() is not implemented.");
        }

        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
        {
            throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
        }

        public Builder clearOneof(Descriptors.OneofDescriptor oneof)
        {
            throw new UnsupportedOperationException("clearOneof() is not implemented.");
        }

        public Builder clear()
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = getAllFields().entrySet().iterator(); iterator.hasNext(); clearField((Descriptors.FieldDescriptor)entry.getKey()))
                entry = (java.util.Map.Entry)iterator.next();

            return this;
        }

        public List findInitializationErrors()
        {
            return MessageReflection.findMissingFields(this);
        }

        public String getInitializationErrorString()
        {
            return MessageReflection.delimitWithCommas(findInitializationErrors());
        }

        protected Builder internalMergeFrom(AbstractMessageLite other)
        {
            return mergeFrom((Message)other);
        }

        public Builder mergeFrom(Message other)
        {
            return mergeFrom(other, other.getAllFields());
        }

        Builder mergeFrom(Message other, Map allFields)
        {
            if(other.getDescriptorForType() != getDescriptorForType())
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            for(Iterator iterator = allFields.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)entry.getKey();
                if(field.isRepeated())
                {
                    Iterator iterator1 = ((List)entry.getValue()).iterator();
                    while(iterator1.hasNext()) 
                    {
                        Object element = iterator1.next();
                        addRepeatedField(field, element);
                    }
                } else
                if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                {
                    Message existingValue = (Message)getField(field);
                    if(existingValue == existingValue.getDefaultInstanceForType())
                        setField(field, entry.getValue());
                    else
                        setField(field, existingValue.newBuilderForType().mergeFrom(existingValue).mergeFrom((Message)entry.getValue()).build());
                } else
                {
                    setField(field, entry.getValue());
                }
            }

            mergeUnknownFields(other.getUnknownFields());
            return this;
        }

        public Builder mergeFrom(CodedInputStream input)
            throws IOException
        {
            return mergeFrom(input, ((ExtensionRegistryLite) (ExtensionRegistry.getEmptyRegistry())));
        }

        public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            boolean discardUnknown = input.shouldDiscardUnknownFields();
            UnknownFieldSet.Builder unknownFields = discardUnknown ? null : getUnknownFieldSetBuilder();
            MessageReflection.mergeMessageFrom(this, unknownFields, input, extensionRegistry);
            if(unknownFields != null)
                setUnknownFieldSetBuilder(unknownFields);
            return this;
        }

        protected UnknownFieldSet.Builder getUnknownFieldSetBuilder()
        {
            return UnknownFieldSet.newBuilder(getUnknownFields());
        }

        protected void setUnknownFieldSetBuilder(UnknownFieldSet.Builder builder)
        {
            setUnknownFields(builder.build());
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFields)
        {
            setUnknownFields(UnknownFieldSet.newBuilder(getUnknownFields()).mergeFrom(unknownFields).build());
            return this;
        }

        public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor field)
        {
            throw new UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
        }

        public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor field, int index)
        {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
        }

        public String toString()
        {
            return TextFormat.printer().printToString(this);
        }

        protected static UninitializedMessageException newUninitializedMessageException(Message message)
        {
            return new UninitializedMessageException(MessageReflection.findMissingFields(message));
        }

        void markClean()
        {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        void dispose()
        {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        public Builder mergeFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (Builder)super.mergeFrom(data);
        }

        public Builder mergeFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Builder)super.mergeFrom(data, extensionRegistry);
        }

        public Builder mergeFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (Builder)super.mergeFrom(data);
        }

        public Builder mergeFrom(byte data[], int off, int len)
            throws InvalidProtocolBufferException
        {
            return (Builder)super.mergeFrom(data, off, len);
        }

        public Builder mergeFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Builder)super.mergeFrom(data, extensionRegistry);
        }

        public Builder mergeFrom(byte data[], int off, int len, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Builder)super.mergeFrom(data, off, len, extensionRegistry);
        }

        public Builder mergeFrom(InputStream input)
            throws IOException
        {
            return (Builder)super.mergeFrom(input);
        }

        public Builder mergeFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Builder)super.mergeFrom(input, extensionRegistry);
        }

        protected volatile AbstractMessageLite.Builder internalMergeFrom(AbstractMessageLite abstractmessagelite)
        {
            return internalMergeFrom(abstractmessagelite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(inputstream, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(InputStream inputstream)
            throws IOException
        {
            return mergeFrom(inputstream);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(byte abyte0[], ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(byte abyte0[])
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(ByteString bytestring, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(bytestring, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(ByteString bytestring)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(bytestring);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream)
            throws IOException
        {
            return mergeFrom(codedinputstream);
        }

        public volatile AbstractMessageLite.Builder clone()
        {
            return clone();
        }

        public volatile MessageLite.Builder mergeFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(inputstream, extensionregistrylite);
        }

        public volatile MessageLite.Builder mergeFrom(InputStream inputstream)
            throws IOException
        {
            return mergeFrom(inputstream);
        }

        public volatile MessageLite.Builder mergeFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile MessageLite.Builder mergeFrom(byte abyte0[], ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, extensionregistrylite);
        }

        public volatile MessageLite.Builder mergeFrom(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j);
        }

        public volatile MessageLite.Builder mergeFrom(byte abyte0[])
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0);
        }

        public volatile MessageLite.Builder mergeFrom(ByteString bytestring, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(bytestring, extensionregistrylite);
        }

        public volatile MessageLite.Builder mergeFrom(ByteString bytestring)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(bytestring);
        }

        public volatile MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile MessageLite.Builder mergeFrom(CodedInputStream codedinputstream)
            throws IOException
        {
            return mergeFrom(codedinputstream);
        }

        public volatile MessageLite.Builder clone()
        {
            return clone();
        }

        public volatile MessageLite.Builder clear()
        {
            return clear();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        public volatile Message.Builder mergeFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(inputstream, extensionregistrylite);
        }

        public volatile Message.Builder mergeFrom(InputStream inputstream)
            throws IOException
        {
            return mergeFrom(inputstream);
        }

        public volatile Message.Builder mergeFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j, extensionregistrylite);
        }

        public volatile Message.Builder mergeFrom(byte abyte0[], ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, extensionregistrylite);
        }

        public volatile Message.Builder mergeFrom(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0, i, j);
        }

        public volatile Message.Builder mergeFrom(byte abyte0[])
            throws InvalidProtocolBufferException
        {
            return mergeFrom(abyte0);
        }

        public volatile Message.Builder mergeFrom(ByteString bytestring, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(bytestring, extensionregistrylite);
        }

        public volatile Message.Builder mergeFrom(ByteString bytestring)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(bytestring);
        }

        public volatile Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile Message.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile Message.Builder mergeFrom(CodedInputStream codedinputstream)
            throws IOException
        {
            return mergeFrom(codedinputstream);
        }

        public volatile Message.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder mergeFrom(Message message)
        {
            return mergeFrom(message);
        }

        public volatile Message.Builder clear()
        {
            return clear();
        }

        public Builder()
        {
        }
    }

    protected static interface BuilderParent
    {

        public abstract void markDirty();
    }


    public AbstractMessage()
    {
        memoizedSize = -1;
    }

    public boolean isInitialized()
    {
        return MessageReflection.isInitialized(this);
    }

    protected Message.Builder newBuilderForType(BuilderParent parent)
    {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    public List findInitializationErrors()
    {
        return MessageReflection.findMissingFields(this);
    }

    public String getInitializationErrorString()
    {
        return MessageReflection.delimitWithCommas(findInitializationErrors());
    }

    public boolean hasOneof(Descriptors.OneofDescriptor oneof)
    {
        throw new UnsupportedOperationException("hasOneof() is not implemented.");
    }

    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
    {
        throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
    }

    public final String toString()
    {
        return TextFormat.printer().printToString(this);
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        MessageReflection.writeMessageTo(this, getAllFields(), output, false);
    }

    int getMemoizedSerializedSize()
    {
        return memoizedSize;
    }

    void setMemoizedSerializedSize(int size)
    {
        memoizedSize = size;
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
        {
            return size;
        } else
        {
            memoizedSize = MessageReflection.getSerializedSize(this, getAllFields());
            return memoizedSize;
        }
    }

    public boolean equals(Object other)
    {
        if(other == this)
            return true;
        if(!(other instanceof Message))
            return false;
        Message otherMessage = (Message)other;
        if(getDescriptorForType() != otherMessage.getDescriptorForType())
            return false;
        else
            return compareFields(getAllFields(), otherMessage.getAllFields()) && getUnknownFields().equals(otherMessage.getUnknownFields());
    }

    public int hashCode()
    {
        int hash = memoizedHashCode;
        if(hash == 0)
        {
            hash = 41;
            hash = 19 * hash + getDescriptorForType().hashCode();
            hash = hashFields(hash, getAllFields());
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
        }
        return hash;
    }

    private static ByteString toByteString(Object value)
    {
        if(value instanceof byte[])
            return ByteString.copyFrom((byte[])(byte[])value);
        else
            return (ByteString)value;
    }

    private static boolean compareBytes(Object a, Object b)
    {
        if((a instanceof byte[]) && (b instanceof byte[]))
            return Arrays.equals((byte[])(byte[])a, (byte[])(byte[])b);
        else
            return toByteString(a).equals(toByteString(b));
    }

    private static Map convertMapEntryListToMap(List list)
    {
        if(list.isEmpty())
            return Collections.emptyMap();
        Map result = new HashMap();
        Iterator iterator = list.iterator();
        Message entry = (Message)iterator.next();
        Descriptors.Descriptor descriptor = entry.getDescriptorForType();
        Descriptors.FieldDescriptor key = descriptor.findFieldByName("key");
        Descriptors.FieldDescriptor value = descriptor.findFieldByName("value");
        Object fieldValue = entry.getField(value);
        if(fieldValue instanceof Descriptors.EnumValueDescriptor)
            fieldValue = Integer.valueOf(((Descriptors.EnumValueDescriptor)fieldValue).getNumber());
        result.put(entry.getField(key), fieldValue);
        for(; iterator.hasNext(); result.put(entry.getField(key), fieldValue))
        {
            entry = (Message)iterator.next();
            fieldValue = entry.getField(value);
            if(fieldValue instanceof Descriptors.EnumValueDescriptor)
                fieldValue = Integer.valueOf(((Descriptors.EnumValueDescriptor)fieldValue).getNumber());
        }

        return result;
    }

    private static boolean compareMapField(Object a, Object b)
    {
        Map ma = convertMapEntryListToMap((List)a);
        Map mb = convertMapEntryListToMap((List)b);
        return MapFieldLite.equals(ma, mb);
    }

    static boolean compareFields(Map a, Map b)
    {
label0:
        {
            if(a.size() != b.size())
                return false;
            Iterator iterator = a.keySet().iterator();
            Object value1;
            Object value2;
label1:
            do
            {
                do
                {
                    Descriptors.FieldDescriptor descriptor;
label2:
                    {
label3:
                        do
                            do
                            {
                                if(!iterator.hasNext())
                                    break label0;
                                descriptor = (Descriptors.FieldDescriptor)iterator.next();
                                if(!b.containsKey(descriptor))
                                    return false;
                                value1 = a.get(descriptor);
                                value2 = b.get(descriptor);
                                if(descriptor.getType() != Descriptors.FieldDescriptor.Type.BYTES)
                                    break label2;
                                if(!descriptor.isRepeated())
                                    continue label3;
                                List list1 = (List)value1;
                                List list2 = (List)value2;
                                if(list1.size() != list2.size())
                                    return false;
                                int i = 0;
                                while(i < list1.size()) 
                                {
                                    if(!compareBytes(list1.get(i), list2.get(i)))
                                        return false;
                                    i++;
                                }
                            } while(true);
                        while(compareBytes(value1, value2));
                        return false;
                    }
                    if(!descriptor.isMapField())
                        continue label1;
                } while(compareMapField(value1, value2));
                return false;
            } while(value1.equals(value2));
            return false;
        }
        return true;
    }

    private static int hashMapField(Object value)
    {
        return MapFieldLite.calculateHashCodeForMap(convertMapEntryListToMap((List)value));
    }

    protected static int hashFields(int hash, Map map)
    {
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)entry.getKey();
            Object value = entry.getValue();
            hash = 37 * hash + field.getNumber();
            if(field.isMapField())
                hash = 53 * hash + hashMapField(value);
            else
            if(field.getType() != Descriptors.FieldDescriptor.Type.ENUM)
                hash = 53 * hash + value.hashCode();
            else
            if(field.isRepeated())
            {
                List list = (List)value;
                hash = 53 * hash + Internal.hashEnumList(list);
            } else
            {
                hash = 53 * hash + Internal.hashEnum((Internal.EnumLite)value);
            }
        }

        return hash;
    }

    UninitializedMessageException newUninitializedMessageException()
    {
        return Builder.newUninitializedMessageException(this);
    }

    /**
     * @deprecated Method hashLong is deprecated
     */

    protected static int hashLong(long n)
    {
        return (int)(n ^ n >>> 32);
    }

    /**
     * @deprecated Method hashBoolean is deprecated
     */

    protected static int hashBoolean(boolean b)
    {
        return b ? 1231 : '\u04D5';
    }

    /**
     * @deprecated Method hashEnum is deprecated
     */

    protected static int hashEnum(Internal.EnumLite e)
    {
        return e.getNumber();
    }

    /**
     * @deprecated Method hashEnumList is deprecated
     */

    protected static int hashEnumList(List list)
    {
        int hash = 1;
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            Internal.EnumLite e = (Internal.EnumLite)iterator.next();
            hash = 31 * hash + hashEnum(e);
        }

        return hash;
    }

    protected int memoizedSize;
}
