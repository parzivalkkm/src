// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractParser.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            AbstractMessageLite, UninitializedMessageException, MessageLite, InvalidProtocolBufferException, 
//            Parser, ByteString, ExtensionRegistryLite, CodedInputStream

public abstract class AbstractParser
    implements Parser
{

    public AbstractParser()
    {
    }

    private UninitializedMessageException newUninitializedMessageException(MessageLite message)
    {
        if(message instanceof AbstractMessageLite)
            return ((AbstractMessageLite)message).newUninitializedMessageException();
        else
            return new UninitializedMessageException(message);
    }

    private MessageLite checkMessageInitialized(MessageLite message)
        throws InvalidProtocolBufferException
    {
        if(message != null && !message.isInitialized())
            throw newUninitializedMessageException(message).asInvalidProtocolBufferException().setUnfinishedMessage(message);
        else
            return message;
    }

    public MessageLite parsePartialFrom(CodedInputStream input)
        throws InvalidProtocolBufferException
    {
        return (MessageLite)parsePartialFrom(input, EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized((MessageLite)parsePartialFrom(input, extensionRegistry));
    }

    public MessageLite parseFrom(CodedInputStream input)
        throws InvalidProtocolBufferException
    {
        return parseFrom(input, EMPTY_REGISTRY);
    }

    public MessageLite parsePartialFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        try
        {
            CodedInputStream input = data.newCodedInput();
            MessageLite message = (MessageLite)parsePartialFrom(input, extensionRegistry);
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
        catch(InvalidProtocolBufferException e)
        {
            throw e;
        }
    }

    public MessageLite parsePartialFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(data, EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(data, extensionRegistry));
    }

    public MessageLite parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return parseFrom(data, EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        MessageLite message;
        try
        {
            CodedInputStream input = CodedInputStream.newInstance(data);
            message = (MessageLite)parsePartialFrom(input, extensionRegistry);
            try
            {
                input.checkLastTagWas(0);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(message);
            }
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e;
        }
        return checkMessageInitialized(message);
    }

    public MessageLite parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return parseFrom(data, EMPTY_REGISTRY);
    }

    public MessageLite parsePartialFrom(byte data[], int off, int len, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        try
        {
            CodedInputStream input = CodedInputStream.newInstance(data, off, len);
            MessageLite message = (MessageLite)parsePartialFrom(input, extensionRegistry);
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
        catch(InvalidProtocolBufferException e)
        {
            throw e;
        }
    }

    public MessageLite parsePartialFrom(byte data[], int off, int len)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(data, off, len, EMPTY_REGISTRY);
    }

    public MessageLite parsePartialFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(data, 0, data.length, extensionRegistry);
    }

    public MessageLite parsePartialFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(data, 0, data.length, EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(byte data[], int off, int len, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(data, off, len, extensionRegistry));
    }

    public MessageLite parseFrom(byte data[], int off, int len)
        throws InvalidProtocolBufferException
    {
        return parseFrom(data, off, len, EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return parseFrom(data, 0, data.length, extensionRegistry);
    }

    public MessageLite parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return parseFrom(data, EMPTY_REGISTRY);
    }

    public MessageLite parsePartialFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        CodedInputStream codedInput = CodedInputStream.newInstance(input);
        MessageLite message = (MessageLite)parsePartialFrom(codedInput, extensionRegistry);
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

    public MessageLite parsePartialFrom(InputStream input)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(input, EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialFrom(input, extensionRegistry));
    }

    public MessageLite parseFrom(InputStream input)
        throws InvalidProtocolBufferException
    {
        return parseFrom(input, EMPTY_REGISTRY);
    }

    public MessageLite parsePartialDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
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
        catch(IOException e)
        {
            throw new InvalidProtocolBufferException(e);
        }
        size = CodedInputStream.readRawVarint32(firstByte, input);
        InputStream limitedInput = new AbstractMessageLite.Builder.LimitedInputStream(input, size);
        return parsePartialFrom(limitedInput, extensionRegistry);
    }

    public MessageLite parsePartialDelimitedFrom(InputStream input)
        throws InvalidProtocolBufferException
    {
        return parsePartialDelimitedFrom(input, EMPTY_REGISTRY);
    }

    public MessageLite parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return checkMessageInitialized(parsePartialDelimitedFrom(input, extensionRegistry));
    }

    public MessageLite parseDelimitedFrom(InputStream input)
        throws InvalidProtocolBufferException
    {
        return parseDelimitedFrom(input, EMPTY_REGISTRY);
    }

    public volatile Object parsePartialDelimitedFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parsePartialDelimitedFrom(inputstream, extensionregistrylite);
    }

    public volatile Object parsePartialDelimitedFrom(InputStream inputstream)
        throws InvalidProtocolBufferException
    {
        return parsePartialDelimitedFrom(inputstream);
    }

    public volatile Object parseDelimitedFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseDelimitedFrom(inputstream, extensionregistrylite);
    }

    public volatile Object parseDelimitedFrom(InputStream inputstream)
        throws InvalidProtocolBufferException
    {
        return parseDelimitedFrom(inputstream);
    }

    public volatile Object parsePartialFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(inputstream, extensionregistrylite);
    }

    public volatile Object parsePartialFrom(InputStream inputstream)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(inputstream);
    }

    public volatile Object parseFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseFrom(inputstream, extensionregistrylite);
    }

    public volatile Object parseFrom(InputStream inputstream)
        throws InvalidProtocolBufferException
    {
        return parseFrom(inputstream);
    }

    public volatile Object parsePartialFrom(byte abyte0[], ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(abyte0, extensionregistrylite);
    }

    public volatile Object parsePartialFrom(byte abyte0[])
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(abyte0);
    }

    public volatile Object parsePartialFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(abyte0, i, j, extensionregistrylite);
    }

    public volatile Object parsePartialFrom(byte abyte0[], int i, int j)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(abyte0, i, j);
    }

    public volatile Object parseFrom(byte abyte0[], ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseFrom(abyte0, extensionregistrylite);
    }

    public volatile Object parseFrom(byte abyte0[])
        throws InvalidProtocolBufferException
    {
        return parseFrom(abyte0);
    }

    public volatile Object parseFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseFrom(abyte0, i, j, extensionregistrylite);
    }

    public volatile Object parseFrom(byte abyte0[], int i, int j)
        throws InvalidProtocolBufferException
    {
        return parseFrom(abyte0, i, j);
    }

    public volatile Object parsePartialFrom(ByteString bytestring, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(bytestring, extensionregistrylite);
    }

    public volatile Object parsePartialFrom(ByteString bytestring)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(bytestring);
    }

    public volatile Object parseFrom(ByteString bytestring, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseFrom(bytestring, extensionregistrylite);
    }

    public volatile Object parseFrom(ByteString bytestring)
        throws InvalidProtocolBufferException
    {
        return parseFrom(bytestring);
    }

    public volatile Object parseFrom(ByteBuffer bytebuffer, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseFrom(bytebuffer, extensionregistrylite);
    }

    public volatile Object parseFrom(ByteBuffer bytebuffer)
        throws InvalidProtocolBufferException
    {
        return parseFrom(bytebuffer);
    }

    public volatile Object parsePartialFrom(CodedInputStream codedinputstream)
        throws InvalidProtocolBufferException
    {
        return parsePartialFrom(codedinputstream);
    }

    public volatile Object parseFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
        throws InvalidProtocolBufferException
    {
        return parseFrom(codedinputstream, extensionregistrylite);
    }

    public volatile Object parseFrom(CodedInputStream codedinputstream)
        throws InvalidProtocolBufferException
    {
        return parseFrom(codedinputstream);
    }

    private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();

}
