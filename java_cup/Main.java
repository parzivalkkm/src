// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package java_cup;

import java.io.*;
import java.util.Enumeration;
import java_cup.runtime.ComplexSymbolFactory;

// Referenced classes of package java_cup:
//            internal_error, terminal, production, action_production, 
//            emit, non_terminal, parse_reduce_row, parse_action_row, 
//            lalr_state, ErrorManager, parser, Lexer, 
//            parse_action_table, parse_reduce_table, symbol_part, symbol, 
//            production_part

public class Main
{

    private Main()
    {
    }

    public static void main(String argv[])
        throws internal_error, IOException, Exception
    {
        boolean did_output = false;
        start_time = System.currentTimeMillis();
        terminal.clear();
        production.clear();
        action_production.clear();
        emit.clear();
        non_terminal.clear();
        parse_reduce_row.clear();
        parse_action_row.clear();
        lalr_state.clear();
        parse_args(argv);
        emit.set_lr_values(lr_values);
        emit.set_locations(locations);
        emit.set_xmlactions(xmlactions);
        emit.set_genericlabels(genericlabels);
        if(print_progress)
            System.err.println("Opening files...");
        input_file = new BufferedInputStream(System.in);
        prelim_end = System.currentTimeMillis();
        if(print_progress)
            System.err.println("Parsing specification from standard input...");
        parse_grammar_spec();
        parse_end = System.currentTimeMillis();
        if(ErrorManager.getManager().getErrorCount() == 0)
        {
            if(print_progress)
                System.err.println("Checking specification...");
            check_unused();
            check_end = System.currentTimeMillis();
            if(print_progress)
                System.err.println("Building parse tables...");
            build_parser();
            build_end = System.currentTimeMillis();
            if(ErrorManager.getManager().getErrorCount() != 0)
            {
                opt_dump_tables = false;
            } else
            {
                if(print_progress)
                    System.err.println("Writing parser...");
                open_files();
                emit_parser();
                did_output = true;
            }
        }
        emit_end = System.currentTimeMillis();
        if(opt_dump_grammar)
            dump_grammar();
        if(opt_dump_states)
            dump_machine();
        if(opt_dump_tables)
            dump_tables();
        dump_end = System.currentTimeMillis();
        if(print_progress)
            System.err.println("Closing files...");
        close_files();
        if(!no_summary)
            emit_summary(did_output);
        if(ErrorManager.getManager().getErrorCount() != 0)
            System.exit(100);
    }

    protected static void usage(String message)
    {
        System.err.println();
        System.err.println(message);
        System.err.println();
        System.err.println("CUP v0.11b beta 20140226\nUsage: java_cup [options] [filename]\n  and expects a specification file on standard input if no filename is given.\n  Legal options include:\n    -package name  specify package generated classes go in [default none]\n    -destdir name  specify the destination directory, to store the generated files in\n    -parser name   specify parser class name [default \"parser\"]\n    -typearg args  specify type arguments for parser class\n    -symbols name  specify name for symbol constant class [default \"sym\"]\n    -interface     put symbols in an interface, rather than a class\n    -nonterms      put non terminals in symbol constant class\n    -expect #      number of conflicts expected/allowed [default 0]\n    -compact_red   compact tables by defaulting to most frequent reduce\n    -nowarn        don't warn about useless productions, etc.\n    -nosummary     don't print the usual summary of parse states, etc.\n    -nopositions   don't propagate the left and right token position values\n    -locations     generate handles xleft/xright for symbol positions in actions\n    -xmlactions    make the generated parser yield its parse tree as XML\n    -genericlabels automatically generate labels to all symbols in XML mode\n    -noscanner     don't refer to java_cup.runtime.Scanner\n    -progress      print messages to indicate progress of the system\n    -time          print time usage summary\n    -dump_grammar  produce a human readable dump of the symbols and grammar\n    -dump_states   produce a dump of parse state machine\n    -dump_tables   produce a dump of the parse tables\n    -dump          produce a dump of all of the above\n    -version       print the version information for CUP and exit\n");
        System.exit(1);
    }

