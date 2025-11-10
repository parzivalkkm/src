// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamNamesTag.java

package soot.tagkit;

import java.util.Arrays;
import java.util.List;

// Referenced classes of package soot.tagkit:
//            Tag

public class ParamNamesTag
    implements Tag
{

    public ParamNamesTag(List parameterNames)
    {
        this((String[])parameterNames.toArray(new String[parameterNames.size()]));
    }

    public ParamNamesTag(String parameterNames[])
    {
        names = parameterNames;
    }

    public String toString()
    {
        return Arrays.toString(names);
    }

    public List getNames()
    {
        return Arrays.asList(names);
    }

    public String[] getNameArray()
    {
        return names;
    }

    public String getName()
    {
        return "ParamNamesTag";
    }

    public List getInfo()
    {
        return getNames();
    }

    public byte[] getValue()
    {
        throw new RuntimeException("ParamNamesTag has no value for bytecode");
    }

    public static final String NAME = "ParamNamesTag";
    private final String names[];
}
