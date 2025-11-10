// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Try_c extends Stmt_c
    implements Try
{

    public Try_c(Position pos, Block tryBlock, List catchBlocks, Block finallyBlock)
    {
        super(pos);
        this.tryBlock = tryBlock;
        this.catchBlocks = TypedList.copyAndCheck(catchBlocks, polyglot.ast.Catch.class, true);
        this.finallyBlock = finallyBlock;
    }

    public Block tryBlock()
    {
        return tryBlock;
    }

    public Try tryBlock(Block tryBlock)
    {
        Try_c n = (Try_c)copy();
        n.tryBlock = tryBlock;
        return n;
    }

    public List catchBlocks()
    {
        return Collections.unmodifiableList(catchBlocks);
    }

    public Try catchBlocks(List catchBlocks)
    {
        Try_c n = (Try_c)copy();
        n.catchBlocks = TypedList.copyAndCheck(catchBlocks, polyglot.ast.Catch.class, true);
        return n;
    }

    public Block finallyBlock()
    {
        return finallyBlock;
    }

    public Try finallyBlock(Block finallyBlock)
    {
        Try_c n = (Try_c)copy();
        n.finallyBlock = finallyBlock;
        return n;
    }

    protected Try_c reconstruct(Block tryBlock, List catchBlocks, Block finallyBlock)
    {
        if(tryBlock != this.tryBlock || !CollectionUtil.equals(catchBlocks, this.catchBlocks) || finallyBlock != this.finallyBlock)
        {
            Try_c n = (Try_c)copy();
            n.tryBlock = tryBlock;
            n.catchBlocks = TypedList.copyAndCheck(catchBlocks, polyglot.ast.Catch.class, true);
            n.finallyBlock = finallyBlock;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Block tryBlock = (Block)visitChild(this.tryBlock, v);
        List catchBlocks = visitList(this.catchBlocks, v);
        Block finallyBlock = (Block)visitChild(this.finallyBlock, v);
        return reconstruct(tryBlock, catchBlocks, finallyBlock);
    }

    public NodeVisitor exceptionCheckEnter(ExceptionChecker ec)
        throws SemanticException
    {
        ec = (ExceptionChecker)super.exceptionCheckEnter(ec);
        return ec.bypassChildren(this);
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        TypeSystem ts = ec.typeSystem();
        ec = ec.push();
        Block tryBlock = (Block)visitChild(this.tryBlock, ec);
        SubtypeSet thrown = ec.throwsSet();
        SubtypeSet caught = new SubtypeSet(ts.Throwable());
        ec = ec.pop();
        thrown.addAll(ts.uncheckedExceptions());
        Type catchType;
        for(Iterator i = this.catchBlocks.iterator(); i.hasNext(); caught.add(catchType))
        {
            Catch cb = (Catch)i.next();
            catchType = cb.catchType();
            boolean match = false;
            Iterator j = thrown.iterator();
            do
            {
                if(!j.hasNext())
                    break;
                Type ex = (Type)j.next();
                if(!ts.isSubtype(ex, catchType) && !ts.isSubtype(catchType, ex))
                    continue;
                match = true;
                break;
            } while(true);
            if(!match)
                throw new SemanticException("The exception \"" + catchType + "\" is not thrown in the try block.", cb.position());
            if(caught.contains(catchType))
                throw new SemanticException("The exception \"" + catchType + "\" has been caught by an earlier catch block.", cb.position());
        }

        thrown.removeAll(caught);
        List catchBlocks = new ArrayList(this.catchBlocks.size());
        for(Iterator i = this.catchBlocks.iterator(); i.hasNext();)
        {
            Catch cb = (Catch)i.next();
            ec = ec.push();
            cb = (Catch)visitChild(cb, ec);
            catchBlocks.add(cb);
            thrown.addAll(ec.throwsSet());
            ec = ec.pop();
        }

        Block finallyBlock = null;
        if(this.finallyBlock != null)
        {
            ec = ec.push();
            finallyBlock = (Block)visitChild(this.finallyBlock, ec);
            if(!this.finallyBlock.reachable())
                thrown.clear();
            thrown.addAll(ec.throwsSet());
            ec = ec.pop();
        }
        ec.throwsSet().addAll(thrown);
        return reconstruct(tryBlock, catchBlocks, finallyBlock).exceptions(ec.throwsSet());
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        sb.append("try ");
        sb.append(tryBlock.toString());
        int count = 0;
        Iterator it = catchBlocks.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Catch cb = (Catch)it.next();
            if(count++ > 2)
            {
                sb.append("...");
                break;
            }
            sb.append(" ");
            sb.append(cb.toString());
        } while(true);
        if(finallyBlock != null)
        {
            sb.append(" finally ");
            sb.append(finallyBlock.toString());
        }
        return sb.toString();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("try");
        printSubStmt(tryBlock, w, tr);
        Catch cb;
        for(Iterator it = catchBlocks.iterator(); it.hasNext(); printBlock(cb, w, tr))
        {
            cb = (Catch)it.next();
            w.newline(0);
        }

        if(finallyBlock != null)
        {
            w.newline(0);
            w.write("finally");
            printSubStmt(finallyBlock, w, tr);
        }
    }

    public Term entry()
    {
        return tryBlock.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        TypeSystem ts = v.typeSystem();
        CFGBuilder v1 = v.push(this, false);
        CFGBuilder v2 = v.push(this, true);
        Type type;
        for(Iterator i = ts.uncheckedExceptions().iterator(); i.hasNext(); v1.visitThrow(tryBlock.entry(), type))
            type = (Type)i.next();

        Term next;
        if(finallyBlock == null)
        {
            next = this;
        } else
        {
            next = finallyBlock.entry();
            v.visitCFG(finallyBlock, this);
        }
        v1.visitCFG(tryBlock, next);
        Catch cb;
        for(Iterator it = catchBlocks.iterator(); it.hasNext(); v2.visitCFG(cb, next))
            cb = (Catch)it.next();

        return succs;
    }

    protected Block tryBlock;
    protected List catchBlocks;
    protected Block finallyBlock;
}
