// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VersionTagsTuple.java

package org.yaml.snakeyaml.parser;

import java.util.Map;
import org.yaml.snakeyaml.DumperOptions;

class VersionTagsTuple
{

    public VersionTagsTuple(org.yaml.snakeyaml.DumperOptions.Version version, Map tags)
    {
        this.version = version;
        this.tags = tags;
    }

    public org.yaml.snakeyaml.DumperOptions.Version getVersion()
    {
        return version;
    }

    public Map getTags()
    {
        return tags;
    }

    public String toString()
    {
        return String.format("VersionTagsTuple<%s, %s>", new Object[] {
            version, tags
        });
    }

    private final org.yaml.snakeyaml.DumperOptions.Version version;
    private final Map tags;
}
