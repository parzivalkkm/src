// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.Node;
import polyglot.ast.NullLit;
import polyglot.types.TypeSystem;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            Lit_c

public class NullLit_c extends Lit_c
    implements NullLit
{

    public NullLit_c(Position pos)
    {
        super(pos);
    }

    public Node typeCheck(TypeChecker tc)
    {
        return type(tc.typeSystem().Null());
    }

    public Object objValue()
    {
        return null;
    }

    public String toString()
    {
        return "null";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("null");
    }

    public Object constantValue()
    {
        return null;
    }
}
