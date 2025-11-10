// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tag.java

package org.yaml.snakeyaml.nodes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.util.UriEncoder;

public final class Tag
{

    public Tag(String tag)
    {
        secondary = false;
        if(tag == null)
            throw new NullPointerException("Tag must be provided.");
        if(tag.length() == 0)
            throw new IllegalArgumentException("Tag must not be empty.");
        if(tag.trim().length() != tag.length())
        {
            throw new IllegalArgumentException("Tag must not contain leading or trailing spaces.");
        } else
        {
            value = UriEncoder.encode(tag);
            secondary = !tag.startsWith("tag:yaml.org,2002:");
            return;
        }
    }

    public Tag(Class clazz)
    {
        secondary = false;
        if(clazz == null)
        {
            throw new NullPointerException("Class for tag must be provided.");
        } else
        {
            value = (new StringBuilder()).append("tag:yaml.org,2002:").append(UriEncoder.encode(clazz.getName())).toString();
            return;
        }
    }

    public boolean isSecondary()
    {
        return secondary;
    }

    public String getValue()
    {
        return value;
    }

    public boolean startsWith(String prefix)
    {
        return value.startsWith(prefix);
    }

    public String getClassName()
    {
        if(secondary)
            throw new YAMLException((new StringBuilder()).append("Invalid tag: ").append(value).toString());
        else
            return UriEncoder.decode(value.substring("tag:yaml.org,2002:".length()));
    }

    public String toString()
    {
        return value;
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof Tag)
            return value.equals(((Tag)obj).getValue());
        else
            return false;
    }

    public int hashCode()
    {
        return value.hashCode();
    }

    public boolean isCompatible(Class clazz)
    {
        Set set = (Set)COMPATIBILITY_MAP.get(this);
        if(set != null)
            return set.contains(clazz);
        else
            return false;
    }

    public boolean matches(Class clazz)
    {
        return value.equals((new StringBuilder()).append("tag:yaml.org,2002:").append(clazz.getName()).toString());
    }

    public boolean isCustomGlobal()
    {
        return !secondary && !standardTags.contains(this);
    }

    public static final String PREFIX = "tag:yaml.org,2002:";
    public static final Tag YAML;
    public static final Tag MERGE;
    public static final Tag SET;
    public static final Tag PAIRS;
    public static final Tag OMAP;
    public static final Tag BINARY;
    public static final Tag INT;
    public static final Tag FLOAT;
    public static final Tag TIMESTAMP;
    public static final Tag BOOL;
    public static final Tag NULL;
    public static final Tag STR;
    public static final Tag SEQ;
    public static final Tag MAP;
    public static final Set standardTags;
    public static final Tag COMMENT = new Tag("tag:yaml.org,2002:comment");
    private static final Map COMPATIBILITY_MAP;
    private final String value;
    private boolean secondary;

    static 
    {
        YAML = new Tag("tag:yaml.org,2002:yaml");
        MERGE = new Tag("tag:yaml.org,2002:merge");
        SET = new Tag("tag:yaml.org,2002:set");
        PAIRS = new Tag("tag:yaml.org,2002:pairs");
        OMAP = new Tag("tag:yaml.org,2002:omap");
        BINARY = new Tag("tag:yaml.org,2002:binary");
        INT = new Tag("tag:yaml.org,2002:int");
        FLOAT = new Tag("tag:yaml.org,2002:float");
        TIMESTAMP = new Tag("tag:yaml.org,2002:timestamp");
        BOOL = new Tag("tag:yaml.org,2002:bool");
        NULL = new Tag("tag:yaml.org,2002:null");
        STR = new Tag("tag:yaml.org,2002:str");
        SEQ = new Tag("tag:yaml.org,2002:seq");
        MAP = new Tag("tag:yaml.org,2002:map");
        standardTags = new HashSet(15);
        standardTags.add(YAML);
        standardTags.add(MERGE);
        standardTags.add(SET);
        standardTags.add(PAIRS);
        standardTags.add(OMAP);
        standardTags.add(BINARY);
        standardTags.add(INT);
        standardTags.add(FLOAT);
        standardTags.add(TIMESTAMP);
        standardTags.add(BOOL);
        standardTags.add(NULL);
        standardTags.add(STR);
        standardTags.add(SEQ);
        standardTags.add(MAP);
        COMPATIBILITY_MAP = new HashMap();
        Set floatSet = new HashSet();
        floatSet.add(java/lang/Double);
        floatSet.add(java/lang/Float);
        floatSet.add(java/math/BigDecimal);
        COMPATIBILITY_MAP.put(FLOAT, floatSet);
        Set intSet = new HashSet();
        intSet.add(java/lang/Integer);
        intSet.add(java/lang/Long);
        intSet.add(java/math/BigInteger);
        COMPATIBILITY_MAP.put(INT, intSet);
        Set timestampSet = new HashSet();
        timestampSet.add(java/util/Date);
        try
        {
            timestampSet.add(Class.forName("java.sql.Date"));
            timestampSet.add(Class.forName("java.sql.Timestamp"));
        }
        catch(ClassNotFoundException classnotfoundexception) { }
        COMPATIBILITY_MAP.put(TIMESTAMP, timestampSet);
    }
}
