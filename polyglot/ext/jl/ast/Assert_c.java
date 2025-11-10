// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assert_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.main.Options;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Assert_c extends Stmt_c
    implements Assert
{

    public Assert_c(Position pos, Expr cond, Expr errorMessage)
    {
        super(pos);
        this.cond = cond;
        this.errorMessage = errorMessage;
    }

    public Expr cond()
    {
        return cond;
    }

    public Assert cond(Expr cond)
    {
        Assert_c n = (Assert_c)copy();
        n.cond = cond;
        return n;
    }

    public Expr errorMessage()
    {
        return errorMessage;
    }

    public Assert errorMessage(Expr errorMessage)
    {
        Assert_c n = (Assert_c)copy();
        n.errorMessage = errorMessage;
        return n;
    }

    protected Assert_c reconstruct(Expr cond, Expr errorMessage)
    {
        if(cond != this.cond || errorMessage != this.errorMessage)
        {
            Assert_c n = (Assert_c)copy();
            n.cond = cond;
            n.errorMessage = errorMessage;
            return n;
        } else
        {
            return this;
        }
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!Options.global.assertions)
        {
            ErrorQueue eq = tc.errorQueue();
            eq.enqueue(0, "assert statements are disabled. Recompile with -assert and ensure the post compiler supports assert (e.g., -post \"javac -source 1.4\"). Removing the statement and continuing.", cond.position());
        }
        if(!ts.equals(cond.type(), ts.Boolean()))
            throw new SemanticException("Condition of assert statement must have boolean type.", cond.position());
        if(errorMessage != null && ts.equals(errorMessage.type(), ts.Void()))
            throw new SemanticException("Error message in assert statement must have a value.", errorMessage.position());
        else
            return this;
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == cond)
            return ts.Boolean();
        else
            return child.type();
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr cond = (Expr)visitChild(this.cond, v);
        Expr errorMessage = (Expr)visitChild(this.errorMessage, v);
        return reconstruct(cond, errorMessage);
    }

    public String toString()
    {
        return "assert " + cond.toString() + (errorMessage == null ? "" : ": " + errorMessage.toString()) + ";";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("assert ");
        print(cond, w, tr);
        if(errorMessage != null)
        {
            w.write(": ");
            print(errorMessage, w, tr);
        }
        w.write(";");
    }

    public void translate(CodeWriter w, Translator tr)
    {
        if(!Options.global.assertions)
            w.write(";");
        else
            prettyPrint(w, tr);
    }

    public Term entry()
    {
        return cond.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(errorMessage != null)
        {
            v.visitCFG(cond, errorMessage.entry());
            v.visitCFG(errorMessage, this);
        } else
        {
            v.visitCFG(cond, this);
        }
        return succs;
    }

    protected Expr cond;
    protected Expr errorMessage;
}
