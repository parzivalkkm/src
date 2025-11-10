// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaFlowAnalysisException.java

package soot.dava;

import java.io.PrintStream;

// Referenced classes of package soot.dava:
//            DecompilationException

public class DavaFlowAnalysisException extends DecompilationException
{

    public DavaFlowAnalysisException()
    {
    }

    public DavaFlowAnalysisException(String message)
    {
        System.out.println("There was an Error During the Structural Flow Analysis in Dava");
        System.out.println(message);
        report();
    }
}
