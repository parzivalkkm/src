// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ErrorManager.java

package java_cup;

import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java_cup.runtime.Symbol;

// Referenced classes of package java_cup:
//            sym

public class ErrorManager
{

    public int getFatalCount()
    {
        return fatals;
    }

    public int getErrorCount()
    {
        return errors;
    }

    public int getWarningCount()
    {
        return warnings;
    }

    public static ErrorManager getManager()
    {
        return errorManager;
    }

    private ErrorManager()
    {
        errors = 0;
        warnings = 0;
        fatals = 0;
    }

    public void emit_fatal(String message)
    {
        System.err.println((new StringBuilder("Fatal : ")).append(message).toString());
        fatals++;
    }

    public void emit_fatal(String message, Symbol sym)
    {
        System.err.println((new StringBuilder("Fatal: ")).append(message).append(" @ ").append(sym).toString());
        fatals++;
    }

    public void emit_warning(String message)
    {
        System.err.println((new StringBuilder("Warning : ")).append(message).toString());
        warnings++;
    }

    public void emit_warning(String message, Symbol sym)
    {
        System.err.println((new StringBuilder("Fatal: ")).append(message).append(" @ ").append(sym).toString());
        warnings++;
    }

    public void emit_error(String message)
    {
        System.err.println((new StringBuilder("Error : ")).append(message).toString());
        errors++;
    }

    public void emit_error(String message, Symbol sym)
    {
        System.err.println((new StringBuilder("Error: ")).append(message).append(" @ ").append(sym).toString());
        errors++;
    }

    private static String convSymbol(Symbol symbol)
    {
        String result = symbol.value != null ? (new StringBuilder(" (\"")).append(symbol.value.toString()).append("\")").toString() : "";
        Field fields[] = java_cup/sym.getFields();
        for(int i = 0; i < fields.length; i++)
            if(Modifier.isPublic(fields[i].getModifiers()))
                try
                {
                    if(fields[i].getInt(null) == symbol.sym)
                        return (new StringBuilder(String.valueOf(fields[i].getName()))).append(result).toString();
                }
                catch(Exception exception) { }

        return (new StringBuilder(String.valueOf(symbol.toString()))).append(result).toString();
    }

    private static ErrorManager errorManager = new ErrorManager();
    private int errors;
    private int warnings;
    private int fatals;

}
