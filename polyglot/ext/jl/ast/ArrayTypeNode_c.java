// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayTypeNode_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            TypeNode_c

public class ArrayTypeNode_c extends TypeNode_c
    implements ArrayTypeNode
{

    public ArrayTypeNode_c(Position pos, TypeNode base)
    {
        super(pos);
        this.base = base;
    }

    public TypeNode base()
    {
        return base;
    }

    public ArrayTypeNode base(TypeNode base)
    {
        ArrayTypeNode_c n = (ArrayTypeNode_c)copy();
        n.base = base;
        return n;
    }

    protected ArrayTypeNode_c reconstruct(TypeNode base)
    {
        if(base != this.base)
        {
            ArrayTypeNode_c n = (ArrayTypeNode_c)copy();
            n.base = base;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode base = (TypeNode)visitChild(this.base, v);
        return reconstruct(base);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        TypeSystem ts = tb.typeSystem();
        return type(ts.arrayOf(position(), base.type()));
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        TypeSystem ts = ar.typeSystem();
        NodeFactory nf = ar.nodeFactory();
        Type baseType = base.type();
        if(!baseType.isCanonical())
            throw new SemanticException("Base type " + baseType + " of array could not be resolved.", base.position());
        else
            return nf.CanonicalTypeNode(position(), ts.arrayOf(position(), baseType));
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        throw new InternalCompilerError(position(), "Cannot type check ambiguous node " + this + ".");
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        throw new InternalCompilerError(position(), "Cannot exception check ambiguous node " + this + ".");
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        print(base, w, tr);
        w.write("[]");
    }

    public void translate(CodeWriter w, Translator tr)
    {
        throw new InternalCompilerError(position(), "Cannot translate ambiguous node " + this + ".");
    }

    public String toString()
    {
        return base.toString() + "[]";
    }

    protected TypeNode base;
}
