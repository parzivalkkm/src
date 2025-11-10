// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Catch_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Catch_c extends Stmt_c
    implements Catch
{

    public Catch_c(Position pos, Formal formal, Block body)
    {
        super(pos);
        this.formal = formal;
        this.body = body;
    }

    public Type catchType()
    {
        return formal.declType();
    }

    public Formal formal()
    {
        return formal;
    }

    public Catch formal(Formal formal)
    {
        Catch_c n = (Catch_c)copy();
        n.formal = formal;
        return n;
    }

    public Block body()
    {
        return body;
    }

    public Catch body(Block body)
    {
        Catch_c n = (Catch_c)copy();
        n.body = body;
        return n;
    }

    protected Catch_c reconstruct(Formal formal, Block body)
    {
        if(formal != this.formal || body != this.body)
        {
            Catch_c n = (Catch_c)copy();
            n.formal = formal;
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Formal formal = (Formal)visitChild(this.formal, v);
        Block body = (Block)visitChild(this.body, v);
        return reconstruct(formal, body);
    }

    public Context enterScope(Context c)
    {
        return c.pushBlock();
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!catchType().isThrowable())
            throw new SemanticException("Can only throw subclasses of \"" + ts.Throwable() + "\".", formal.position());
        else
            return this;
    }

    public String toString()
    {
        return "catch (" + formal + ") " + body;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("catch (");
        printBlock(formal, w, tr);
        w.write(")");
        printSubStmt(body, w, tr);
    }

    public Term entry()
    {
        return formal.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(formal, body.entry());
        v.visitCFG(body, this);
        return succs;
    }

    protected Formal formal;
    protected Block body;
}
