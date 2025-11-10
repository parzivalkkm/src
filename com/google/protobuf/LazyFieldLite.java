// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyFieldLite.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            InvalidProtocolBufferException, MessageLite, ByteString, CodedInputStream, 
//            Writer, Parser, ExtensionRegistryLite

public class LazyFieldLite
{

    public LazyFieldLite(ExtensionRegistryLite extensionRegistry, ByteString bytes)
    {
        checkArguments(extensionRegistry, bytes);
        this.extensionRegistry = extensionRegistry;
        delayedBytes = bytes;
    }

    public LazyFieldLite()
    {
    }

    public static LazyFieldLite fromValue(MessageLite value)
    {
        LazyFieldLite lf = new LazyFieldLite();
        lf.setValue(value);
        return lf;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof LazyFieldLite))
            return false;
        LazyFieldLite other = (LazyFieldLite)o;
        MessageLite value1 = value;
        MessageLite value2 = other.value;
        if(value1 == null && value2 == null)
            return toByteString().equals(other.toByteString());
        if(value1 != null && value2 != null)
            return value1.equals(value2);
        if(value1 != null)
            return value1.equals(other.getValue(value1.getDefaultInstanceForType()));
        else
            return getValue(value2.getDefaultInstanceForType()).equals(value2);
    }

    public int hashCode()
    {
        return 1;
    }

    public boolean containsDefaultInstance()
    {
        return memoizedBytes == ByteString.EMPTY || value == null && (delayedBytes == null || delayedBytes == ByteString.EMPTY);
    }

    public void clear()
    {
        delayedBytes = null;
        value = null;
        memoizedBytes = null;
    }

    public void set(LazyFieldLite other)
    {
        delayedBytes = other.delayedBytes;
        value = other.value;
        memoizedBytes = other.memoizedBytes;
        if(other.extensionRegistry != null)
            extensionRegistry = other.extensionRegistry;
    }

    public MessageLite getValue(MessageLite defaultInstance)
    {
        ensureInitialized(defaultInstance);
        return value;
    }

    public MessageLite setValue(MessageLite value)
    {
        MessageLite originalValue = this.value;
        delayedBytes = null;
        memoizedBytes = null;
        this.value = value;
        return originalValue;
    }

    public void merge(LazyFieldLite other)
    {
        if(other.containsDefaultInstance())
            return;
        if(containsDefaultInstance())
        {
            set(other);
            return;
        }
        if(extensionRegistry == null)
            extensionRegistry = other.extensionRegistry;
        if(delayedBytes != null && other.delayedBytes != null)
        {
            delayedBytes = delayedBytes.concat(other.delayedBytes);
            return;
        }
        if(value == null && other.value != null)
        {
            setValue(mergeValueAndBytes(other.value, delayedBytes, extensionRegistry));
            return;
        }
        if(value != null && other.value == null)
        {
            setValue(mergeValueAndBytes(value, other.delayedBytes, other.extensionRegistry));
            return;
        } else
        {
            setValue(value.toBuilder().mergeFrom(other.value).build());
            return;
        }
    }

    public void mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        if(containsDefaultInstance())
        {
            setByteString(input.readBytes(), extensionRegistry);
            return;
        }
        if(this.extensionRegistry == null)
            this.extensionRegistry = extensionRegistry;
        if(delayedBytes != null)
        {
            setByteString(delayedBytes.concat(input.readBytes()), this.extensionRegistry);
            return;
        }
        try
        {
            setValue(value.toBuilder().mergeFrom(input, extensionRegistry).build());
        }
        catch(InvalidProtocolBufferException invalidprotocolbufferexception) { }
    }

    private static MessageLite mergeValueAndBytes(MessageLite value, ByteString otherBytes, ExtensionRegistryLite extensionRegistry)
    {
        try
        {
            return value.toBuilder().mergeFrom(otherBytes, extensionRegistry).build();
        }
        catch(InvalidProtocolBufferException e)
        {
            return value;
        }
    }

    public void setByteString(ByteString bytes, ExtensionRegistryLite extensionRegistry)
    {
        checkArguments(extensionRegistry, bytes);
        delayedBytes = bytes;
        this.extensionRegistry = extensionRegistry;
        value = null;
        memoizedBytes = null;
    }

    public int getSerializedSize()
    {
        if(memoizedBytes != null)
            return memoizedBytes.size();
        if(delayedBytes != null)
            return delayedBytes.size();
        if(value != null)
            return value.getSerializedSize();
        else
            return 0;
    }

    public ByteString toByteString()
    {
        if(memoizedBytes != null)
            return memoizedBytes;
        if(delayedBytes != null)
            return delayedBytes;
        LazyFieldLite lazyfieldlite = this;
        JVM INSTR monitorenter ;
        if(memoizedBytes != null)
            return memoizedBytes;
        if(value == null)
            memoizedBytes = ByteString.EMPTY;
        else
            memoizedBytes = value.toByteString();
        memoizedBytes;
        lazyfieldlite;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    void writeTo(Writer writer, int fieldNumber)
        throws IOException
    {
        if(memoizedBytes != null)
            writer.writeBytes(fieldNumber, memoizedBytes);
        else
        if(delayedBytes != null)
            writer.writeBytes(fieldNumber, delayedBytes);
        else
        if(value != null)
            writer.writeMessage(fieldNumber, value);
        else
            writer.writeBytes(fieldNumber, ByteString.EMPTY);
    }

    protected void ensureInitialized(MessageLite defaultInstance)
    {
label0:
        {
            if(value != null)
                return;
            synchronized(this)
            {
                if(value == null)
                    break label0;
            }
            return;
        }
        try
        {
            if(delayedBytes != null)
            {
                MessageLite parsedValue = (MessageLite)defaultInstance.getParserForType().parseFrom(delayedBytes, extensionRegistry);
                value = parsedValue;
                memoizedBytes = delayedBytes;
            } else
            {
                value = defaultInstance;
                memoizedBytes = ByteString.EMPTY;
            }
        }
        catch(InvalidProtocolBufferException e)
        {
            value = defaultInstance;
            memoizedBytes = ByteString.EMPTY;
        }
        lazyfieldlite;
        JVM INSTR monitorexit ;
          goto _L1
        exception;
        throw exception;
_L1:
    }

    private static void checkArguments(ExtensionRegistryLite extensionRegistry, ByteString bytes)
    {
        if(extensionRegistry == null)
            throw new NullPointerException("found null ExtensionRegistry");
        if(bytes == null)
            throw new NullPointerException("found null ByteString");
        else
            return;
    }

    private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();
    private ByteString delayedBytes;
    private ExtensionRegistryLite extensionRegistry;
    protected volatile MessageLite value;
    private volatile ByteString memoizedBytes;

}
