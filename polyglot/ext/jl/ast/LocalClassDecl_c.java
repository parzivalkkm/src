// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalClassDecl_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.frontend.Pass;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class LocalClassDecl_c extends Stmt_c
    implements LocalClassDecl
{

    public LocalClassDecl_c(Position pos, ClassDecl decl)
    {
        super(pos);
        this.decl = decl;
    }

    public ClassDecl decl()
    {
        return decl;
    }

    public LocalClassDecl decl(ClassDecl decl)
    {
        LocalClassDecl_c n = (LocalClassDecl_c)copy();
        n.decl = decl;
        return n;
    }

    protected LocalClassDecl_c reconstruct(ClassDecl decl)
    {
        if(decl != this.decl)
        {
            LocalClassDecl_c n = (LocalClassDecl_c)copy();
            n.decl = decl;
            return n;
        } else
        {
            return this;
        }
    }

    public Term entry()
    {
        return decl().entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(decl(), this);
        return succs;
    }

    public Node visitChildren(NodeVisitor v)
    {
        ClassDecl decl = (ClassDecl)visitChild(this.decl, v);
        return reconstruct(decl);
    }

    public void addDecls(Context c)
    {
        if(!decl.type().toClass().isLocal())
        {
            throw new InternalCompilerError("Non-local " + decl.type() + " found in method body.");
        } else
        {
            c.addNamed(decl.type().toClass());
            return;
        }
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        return ar.bypassChildren(this);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.ALL)
        {
            Job sj = ar.job().spawn(ar.context(), decl, Pass.CLEAN_SUPER, Pass.ADD_MEMBERS_ALL);
            if(!sj.status())
            {
                if(!sj.reportedErrors())
                    throw new SemanticException("Could not disambiguate local class \"" + decl.name() + "\".", position());
                else
                    throw new SemanticException();
            } else
            {
                ClassDecl d = (ClassDecl)sj.ast();
                LocalClassDecl n = decl(d);
                return n.visitChildren(ar);
            }
        } else
        {
            return this;
        }
    }

    public String toString()
    {
        return decl.toString();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        printBlock(decl, w, tr);
        w.write(";");
    }

    protected ClassDecl decl;
}
