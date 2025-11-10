// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoaderOptions.java

package org.yaml.snakeyaml;

import org.yaml.snakeyaml.inspector.TagInspector;
import org.yaml.snakeyaml.inspector.UnTrustedTagInspector;

public class LoaderOptions
{

    public LoaderOptions()
    {
        allowDuplicateKeys = true;
        wrappedToRootException = false;
        maxAliasesForCollections = 50;
        allowRecursiveKeys = false;
        processComments = false;
        enumCaseSensitive = true;
        nestingDepthLimit = 50;
        codePointLimit = 0x300000;
        tagInspector = new UnTrustedTagInspector();
    }

    public final boolean isAllowDuplicateKeys()
    {
        return allowDuplicateKeys;
    }

    public void setAllowDuplicateKeys(boolean allowDuplicateKeys)
    {
        this.allowDuplicateKeys = allowDuplicateKeys;
    }

    public final boolean isWrappedToRootException()
    {
        return wrappedToRootException;
    }

    public void setWrappedToRootException(boolean wrappedToRootException)
    {
        this.wrappedToRootException = wrappedToRootException;
    }

    public final int getMaxAliasesForCollections()
    {
        return maxAliasesForCollections;
    }

    public void setMaxAliasesForCollections(int maxAliasesForCollections)
    {
        this.maxAliasesForCollections = maxAliasesForCollections;
    }

    public final boolean getAllowRecursiveKeys()
    {
        return allowRecursiveKeys;
    }

    public void setAllowRecursiveKeys(boolean allowRecursiveKeys)
    {
        this.allowRecursiveKeys = allowRecursiveKeys;
    }

    public final boolean isProcessComments()
    {
        return processComments;
    }

    public LoaderOptions setProcessComments(boolean processComments)
    {
        this.processComments = processComments;
        return this;
    }

    public final boolean isEnumCaseSensitive()
    {
        return enumCaseSensitive;
    }

    public void setEnumCaseSensitive(boolean enumCaseSensitive)
    {
        this.enumCaseSensitive = enumCaseSensitive;
    }

    public final int getNestingDepthLimit()
    {
        return nestingDepthLimit;
    }

    public void setNestingDepthLimit(int nestingDepthLimit)
    {
        this.nestingDepthLimit = nestingDepthLimit;
    }

    public final int getCodePointLimit()
    {
        return codePointLimit;
    }

    public void setCodePointLimit(int codePointLimit)
    {
        this.codePointLimit = codePointLimit;
    }

    public TagInspector getTagInspector()
    {
        return tagInspector;
    }

    public void setTagInspector(TagInspector tagInspector)
    {
        this.tagInspector = tagInspector;
    }

    private boolean allowDuplicateKeys;
    private boolean wrappedToRootException;
    private int maxAliasesForCollections;
    private boolean allowRecursiveKeys;
    private boolean processComments;
    private boolean enumCaseSensitive;
    private int nestingDepthLimit;
    private int codePointLimit;
    private TagInspector tagInspector;
}