    protected static void parse_args(String argv[])
    {
        int len = argv.length;
        for(int i = 0; i < len; i++)
            if(argv[i].equals("-package"))
            {
                if(++i >= len || argv[i].startsWith("-") || argv[i].endsWith(".cup"))
                    usage("-package must have a name argument");
                emit.package_name = argv[i];
            } else
            if(argv[i].equals("-destdir"))
            {
                if(++i >= len || argv[i].startsWith("-") || argv[i].endsWith(".cup"))
                    usage("-destdir must have a name argument");
                dest_dir = new File(argv[i]);
            } else
            if(argv[i].equals("-parser"))
            {
                if(++i >= len || argv[i].startsWith("-") || argv[i].endsWith(".cup"))
                    usage("-parser must have a name argument");
                emit.parser_class_name = argv[i];
            } else
            if(argv[i].equals("-symbols"))
            {
                if(++i >= len || argv[i].startsWith("-") || argv[i].endsWith(".cup"))
                    usage("-symbols must have a name argument");
                emit.symbol_const_class_name = argv[i];
            } else
            if(argv[i].equals("-nonterms"))
                include_non_terms = true;
            else
            if(argv[i].equals("-expect"))
            {
                if(++i >= len || argv[i].startsWith("-") || argv[i].endsWith(".cup"))
                    usage("-expect must have a name argument");
                try
                {
                    expect_conflicts = Integer.parseInt(argv[i]);
                }
                catch(NumberFormatException e)
                {
                    usage("-expect must be followed by a decimal integer");
                }
            } else
            if(argv[i].equals("-compact_red"))
                opt_compact_red = true;
            else
            if(argv[i].equals("-nosummary"))
                no_summary = true;
            else
            if(argv[i].equals("-nowarn"))
                emit.nowarn = true;
            else
            if(argv[i].equals("-dump_states"))
                opt_dump_states = true;
            else
            if(argv[i].equals("-dump_tables"))
                opt_dump_tables = true;
            else
            if(argv[i].equals("-progress"))
                print_progress = true;
            else
            if(argv[i].equals("-dump_grammar"))
                opt_dump_grammar = true;
            else
            if(argv[i].equals("-dump"))
                opt_dump_states = opt_dump_tables = opt_dump_grammar = true;
            else
            if(argv[i].equals("-time"))
                opt_show_timing = true;
            else
            if(argv[i].equals("-debug"))
                opt_do_debug = true;
            else
            if(argv[i].equals("-debugsymbols"))
                opt_do_debugsymbols = true;
            else
            if(argv[i].equals("-nopositions"))
                lr_values = false;
            else
            if(argv[i].equals("-locations"))
                locations = true;
            else
            if(argv[i].equals("-xmlactions"))
                xmlactions = true;
            else
            if(argv[i].equals("-genericlabels"))
                genericlabels = true;
            else
            if(argv[i].equals("-interface"))
                sym_interface = true;
            else
            if(argv[i].equals("-noscanner"))
                suppress_scanner = true;
            else
            if(argv[i].equals("-version"))
            {
                System.out.println("CUP v0.11b beta 20140226");
                System.exit(1);
            } else
            if(argv[i].equals("-typearg"))
            {
                if(++i >= len || argv[i].startsWith("-") || argv[i].endsWith(".cup"))
                    usage("-symbols must have a name argument");
                emit.class_type_argument = argv[i];
            } else
            if(!argv[i].startsWith("-") && i == len - 1)
                try
                {
                    System.setIn(new FileInputStream(argv[i]));
                }
                catch(FileNotFoundException e)
                {
                    usage((new StringBuilder("Unable to open \"")).append(argv[i]).append("\" for input").toString());
                }
            else
                usage((new StringBuilder("Unrecognized option \"")).append(argv[i]).append("\"").toString());

    }

    protected static void open_files()
    {
        String out_name = (new StringBuilder(String.valueOf(emit.parser_class_name))).append(".java").toString();
        File fil = new File(dest_dir, out_name);
        try
        {
            parser_class_file = new PrintWriter(new BufferedOutputStream(new FileOutputStream(fil), 4096));
        }
        catch(Exception e)
        {
            System.err.println((new StringBuilder("Can't open \"")).append(out_name).append("\" for output").toString());
            System.exit(3);
        }
        out_name = (new StringBuilder(String.valueOf(emit.symbol_const_class_name))).append(".java").toString();
        fil = new File(dest_dir, out_name);
        try
        {
            symbol_class_file = new PrintWriter(new BufferedOutputStream(new FileOutputStream(fil), 4096));
        }
        catch(Exception e)
        {
            System.err.println((new StringBuilder("Can't open \"")).append(out_name).append("\" for output").toString());
            System.exit(4);
        }
    }

