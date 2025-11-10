// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Options.java

package soot.options;

import java.io.PrintStream;
import java.util.*;
import soot.*;

// Referenced classes of package soot.options:
//            OptionsBase

public class Options extends OptionsBase
{

    public Options(soot.Singletons.Global g)
    {
        coffi = false;
        jasmin_backend = false;
        help = false;
        phase_list = false;
        phase_help = null;
        version = false;
        verbose = false;
        interactive_mode = false;
        unfriendly_mode = false;
        app = false;
        whole_program = false;
        whole_shimple = false;
        on_the_fly = false;
        validate = false;
        debug = false;
        debug_resolver = false;
        ignore_resolving_levels = false;
        weak_map_structures = false;
        soot_classpath = "";
        soot_modulepath = "";
        dotnet_nativehost_path = "";
        prepend_classpath = false;
        ignore_classpath_errors = false;
        process_multiple_dex = false;
        search_dex_in_archives = false;
        process_dir = null;
        process_jar_dir = null;
        derive_java_version = true;
        oaat = false;
        android_jars = "";
        force_android_jar = "";
        android_api_version = -1;
        ast_metrics = false;
        src_prec = 0;
        full_resolver = false;
        ignore_methodsource_error = false;
        resolve_all_dotnet_methods = true;
        allow_phantom_refs = false;
        allow_phantom_elms = false;
        allow_cg_errors = false;
        no_bodies_for_excluded = false;
        j2me = false;
        main_class = "";
        polyglot = false;
        permissive_resolving = false;
        drop_bodies_after_load = true;
        output_dir = "";
        output_format = 0;
        java_version = 0;
        output_jar = false;
        hierarchy_dirs = false;
        xml_attributes = false;
        print_tags_in_output = false;
        no_output_source_file_attribute = false;
        no_output_inner_classes_attribute = false;
        dump_body = null;
        dump_cfg = null;
        show_exception_dests = true;
        gzip = false;
        force_overwrite = false;
        plugin = null;
        wrong_staticness = 0;
        field_type_mismatches = 0;
        num_threads = -1;
        via_grimp = false;
        via_shimple = false;
        throw_analysis = 0;
        check_init_throw_analysis = 0;
        omit_excepting_unit_edges = false;
        ignore_resolution_errors = false;
        include = null;
        exclude = null;
        include_all = false;
        dynamic_class = null;
        dynamic_dir = null;
        dynamic_package = null;
        keep_line_number = false;
        keep_offset = false;
        write_local_annotations = false;
        time = false;
        subtract_gc = false;
        no_writeout_body_releasing = false;
    }

    public static Options v()
    {
        return G.v().soot_options_Options();
    }

