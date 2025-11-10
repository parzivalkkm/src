// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBlock_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.Context;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public abstract class AbstractBlock_c extends Stmt_c
    implements Block
{

    public AbstractBlock_c(Position pos, List statements)
    {
        super(pos);
        this.statements = TypedList.copyAndCheck(statements, polyglot.ast.Stmt.class, true);
    }

    public List statements()
    {
        return statements;
    }

    public Block statements(List statements)
    {
        AbstractBlock_c n = (AbstractBlock_c)copy();
        n.statements = TypedList.copyAndCheck(statements, polyglot.ast.Stmt.class, true);
        return n;
    }

    public Block append(Stmt stmt)
    {
        List l = new ArrayList(statements.size() + 1);
        l.addAll(statements);
        l.add(stmt);
        return statements(l);
    }

    public Block prepend(Stmt stmt)
    {
        List l = new ArrayList(statements.size() + 1);
        l.add(stmt);
        l.addAll(statements);
        return statements(l);
    }

    protected AbstractBlock_c reconstruct(List statements)
    {
        if(!CollectionUtil.equals(statements, this.statements))
        {
            AbstractBlock_c n = (AbstractBlock_c)copy();
            n.statements = TypedList.copyAndCheck(statements, polyglot.ast.Stmt.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        List statements = visitList(this.statements, v);
        return reconstruct(statements);
    }

    public Context enterScope(Context c)
    {
        return c.pushBlock();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.begin(0);
        Iterator i = statements.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Stmt n = (Stmt)i.next();
            printBlock(n, w, tr);
            if(i.hasNext())
                w.newline(0);
        } while(true);
        w.end();
    }

    public Term entry()
    {
        return listEntry(statements, this);
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFGList(statements, this);
        return succs;
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        sb.append("{");
        int count = 0;
        Iterator i = statements.iterator();
        do
        {
            if(!i.hasNext())
                break;
            if(count++ > 2)
            {
                sb.append(" ...");
                break;
            }
            Stmt n = (Stmt)i.next();
            sb.append(" ");
            sb.append(n.toString());
        } while(true);
        sb.append(" }");
        return sb.toString();
    }

    protected List statements;
}
