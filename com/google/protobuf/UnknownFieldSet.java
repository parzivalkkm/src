// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownFieldSet.java

package com.google.protobuf;

import java.io.*;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            MessageLite, InvalidProtocolBufferException, TextFormat, ByteString, 
//            CodedOutputStream, Writer, CodedInputStream, Parser, 
//            AbstractParser, ExtensionRegistryLite, WireFormat, ExtensionRegistry, 
//            AbstractMessageLite

public final class UnknownFieldSet
    implements MessageLite
{
    public static final class Parser extends AbstractParser
    {

        public UnknownFieldSet parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = UnknownFieldSet.newBuilder();
            try
            {
                builder.mergeFrom(input);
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

        public Parser()
        {
        }
    }

    public static final class Field
    {
        public static final class Builder
        {

            private static Builder create()
            {
                Builder builder = new Builder();
                return builder;
            }

            public Builder clone()
            {
                Field copy = new Field();
                if(result.varint == null)
                    copy.varint = null;
                else
                    copy.varint = new ArrayList(result.varint);
                if(result.fixed32 == null)
                    copy.fixed32 = null;
                else
                    copy.fixed32 = new ArrayList(result.fixed32);
                if(result.fixed64 == null)
                    copy.fixed64 = null;
                else
                    copy.fixed64 = new ArrayList(result.fixed64);
                if(result.lengthDelimited == null)
                    copy.lengthDelimited = null;
                else
                    copy.lengthDelimited = new ArrayList(result.lengthDelimited);
                if(result.group == null)
                    copy.group = null;
                else
                    copy.group = new ArrayList(result.group);
                Builder clone = new Builder();
                clone.result = copy;
                return clone;
            }

            public Field build()
            {
                Field built = new Field();
                if(result.varint == null)
                    built.varint = Collections.emptyList();
                else
                    built.varint = Collections.unmodifiableList(new ArrayList(result.varint));
                if(result.fixed32 == null)
                    built.fixed32 = Collections.emptyList();
                else
                    built.fixed32 = Collections.unmodifiableList(new ArrayList(result.fixed32));
                if(result.fixed64 == null)
                    built.fixed64 = Collections.emptyList();
                else
                    built.fixed64 = Collections.unmodifiableList(new ArrayList(result.fixed64));
                if(result.lengthDelimited == null)
                    built.lengthDelimited = Collections.emptyList();
                else
                    built.lengthDelimited = Collections.unmodifiableList(new ArrayList(result.lengthDelimited));
                if(result.group == null)
                    built.group = Collections.emptyList();
                else
                    built.group = Collections.unmodifiableList(new ArrayList(result.group));
                return built;
            }

            public Builder clear()
            {
                result = new Field();
                return this;
            }

            public Builder mergeFrom(Field other)
            {
                if(!other.varint.isEmpty())
                {
                    if(result.varint == null)
                        result.varint = new ArrayList();
                    result.varint.addAll(other.varint);
                }
                if(!other.fixed32.isEmpty())
                {
                    if(result.fixed32 == null)
                        result.fixed32 = new ArrayList();
                    result.fixed32.addAll(other.fixed32);
                }
                if(!other.fixed64.isEmpty())
                {
                    if(result.fixed64 == null)
                        result.fixed64 = new ArrayList();
                    result.fixed64.addAll(other.fixed64);
                }
                if(!other.lengthDelimited.isEmpty())
                {
                    if(result.lengthDelimited == null)
                        result.lengthDelimited = new ArrayList();
                    result.lengthDelimited.addAll(other.lengthDelimited);
                }
                if(!other.group.isEmpty())
                {
                    if(result.group == null)
                        result.group = new ArrayList();
                    result.group.addAll(other.group);
                }
                return this;
            }

            public Builder addVarint(long value)
            {
                if(result.varint == null)
                    result.varint = new ArrayList();
                result.varint.add(Long.valueOf(value));
                return this;
            }

            public Builder addFixed32(int value)
            {
                if(result.fixed32 == null)
                    result.fixed32 = new ArrayList();
                result.fixed32.add(Integer.valueOf(value));
                return this;
            }

            public Builder addFixed64(long value)
            {
                if(result.fixed64 == null)
                    result.fixed64 = new ArrayList();
                result.fixed64.add(Long.valueOf(value));
                return this;
            }

            public Builder addLengthDelimited(ByteString value)
            {
                if(result.lengthDelimited == null)
                    result.lengthDelimited = new ArrayList();
                result.lengthDelimited.add(value);
                return this;
            }

            public Builder addGroup(UnknownFieldSet value)
            {
                if(result.group == null)
                    result.group = new ArrayList();
                result.group.add(value);
                return this;
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private Field result;


            private Builder()
            {
                result = new Field();
            }
        }


        public static Builder newBuilder()
        {
            return Builder.create();
        }

        public static Builder newBuilder(Field copyFrom)
        {
            return newBuilder().mergeFrom(copyFrom);
        }

        public static Field getDefaultInstance()
        {
            return fieldDefaultInstance;
        }

        public List getVarintList()
        {
            return varint;
        }

        public List getFixed32List()
        {
            return fixed32;
        }

        public List getFixed64List()
        {
            return fixed64;
        }

        public List getLengthDelimitedList()
        {
            return lengthDelimited;
        }

        public List getGroupList()
        {
            return group;
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(!(other instanceof Field))
                return false;
            else
                return Arrays.equals(getIdentityArray(), ((Field)other).getIdentityArray());
        }

        public int hashCode()
        {
            return Arrays.hashCode(getIdentityArray());
        }

        private Object[] getIdentityArray()
        {
            return (new Object[] {
                varint, fixed32, fixed64, lengthDelimited, group
            });
        }

        public ByteString toByteString(int fieldNumber)
        {
            try
            {
                ByteString.CodedBuilder out = ByteString.newCodedBuilder(getSerializedSize(fieldNumber));
                writeTo(fieldNumber, out.getCodedOutput());
                return out.build();
            }
            catch(IOException e)
            {
                throw new RuntimeException("Serializing to a ByteString should never fail with an IOException", e);
            }
        }

        public void writeTo(int fieldNumber, CodedOutputStream output)
            throws IOException
        {
            long value;
            for(Iterator iterator = varint.iterator(); iterator.hasNext(); output.writeUInt64(fieldNumber, value))
                value = ((Long)iterator.next()).longValue();

            int value;
            for(Iterator iterator1 = fixed32.iterator(); iterator1.hasNext(); output.writeFixed32(fieldNumber, value))
                value = ((Integer)iterator1.next()).intValue();

            long value;
            for(Iterator iterator2 = fixed64.iterator(); iterator2.hasNext(); output.writeFixed64(fieldNumber, value))
                value = ((Long)iterator2.next()).longValue();

            ByteString value;
            for(Iterator iterator3 = lengthDelimited.iterator(); iterator3.hasNext(); output.writeBytes(fieldNumber, value))
                value = (ByteString)iterator3.next();

            UnknownFieldSet value;
            for(Iterator iterator4 = group.iterator(); iterator4.hasNext(); output.writeGroup(fieldNumber, value))
                value = (UnknownFieldSet)iterator4.next();

        }

        public int getSerializedSize(int fieldNumber)
        {
            int result = 0;
            for(Iterator iterator = varint.iterator(); iterator.hasNext();)
            {
                long value = ((Long)iterator.next()).longValue();
                result += CodedOutputStream.computeUInt64Size(fieldNumber, value);
            }

            for(Iterator iterator1 = fixed32.iterator(); iterator1.hasNext();)
            {
                int value = ((Integer)iterator1.next()).intValue();
                result += CodedOutputStream.computeFixed32Size(fieldNumber, value);
            }

            for(Iterator iterator2 = fixed64.iterator(); iterator2.hasNext();)
            {
                long value = ((Long)iterator2.next()).longValue();
                result += CodedOutputStream.computeFixed64Size(fieldNumber, value);
            }

            for(Iterator iterator3 = lengthDelimited.iterator(); iterator3.hasNext();)
            {
                ByteString value = (ByteString)iterator3.next();
                result += CodedOutputStream.computeBytesSize(fieldNumber, value);
            }

            for(Iterator iterator4 = group.iterator(); iterator4.hasNext();)
            {
                UnknownFieldSet value = (UnknownFieldSet)iterator4.next();
                result += CodedOutputStream.computeGroupSize(fieldNumber, value);
            }

            return result;
        }

        public void writeAsMessageSetExtensionTo(int fieldNumber, CodedOutputStream output)
            throws IOException
        {
            ByteString value;
            for(Iterator iterator = lengthDelimited.iterator(); iterator.hasNext(); output.writeRawMessageSetExtension(fieldNumber, value))
                value = (ByteString)iterator.next();

        }

        void writeTo(int fieldNumber, Writer writer)
            throws IOException
        {
            writer.writeInt64List(fieldNumber, varint, false);
            writer.writeFixed32List(fieldNumber, fixed32, false);
            writer.writeFixed64List(fieldNumber, fixed64, false);
            writer.writeBytesList(fieldNumber, lengthDelimited);
            if(writer.fieldOrder() == Writer.FieldOrder.ASCENDING)
            {
                for(int i = 0; i < group.size(); i++)
                {
                    writer.writeStartGroup(fieldNumber);
                    ((UnknownFieldSet)group.get(i)).writeTo(writer);
                    writer.writeEndGroup(fieldNumber);
                }

            } else
            {
                for(int i = group.size() - 1; i >= 0; i--)
                {
                    writer.writeEndGroup(fieldNumber);
                    ((UnknownFieldSet)group.get(i)).writeTo(writer);
                    writer.writeStartGroup(fieldNumber);
                }

            }
        }

        private void writeAsMessageSetExtensionTo(int fieldNumber, Writer writer)
            throws IOException
        {
            if(writer.fieldOrder() == Writer.FieldOrder.DESCENDING)
            {
                for(ListIterator iter = lengthDelimited.listIterator(lengthDelimited.size()); iter.hasPrevious(); writer.writeMessageSetItem(fieldNumber, iter.previous()));
            } else
            {
                ByteString value;
                for(Iterator iterator = lengthDelimited.iterator(); iterator.hasNext(); writer.writeMessageSetItem(fieldNumber, value))
                    value = (ByteString)iterator.next();

            }
        }

        public int getSerializedSizeAsMessageSetExtension(int fieldNumber)
        {
            int result = 0;
            for(Iterator iterator = lengthDelimited.iterator(); iterator.hasNext();)
            {
                ByteString value = (ByteString)iterator.next();
                result += CodedOutputStream.computeRawMessageSetExtensionSize(fieldNumber, value);
            }

            return result;
        }

        private static final Field fieldDefaultInstance = newBuilder().build();
        private List varint;
        private List fixed32;
        private List fixed64;
        private List lengthDelimited;
        private List group;













        private Field()
        {
        }

    }

    public static final class Builder
        implements MessageLite.Builder
    {

        private static Builder create()
        {
            return new Builder();
        }

        private Field.Builder getFieldBuilder(int number)
        {
            if(number == 0)
                return null;
            Field.Builder builder = (Field.Builder)fieldBuilders.get(Integer.valueOf(number));
            if(builder == null)
            {
                builder = Field.newBuilder();
                fieldBuilders.put(Integer.valueOf(number), builder);
            }
            return builder;
        }

        public UnknownFieldSet build()
        {
            UnknownFieldSet result;
            if(fieldBuilders.isEmpty())
            {
                result = UnknownFieldSet.getDefaultInstance();
            } else
            {
                TreeMap fields = new TreeMap();
                java.util.Map.Entry entry;
                for(Iterator iterator = fieldBuilders.entrySet().iterator(); iterator.hasNext(); fields.put(entry.getKey(), ((Field.Builder)entry.getValue()).build()))
                    entry = (java.util.Map.Entry)iterator.next();

                result = new UnknownFieldSet(fields);
            }
            return result;
        }

        public UnknownFieldSet buildPartial()
        {
            return build();
        }

        public Builder clone()
        {
            Builder clone = UnknownFieldSet.newBuilder();
            Integer key;
            Field.Builder value;
            for(Iterator iterator = fieldBuilders.entrySet().iterator(); iterator.hasNext(); clone.fieldBuilders.put(key, value.clone()))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                key = (Integer)entry.getKey();
                value = (Field.Builder)entry.getValue();
            }

            return clone;
        }

        public UnknownFieldSet getDefaultInstanceForType()
        {
            return UnknownFieldSet.getDefaultInstance();
        }

        public Builder clear()
        {
            fieldBuilders = new TreeMap();
            return this;
        }

        public Builder clearField(int number)
        {
            if(number <= 0)
                throw new IllegalArgumentException((new StringBuilder()).append(number).append(" is not a valid field number.").toString());
            if(fieldBuilders.containsKey(Integer.valueOf(number)))
                fieldBuilders.remove(Integer.valueOf(number));
            return this;
        }

        public Builder mergeFrom(UnknownFieldSet other)
        {
            if(other != UnknownFieldSet.getDefaultInstance())
            {
                java.util.Map.Entry entry;
                for(Iterator iterator = other.fields.entrySet().iterator(); iterator.hasNext(); mergeField(((Integer)entry.getKey()).intValue(), (Field)entry.getValue()))
                    entry = (java.util.Map.Entry)iterator.next();

            }
            return this;
        }

        public Builder mergeField(int number, Field field)
        {
            if(number <= 0)
                throw new IllegalArgumentException((new StringBuilder()).append(number).append(" is not a valid field number.").toString());
            if(hasField(number))
                getFieldBuilder(number).mergeFrom(field);
            else
                addField(number, field);
            return this;
        }

        public Builder mergeVarintField(int number, int value)
        {
            if(number <= 0)
            {
                throw new IllegalArgumentException((new StringBuilder()).append(number).append(" is not a valid field number.").toString());
            } else
            {
                getFieldBuilder(number).addVarint(value);
                return this;
            }
        }

        public Builder mergeLengthDelimitedField(int number, ByteString value)
        {
            if(number <= 0)
            {
                throw new IllegalArgumentException((new StringBuilder()).append(number).append(" is not a valid field number.").toString());
            } else
            {
                getFieldBuilder(number).addLengthDelimited(value);
                return this;
            }
        }

        public boolean hasField(int number)
        {
            return fieldBuilders.containsKey(Integer.valueOf(number));
        }

        public Builder addField(int number, Field field)
        {
            if(number <= 0)
            {
                throw new IllegalArgumentException((new StringBuilder()).append(number).append(" is not a valid field number.").toString());
            } else
            {
                fieldBuilders.put(Integer.valueOf(number), Field.newBuilder(field));
                return this;
            }
        }

        public Map asMap()
        {
            TreeMap fields = new TreeMap();
            java.util.Map.Entry entry;
            for(Iterator iterator = fieldBuilders.entrySet().iterator(); iterator.hasNext(); fields.put(entry.getKey(), ((Field.Builder)entry.getValue()).build()))
                entry = (java.util.Map.Entry)iterator.next();

            return Collections.unmodifiableMap(fields);
        }

        public Builder mergeFrom(CodedInputStream input)
            throws IOException
        {
            int tag;
            do
                tag = input.readTag();
            while(tag != 0 && mergeFieldFrom(tag, input));
            return this;
        }

        public boolean mergeFieldFrom(int tag, CodedInputStream input)
            throws IOException
        {
            int number = WireFormat.getTagFieldNumber(tag);
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                getFieldBuilder(number).addVarint(input.readInt64());
                return true;

            case 1: // '\001'
                getFieldBuilder(number).addFixed64(input.readFixed64());
                return true;

            case 2: // '\002'
                getFieldBuilder(number).addLengthDelimited(input.readBytes());
                return true;

            case 3: // '\003'
                Builder subBuilder = UnknownFieldSet.newBuilder();
                input.readGroup(number, subBuilder, ExtensionRegistry.getEmptyRegistry());
                getFieldBuilder(number).addGroup(subBuilder.build());
                return true;

            case 4: // '\004'
                return false;

            case 5: // '\005'
                getFieldBuilder(number).addFixed32(input.readFixed32());
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        public Builder mergeFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            try
            {
                CodedInputStream input = data.newCodedInput();
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IOException e)
            {
                throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e);
            }
        }

        public Builder mergeFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            try
            {
                CodedInputStream input = CodedInputStream.newInstance(data);
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IOException e)
            {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e);
            }
        }

        public Builder mergeFrom(InputStream input)
            throws IOException
        {
            CodedInputStream codedInput = CodedInputStream.newInstance(input);
            mergeFrom(codedInput);
            codedInput.checkLastTagWas(0);
            return this;
        }

        public boolean mergeDelimitedFrom(InputStream input)
            throws IOException
        {
            int firstByte = input.read();
            if(firstByte == -1)
            {
                return false;
            } else
            {
                int size = CodedInputStream.readRawVarint32(firstByte, input);
                InputStream limitedInput = new AbstractMessageLite.Builder.LimitedInputStream(input, size);
                mergeFrom(limitedInput);
                return true;
            }
        }

        public boolean mergeDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return mergeDelimitedFrom(input);
        }

        public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return mergeFrom(input);
        }

        public Builder mergeFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(data);
        }

        public Builder mergeFrom(byte data[], int off, int len)
            throws InvalidProtocolBufferException
        {
            try
            {
                CodedInputStream input = CodedInputStream.newInstance(data, off, len);
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IOException e)
            {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e);
            }
        }

        public Builder mergeFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(data);
        }

        public Builder mergeFrom(byte data[], int off, int len, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(data, off, len);
        }

        public Builder mergeFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return mergeFrom(input);
        }

        public Builder mergeFrom(MessageLite m)
        {
            if(m instanceof UnknownFieldSet)
                return mergeFrom((UnknownFieldSet)m);
            else
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        public boolean isInitialized()
        {
            return true;
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        public volatile MessageLite.Builder mergeFrom(MessageLite messagelite)
        {
            return mergeFrom(messagelite);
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

        private TreeMap fieldBuilders;


        private Builder()
        {
            fieldBuilders = new TreeMap();
        }
    }


    private UnknownFieldSet(TreeMap fields)
    {
        this.fields = fields;
    }

    public static Builder newBuilder()
    {
        return Builder.create();
    }

    public static Builder newBuilder(UnknownFieldSet copyFrom)
    {
        return newBuilder().mergeFrom(copyFrom);
    }

    public static UnknownFieldSet getDefaultInstance()
    {
        return defaultInstance;
    }

    public UnknownFieldSet getDefaultInstanceForType()
    {
        return defaultInstance;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        else
            return (other instanceof UnknownFieldSet) && fields.equals(((UnknownFieldSet)other).fields);
    }

    public int hashCode()
    {
        if(fields.isEmpty())
            return 0;
        else
            return fields.hashCode();
    }

    public Map asMap()
    {
        return (Map)fields.clone();
    }

    public boolean hasField(int number)
    {
        return fields.containsKey(Integer.valueOf(number));
    }

    public Field getField(int number)
    {
        Field result = (Field)fields.get(Integer.valueOf(number));
        return result != null ? result : Field.getDefaultInstance();
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        java.util.Map.Entry entry;
        Field field;
        for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext(); field.writeTo(((Integer)entry.getKey()).intValue(), output))
        {
            entry = (java.util.Map.Entry)iterator.next();
            field = (Field)entry.getValue();
        }

    }

    public String toString()
    {
        return TextFormat.printer().printToString(this);
    }

    public ByteString toByteString()
    {
        try
        {
            ByteString.CodedBuilder out = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(out.getCodedOutput());
            return out.build();
        }
        catch(IOException e)
        {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public byte[] toByteArray()
    {
        try
        {
            byte result[] = new byte[getSerializedSize()];
            CodedOutputStream output = CodedOutputStream.newInstance(result);
            writeTo(output);
            output.checkNoSpaceLeft();
            return result;
        }
        catch(IOException e)
        {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public void writeTo(OutputStream output)
        throws IOException
    {
        CodedOutputStream codedOutput = CodedOutputStream.newInstance(output);
        writeTo(codedOutput);
        codedOutput.flush();
    }

    public void writeDelimitedTo(OutputStream output)
        throws IOException
    {
        CodedOutputStream codedOutput = CodedOutputStream.newInstance(output);
        codedOutput.writeUInt32NoTag(getSerializedSize());
        writeTo(codedOutput);
        codedOutput.flush();
    }

    public int getSerializedSize()
    {
        int result = 0;
        if(!fields.isEmpty())
        {
            for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                result += ((Field)entry.getValue()).getSerializedSize(((Integer)entry.getKey()).intValue());
            }

        }
        return result;
    }

    public void writeAsMessageSetTo(CodedOutputStream output)
        throws IOException
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext(); ((Field)entry.getValue()).writeAsMessageSetExtensionTo(((Integer)entry.getKey()).intValue(), output))
            entry = (java.util.Map.Entry)iterator.next();

    }

    void writeTo(Writer writer)
        throws IOException
    {
        if(writer.fieldOrder() == Writer.FieldOrder.DESCENDING)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = fields.descendingMap().entrySet().iterator(); iterator.hasNext(); ((Field)entry.getValue()).writeTo(((Integer)entry.getKey()).intValue(), writer))
                entry = (java.util.Map.Entry)iterator.next();

        } else
        {
            java.util.Map.Entry entry;
            for(Iterator iterator1 = fields.entrySet().iterator(); iterator1.hasNext(); ((Field)entry.getValue()).writeTo(((Integer)entry.getKey()).intValue(), writer))
                entry = (java.util.Map.Entry)iterator1.next();

        }
    }

    void writeAsMessageSetTo(Writer writer)
        throws IOException
    {
        if(writer.fieldOrder() == Writer.FieldOrder.DESCENDING)
        {
            java.util.Map.Entry entry;
            for(Iterator iterator = fields.descendingMap().entrySet().iterator(); iterator.hasNext(); ((Field)entry.getValue()).writeAsMessageSetExtensionTo(((Integer)entry.getKey()).intValue(), writer))
                entry = (java.util.Map.Entry)iterator.next();

        } else
        {
            java.util.Map.Entry entry;
            for(Iterator iterator1 = fields.entrySet().iterator(); iterator1.hasNext(); ((Field)entry.getValue()).writeAsMessageSetExtensionTo(((Integer)entry.getKey()).intValue(), writer))
                entry = (java.util.Map.Entry)iterator1.next();

        }
    }

    public int getSerializedSizeAsMessageSet()
    {
        int result = 0;
        for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            result += ((Field)entry.getValue()).getSerializedSizeAsMessageSetExtension(((Integer)entry.getKey()).intValue());
        }

        return result;
    }

    public boolean isInitialized()
    {
        return true;
    }

    public static UnknownFieldSet parseFrom(CodedInputStream input)
        throws IOException
    {
        return newBuilder().mergeFrom(input).build();
    }

    public static UnknownFieldSet parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return newBuilder().mergeFrom(data).build();
    }

    public static UnknownFieldSet parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return newBuilder().mergeFrom(data).build();
    }

    public static UnknownFieldSet parseFrom(InputStream input)
        throws IOException
    {
        return newBuilder().mergeFrom(input).build();
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public Builder toBuilder()
    {
        return newBuilder().mergeFrom(this);
    }

    public final Parser getParserForType()
    {
        return PARSER;
    }

    public volatile MessageLite.Builder toBuilder()
    {
        return toBuilder();
    }

    public volatile MessageLite.Builder newBuilderForType()
    {
        return newBuilderForType();
    }

    public volatile com.google.protobuf.Parser getParserForType()
    {
        return getParserForType();
    }

    public volatile MessageLite getDefaultInstanceForType()
    {
        return getDefaultInstanceForType();
    }


    private final TreeMap fields;
    private static final UnknownFieldSet defaultInstance = new UnknownFieldSet(new TreeMap());
    private static final Parser PARSER = new Parser();


}
