// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JjArrayInit_c.java

package soot.javaToJimple.jj.ast;

import java.util.Iterator;
import java.util.List;
import polyglot.ast.Expr;
import polyglot.ext.jl.ast.ArrayInit_c;
import polyglot.types.ArrayType;
import polyglot.types.Type;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;
import polyglot.visit.AscriptionVisitor;

public class JjArrayInit_c extends ArrayInit_c
{

    public JjArrayInit_c(Position pos, List elements)
    {
        super(pos, elements);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(elements.isEmpty())
            return child.type();
        Type t = av.toType();
        if(t == null)
            return child.type();
        if(!t.isArray())
            throw new InternalCompilerError("Type of array initializer must be an array.", position());
        t = t.toArray().base();
        for(Iterator i = elements.iterator(); i.hasNext();)
        {
            Expr e = (Expr)i.next();
            if(e == child)
                return t;
        }

        return child.type();
    }
}
