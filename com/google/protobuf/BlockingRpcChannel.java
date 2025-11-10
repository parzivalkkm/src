// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockingRpcChannel.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            ServiceException, Descriptors, RpcController, Message

public interface BlockingRpcChannel
{

    public abstract Message callBlockingMethod(Descriptors.MethodDescriptor methoddescriptor, RpcController rpccontroller, Message message, Message message1)
        throws ServiceException;
}
