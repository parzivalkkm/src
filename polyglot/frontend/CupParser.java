// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CupParser.java

package polyglot.frontend;

import java.io.IOException;
import java_cup.runtime.Symbol;
import java_cup.runtime.lr_parser;
import polyglot.ast.Node;
import polyglot.ast.SourceFile;
import polyglot.util.ErrorQueue;

// Referenced classes of package polyglot.frontend:
//            Parser, Source

public class CupParser
    implements Parser
{

    public CupParser(lr_parser grm, Source source, ErrorQueue eq)
    {
        this.grm = grm;
        this.source = source;
        this.eq = eq;
    }

    public Node parse()
    {
        SourceFile sf;
        Symbol sym = grm.parse();
        if(sym == null || !(sym.value instanceof Node))
            break MISSING_BLOCK_LABEL_41;
        sf = (SourceFile)sym.value;
        return sf.source(source);
        try
        {
            eq.enqueue(4, "Unable to parse " + source.name() + ".");
        }
        catch(IOException e)
        {
            eq.enqueue(2, e.getMessage());
        }
        catch(RuntimeException e)
        {
            throw e;
        }
        catch(Exception e)
        {
            if(e.getMessage() != null)
                eq.enqueue(4, e.getMessage());
        }
        return null;
    }

    public String toString()
    {
        return "CupParser(" + grm.getClass().getName() + ")";
    }

    lr_parser grm;
    Source source;
    ErrorQueue eq;
}
