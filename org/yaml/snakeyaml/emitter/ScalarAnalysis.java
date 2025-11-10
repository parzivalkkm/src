// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalarAnalysis.java

package org.yaml.snakeyaml.emitter;


public final class ScalarAnalysis
{

    public ScalarAnalysis(String scalar, boolean empty, boolean multiline, boolean allowFlowPlain, boolean allowBlockPlain, boolean allowSingleQuoted, boolean allowBlock)
    {
        this.scalar = scalar;
        this.empty = empty;
        this.multiline = multiline;
        this.allowFlowPlain = allowFlowPlain;
        this.allowBlockPlain = allowBlockPlain;
        this.allowSingleQuoted = allowSingleQuoted;
        this.allowBlock = allowBlock;
    }

    public String getScalar()
    {
        return scalar;
    }

    public boolean isEmpty()
    {
        return empty;
    }

    public boolean isMultiline()
    {
        return multiline;
    }

    public boolean isAllowFlowPlain()
    {
        return allowFlowPlain;
    }

    public boolean isAllowBlockPlain()
    {
        return allowBlockPlain;
    }

    public boolean isAllowSingleQuoted()
    {
        return allowSingleQuoted;
    }

    public boolean isAllowBlock()
    {
        return allowBlock;
    }

    private final String scalar;
    private final boolean empty;
    private final boolean multiline;
    private final boolean allowFlowPlain;
    private final boolean allowBlockPlain;
    private final boolean allowSingleQuoted;
    private final boolean allowBlock;
}
