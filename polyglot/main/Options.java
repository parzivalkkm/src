// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Options.java

package polyglot.main;

import java.io.File;
import java.io.PrintStream;
import java.util.*;
import polyglot.ext.jl.Version;
import polyglot.frontend.ExtensionInfo;

// Referenced classes of package polyglot.main:
//            UsageError, Main, Report

public class Options
{

    public boolean cppBackend()
    {
        return false;
    }

    public Options(ExtensionInfo extension)
    {
        this.extension = null;
        error_count = 100;
        bootclasspath = null;
        assertions = false;
        source_ext = null;
        output_ext = "java";
        output_stdout = false;
        output_width = 120;
        fully_qualified_names = false;
        serialize_type_info = true;
        dump_ast = new HashSet();
        print_ast = new HashSet();
        disable_passes = new HashSet();
        keep_output_files = true;
        USAGE_SCREEN_WIDTH = 76;
        USAGE_FLAG_WIDTH = 27;
        USAGE_SUBSECTION_INDENT = 8;
        this.extension = extension;
        setDefaultValues();
    }

    public void setDefaultValues()
    {
        String default_bootpath = System.getProperty("sun.boot.class.path");
        if(default_bootpath == null)
            default_bootpath = System.getProperty("java.home") + File.separator + "jre" + File.separator + "lib" + File.separator + "rt.jar";
        default_classpath = System.getProperty("java.class.path") + File.pathSeparator + default_bootpath;
        classpath = default_classpath;
        String java_home = System.getProperty("java.home");
        String current_dir = System.getProperty("user.dir");
        source_path = new LinkedList();
        source_path.add(new File(current_dir));
        output_directory = new File(current_dir);
        post_compiler = java_home + File.separator + ".." + File.separator + "bin" + File.separator + "javac";
        if(!(new File(post_compiler)).exists())
        {
            post_compiler = java_home + File.separator + "bin" + File.separator + "javac";
            if(!(new File(post_compiler)).exists())
                post_compiler = "javac";
        }
    }

    public void parseCommandLine(String args[], Set source)
        throws UsageError
    {
        if(args.length < 1)
            throw new UsageError("No command line arguments given");
        for(int i = 0; i < args.length;)
            try
            {
                int ni = parseCommand(args, i, source);
                if(ni == i)
                    throw new UsageError("illegal option -- " + args[i]);
                i = ni;
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                throw new UsageError("missing argument");
            }

        if(source.size() < 1)
            throw new UsageError("must specify at least one source file");
        else
            return;
    }

