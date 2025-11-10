// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binary_c.java

package polyglot.ext.jl.ast;

import java.util.Collections;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Binary_c extends Expr_c
    implements Binary
{

    public Binary_c(Position pos, Expr left, polyglot.ast.Binary.Operator op, Expr right)
    {
        super(pos);
        this.left = left;
        this.op = op;
        this.right = right;
        precedence = op.precedence();
    }

    public Expr left()
    {
        return left;
    }

    public Binary left(Expr left)
    {
        Binary_c n = (Binary_c)copy();
        n.left = left;
        return n;
    }

    public polyglot.ast.Binary.Operator operator()
    {
        return op;
    }

    public Binary operator(polyglot.ast.Binary.Operator op)
    {
        Binary_c n = (Binary_c)copy();
        n.op = op;
        return n;
    }

    public Expr right()
    {
        return right;
    }

    public Binary right(Expr right)
    {
        Binary_c n = (Binary_c)copy();
        n.right = right;
        return n;
    }

    public Precedence precedence()
    {
        return precedence;
    }

    public Binary precedence(Precedence precedence)
    {
        Binary_c n = (Binary_c)copy();
        n.precedence = precedence;
        return n;
    }

    protected Binary_c reconstruct(Expr left, Expr right)
    {
        if(left != this.left || right != this.right)
        {
            Binary_c n = (Binary_c)copy();
            n.left = left;
            n.right = right;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr left = (Expr)visitChild(this.left, v);
        Expr right = (Expr)visitChild(this.right, v);
        return reconstruct(left, right);
    }

    public boolean isConstant()
    {
        return left.isConstant() && right.isConstant();
    }

    public Object constantValue()
    {
        Object lv;
        Object rv;
        lv = left.constantValue();
        rv = right.constantValue();
        if(!isConstant())
            return null;
        if(op == Binary.ADD && ((lv instanceof String) || (rv instanceof String)))
        {
            if(lv == null)
                lv = "null";
            if(rv == null)
                rv = "null";
            return lv.toString() + rv.toString();
        }
        if(op == Binary.EQ && (lv instanceof String) && (rv instanceof String))
            return Boolean.valueOf(((String)lv).intern() == ((String)rv).intern());
        if(op == Binary.NE && (lv instanceof String) && (rv instanceof String))
            return Boolean.valueOf(((String)lv).intern() != ((String)rv).intern());
        if(lv instanceof Character)
            lv = new Integer(((Character)lv).charValue());
        if(rv instanceof Character)
            rv = new Integer(((Character)rv).charValue());
        double l;
        double r;
        if(!(lv instanceof Number) || !(rv instanceof Number))
            break MISSING_BLOCK_LABEL_1730;
        if(!(lv instanceof Double) && !(rv instanceof Double))
            break MISSING_BLOCK_LABEL_549;
        l = ((Number)lv).doubleValue();
        r = ((Number)rv).doubleValue();
        if(op == Binary.ADD)
            return new Double(l + r);
        if(op == Binary.SUB)
            return new Double(l - r);
        if(op == Binary.MUL)
            return new Double(l * r);
        if(op == Binary.DIV)
            return new Double(l / r);
        if(op == Binary.MOD)
            return new Double(l % r);
        if(op == Binary.EQ)
            return Boolean.valueOf(l == r);
        if(op == Binary.NE)
            return Boolean.valueOf(l != r);
        if(op == Binary.LT)
            return Boolean.valueOf(l < r);
        if(op == Binary.LE)
            return Boolean.valueOf(l <= r);
        if(op == Binary.GE)
            return Boolean.valueOf(l >= r);
        if(op == Binary.GT)
            return Boolean.valueOf(l > r);
        return null;
        float r;
        if(!(lv instanceof Float) && !(rv instanceof Float))
            break MISSING_BLOCK_LABEL_848;
        l = ((Number)lv).floatValue();
        r = ((Number)rv).floatValue();
        if(op == Binary.ADD)
            return new Float(l + r);
        if(op == Binary.SUB)
            return new Float(l - r);
        if(op == Binary.MUL)
            return new Float(l * r);
        if(op == Binary.DIV)
            return new Float(l / r);
        if(op == Binary.MOD)
            return new Float(l % r);
        if(op == Binary.EQ)
            return Boolean.valueOf(l == r);
        if(op == Binary.NE)
            return Boolean.valueOf(l != r);
        if(op == Binary.LT)
            return Boolean.valueOf(l < r);
        if(op == Binary.LE)
            return Boolean.valueOf(l <= r);
        if(op == Binary.GE)
            return Boolean.valueOf(l >= r);
        if(op == Binary.GT)
            return Boolean.valueOf(l > r);
        return null;
        if(!(lv instanceof Long) || !(rv instanceof Number))
            break MISSING_BLOCK_LABEL_948;
        l = ((Long)lv).longValue();
        r = ((Number)rv).longValue();
        if(op == Binary.SHL)
            return new Long(l << (int)r);
        if(op == Binary.SHR)
            return new Long(l >> (int)r);
        if(op == Binary.USHR)
            return new Long(l >>> (int)r);
        if(!(lv instanceof Long) && !(rv instanceof Long))
            break MISSING_BLOCK_LABEL_1313;
        l = ((Number)lv).longValue();
        r = ((Number)rv).longValue();
        if(op == Binary.ADD)
            return new Long(l + r);
        if(op == Binary.SUB)
            return new Long(l - r);
        if(op == Binary.MUL)
            return new Long(l * r);
        if(op == Binary.DIV)
            return new Long(l / r);
        if(op == Binary.MOD)
            return new Long(l % r);
        if(op == Binary.EQ)
            return Boolean.valueOf(l == r);
        if(op == Binary.NE)
            return Boolean.valueOf(l != r);
        if(op == Binary.LT)
            return Boolean.valueOf(l < r);
        if(op == Binary.LE)
            return Boolean.valueOf(l <= r);
        if(op == Binary.GE)
            return Boolean.valueOf(l >= r);
        if(op == Binary.GT)
            return Boolean.valueOf(l > r);
        if(op == Binary.BIT_AND)
            return new Long(l & r);
        if(op == Binary.BIT_OR)
            return new Long(l | r);
        if(op == Binary.BIT_XOR)
            return new Long(l ^ r);
        return null;
        l = ((Number)lv).intValue();
        r = ((Number)rv).intValue();
        if(op == Binary.ADD)
            return new Integer(l + r);
        if(op == Binary.SUB)
            return new Integer(l - r);
        if(op == Binary.MUL)
            return new Integer(l * r);
        if(op == Binary.DIV)
            return new Integer(l / r);
        if(op == Binary.MOD)
            return new Integer(l % r);
        if(op == Binary.EQ)
            return Boolean.valueOf(l == r);
        if(op == Binary.NE)
            return Boolean.valueOf(l != r);
        if(op == Binary.LT)
            return Boolean.valueOf(l < r);
        if(op == Binary.LE)
            return Boolean.valueOf(l <= r);
        if(op == Binary.GE)
            return Boolean.valueOf(l >= r);
        if(op == Binary.GT)
            return Boolean.valueOf(l > r);
        if(op == Binary.BIT_AND)
            return new Integer(l & r);
        if(op == Binary.BIT_OR)
            return new Integer(l | r);
        if(op == Binary.BIT_XOR)
            return new Integer(l ^ r);
        if(op == Binary.SHL)
            return new Integer(l << r);
        if(op == Binary.SHR)
            return new Integer(l >> r);
        if(op == Binary.USHR)
            return new Integer(l >>> r);
        return null;
        ArithmeticException e;
        e;
        return null;
        if((lv instanceof Boolean) && (rv instanceof Boolean))
        {
            boolean l = ((Boolean)lv).booleanValue();
            r = ((Boolean)rv).booleanValue();
            if(op == Binary.EQ)
                return Boolean.valueOf(l == r);
            if(op == Binary.NE)
                return Boolean.valueOf(l != r);
            if(op == Binary.BIT_AND)
                return Boolean.valueOf(l & r);
            if(op == Binary.BIT_OR)
                return Boolean.valueOf(l | r);
            if(op == Binary.BIT_XOR)
                return Boolean.valueOf(l ^ r);
            if(op == Binary.COND_AND)
                return Boolean.valueOf(l && r);
            if(op == Binary.COND_OR)
                return Boolean.valueOf(l || r);
        }
        return null;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        Type l = left.type();
        Type r = right.type();
        TypeSystem ts = tc.typeSystem();
        if(op == Binary.GT || op == Binary.LT || op == Binary.GE || op == Binary.LE)
        {
            if(!l.isNumeric())
                throw new SemanticException("The " + op + " operator must have numeric operands.", left.position());
            if(!r.isNumeric())
                throw new SemanticException("The " + op + " operator must have numeric operands.", right.position());
            else
                return type(ts.Boolean());
        }
        if(op == Binary.EQ || op == Binary.NE)
            if(!ts.isCastValid(l, r) && !ts.isCastValid(r, l))
                throw new SemanticException("The " + op + " operator must have operands of similar type.", position());
            else
                return type(ts.Boolean());
        if(op == Binary.COND_OR || op == Binary.COND_AND)
        {
            if(!l.isBoolean())
                throw new SemanticException("The " + op + " operator must have boolean operands.", left.position());
            if(!r.isBoolean())
                throw new SemanticException("The " + op + " operator must have boolean operands.", right.position());
            else
                return type(ts.Boolean());
        }
        if(op == Binary.ADD && (ts.equals(l, ts.String()) || ts.equals(r, ts.String())))
        {
            if(!ts.canCoerceToString(r, tc.context()))
                throw new SemanticException("Cannot coerce an expression of type " + r + " to a String.", right.position());
            if(!ts.canCoerceToString(l, tc.context()))
                throw new SemanticException("Cannot coerce an expression of type " + l + " to a String.", left.position());
            else
                return precedence(Precedence.STRING_ADD).type(ts.String());
        }
        if((op == Binary.BIT_AND || op == Binary.BIT_OR || op == Binary.BIT_XOR) && l.isBoolean() && r.isBoolean())
            return type(ts.Boolean());
        if(op == Binary.ADD)
        {
            if(!l.isNumeric())
                throw new SemanticException("The " + op + " operator must have numeric or String operands.", left.position());
            if(!r.isNumeric())
                throw new SemanticException("The " + op + " operator must have numeric or String operands.", right.position());
        }
        if(op == Binary.BIT_AND || op == Binary.BIT_OR || op == Binary.BIT_XOR)
        {
            if(!ts.isImplicitCastValid(l, ts.Long()))
                throw new SemanticException("The " + op + " operator must have numeric or boolean operands.", left.position());
            if(!ts.isImplicitCastValid(r, ts.Long()))
                throw new SemanticException("The " + op + " operator must have numeric or boolean operands.", right.position());
        }
        if(op == Binary.SUB || op == Binary.MUL || op == Binary.DIV || op == Binary.MOD)
        {
            if(!l.isNumeric())
                throw new SemanticException("The " + op + " operator must have numeric operands.", left.position());
            if(!r.isNumeric())
                throw new SemanticException("The " + op + " operator must have numeric operands.", right.position());
        }
        if(op == Binary.SHL || op == Binary.SHR || op == Binary.USHR)
        {
            if(!ts.isImplicitCastValid(l, ts.Long()))
                throw new SemanticException("The " + op + " operator must have numeric operands.", left.position());
            if(!ts.isImplicitCastValid(r, ts.Long()))
                throw new SemanticException("The " + op + " operator must have numeric operands.", right.position());
        }
        if(op == Binary.SHL || op == Binary.SHR || op == Binary.USHR)
            return type(ts.promote(l));
        else
            return type(ts.promote(l, r));
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        Expr other;
        TypeSystem ts;
        if(child == left)
            other = right;
        else
        if(child == right)
            other = left;
        else
            return child.type();
        ts = av.typeSystem();
        if(op != Binary.EQ && op != Binary.NE)
            break MISSING_BLOCK_LABEL_259;
        if((child.type().isReference() || child.type().isNull()) && (other.type().isReference() || other.type().isNull()))
            return ts.leastCommonAncestor(child.type(), other.type());
        if(child.type().isBoolean() && other.type().isBoolean())
            return ts.Boolean();
        if(child.type().isNumeric() && other.type().isNumeric())
            return ts.promote(child.type(), other.type());
        if(child.type().isImplicitCastValid(other.type()))
            return other.type();
        return child.type();
        if(op == Binary.ADD && ts.equals(type, ts.String()))
            return ts.String();
        if(op != Binary.GT && op != Binary.LT && op != Binary.GE && op != Binary.LE)
            break MISSING_BLOCK_LABEL_393;
        if(child.type().isNumeric() && other.type().isNumeric())
            return ts.promote(child.type(), other.type());
        return child.type();
        if(op == Binary.COND_OR || op == Binary.COND_AND)
            return ts.Boolean();
        if(op != Binary.BIT_AND && op != Binary.BIT_OR && op != Binary.BIT_XOR)
            break MISSING_BLOCK_LABEL_528;
        if(other.type().isBoolean())
            return ts.Boolean();
        if(child.type().isNumeric() && other.type().isNumeric())
            return ts.promote(child.type(), other.type());
        return child.type();
        Type t;
        if(op != Binary.ADD && op != Binary.SUB && op != Binary.MUL && op != Binary.DIV && op != Binary.MOD)
            break MISSING_BLOCK_LABEL_658;
        if(!child.type().isNumeric() || !other.type().isNumeric())
            break MISSING_BLOCK_LABEL_651;
        t = ts.promote(child.type(), other.type());
        if(ts.isImplicitCastValid(t, av.toType()))
            return t;
        return av.toType();
        return child.type();
        if(op != Binary.SHL && op != Binary.SHR && op != Binary.USHR)
            break MISSING_BLOCK_LABEL_784;
        if(!child.type().isNumeric() || !other.type().isNumeric())
            break MISSING_BLOCK_LABEL_777;
        if(child != left)
            break MISSING_BLOCK_LABEL_763;
        t = ts.promote(child.type());
        if(ts.isImplicitCastValid(t, av.toType()))
            return t;
        return av.toType();
        return ts.promote(child.type());
        return child.type();
        return child.type();
        SemanticException e;
        e;
        return child.type();
    }

    public boolean throwsArithmeticException()
    {
        return op == Binary.DIV || op == Binary.MOD;
    }

    public String toString()
    {
        return left + " " + op + " " + right;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        printSubExpr(left, true, w, tr);
        w.write(" ");
        w.write(op.toString());
        w.allowBreak(type() != null && !type().isPrimitive() ? 0 : 2, " ");
        printSubExpr(right, false, w, tr);
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(type != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(type " + type + ")");
            w.end();
        }
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(operator " + op + ")");
        w.end();
    }

    public Term entry()
    {
        return left.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(op == Binary.COND_AND || op == Binary.COND_OR)
        {
            if(left instanceof BooleanLit)
            {
                BooleanLit b = (BooleanLit)left;
                if(b.value() && op == Binary.COND_OR || !b.value() && op == Binary.COND_AND)
                {
                    v.visitCFG(left, this);
                } else
                {
                    v.visitCFG(left, right.entry());
                    v.visitCFG(right, this);
                }
            } else
            {
                if(op == Binary.COND_AND)
                    v.visitCFG(left, FlowGraph.EDGE_KEY_TRUE, right.entry(), FlowGraph.EDGE_KEY_FALSE, this);
                else
                    v.visitCFG(left, FlowGraph.EDGE_KEY_FALSE, right.entry(), FlowGraph.EDGE_KEY_TRUE, this);
                v.visitCFG(right, FlowGraph.EDGE_KEY_TRUE, this, FlowGraph.EDGE_KEY_FALSE, this);
            }
        } else
        if(left.type().isBoolean() && right.type().isBoolean())
        {
            v.visitCFG(left, FlowGraph.EDGE_KEY_TRUE, right.entry(), FlowGraph.EDGE_KEY_FALSE, right.entry());
            v.visitCFG(right, FlowGraph.EDGE_KEY_TRUE, this, FlowGraph.EDGE_KEY_FALSE, this);
        } else
        {
            v.visitCFG(left, right.entry());
            v.visitCFG(right, this);
        }
        return succs;
    }

    public List throwTypes(TypeSystem ts)
    {
        if(throwsArithmeticException())
            return Collections.singletonList(ts.ArithmeticException());
        else
            return Collections.EMPTY_LIST;
    }

    protected Expr left;
    protected polyglot.ast.Binary.Operator op;
    protected Expr right;
    protected Precedence precedence;
}
