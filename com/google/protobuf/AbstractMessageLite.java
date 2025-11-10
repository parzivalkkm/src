// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMessageLite.java

package com.google.protobuf;

import java.io.*;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            UninitializedMessageException, MessageLite, ByteString, CodedOutputStream, 
//            Schema, InvalidProtocolBufferException, LazyStringList, PrimitiveNonBoxingCollection, 
//            ExtensionRegistryLite, CodedInputStream, Internal

public abstract class AbstractMessageLite
    implements MessageLite
{
    public static abstract class Builder
        implements MessageLite.Builder
    {
        static final class LimitedInputStream extends FilterInputStream
        {

            public int available()
                throws IOException
            {
                return Math.min(super.available(), limit);
            }

            public int read()
                throws IOException
            {
                if(limit <= 0)
                    return -1;
                int result = super.read();
                if(result >= 0)
                    limit--;
                return result;
            }

            public int read(byte b[], int off, int len)
                throws IOException
            {
                if(limit <= 0)
                    return -1;
                len = Math.min(len, limit);
                int result = super.read(b, off, len);
                if(result >= 0)
                    limit -= result;
                return result;
            }

            public long skip(long n)
                throws IOException
            {
                int result = (int)super.skip(Math.min(n, limit));
                if(result >= 0)
                    limit -= result;
                return (long)result;
            }

            private int limit;

            LimitedInputStream(InputStream in, int limit)
            {
                super(in);
                this.limit = limit;
            }
        }


        public abstract Builder clone();

        public Builder mergeFrom(CodedInputStream input)
            throws IOException
        {
            return mergeFrom(input, ExtensionRegistryLite.getEmptyRegistry());
        }

        public abstract Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException;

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
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e);
            }
        }

        public Builder mergeFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            try
            {
                CodedInputStream input = data.newCodedInput();
                mergeFrom(input, extensionRegistry);
                input.checkLastTagWas(0);
                return this;
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IOException e)
            {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e);
            }
        }

        public Builder mergeFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return mergeFrom(data, 0, data.length);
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
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e);
            }
        }

        public Builder mergeFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return mergeFrom(data, 0, data.length, extensionRegistry);
        }

        public Builder mergeFrom(byte data[], int off, int len, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            try
            {
                CodedInputStream input = CodedInputStream.newInstance(data, off, len);
                mergeFrom(input, extensionRegistry);
                input.checkLastTagWas(0);
                return this;
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IOException e)
            {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e);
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

        public Builder mergeFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            CodedInputStream codedInput = CodedInputStream.newInstance(input);
            mergeFrom(codedInput, extensionRegistry);
            codedInput.checkLastTagWas(0);
            return this;
        }

        public boolean mergeDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            int firstByte = input.read();
            if(firstByte == -1)
            {
                return false;
            } else
            {
                int size = CodedInputStream.readRawVarint32(firstByte, input);
                InputStream limitedInput = new LimitedInputStream(input, size);
                mergeFrom(limitedInput, extensionRegistry);
                return true;
            }
        }

        public boolean mergeDelimitedFrom(InputStream input)
            throws IOException
        {
            return mergeDelimitedFrom(input, ExtensionRegistryLite.getEmptyRegistry());
        }

        public Builder mergeFrom(MessageLite other)
        {
            if(!getDefaultInstanceForType().getClass().isInstance(other))
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            else
                return internalMergeFrom((AbstractMessageLite)other);
        }

        protected abstract Builder internalMergeFrom(AbstractMessageLite abstractmessagelite);

        private String getReadingExceptionMessage(String target)
        {
            return (new StringBuilder()).append("Reading ").append(getClass().getName()).append(" from a ").append(target).append(" threw an IOException (should never happen).").toString();
        }

        private static void addAllCheckingNulls(Iterable values, List list)
        {
            if((list instanceof ArrayList) && (values instanceof Collection))
                ((ArrayList)list).ensureCapacity(list.size() + ((Collection)values).size());
            int begin = list.size();
            Object value;
            for(Iterator iterator = values.iterator(); iterator.hasNext(); list.add(value))
            {
                value = iterator.next();
                if(value == null)
                {
                    String message = (new StringBuilder()).append("Element at index ").append(list.size() - begin).append(" is null.").toString();
                    for(int i = list.size() - 1; i >= begin; i--)
                        list.remove(i);

                    throw new NullPointerException(message);
                }
            }

        }

        protected static UninitializedMessageException newUninitializedMessageException(MessageLite message)
        {
            return new UninitializedMessageException(message);
        }

        /**
         * @deprecated Method addAll is deprecated
         */

        protected static void addAll(Iterable values, Collection list)
        {
            addAll(values, (List)list);
        }

        protected static void addAll(Iterable values, List list)
        {
            Internal.checkNotNull(values);
            if(values instanceof LazyStringList)
            {
                List lazyValues = ((LazyStringList)values).getUnderlyingElements();
                LazyStringList lazyList = (LazyStringList)list;
                int begin = list.size();
                for(Iterator iterator = lazyValues.iterator(); iterator.hasNext();)
                {
                    Object value = iterator.next();
                    if(value == null)
                    {
                        String message = (new StringBuilder()).append("Element at index ").append(lazyList.size() - begin).append(" is null.").toString();
                        for(int i = lazyList.size() - 1; i >= begin; i--)
                            lazyList.remove(i);

                        throw new NullPointerException(message);
                    }
                    if(value instanceof ByteString)
                        lazyList.add((ByteString)value);
                    else
                        lazyList.add((String)value);
                }

            } else
            if(values instanceof PrimitiveNonBoxingCollection)
                list.addAll((Collection)values);
            else
                addAllCheckingNulls(values, list);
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

        public Builder()
        {
        }
    }

    protected static interface InternalOneOfEnum
    {

        public abstract int getNumber();
    }


    public AbstractMessageLite()
    {
        memoizedHashCode = 0;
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
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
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
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    public void writeTo(OutputStream output)
        throws IOException
    {
        int bufferSize = CodedOutputStream.computePreferredBufferSize(getSerializedSize());
        CodedOutputStream codedOutput = CodedOutputStream.newInstance(output, bufferSize);
        writeTo(codedOutput);
        codedOutput.flush();
    }

    public void writeDelimitedTo(OutputStream output)
        throws IOException
    {
        int serialized = getSerializedSize();
        int bufferSize = CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeUInt32SizeNoTag(serialized) + serialized);
        CodedOutputStream codedOutput = CodedOutputStream.newInstance(output, bufferSize);
        codedOutput.writeUInt32NoTag(serialized);
        writeTo(codedOutput);
        codedOutput.flush();
    }

    int getMemoizedSerializedSize()
    {
        throw new UnsupportedOperationException();
    }

    void setMemoizedSerializedSize(int size)
    {
        throw new UnsupportedOperationException();
    }

    int getSerializedSize(Schema schema)
    {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if(memoizedSerializedSize == -1)
        {
            memoizedSerializedSize = schema.getSerializedSize(this);
            setMemoizedSerializedSize(memoizedSerializedSize);
        }
        return memoizedSerializedSize;
    }

    UninitializedMessageException newUninitializedMessageException()
    {
        return new UninitializedMessageException(this);
    }

    private String getSerializingExceptionMessage(String target)
    {
        return (new StringBuilder()).append("Serializing ").append(getClass().getName()).append(" to a ").append(target).append(" threw an IOException (should never happen).").toString();
    }

    protected static void checkByteStringIsUtf8(ByteString byteString)
        throws IllegalArgumentException
    {
        if(!byteString.isValidUtf8())
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        else
            return;
    }

    /**
     * @deprecated Method addAll is deprecated
     */

    protected static void addAll(Iterable values, Collection list)
    {
        Builder.addAll(values, (List)list);
    }

    protected static void addAll(Iterable values, List list)
    {
        Builder.addAll(values, list);
    }

    protected int memoizedHashCode;
}
