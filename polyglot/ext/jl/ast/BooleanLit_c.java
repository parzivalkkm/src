// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.BooleanLit;
import polyglot.ast.Node;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            Lit_c

public class BooleanLit_c extends Lit_c
    implements BooleanLit
{

    public BooleanLit_c(Position pos, boolean value)
    {
        super(pos);
        this.value = value;
    }

    public boolean value()
    {
        return value;
    }

    public BooleanLit value(boolean value)
    {
        BooleanLit_c n = (BooleanLit_c)copy();
        n.value = value;
        return n;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        return type(tc.typeSystem().Boolean());
    }

    public String toString()
    {
        return String.valueOf(value);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(String.valueOf(value));
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(value " + value + ")");
        w.end();
    }

    public Object constantValue()
    {
        return Boolean.valueOf(value);
    }

    protected boolean value;
}
