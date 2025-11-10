// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JL_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.JL;
import polyglot.ast.Node;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Ext_c

public class JL_c extends Ext_c
    implements JL
{

    public JL_c()
    {
    }

    public JL jl()
    {
        return node();
    }

    public Node visitChildren(NodeVisitor v)
    {
        return jl().visitChildren(v);
    }

    public Context enterScope(Context c)
    {
        return jl().enterScope(c);
    }

    public Context enterScope(Node child, Context c)
    {
        return jl().enterScope(child, c);
    }

    public void addDecls(Context c)
    {
        jl().addDecls(c);
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        return jl().buildTypesEnter(tb);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        return jl().buildTypes(tb);
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        return jl().disambiguateEnter(ar);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        return jl().disambiguate(ar);
    }

    public NodeVisitor addMembersEnter(AddMemberVisitor am)
        throws SemanticException
    {
        return jl().addMembersEnter(am);
    }

    public Node addMembers(AddMemberVisitor am)
        throws SemanticException
    {
        return jl().addMembers(am);
    }

    public NodeVisitor typeCheckEnter(TypeChecker tc)
        throws SemanticException
    {
        return jl().typeCheckEnter(tc);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        return jl().typeCheck(tc);
    }

    public NodeVisitor exceptionCheckEnter(ExceptionChecker ec)
        throws SemanticException
    {
        return jl().exceptionCheckEnter(ec);
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        return jl().exceptionCheck(ec);
    }

    public List throwTypes(TypeSystem ts)
    {
        return jl().throwTypes(ts);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter pp)
    {
        jl().prettyPrint(w, pp);
    }

    public void translate(CodeWriter w, Translator tr)
    {
        jl().translate(w, tr);
    }
}
