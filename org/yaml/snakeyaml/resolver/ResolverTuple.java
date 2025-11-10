// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResolverTuple.java

package org.yaml.snakeyaml.resolver;

import java.util.regex.Pattern;
import org.yaml.snakeyaml.nodes.Tag;

final class ResolverTuple
{

    public ResolverTuple(Tag tag, Pattern regexp, int limit)
    {
        this.tag = tag;
        this.regexp = regexp;
        this.limit = limit;
    }

    public Tag getTag()
    {
        return tag;
    }

    public Pattern getRegexp()
    {
        return regexp;
    }

    public int getLimit()
    {
        return limit;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Tuple tag=").append(tag).append(" regexp=").append(regexp).append(" limit=").append(limit).toString();
    }

    private final Tag tag;
    private final Pattern regexp;
    private final int limit;
}
