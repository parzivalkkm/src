// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Return_c.java

package polyglot.ext.jl.ast;

import java.util.Collections;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Return_c extends Stmt_c
    implements Return
{

    public Return_c(Position pos, Expr expr)
    {
        super(pos);
        this.expr = expr;
    }

    public Expr expr()
    {
        return expr;
    }

    public Return expr(Expr expr)
    {
        Return_c n = (Return_c)copy();
        n.expr = expr;
        return n;
    }

    protected Return_c reconstruct(Expr expr)
    {
        if(expr != this.expr)
        {
            Return_c n = (Return_c)copy();
            n.expr = expr;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr expr = (Expr)visitChild(this.expr, v);
        return reconstruct(expr);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        Context c = tc.context();
        polyglot.types.CodeInstance ci = c.currentCode();
        if(ci instanceof InitializerInstance)
            throw new SemanticException("Cannot return from an initializer block.", position());
        if(ci instanceof ConstructorInstance)
            if(expr != null)
                throw new SemanticException("Cannot return a value from " + ci + ".", position());
            else
                return this;
        if(ci instanceof MethodInstance)
        {
            MethodInstance mi = (MethodInstance)ci;
            if(mi.returnType().isVoid())
                if(expr != null)
                    throw new SemanticException("Cannot return a value from " + mi + ".", position());
                else
                    return this;
            if(expr == null)
                throw new SemanticException("Must return a value from " + mi + ".", position());
            if(ts.isImplicitCastValid(expr.type(), mi.returnType()))
                return this;
            if(ts.numericConversionValid(mi.returnType(), expr.constantValue()))
                return this;
            else
                throw new SemanticException("Cannot return expression of type " + expr.type() + " from " + mi + ".", expr.position());
        } else
        {
            throw new InternalCompilerError("Unrecognized code type.");
        }
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == expr)
        {
            Context c = av.context();
            polyglot.types.CodeInstance ci = c.currentCode();
            if(ci instanceof MethodInstance)
            {
                MethodInstance mi = (MethodInstance)ci;
                TypeSystem ts = av.typeSystem();
                if(ts.numericConversionValid(mi.returnType(), child.constantValue()))
                    return child.type();
                else
                    return mi.returnType();
            }
        }
        return child.type();
    }

    public String toString()
    {
        return "return" + (expr == null ? "" : " " + expr) + ";";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("return");
        if(expr != null)
        {
            w.write(" ");
            print(expr, w, tr);
        }
        w.write(";");
    }

    public Term entry()
    {
        if(expr != null)
            return expr.entry();
        else
            return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(expr != null)
            v.visitCFG(expr, this);
        v.visitReturn(this);
        return Collections.EMPTY_LIST;
    }

    protected Expr expr;
}
