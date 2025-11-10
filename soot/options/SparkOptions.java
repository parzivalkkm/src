// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparkOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class SparkOptions
{

    public SparkOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean verbose()
    {
        return PhaseOptions.getBoolean(options, "verbose");
    }

    public boolean ignore_types()
    {
        return PhaseOptions.getBoolean(options, "ignore-types");
    }

    public boolean force_gc()
    {
        return PhaseOptions.getBoolean(options, "force-gc");
    }

    public boolean pre_jimplify()
    {
        return PhaseOptions.getBoolean(options, "pre-jimplify");
    }

    public boolean apponly()
    {
        return PhaseOptions.getBoolean(options, "apponly");
    }

    public boolean vta()
    {
        return PhaseOptions.getBoolean(options, "vta");
    }

    public boolean rta()
    {
        return PhaseOptions.getBoolean(options, "rta");
    }

    public boolean field_based()
    {
        return PhaseOptions.getBoolean(options, "field-based");
    }

    public boolean types_for_sites()
    {
        return PhaseOptions.getBoolean(options, "types-for-sites");
    }

    public boolean merge_stringbuffer()
    {
        return PhaseOptions.getBoolean(options, "merge-stringbuffer");
    }

    public boolean string_constants()
    {
        return PhaseOptions.getBoolean(options, "string-constants");
    }

    public boolean simulate_natives()
    {
        return PhaseOptions.getBoolean(options, "simulate-natives");
    }

    public boolean empties_as_allocs()
    {
        return PhaseOptions.getBoolean(options, "empties-as-allocs");
    }

    public boolean simple_edges_bidirectional()
    {
        return PhaseOptions.getBoolean(options, "simple-edges-bidirectional");
    }

    public boolean on_fly_cg()
    {
        return PhaseOptions.getBoolean(options, "on-fly-cg");
    }

    public boolean simplify_offline()
    {
        return PhaseOptions.getBoolean(options, "simplify-offline");
    }

    public boolean simplify_sccs()
    {
        return PhaseOptions.getBoolean(options, "simplify-sccs");
    }

    public boolean ignore_types_for_sccs()
    {
        return PhaseOptions.getBoolean(options, "ignore-types-for-sccs");
    }

    public boolean dump_html()
    {
        return PhaseOptions.getBoolean(options, "dump-html");
    }

    public boolean dump_pag()
    {
        return PhaseOptions.getBoolean(options, "dump-pag");
    }

    public boolean dump_solution()
    {
        return PhaseOptions.getBoolean(options, "dump-solution");
    }

    public boolean topo_sort()
    {
        return PhaseOptions.getBoolean(options, "topo-sort");
    }

    public boolean dump_types()
    {
        return PhaseOptions.getBoolean(options, "dump-types");
    }

    public boolean class_method_var()
    {
        return PhaseOptions.getBoolean(options, "class-method-var");
    }

    public boolean dump_answer()
    {
        return PhaseOptions.getBoolean(options, "dump-answer");
    }

    public boolean add_tags()
    {
        return PhaseOptions.getBoolean(options, "add-tags");
    }

    public boolean set_mass()
    {
        return PhaseOptions.getBoolean(options, "set-mass");
    }

    public boolean cs_demand()
    {
        return PhaseOptions.getBoolean(options, "cs-demand");
    }

    public boolean lazy_pts()
    {
        return PhaseOptions.getBoolean(options, "lazy-pts");
    }

    public boolean geom_pta()
    {
        return PhaseOptions.getBoolean(options, "geom-pta");
    }

    public boolean geom_trans()
    {
        return PhaseOptions.getBoolean(options, "geom-trans");
    }

    public boolean geom_blocking()
    {
        return PhaseOptions.getBoolean(options, "geom-blocking");
    }

    public boolean geom_app_only()
    {
        return PhaseOptions.getBoolean(options, "geom-app-only");
    }

    public int traversal()
    {
        return PhaseOptions.getInt(options, "traversal");
    }

    public int passes()
    {
        return PhaseOptions.getInt(options, "passes");
    }

    public int geom_eval()
    {
        return PhaseOptions.getInt(options, "geom-eval");
    }

    public int geom_frac_base()
    {
        return PhaseOptions.getInt(options, "geom-frac-base");
    }

    public int geom_runs()
    {
        return PhaseOptions.getInt(options, "geom-runs");
    }

    public String geom_dump_verbose()
    {
        return PhaseOptions.getString(options, "geom-dump-verbose");
    }

    public String geom_verify_name()
    {
        return PhaseOptions.getString(options, "geom-verify-name");
    }

    public int propagator()
    {
        String s = PhaseOptions.getString(options, "propagator");
        if(s == null || s.isEmpty())
            return 2;
        if(s.equalsIgnoreCase("iter"))
            return 1;
        if(s.equalsIgnoreCase("worklist"))
            return 2;
        if(s.equalsIgnoreCase("cycle"))
            return 3;
        if(s.equalsIgnoreCase("merge"))
            return 4;
        if(s.equalsIgnoreCase("alias"))
            return 5;
        if(s.equalsIgnoreCase("none"))
            return 6;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option propagator", new Object[] {
                s
            }));
    }

    public int set_impl()
    {
        String s = PhaseOptions.getString(options, "set-impl");
        if(s == null || s.isEmpty())
            return 7;
        if(s.equalsIgnoreCase("hash"))
            return 1;
        if(s.equalsIgnoreCase("bit"))
            return 2;
        if(s.equalsIgnoreCase("hybrid"))
            return 3;
        if(s.equalsIgnoreCase("array"))
            return 4;
        if(s.equalsIgnoreCase("heintze"))
            return 5;
        if(s.equalsIgnoreCase("sharedlist"))
            return 6;
        if(s.equalsIgnoreCase("double"))
            return 7;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option set-impl", new Object[] {
                s
            }));
    }

    public int double_set_old()
    {
        String s = PhaseOptions.getString(options, "double-set-old");
        if(s == null || s.isEmpty())
            return 3;
        if(s.equalsIgnoreCase("hash"))
            return 1;
        if(s.equalsIgnoreCase("bit"))
            return 2;
        if(s.equalsIgnoreCase("hybrid"))
            return 3;
        if(s.equalsIgnoreCase("array"))
            return 4;
        if(s.equalsIgnoreCase("heintze"))
            return 5;
        if(s.equalsIgnoreCase("sharedlist"))
            return 6;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option double-set-old", new Object[] {
                s
            }));
    }

    public int double_set_new()
    {
        String s = PhaseOptions.getString(options, "double-set-new");
        if(s == null || s.isEmpty())
            return 3;
        if(s.equalsIgnoreCase("hash"))
            return 1;
        if(s.equalsIgnoreCase("bit"))
            return 2;
        if(s.equalsIgnoreCase("hybrid"))
            return 3;
        if(s.equalsIgnoreCase("array"))
            return 4;
        if(s.equalsIgnoreCase("heintze"))
            return 5;
        if(s.equalsIgnoreCase("sharedlist"))
            return 6;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option double-set-new", new Object[] {
                s
            }));
    }

    public int geom_encoding()
    {
        String s = PhaseOptions.getString(options, "geom-encoding");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("Geom"))
            return 1;
        if(s.equalsIgnoreCase("HeapIns"))
            return 2;
        if(s.equalsIgnoreCase("PtIns"))
            return 3;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option geom-encoding", new Object[] {
                s
            }));
    }

    public int geom_worklist()
    {
        String s = PhaseOptions.getString(options, "geom-worklist");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("PQ"))
            return 1;
        if(s.equalsIgnoreCase("FIFO"))
            return 2;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option geom-worklist", new Object[] {
                s
            }));
    }

    private Map options;
    public static final int propagator_iter = 1;
    public static final int propagator_worklist = 2;
    public static final int propagator_cycle = 3;
    public static final int propagator_merge = 4;
    public static final int propagator_alias = 5;
    public static final int propagator_none = 6;
    public static final int set_impl_hash = 1;
    public static final int set_impl_bit = 2;
    public static final int set_impl_hybrid = 3;
    public static final int set_impl_array = 4;
    public static final int set_impl_heintze = 5;
    public static final int set_impl_sharedlist = 6;
    public static final int set_impl_double = 7;
    public static final int double_set_old_hash = 1;
    public static final int double_set_old_bit = 2;
    public static final int double_set_old_hybrid = 3;
    public static final int double_set_old_array = 4;
    public static final int double_set_old_heintze = 5;
    public static final int double_set_old_sharedlist = 6;
    public static final int double_set_new_hash = 1;
    public static final int double_set_new_bit = 2;
    public static final int double_set_new_hybrid = 3;
    public static final int double_set_new_array = 4;
    public static final int double_set_new_heintze = 5;
    public static final int double_set_new_sharedlist = 6;
    public static final int geom_encoding_Geom = 1;
    public static final int geom_encoding_HeapIns = 2;
    public static final int geom_encoding_PtIns = 3;
    public static final int geom_worklist_PQ = 1;
    public static final int geom_worklist_FIFO = 2;
}
