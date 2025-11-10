// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.*;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            NumLit_c

public class IntLit_c extends NumLit_c
    implements IntLit
{

    public IntLit_c(Position pos, polyglot.ast.IntLit.Kind kind, long value)
    {
        super(pos, value);
        this.kind = kind;
    }

    public boolean boundary()
    {
        return kind == IntLit.INT && (int)value == 0x80000000 || kind == IntLit.LONG && value == 0x8000000000000000L;
    }

    public long value()
    {
        return longValue();
    }

    public IntLit value(long value)
    {
        IntLit_c n = (IntLit_c)copy();
        n.value = value;
        return n;
    }

    public polyglot.ast.IntLit.Kind kind()
    {
        return kind;
    }

    public IntLit kind(polyglot.ast.IntLit.Kind kind)
    {
        IntLit_c n = (IntLit_c)copy();
        n.kind = kind;
        return n;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        polyglot.ast.IntLit.Kind kind = kind();
        if(kind == IntLit.INT)
            return type(ts.Int());
        if(kind == IntLit.LONG)
            return type(ts.Long());
        else
            throw new InternalCompilerError("Unrecognized IntLit kind " + kind);
    }

    public String positiveToString()
    {
        if(kind() == IntLit.LONG)
            if(boundary())
                return "9223372036854775808L";
            else
                return Long.toString(value) + "L";
        if(boundary())
            return "2147483648";
        else
            return Long.toString(value);
    }

    public String toString()
    {
        if(kind() == IntLit.LONG)
            return Long.toString(value) + "L";
        else
            return Long.toString(value);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(toString());
    }

    public Object constantValue()
    {
        if(kind() == IntLit.LONG)
            return new Long(value);
        else
            return new Integer((int)value);
    }

    public Precedence precedence()
    {
        if(value < 0L && !boundary())
            return Precedence.UNARY;
        else
            return Precedence.LITERAL;
    }

    protected polyglot.ast.IntLit.Kind kind;
}
