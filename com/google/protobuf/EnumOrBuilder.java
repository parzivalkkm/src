// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString, EnumValue, EnumValueOrBuilder, 
//            Option, OptionOrBuilder, SourceContext, SourceContextOrBuilder, 
//            Syntax

public interface EnumOrBuilder
    extends MessageOrBuilder
{

    public abstract String getName();

    public abstract ByteString getNameBytes();

    public abstract List getEnumvalueList();

    public abstract EnumValue getEnumvalue(int i);

    public abstract int getEnumvalueCount();

    public abstract List getEnumvalueOrBuilderList();

    public abstract EnumValueOrBuilder getEnumvalueOrBuilder(int i);

    public abstract List getOptionsList();

    public abstract Option getOptions(int i);

    public abstract int getOptionsCount();

    public abstract List getOptionsOrBuilderList();

    public abstract OptionOrBuilder getOptionsOrBuilder(int i);

    public abstract boolean hasSourceContext();

    public abstract SourceContext getSourceContext();

    public abstract SourceContextOrBuilder getSourceContextOrBuilder();

    public abstract int getSyntaxValue();

    public abstract Syntax getSyntax();
}