    protected static void close_files()
        throws IOException
    {
        if(input_file != null)
            input_file.close();
        if(parser_class_file != null)
            parser_class_file.close();
        if(symbol_class_file != null)
            symbol_class_file.close();
    }

    protected static void parse_grammar_spec()
        throws Exception
    {
        ComplexSymbolFactory csf = new ComplexSymbolFactory();
        parser parser_obj = new parser(new Lexer(csf), csf);
        parser_obj.setDebugSymbols(opt_do_debugsymbols);
        try
        {
            if(opt_do_debug)
                parser_obj.debug_parse();
            else
                parser_obj.parse();
        }
        catch(Exception e)
        {
            ErrorManager.getManager().emit_error("Internal error: Unexpected exception");
            throw e;
        }
    }

    protected static void check_unused()
    {
        for(Enumeration t = terminal.all(); t.hasMoreElements();)
        {
            terminal term = (terminal)t.nextElement();
            if(term != terminal.EOF && term != terminal.error && term.use_count() == 0)
            {
                emit.unused_term++;
                if(!emit.nowarn)
                    ErrorManager.getManager().emit_warning((new StringBuilder("Terminal \"")).append(term.name()).append("\" was declared but never used").toString());
            }
        }

        for(Enumeration n = non_terminal.all(); n.hasMoreElements();)
        {
            non_terminal nt = (non_terminal)n.nextElement();
            if(nt.use_count() == 0)
            {
                emit.unused_term++;
                if(!emit.nowarn)
                    ErrorManager.getManager().emit_warning((new StringBuilder("Non terminal \"")).append(nt.name()).append("\" was declared but never used").toString());
            }
        }

    }

    protected static void build_parser()
        throws internal_error
    {
        if(opt_do_debug || print_progress)
            System.err.println("  Computing non-terminal nullability...");
        non_terminal.compute_nullability();
        nullability_end = System.currentTimeMillis();
        if(opt_do_debug || print_progress)
            System.err.println("  Computing first sets...");
        non_terminal.compute_first_sets();
        first_end = System.currentTimeMillis();
        if(opt_do_debug || print_progress)
            System.err.println("  Building state machine...");
        start_state = lalr_state.build_machine(emit.start_production);
        machine_end = System.currentTimeMillis();
        if(opt_do_debug || print_progress)
            System.err.println("  Filling in tables...");
        action_table = new parse_action_table();
        reduce_table = new parse_reduce_table();
        lalr_state lst;
        for(Enumeration st = lalr_state.all(); st.hasMoreElements(); lst.build_table_entries(action_table, reduce_table))
            lst = (lalr_state)st.nextElement();

        table_end = System.currentTimeMillis();
        if(opt_do_debug || print_progress)
            System.err.println("  Checking for non-reduced productions...");
        action_table.check_reductions();
        reduce_check_end = System.currentTimeMillis();
        if(emit.num_conflicts > expect_conflicts)
            ErrorManager.getManager().emit_error("*** More conflicts encountered than expected -- parser generation aborted");
    }

    protected static void emit_parser()
        throws internal_error
    {
        emit.symbols(symbol_class_file, include_non_terms, sym_interface);
        emit.parser(parser_class_file, action_table, reduce_table, start_state.index(), emit.start_production, opt_compact_red, suppress_scanner);
    }

    protected static String plural(int val)
    {
        if(val == 1)
            return "";
        else
            return "s";
    }

