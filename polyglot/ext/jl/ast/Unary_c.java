// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unary_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Unary_c extends Expr_c
    implements Unary
{

    public Unary_c(Position pos, polyglot.ast.Unary.Operator op, Expr expr)
    {
        super(pos);
        this.op = op;
        this.expr = expr;
    }

    public Precedence precedence()
    {
        return Precedence.UNARY;
    }

    public Expr expr()
    {
        return expr;
    }

    public Unary expr(Expr expr)
    {
        Unary_c n = (Unary_c)copy();
        n.expr = expr;
        return n;
    }

    public polyglot.ast.Unary.Operator operator()
    {
        return op;
    }

    public Unary operator(polyglot.ast.Unary.Operator op)
    {
        Unary_c n = (Unary_c)copy();
        n.op = op;
        return n;
    }

    protected Unary_c reconstruct(Expr expr)
    {
        if(expr != this.expr)
        {
            Unary_c n = (Unary_c)copy();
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
        if(op == Unary.POST_INC || op == Unary.POST_DEC || op == Unary.PRE_INC || op == Unary.PRE_DEC)
        {
            if(!expr.type().isNumeric())
                throw new SemanticException("Operand of " + op + " operator must be numeric.", expr.position());
            if(!(expr instanceof Variable))
                throw new SemanticException("Operand of " + op + " operator must be a variable.", expr.position());
            if(((Variable)expr).flags().isFinal())
                throw new SemanticException("Operand of " + op + " operator must be a non-final variable.", expr.position());
            else
                return type(expr.type());
        }
        if(op == Unary.BIT_NOT)
            if(!ts.isImplicitCastValid(expr.type(), ts.Long()))
                throw new SemanticException("Operand of " + op + " operator must be numeric.", expr.position());
            else
                return type(ts.promote(expr.type()));
        if(op == Unary.NEG || op == Unary.POS)
            if(!expr.type().isNumeric())
                throw new SemanticException("Operand of " + op + " operator must be numeric.", expr.position());
            else
                return type(ts.promote(expr.type()));
        if(op == Unary.NOT)
        {
            if(!expr.type().isBoolean())
                throw new SemanticException("Operand of " + op + " operator must be boolean.", expr.position());
            else
                return type(expr.type());
        } else
        {
            return this;
        }
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child != expr)
            break MISSING_BLOCK_LABEL_216;
        if(op != Unary.POST_INC && op != Unary.POST_DEC && op != Unary.PRE_INC && op != Unary.PRE_DEC)
            break MISSING_BLOCK_LABEL_90;
        if(ts.isImplicitCastValid(child.type(), av.toType()))
            return ts.promote(child.type());
        return av.toType();
        if(op != Unary.NEG && op != Unary.POS)
            break MISSING_BLOCK_LABEL_147;
        if(ts.isImplicitCastValid(child.type(), av.toType()))
            return ts.promote(child.type());
        return av.toType();
        if(op != Unary.BIT_NOT)
            break MISSING_BLOCK_LABEL_194;
        if(ts.isImplicitCastValid(child.type(), av.toType()))
            return ts.promote(child.type());
        return av.toType();
        if(op == Unary.NOT)
            return ts.Boolean();
        break MISSING_BLOCK_LABEL_216;
        SemanticException e;
        e;
        return child.type();
    }

    public String toString()
    {
        if(op == Unary.NEG && (expr instanceof IntLit) && ((IntLit)expr).boundary())
            return op.toString() + ((IntLit)expr).positiveToString();
        if(op.isPrefix())
            return op.toString() + expr.toString();
        else
            return expr.toString() + op.toString();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(op == Unary.NEG && (expr instanceof IntLit) && ((IntLit)expr).boundary())
        {
            w.write(op.toString());
            w.write(((IntLit)expr).positiveToString());
        } else
        if(op.isPrefix())
        {
            w.write(op.toString());
            printSubExpr(expr, false, w, tr);
        } else
        {
            printSubExpr(expr, false, w, tr);
            w.write(op.toString());
        }
    }

    public Term entry()
    {
        return expr.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(expr.type().isBoolean())
            v.visitCFG(expr, FlowGraph.EDGE_KEY_TRUE, this, FlowGraph.EDGE_KEY_FALSE, this);
        else
            v.visitCFG(expr, this);
        return succs;
    }

    public boolean isConstant()
    {
        return expr.isConstant();
    }

    public Object constantValue()
    {
        if(!isConstant())
            return null;
        Object v = expr.constantValue();
        if(v instanceof Boolean)
        {
            boolean vv = ((Boolean)v).booleanValue();
            if(op == Unary.NOT)
                return Boolean.valueOf(!vv);
        }
        if(v instanceof Double)
        {
            double vv = ((Double)v).doubleValue();
            if(op == Unary.POS)
                return new Double(vv);
            if(op == Unary.NEG)
                return new Double(-vv);
        }
        if(v instanceof Float)
        {
            float vv = ((Float)v).floatValue();
            if(op == Unary.POS)
                return new Float(vv);
            if(op == Unary.NEG)
                return new Float(-vv);
        }
        if(v instanceof Long)
        {
            long vv = ((Long)v).longValue();
            if(op == Unary.BIT_NOT)
                return new Long(~vv);
            if(op == Unary.POS)
                return new Long(vv);
            if(op == Unary.NEG)
                return new Long(-vv);
        }
        if(v instanceof Integer)
        {
            int vv = ((Integer)v).intValue();
            if(op == Unary.BIT_NOT)
                return new Integer(~vv);
            if(op == Unary.POS)
                return new Integer(vv);
            if(op == Unary.NEG)
                return new Integer(-vv);
        }
        if(v instanceof Character)
        {
            char vv = ((Character)v).charValue();
            if(op == Unary.BIT_NOT)
                return new Integer(~vv);
            if(op == Unary.POS)
                return new Integer(vv);
            if(op == Unary.NEG)
                return new Integer(-vv);
        }
        if(v instanceof Short)
        {
            short vv = ((Short)v).shortValue();
            if(op == Unary.BIT_NOT)
                return new Integer(~vv);
            if(op == Unary.POS)
                return new Integer(vv);
            if(op == Unary.NEG)
                return new Integer(-vv);
        }
        if(v instanceof Byte)
        {
            byte vv = ((Byte)v).byteValue();
            if(op == Unary.BIT_NOT)
                return new Integer(~vv);
            if(op == Unary.POS)
                return new Integer(vv);
            if(op == Unary.NEG)
                return new Integer(-vv);
        }
        return null;
    }

    protected polyglot.ast.Unary.Operator op;
    protected Expr expr;
}
