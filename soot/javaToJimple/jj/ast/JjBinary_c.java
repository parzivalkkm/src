// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjBinary_c.java

package soot.javaToJimple.jj.ast;

import polyglot.ast.Binary;
import polyglot.ast.Expr;
import polyglot.ext.jl.ast.Binary_c;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjBinary_c extends Binary_c
{

    public JjBinary_c(Position pos, Expr left, polyglot.ast.Binary.Operator op, Expr right)
    {
        super(pos, left, op, right);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        Expr other;
        if(child == left)
            other = right;
        else
        if(child == right)
            other = left;
        else
            return child.type();
        TypeSystem ts = av.typeSystem();
        if(op == EQ || op == NE)
        {
            if(other.type().isReference() || other.type().isNull())
                return ts.Object();
            if(other.type().isBoolean())
                return ts.Boolean();
            if(other.type().isNumeric())
            {
                if(other.type().isDouble() || child.type().isDouble())
                    return ts.Double();
                if(other.type().isFloat() || child.type().isFloat())
                    return ts.Float();
                if(other.type().isLong() || child.type().isLong())
                    return ts.Long();
                else
                    return ts.Int();
            }
        }
        if(op == ADD && ts.equals(type, ts.String()))
            return ts.String();
        if(op == GT || op == LT || op == GE || op == LE)
        {
            if(other.type().isBoolean())
                return ts.Boolean();
            if(other.type().isNumeric())
            {
                if(other.type().isDouble() || child.type().isDouble())
                    return ts.Double();
                if(other.type().isFloat() || child.type().isFloat())
                    return ts.Float();
                if(other.type().isLong() || child.type().isLong())
                    return ts.Long();
                else
                    return ts.Int();
            }
        }
        if(op == COND_OR || op == COND_AND)
            return ts.Boolean();
        if(op == BIT_AND || op == BIT_OR || op == BIT_XOR)
        {
            if(other.type().isBoolean())
                return ts.Boolean();
            if(other.type().isNumeric())
                if(other.type().isLong() || child.type().isLong())
                    return ts.Long();
                else
                    return ts.Int();
        }
        if((op == ADD || op == SUB || op == MUL || op == DIV || op == MOD) && other.type().isNumeric())
        {
            if(other.type().isDouble() || child.type().isDouble())
                return ts.Double();
            if(other.type().isFloat() || child.type().isFloat())
                return ts.Float();
            if(other.type().isLong() || child.type().isLong())
                return ts.Long();
            else
                return ts.Int();
        }
        if(op == SHL || op == SHR || op == USHR)
        {
            if(child == right || !child.type().isLong())
                return ts.Int();
            else
                return child.type();
        } else
        {
            return child.type();
        }
    }
}
