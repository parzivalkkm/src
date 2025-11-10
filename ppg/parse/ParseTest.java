// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParseTest.java

package ppg.parse;

import java.io.*;
import ppg.lex.Lexer;
import ppg.spec.Spec;
import ppg.util.CodeWriter;

// Referenced classes of package ppg.parse:
//            Parser

public class ParseTest
{

    private ParseTest()
    {
    }

    public static void main(String args[])
    {
        String filename = null;
        FileInputStream fileInput;
        try
        {
            filename = args[0];
            fileInput = new FileInputStream(filename);
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Error: " + filename + " is not found.");
            return;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("ppg [parsetest]: Error: No file name given.");
            return;
        }
        File f = new File(filename);
        String simpleName = f.getName();
        Lexer lex = new Lexer(fileInput, simpleName);
        Parser parser = new Parser(filename, lex);
        try
        {
            parser.parse();
        }
        catch(Exception e)
        {
            System.out.println("ppg [parsetest]: Exception: " + e.getMessage());
            return;
        }
        Parser _tmp = parser;
        Spec spec = (Spec)Parser.getProgramNode();
        CodeWriter cw = new CodeWriter(System.out, 72);
        try
        {
            spec.unparse(cw);
            cw.flush();
            fileInput.close();
        }
        catch(IOException e)
        {
            System.out.println("ppg [parsetest]: exception: " + e.getMessage());
            return;
        }
    }

    private static final String HEADER = "ppg [parsetest]: ";
}
