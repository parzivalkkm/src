// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringValueOrBuilder.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString

public interface StringValueOrBuilder
    extends MessageOrBuilder
{

    public abstract String getValue();

    public abstract ByteString getValueBytes();
}
