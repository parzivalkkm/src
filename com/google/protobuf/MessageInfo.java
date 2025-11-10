// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageInfo.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            ProtoSyntax, MessageLite

interface MessageInfo
{

    public abstract ProtoSyntax getSyntax();

    public abstract boolean isMessageSetWireFormat();

    public abstract MessageLite getDefaultInstance();
}
