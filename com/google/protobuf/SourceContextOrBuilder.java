// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceContextOrBuilder.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString

public interface SourceContextOrBuilder
    extends MessageOrBuilder
{

    public abstract String getFileName();

    public abstract ByteString getFileNameBytes();
}
