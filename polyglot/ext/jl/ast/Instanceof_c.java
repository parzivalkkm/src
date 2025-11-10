// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instanceof_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Instanceof_c extends Expr_c
    implements Instanceof
{

    public Instanceof_c(Position pos, Expr expr, TypeNode compareType)
    {
        super(pos);
        this.expr = expr;
        this.compareType = compareType;
    }

    public Precedence precedence()
    {
        return Precedence.INSTANCEOF;
    }

    public Expr expr()
    {
        return expr;
    }

    public Instanceof expr(Expr expr)
    {
        Instanceof_c n = (Instanceof_c)copy();
        n.expr = expr;
        return n;
    }

    public TypeNode compareType()
    {
        return compareType;
    }

    public Instanceof compareType(TypeNode compareType)
    {
        Instanceof_c n = (Instanceof_c)copy();
        n.compareType = compareType;
        return n;
    }

    protected Instanceof_c reconstruct(Expr expr, TypeNode compareType)
    {
        if(expr != this.expr || compareType != this.compareType)
        {
            Instanceof_c n = (Instanceof_c)copy();
            n.expr = expr;
            n.compareType = compareType;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr expr = (Expr)visitChild(this.expr, v);
        TypeNode compareType = (TypeNode)visitChild(this.compareType, v);
        return reconstruct(expr, compareType);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!compareType.type().isReference())
            throw new SemanticException("Type operand of \"instanceof\" must be a reference type.", compareType.position());
        if(!ts.isCastValid(expr.type(), compareType.type()))
            throw new SemanticException("Expression operand incompatible with type in \"instanceof\".", expr.position());
        else
            return type(ts.Boolean());
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
            return ts.Object();
        else
            return child.type();
    }

    public String toString()
    {
        return expr + " instanceof " + compareType;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        printSubExpr(expr, w, tr);
        w.write(" instanceof ");
        print(compareType, w, tr);
    }

    public Term entry()
    {
        return expr.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(expr, this);
        return succs;
    }

    protected Expr expr;
    protected TypeNode compareType;
}
