// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RpcChannel.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            Descriptors, RpcController, Message, RpcCallback

public interface RpcChannel
{

    public abstract void callMethod(Descriptors.MethodDescriptor methoddescriptor, RpcController rpccontroller, Message message, Message message1, RpcCallback rpccallback);
}
