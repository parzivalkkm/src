// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecompilationException.java

package soot.dava;

import java.io.PrintStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DecompilationException extends RuntimeException
{

    public DecompilationException()
    {
        System.out.println("DECOMPILATION INCOMPLETE:");
    }

    public DecompilationException(String message)
    {
        super((new StringBuilder()).append("DECOMPILATION INCOMPLETE").append(message).toString());
    }

    public void report()
    {
        System.out.println("\n\nPlease report this exception to nomair.naeem@mail.mcgill.ca");
        System.out.println("Please include the soot version, sample code and this output.\n\n");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/DecompilationException);

}
