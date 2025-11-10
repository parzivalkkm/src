// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString, Option, OptionOrBuilder, 
//            Syntax

public interface MethodOrBuilder
    extends MessageOrBuilder
{

    public abstract String getName();

    public abstract ByteString getNameBytes();

    public abstract String getRequestTypeUrl();

    public abstract ByteString getRequestTypeUrlBytes();

    public abstract boolean getRequestStreaming();

    public abstract String getResponseTypeUrl();

    public abstract ByteString getResponseTypeUrlBytes();

    public abstract boolean getResponseStreaming();

    public abstract List getOptionsList();

    public abstract Option getOptions(int i);

    public abstract int getOptionsCount();

    public abstract List getOptionsOrBuilderList();

    public abstract OptionOrBuilder getOptionsOrBuilder(int i);

    public abstract int getSyntaxValue();

    public abstract Syntax getSyntax();
}
