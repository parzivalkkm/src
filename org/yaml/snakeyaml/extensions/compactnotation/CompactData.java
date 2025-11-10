// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompactData.java

package org.yaml.snakeyaml.extensions.compactnotation;

import java.util.*;

public class CompactData
{

    public CompactData(String prefix)
    {
        this.prefix = prefix;
    }

    public String getPrefix()
    {
        return prefix;
    }

    public Map getProperties()
    {
        return properties;
    }

    public List getArguments()
    {
        return arguments;
    }

    public String toString()
    {
        return (new StringBuilder()).append("CompactData: ").append(prefix).append(" ").append(properties).toString();
    }

    private final String prefix;
    private final List arguments = new ArrayList();
    private final Map properties = new HashMap();
}
