// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ApiOrBuilder.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            MessageOrBuilder, ByteString, Method, MethodOrBuilder, 
//            Option, OptionOrBuilder, SourceContext, SourceContextOrBuilder, 
//            Mixin, MixinOrBuilder, Syntax

public interface ApiOrBuilder
    extends MessageOrBuilder
{

    public abstract String getName();

    public abstract ByteString getNameBytes();

    public abstract List getMethodsList();

    public abstract Method getMethods(int i);

    public abstract int getMethodsCount();

    public abstract List getMethodsOrBuilderList();

    public abstract MethodOrBuilder getMethodsOrBuilder(int i);

    public abstract List getOptionsList();

    public abstract Option getOptions(int i);

    public abstract int getOptionsCount();

    public abstract List getOptionsOrBuilderList();

    public abstract OptionOrBuilder getOptionsOrBuilder(int i);

    public abstract String getVersion();

    public abstract ByteString getVersionBytes();

    public abstract boolean hasSourceContext();

    public abstract SourceContext getSourceContext();

    public abstract SourceContextOrBuilder getSourceContextOrBuilder();

    public abstract List getMixinsList();

    public abstract Mixin getMixins(int i);

    public abstract int getMixinsCount();

    public abstract List getMixinsOrBuilderList();

    public abstract MixinOrBuilder getMixinsOrBuilder(int i);

    public abstract int getSyntaxValue();

    public abstract Syntax getSyntax();
}
