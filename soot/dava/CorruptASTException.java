// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CorruptASTException.java

package soot.dava;

import java.io.PrintStream;

// Referenced classes of package soot.dava:
//            DecompilationException

public class CorruptASTException extends DecompilationException
{

    public CorruptASTException(String message)
    {
        System.out.println("The Abstract Syntax Tree is corrupt");
        System.out.println(message);
        report();
    }
}