    protected int parseCommand(String args[], int index, Set source)
        throws UsageError, Main.TerminationException
    {
        int i = index;
        if(args[i].equals("-h") || args[i].equals("-help") || args[i].equals("--help"))
            throw new UsageError("", 0);
        if(args[i].equals("-version"))
        {
            StringBuffer sb = new StringBuffer();
            if(extension != null)
                sb.append(extension.compilerName() + " version " + extension.version() + "\n");
            sb.append("Polyglot compiler toolkit version " + new Version());
            throw new Main.TerminationException(sb.toString(), 0);
        }
        if(args[i].equals("-d"))
        {
            i++;
            output_directory = new File(args[i]);
            i++;
        } else
        if(args[i].equals("-classpath") || args[i].equals("-cp"))
        {
            i++;
            classpath = args[i] + System.getProperty("path.separator") + default_classpath;
            i++;
        } else
        if(args[i].equals("-bootclasspath"))
        {
            i++;
            bootclasspath = args[i];
            i++;
        } else
        if(args[i].equals("-sourcepath"))
        {
            i++;
            StringTokenizer st = new StringTokenizer(args[i], File.pathSeparator);
            do
            {
                if(!st.hasMoreTokens())
                    break;
                File f = new File(st.nextToken());
                if(f != null && !source_path.contains(f))
                    source_path.add(f);
            } while(true);
            i++;
        } else
        if(args[i].equals("-assert"))
        {
            i++;
            assertions = true;
        } else
        if(args[i].equals("-fqcn"))
        {
            i++;
            fully_qualified_names = true;
        } else
        if(args[i].equals("-c"))
        {
            post_compiler = null;
            i++;
        } else
        if(args[i].equals("-errors"))
        {
            i++;
            try
            {
                error_count = Integer.parseInt(args[i]);
            }
            catch(NumberFormatException e) { }
            i++;
        } else
        if(args[i].equals("-w"))
        {
            i++;
            try
            {
                output_width = Integer.parseInt(args[i]);
            }
            catch(NumberFormatException e) { }
            i++;
        } else
        if(args[i].equals("-post"))
        {
            i++;
            post_compiler = args[i];
            i++;
        } else
        if(args[i].equals("-stdout"))
        {
            i++;
            output_stdout = true;
        } else
        if(args[i].equals("-sx"))
        {
            i++;
            if(source_ext == null)
            {
                source_ext = (new String[] {
                    args[i]
                });
            } else
            {
                String s[] = new String[source_ext.length + 1];
                System.arraycopy(source_ext, 0, s, 0, source_ext.length);
                s[s.length - 1] = args[i];
                source_ext = s;
            }
            i++;
        } else
        if(args[i].equals("-ox"))
        {
            i++;
            output_ext = args[i];
            i++;
        } else
        if(args[i].equals("-noserial"))
        {
            i++;
            serialize_type_info = false;
        } else
        if(args[i].equals("-dump"))
        {
            i++;
            String pass_name = args[i];
            dump_ast.add(pass_name);
            i++;
        } else
        if(args[i].equals("-print"))
        {
            i++;
            String pass_name = args[i];
            print_ast.add(pass_name);
            i++;
        } else
        if(args[i].equals("-disable"))
        {
            i++;
            String pass_name = args[i];
            disable_passes.add(pass_name);
            i++;
        } else
        if(args[i].equals("-nooutput"))
        {
            i++;
            keep_output_files = false;
            output_width = 1000;
        } else
        if(args[i].equals("-v") || args[i].equals("-verbose"))
        {
            i++;
            Report.addTopic("verbose", 1);
        } else
        if(args[i].equals("-report"))
        {
            i++;
            String report_option = args[i];
            StringTokenizer st = new StringTokenizer(args[i], "=");
            String topic = "";
            int level = 0;
            if(st.hasMoreTokens())
                topic = st.nextToken();
            if(st.hasMoreTokens())
                try
                {
                    level = Integer.parseInt(st.nextToken());
                }
                catch(NumberFormatException e) { }
            Report.addTopic(topic, level);
            i++;
        } else
        if(!args[i].startsWith("-"))
        {
            source.add(args[i]);
            File f = (new File(args[i])).getParentFile();
            if(f != null && !source_path.contains(f))
                source_path.add(f);
            i++;
        }
        return i;
    }

