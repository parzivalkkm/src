// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockingService.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            ServiceException, Descriptors, RpcController, Message

public interface BlockingService
{

    public abstract Descriptors.ServiceDescriptor getDescriptorForType();

    public abstract Message callBlockingMethod(Descriptors.MethodDescriptor methoddescriptor, RpcController rpccontroller, Message message)
        throws ServiceException;

    public abstract Message getRequestPrototype(Descriptors.MethodDescriptor methoddescriptor);

    public abstract Message getResponsePrototype(Descriptors.MethodDescriptor methoddescriptor);
}
