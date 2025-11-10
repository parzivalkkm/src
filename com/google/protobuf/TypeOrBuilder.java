// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString, Field, FieldOrBuilder, 
//            Option, OptionOrBuilder, SourceContext, SourceContextOrBuilder, 
//            Syntax

public interface TypeOrBuilder
    extends MessageOrBuilder
{

    public abstract String getName();

    public abstract ByteString getNameBytes();

    public abstract List getFieldsList();

    public abstract Field getFields(int i);

    public abstract int getFieldsCount();

    public abstract List getFieldsOrBuilderList();

    public abstract FieldOrBuilder getFieldsOrBuilder(int i);

    public abstract List getOneofsList();

    public abstract int getOneofsCount();

    public abstract String getOneofs(int i);

    public abstract ByteString getOneofsBytes(int i);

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