    protected static void emit_summary(boolean output_produced)
    {
        final_time = System.currentTimeMillis();
        if(no_summary)
            return;
        System.err.println("------- CUP v0.11b beta 20140226 Parser Generation Summary -------");
        System.err.println((new StringBuilder("  ")).append(ErrorManager.getManager().getErrorCount()).append(" error").append(plural(ErrorManager.getManager().getErrorCount())).append(" and ").append(ErrorManager.getManager().getWarningCount()).append(" warning").append(plural(ErrorManager.getManager().getWarningCount())).toString());
        System.err.print((new StringBuilder("  ")).append(terminal.number()).append(" terminal").append(plural(terminal.number())).append(", ").toString());
        System.err.print((new StringBuilder(String.valueOf(non_terminal.number()))).append(" non-terminal").append(plural(non_terminal.number())).append(", and ").toString());
        System.err.println((new StringBuilder(String.valueOf(production.number()))).append(" production").append(plural(production.number())).append(" declared, ").toString());
        System.err.println((new StringBuilder("  producing ")).append(lalr_state.number()).append(" unique parse states.").toString());
        System.err.println((new StringBuilder("  ")).append(emit.unused_term).append(" terminal").append(plural(emit.unused_term)).append(" declared but not used.").toString());
        System.err.println((new StringBuilder("  ")).append(emit.unused_non_term).append(" non-terminal").append(plural(emit.unused_term)).append(" declared but not used.").toString());
        System.err.println((new StringBuilder("  ")).append(emit.not_reduced).append(" production").append(plural(emit.not_reduced)).append(" never reduced.").toString());
        System.err.println((new StringBuilder("  ")).append(emit.num_conflicts).append(" conflict").append(plural(emit.num_conflicts)).append(" detected").append(" (").append(expect_conflicts).append(" expected).").toString());
        if(output_produced)
            System.err.println((new StringBuilder("  Code written to \"")).append(emit.parser_class_name).append(".java\", and \"").append(emit.symbol_const_class_name).append(".java\".").toString());
        else
            System.err.println("  No code produced.");
        if(opt_show_timing)
            show_times();
        System.err.println("---------------------------------------------------- (CUP v0.11b beta 20140226)");
    }

    protected static void show_times()
    {
        long total_time = final_time - start_time;
        System.err.println(". . . . . . . . . . . . . . . . . . . . . . . . . ");
        System.err.println("  Timing Summary");
        System.err.println((new StringBuilder("    Total time       ")).append(timestr(final_time - start_time, total_time)).toString());
        System.err.println((new StringBuilder("      Startup        ")).append(timestr(prelim_end - start_time, total_time)).toString());
        System.err.println((new StringBuilder("      Parse          ")).append(timestr(parse_end - prelim_end, total_time)).toString());
        if(check_end != 0L)
            System.err.println((new StringBuilder("      Checking       ")).append(timestr(check_end - parse_end, total_time)).toString());
        if(check_end != 0L && build_end != 0L)
            System.err.println((new StringBuilder("      Parser Build   ")).append(timestr(build_end - check_end, total_time)).toString());
        if(nullability_end != 0L && check_end != 0L)
            System.err.println((new StringBuilder("        Nullability  ")).append(timestr(nullability_end - check_end, total_time)).toString());
        if(first_end != 0L && nullability_end != 0L)
            System.err.println((new StringBuilder("        First sets   ")).append(timestr(first_end - nullability_end, total_time)).toString());
        if(machine_end != 0L && first_end != 0L)
            System.err.println((new StringBuilder("        State build  ")).append(timestr(machine_end - first_end, total_time)).toString());
        if(table_end != 0L && machine_end != 0L)
            System.err.println((new StringBuilder("        Table build  ")).append(timestr(table_end - machine_end, total_time)).toString());
        if(reduce_check_end != 0L && table_end != 0L)
            System.err.println((new StringBuilder("        Checking     ")).append(timestr(reduce_check_end - table_end, total_time)).toString());
        if(emit_end != 0L && build_end != 0L)
            System.err.println((new StringBuilder("      Code Output    ")).append(timestr(emit_end - build_end, total_time)).toString());
        if(emit.symbols_time != 0L)
            System.err.println((new StringBuilder("        Symbols      ")).append(timestr(emit.symbols_time, total_time)).toString());
        if(emit.parser_time != 0L)
            System.err.println((new StringBuilder("        Parser class ")).append(timestr(emit.parser_time, total_time)).toString());
        if(emit.action_code_time != 0L)
            System.err.println((new StringBuilder("          Actions    ")).append(timestr(emit.action_code_time, total_time)).toString());
        if(emit.production_table_time != 0L)
            System.err.println((new StringBuilder("          Prod table ")).append(timestr(emit.production_table_time, total_time)).toString());
        if(emit.action_table_time != 0L)
            System.err.println((new StringBuilder("          Action tab ")).append(timestr(emit.action_table_time, total_time)).toString());
        if(emit.goto_table_time != 0L)
            System.err.println((new StringBuilder("          Reduce tab ")).append(timestr(emit.goto_table_time, total_time)).toString());
        System.err.println((new StringBuilder("      Dump Output    ")).append(timestr(dump_end - emit_end, total_time)).toString());
    }

