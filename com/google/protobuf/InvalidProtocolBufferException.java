// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidProtocolBufferException.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            MessageLite

public class InvalidProtocolBufferException extends IOException
{
    public static class InvalidWireTypeException extends InvalidProtocolBufferException
    {

        private static final long serialVersionUID = 0x2d92b8a3b8283743L;

        public InvalidWireTypeException(String description)
        {
            super(description);
        }
    }


    public InvalidProtocolBufferException(String description)
    {
        super(description);
        unfinishedMessage = null;
    }

    public InvalidProtocolBufferException(Exception e)
    {
        super(e.getMessage(), e);
        unfinishedMessage = null;
    }

    public InvalidProtocolBufferException(String description, Exception e)
    {
        super(description, e);
        unfinishedMessage = null;
    }

    public InvalidProtocolBufferException(IOException e)
    {
        super(e.getMessage(), e);
        unfinishedMessage = null;
    }

    public InvalidProtocolBufferException(String description, IOException e)
    {
        super(description, e);
        unfinishedMessage = null;
    }

    public InvalidProtocolBufferException setUnfinishedMessage(MessageLite unfinishedMessage)
    {
        this.unfinishedMessage = unfinishedMessage;
        return this;
    }

    public MessageLite getUnfinishedMessage()
    {
        return unfinishedMessage;
    }

    void setThrownFromInputStream()
    {
        wasThrownFromInputStream = true;
    }

    boolean getThrownFromInputStream()
    {
        return wasThrownFromInputStream;
    }

    public IOException unwrapIOException()
    {
        return ((IOException) ((getCause() instanceof IOException) ? (IOException)getCause() : this));
    }

    static InvalidProtocolBufferException truncatedMessage()
    {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static InvalidProtocolBufferException negativeSize()
    {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static InvalidProtocolBufferException malformedVarint()
    {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    static InvalidProtocolBufferException invalidTag()
    {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    static InvalidProtocolBufferException invalidEndTag()
    {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    static InvalidWireTypeException invalidWireType()
    {
        return new InvalidWireTypeException("Protocol message tag had invalid wire type.");
    }

    static InvalidProtocolBufferException recursionLimitExceeded()
    {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    static InvalidProtocolBufferException sizeLimitExceeded()
    {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static InvalidProtocolBufferException parseFailure()
    {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    static InvalidProtocolBufferException invalidUtf8()
    {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    private static final long serialVersionUID = 0xe9924688c2f20054L;
    private MessageLite unfinishedMessage;
    private boolean wasThrownFromInputStream;
}
