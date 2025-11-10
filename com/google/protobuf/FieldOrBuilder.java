// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, Field, ByteString, Option, 
//            OptionOrBuilder

public interface FieldOrBuilder
    extends MessageOrBuilder
{

    public abstract int getKindValue();

    public abstract Field.Kind getKind();

    public abstract int getCardinalityValue();

    public abstract Field.Cardinality getCardinality();

    public abstract int getNumber();

    public abstract String getName();

    public abstract ByteString getNameBytes();

    public abstract String getTypeUrl();

    public abstract ByteString getTypeUrlBytes();

    public abstract int getOneofIndex();

    public abstract boolean getPacked();

    public abstract List getOptionsList();

    public abstract Option getOptions(int i);

    public abstract int getOptionsCount();

    public abstract List getOptionsOrBuilderList();

    public abstract OptionOrBuilder getOptionsOrBuilder(int i);

    public abstract String getJsonName();

    public abstract ByteString getJsonNameBytes();

    public abstract String getDefaultValue();

    public abstract ByteString getDefaultValueBytes();
}
