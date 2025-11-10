// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeByteOperations.java

package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            ByteString, ByteOutput

public final class UnsafeByteOperations
{

    private UnsafeByteOperations()
    {
    }

    public static ByteString unsafeWrap(byte buffer[])
    {
        return ByteString.wrap(buffer);
    }

    public static ByteString unsafeWrap(byte buffer[], int offset, int length)
    {
        return ByteString.wrap(buffer, offset, length);
    }

    public static ByteString unsafeWrap(ByteBuffer buffer)
    {
        return ByteString.wrap(buffer);
    }

    public static void unsafeWriteTo(ByteString bytes, ByteOutput output)
        throws IOException
    {
        bytes.writeTo(output);
    }
}
