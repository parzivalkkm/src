// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SIOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class SIOptions
{

    public SIOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean rerun_jb()
    {
        return PhaseOptions.getBoolean(options, "rerun-jb");
    }

    public boolean insert_null_checks()
    {
        return PhaseOptions.getBoolean(options, "insert-null-checks");
    }

    public boolean insert_redundant_casts()
    {
        return PhaseOptions.getBoolean(options, "insert-redundant-casts");
    }

    public int max_container_size()
    {
        return PhaseOptions.getInt(options, "max-container-size");
    }

    public int max_inlinee_size()
    {
        return PhaseOptions.getInt(options, "max-inlinee-size");
    }

    public float expansion_factor()
    {
        return PhaseOptions.getFloat(options, "expansion-factor");
    }

    public int allowed_modifier_changes()
    {
        String s = PhaseOptions.getString(options, "allowed-modifier-changes");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("unsafe"))
            return 1;
        if(s.equalsIgnoreCase("safe"))
            return 2;
        if(s.equalsIgnoreCase("none"))
            return 3;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option allowed-modifier-changes", new Object[] {
                s
            }));
    }

    private Map options;
    public static final int allowed_modifier_changes_unsafe = 1;
    public static final int allowed_modifier_changes_safe = 2;
    public static final int allowed_modifier_changes_none = 3;
}