    protected static String timestr(long time_val, long total_time)
    {
        long ms = 0L;
        long sec = 0L;
        boolean neg = time_val < 0L;
        if(neg)
            time_val = -time_val;
        ms = time_val % 1000L;
        sec = time_val / 1000L;
        String pad;
        if(sec < 10L)
            pad = "   ";
        else
        if(sec < 100L)
            pad = "  ";
        else
        if(sec < 1000L)
            pad = " ";
        else
            pad = "";
        long percent10 = (time_val * 1000L) / total_time;
        return (new StringBuilder(String.valueOf(neg ? "-" : ""))).append(pad).append(sec).append(".").append((ms % 1000L) / 100L).append((ms % 100L) / 10L).append(ms % 10L).append("sec").append(" (").append(percent10 / 10L).append(".").append(percent10 % 10L).append("%)").toString();
    }

    public static void dump_grammar()
        throws internal_error
    {
        System.err.println("===== Terminals =====");
        int tidx = 0;
        for(int cnt = 0; tidx < terminal.number(); cnt++)
        {
            System.err.print((new StringBuilder("[")).append(tidx).append("]").append(terminal.find(tidx).name()).append(" ").toString());
            if((cnt + 1) % 5 == 0)
                System.err.println();
            tidx++;
        }

        System.err.println();
        System.err.println();
        System.err.println("===== Non terminals =====");
        int nidx = 0;
        for(int cnt = 0; nidx < non_terminal.number(); cnt++)
        {
            System.err.print((new StringBuilder("[")).append(nidx).append("]").append(non_terminal.find(nidx).name()).append(" ").toString());
            if((cnt + 1) % 5 == 0)
                System.err.println();
            nidx++;
        }

        System.err.println();
        System.err.println();
        System.err.println("===== Productions =====");
        for(int pidx = 0; pidx < production.number(); pidx++)
        {
            production prod = production.find(pidx);
            System.err.print((new StringBuilder("[")).append(pidx).append("] ").append(prod.lhs().the_symbol().name()).append(" ::= ").toString());
            for(int i = 0; i < prod.rhs_length(); i++)
                if(prod.rhs(i).is_action())
                    System.err.print("{action} ");
                else
                    System.err.print((new StringBuilder(String.valueOf(((symbol_part)prod.rhs(i)).the_symbol().name()))).append(" ").toString());

            System.err.println();
        }

        System.err.println();
    }

    public static void dump_machine()
    {
        lalr_state ordered[] = new lalr_state[lalr_state.number()];
        for(Enumeration s = lalr_state.all(); s.hasMoreElements();)
        {
            lalr_state st = (lalr_state)s.nextElement();
            ordered[st.index()] = st;
        }

        System.err.println("===== Viable Prefix Recognizer =====");
        for(int i = 0; i < lalr_state.number(); i++)
        {
            if(ordered[i] == start_state)
                System.err.print("START ");
            System.err.println(ordered[i]);
            System.err.println("-------------------");
        }

    }

    public static void dump_tables()
    {
        System.err.println(action_table);
        System.err.println(reduce_table);
    }

    protected static boolean print_progress = false;
    protected static boolean opt_dump_states = false;
    protected static boolean opt_dump_tables = false;
    protected static boolean opt_dump_grammar = false;
    protected static boolean opt_show_timing = false;
    protected static boolean opt_do_debug = false;
    protected static boolean opt_do_debugsymbols = false;
    protected static boolean opt_compact_red = false;
    protected static boolean include_non_terms = false;
    protected static boolean no_summary = false;
    protected static int expect_conflicts = 0;
    protected static boolean lr_values = true;
    protected static boolean locations = false;
    protected static boolean xmlactions = false;
    protected static boolean genericlabels = false;
    protected static boolean sym_interface = false;
    protected static boolean suppress_scanner = false;
    protected static long start_time = 0L;
    protected static long prelim_end = 0L;
    protected static long parse_end = 0L;
    protected static long check_end = 0L;
    protected static long dump_end = 0L;
    protected static long build_end = 0L;
    protected static long nullability_end = 0L;
    protected static long first_end = 0L;
    protected static long machine_end = 0L;
    protected static long table_end = 0L;
    protected static long reduce_check_end = 0L;
    protected static long emit_end = 0L;
    protected static long final_time = 0L;
    protected static BufferedInputStream input_file;
    protected static PrintWriter parser_class_file;
    protected static PrintWriter symbol_class_file;
    protected static File dest_dir = null;
    protected static lalr_state start_state;
    protected static parse_action_table action_table;
    protected static parse_reduce_table reduce_table;

}
