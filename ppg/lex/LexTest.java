// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LexTest.java

package ppg.lex;

import java.io.*;

// Referenced classes of package ppg.lex:
//            Lexer, Token

public class LexTest
{

    public LexTest()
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
            System.out.println("ppg [lexertest]: Error: No file name given.");
            return;
        }
        File f = new File(filename);
        String simpleName = f.getName();
        Lexer lex = new Lexer(fileInput, simpleName);
        Token t = null;
        try
        {
            do
            {
                t = lex.getToken();
                t.unparse(System.out);
                if(t.getCode() == 0)
                    break;
                System.out.println();
            } while(true);
            fileInput.close();
        }
        catch(Error e)
        {
            System.out.println(e.getMessage());
            System.exit(1);
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
            System.exit(1);
        }
    }

    private static final String HEADER = "ppg [lexertest]: ";
}
