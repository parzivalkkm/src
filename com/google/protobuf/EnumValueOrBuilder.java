// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumValueOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString, Option, OptionOrBuilder

public interface EnumValueOrBuilder
    extends MessageOrBuilder
{

    public abstract String getName();

    public abstract ByteString getNameBytes();

    public abstract int getNumber();

    public abstract List getOptionsList();

    public abstract Option getOptions(int i);

    public abstract int getOptionsCount();

    public abstract List getOptionsOrBuilderList();

    public abstract OptionOrBuilder getOptionsOrBuilder(int i);
}
