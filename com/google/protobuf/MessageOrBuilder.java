// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageOrBuilder.java

package com.google.protobuf;

import java.util.List;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            MessageLiteOrBuilder, Descriptors, Message, UnknownFieldSet

public interface MessageOrBuilder
    extends MessageLiteOrBuilder
{

    public abstract Message getDefaultInstanceForType();

    public abstract List findInitializationErrors();

    public abstract String getInitializationErrorString();

    public abstract Descriptors.Descriptor getDescriptorForType();

    public abstract Map getAllFields();

    public abstract boolean hasOneof(Descriptors.OneofDescriptor oneofdescriptor);

    public abstract Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofdescriptor);

    public abstract boolean hasField(Descriptors.FieldDescriptor fielddescriptor);

    public abstract Object getField(Descriptors.FieldDescriptor fielddescriptor);

    public abstract int getRepeatedFieldCount(Descriptors.FieldDescriptor fielddescriptor);

    public abstract Object getRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i);

    public abstract UnknownFieldSet getUnknownFields();
}
