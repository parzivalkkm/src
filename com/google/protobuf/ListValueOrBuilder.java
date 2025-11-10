// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListValueOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, Value, ValueOrBuilder

public interface ListValueOrBuilder
    extends MessageOrBuilder
{

    public abstract List getValuesList();

    public abstract Value getValues(int i);

    public abstract int getValuesCount();

    public abstract List getValuesOrBuilderList();

    public abstract ValueOrBuilder getValuesOrBuilder(int i);
}
