// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtocolMessageEnum.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            Internal, Descriptors

public interface ProtocolMessageEnum
    extends Internal.EnumLite
{

    public abstract int getNumber();

    public abstract Descriptors.EnumValueDescriptor getValueDescriptor();

    public abstract Descriptors.EnumDescriptor getDescriptorForType();
}
