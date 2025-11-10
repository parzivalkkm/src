// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.CharLit;
import polyglot.ast.Node;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.*;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            NumLit_c

public class CharLit_c extends NumLit_c
    implements CharLit
{

    public CharLit_c(Position pos, char value)
    {
        super(pos, value);
    }

    public char value()
    {
        return (char)(int)longValue();
    }

    public CharLit value(char value)
    {
        CharLit_c n = (CharLit_c)copy();
        n.value = value;
        return n;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        return type(tc.typeSystem().Char());
    }

    public String toString()
    {
        return "'" + StringUtil.escape((char)(int)value) + "'";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("'");
        w.write(StringUtil.escape((char)(int)value));
        w.write("'");
    }

    public Object constantValue()
    {
        return new Character((char)(int)value);
    }
}
