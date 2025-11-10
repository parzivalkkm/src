// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Expr_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public abstract class Expr_c extends Term_c
    implements Expr
{

    public Expr_c(Position pos)
    {
        super(pos);
    }

    public Type type()
    {
        return type;
    }

    public Expr type(Type type)
    {
        if(type == this.type)
        {
            return this;
        } else
        {
            Expr_c n = (Expr_c)copy();
            n.type = type;
            return n;
        }
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(type != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(type " + type + ")");
            w.end();
        }
    }

    public Precedence precedence()
    {
        return Precedence.UNKNOWN;
    }

    public boolean isConstant()
    {
        return false;
    }

    public Object constantValue()
    {
        return null;
    }

    public String stringValue()
    {
        return (String)constantValue();
    }

    public boolean booleanValue()
    {
        return ((Boolean)constantValue()).booleanValue();
    }

    public byte byteValue()
    {
        return ((Byte)constantValue()).byteValue();
    }

    public short shortValue()
    {
        return ((Short)constantValue()).shortValue();
    }

    public char charValue()
    {
        return ((Character)constantValue()).charValue();
    }

    public int intValue()
    {
        return ((Integer)constantValue()).intValue();
    }

    public long longValue()
    {
        return ((Long)constantValue()).longValue();
    }

    public float floatValue()
    {
        return ((Float)constantValue()).floatValue();
    }

    public double doubleValue()
    {
        return ((Double)constantValue()).doubleValue();
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        return type(tb.typeSystem().unknownType(position()));
    }

    public void printSubExpr(Expr expr, CodeWriter w, PrettyPrinter pp)
    {
        printSubExpr(expr, true, w, pp);
    }

    public void printSubExpr(Expr expr, boolean associative, CodeWriter w, PrettyPrinter pp)
    {
        if(!associative && precedence().equals(expr.precedence()) || precedence().isTighter(expr.precedence()))
        {
            w.write("(");
            printBlock(expr, w, pp);
            w.write(")");
        } else
        {
            printBlock(expr, w, pp);
        }
    }

    protected Type type;
}
