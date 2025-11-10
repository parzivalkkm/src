// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   For_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Loop_c

public class For_c extends Loop_c
    implements For
{

    public For_c(Position pos, List inits, Expr cond, List iters, Stmt body)
    {
        super(pos);
        this.inits = TypedList.copyAndCheck(inits, polyglot.ast.ForInit.class, true);
        this.cond = cond;
        this.iters = TypedList.copyAndCheck(iters, polyglot.ast.ForUpdate.class, true);
        this.body = body;
    }

    public List inits()
    {
        return Collections.unmodifiableList(inits);
    }

    public For inits(List inits)
    {
        For_c n = (For_c)copy();
        n.inits = TypedList.copyAndCheck(inits, polyglot.ast.ForInit.class, true);
        return n;
    }

    public Expr cond()
    {
        return cond;
    }

    public For cond(Expr cond)
    {
        For_c n = (For_c)copy();
        n.cond = cond;
        return n;
    }

    public List iters()
    {
        return Collections.unmodifiableList(iters);
    }

    public For iters(List iters)
    {
        For_c n = (For_c)copy();
        n.iters = TypedList.copyAndCheck(iters, polyglot.ast.ForUpdate.class, true);
        return n;
    }

    public Stmt body()
    {
        return body;
    }

    public For body(Stmt body)
    {
        For_c n = (For_c)copy();
        n.body = body;
        return n;
    }

    protected For_c reconstruct(List inits, Expr cond, List iters, Stmt body)
    {
        if(!CollectionUtil.equals(inits, this.inits) || cond != this.cond || !CollectionUtil.equals(iters, this.iters) || body != this.body)
        {
            For_c n = (For_c)copy();
            n.inits = TypedList.copyAndCheck(inits, polyglot.ast.ForInit.class, true);
            n.cond = cond;
            n.iters = TypedList.copyAndCheck(iters, polyglot.ast.ForUpdate.class, true);
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        List inits = visitList(this.inits, v);
        Expr cond = (Expr)visitChild(this.cond, v);
        List iters = visitList(this.iters, v);
        Stmt body = (Stmt)visitChild(this.body, v);
        return reconstruct(inits, cond, iters, body);
    }

    public Context enterScope(Context c)
    {
        return c.pushBlock();
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts;
label0:
        {
            ts = tc.typeSystem();
            Type t = null;
            LocalDecl d;
            Type dt;
label1:
            do
            {
                for(Iterator i = inits.iterator(); i.hasNext();)
                {
                    ForInit s = (ForInit)i.next();
                    if(s instanceof LocalDecl)
                    {
                        d = (LocalDecl)s;
                        dt = d.type().type();
                        if(t != null)
                            continue label1;
                        t = dt;
                    }
                }

                break label0;
            } while(t.equals(dt));
            throw new InternalCompilerError("Local variable declarations in a for loop initializer must all be the same type, in this case " + t + ", not " + dt + ".", d.position());
        }
        if(cond != null && !ts.isImplicitCastValid(cond.type(), ts.Boolean()))
            throw new SemanticException("The condition of a for statement must have boolean type.", cond.position());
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

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("for (");
        w.begin(0);
        if(inits != null)
        {
            boolean first = true;
            Iterator i = inits.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                ForInit s = (ForInit)i.next();
                printForInit(s, w, tr, first);
                first = false;
                if(i.hasNext())
                {
                    w.write(",");
                    w.allowBreak(2, " ");
                }
            } while(true);
        }
        w.write(";");
        w.allowBreak(0);
        if(cond != null)
            printBlock(cond, w, tr);
        w.write(";");
        w.allowBreak(0);
        if(iters != null)
        {
            Iterator i = iters.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                ForUpdate s = (ForUpdate)i.next();
                printForUpdate(s, w, tr);
                if(i.hasNext())
                {
                    w.write(",");
                    w.allowBreak(2, " ");
                }
            } while(true);
        }
        w.end();
        w.write(")");
        printSubStmt(body, w, tr);
    }

    public String toString()
    {
        return "for (...) ...";
    }

    private void printForInit(ForInit s, CodeWriter w, PrettyPrinter tr, boolean printType)
    {
        boolean oldSemiColon = tr.appendSemicolon(false);
        boolean oldPrintType = tr.printType(printType);
        printBlock(s, w, tr);
        tr.printType(oldPrintType);
        tr.appendSemicolon(oldSemiColon);
    }

    private void printForUpdate(ForUpdate s, CodeWriter w, PrettyPrinter tr)
    {
        boolean oldSemiColon = tr.appendSemicolon(false);
        printBlock(s, w, tr);
        tr.appendSemicolon(oldSemiColon);
    }

    public Term entry()
    {
        return listEntry(inits, cond == null ? body.entry() : cond.entry());
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFGList(inits, cond == null ? body.entry() : cond.entry());
        if(cond != null)
            if(condIsConstantTrue())
                v.visitCFG(cond, body.entry());
            else
                v.visitCFG(cond, FlowGraph.EDGE_KEY_TRUE, body.entry(), FlowGraph.EDGE_KEY_FALSE, this);
        v.push(this).visitCFG(body, continueTarget());
        v.visitCFGList(iters, cond == null ? body.entry() : cond.entry());
        return succs;
    }

    public Term continueTarget()
    {
        return listEntry(iters, cond == null ? body.entry() : cond.entry());
    }

    protected List inits;
    protected Expr cond;
    protected List iters;
    protected Stmt body;
}
