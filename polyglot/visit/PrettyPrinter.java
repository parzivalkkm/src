// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrettyPrinter.java

package polyglot.visit;

import java.io.IOException;
import polyglot.ast.JL;
import polyglot.ast.Node;
import polyglot.util.CodeWriter;

public class PrettyPrinter
{

    public PrettyPrinter()
    {
        appendSemicolon = true;
        printType = true;
    }

    public boolean appendSemicolon()
    {
        return appendSemicolon;
    }

    public boolean appendSemicolon(boolean a)
    {
        boolean old = appendSemicolon;
        appendSemicolon = a;
        return old;
    }

    public boolean printType()
    {
        return printType;
    }

    public boolean printType(boolean a)
    {
        boolean old = printType;
        printType = a;
        return old;
    }

    public void print(Node parent, Node child, CodeWriter w)
    {
        if(child != null)
            child.del().prettyPrint(w, this);
    }

    public void printAst(Node ast, CodeWriter w)
    {
        print(null, ast, w);
        try
        {
            w.flush();
        }
        catch(IOException e) { }
    }

    protected boolean appendSemicolon;
    protected boolean printType;
}
