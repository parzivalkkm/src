// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytecodeReader.java

package soot.JastAddJ;

import java.io.*;

// Referenced classes of package soot.JastAddJ:
//            Program, CompilationUnit

public interface BytecodeReader
{

    public abstract CompilationUnit read(InputStream inputstream, String s, Program program)
        throws FileNotFoundException, IOException;
}
