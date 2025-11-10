// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Labeled_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Labeled_c extends Stmt_c
    implements Labeled
{

    public Labeled_c(Position pos, String label, Stmt statement)
    {
        super(pos);
        this.label = label;
        this.statement = statement;
    }

    public String label()
    {
        return label;
    }

    public Labeled label(String label)
    {
        Labeled_c n = (Labeled_c)copy();
        n.label = label;
        return n;
    }

    public Stmt statement()
    {
        return statement;
    }

    public Labeled statement(Stmt statement)
    {
        Labeled_c n = (Labeled_c)copy();
        n.statement = statement;
        return n;
    }

    protected Labeled_c reconstruct(Stmt statement)
    {
        if(statement != this.statement)
        {
            Labeled_c n = (Labeled_c)copy();
            n.statement = statement;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Stmt statement = (Stmt)visitChild(this.statement, v);
        return reconstruct(statement);
    }

    public String toString()
    {
        return label + ": " + statement;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(label + ": ");
        print(statement, w, tr);
    }

    public Term entry()
    {
        return statement.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.push(this).visitCFG(statement, this);
        return succs;
    }

    protected String label;
    protected Stmt statement;
}
