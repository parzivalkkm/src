// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LockAllocator.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class LockAllocator
{

    public LockAllocator(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean avoid_deadlock()
    {
        return PhaseOptions.getBoolean(options, "avoid-deadlock");
    }

    public boolean open_nesting()
    {
        return PhaseOptions.getBoolean(options, "open-nesting");
    }

    public boolean do_mhp()
    {
        return PhaseOptions.getBoolean(options, "do-mhp");
    }

    public boolean do_tlo()
    {
        return PhaseOptions.getBoolean(options, "do-tlo");
    }

    public boolean print_graph()
    {
        return PhaseOptions.getBoolean(options, "print-graph");
    }

    public boolean print_table()
    {
        return PhaseOptions.getBoolean(options, "print-table");
    }

    public boolean print_debug()
    {
        return PhaseOptions.getBoolean(options, "print-debug");
    }

    public int locking_scheme()
    {
        String s = PhaseOptions.getString(options, "locking-scheme");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("medium-grained"))
            return 1;
        if(s.equalsIgnoreCase("coarse-grained"))
            return 2;
        if(s.equalsIgnoreCase("single-static"))
            return 3;
        if(s.equalsIgnoreCase("leave-original"))
            return 4;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option locking-scheme", new Object[] {
                s
            }));
    }

    private Map options;
    public static final int locking_scheme_medium_grained = 1;
    public static final int locking_scheme_coarse_grained = 2;
    public static final int locking_scheme_single_static = 3;
    public static final int locking_scheme_leave_original = 4;
}
