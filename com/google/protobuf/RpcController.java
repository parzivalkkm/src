// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RpcController.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            RpcCallback

public interface RpcController
{

    public abstract void reset();

    public abstract boolean failed();

    public abstract String errorText();

    public abstract void startCancel();

    public abstract void setFailed(String s);

    public abstract boolean isCanceled();

    public abstract void notifyOnCancel(RpcCallback rpccallback);
}