    public boolean parse(String argv[])
    {
        List phaseOptions = new LinkedList();
        for(int i = argv.length; i > 0; i--)
            pushOption(argv[i - 1]);

        do
        {
            if(!hasMoreOptions())
                break;
            String option = nextOption();
            if(option.charAt(0) != '-')
            {
                classes.add(option);
            } else
            {
                for(; option.charAt(0) == '-'; option = option.substring(1));
                if(option.equals("coffi"))
                    coffi = true;
                else
                if(option.equals("jasmin-backend"))
                    jasmin_backend = true;
                else
                if(option.equals("h") || option.equals("help"))
                    help = true;
                else
                if(option.equals("pl") || option.equals("phase-list"))
                    phase_list = true;
                else
                if(option.equals("ph") || option.equals("phase-help"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(phase_help == null)
                        phase_help = new LinkedList();
                    phase_help.add(value);
                } else
                if(option.equals("version"))
                    version = true;
                else
                if(option.equals("v") || option.equals("verbose"))
                    verbose = true;
                else
                if(option.equals("interactive-mode"))
                    interactive_mode = true;
                else
                if(option.equals("unfriendly-mode"))
                    unfriendly_mode = true;
                else
                if(option.equals("app"))
                    app = true;
                else
                if(option.equals("w") || option.equals("whole-program"))
                    whole_program = true;
                else
                if(option.equals("ws") || option.equals("whole-shimple"))
                    whole_shimple = true;
                else
                if(option.equals("fly") || option.equals("on-the-fly"))
                    on_the_fly = true;
                else
                if(option.equals("validate"))
                    validate = true;
                else
                if(option.equals("debug"))
                    debug = true;
                else
                if(option.equals("debug-resolver"))
                    debug_resolver = true;
                else
                if(option.equals("ignore-resolving-levels"))
                    ignore_resolving_levels = true;
                else
                if(option.equals("weak-map-structures"))
                    weak_map_structures = true;
                else
                if(option.equals("cp") || option.equals("soot-class-path") || option.equals("soot-classpath"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(soot_classpath.isEmpty())
                    {
                        soot_classpath = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(soot_classpath).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("soot-modulepath"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(soot_modulepath.isEmpty())
                    {
                        soot_modulepath = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(soot_modulepath).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("dotnet-nativehost-path"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(dotnet_nativehost_path.isEmpty())
                    {
                        dotnet_nativehost_path = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(dotnet_nativehost_path).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("pp") || option.equals("prepend-classpath"))
                    prepend_classpath = true;
                else
                if(option.equals("ice") || option.equals("ignore-classpath-errors"))
                    ignore_classpath_errors = true;
                else
                if(option.equals("process-multiple-dex"))
                    process_multiple_dex = true;
                else
                if(option.equals("search-dex-in-archives"))
                    search_dex_in_archives = true;
                else
                if(option.equals("process-path") || option.equals("process-dir"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(process_dir == null)
                        process_dir = new LinkedList();
                    process_dir.add(value);
                } else
                if(option.equals("process-jar-dir"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(process_jar_dir == null)
                        process_jar_dir = new LinkedList();
                    process_jar_dir.add(value);
                } else
                if(option.equals("no-derive-java-version"))
                    derive_java_version = false;
                else
                if(option.equals("oaat"))
                    oaat = true;
                else
                if(option.equals("android-jars"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(android_jars.isEmpty())
                    {
                        android_jars = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(android_jars).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("force-android-jar"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(force_android_jar.isEmpty())
                    {
                        force_android_jar = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(force_android_jar).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("android-api-version"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(android_api_version == -1)
                    {
                        android_api_version = Integer.valueOf(value).intValue();
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(android_api_version).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("ast-metrics"))
                    ast_metrics = true;
                else
                if(option.equals("src-prec"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("c") || value.equals("class"))
                    {
                        if(src_prec != 0 && src_prec != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 1;
                    } else
                    if(value.equals("only-class"))
                    {
                        if(src_prec != 0 && src_prec != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 2;
                    } else
                    if(value.equals("J") || value.equals("jimple"))
                    {
                        if(src_prec != 0 && src_prec != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 3;
                    } else
                    if(value.equals("java"))
                    {
                        if(src_prec != 0 && src_prec != 4)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 4;
                    } else
                    if(value.equals("apk"))
                    {
                        if(src_prec != 0 && src_prec != 5)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 5;
                    } else
                    if(value.equals("apk-class-jimple") || value.equals("apk-c-j"))
                    {
                        if(src_prec != 0 && src_prec != 6)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 6;
                    } else
                    if(value.equals("dotnet"))
                    {
                        if(src_prec != 0 && src_prec != 7)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        src_prec = 7;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("full-resolver"))
                    full_resolver = true;
                else
                if(option.equals("ignore-methodsource-error"))
                    ignore_methodsource_error = true;
                else
                if(option.equals("no-resolve-all-dotnet-methods"))
                    resolve_all_dotnet_methods = false;
                else
                if(option.equals("allow-phantom-refs"))
                    allow_phantom_refs = true;
                else
                if(option.equals("allow-phantom-elms"))
                    allow_phantom_elms = true;
                else
                if(option.equals("allow-cg-errors"))
                    allow_cg_errors = true;
                else
                if(option.equals("no-bodies-for-excluded"))
                    no_bodies_for_excluded = true;
                else
                if(option.equals("j2me"))
                    j2me = true;
                else
                if(option.equals("main-class"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(main_class.isEmpty())
                    {
                        main_class = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(main_class).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("polyglot"))
                    polyglot = true;
                else
                if(option.equals("permissive-resolving"))
                    permissive_resolving = true;
                else
                if(option.equals("no-drop-bodies-after-load"))
                    drop_bodies_after_load = false;
                else
                if(option.equals("d") || option.equals("output-dir"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(output_dir.isEmpty())
                    {
                        output_dir = value;
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(output_dir).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("f") || option.equals("output-format"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("J") || value.equals("jimple"))
                    {
                        if(output_format != 0 && output_format != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 1;
                    } else
                    if(value.equals("j") || value.equals("jimp"))
                    {
                        if(output_format != 0 && output_format != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 2;
                    } else
                    if(value.equals("S") || value.equals("shimple"))
                    {
                        if(output_format != 0 && output_format != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 3;
                    } else
                    if(value.equals("s") || value.equals("shimp"))
                    {
                        if(output_format != 0 && output_format != 4)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 4;
                    } else
                    if(value.equals("B") || value.equals("baf"))
                    {
                        if(output_format != 0 && output_format != 5)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 5;
                    } else
                    if(value.equals("b"))
                    {
                        if(output_format != 0 && output_format != 6)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 6;
                    } else
                    if(value.equals("G") || value.equals("grimple"))
                    {
                        if(output_format != 0 && output_format != 7)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 7;
                    } else
                    if(value.equals("g") || value.equals("grimp"))
                    {
                        if(output_format != 0 && output_format != 8)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 8;
                    } else
                    if(value.equals("X") || value.equals("xml"))
                    {
                        if(output_format != 0 && output_format != 9)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 9;
                    } else
                    if(value.equals("dex"))
                    {
                        if(output_format != 0 && output_format != 10)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 10;
                    } else
                    if(value.equals("force-dex"))
                    {
                        if(output_format != 0 && output_format != 11)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 11;
                    } else
                    if(value.equals("n") || value.equals("none"))
                    {
                        if(output_format != 0 && output_format != 12)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 12;
                    } else
                    if(value.equals("jasmin"))
                    {
                        if(output_format != 0 && output_format != 13)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 13;
                    } else
                    if(value.equals("c") || value.equals("class"))
                    {
                        if(output_format != 0 && output_format != 14)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 14;
                    } else
                    if(value.equals("d") || value.equals("dava"))
                    {
                        if(output_format != 0 && output_format != 15)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 15;
                    } else
                    if(value.equals("t") || value.equals("template"))
                    {
                        if(output_format != 0 && output_format != 16)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 16;
                    } else
                    if(value.equals("a") || value.equals("asm"))
                    {
                        if(output_format != 0 && output_format != 17)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        output_format = 17;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("java-version"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("default"))
                    {
                        if(java_version != 0 && java_version != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 1;
                    } else
                    if(value.equals("1.1") || value.equals("1"))
                    {
                        if(java_version != 0 && java_version != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 2;
                    } else
                    if(value.equals("1.2") || value.equals("2"))
                    {
                        if(java_version != 0 && java_version != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 3;
                    } else
                    if(value.equals("1.3") || value.equals("3"))
                    {
                        if(java_version != 0 && java_version != 4)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 4;
                    } else
                    if(value.equals("1.4") || value.equals("4"))
                    {
                        if(java_version != 0 && java_version != 5)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 5;
                    } else
                    if(value.equals("1.5") || value.equals("5"))
                    {
                        if(java_version != 0 && java_version != 6)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 6;
                    } else
                    if(value.equals("1.6") || value.equals("6"))
                    {
                        if(java_version != 0 && java_version != 7)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 7;
                    } else
                    if(value.equals("1.7") || value.equals("7"))
                    {
                        if(java_version != 0 && java_version != 8)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 8;
                    } else
                    if(value.equals("1.8") || value.equals("8"))
                    {
                        if(java_version != 0 && java_version != 9)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 9;
                    } else
                    if(value.equals("1.9") || value.equals("9"))
                    {
                        if(java_version != 0 && java_version != 10)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 10;
                    } else
                    if(value.equals("1.10") || value.equals("10"))
                    {
                        if(java_version != 0 && java_version != 11)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 11;
                    } else
                    if(value.equals("1.11") || value.equals("11"))
                    {
                        if(java_version != 0 && java_version != 12)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 12;
                    } else
                    if(value.equals("1.12") || value.equals("12"))
                    {
                        if(java_version != 0 && java_version != 13)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        java_version = 13;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("outjar") || option.equals("output-jar"))
                    output_jar = true;
                else
                if(option.equals("hierarchy-dirs"))
                    hierarchy_dirs = true;
                else
                if(option.equals("xml-attributes"))
                    xml_attributes = true;
                else
                if(option.equals("print-tags") || option.equals("print-tags-in-output"))
                    print_tags_in_output = true;
                else
                if(option.equals("no-output-source-file-attribute"))
                    no_output_source_file_attribute = true;
                else
                if(option.equals("no-output-inner-classes-attribute"))
                    no_output_inner_classes_attribute = true;
                else
                if(option.equals("dump-body"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(dump_body == null)
                        dump_body = new LinkedList();
                    dump_body.add(value);
                } else
                if(option.equals("dump-cfg"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(dump_cfg == null)
                        dump_cfg = new LinkedList();
                    dump_cfg.add(value);
                } else
                if(option.equals("no-show-exception-dests"))
                    show_exception_dests = false;
                else
                if(option.equals("gzip"))
                    gzip = true;
                else
                if(option.equals("force-overwrite"))
                    force_overwrite = true;
                else
                if(option.equals("plugin"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(plugin == null)
                        plugin = new LinkedList();
                    plugin.add(value);
                    if(!loadPluginConfiguration(value))
                    {
                        G.v().out.println((new StringBuilder()).append("Failed to load plugin ").append(value).toString());
                        return false;
                    }
                } else
                if(option.equals("wrong-staticness"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("fail"))
                    {
                        if(wrong_staticness != 0 && wrong_staticness != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        wrong_staticness = 1;
                    } else
                    if(value.equals("ignore"))
                    {
                        if(wrong_staticness != 0 && wrong_staticness != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        wrong_staticness = 2;
                    } else
                    if(value.equals("fix"))
                    {
                        if(wrong_staticness != 0 && wrong_staticness != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        wrong_staticness = 3;
                    } else
                    if(value.equals("fixstrict"))
                    {
                        if(wrong_staticness != 0 && wrong_staticness != 4)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        wrong_staticness = 4;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("field-type-mismatches"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("fail"))
                    {
                        if(field_type_mismatches != 0 && field_type_mismatches != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        field_type_mismatches = 1;
                    } else
                    if(value.equals("ignore"))
                    {
                        if(field_type_mismatches != 0 && field_type_mismatches != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        field_type_mismatches = 2;
                    } else
                    if(value.equals("null"))
                    {
                        if(field_type_mismatches != 0 && field_type_mismatches != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        field_type_mismatches = 3;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("p") || option.equals("phase-option"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No phase name given for option -").append(option).toString());
                        return false;
                    }
                    String phaseName = nextOption();
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No phase option given for option -").append(option).append(" ").append(phaseName).toString());
                        return false;
                    }
                    String phaseOption = nextOption();
                    phaseOptions.add(phaseName);
                    phaseOptions.add(phaseOption);
                } else
                if(option.equals("t") || option.equals("num-threads"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(num_threads == -1)
                    {
                        num_threads = Integer.valueOf(value).intValue();
                    } else
                    {
                        G.v().out.println((new StringBuilder()).append("Duplicate values ").append(num_threads).append(" and ").append(value).append(" for option -").append(option).toString());
                        return false;
                    }
                } else
                if(option.equals("O") || option.equals("optimize"))
                {
                    pushOption("enabled:true");
                    pushOption("sop");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("jop");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("gop");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("bop");
                    pushOption("-p");
                    pushOption("only-stack-locals:false");
                    pushOption("gb.a2");
                    pushOption("-p");
                    pushOption("only-stack-locals:false");
                    pushOption("gb.a1");
                    pushOption("-p");
                } else
                if(option.equals("W") || option.equals("whole-optimize"))
                {
                    pushOption("-O");
                    pushOption("-w");
                    pushOption("enabled:true");
                    pushOption("wsop");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("wjop");
                    pushOption("-p");
                } else
                if(option.equals("via-grimp"))
                    via_grimp = true;
                else
                if(option.equals("via-shimple"))
                    via_shimple = true;
                else
                if(option.equals("throw-analysis"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("pedantic"))
                    {
                        if(throw_analysis != 0 && throw_analysis != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        throw_analysis = 1;
                    } else
                    if(value.equals("unit"))
                    {
                        if(throw_analysis != 0 && throw_analysis != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        throw_analysis = 2;
                    } else
                    if(value.equals("dalvik"))
                    {
                        if(throw_analysis != 0 && throw_analysis != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        throw_analysis = 3;
                    } else
                    if(value.equals("dotnet"))
                    {
                        if(throw_analysis != 0 && throw_analysis != 4)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        throw_analysis = 4;
                    } else
                    if(value.equals("auto-select"))
                    {
                        if(throw_analysis != 0 && throw_analysis != 5)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        throw_analysis = 5;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("check-init-ta") || option.equals("check-init-throw-analysis"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(value.equals("auto"))
                    {
                        if(check_init_throw_analysis != 0 && check_init_throw_analysis != 1)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        check_init_throw_analysis = 1;
                    } else
                    if(value.equals("pedantic"))
                    {
                        if(check_init_throw_analysis != 0 && check_init_throw_analysis != 2)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        check_init_throw_analysis = 2;
                    } else
                    if(value.equals("unit"))
                    {
                        if(check_init_throw_analysis != 0 && check_init_throw_analysis != 3)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        check_init_throw_analysis = 3;
                    } else
                    if(value.equals("dalvik"))
                    {
                        if(check_init_throw_analysis != 0 && check_init_throw_analysis != 4)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        check_init_throw_analysis = 4;
                    } else
                    if(value.equals("dotnet"))
                    {
                        if(check_init_throw_analysis != 0 && check_init_throw_analysis != 5)
                        {
                            G.v().out.println((new StringBuilder()).append("Multiple values given for option ").append(option).toString());
                            return false;
                        }
                        check_init_throw_analysis = 5;
                    } else
                    {
                        G.v().out.println(String.format("Invalid value %s given for option -%s", new Object[] {
                            value, option
                        }));
                        return false;
                    }
                } else
                if(option.equals("omit-excepting-unit-edges"))
                    omit_excepting_unit_edges = true;
                else
                if(option.equals("trim-cfgs"))
                {
                    pushOption("enabled:true");
                    pushOption("jb.tt");
                    pushOption("-p");
                    pushOption("-omit-excepting-unit-edges");
                    pushOption("unit");
                    pushOption("-throw-analysis");
                } else
                if(option.equals("ire") || option.equals("ignore-resolution-errors"))
                    ignore_resolution_errors = true;
                else
                if(option.equals("i") || option.equals("include"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(include == null)
                        include = new LinkedList();
                    include.add(value);
                } else
                if(option.equals("x") || option.equals("exclude"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(exclude == null)
                        exclude = new LinkedList();
                    exclude.add(value);
                } else
                if(option.equals("include-all"))
                    include_all = true;
                else
                if(option.equals("dynamic-class"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(dynamic_class == null)
                        dynamic_class = new LinkedList();
                    dynamic_class.add(value);
                } else
                if(option.equals("dynamic-dir"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(dynamic_dir == null)
                        dynamic_dir = new LinkedList();
                    dynamic_dir.add(value);
                } else
                if(option.equals("dynamic-package"))
                {
                    if(!hasMoreOptions())
                    {
                        G.v().out.println((new StringBuilder()).append("No value given for option -").append(option).toString());
                        return false;
                    }
                    String value = nextOption();
                    if(dynamic_package == null)
                        dynamic_package = new LinkedList();
                    dynamic_package.add(value);
                } else
                if(option.equals("keep-line-number"))
                    keep_line_number = true;
                else
                if(option.equals("keep-bytecode-offset") || option.equals("keep-offset"))
                    keep_offset = true;
                else
                if(option.equals("write-local-annotations"))
                    write_local_annotations = true;
                else
                if(option.equals("annot-purity"))
                {
                    pushOption("enabled:true");
                    pushOption("wjap.purity");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("cg.spark");
                    pushOption("-p");
                    pushOption("-w");
                } else
                if(option.equals("annot-nullpointer"))
                {
                    pushOption("enabled:true");
                    pushOption("tag.an");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("jap.npc");
                    pushOption("-p");
                } else
                if(option.equals("annot-arraybounds"))
                {
                    pushOption("enabled:true");
                    pushOption("tag.an");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("jap.abc");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("wjap.ra");
                    pushOption("-p");
                } else
                if(option.equals("annot-side-effect"))
                {
                    pushOption("enabled:true");
                    pushOption("tag.dep");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("jap.sea");
                    pushOption("-p");
                    pushOption("-w");
                } else
                if(option.equals("annot-fieldrw"))
                {
                    pushOption("enabled:true");
                    pushOption("tag.fieldrw");
                    pushOption("-p");
                    pushOption("enabled:true");
                    pushOption("jap.fieldrw");
                    pushOption("-p");
                    pushOption("-w");
                } else
                if(option.equals("time"))
                    time = true;
                else
                if(option.equals("subtract-gc"))
                    subtract_gc = true;
                else
                if(option.equals("no-writeout-body-releasing"))
                {
                    no_writeout_body_releasing = true;
                } else
                {
                    G.v().out.println((new StringBuilder()).append("Invalid option -").append(option).toString());
                    return false;
                }
            }
        } while(true);
        for(Iterator it = phaseOptions.iterator(); it.hasNext();)
        {
            String phaseName = (String)it.next();
            String phaseOption = (String)it.next();
            if(!setPhaseOption(phaseName, "enabled:true"))
                return false;
        }

        for(Iterator it = phaseOptions.iterator(); it.hasNext();)
        {
            String phaseName = (String)it.next();
            String phaseOption = (String)it.next();
            if(!setPhaseOption(phaseName, phaseOption))
                return false;
        }

        return true;
    }

    public boolean coffi()
    {
        return coffi;
    }

    public void set_coffi(boolean setting)
    {
        coffi = setting;
    }

    public boolean jasmin_backend()
    {
        return jasmin_backend;
    }

    public void set_jasmin_backend(boolean setting)
    {
        jasmin_backend = setting;
    }

    public boolean help()
    {
        return help;
    }

    public void set_help(boolean setting)
    {
        help = setting;
    }

    public boolean phase_list()
    {
        return phase_list;
    }

    public void set_phase_list(boolean setting)
    {
        phase_list = setting;
    }

    public List phase_help()
    {
        return phase_help != null ? phase_help : Collections.emptyList();
    }

    public void set_phase_help(List setting)
    {
        phase_help = setting;
    }

    public boolean version()
    {
        return version;
    }

    public void set_version(boolean setting)
    {
        version = setting;
    }

    public boolean verbose()
    {
        return verbose;
    }

    public void set_verbose(boolean setting)
    {
        verbose = setting;
    }

    public boolean interactive_mode()
    {
        return interactive_mode;
    }

    public void set_interactive_mode(boolean setting)
    {
        interactive_mode = setting;
    }

    public boolean unfriendly_mode()
    {
        return unfriendly_mode;
    }

    public void set_unfriendly_mode(boolean setting)
    {
        unfriendly_mode = setting;
    }

    public boolean app()
    {
        return app;
    }

    public void set_app(boolean setting)
    {
        app = setting;
    }

    public boolean whole_program()
    {
        return whole_program;
    }

    public void set_whole_program(boolean setting)
    {
        whole_program = setting;
    }

    public boolean whole_shimple()
    {
        return whole_shimple;
    }

    public void set_whole_shimple(boolean setting)
    {
        whole_shimple = setting;
    }

    public boolean on_the_fly()
    {
        return on_the_fly;
    }

    public void set_on_the_fly(boolean setting)
    {
        on_the_fly = setting;
    }

    public boolean validate()
    {
        return validate;
    }

    public void set_validate(boolean setting)
    {
        validate = setting;
    }

    public boolean debug()
    {
        return debug;
    }

    public void set_debug(boolean setting)
    {
        debug = setting;
    }

    public boolean debug_resolver()
    {
        return debug_resolver;
    }

    public void set_debug_resolver(boolean setting)
    {
        debug_resolver = setting;
    }

    public boolean ignore_resolving_levels()
    {
        return ignore_resolving_levels;
    }

    public void set_ignore_resolving_levels(boolean setting)
    {
        ignore_resolving_levels = setting;
    }

    public boolean weak_map_structures()
    {
        return weak_map_structures;
    }

    public void set_weak_map_structures(boolean setting)
    {
        weak_map_structures = setting;
    }

    public String soot_classpath()
    {
        return soot_classpath;
    }

    public void set_soot_classpath(String setting)
    {
        soot_classpath = setting;
    }

    public String soot_modulepath()
    {
        return soot_modulepath;
    }

    public void set_soot_modulepath(String setting)
    {
        soot_modulepath = setting;
    }

    public String dotnet_nativehost_path()
    {
        return dotnet_nativehost_path;
    }

    public void set_dotnet_nativehost_path(String setting)
    {
        dotnet_nativehost_path = setting;
    }

    public boolean prepend_classpath()
    {
        return prepend_classpath;
    }

    public void set_prepend_classpath(boolean setting)
    {
        prepend_classpath = setting;
    }

    public boolean ignore_classpath_errors()
    {
        return ignore_classpath_errors;
    }

    public void set_ignore_classpath_errors(boolean setting)
    {
        ignore_classpath_errors = setting;
    }

    public boolean process_multiple_dex()
    {
        return process_multiple_dex;
    }

    public void set_process_multiple_dex(boolean setting)
    {
        process_multiple_dex = setting;
    }

    public boolean search_dex_in_archives()
    {
        return search_dex_in_archives;
    }

    public void set_search_dex_in_archives(boolean setting)
    {
        search_dex_in_archives = setting;
    }

    public List process_dir()
    {
        return process_dir != null ? process_dir : Collections.emptyList();
    }

    public void set_process_dir(List setting)
    {
        process_dir = setting;
    }

    public List process_jar_dir()
    {
        return process_jar_dir != null ? process_jar_dir : Collections.emptyList();
    }

    public void set_process_jar_dir(List setting)
    {
        process_jar_dir = setting;
    }

    public boolean derive_java_version()
    {
        return derive_java_version;
    }

    public void set_derive_java_version(boolean setting)
    {
        derive_java_version = setting;
    }

    public boolean oaat()
    {
        return oaat;
    }

    public void set_oaat(boolean setting)
    {
        oaat = setting;
    }

    public String android_jars()
    {
        return android_jars;
    }

    public void set_android_jars(String setting)
    {
        android_jars = setting;
    }

    public String force_android_jar()
    {
        return force_android_jar;
    }

    public void set_force_android_jar(String setting)
    {
        force_android_jar = setting;
    }

    public int android_api_version()
    {
        return android_api_version;
    }

    public void set_android_api_version(int setting)
    {
        android_api_version = setting;
    }

    public boolean ast_metrics()
    {
        return ast_metrics;
    }

    public void set_ast_metrics(boolean setting)
    {
        ast_metrics = setting;
    }

    public int src_prec()
    {
        if(src_prec == 0)
            return 1;
        else
            return src_prec;
    }

    public void set_src_prec(int setting)
    {
        src_prec = setting;
    }

    public boolean full_resolver()
    {
        return full_resolver;
    }

    public void set_full_resolver(boolean setting)
    {
        full_resolver = setting;
    }

    public boolean ignore_methodsource_error()
    {
        return ignore_methodsource_error;
    }

    public void set_ignore_methodsource_error(boolean setting)
    {
        ignore_methodsource_error = setting;
    }

    public boolean resolve_all_dotnet_methods()
    {
        return resolve_all_dotnet_methods;
    }

    public void set_resolve_all_dotnet_methods(boolean setting)
    {
        resolve_all_dotnet_methods = setting;
    }

    public boolean allow_phantom_refs()
    {
        return allow_phantom_refs;
    }

    public void set_allow_phantom_refs(boolean setting)
    {
        allow_phantom_refs = setting;
    }

    public boolean allow_phantom_elms()
    {
        return allow_phantom_elms;
    }

    public void set_allow_phantom_elms(boolean setting)
    {
        allow_phantom_elms = setting;
    }

    public boolean allow_cg_errors()
    {
        return allow_cg_errors;
    }

    public void set_allow_cg_errors(boolean setting)
    {
        allow_cg_errors = setting;
    }

    public boolean no_bodies_for_excluded()
    {
        return no_bodies_for_excluded;
    }

    public void set_no_bodies_for_excluded(boolean setting)
    {
        no_bodies_for_excluded = setting;
    }

    public boolean j2me()
    {
        return j2me;
    }

    public void set_j2me(boolean setting)
    {
        j2me = setting;
    }

    public String main_class()
    {
        return main_class;
    }

    public void set_main_class(String setting)
    {
        main_class = setting;
    }

    public boolean polyglot()
    {
        return polyglot;
    }

    public void set_polyglot(boolean setting)
    {
        polyglot = setting;
    }

    public boolean permissive_resolving()
    {
        return permissive_resolving;
    }

    public void set_permissive_resolving(boolean setting)
    {
        permissive_resolving = setting;
    }

    public boolean drop_bodies_after_load()
    {
        return drop_bodies_after_load;
    }

    public void set_drop_bodies_after_load(boolean setting)
    {
        drop_bodies_after_load = setting;
    }

    public String output_dir()
    {
        return output_dir;
    }

    public void set_output_dir(String setting)
    {
        output_dir = setting;
    }

    public int output_format()
    {
        if(output_format == 0)
            return 14;
        else
            return output_format;
    }

    public void set_output_format(int setting)
    {
        output_format = setting;
    }

    public int java_version()
    {
        return java_version;
    }

    public void set_java_version(int setting)
    {
        java_version = setting;
    }

    public boolean output_jar()
    {
        return output_jar;
    }

    public void set_output_jar(boolean setting)
    {
        output_jar = setting;
    }

    public boolean hierarchy_dirs()
    {
        return hierarchy_dirs;
    }

    public void set_hierarchy_dirs(boolean setting)
    {
        hierarchy_dirs = setting;
    }

    public boolean xml_attributes()
    {
        return xml_attributes;
    }

    public void set_xml_attributes(boolean setting)
    {
        xml_attributes = setting;
    }

    public boolean print_tags_in_output()
    {
        return print_tags_in_output;
    }

    public void set_print_tags_in_output(boolean setting)
    {
        print_tags_in_output = setting;
    }

    public boolean no_output_source_file_attribute()
    {
        return no_output_source_file_attribute;
    }

    public void set_no_output_source_file_attribute(boolean setting)
    {
        no_output_source_file_attribute = setting;
    }

    public boolean no_output_inner_classes_attribute()
    {
        return no_output_inner_classes_attribute;
    }

    public void set_no_output_inner_classes_attribute(boolean setting)
    {
        no_output_inner_classes_attribute = setting;
    }

    public List dump_body()
    {
        return dump_body != null ? dump_body : Collections.emptyList();
    }

    public void set_dump_body(List setting)
    {
        dump_body = setting;
    }

    public List dump_cfg()
    {
        return dump_cfg != null ? dump_cfg : Collections.emptyList();
    }

    public void set_dump_cfg(List setting)
    {
        dump_cfg = setting;
    }

    public boolean show_exception_dests()
    {
        return show_exception_dests;
    }

    public void set_show_exception_dests(boolean setting)
    {
        show_exception_dests = setting;
    }

    public boolean gzip()
    {
        return gzip;
    }

    public void set_gzip(boolean setting)
    {
        gzip = setting;
    }

    public boolean force_overwrite()
    {
        return force_overwrite;
    }

    public void set_force_overwrite(boolean setting)
    {
        force_overwrite = setting;
    }

    public List plugin()
    {
        return plugin != null ? plugin : Collections.emptyList();
    }

    public void set_plugin(List setting)
    {
        plugin = setting;
    }

    public int wrong_staticness()
    {
        if(wrong_staticness == 0)
            return 4;
        else
            return wrong_staticness;
    }

    public void set_wrong_staticness(int setting)
    {
        wrong_staticness = setting;
    }

    public int field_type_mismatches()
    {
        if(field_type_mismatches == 0)
            return 3;
        else
            return field_type_mismatches;
    }

    public void set_field_type_mismatches(int setting)
    {
        field_type_mismatches = setting;
    }

    public int num_threads()
    {
        return num_threads;
    }

    public void set_num_threads(int setting)
    {
        num_threads = setting;
    }

    public boolean via_grimp()
    {
        return via_grimp;
    }

    public void set_via_grimp(boolean setting)
    {
        via_grimp = setting;
    }

    public boolean via_shimple()
    {
        return via_shimple;
    }

    public void set_via_shimple(boolean setting)
    {
        via_shimple = setting;
    }

    public int throw_analysis()
    {
        if(throw_analysis == 0)
            return 5;
        else
            return throw_analysis;
    }

    public void set_throw_analysis(int setting)
    {
        throw_analysis = setting;
    }

    public int check_init_throw_analysis()
    {
        if(check_init_throw_analysis == 0)
            return 1;
        else
            return check_init_throw_analysis;
    }

    public void set_check_init_throw_analysis(int setting)
    {
        check_init_throw_analysis = setting;
    }

    public boolean omit_excepting_unit_edges()
    {
        return omit_excepting_unit_edges;
    }

    public void set_omit_excepting_unit_edges(boolean setting)
    {
        omit_excepting_unit_edges = setting;
    }

    public boolean ignore_resolution_errors()
    {
        return ignore_resolution_errors;
    }

    public void set_ignore_resolution_errors(boolean setting)
    {
        ignore_resolution_errors = setting;
    }

    public List include()
    {
        return include != null ? include : Collections.emptyList();
    }

    public void set_include(List setting)
    {
        include = setting;
    }

    public List exclude()
    {
        return exclude != null ? exclude : Collections.emptyList();
    }

    public void set_exclude(List setting)
    {
        exclude = setting;
    }

    public boolean include_all()
    {
        return include_all;
    }

    public void set_include_all(boolean setting)
    {
        include_all = setting;
    }

    public List dynamic_class()
    {
        return dynamic_class != null ? dynamic_class : Collections.emptyList();
    }

    public void set_dynamic_class(List setting)
    {
        dynamic_class = setting;
    }

    public List dynamic_dir()
    {
        return dynamic_dir != null ? dynamic_dir : Collections.emptyList();
    }

    public void set_dynamic_dir(List setting)
    {
        dynamic_dir = setting;
    }

    public List dynamic_package()
    {
        return dynamic_package != null ? dynamic_package : Collections.emptyList();
    }

    public void set_dynamic_package(List setting)
    {
        dynamic_package = setting;
    }

    public boolean keep_line_number()
    {
        return keep_line_number;
    }

    public void set_keep_line_number(boolean setting)
    {
        keep_line_number = setting;
    }

    public boolean keep_offset()
    {
        return keep_offset;
    }

    public void set_keep_offset(boolean setting)
    {
        keep_offset = setting;
    }

    public boolean write_local_annotations()
    {
        return write_local_annotations;
    }

    public void set_write_local_annotations(boolean setting)
    {
        write_local_annotations = setting;
    }

    public boolean time()
    {
        return time;
    }

    public void set_time(boolean setting)
    {
        time = setting;
    }

    public boolean subtract_gc()
    {
        return subtract_gc;
    }

    public void set_subtract_gc(boolean setting)
    {
        subtract_gc = setting;
    }

    public boolean no_writeout_body_releasing()
    {
        return no_writeout_body_releasing;
    }

    public void set_no_writeout_body_releasing(boolean setting)
    {
        no_writeout_body_releasing = setting;
    }

    public String getUsage()
    {
        return (new StringBuilder()).append("\nGeneral Options:\n").append(padOpt("-coffi", "Use the good old Coffi front end for parsing Java bytecode (instead of using ASM).")).append(padOpt("-jasmin-backend", "Use the Jasmin back end for generating Java bytecode (instead of using ASM).")).append(padOpt("-h, -help", "Display help and exit")).append(padOpt("-pl, -phase-list", "Print list of available phases")).append(padOpt("-ph ARG -phase-help ARG", "Print help for specified ARG")).append(padOpt("-version", "Display version information and exit")).append(padOpt("-v, -verbose", "Verbose mode")).append(padOpt("-interactive-mode", "Run in interactive mode")).append(padOpt("-unfriendly-mode", "Allow Soot to run with no command-line options")).append(padOpt("-app", "Run in application mode")).append(padOpt("-w, -whole-program", "Run in whole-program mode")).append(padOpt("-ws, -whole-shimple", "Run in whole-shimple mode")).append(padOpt("-fly, -on-the-fly", "Run in on-the-fly mode")).append(padOpt("-validate", "Run internal validation on bodies")).append(padOpt("-debug", "Print various Soot debugging info")).append(padOpt("-debug-resolver", "Print debugging info from SootResolver")).append(padOpt("-ignore-resolving-levels", "Ignore mismatching resolving levels")).append(padOpt("-weak-map-structures", "Use weak references in Scene to prevent memory leakage when removing many classes/methods/locals")).append("\nInput Options:\n").append(padOpt("-cp ARG -soot-class-path ARG -soot-classpath ARG", "Use ARG as the classpath for finding classes.")).append(padOpt("-soot-modulepath ARG", "Use ARG as the modulepath for finding classes.")).append(padOpt("-dotnet-nativehost-path ARG", "Use  to locate your NativeHost Java JNI library.")).append(padOpt("-pp, -prepend-classpath", "Prepend the given soot classpath to the default classpath.")).append(padOpt("-ice, -ignore-classpath-errors", "Ignores invalid entries on the Soot classpath.")).append(padOpt("-process-multiple-dex", "Process all DEX files found in APK.")).append(padOpt("-search-dex-in-archives", "Also includes Jar and Zip files when searching for DEX files under the provided classpath.")).append(padOpt("-process-path ARG -process-dir ARG", "Process all classes found in ARG (but not classes within JAR files in ARG , use process-jar-dir for that)")).append(padOpt("-process-jar-dir ARG", "Process all classes found in JAR files found in ARG")).append(padOpt("-derive-java-version", "Java version for output and internal processing will be derived from the given input classes")).append(padOpt("-oaat", "From the process-dir, processes one class at a time.")).append(padOpt("-android-jars ARG", "Use ARG as the path for finding the android.jar file")).append(padOpt("-force-android-jar ARG", "Force Soot to use ARG as the path for the android.jar file.")).append(padOpt("-ast-metrics", "Compute AST Metrics if performing java to jimple")).append(padOpt("-src-prec ARG", "Sets source precedence to ARG files")).append(padVal("c class (default)", "Favour class files as Soot source")).append(padVal("only-class", "Use only class files as Soot source")).append(padVal("J jimple", "Favour Jimple files as Soot source")).append(padVal("java", "Favour Java files as Soot source")).append(padVal("apk", "Favour APK files as Soot source")).append(padVal("apk-class-jimple apk-c-j", "Favour APK files as Soot source, disregard Java files")).append(padVal("dotnet", "Favour .NET assemblies files as Soot source")).append(padOpt("-full-resolver", "Force transitive resolving of referenced classes")).append(padOpt("-ignore-methodsource-error", "Ignore errors from method source and return empty jimple body")).append(padOpt("-resolve-all-dotnet-methods", "Resolve all dotnet methods, such as unsafe methods")).append(padOpt("-allow-phantom-refs", "Allow unresolved classes; may cause errors")).append(padOpt("-allow-phantom-elms", "Allow phantom methods and fields in non-phantom classes")).append(padOpt("-allow-cg-errors", "Allow Errors during callgraph construction")).append(padOpt("-no-bodies-for-excluded", "Do not load bodies for excluded classes")).append(padOpt("-j2me", "Use J2ME mode; changes assignment of types")).append(padOpt("-main-class ARG", "Sets the main class for whole-program analysis.")).append(padOpt("-polyglot", "Use Java 1.4 Polyglot frontend instead of JastAdd")).append(padOpt("-permissive-resolving", "Use alternative sources when classes cannot be found using the normal resolving strategy")).append(padOpt("-drop-bodies-after-load", "Drop the method source after it has served its purpose of loading the method body")).append("\nOutput Options:\n").append(padOpt("-d ARG -output-dir ARG", "Store output files in ARG")).append(padOpt("-f ARG -output-format ARG", "Set output format for Soot")).append(padVal("J jimple", "Produce .jimple Files")).append(padVal("j jimp", "Produce .jimp (abbreviated Jimple) files")).append(padVal("S shimple", "Produce .shimple files")).append(padVal("s shimp", "Produce .shimp (abbreviated Shimple) files")).append(padVal("B baf", "Produce .baf files")).append(padVal("b", "Produce .b (abbreviated Baf) files")).append(padVal("G grimple", "Produce .grimple files")).append(padVal("g grimp", "Produce .grimp (abbreviated Grimp) files")).append(padVal("X xml", "Produce .xml Files")).append(padVal("dex", "Produce Dalvik Virtual Machine files")).append(padVal("force-dex", "Produce Dalvik DEX files")).append(padVal("n none", "Produce no output")).append(padVal("jasmin", "Produce .jasmin files")).append(padVal("c class (default)", "Produce .class Files")).append(padVal("d dava", "Produce dava-decompiled .java files")).append(padVal("t template", "Produce .java files with Jimple templates.")).append(padVal("a asm", "Produce .asm files as textual bytecode representation generated with the ASM back end.")).append(padOpt("-java-version ARG", "Force Java version of bytecode generated by Soot.")).append(padVal("default", "Let Soot determine Java version of generated bytecode.")).append(padVal("1.1 1", "Force Java 1.1 as output version.")).append(padVal("1.2 2", "Force Java 1.2 as output version.")).append(padVal("1.3 3", "Force Java 1.3 as output version.")).append(padVal("1.4 4", "Force Java 1.4 as output version.")).append(padVal("1.5 5", "Force Java 1.5 as output version.")).append(padVal("1.6 6", "Force Java 1.6 as output version.")).append(padVal("1.7 7", "Force Java 1.7 as output version.")).append(padVal("1.8 8", "Force Java 1.8 as output version.")).append(padVal("1.9 9", "Force Java 1.9 as output version (Experimental).")).append(padVal("1.10 10", "Force Java 1.10 as output version (Experimental).")).append(padVal("1.11 11", "Force Java 1.11 as output version (Experimental).")).append(padVal("1.12 12", "Force Java 1.12 as output version (Experimental).")).append(padOpt("-outjar, -output-jar", "Make output dir a Jar file instead of dir")).append(padOpt("-hierarchy-dirs", "Generate class hierarchy directories for Jimple/Shimple")).append(padOpt("-xml-attributes", "Save tags to XML attributes for Eclipse")).append(padOpt("-print-tags, -print-tags-in-output", "Print tags in output files after stmt")).append(padOpt("-no-output-source-file-attribute", "Don't output Source File Attribute when producing class files")).append(padOpt("-no-output-inner-classes-attribute", "Don't output inner classes attribute in class files")).append(padOpt("-dump-body ARG", "Dump the internal representation of each method before and after phase ARG")).append(padOpt("-dump-cfg ARG", "Dump the internal representation of each CFG constructed during phase ARG")).append(padOpt("-show-exception-dests", "Include exception destination edges as well as CFG edges in dumped CFGs")).append(padOpt("-gzip", "GZip IR output files")).append(padOpt("-force-overwrite", "Force Overwrite Output Files")).append("\nProcessing Options:\n").append(padOpt("-plugin ARG", "Load all plugins found in ARG")).append(padOpt("-wrong-staticness ARG", "Ignores or fixes errors due to wrong staticness")).append(padVal("fail", "Raise an error when wrong staticness is detected")).append(padVal("ignore", "Ignore errors caused by wrong staticness")).append(padVal("fix", "Transparently fix staticness errors")).append(padVal("fixstrict (default)", "Transparently fix staticness errors, but do not ignore remaining errors")).append(padOpt("-field-type-mismatches ARG", "Specifies how errors shall be handled when resolving field references with mismatching types")).append(padVal("fail", "Raise an error when a field type mismatch is detected")).append(padVal("ignore", "Ignore field type mismatches")).append(padVal("null (default)", "Return null in case of type mismatch")).append(padOpt("-p ARG -phase-option ARG", "Set PHASE 's OPT option to VALUE")).append(padOpt("-O, -optimize", "Perform intraprocedural optimizations")).append(padOpt("-W, -whole-optimize", "Perform whole program optimizations")).append(padOpt("-via-grimp", "Convert to bytecode via Grimp instead of via Baf")).append(padOpt("-via-shimple", "Enable Shimple SSA representation")).append(padOpt("-throw-analysis ARG", "")).append(padVal("pedantic", "Pedantically conservative throw analysis")).append(padVal("unit", "Unit Throw Analysis")).append(padVal("dalvik", "Dalvik Throw Analysis")).append(padVal("dotnet", "Dotnet Throw Analysis")).append(padVal("auto-select (default)", "Automatically Select Throw Analysis")).append(padOpt("-check-init-ta ARG -check-init-throw-analysis ARG", "")).append(padVal("auto (default)", "Automatically select a throw analysis")).append(padVal("pedantic", "Pedantically conservative throw analysis")).append(padVal("unit", "Unit Throw Analysis")).append(padVal("dalvik", "Dalvik Throw Analysis")).append(padVal("dotnet", "Dotnet Throw Analysis")).append(padOpt("-omit-excepting-unit-edges", "Omit CFG edges to handlers from excepting units which lack side effects")).append(padOpt("-trim-cfgs", "Trim unrealizable exceptional edges from CFGs")).append(padOpt("-ire, -ignore-resolution-errors", "Does not throw an exception when a program references an undeclared field or method.")).append("\nApplication Mode Options:\n").append(padOpt("-i ARG -include ARG", "Include classes in ARG as application classes")).append(padOpt("-x ARG -exclude ARG", "Exclude classes in ARG from application classes")).append(padOpt("-include-all", "Set default excluded packages to empty list")).append(padOpt("-dynamic-class ARG", "Note that ARG may be loaded dynamically")).append(padOpt("-dynamic-dir ARG", "Mark all classes in ARG as potentially dynamic")).append(padOpt("-dynamic-package ARG", "Marks classes in ARG as potentially dynamic")).append("\nInput Attribute Options:\n").append(padOpt("-keep-line-number", "Keep line number tables")).append(padOpt("-keep-bytecode-offset, -keep-offset", "Attach bytecode offset to IR")).append("\nOutput Attribute Options:\n").append(padOpt("-write-local-annotations", "Write out debug annotations on local names")).append("\nAnnotation Options:\n").append(padOpt("-annot-purity", "Emit purity attributes")).append(padOpt("-annot-nullpointer", "Emit null pointer attributes")).append(padOpt("-annot-arraybounds", "Emit array bounds check attributes")).append(padOpt("-annot-side-effect", "Emit side-effect attributes")).append(padOpt("-annot-fieldrw", "Emit field read/write attributes")).append("\nMiscellaneous Options:\n").append(padOpt("-time", "Report time required for transformations")).append(padOpt("-subtract-gc", "Subtract gc from time")).append(padOpt("-no-writeout-body-releasing", "Disables the release of method bodies after writeout. This flag is used internally.")).toString();
    }

    public String getPhaseList()
    {
        return (new StringBuilder()).append("").append(padOpt("jb", "Creates a JimpleBody for each method")).append(padVal("jb.dtr", "Reduces chains of catch-all traps")).append(padVal("jb.ese", "Removes empty switch statements")).append(padVal("jb.ls", "Local splitter: one local per DU-UD web")).append(padVal("jb.sils", "Splits primitive locals used as different types")).append(padVal("jb.a", "Aggregator: removes some unnecessary copies")).append(padVal("jb.ule", "Unused local eliminator")).append(padVal("jb.tr", "Assigns types to locals")).append(padVal("jb.ulp", "Local packer: minimizes number of locals")).append(padVal("jb.lns", "Local name standardizer")).append(padVal("jb.cp", "Copy propagator")).append(padVal("jb.dae", "Dead assignment eliminator")).append(padVal("jb.cp-ule", "Post-copy propagation unused local eliminator")).append(padVal("jb.lp", "Local packer: minimizes number of locals")).append(padVal("jb.ne", "Nop eliminator")).append(padVal("jb.uce", "Unreachable code eliminator")).append(padVal("jb.tt", "Trap Tightener")).append(padVal("jb.cbf", "Conditional branch folder")).append(padOpt("jj", "Creates a JimpleBody for each method directly from source")).append(padVal("jj.ls", "Local splitter: one local per DU-UD web")).append(padVal("jj.sils", "Splits primitive locals used as different types")).append(padVal("jj.a", "Aggregator: removes some unnecessary copies")).append(padVal("jj.ule", "Unused local eliminator")).append(padVal("jj.tr", "Assigns types to locals")).append(padVal("jj.ulp", "Local packer: minimizes number of locals")).append(padVal("jj.lns", "Local name standardizer")).append(padVal("jj.cp", "Copy propagator")).append(padVal("jj.dae", "Dead assignment eliminator")).append(padVal("jj.cp-ule", "Post-copy propagation unused local eliminator")).append(padVal("jj.lp", "Local packer: minimizes number of locals")).append(padVal("jj.ne", "Nop eliminator")).append(padVal("jj.uce", "Unreachable code eliminator")).append(padOpt("wjpp", "Whole Jimple Pre-processing Pack")).append(padVal("wjpp.cimbt", "Replaces base objects of calls to Method.invoke() that are string constants by locals")).append(padOpt("wspp", "Whole Shimple Pre-processing Pack")).append(padOpt("cg", "Call graph constructor")).append(padVal("cg.cha", "Builds call graph using Class Hierarchy Analysis")).append(padVal("cg.spark", "Spark points-to analysis framework")).append(padVal("cg.paddle", "Paddle points-to analysis framework")).append(padOpt("wstp", "Whole-shimple transformation pack")).append(padOpt("wsop", "Whole-shimple optimization pack")).append(padOpt("wjtp", "Whole-jimple transformation pack")).append(padVal("wjtp.mhp", "Determines what statements may be run concurrently")).append(padVal("wjtp.tn", "Finds critical sections, allocates locks")).append(padVal("wjtp.rdc", "Rename duplicated classes when the file system is not case sensitive")).append(padOpt("wjop", "Whole-jimple optimization pack")).append(padVal("wjop.smb", "Static method binder: Devirtualizes monomorphic calls")).append(padVal("wjop.si", "Static inliner: inlines monomorphic calls")).append(padOpt("wjap", "Whole-jimple annotation pack: adds interprocedural tags")).append(padVal("wjap.ra", "Rectangular array finder")).append(padVal("wjap.umt", "Tags all unreachable methods")).append(padVal("wjap.uft", "Tags all unreachable fields")).append(padVal("wjap.tqt", "Tags all qualifiers that could be tighter")).append(padVal("wjap.cgg", "Creates graphical call graph.")).append(padVal("wjap.purity", "Emit purity attributes")).append(padOpt("shimple", "Sets parameters for Shimple SSA form")).append(padOpt("stp", "Shimple transformation pack")).append(padOpt("sop", "Shimple optimization pack")).append(padVal("sop.cpf", "Shimple constant propagator and folder")).append(padOpt("jtp", "Jimple transformation pack: intraprocedural analyses added to Soot")).append(padOpt("jop", "Jimple optimization pack (intraprocedural)")).append(padVal("jop.cse", "Common subexpression eliminator")).append(padVal("jop.bcm", "Busy code motion: unaggressive partial redundancy elimination")).append(padVal("jop.lcm", "Lazy code motion: aggressive partial redundancy elimination")).append(padVal("jop.cp", "Copy propagator")).append(padVal("jop.cpf", "Constant propagator and folder")).append(padVal("jop.cbf", "Conditional branch folder")).append(padVal("jop.dae", "Dead assignment eliminator")).append(padVal("jop.nce", "Null Check Eliminator")).append(padVal("jop.uce1", "Unreachable code eliminator, pass 1")).append(padVal("jop.ubf1", "Unconditional branch folder, pass 1")).append(padVal("jop.uce2", "Unreachable code eliminator, pass 2")).append(padVal("jop.ubf2", "Unconditional branch folder, pass 2")).append(padVal("jop.ule", "Unused local eliminator")).append(padOpt("jap", "Jimple annotation pack: adds intraprocedural tags")).append(padVal("jap.npc", "Null pointer checker")).append(padVal("jap.npcolorer", "Null pointer colourer: tags references for eclipse")).append(padVal("jap.abc", "Array bound checker")).append(padVal("jap.profiling", "Instruments null pointer and array checks")).append(padVal("jap.sea", "Side effect tagger")).append(padVal("jap.fieldrw", "Field read/write tagger")).append(padVal("jap.cgtagger", "Call graph tagger")).append(padVal("jap.parity", "Parity tagger")).append(padVal("jap.pat", "Colour-codes method parameters that may be aliased")).append(padVal("jap.lvtagger", "Creates color tags for live variables")).append(padVal("jap.rdtagger", "Creates link tags for reaching defs")).append(padVal("jap.che", "Indicates whether cast checks can be eliminated")).append(padVal("jap.umt", "Inserts assertions into unreachable methods")).append(padVal("jap.lit", "Tags loop invariants")).append(padVal("jap.aet", "Tags statements with sets of available expressions")).append(padVal("jap.dmt", "Tags dominators of statement")).append(padOpt("gb", "Creates a GrimpBody for each method")).append(padVal("gb.a1", "Aggregator: removes some copies, pre-folding")).append(padVal("gb.cf", "Constructor folder")).append(padVal("gb.a2", "Aggregator: removes some copies, post-folding")).append(padVal("gb.ule", "Unused local eliminator")).append(padOpt("gop", "Grimp optimization pack")).append(padOpt("bb", "Creates Baf bodies")).append(padVal("bb.lso", "Load store optimizer")).append(padVal("bb.sco", "Store chain optimizer")).append(padVal("bb.pho", "Peephole optimizer")).append(padVal("bb.ule", "Unused local eliminator")).append(padVal("bb.lp", "Local packer: minimizes number of locals")).append(padVal("bb.ne", "Nop eliminator")).append(padOpt("bop", "Baf optimization pack")).append(padOpt("tag", "Tag aggregator: turns tags into attributes")).append(padVal("tag.ln", "Line number aggregator")).append(padVal("tag.an", "Array bounds and null pointer check aggregator")).append(padVal("tag.dep", "Dependence aggregator")).append(padVal("tag.fieldrw", "Field read/write aggregator")).append(padOpt("db", "Dummy phase to store options for Dava")).append(padVal("db.transformations", "The Dava back-end with all its transformations")).append(padVal("db.renamer", "Apply heuristics based naming of local variables")).append(padVal("db.deobfuscate", "Apply de-obfuscation analyses")).append(padVal("db.force-recompile", "Try to get recompilable code.")).toString();
    }

    public String getPhaseHelp(String phaseName)
    {
        if(phaseName.equals("jb"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nJimple Body Creation creates a JimpleBody for each input method, \nusing either asm, to read .class files, or the jimple parser, to \nread .jimple files.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("use-original-names (false)", "")).append(padOpt("preserve-source-annotations (false)", "")).append(padOpt("stabilize-local-names (false)", "")).append(padOpt("model-lambdametafactory (true)", "Replace dynamic invoke instructions to the LambdaMetafactory by static invokes to a synthetic LambdaMetafactory implementation.")).toString();
        if(phaseName.equals("jb.dtr"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis transformer detects cases in which the same code block is \ncovered by two different catch all traps with different \nexception handlers (A and B), and if there is at the same time a \nthird catch all trap that covers the second handler B and jumps \nto A, then the second trap is unnecessary, because it is already \ncovered by a combination of the other two traps. This \ntransformer removes the unnecessary trap.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.ese"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Empty Switch Eliminator detects and removes switch \nstatements that have no data labels. Instead, the code is \ntransformed to contain a single jump statement to the default \nlabel.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.ls"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Splitter identifies DU-UD webs for local variables and \nintroduces new variables so that each disjoint web is associated \nwith a single local.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.sils"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\n\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.a"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Jimple Local Aggregator removes some unnecessary copies by \ncombining local variables. Essentially, it finds definitions \nwhich have only a single use and, if it is safe to do so, \nremoves the original definition after replacing the use with the \ndefinition's right-hand side. At this stage in JimpleBody \nconstruction, local aggregation serves largely to remove the \ncopies to and from stack variables which simulate load and store \ninstructions in the original bytecode.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("jb.ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unused Local Eliminator removes any unused locals from the \nmethod.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.tr"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Type Assigner gives local variables types which will \naccommodate the values stored in them over the course of the \nmethod.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("use-older-type-assigner (false)", "Enables the older type assigner")).append(padOpt("compare-type-assigners (false)", "Compares Ben Bellamy's and the older type assigner")).append(padOpt("ignore-nullpointer-dereferences (false)", "Ignores virtual method calls on base objects that may only be null")).toString();
        if(phaseName.equals("jb.ulp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unsplit-originals Local Packer executes only when the \n`use-original-names' option is chosen for the `jb' phase. The \nLocal Packer attempts to minimize the number of local variables \nrequired in a method by reusing the same variable for disjoint \nDU-UD webs. Conceptually, it is the inverse of the Local \nSplitter.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("unsplit-original-locals (true)", "")).toString();
        if(phaseName.equals("jb.lns"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Name Standardizer assigns generic names to local \nvariables.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (false)", "")).append(padOpt("sort-locals (false)", "Specifies whether the locals shall be ordered.")).toString();
        if(phaseName.equals("jb.cp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase performs cascaded copy propagation. If the propagator \nencounters situations of the form: A: a = ...; ... B: x = a; ... \nC: ... = ... x; where a and x are each defined only once (at A \nand B, respectively), then it can propagate immediately without \nchecking between B and C for redefinitions of a. In this case \nthe propagator is global. Otherwise, if a has multiple \ndefinitions then the propagator checks for redefinitions and \npropagates copies only within extended basic blocks.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-regular-locals (false)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("jb.dae"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Dead Assignment Eliminator eliminates assignment statements \nto locals whose values are not subsequently used, unless \nevaluating the right-hand side of the assignment may cause \nside-effects.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("jb.cp-ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase removes any locals that are unused after copy \npropagation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.lp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Packer attempts to minimize the number of local \nvariables required in a method by reusing the same variable for \ndisjoint DU-UD webs. Conceptually, it is the inverse of the \nLocal Splitter.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("unsplit-original-locals (false)", "")).toString();
        if(phaseName.equals("jb.ne"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Nop Eliminator removes nop statements from the method.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jb.uce"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unreachable Code Eliminator removes unreachable code and \ntraps whose catch blocks are empty.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("remove-unreachable-traps (true)", "")).toString();
        if(phaseName.equals("jb.tt"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Trap Tightener changes the area protected by each exception \nhandler, so that it begins with the first instruction in the old \nprotected area which is actually capable of throwing an \nexception caught by the handler, and ends just after the last \ninstruction in the old protected area which can throw an \nexception caught by the handler. This reduces the chance of \nproducing unverifiable code as a byproduct of pruning \nexceptional control flow within CFGs.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jb.cbf"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Conditional Branch Folder statically evaluates the \nconditional expression of Jimple if statements. If the condition \nis identically true or false, the Folder replaces the \nconditional branch statement with an unconditional goto \nstatement.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jj"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nJimple Body Creation creates a JimpleBody for each input method, \nusing polyglot, to read .java files.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("use-original-names (true)", "")).toString();
        if(phaseName.equals("jj.ls"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Splitter identifies DU-UD webs for local variables and \nintroduces new variables so that each disjoint web is associated \nwith a single local.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jj.sils"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\n\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jj.a"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Jimple Local Aggregator removes some unnecessary copies by \ncombining local variables. Essentially, it finds definitions \nwhich have only a single use and, if it is safe to do so, \nremoves the original definition after replacing the use with the \ndefinition's right-hand side. At this stage in JimpleBody \nconstruction, local aggregation serves largely to remove the \ncopies to and from stack variables which simulate load and store \ninstructions in the original bytecode.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("jj.ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unused Local Eliminator removes any unused locals from the \nmethod.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jj.tr"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Type Assigner gives local variables types which will \naccommodate the values stored in them over the course of the \nmethod.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jj.ulp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unsplit-originals Local Packer executes only when the \n`use-original-names' option is chosen for the `jb' phase. The \nLocal Packer attempts to minimize the number of local variables \nrequired in a method by reusing the same variable for disjoint \nDU-UD webs. Conceptually, it is the inverse of the Local \nSplitter.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("unsplit-original-locals (false)", "")).toString();
        if(phaseName.equals("jj.lns"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Name Standardizer assigns generic names to local \nvariables.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (false)", "")).toString();
        if(phaseName.equals("jj.cp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase performs cascaded copy propagation. If the propagator \nencounters situations of the form: A: a = ...; ... B: x = a; ... \nC: ... = ... x; where a and x are each defined only once (at A \nand B, respectively), then it can propagate immediately without \nchecking between B and C for redefinitions of a. In this case \nthe propagator is global. Otherwise, if a has multiple \ndefinitions then the propagator checks for redefinitions and \npropagates copies only within extended basic blocks.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-regular-locals (false)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("jj.dae"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Dead Assignment Eliminator eliminates assignment statements \nto locals whose values are not subsequently used, unless \nevaluating the right-hand side of the assignment may cause \nside-effects.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("jj.cp-ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase removes any locals that are unused after copy \npropagation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jj.lp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Packer attempts to minimize the number of local \nvariables required in a method by reusing the same variable for \ndisjoint DU-UD webs. Conceptually, it is the inverse of the \nLocal Splitter.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("unsplit-original-locals (false)", "")).toString();
        if(phaseName.equals("jj.ne"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Nop Eliminator removes nop statements from the method.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jj.uce"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unreachable Code Eliminator removes unreachable code and \ntraps whose catch blocks are empty.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("wjpp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis pack allows you to insert pre-processors that are run \nbefore call-graph construction. Only enabled in whole-program \nmode.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("wjpp.cimbt"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nWhen using the types-for-invoke option of the cg phase, problems \nmight occur if the base object of a call to Method.invoke() (the \nfirst argument) is a string constant. This option replaces all \nstring constants of such calls by locals and, therefore, allows \nthe static resolution of reflective call targets on constant \nstring objects.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("verbose (false)", "")).toString();
        if(phaseName.equals("wspp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis pack allows you to insert pre-processors that are run \nbefore call-graph construction. Only enabled in whole-program \nShimple mode. In an unmodified copy of Soot, this pack is empty.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("cg"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Call Graph Constructor computes a call graph for whole \nprogram analysis. When this pack finishes, a call graph is \navailable in the Scene. The different phases in this pack are \ndifferent ways to construct the call graph. Exactly one phase in \nthis pack must be enabled; Soot will raise an error otherwise.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("safe-forname (false)", "Handle Class.forName() calls conservatively")).append(padOpt("safe-newinstance (false)", "Handle Class.newInstance() calls conservatively")).append(padOpt("library", "Specifies whether the target classes should be treated as an application or a library.")).append(padVal("disabled (default)", "Call(and pointer assignment) graph construction treat the target classes as application starting from the entry points.")).append(padVal("any-subtype", "In this mode types of any accessible field, method parameter, this local, or caugth exception is set to any possible sub type according to the class hierarchy of the target library.")).append(padVal("signature-resolution", "In this mode types of any accessible field, method parameter, this local, or caugth exception is set to any possible sub type according to a possible extended class hierarchy of the target library.")).append(padOpt("verbose (false)", "Print warnings about where the call graph may be incomplete")).append(padOpt("jdkver (3)", "JDK version for native methods")).append(padOpt("all-reachable (false)", "Assume all methods of application classes are reachable.")).append(padOpt("implicit-entry (true)", "Include methods called implicitly by the VM as entry points")).append(padOpt("trim-clinit (true)", "Removes redundant static initializer calls")).append(padOpt("reflection-log", "Uses a reflection log to resolve reflective calls.")).append(padOpt("guards (ignore)", "Describes how to guard the program from unsound assumptions.")).append(padOpt("types-for-invoke (false)", "Uses reaching types inferred by the pointer analysis to resolve reflective calls.")).append(padOpt("resolve-all-abstract-invokes (false)", "Causes methods invoked on abstract classes to be resolved even if there are no non-abstract children of the classes in the Scene.")).toString();
        if(phaseName.equals("cg.cha"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase uses Class Hierarchy Analysis to generate a call \ngraph.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("verbose (false)", "Print statistics about the resulting call graph")).append(padOpt("apponly (false)", "Consider only application classes")).toString();
        if(phaseName.equals("cg.spark"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nSpark is a flexible points-to analysis framework. Aside from \nbuilding a call graph, it also generates information about the \ntargets of pointers. For details about Spark, please see Ondrej \nLhotak's M.Sc. thesis.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("verbose (false)", "Print detailed information about the execution of Spark")).append(padOpt("ignore-types (false)", "Make Spark completely ignore declared types of variables")).append(padOpt("force-gc (false)", "Force garbage collection for measuring memory usage")).append(padOpt("pre-jimplify (false)", "Jimplify all methods before starting Spark")).append(padOpt("apponly (false)", "Consider only application classes")).append(padOpt("vta (false)", "Emulate Variable Type Analysis")).append(padOpt("rta (false)", "Emulate Rapid Type Analysis")).append(padOpt("field-based (false)", "Use a field-based rather than field-sensitive representation")).append(padOpt("types-for-sites (false)", "Represent objects by their actual type rather than allocation site")).append(padOpt("merge-stringbuffer (true)", "Represent all StringBuffers as one object")).append(padOpt("string-constants (false)", "Propagate all string constants, not just class names")).append(padOpt("simulate-natives (true)", "Simulate effects of native methods in standard class library")).append(padOpt("empties-as-allocs (false)", "Treat singletons for empty sets etc. as allocation sites")).append(padOpt("simple-edges-bidirectional (false)", "Equality-based analysis between variable nodes")).append(padOpt("on-fly-cg (true)", "Build call graph as receiver types become known")).append(padOpt("simplify-offline (false)", "Collapse single-entry subgraphs of the PAG")).append(padOpt("simplify-sccs (false)", "Collapse strongly-connected components of the PAG")).append(padOpt("ignore-types-for-sccs (false)", "Ignore declared types when determining node equivalence for SCCs")).append(padOpt("propagator", "Select propagation algorithm")).append(padVal("iter", "Simple iterative algorithm")).append(padVal("worklist (default)", "Fast, worklist-based algorithm")).append(padVal("cycle", "Unfinished on-the-fly cycle detection algorithm")).append(padVal("merge", "Unfinished field reference merging algorithms")).append(padVal("alias", "Alias-edge based algorithm")).append(padVal("none", "Disable propagation")).append(padOpt("set-impl", "Select points-to set implementation")).append(padVal("hash", "Use Java HashSet")).append(padVal("bit", "Bit vector")).append(padVal("hybrid", "Hybrid representation using bit vector for large sets")).append(padVal("array", "Sorted array representation")).append(padVal("heintze", "Heintze's shared bit-vector and overflow list representation")).append(padVal("sharedlist", "Shared list representation")).append(padVal("double (default)", "Double set representation for incremental propagation")).append(padOpt("double-set-old", "Select implementation of points-to set for old part of double set")).append(padVal("hash", "Use Java HashSet")).append(padVal("bit", "Bit vector")).append(padVal("hybrid (default)", "Hybrid representation using bit vector for large sets")).append(padVal("array", "Sorted array representation")).append(padVal("heintze", "Heintze's shared bit-vector and overflow list representation")).append(padVal("sharedlist", "Shared list representation")).append(padOpt("double-set-new", "Select implementation of points-to set for new part of double set")).append(padVal("hash", "Use Java HashSet")).append(padVal("bit", "Bit vector")).append(padVal("hybrid (default)", "Hybrid representation using bit vector for large sets")).append(padVal("array", "Sorted array representation")).append(padVal("heintze", "Heintze's shared bit-vector and overflow list representation")).append(padVal("sharedlist", "Shared list representation")).append(padOpt("dump-html (false)", "Dump pointer assignment graph to HTML for debugging")).append(padOpt("dump-pag (false)", "Dump pointer assignment graph for other solvers")).append(padOpt("dump-solution (false)", "Dump final solution for comparison with other solvers")).append(padOpt("topo-sort (false)", "Sort variable nodes in dump")).append(padOpt("dump-types (true)", "Include declared types in dump")).append(padOpt("class-method-var (true)", "In dump, label variables by class and method")).append(padOpt("dump-answer (false)", "Dump computed reaching types for comparison with other solvers")).append(padOpt("add-tags (false)", "Output points-to results in tags for viewing with the Jimple")).append(padOpt("set-mass (false)", "Calculate statistics about points-to set sizes")).append(padOpt("cs-demand (false)", "After running Spark, refine points-to sets on demand with context information")).append(padOpt("lazy-pts (true)", "Create lazy points-to sets that create context information only when needed.")).append(padOpt("traversal (75000)", "Make the analysis traverse at most this number of nodes per query.")).append(padOpt("passes (10)", "Perform at most this number of refinement iterations.")).append(padOpt("geom-pta (false)", "This switch enables/disables the geometric analysis.")).append(padOpt("geom-encoding (Geom)", "Encoding methodology")).append(padVal("Geom (default)", "Geometric Encoding")).append(padVal("HeapIns", "Heap Insensitive Encoding")).append(padVal("PtIns", "PtIns")).append(padOpt("geom-worklist (PQ)", "Worklist type")).append(padVal("PQ (default)", "Priority Queue")).append(padVal("FIFO", "FIFO Queue")).append(padOpt("geom-dump-verbose ()", "Filename for detailed execution log")).append(padOpt("geom-verify-name ()", "Filename for verification file")).append(padOpt("geom-eval (0)", "Precision evaluation methodologies")).append(padOpt("geom-trans (false)", "Transform to context-insensitive result")).append(padOpt("geom-frac-base (40)", "Fractional parameter for precision/performance trade-off")).append(padOpt("geom-blocking (true)", "Enable blocking strategy for recursive calls")).append(padOpt("geom-runs (1)", "Iterations of analysis")).append(padOpt("geom-app-only (true)", "Processing pointers that impact pointers in application code only")).toString();
        if(phaseName.equals("cg.paddle"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nPaddle is a BDD-based interprocedural analysis framework. It \nincludes points-to analysis, call graph construction, and \nvarious client analyses.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("verbose (false)", "Print detailed information about the execution of Paddle")).append(padOpt("conf", "Select Paddle configuration")).append(padVal("ofcg (default)", "On-the fly call graph")).append(padVal("cha", "CHA only")).append(padVal("cha-aot", "CHA ahead-of-time callgraph")).append(padVal("ofcg-aot", "OFCG-AOT callgraph")).append(padVal("cha-context-aot", "CHA-Context-AOT callgraph")).append(padVal("ofcg-context-aot", "OFCG-Context-AOT callgraph")).append(padVal("cha-context", "CHA-Context callgraph")).append(padVal("ofcg-context", "OFCG-Context callgraph")).append(padOpt("bdd (false)", "Use BDD version of Paddle")).append(padOpt("order (32)", "")).append(padOpt("dynamic-order", "")).append(padOpt("profile (false)", "Profile BDDs using JeddProfiler")).append(padOpt("verbosegc (false)", "Print memory usage at each BDD garbage collection.")).append(padOpt("q", "Select queue implementation")).append(padVal("auto (default)", "Select queue implementation based on bdd option")).append(padVal("trad", "Normal worklist queue implementation")).append(padVal("bdd", "BDD-based queue implementation")).append(padVal("debug", "Debugging queue implementation")).append(padVal("trace", "Tracing queue implementation")).append(padVal("numtrace", "Number-tracing queue implementation")).append(padOpt("backend", "Select BDD backend")).append(padVal("auto (default)", "Select backend based on bdd option")).append(padVal("buddy", "BuDDy backend")).append(padVal("cudd", "CUDD backend")).append(padVal("sable", "SableJBDD backend")).append(padVal("javabdd", "JavaBDD backend")).append(padVal("none", "No BDDs")).append(padOpt("bdd-nodes (0)", "Number of BDD nodes to allocate (0=unlimited)")).append(padOpt("ignore-types (false)", "Make Paddle completely ignore declared types of variables")).append(padOpt("pre-jimplify (false)", "Jimplify all methods before starting Paddle")).append(padOpt("context", "Select context-sensitivity level")).append(padVal("insens (default)", "Builds a context-insensitive call graph")).append(padVal("1cfa", "Builds a 1-CFA call graph")).append(padVal("kcfa", "Builds a k-CFA call graph")).append(padVal("objsens", "Builds an object-sensitive call graph")).append(padVal("kobjsens", "Builds a k-object-sensitive call graph")).append(padVal("uniqkobjsens", "Builds a unique-k-object-sensitive call graph")).append(padVal("threadkobjsens", "Experimental option for thread-entry-point sensitivity")).append(padOpt("k (2)", "")).append(padOpt("context-heap (false)", "Treat allocation sites context-sensitively")).append(padOpt("rta (false)", "Emulate Rapid Type Analysis")).append(padOpt("field-based (false)", "Use a field-based rather than field-sensitive representation")).append(padOpt("types-for-sites (false)", "Represent objects by their actual type rather than allocation site")).append(padOpt("merge-stringbuffer (true)", "Represent all StringBuffers as one object")).append(padOpt("string-constants (false)", "Propagate all string constants, not just class names")).append(padOpt("simulate-natives (true)", "Simulate effects of native methods in standard class library")).append(padOpt("global-nodes-in-natives (false)", "Use global node to model variables in simulations of native methods")).append(padOpt("simple-edges-bidirectional (false)", "Equality-based analysis between variable nodes")).append(padOpt("this-edges (false)", "Use pointer assignment edges to model this parameters")).append(padOpt("precise-newinstance (true)", "Make newInstance only allocate objects of dynamic classes")).append(padOpt("propagator", "Select propagation algorithm")).append(padVal("auto (default)", "Select propagation algorithm based on bdd option")).append(padVal("iter", "Simple iterative algorithm")).append(padVal("worklist", "Fast, worklist-based algorithm")).append(padVal("alias", "Alias-edge based algorithm")).append(padVal("bdd", "BDD-based propagator")).append(padVal("incbdd", "Incrementalized BDD-based propagator")).append(padOpt("set-impl", "Select points-to set implementation")).append(padVal("hash", "Use Java HashSet")).append(padVal("bit", "Bit vector")).append(padVal("hybrid", "Hybrid representation using bit vector for large sets")).append(padVal("array", "Sorted array representation")).append(padVal("heintze", "Heintze's shared bit-vector and overflow list representation")).append(padVal("double (default)", "Double set representation for incremental propagation")).append(padOpt("double-set-old", "Select implementation of points-to set for old part of double set")).append(padVal("hash", "Use Java HashSet")).append(padVal("bit", "Bit vector")).append(padVal("hybrid (default)", "Hybrid representation using bit vector for large sets")).append(padVal("array", "Sorted array representation")).append(padVal("heintze", "Heintze's shared bit-vector and overflow list representation")).append(padOpt("double-set-new", "Select implementation of points-to set for new part of double set")).append(padVal("hash", "Use Java HashSet")).append(padVal("bit", "Bit vector")).append(padVal("hybrid (default)", "Hybrid representation using bit vector for large sets")).append(padVal("array", "Sorted array representation")).append(padVal("heintze", "Heintze's shared bit-vector and overflow list representation")).append(padOpt("context-counts (false)", "Print number of contexts for each method")).append(padOpt("total-context-counts (false)", "Print total number of contexts")).append(padOpt("method-context-counts (false)", "Print number of contexts for each method")).append(padOpt("set-mass (false)", "Calculate statistics about points-to set sizes")).append(padOpt("number-nodes (true)", "Print node numbers in dumps")).toString();
        if(phaseName.equals("wstp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nSoot can perform whole-program analyses. In whole-shimple mode, \nSoot applies the contents of the Whole-Shimple Transformation \nPack to the scene as a whole after constructing a call graph for \nthe program. In an unmodified copy of Soot the Whole-Shimple \nTransformation Pack is empty.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("wsop"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nIf Soot is running in whole shimple mode and the Whole-Shimple \nOptimization Pack is enabled, the pack's transformations are \napplied to the scene as a whole after construction of the call \ngraph and application of any enabled Whole-Shimple \nTransformations. In an unmodified copy of Soot the Whole-Shimple \nOptimization Pack is empty.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjtp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nSoot can perform whole-program analyses. In whole-program mode, \nSoot applies the contents of the Whole-Jimple Transformation \nPack to the scene as a whole after constructing a call graph for \nthe program.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("wjtp.mhp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nMay Happen in Parallel (MHP) Analyses determine what program \nstatements may be run by different threads concurrently. This \nphase does not perform any transformation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjtp.tn"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Lock Allocator finds critical sections (synchronized \nregions) in Java programs and assigns locks for execution on \nboth optimistic and pessimistic JVMs. It can also be used to \nanalyze the existing locks.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("locking-scheme", "Selects the granularity of the generated lock allocation")).append(padVal("medium-grained (default)", "Use a runtime object for synchronization where possible")).append(padVal("coarse-grained", "Use static objects for synchronization")).append(padVal("single-static", "Use just one static synchronization object for all transactional regions")).append(padVal("leave-original", "Analyse the existing lock structure without making changes")).append(padOpt("avoid-deadlock (true)", "Perform Deadlock Avoidance")).append(padOpt("open-nesting (true)", "Use an open nesting model")).append(padOpt("do-mhp (true)", "Perform a May-Happen-in-Parallel analysis")).append(padOpt("do-tlo (true)", "Perform a Local-Objects analysis")).append(padOpt("print-graph (false)", "Print topological graph of transactions")).append(padOpt("print-table (false)", "Print table of transactions")).append(padOpt("print-debug (false)", "Print debugging info")).toString();
        if(phaseName.equals("wjtp.rdc"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nRename duplicated classes when the file system is not case \nsensitive. If the file system is case sensitive, this phase does \nnothing.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("fcn fixed-class-names", "Set ARG for the fixed class names.")).toString();
        if(phaseName.equals("wjop"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nIf Soot is running in whole program mode and the Whole-Jimple \nOptimization Pack is enabled, the pack's transformations are \napplied to the scene as a whole after construction of the call \ngraph and application of any enabled Whole-Jimple \nTransformations.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjop.smb"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Static Method Binder statically binds monomorphic call \nsites. That is, it searches the call graph for virtual method \ninvocations that can be determined statically to call only a \nsingle implementation of the called method. Then it replaces \nsuch virtual invocations with invocations of a static copy of \nthe single called implementation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("insert-null-checks (true)", "")).append(padOpt("insert-redundant-casts (true)", "")).append(padOpt("allowed-modifier-changes", "")).append(padVal("unsafe (default)", "")).append(padVal("safe", "")).append(padVal("none", "")).toString();
        if(phaseName.equals("wjop.si"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Static Inliner visits all call sites in the call graph in a \nbottom-up fashion, replacing monomorphic calls with inlined \ncopies of the invoked methods.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("rerun-jb (true)", "")).append(padOpt("insert-null-checks (true)", "")).append(padOpt("insert-redundant-casts (true)", "")).append(padOpt("allowed-modifier-changes", "")).append(padVal("unsafe (default)", "")).append(padVal("safe", "")).append(padVal("none", "")).append(padOpt("expansion-factor (3)", "")).append(padOpt("max-container-size (5000)", "")).append(padOpt("max-inlinee-size (20)", "")).toString();
        if(phaseName.equals("wjap"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nSome analyses do not transform Jimple body directly, but \nannotate statements or values with tags. Whole-Jimple annotation \npack provides a place for annotation-oriented analyses in whole \nprogram mode.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("wjap.ra"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Rectangular Array Finder traverses Jimple statements based \non the static call graph, and finds array variables which always \nhold rectangular two-dimensional array objects. In Java, a \nmulti-dimensional array is an array of arrays, which means the \nshape of the array can be ragged. Nevertheless, many \napplications use rectangular arrays. Knowing that an array is \nrectangular can be very helpful in proving safe array bounds \nchecks. The Rectangular Array Finder does not change the program \nbeing analyzed. Its results are used by the Array Bound Checker.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjap.umt"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nUses the call graph to determine which methods are unreachable \nand adds color tags so they can be highlighted in a source \nbrowser.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjap.uft"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nUses the call graph to determine which fields are unreachable \nand adds color tags so they can be highlighted in a source \nbrowser.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjap.tqt"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nDetermines which methods and fields have qualifiers that could \nbe tightened. For example: if a field or method has the \nqualifier of public but is only used within the declaring class \nit could be private. This, this field or method is tagged with \ncolor tags so that the results can be highlighted in a source \nbrowser.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("wjap.cgg"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nCreates graphical call graph.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("show-lib-meths (false)", "")).toString();
        if(phaseName.equals("wjap.purity"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nPurity anaysis implemented by Antoine Mine and based on the \npaper A Combined Pointer and Purity Analysis for Java Programs \nby Alexandru Salcianu and Martin Rinard.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("dump-summaries (true)", "")).append(padOpt("dump-cg (false)", "")).append(padOpt("dump-intra (false)", "")).append(padOpt("print (true)", "")).append(padOpt("annotate (true)", "Marks pure methods with a purity bytecode attribute")).append(padOpt("verbose (false)", "")).toString();
        if(phaseName.equals("shimple"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nShimple Control sets parameters which apply throughout the \ncreation and manipulation of Shimple bodies. Shimple is Soot's \nSSA representation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("node-elim-opt (true)", "Node elimination optimizations")).append(padOpt("standard-local-names (false)", "Uses naming scheme of the Local Name Standardizer.")).append(padOpt("extended (false)", "Compute extended SSA (SSI) form.")).append(padOpt("debug (false)", "Enables debugging output, if any.")).toString();
        if(phaseName.equals("stp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nWhen the Shimple representation is produced, Soot applies the \ncontents of the Shimple Transformation Pack to each method under \nanalysis. This pack contains no transformations in an unmodified \nversion of Soot.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("sop"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Shimple Optimization Pack contains transformations that \nperform optimizations on Shimple, Soot's SSA representation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("sop.cpf"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nA powerful constant propagator and folder based on an algorithm \nsketched by Cytron et al that takes conditional control flow \ninto account. This optimization demonstrates some of the \nbenefits of SSA -- particularly the fact that Phi nodes \nrepresent natural merge points in the control flow.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("prune-cfg (true)", "Take advantage of CFG optimization opportunities.")).toString();
        if(phaseName.equals("jtp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nSoot applies the contents of the Jimple Transformation Pack to \neach method under analysis. This pack contains no \ntransformations in an unmodified version of Soot.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jop"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nWhen Soot's Optimize option is on, Soot applies the Jimple \nOptimization Pack to every JimpleBody in application classes. \nThis section lists the default transformations in the Jimple \nOptimization Pack.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "Eliminates common subexpressions")).toString();
        if(phaseName.equals("jop.cse"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Common Subexpression Eliminator runs an available \nexpressions analysis on the method body, then eliminates common \nsubexpressions. This implementation is especially slow, as it \nruns on individual statements rather than on basic blocks. A \nbetter implementation (which would find most common \nsubexpressions, but not all) would use basic blocks instead. \nThis implementation is also slow because the flow universe is \nexplicitly created; it need not be. A better implementation \nwould implicitly compute the kill sets at every node. Because of \nits current slowness, this transformation is not enabled by \ndefault.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("naive-side-effect (false)", "Use naive side effect analysis even if interprocedural information is available")).toString();
        if(phaseName.equals("jop.bcm"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nBusy Code Motion is a straightforward implementation of Partial \nRedundancy Elimination. This implementation is not very \naggressive. Lazy Code Motion is an improved version which should \nbe used instead of Busy Code Motion.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("naive-side-effect (false)", "Use a naive side effect analysis even if interprocedural information is available")).toString();
        if(phaseName.equals("jop.lcm"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nLazy Code Motion is an enhanced version of Busy Code Motion, a \nPartial Redundancy Eliminator. Before doing Partial Redundancy \nElimination, this optimization performs loop inversion (turning \nwhile loops into do while loops inside an if statement). This \nallows the Partial Redundancy Eliminator to optimize loop \ninvariants of while loops.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("safety", "")).append(padVal("safe (default)", "")).append(padVal("medium", "")).append(padVal("unsafe", "")).append(padOpt("unroll (true)", "")).append(padOpt("naive-side-effect (false)", "Use a naive side effect analysis even if interprocedural information is available")).toString();
        if(phaseName.equals("jop.cp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase performs cascaded copy propagation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-regular-locals (false)", "")).append(padOpt("only-stack-locals (false)", "")).toString();
        if(phaseName.equals("jop.cpf"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Jimple Constant Propagator and Folder evaluates any \nexpressions consisting entirely of compile-time constants, for \nexample 2 * 3, and replaces the expression with the constant \nresult, in this case 6.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jop.cbf"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Conditional Branch Folder statically evaluates the \nconditional expression of Jimple if statements. If the condition \nis identically true or false, the Folder replaces the \nconditional branch statement with an unconditional goto \nstatement.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jop.dae"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Dead Assignment Eliminator eliminates assignment statements \nto locals whose values are not subsequently used, unless \nevaluating the right-hand side of the assignment may cause \nside-effects.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-tag (false)", "")).append(padOpt("only-stack-locals (false)", "")).toString();
        if(phaseName.equals("jop.nce"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nReplaces statements 'if(x!=null) goto y' with 'goto y' if x is \nknown to be non-null or with 'nop' if it is known to be null, \netc. Generates dead code and is hence followed by unreachable \ncode elimination. Disabled by default because it can be \nexpensive on methods with many locals.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jop.uce1"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unreachable Code Eliminator removes unreachable code and \ntraps whose catch blocks are empty.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("remove-unreachable-traps (false)", "")).toString();
        if(phaseName.equals("jop.ubf1"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unconditional Branch Folder removes unnecessary `goto' \nstatements from a JimpleBody. If a goto statement's target is \nthe next instruction, then the statement is removed. If a goto's \ntarget is another goto, with target y, then the first \nstatement's target is changed to y. If some if statement's \ntarget is a goto statement, then the if's target can be replaced \nwith the goto's target. (These situations can result from other \noptimizations, and branch folding may itself generate more \nunreachable code.)\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jop.uce2"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nAnother iteration of the Unreachable Code Eliminator.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("remove-unreachable-traps (false)", "")).toString();
        if(phaseName.equals("jop.ubf2"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nAnother iteration of the Unconditional Branch Folder.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jop.ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Unused Local Eliminator phase removes any unused locals from \nthe method.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jap"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Jimple Annotation Pack contains phases which add annotations \nto Jimple bodies individually (as opposed to the Whole-Jimple \nAnnotation Pack, which adds annotations based on the analysis of \nthe whole program).\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("jap.npc"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Null Pointer Checker finds instruction which have the \npotential to throw NullPointerExceptions and adds annotations \nindicating whether or not the pointer being dereferenced can be \ndetermined statically not to be null.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("only-array-ref (false)", "Annotate only array references")).append(padOpt("profiling (false)", "Insert instructions to count safe pointer accesses")).toString();
        if(phaseName.equals("jap.npcolorer"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nProduce colour tags that the Soot plug-in for Eclipse can use to \nhighlight null and non-null references.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.abc"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Array Bound Checker performs a static analysis to determine \nwhich array bounds checks may safely be eliminated and then \nannotates statements with the results of the analysis. If Soot \nis in whole-program mode, the Array Bound Checker can use the \nresults provided by the Rectangular Array Finder.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("with-all (false)", "")).append(padOpt("with-cse (false)", "")).append(padOpt("with-arrayref (false)", "")).append(padOpt("with-fieldref (false)", "")).append(padOpt("with-classfield (false)", "")).append(padOpt("with-rectarray (false)", "")).append(padOpt("profiling (false)", "Profile the results of array bounds check analysis.")).append(padOpt("add-color-tags (false)", "Add color tags to results of array bound check analysis.")).toString();
        if(phaseName.equals("jap.profiling"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Profiling Generator inserts the method invocations required \nto initialize and to report the results of any profiling \nperformed by the Null Pointer Checker and Array Bound Checker. \nUsers of the Profiling Generator must provide a MultiCounter \nclass implementing the methods invoked. For details, see the \nProfilingGenerator source code.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("notmainentry (false)", "Instrument runBenchmark() instead of main()")).toString();
        if(phaseName.equals("jap.sea"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Side Effect Tagger uses the active invoke graph to produce \nside-effect attributes, as described in the Spark thesis, \nchapter 6.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("naive (false)", "")).toString();
        if(phaseName.equals("jap.fieldrw"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Field Read/Write Tagger uses the active invoke graph to \nproduce tags indicating which fields may be read or written by \neach statement, including invoke statements.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("threshold (100)", "")).toString();
        if(phaseName.equals("jap.cgtagger"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Call Graph Tagger produces LinkTags based on the call graph. \nThe Eclipse plugin uses these tags to produce linked popup lists \nwhich indicate the source and target methods of the statement. \nSelecting a link from the list moves the cursor to the indicated \nmethod.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.parity"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Parity Tagger produces StringTags and ColorTags indicating \nthe parity of a variable (even, odd, top, or bottom). The \neclipse plugin can use tooltips and variable colouring to \ndisplay the information in these tags. For example, even \nvariables (such as x in x = 2) are coloured yellow.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.pat"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nFor each method with parameters of reference type, this tagger \nindicates the aliasing relationships between the parameters \nusing colour tags. Parameters that may be aliased are the same \ncolour. Parameters that may not be aliased are in different \ncolours.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.lvtagger"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nColors live variables.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.rdtagger"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nFor each use of a local in a stmt creates a link to the reaching \ndef.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.che"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nIndicates whether cast checks can be eliminated.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.umt"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nWhen the whole-program analysis determines a method to be \nunreachable, this transformer inserts an assertion into the \nmethod to check that it is indeed unreachable.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.lit"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nAn expression whose operands are constant or have reaching \ndefinitions from outside the loop body are tagged as loop \ninvariant.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("jap.aet"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nA each statement a set of available expressions is after the \nstatement is added as a tag.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).append(padOpt("kind", "")).append(padVal("optimistic (default)", "")).append(padVal("pessimistic", "")).toString();
        if(phaseName.equals("jap.dmt"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nProvides link tags at a statement to all of the satements \ndominators.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("gb"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Grimp Body Creation phase creates a GrimpBody for each \nsource method. It is run only if the output format is grimp or \ngrimple, or if class files are being output and the Via Grimp \noption has been specified.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("gb.a1"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Grimp Pre-folding Aggregator combines some local variables, \nfinding definitions with only a single use and removing the \ndefinition after replacing the use with the definition's \nright-hand side, if it is safe to do so. While the mechanism is \nthe same as that employed by the Jimple Local Aggregator, there \nis more scope for aggregation because of Grimp's more \ncomplicated expressions.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("gb.cf"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Grimp Constructor Folder combines new statements with the \nspecialinvoke statement that calls the new object's constructor. \nFor example, it turns r2 = new java.util.ArrayList; r2.init(); \ninto r2 = new java.util.ArrayList();\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("gb.a2"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Grimp Post-folding Aggregator combines local variables after \nconstructors have been folded. Constructor folding typically \nintroduces new opportunities for aggregation, since when a \nsequence of instructions like r2 = new java.util.ArrayList; \nr2.init(); r3 = r2 is replaced by r2 = new \njava.util.ArrayList(); r3 = r2 the invocation of init no longer \nrepresents a potential side-effect separating the two \ndefinitions, so they can be combined into r3 = new \njava.util.ArrayList(); (assuming there are no subsequent uses of \nr2).\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("only-stack-locals (true)", "")).toString();
        if(phaseName.equals("gb.ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase removes any locals that are unused after constructor \nfolding and aggregation.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("gop"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Grimp Optimization pack performs optimizations on GrimpBodys \n(currently there are no optimizations performed specifically on \nGrimpBodys, and the pack is empty). It is run only if the output \nformat is grimp or grimple, or if class files are being output \nand the Via Grimp option has been specified.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("bb"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Baf Body Creation phase creates a BafBody from each source \nmethod. It is run if the output format is baf or b or asm or a, \nor if class files are being output and the Via Grimp option has \nnot been specified.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("bb.lso"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Load Store Optimizer replaces some combinations of loads to \nand stores from local variables with stack instructions. A \nsimple example would be the replacement of store.r $r2; load.r \n$r2; with dup1.r in cases where the value of r2 is not used \nsubsequently.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("debug (false)", "")).append(padOpt("inter (false)", "")).append(padOpt("sl (true)", "")).append(padOpt("sl2 (false)", "")).append(padOpt("sll (true)", "")).append(padOpt("sll2 (false)", "")).toString();
        if(phaseName.equals("bb.sco"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe store chain optimizer detects chains of push/store pairs \nthat write to the same variable and only retains the last store. \nIt removes the unnecessary previous push/stores that are \nsubsequently overwritten.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("bb.pho"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nApplies peephole optimizations to the Baf intermediate \nrepresentation. Individual optimizations must be implemented by \nclasses implementing the Peephole interface. The Peephole \nOptimizer reads the names of the Peephole classes at runtime \nfrom the file peephole.dat and loads them dynamically. Then it \ncontinues to apply the Peepholes repeatedly until none of them \nare able to perform any further optimizations. Soot provides \nonly one Peephole, named ExamplePeephole, which is not enabled \nby the delivered peephole.dat file. ExamplePeephole removes all \ncheckcast instructions.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("bb.ule"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThis phase removes any locals that are unused after load store \noptimization and peephole optimization.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("bb.lp"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Local Packer attempts to minimize the number of local \nvariables required in a method by reusing the same variable for \ndisjoint DU-UD webs. Conceptually, it is the inverse of the \nLocal Splitter.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("unsplit-original-locals (false)", "")).toString();
        if(phaseName.equals("bb.ne"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Nop Eliminator removes nop instructions from the method.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("bop"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Baf Optimization pack performs optimizations on BafBodys \n(currently there are no optimizations performed specifically on \nBafBodys, and the pack is empty). It is run only if the output \nformat is baf or b or asm or a, or if class files are being \noutput and the Via Grimp option has not been specified.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("tag"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Tag Aggregator pack aggregates tags attached to individual \nunits into a code attribute for each method, so that these \nattributes can be encoded in Java class files.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("tag.ln"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Line Number Tag Aggregator aggregates line number tags.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("tag.an"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Array Bounds and Null Pointer Tag Aggregator aggregates tags \nproduced by the Array Bound Checker and Null Pointer Checker.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("tag.dep"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Dependence Tag Aggregator aggregates tags produced by the \nSide Effect Tagger.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("tag.fieldrw"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe Field Read/Write Tag Aggregator aggregates field read/write \ntags produced by the Field Read/Write Tagger, phase jap.fieldrw.\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("db"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe decompile (Dava) option is set using the -f dava options in \nSoot. Options provided by Dava are added to this dummy phase so \nas not to clutter the soot general arguments. -p db (option \nname):(value) will be used to set all required values for Dava.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).append(padOpt("source-is-javac (true)", "")).toString();
        if(phaseName.equals("db.transformations"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nThe transformations implemented using AST Traversal and \nstructural flow analses on Dava's AST\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("db.renamer"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nIf set, the renaming analyses implemented in Dava are applied to \neach method body being decompiled. The analyses use heuristics \nto choose potentially better names for local variables. (As of \nFebruary 14th 2006, work is still under progress on these \nanalyses (dava.toolkits.base.renamer).\n\nRecognized options (with default values):\n").append(padOpt("enabled (false)", "")).toString();
        if(phaseName.equals("db.deobfuscate"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nCertain analyses make sense only when the bytecode is obfuscated \ncode. There are plans to implement such analyses and apply them \non methods only if this flag is set. Dead Code elimination which \nincludes removing code guarded by some condition which is always \nfalse or always true is one such analysis. Another suggested \nanalysis is giving default names to classes and fields. \nOnfuscators love to use weird names for fields and classes and \neven a simple re-naming of these could be a good help to the \nuser. Another more advanced analysis would be to check for \nredundant constant fields added by obfuscators and then remove \nuses of these constant fields from the code.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        if(phaseName.equals("db.force-recompile"))
            return (new StringBuilder()).append("Phase ").append(phaseName).append(":\n\nWhile decompiling we have to be clear what our aim is: do we \nwant to convert bytecode to Java syntax and stay as close to the \nactual execution of bytecode or do we want recompilably Java \nsource representing the bytecode. This distinction is important \nbecause some restrictions present in Java source are absent from \nthe bytecode. Examples of this include that fact that in Java a \ncall to a constructor or super needs to be the first statement \nin a constructors body. This restriction is absent from the \nbytecode. Similarly final fields HAVE to be initialized once and \nonly once in either the static initializer (static fields) or \nall the constructors (non-static fields). Additionally the \nfields should be initialized on all possible execution paths. \nThese restrictions are again absent from the bytecode. In doing \na one-one conversion of bytecode to Java source then no attempt \nshould be made to fix any of these and similar problems in the \nJava source. However, if the aim is to get recompilable code \nthen these and similar issues need to be fixed. Setting the \nforce-recompilability flag will ensure that the decompiler tries \nits best to produce recompilable Java source.\n\nRecognized options (with default values):\n").append(padOpt("enabled (true)", "")).toString();
        else
            return (new StringBuilder()).append("Unrecognized phase: ").append(phaseName).toString();
    }

    public static String getDeclaredOptionsForPhase(String phaseName)
    {
        if(phaseName.equals("jb"))
            return String.join(" ", new CharSequence[] {
                "enabled", "use-original-names", "preserve-source-annotations", "stabilize-local-names", "model-lambdametafactory"
            });
        if(phaseName.equals("jb.dtr"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.ese"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.ls"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.sils"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.a"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("jb.ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.tr"))
            return String.join(" ", new CharSequence[] {
                "enabled", "use-older-type-assigner", "compare-type-assigners", "ignore-nullpointer-dereferences"
            });
        if(phaseName.equals("jb.ulp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "unsplit-original-locals"
            });
        if(phaseName.equals("jb.lns"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals", "sort-locals"
            });
        if(phaseName.equals("jb.cp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-regular-locals", "only-stack-locals"
            });
        if(phaseName.equals("jb.dae"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("jb.cp-ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.lp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "unsplit-original-locals"
            });
        if(phaseName.equals("jb.ne"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.uce"))
            return String.join(" ", new CharSequence[] {
                "enabled", "remove-unreachable-traps"
            });
        if(phaseName.equals("jb.tt"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jb.cbf"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj"))
            return String.join(" ", new CharSequence[] {
                "enabled", "use-original-names"
            });
        if(phaseName.equals("jj.ls"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj.sils"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj.a"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("jj.ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj.tr"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj.ulp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "unsplit-original-locals"
            });
        if(phaseName.equals("jj.lns"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("jj.cp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-regular-locals", "only-stack-locals"
            });
        if(phaseName.equals("jj.dae"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("jj.cp-ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj.lp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "unsplit-original-locals"
            });
        if(phaseName.equals("jj.ne"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jj.uce"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjpp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjpp.cimbt"))
            return String.join(" ", new CharSequence[] {
                "enabled", "verbose"
            });
        if(phaseName.equals("wspp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("cg"))
            return String.join(" ", new CharSequence[] {
                "enabled", "safe-forname", "safe-newinstance", "library", "verbose", "jdkver", "all-reachable", "implicit-entry", "trim-clinit", "reflection-log", 
                "guards", "types-for-invoke", "resolve-all-abstract-invokes"
            });
        if(phaseName.equals("cg.cha"))
            return String.join(" ", new CharSequence[] {
                "enabled", "verbose", "apponly"
            });
        if(phaseName.equals("cg.spark"))
            return String.join(" ", new CharSequence[] {
                "enabled", "verbose", "ignore-types", "force-gc", "pre-jimplify", "apponly", "vta", "rta", "field-based", "types-for-sites", 
                "merge-stringbuffer", "string-constants", "simulate-natives", "empties-as-allocs", "simple-edges-bidirectional", "on-fly-cg", "simplify-offline", "simplify-sccs", "ignore-types-for-sccs", "propagator", 
                "set-impl", "double-set-old", "double-set-new", "dump-html", "dump-pag", "dump-solution", "topo-sort", "dump-types", "class-method-var", "dump-answer", 
                "add-tags", "set-mass", "cs-demand", "lazy-pts", "traversal", "passes", "geom-pta", "geom-encoding", "geom-worklist", "geom-dump-verbose", 
                "geom-verify-name", "geom-eval", "geom-trans", "geom-frac-base", "geom-blocking", "geom-runs", "geom-app-only"
            });
        if(phaseName.equals("cg.paddle"))
            return String.join(" ", new CharSequence[] {
                "enabled", "verbose", "conf", "bdd", "order", "dynamic-order", "profile", "verbosegc", "q", "backend", 
                "bdd-nodes", "ignore-types", "pre-jimplify", "context", "k", "context-heap", "rta", "field-based", "types-for-sites", "merge-stringbuffer", 
                "string-constants", "simulate-natives", "global-nodes-in-natives", "simple-edges-bidirectional", "this-edges", "precise-newinstance", "propagator", "set-impl", "double-set-old", "double-set-new", 
                "context-counts", "total-context-counts", "method-context-counts", "set-mass", "number-nodes"
            });
        if(phaseName.equals("wstp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wsop"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjtp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjtp.mhp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjtp.tn"))
            return String.join(" ", new CharSequence[] {
                "enabled", "locking-scheme", "avoid-deadlock", "open-nesting", "do-mhp", "do-tlo", "print-graph", "print-table", "print-debug"
            });
        if(phaseName.equals("wjtp.rdc"))
            return String.join(" ", new CharSequence[] {
                "enabled", "fcn fixed-class-names"
            });
        if(phaseName.equals("wjop"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjop.smb"))
            return String.join(" ", new CharSequence[] {
                "enabled", "insert-null-checks", "insert-redundant-casts", "allowed-modifier-changes"
            });
        if(phaseName.equals("wjop.si"))
            return String.join(" ", new CharSequence[] {
                "enabled", "rerun-jb", "insert-null-checks", "insert-redundant-casts", "allowed-modifier-changes", "expansion-factor", "max-container-size", "max-inlinee-size"
            });
        if(phaseName.equals("wjap"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjap.ra"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjap.umt"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjap.uft"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjap.tqt"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("wjap.cgg"))
            return String.join(" ", new CharSequence[] {
                "enabled", "show-lib-meths"
            });
        if(phaseName.equals("wjap.purity"))
            return String.join(" ", new CharSequence[] {
                "enabled", "dump-summaries", "dump-cg", "dump-intra", "print", "annotate", "verbose"
            });
        if(phaseName.equals("shimple"))
            return String.join(" ", new CharSequence[] {
                "enabled", "node-elim-opt", "standard-local-names", "extended", "debug"
            });
        if(phaseName.equals("stp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("sop"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("sop.cpf"))
            return String.join(" ", new CharSequence[] {
                "enabled", "prune-cfg"
            });
        if(phaseName.equals("jtp"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop.cse"))
            return String.join(" ", new CharSequence[] {
                "enabled", "naive-side-effect"
            });
        if(phaseName.equals("jop.bcm"))
            return String.join(" ", new CharSequence[] {
                "enabled", "naive-side-effect"
            });
        if(phaseName.equals("jop.lcm"))
            return String.join(" ", new CharSequence[] {
                "enabled", "safety", "unroll", "naive-side-effect"
            });
        if(phaseName.equals("jop.cp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-regular-locals", "only-stack-locals"
            });
        if(phaseName.equals("jop.cpf"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop.cbf"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop.dae"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-tag", "only-stack-locals"
            });
        if(phaseName.equals("jop.nce"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop.uce1"))
            return String.join(" ", new CharSequence[] {
                "enabled", "remove-unreachable-traps"
            });
        if(phaseName.equals("jop.ubf1"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop.uce2"))
            return String.join(" ", new CharSequence[] {
                "enabled", "remove-unreachable-traps"
            });
        if(phaseName.equals("jop.ubf2"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jop.ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.npc"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-array-ref", "profiling"
            });
        if(phaseName.equals("jap.npcolorer"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.abc"))
            return String.join(" ", new CharSequence[] {
                "enabled", "with-all", "with-cse", "with-arrayref", "with-fieldref", "with-classfield", "with-rectarray", "profiling", "add-color-tags"
            });
        if(phaseName.equals("jap.profiling"))
            return String.join(" ", new CharSequence[] {
                "enabled", "notmainentry"
            });
        if(phaseName.equals("jap.sea"))
            return String.join(" ", new CharSequence[] {
                "enabled", "naive"
            });
        if(phaseName.equals("jap.fieldrw"))
            return String.join(" ", new CharSequence[] {
                "enabled", "threshold"
            });
        if(phaseName.equals("jap.cgtagger"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.parity"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.pat"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.lvtagger"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.rdtagger"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.che"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.umt"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.lit"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("jap.aet"))
            return String.join(" ", new CharSequence[] {
                "enabled", "kind"
            });
        if(phaseName.equals("jap.dmt"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("gb"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("gb.a1"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("gb.cf"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("gb.a2"))
            return String.join(" ", new CharSequence[] {
                "enabled", "only-stack-locals"
            });
        if(phaseName.equals("gb.ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("gop"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("bb"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("bb.lso"))
            return String.join(" ", new CharSequence[] {
                "enabled", "debug", "inter", "sl", "sl2", "sll", "sll2"
            });
        if(phaseName.equals("bb.sco"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("bb.pho"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("bb.ule"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("bb.lp"))
            return String.join(" ", new CharSequence[] {
                "enabled", "unsplit-original-locals"
            });
        if(phaseName.equals("bb.ne"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("bop"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("tag"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("tag.ln"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("tag.an"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("tag.dep"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("tag.fieldrw"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("db"))
            return String.join(" ", new CharSequence[] {
                "enabled", "source-is-javac"
            });
        if(phaseName.equals("db.transformations"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("db.renamer"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("db.deobfuscate"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        if(phaseName.equals("db.force-recompile"))
            return String.join(" ", new CharSequence[] {
                "enabled"
            });
        else
            return "enabled";
    }

    public static String getDefaultOptionsForPhase(String phaseName)
    {
        if(phaseName.equals("jb"))
            return "enabled:true use-original-names:false preserve-source-annotations:false stabilize-local-names:false model-lambdametafactory:true ";
        if(phaseName.equals("jb.dtr"))
            return "enabled:true ";
        if(phaseName.equals("jb.ese"))
            return "enabled:true ";
        if(phaseName.equals("jb.ls"))
            return "enabled:true ";
        if(phaseName.equals("jb.sils"))
            return "enabled:true ";
        if(phaseName.equals("jb.a"))
            return "enabled:true only-stack-locals:true ";
        if(phaseName.equals("jb.ule"))
            return "enabled:true ";
        if(phaseName.equals("jb.tr"))
            return "enabled:true use-older-type-assigner:false compare-type-assigners:false ignore-nullpointer-dereferences:false ";
        if(phaseName.equals("jb.ulp"))
            return "enabled:true unsplit-original-locals:true ";
        if(phaseName.equals("jb.lns"))
            return "enabled:true only-stack-locals:false sort-locals:false ";
        if(phaseName.equals("jb.cp"))
            return "enabled:true only-regular-locals:false only-stack-locals:true ";
        if(phaseName.equals("jb.dae"))
            return "enabled:true only-stack-locals:true ";
        if(phaseName.equals("jb.cp-ule"))
            return "enabled:true ";
        if(phaseName.equals("jb.lp"))
            return "enabled:false unsplit-original-locals:false ";
        if(phaseName.equals("jb.ne"))
            return "enabled:true ";
        if(phaseName.equals("jb.uce"))
            return "enabled:true remove-unreachable-traps:true ";
        if(phaseName.equals("jb.tt"))
            return "enabled:false ";
        if(phaseName.equals("jb.cbf"))
            return "enabled:true ";
        if(phaseName.equals("jj"))
            return "enabled:true use-original-names:true ";
        if(phaseName.equals("jj.ls"))
            return "enabled:false ";
        if(phaseName.equals("jj.sils"))
            return "enabled:true ";
        if(phaseName.equals("jj.a"))
            return "enabled:true only-stack-locals:true ";
        if(phaseName.equals("jj.ule"))
            return "enabled:true ";
        if(phaseName.equals("jj.tr"))
            return "enabled:false ";
        if(phaseName.equals("jj.ulp"))
            return "enabled:false unsplit-original-locals:false ";
        if(phaseName.equals("jj.lns"))
            return "enabled:true only-stack-locals:false ";
        if(phaseName.equals("jj.cp"))
            return "enabled:true only-regular-locals:false only-stack-locals:true ";
        if(phaseName.equals("jj.dae"))
            return "enabled:true only-stack-locals:true ";
        if(phaseName.equals("jj.cp-ule"))
            return "enabled:true ";
        if(phaseName.equals("jj.lp"))
            return "enabled:false unsplit-original-locals:false ";
        if(phaseName.equals("jj.ne"))
            return "enabled:true ";
        if(phaseName.equals("jj.uce"))
            return "enabled:true ";
        if(phaseName.equals("wjpp"))
            return "enabled:true ";
        if(phaseName.equals("wjpp.cimbt"))
            return "enabled:false verbose:false ";
        if(phaseName.equals("wspp"))
            return "enabled:true ";
        if(phaseName.equals("cg"))
            return "enabled:true safe-forname:false safe-newinstance:false library:disabled verbose:false jdkver:3 all-reachable:false implicit-entry:true trim-clinit:true guards:ignore types-for-invoke:false resolve-all-abstract-invokes:false ";
        if(phaseName.equals("cg.cha"))
            return "enabled:true verbose:false apponly:false ";
        if(phaseName.equals("cg.spark"))
            return "enabled:false verbose:false ignore-types:false force-gc:false pre-jimplify:false apponly:false vta:false rta:false field-based:false types-for-sites:false merge-stringbuffer:true string-constants:false simulate-natives:true empties-as-allocs:false simple-edges-bidirectional:false on-fly-cg:true simplify-offline:false simplify-sccs:false ignore-types-for-sccs:false propagator:worklist set-impl:double double-set-old:hybrid double-set-new:hybrid dump-html:false dump-pag:false dump-solution:false topo-sort:false dump-types:true class-method-var:true dump-answer:false add-tags:false set-mass:false cs-demand:false lazy-pts:true traversal:75000 passes:10 geom-pta:false geom-encoding:Geom geom-encoding:Geom geom-worklist:PQ geom-worklist:PQ geom-dump-verbose: geom-verify-name: geom-eval:0 geom-trans:false geom-frac-base:40 geom-blocking:true geom-runs:1 geom-app-only:true ";
        if(phaseName.equals("cg.paddle"))
            return "enabled:false verbose:false conf:ofcg bdd:false order:32 profile:false verbosegc:false q:auto backend:auto bdd-nodes:0 ignore-types:false pre-jimplify:false context:insens k:2 context-heap:false rta:false field-based:false types-for-sites:false merge-stringbuffer:true string-constants:false simulate-natives:true global-nodes-in-natives:false simple-edges-bidirectional:false this-edges:false precise-newinstance:true propagator:auto set-impl:double double-set-old:hybrid double-set-new:hybrid context-counts:false total-context-counts:false method-context-counts:false set-mass:false number-nodes:true ";
        if(phaseName.equals("wstp"))
            return "enabled:true ";
        if(phaseName.equals("wsop"))
            return "enabled:false ";
        if(phaseName.equals("wjtp"))
            return "enabled:true ";
        if(phaseName.equals("wjtp.mhp"))
            return "enabled:false ";
        if(phaseName.equals("wjtp.tn"))
            return "enabled:false locking-scheme:medium-grained avoid-deadlock:true open-nesting:true do-mhp:true do-tlo:true print-graph:false print-table:false print-debug:false ";
        if(phaseName.equals("wjtp.rdc"))
            return "enabled:false ";
        if(phaseName.equals("wjop"))
            return "enabled:false ";
        if(phaseName.equals("wjop.smb"))
            return "enabled:false insert-null-checks:true insert-redundant-casts:true allowed-modifier-changes:unsafe ";
        if(phaseName.equals("wjop.si"))
            return "enabled:true rerun-jb:true insert-null-checks:true insert-redundant-casts:true allowed-modifier-changes:unsafe expansion-factor:3 max-container-size:5000 max-inlinee-size:20 ";
        if(phaseName.equals("wjap"))
            return "enabled:true ";
        if(phaseName.equals("wjap.ra"))
            return "enabled:false ";
        if(phaseName.equals("wjap.umt"))
            return "enabled:false ";
        if(phaseName.equals("wjap.uft"))
            return "enabled:false ";
        if(phaseName.equals("wjap.tqt"))
            return "enabled:false ";
        if(phaseName.equals("wjap.cgg"))
            return "enabled:false show-lib-meths:false ";
        if(phaseName.equals("wjap.purity"))
            return "enabled:false dump-summaries:true dump-cg:false dump-intra:false print:true annotate:true verbose:false ";
        if(phaseName.equals("shimple"))
            return "enabled:true node-elim-opt:true standard-local-names:false extended:false debug:false ";
        if(phaseName.equals("stp"))
            return "enabled:true ";
        if(phaseName.equals("sop"))
            return "enabled:false ";
        if(phaseName.equals("sop.cpf"))
            return "enabled:true prune-cfg:true ";
        if(phaseName.equals("jtp"))
            return "enabled:true ";
        if(phaseName.equals("jop"))
            return "enabled:false ";
        if(phaseName.equals("jop.cse"))
            return "enabled:false naive-side-effect:false ";
        if(phaseName.equals("jop.bcm"))
            return "enabled:false naive-side-effect:false ";
        if(phaseName.equals("jop.lcm"))
            return "enabled:false safety:safe unroll:true naive-side-effect:false ";
        if(phaseName.equals("jop.cp"))
            return "enabled:true only-regular-locals:false only-stack-locals:false ";
        if(phaseName.equals("jop.cpf"))
            return "enabled:true ";
        if(phaseName.equals("jop.cbf"))
            return "enabled:true ";
        if(phaseName.equals("jop.dae"))
            return "enabled:true only-tag:false only-stack-locals:false ";
        if(phaseName.equals("jop.nce"))
            return "enabled:false ";
        if(phaseName.equals("jop.uce1"))
            return "enabled:true remove-unreachable-traps:false ";
        if(phaseName.equals("jop.ubf1"))
            return "enabled:true ";
        if(phaseName.equals("jop.uce2"))
            return "enabled:true remove-unreachable-traps:false ";
        if(phaseName.equals("jop.ubf2"))
            return "enabled:true ";
        if(phaseName.equals("jop.ule"))
            return "enabled:true ";
        if(phaseName.equals("jap"))
            return "enabled:true ";
        if(phaseName.equals("jap.npc"))
            return "enabled:false only-array-ref:false profiling:false ";
        if(phaseName.equals("jap.npcolorer"))
            return "enabled:false ";
        if(phaseName.equals("jap.abc"))
            return "enabled:false with-all:false with-cse:false with-arrayref:false with-fieldref:false with-classfield:false with-rectarray:false profiling:false add-color-tags:false ";
        if(phaseName.equals("jap.profiling"))
            return "enabled:false notmainentry:false ";
        if(phaseName.equals("jap.sea"))
            return "enabled:false naive:false ";
        if(phaseName.equals("jap.fieldrw"))
            return "enabled:false threshold:100 ";
        if(phaseName.equals("jap.cgtagger"))
            return "enabled:false ";
        if(phaseName.equals("jap.parity"))
            return "enabled:false ";
        if(phaseName.equals("jap.pat"))
            return "enabled:false ";
        if(phaseName.equals("jap.lvtagger"))
            return "enabled:false ";
        if(phaseName.equals("jap.rdtagger"))
            return "enabled:false ";
        if(phaseName.equals("jap.che"))
            return "enabled:false ";
        if(phaseName.equals("jap.umt"))
            return "enabled:false ";
        if(phaseName.equals("jap.lit"))
            return "enabled:false ";
        if(phaseName.equals("jap.aet"))
            return "enabled:false kind:optimistic ";
        if(phaseName.equals("jap.dmt"))
            return "enabled:false ";
        if(phaseName.equals("gb"))
            return "enabled:true ";
        if(phaseName.equals("gb.a1"))
            return "enabled:true only-stack-locals:true ";
        if(phaseName.equals("gb.cf"))
            return "enabled:true ";
        if(phaseName.equals("gb.a2"))
            return "enabled:true only-stack-locals:true ";
        if(phaseName.equals("gb.ule"))
            return "enabled:true ";
        if(phaseName.equals("gop"))
            return "enabled:false ";
        if(phaseName.equals("bb"))
            return "enabled:true ";
        if(phaseName.equals("bb.lso"))
            return "enabled:true debug:false inter:false sl:true sl2:false sll:true sll2:false ";
        if(phaseName.equals("bb.sco"))
            return "enabled:true ";
        if(phaseName.equals("bb.pho"))
            return "enabled:true ";
        if(phaseName.equals("bb.ule"))
            return "enabled:true ";
        if(phaseName.equals("bb.lp"))
            return "enabled:true unsplit-original-locals:false ";
        if(phaseName.equals("bb.ne"))
            return "enabled:true ";
        if(phaseName.equals("bop"))
            return "enabled:false ";
        if(phaseName.equals("tag"))
            return "enabled:true ";
        if(phaseName.equals("tag.ln"))
            return "enabled:true ";
        if(phaseName.equals("tag.an"))
            return "enabled:false ";
        if(phaseName.equals("tag.dep"))
            return "enabled:false ";
        if(phaseName.equals("tag.fieldrw"))
            return "enabled:false ";
        if(phaseName.equals("db"))
            return "enabled:true source-is-javac:true ";
        if(phaseName.equals("db.transformations"))
            return "enabled:true ";
        if(phaseName.equals("db.renamer"))
            return "enabled:false ";
        if(phaseName.equals("db.deobfuscate"))
            return "enabled:true ";
        if(phaseName.equals("db.force-recompile"))
            return "enabled:true ";
        else
            return "enabled";
    }

    public void warnForeignPhase(String phaseName)
    {
        if(phaseName.equals("jb") || phaseName.equals("jb.dtr") || phaseName.equals("jb.ese") || phaseName.equals("jb.ls") || phaseName.equals("jb.sils") || phaseName.equals("jb.a") || phaseName.equals("jb.ule") || phaseName.equals("jb.tr") || phaseName.equals("jb.ulp") || phaseName.equals("jb.lns") || phaseName.equals("jb.cp") || phaseName.equals("jb.dae") || phaseName.equals("jb.cp-ule") || phaseName.equals("jb.lp") || phaseName.equals("jb.ne") || phaseName.equals("jb.uce") || phaseName.equals("jb.tt") || phaseName.equals("jb.cbf") || phaseName.equals("jj") || phaseName.equals("jj.ls") || phaseName.equals("jj.sils") || phaseName.equals("jj.a") || phaseName.equals("jj.ule") || phaseName.equals("jj.tr") || phaseName.equals("jj.ulp") || phaseName.equals("jj.lns") || phaseName.equals("jj.cp") || phaseName.equals("jj.dae") || phaseName.equals("jj.cp-ule") || phaseName.equals("jj.lp") || phaseName.equals("jj.ne") || phaseName.equals("jj.uce") || phaseName.equals("wjpp") || phaseName.equals("wjpp.cimbt") || phaseName.equals("wspp") || phaseName.equals("cg") || phaseName.equals("cg.cha") || phaseName.equals("cg.spark") || phaseName.equals("cg.paddle") || phaseName.equals("wstp") || phaseName.equals("wsop") || phaseName.equals("wjtp") || phaseName.equals("wjtp.mhp") || phaseName.equals("wjtp.tn") || phaseName.equals("wjtp.rdc") || phaseName.equals("wjop") || phaseName.equals("wjop.smb") || phaseName.equals("wjop.si") || phaseName.equals("wjap") || phaseName.equals("wjap.ra") || phaseName.equals("wjap.umt") || phaseName.equals("wjap.uft") || phaseName.equals("wjap.tqt") || phaseName.equals("wjap.cgg") || phaseName.equals("wjap.purity") || phaseName.equals("shimple") || phaseName.equals("stp") || phaseName.equals("sop") || phaseName.equals("sop.cpf") || phaseName.equals("jtp") || phaseName.equals("jop") || phaseName.equals("jop.cse") || phaseName.equals("jop.bcm") || phaseName.equals("jop.lcm") || phaseName.equals("jop.cp") || phaseName.equals("jop.cpf") || phaseName.equals("jop.cbf") || phaseName.equals("jop.dae") || phaseName.equals("jop.nce") || phaseName.equals("jop.uce1") || phaseName.equals("jop.ubf1") || phaseName.equals("jop.uce2") || phaseName.equals("jop.ubf2") || phaseName.equals("jop.ule") || phaseName.equals("jap") || phaseName.equals("jap.npc") || phaseName.equals("jap.npcolorer") || phaseName.equals("jap.abc") || phaseName.equals("jap.profiling") || phaseName.equals("jap.sea") || phaseName.equals("jap.fieldrw") || phaseName.equals("jap.cgtagger") || phaseName.equals("jap.parity") || phaseName.equals("jap.pat") || phaseName.equals("jap.lvtagger") || phaseName.equals("jap.rdtagger") || phaseName.equals("jap.che") || phaseName.equals("jap.umt") || phaseName.equals("jap.lit") || phaseName.equals("jap.aet") || phaseName.equals("jap.dmt") || phaseName.equals("gb") || phaseName.equals("gb.a1") || phaseName.equals("gb.cf") || phaseName.equals("gb.a2") || phaseName.equals("gb.ule") || phaseName.equals("gop") || phaseName.equals("bb") || phaseName.equals("bb.lso") || phaseName.equals("bb.sco") || phaseName.equals("bb.pho") || phaseName.equals("bb.ule") || phaseName.equals("bb.lp") || phaseName.equals("bb.ne") || phaseName.equals("bop") || phaseName.equals("tag") || phaseName.equals("tag.ln") || phaseName.equals("tag.an") || phaseName.equals("tag.dep") || phaseName.equals("tag.fieldrw") || phaseName.equals("db") || phaseName.equals("db.transformations") || phaseName.equals("db.renamer") || phaseName.equals("db.deobfuscate") || phaseName.equals("db.force-recompile"))
        {
            return;
        } else
        {
            G.v().out.println((new StringBuilder()).append("Warning: Phase ").append(phaseName).append(" is not a standard Soot phase listed in XML files.").toString());
            return;
        }
    }

    public void warnNonexistentPhase()
    {
        if(!PackManager.v().hasPhase("jb"))
            G.v().out.println("Warning: Options exist for non-existent phase jb");
        if(!PackManager.v().hasPhase("jb.dtr"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.dtr");
        if(!PackManager.v().hasPhase("jb.ese"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.ese");
        if(!PackManager.v().hasPhase("jb.ls"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.ls");
        if(!PackManager.v().hasPhase("jb.sils"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.sils");
        if(!PackManager.v().hasPhase("jb.a"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.a");
        if(!PackManager.v().hasPhase("jb.ule"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.ule");
        if(!PackManager.v().hasPhase("jb.tr"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.tr");
        if(!PackManager.v().hasPhase("jb.ulp"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.ulp");
        if(!PackManager.v().hasPhase("jb.lns"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.lns");
        if(!PackManager.v().hasPhase("jb.cp"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.cp");
        if(!PackManager.v().hasPhase("jb.dae"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.dae");
        if(!PackManager.v().hasPhase("jb.cp-ule"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.cp-ule");
        if(!PackManager.v().hasPhase("jb.lp"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.lp");
        if(!PackManager.v().hasPhase("jb.ne"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.ne");
        if(!PackManager.v().hasPhase("jb.uce"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.uce");
        if(!PackManager.v().hasPhase("jb.tt"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.tt");
        if(!PackManager.v().hasPhase("jb.cbf"))
            G.v().out.println("Warning: Options exist for non-existent phase jb.cbf");
        if(!PackManager.v().hasPhase("jj"))
            G.v().out.println("Warning: Options exist for non-existent phase jj");
        if(!PackManager.v().hasPhase("jj.ls"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.ls");
        if(!PackManager.v().hasPhase("jj.sils"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.sils");
        if(!PackManager.v().hasPhase("jj.a"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.a");
        if(!PackManager.v().hasPhase("jj.ule"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.ule");
        if(!PackManager.v().hasPhase("jj.tr"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.tr");
        if(!PackManager.v().hasPhase("jj.ulp"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.ulp");
        if(!PackManager.v().hasPhase("jj.lns"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.lns");
        if(!PackManager.v().hasPhase("jj.cp"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.cp");
        if(!PackManager.v().hasPhase("jj.dae"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.dae");
        if(!PackManager.v().hasPhase("jj.cp-ule"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.cp-ule");
        if(!PackManager.v().hasPhase("jj.lp"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.lp");
        if(!PackManager.v().hasPhase("jj.ne"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.ne");
        if(!PackManager.v().hasPhase("jj.uce"))
            G.v().out.println("Warning: Options exist for non-existent phase jj.uce");
        if(!PackManager.v().hasPhase("wjpp"))
            G.v().out.println("Warning: Options exist for non-existent phase wjpp");
        if(!PackManager.v().hasPhase("wjpp.cimbt"))
            G.v().out.println("Warning: Options exist for non-existent phase wjpp.cimbt");
        if(!PackManager.v().hasPhase("wspp"))
            G.v().out.println("Warning: Options exist for non-existent phase wspp");
        if(!PackManager.v().hasPhase("cg"))
            G.v().out.println("Warning: Options exist for non-existent phase cg");
        if(!PackManager.v().hasPhase("cg.cha"))
            G.v().out.println("Warning: Options exist for non-existent phase cg.cha");
        if(!PackManager.v().hasPhase("cg.spark"))
            G.v().out.println("Warning: Options exist for non-existent phase cg.spark");
        if(!PackManager.v().hasPhase("cg.paddle"))
            G.v().out.println("Warning: Options exist for non-existent phase cg.paddle");
        if(!PackManager.v().hasPhase("wstp"))
            G.v().out.println("Warning: Options exist for non-existent phase wstp");
        if(!PackManager.v().hasPhase("wsop"))
            G.v().out.println("Warning: Options exist for non-existent phase wsop");
        if(!PackManager.v().hasPhase("wjtp"))
            G.v().out.println("Warning: Options exist for non-existent phase wjtp");
        if(!PackManager.v().hasPhase("wjtp.mhp"))
            G.v().out.println("Warning: Options exist for non-existent phase wjtp.mhp");
        if(!PackManager.v().hasPhase("wjtp.tn"))
            G.v().out.println("Warning: Options exist for non-existent phase wjtp.tn");
        if(!PackManager.v().hasPhase("wjtp.rdc"))
            G.v().out.println("Warning: Options exist for non-existent phase wjtp.rdc");
        if(!PackManager.v().hasPhase("wjop"))
            G.v().out.println("Warning: Options exist for non-existent phase wjop");
        if(!PackManager.v().hasPhase("wjop.smb"))
            G.v().out.println("Warning: Options exist for non-existent phase wjop.smb");
        if(!PackManager.v().hasPhase("wjop.si"))
            G.v().out.println("Warning: Options exist for non-existent phase wjop.si");
        if(!PackManager.v().hasPhase("wjap"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap");
        if(!PackManager.v().hasPhase("wjap.ra"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap.ra");
        if(!PackManager.v().hasPhase("wjap.umt"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap.umt");
        if(!PackManager.v().hasPhase("wjap.uft"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap.uft");
        if(!PackManager.v().hasPhase("wjap.tqt"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap.tqt");
        if(!PackManager.v().hasPhase("wjap.cgg"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap.cgg");
        if(!PackManager.v().hasPhase("wjap.purity"))
            G.v().out.println("Warning: Options exist for non-existent phase wjap.purity");
        if(!PackManager.v().hasPhase("shimple"))
            G.v().out.println("Warning: Options exist for non-existent phase shimple");
        if(!PackManager.v().hasPhase("stp"))
            G.v().out.println("Warning: Options exist for non-existent phase stp");
        if(!PackManager.v().hasPhase("sop"))
            G.v().out.println("Warning: Options exist for non-existent phase sop");
        if(!PackManager.v().hasPhase("sop.cpf"))
            G.v().out.println("Warning: Options exist for non-existent phase sop.cpf");
        if(!PackManager.v().hasPhase("jtp"))
            G.v().out.println("Warning: Options exist for non-existent phase jtp");
        if(!PackManager.v().hasPhase("jop"))
            G.v().out.println("Warning: Options exist for non-existent phase jop");
        if(!PackManager.v().hasPhase("jop.cse"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.cse");
        if(!PackManager.v().hasPhase("jop.bcm"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.bcm");
        if(!PackManager.v().hasPhase("jop.lcm"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.lcm");
        if(!PackManager.v().hasPhase("jop.cp"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.cp");
        if(!PackManager.v().hasPhase("jop.cpf"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.cpf");
        if(!PackManager.v().hasPhase("jop.cbf"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.cbf");
        if(!PackManager.v().hasPhase("jop.dae"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.dae");
        if(!PackManager.v().hasPhase("jop.nce"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.nce");
        if(!PackManager.v().hasPhase("jop.uce1"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.uce1");
        if(!PackManager.v().hasPhase("jop.ubf1"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.ubf1");
        if(!PackManager.v().hasPhase("jop.uce2"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.uce2");
        if(!PackManager.v().hasPhase("jop.ubf2"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.ubf2");
        if(!PackManager.v().hasPhase("jop.ule"))
            G.v().out.println("Warning: Options exist for non-existent phase jop.ule");
        if(!PackManager.v().hasPhase("jap"))
            G.v().out.println("Warning: Options exist for non-existent phase jap");
        if(!PackManager.v().hasPhase("jap.npc"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.npc");
        if(!PackManager.v().hasPhase("jap.npcolorer"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.npcolorer");
        if(!PackManager.v().hasPhase("jap.abc"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.abc");
        if(!PackManager.v().hasPhase("jap.profiling"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.profiling");
        if(!PackManager.v().hasPhase("jap.sea"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.sea");
        if(!PackManager.v().hasPhase("jap.fieldrw"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.fieldrw");
        if(!PackManager.v().hasPhase("jap.cgtagger"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.cgtagger");
        if(!PackManager.v().hasPhase("jap.parity"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.parity");
        if(!PackManager.v().hasPhase("jap.pat"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.pat");
        if(!PackManager.v().hasPhase("jap.lvtagger"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.lvtagger");
        if(!PackManager.v().hasPhase("jap.rdtagger"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.rdtagger");
        if(!PackManager.v().hasPhase("jap.che"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.che");
        if(!PackManager.v().hasPhase("jap.umt"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.umt");
        if(!PackManager.v().hasPhase("jap.lit"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.lit");
        if(!PackManager.v().hasPhase("jap.aet"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.aet");
        if(!PackManager.v().hasPhase("jap.dmt"))
            G.v().out.println("Warning: Options exist for non-existent phase jap.dmt");
        if(!PackManager.v().hasPhase("gb"))
            G.v().out.println("Warning: Options exist for non-existent phase gb");
        if(!PackManager.v().hasPhase("gb.a1"))
            G.v().out.println("Warning: Options exist for non-existent phase gb.a1");
        if(!PackManager.v().hasPhase("gb.cf"))
            G.v().out.println("Warning: Options exist for non-existent phase gb.cf");
        if(!PackManager.v().hasPhase("gb.a2"))
            G.v().out.println("Warning: Options exist for non-existent phase gb.a2");
        if(!PackManager.v().hasPhase("gb.ule"))
            G.v().out.println("Warning: Options exist for non-existent phase gb.ule");
        if(!PackManager.v().hasPhase("gop"))
            G.v().out.println("Warning: Options exist for non-existent phase gop");
        if(!PackManager.v().hasPhase("bb"))
            G.v().out.println("Warning: Options exist for non-existent phase bb");
        if(!PackManager.v().hasPhase("bb.lso"))
            G.v().out.println("Warning: Options exist for non-existent phase bb.lso");
        if(!PackManager.v().hasPhase("bb.sco"))
            G.v().out.println("Warning: Options exist for non-existent phase bb.sco");
        if(!PackManager.v().hasPhase("bb.pho"))
            G.v().out.println("Warning: Options exist for non-existent phase bb.pho");
        if(!PackManager.v().hasPhase("bb.ule"))
            G.v().out.println("Warning: Options exist for non-existent phase bb.ule");
        if(!PackManager.v().hasPhase("bb.lp"))
            G.v().out.println("Warning: Options exist for non-existent phase bb.lp");
        if(!PackManager.v().hasPhase("bb.ne"))
            G.v().out.println("Warning: Options exist for non-existent phase bb.ne");
        if(!PackManager.v().hasPhase("bop"))
            G.v().out.println("Warning: Options exist for non-existent phase bop");
        if(!PackManager.v().hasPhase("tag"))
            G.v().out.println("Warning: Options exist for non-existent phase tag");
        if(!PackManager.v().hasPhase("tag.ln"))
            G.v().out.println("Warning: Options exist for non-existent phase tag.ln");
        if(!PackManager.v().hasPhase("tag.an"))
            G.v().out.println("Warning: Options exist for non-existent phase tag.an");
        if(!PackManager.v().hasPhase("tag.dep"))
            G.v().out.println("Warning: Options exist for non-existent phase tag.dep");
        if(!PackManager.v().hasPhase("tag.fieldrw"))
            G.v().out.println("Warning: Options exist for non-existent phase tag.fieldrw");
        if(!PackManager.v().hasPhase("db"))
            G.v().out.println("Warning: Options exist for non-existent phase db");
        if(!PackManager.v().hasPhase("db.transformations"))
            G.v().out.println("Warning: Options exist for non-existent phase db.transformations");
        if(!PackManager.v().hasPhase("db.renamer"))
            G.v().out.println("Warning: Options exist for non-existent phase db.renamer");
        if(!PackManager.v().hasPhase("db.deobfuscate"))
            G.v().out.println("Warning: Options exist for non-existent phase db.deobfuscate");
        if(!PackManager.v().hasPhase("db.force-recompile"))
            G.v().out.println("Warning: Options exist for non-existent phase db.force-recompile");
    }

    public volatile boolean setPhaseOption(String s, String s1)
    {
        return super.setPhaseOption(s, s1);
    }

    public volatile LinkedList classes()
    {
        return super.classes();
    }

    public static final int src_prec_c = 1;
    public static final int src_prec_class = 1;
    public static final int src_prec_only_class = 2;
    public static final int src_prec_J = 3;
    public static final int src_prec_jimple = 3;
    public static final int src_prec_java = 4;
    public static final int src_prec_apk = 5;
    public static final int src_prec_apk_class_jimple = 6;
    public static final int src_prec_apk_c_j = 6;
    public static final int src_prec_dotnet = 7;
    public static final int output_format_J = 1;
    public static final int output_format_jimple = 1;
    public static final int output_format_j = 2;
    public static final int output_format_jimp = 2;
    public static final int output_format_S = 3;
    public static final int output_format_shimple = 3;
    public static final int output_format_s = 4;
    public static final int output_format_shimp = 4;
    public static final int output_format_B = 5;
    public static final int output_format_baf = 5;
    public static final int output_format_b = 6;
    public static final int output_format_G = 7;
    public static final int output_format_grimple = 7;
    public static final int output_format_g = 8;
    public static final int output_format_grimp = 8;
    public static final int output_format_X = 9;
    public static final int output_format_xml = 9;
    public static final int output_format_dex = 10;
    public static final int output_format_force_dex = 11;
    public static final int output_format_n = 12;
    public static final int output_format_none = 12;
    public static final int output_format_jasmin = 13;
    public static final int output_format_c = 14;
    public static final int output_format_class = 14;
    public static final int output_format_d = 15;
    public static final int output_format_dava = 15;
    public static final int output_format_t = 16;
    public static final int output_format_template = 16;
    public static final int output_format_a = 17;
    public static final int output_format_asm = 17;
    public static final int java_version_default = 1;
    public static final int java_version_1_1 = 2;
    public static final int java_version_1 = 2;
    public static final int java_version_1_2 = 3;
    public static final int java_version_2 = 3;
    public static final int java_version_1_3 = 4;
    public static final int java_version_3 = 4;
    public static final int java_version_1_4 = 5;
    public static final int java_version_4 = 5;
    public static final int java_version_1_5 = 6;
    public static final int java_version_5 = 6;
    public static final int java_version_1_6 = 7;
    public static final int java_version_6 = 7;
    public static final int java_version_1_7 = 8;
    public static final int java_version_7 = 8;
    public static final int java_version_1_8 = 9;
    public static final int java_version_8 = 9;
    public static final int java_version_1_9 = 10;
    public static final int java_version_9 = 10;
    public static final int java_version_1_10 = 11;
    public static final int java_version_10 = 11;
    public static final int java_version_1_11 = 12;
    public static final int java_version_11 = 12;
    public static final int java_version_1_12 = 13;
    public static final int java_version_12 = 13;
    public static final int wrong_staticness_fail = 1;
    public static final int wrong_staticness_ignore = 2;
    public static final int wrong_staticness_fix = 3;
    public static final int wrong_staticness_fixstrict = 4;
    public static final int field_type_mismatches_fail = 1;
    public static final int field_type_mismatches_ignore = 2;
    public static final int field_type_mismatches_null = 3;
    public static final int throw_analysis_pedantic = 1;
    public static final int throw_analysis_unit = 2;
    public static final int throw_analysis_dalvik = 3;
    public static final int throw_analysis_dotnet = 4;
    public static final int throw_analysis_auto_select = 5;
    public static final int check_init_throw_analysis_auto = 1;
    public static final int check_init_throw_analysis_pedantic = 2;
    public static final int check_init_throw_analysis_unit = 3;
    public static final int check_init_throw_analysis_dalvik = 4;
    public static final int check_init_throw_analysis_dotnet = 5;
    private boolean coffi;
    private boolean jasmin_backend;
    private boolean help;
    private boolean phase_list;
    private List phase_help;
    private boolean version;
    private boolean verbose;
    private boolean interactive_mode;
    private boolean unfriendly_mode;
    private boolean app;
    private boolean whole_program;
    private boolean whole_shimple;
    private boolean on_the_fly;
    private boolean validate;
    private boolean debug;
    private boolean debug_resolver;
    private boolean ignore_resolving_levels;
    private boolean weak_map_structures;
    private String soot_classpath;
    private String soot_modulepath;
    private String dotnet_nativehost_path;
    private boolean prepend_classpath;
    private boolean ignore_classpath_errors;
    private boolean process_multiple_dex;
    private boolean search_dex_in_archives;
    private List process_dir;
    private List process_jar_dir;
    private boolean derive_java_version;
    private boolean oaat;
    private String android_jars;
    private String force_android_jar;
    private int android_api_version;
    private boolean ast_metrics;
    private int src_prec;
    private boolean full_resolver;
    private boolean ignore_methodsource_error;
    private boolean resolve_all_dotnet_methods;
    private boolean allow_phantom_refs;
    private boolean allow_phantom_elms;
    private boolean allow_cg_errors;
    private boolean no_bodies_for_excluded;
    private boolean j2me;
    private String main_class;
    private boolean polyglot;
    private boolean permissive_resolving;
    private boolean drop_bodies_after_load;
    private String output_dir;
    private int output_format;
    private int java_version;
    private boolean output_jar;
    private boolean hierarchy_dirs;
    private boolean xml_attributes;
    private boolean print_tags_in_output;
    private boolean no_output_source_file_attribute;
    private boolean no_output_inner_classes_attribute;
    private List dump_body;
    private List dump_cfg;
    private boolean show_exception_dests;
    private boolean gzip;
    private boolean force_overwrite;
    private List plugin;
    private int wrong_staticness;
    private int field_type_mismatches;
    private int num_threads;
    private boolean via_grimp;
    private boolean via_shimple;
    private int throw_analysis;
    private int check_init_throw_analysis;
    private boolean omit_excepting_unit_edges;
    private boolean ignore_resolution_errors;
    private List include;
    private List exclude;
    private boolean include_all;
    private List dynamic_class;
    private List dynamic_dir;
    private List dynamic_package;
    private boolean keep_line_number;
    private boolean keep_offset;
    private boolean write_local_annotations;
    private boolean time;
    private boolean subtract_gc;
    private boolean no_writeout_body_releasing;
}
