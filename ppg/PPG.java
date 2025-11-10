// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PPG.java

package ppg;

import java.io.*;
import ppg.lex.Lexer;
import ppg.parse.Parser;
import ppg.spec.CUPSpec;
import ppg.spec.Spec;
import ppg.util.CodeWriter;

// Referenced classes of package ppg:
//            PPGError

public class PPG
{

    public PPG()
    {
    }

    public static void DEBUG(String s)
    {
        if(debug)
            System.out.println("ppg [debug]: " + s);
    }

    public static void main(String args[])
    {
        String filename = null;
        try
        {
            for(int i = 0; i < args.length; i++)
                if(args[i].charAt(0) == '-')
                {
                    if(args[i].equals("-symbols"))
                    {
                        if(args.length > i)
                            SYMBOL_CLASS_NAME = args[++i];
                        else
                            throw new Exception("No filename specified after -symbols");
                    } else
                    if(args[i].equals("-o"))
                    {
                        if(args.length > i)
                            OUTPUT_FILE = args[++i];
                        else
                            throw new Exception("No filename specified after -o");
                    } else
                    {
                        throw new Exception("Invalid switch: " + args[i]);
                    }
                } else
                if(filename == null)
                    filename = args[i];
                else
                    throw new Exception("Error: multiple source files specified.");

        }
        catch(Exception e)
        {
            System.err.println("ppg: " + e.getMessage());
            usage();
        }
        if(filename == null)
        {
            System.err.println("Error: no filename specified.");
            usage();
        }
        FileInputStream fileInput;
        try
        {
            fileInput = new FileInputStream(filename);
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Error: " + filename + " is not found.");
            return;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("ppg: Error: No file name given.");
            return;
        }
        Lexer lex = new Lexer(fileInput, filename);
        Parser parser = new Parser(filename, lex);
        try
        {
            parser.parse();
        }
        catch(Exception e)
        {
            System.out.println("ppg: Exception: " + e.getMessage());
            return;
        }
        Parser _tmp = parser;
        Spec spec = (Spec)Parser.getProgramNode();
        File file = new File(filename);
        String parent = file.getParent();
        spec.parseChain(parent != null ? parent : "");
        PrintStream out = System.out;
        try
        {
            if(OUTPUT_FILE != null)
                out = new PrintStream(new FileOutputStream(OUTPUT_FILE));
            CUPSpec combined = spec.coalesce();
            CodeWriter cw = new CodeWriter(out, 72);
            combined.unparse(cw);
            cw.flush();
        }
        catch(PPGError e)
        {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        catch(IOException e)
        {
            System.out.println("ppg: exception: " + e.getMessage());
            System.exit(1);
        }
    }

    public static void usage()
    {
        System.err.println("Usage: ppg [-symbols ConstClass] <input file>\nwhere:\n\t-c <Class>\tclass prepended to token names to pass to <func>\n\t<input>\ta PPG or CUP source file\n");
        System.exit(1);
    }

    public static final String HEADER = "ppg: ";
    public static final String DEBUG_HEADER = "ppg [debug]: ";
    public static boolean debug = false;
    public static String SYMBOL_CLASS_NAME = "sym";
    public static String OUTPUT_FILE = null;

}
