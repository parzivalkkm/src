// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbQualifierNode_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public class AmbQualifierNode_c extends Node_c
    implements AmbQualifierNode
{

    public AmbQualifierNode_c(Position pos, QualifierNode qual, String name)
    {
        super(pos);
        this.qual = qual;
        this.name = name;
    }

    public Qualifier qualifier()
    {
        return qualifier;
    }

    public String name()
    {
        return name;
    }

    public AmbQualifierNode name(String name)
    {
        AmbQualifierNode_c n = (AmbQualifierNode_c)copy();
        n.name = name;
        return n;
    }

    public QualifierNode qual()
    {
        return qual;
    }

    public AmbQualifierNode qual(QualifierNode qual)
    {
        AmbQualifierNode_c n = (AmbQualifierNode_c)copy();
        n.qual = qual;
        return n;
    }

    public AmbQualifierNode qualifier(Qualifier qualifier)
    {
        AmbQualifierNode_c n = (AmbQualifierNode_c)copy();
        n.qualifier = qualifier;
        return n;
    }

    protected AmbQualifierNode_c reconstruct(QualifierNode qual)
    {
        if(qual != this.qual)
        {
            AmbQualifierNode_c n = (AmbQualifierNode_c)copy();
            n.qual = qual;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        QualifierNode qual = (QualifierNode)visitChild(this.qual, v);
        return reconstruct(qual);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        return qualifier(tb.typeSystem().unknownQualifier(position()));
    }

    public Node disambiguate(AmbiguityRemover sc)
        throws SemanticException
    {
        Node n = sc.nodeFactory().disamb().disambiguate(this, sc, position(), qual, name);
        if(n instanceof QualifierNode)
            return n;
        else
            throw new SemanticException("Could not find type or package \"" + (qual != null ? qual.toString() + "." + name : name) + "\".", position());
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
        if(qual != null)
        {
            print(qual, w, tr);
            w.write(".");
        }
        w.write(name);
    }

    public void translate(CodeWriter w, Translator tr)
    {
        throw new InternalCompilerError(position(), "Cannot translate ambiguous node " + this + ".");
    }

    public String toString()
    {
        return (qual != null ? qual.toString() + "." + name : name) + "{amb}";
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name \"" + name + "\")");
        w.end();
    }

    protected Qualifier qualifier;
    protected QualifierNode qual;
    protected String name;
}
