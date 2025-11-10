// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.SemanticException;
import polyglot.types.TypeSystem;
import polyglot.util.*;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            Lit_c

public class FloatLit_c extends Lit_c
    implements FloatLit
{

    public FloatLit_c(Position pos, polyglot.ast.FloatLit.Kind kind, double value)
    {
        super(pos);
        this.kind = kind;
        this.value = value;
    }

    public polyglot.ast.FloatLit.Kind kind()
    {
        return kind;
    }

    public FloatLit kind(polyglot.ast.FloatLit.Kind kind)
    {
        FloatLit_c n = (FloatLit_c)copy();
        n.kind = kind;
        return n;
    }

    public double value()
    {
        return value;
    }

    public FloatLit value(double value)
    {
        FloatLit_c n = (FloatLit_c)copy();
        n.value = value;
        return n;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        if(kind == FloatLit.FLOAT)
            return type(tc.typeSystem().Float());
        if(kind == FloatLit.DOUBLE)
            return type(tc.typeSystem().Double());
        else
            throw new InternalCompilerError("Unrecognized FloatLit kind " + kind);
    }

    public String toString()
    {
        return Double.toString(value);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(kind == FloatLit.FLOAT)
            w.write(Float.toString((float)value) + "F");
        else
        if(kind == FloatLit.DOUBLE)
            w.write(Double.toString(value));
        else
            throw new InternalCompilerError("Unrecognized FloatLit kind " + kind);
    }

    public Object constantValue()
    {
        if(kind == FloatLit.FLOAT)
            return new Float(value);
        else
            return new Double(value);
    }

    public Precedence precedence()
    {
        if(value < 0.0D)
            return Precedence.UNARY;
        else
            return Precedence.LITERAL;
    }

    protected polyglot.ast.FloatLit.Kind kind;
    protected double value;
}
