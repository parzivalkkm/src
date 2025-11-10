// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaParser.java

package soot.JastAddJ;

import beaver.Parser;
import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package soot.JastAddJ:
//            CompilationUnit

public interface JavaParser
{

    public abstract CompilationUnit parse(InputStream inputstream, String s)
        throws IOException, beaver.Parser.Exception;
}
