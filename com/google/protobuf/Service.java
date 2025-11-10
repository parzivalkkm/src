// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Service.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            Descriptors, RpcController, Message, RpcCallback

public interface Service
{

    public abstract Descriptors.ServiceDescriptor getDescriptorForType();

    public abstract void callMethod(Descriptors.MethodDescriptor methoddescriptor, RpcController rpccontroller, Message message, RpcCallback rpccallback);

    public abstract Message getRequestPrototype(Descriptors.MethodDescriptor methoddescriptor);

    public abstract Message getResponsePrototype(Descriptors.MethodDescriptor methoddescriptor);
}
