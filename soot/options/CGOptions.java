// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CGOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class CGOptions
{

    public CGOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean safe_forname()
    {
        return PhaseOptions.getBoolean(options, "safe-forname");
    }

    public boolean safe_newinstance()
    {
        return PhaseOptions.getBoolean(options, "safe-newinstance");
    }

    public boolean verbose()
    {
        return PhaseOptions.getBoolean(options, "verbose");
    }

    public boolean all_reachable()
    {
        return PhaseOptions.getBoolean(options, "all-reachable");
    }

    public boolean implicit_entry()
    {
        return PhaseOptions.getBoolean(options, "implicit-entry");
    }

    public boolean trim_clinit()
    {
        return PhaseOptions.getBoolean(options, "trim-clinit");
    }

    public boolean types_for_invoke()
    {
        return PhaseOptions.getBoolean(options, "types-for-invoke");
    }

    public boolean resolve_all_abstract_invokes()
    {
        return PhaseOptions.getBoolean(options, "resolve-all-abstract-invokes");
    }

    public int jdkver()
    {
        return PhaseOptions.getInt(options, "jdkver");
    }

    public String reflection_log()
    {
        return PhaseOptions.getString(options, "reflection-log");
    }

    public String guards()
    {
        return PhaseOptions.getString(options, "guards");
    }

    public int library()
    {
        String s = PhaseOptions.getString(options, "library");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("disabled"))
            return 1;
        if(s.equalsIgnoreCase("any-subtype"))
            return 2;
        if(s.equalsIgnoreCase("signature-resolution"))
            return 3;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option library", new Object[] {
                s
            }));
    }

    private Map options;
    public static final int library_disabled = 1;
    public static final int library_any_subtype = 2;
    public static final int library_signature_resolution = 3;
}
