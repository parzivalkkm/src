// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   If_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class If_c extends Stmt_c
    implements If
{

    public If_c(Position pos, Expr cond, Stmt consequent, Stmt alternative)
    {
        super(pos);
        this.cond = cond;
        this.consequent = consequent;
        this.alternative = alternative;
    }

    public Expr cond()
    {
        return cond;
    }

    public If cond(Expr cond)
    {
        If_c n = (If_c)copy();
        n.cond = cond;
        return n;
    }

    public Stmt consequent()
    {
        return consequent;
    }

    public If consequent(Stmt consequent)
    {
        If_c n = (If_c)copy();
        n.consequent = consequent;
        return n;
    }

    public Stmt alternative()
    {
        return alternative;
    }

    public If alternative(Stmt alternative)
    {
        If_c n = (If_c)copy();
        n.alternative = alternative;
        return n;
    }

    protected If_c reconstruct(Expr cond, Stmt consequent, Stmt alternative)
    {
        if(cond != this.cond || consequent != this.consequent || alternative != this.alternative)
        {
            If_c n = (If_c)copy();
            n.cond = cond;
            n.consequent = consequent;
            n.alternative = alternative;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr cond = (Expr)visitChild(this.cond, v);
        Stmt consequent = (Stmt)visitChild(this.consequent, v);
        Stmt alternative = (Stmt)visitChild(this.alternative, v);
        return reconstruct(cond, consequent, alternative);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.equals(cond.type(), ts.Boolean()))
            throw new SemanticException("Condition of if statement must have boolean type.", cond.position());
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

    public String toString()
    {
        return "if (" + cond + ") " + consequent + (alternative == null ? "" : " else " + alternative);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("if (");
        printBlock(cond, w, tr);
        w.write(")");
        printSubStmt(consequent, w, tr);
        if(alternative != null)
        {
            if(consequent instanceof Block)
                w.write(" ");
            else
                w.allowBreak(0, " ");
            w.write("else");
            printSubStmt(alternative, w, tr);
        }
    }

    public Term entry()
    {
        return cond.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(alternative == null)
        {
            v.visitCFG(cond, FlowGraph.EDGE_KEY_TRUE, consequent.entry(), FlowGraph.EDGE_KEY_FALSE, this);
            v.visitCFG(consequent, this);
        } else
        {
            v.visitCFG(cond, FlowGraph.EDGE_KEY_TRUE, consequent.entry(), FlowGraph.EDGE_KEY_FALSE, alternative.entry());
            v.visitCFG(consequent, this);
            v.visitCFG(alternative, this);
        }
        return succs;
    }

    protected Expr cond;
    protected Stmt consequent;
    protected Stmt alternative;
}
