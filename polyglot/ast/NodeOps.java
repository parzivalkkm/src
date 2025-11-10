// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeOps.java

package polyglot.ast;

import java.util.List;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.visit.*;

// Referenced classes of package polyglot.ast:
//            Node

public interface NodeOps
{

    public abstract Node visitChildren(NodeVisitor nodevisitor);

    public abstract Context enterScope(Context context);

    public abstract Context enterScope(Node node, Context context);

    public abstract void addDecls(Context context);

    public abstract NodeVisitor buildTypesEnter(TypeBuilder typebuilder)
        throws SemanticException;

    public abstract Node buildTypes(TypeBuilder typebuilder)
        throws SemanticException;

    public abstract NodeVisitor disambiguateEnter(AmbiguityRemover ambiguityremover)
        throws SemanticException;

    public abstract Node disambiguate(AmbiguityRemover ambiguityremover)
        throws SemanticException;

    public abstract NodeVisitor addMembersEnter(AddMemberVisitor addmembervisitor)
        throws SemanticException;

    public abstract Node addMembers(AddMemberVisitor addmembervisitor)
        throws SemanticException;

    public abstract NodeVisitor typeCheckEnter(TypeChecker typechecker)
        throws SemanticException;

    public abstract Node typeCheck(TypeChecker typechecker)
        throws SemanticException;

    public abstract NodeVisitor exceptionCheckEnter(ExceptionChecker exceptionchecker)
        throws SemanticException;

    public abstract Node exceptionCheck(ExceptionChecker exceptionchecker)
        throws SemanticException;

    public abstract List throwTypes(TypeSystem typesystem);

    public abstract void prettyPrint(CodeWriter codewriter, PrettyPrinter prettyprinter);

    public abstract void translate(CodeWriter codewriter, Translator translator);
}
