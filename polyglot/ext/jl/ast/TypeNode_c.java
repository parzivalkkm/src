// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeNode_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.Node;
import polyglot.ast.TypeNode;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.PrettyPrinter;
import polyglot.visit.TypeBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public abstract class TypeNode_c extends Node_c
    implements TypeNode
{

    public TypeNode_c(Position pos)
    {
        super(pos);
    }

    public Qualifier qualifier()
    {
        return type();
    }

    public Type type()
    {
        return type;
    }

    public TypeNode type(Type type)
    {
        TypeNode_c n = (TypeNode_c)copy();
        n.type = type;
        return n;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        if(type == null)
        {
            TypeSystem ts = tb.typeSystem();
            return type(ts.unknownType(position()));
        } else
        {
            return this;
        }
    }

    public String toString()
    {
        if(type != null)
            return type.toString();
        else
            return "<unknown type>";
    }

    public abstract void prettyPrint(CodeWriter codewriter, PrettyPrinter prettyprinter);

    protected Type type;
}
