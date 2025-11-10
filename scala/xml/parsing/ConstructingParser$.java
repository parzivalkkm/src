// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructingParser.scala

package scala.xml.parsing;

import java.io.File;
import scala.io.*;

// Referenced classes of package scala.xml.parsing:
//            ConstructingParser, MarkupParser

public final class ConstructingParser$
{

    public ConstructingParser fromFile(File inp, boolean preserveWS)
    {
        return (ConstructingParser)(new ConstructingParser(Source$.MODULE$.fromFile(inp, Codec$.MODULE$.fallbackSystemCodec()), preserveWS)).initialize();
    }

    public ConstructingParser fromSource(Source inp, boolean preserveWS)
    {
        return (ConstructingParser)(new ConstructingParser(inp, preserveWS)).initialize();
    }

    private ConstructingParser$()
    {
    }

    public static final ConstructingParser$ MODULE$ = this;

    static 
    {
        new ConstructingParser$();
    }
}
