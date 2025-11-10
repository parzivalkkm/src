// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DurationOrBuilder.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder

public interface DurationOrBuilder
    extends MessageOrBuilder
{

    public abstract long getSeconds();

    public abstract int getNanos();
}