    public void usage(PrintStream out)
    {
        out.println("usage: " + extension.compilerName() + " [options] " + "<source-file>." + extension.fileExtensions()[0] + " ...");
        out.println("where [options] includes:");
        usageForFlag(out, "@<file>", "read options from <file>");
        usageForFlag(out, "-d <directory>", "output directory");
        usageForFlag(out, "-assert", "recognize the assert keyword");
        usageForFlag(out, "-sourcepath <path>", "source path");
        usageForFlag(out, "-bootclasspath <path>", "path for bootstrap class files");
        usageForFlag(out, "-ext <extension>", "use language extension");
        usageForFlag(out, "-extclass <ext-class>", "use language extension");
        usageForFlag(out, "-fqcn", "use fully-qualified class names");
        usageForFlag(out, "-sx <ext>", "set source extension");
        usageForFlag(out, "-ox <ext>", "set output extension");
        usageForFlag(out, "-errors <num>", "set the maximum number of errors");
        usageForFlag(out, "-w <num>", "set the maximum width of the .java output files");
        usageForFlag(out, "-dump <pass>", "dump the ast after pass <pass>");
        usageForFlag(out, "-print <pass>", "pretty-print the ast after pass <pass>");
        usageForFlag(out, "-disable <pass>", "disable pass <pass>");
        usageForFlag(out, "-noserial", "disable class serialization");
        usageForFlag(out, "-nooutput", "delete output files after compilation");
        usageForFlag(out, "-c", "compile only to .java");
        usageForFlag(out, "-post <compiler>", "run javac-like compiler after translation");
        usageForFlag(out, "-v -verbose", "print verbose debugging information");
        usageForFlag(out, "-report <topic>=<level>", "print verbose debugging information about topic at specified verbosity");
        StringBuffer allowedTopics = new StringBuffer("Allowed topics: ");
        Iterator iter = Report.topics.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            allowedTopics.append(iter.next().toString());
            if(iter.hasNext())
                allowedTopics.append(", ");
        } while(true);
        usageSubsection(out, allowedTopics.toString());
        usageForFlag(out, "-version", "print version info");
        usageForFlag(out, "-h", "print this message");
    }

    protected void usageForFlag(PrintStream out, String flag, String description)
    {
        out.print("  ");
        out.print(flag);
        int cur = flag.length() + 2;
        if(cur < USAGE_FLAG_WIDTH)
        {
            printSpaces(out, USAGE_FLAG_WIDTH - cur);
        } else
        {
            out.println();
            printSpaces(out, USAGE_FLAG_WIDTH);
        }
        cur = USAGE_FLAG_WIDTH;
        StringTokenizer st = new StringTokenizer(description);
        do
        {
            if(!st.hasMoreTokens())
                break;
            String s = st.nextToken();
            if(cur + s.length() > USAGE_SCREEN_WIDTH)
            {
                out.println();
                printSpaces(out, USAGE_FLAG_WIDTH);
                cur = USAGE_FLAG_WIDTH;
            }
            out.print(s);
            cur += s.length();
            if(st.hasMoreTokens())
                if(cur + 1 > USAGE_SCREEN_WIDTH)
                {
                    out.println();
                    printSpaces(out, USAGE_FLAG_WIDTH);
                    cur = USAGE_FLAG_WIDTH;
                } else
                {
                    out.print(" ");
                    cur++;
                }
        } while(true);
        out.println();
    }

    protected void usageSubsection(PrintStream out, String text)
    {
        printSpaces(out, USAGE_SUBSECTION_INDENT);
        int cur = USAGE_SUBSECTION_INDENT;
        StringTokenizer st = new StringTokenizer(text);
        do
        {
            if(!st.hasMoreTokens())
                break;
            String s = st.nextToken();
            if(cur + s.length() > USAGE_SCREEN_WIDTH)
            {
                out.println();
                printSpaces(out, USAGE_SUBSECTION_INDENT);
                cur = USAGE_SUBSECTION_INDENT;
            }
            out.print(s);
            cur += s.length();
            if(st.hasMoreTokens())
                if(cur + 1 > USAGE_SCREEN_WIDTH)
                {
                    out.println();
                    printSpaces(out, USAGE_SUBSECTION_INDENT);
                    cur = USAGE_SUBSECTION_INDENT;
                } else
                {
                    out.print(' ');
                    cur++;
                }
        } while(true);
        out.println();
    }

    protected static void printSpaces(PrintStream out, int n)
    {
        while(n-- > 0) 
            out.print(' ');
    }

    public String constructFullClasspath()
    {
        StringBuffer fullcp = new StringBuffer();
        if(bootclasspath != null)
            fullcp.append(bootclasspath);
        fullcp.append(classpath);
        return fullcp.toString();
    }

    public String constructPostCompilerClasspath()
    {
        return output_directory + File.pathSeparator + "." + File.pathSeparator + System.getProperty("java.class.path");
    }

    public static Options global;
    protected ExtensionInfo extension;
    public int error_count;
    public Collection source_path;
    public File output_directory;
    public String default_classpath;
    public String classpath;
    public String bootclasspath;
    public boolean assertions;
    public String source_ext[];
    public String output_ext;
    public boolean output_stdout;
    public String post_compiler;
    public int output_width;
    public boolean fully_qualified_names;
    public boolean serialize_type_info;
    public Set dump_ast;
    public Set print_ast;
    public Set disable_passes;
    public boolean keep_output_files;
    protected int USAGE_SCREEN_WIDTH;
    protected int USAGE_FLAG_WIDTH;
    protected int USAGE_SUBSECTION_INDENT;
}
