// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assign_c.java

package polyglot.ext.jl.ast;

import java.util.LinkedList;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public abstract class Assign_c extends Expr_c
    implements Assign
{

    public Assign_c(Position pos, Expr left, polyglot.ast.Assign.Operator op, Expr right)
    {
        super(pos);
        this.left = left;
        this.op = op;
        this.right = right;
    }

    public Precedence precedence()
    {
        return Precedence.ASSIGN;
    }

    public Expr left()
    {
        return left;
    }

    public Assign left(Expr left)
    {
        Assign_c n = (Assign_c)copy();
        n.left = left;
        return n;
    }

    public polyglot.ast.Assign.Operator operator()
    {
        return op;
    }

    public Assign operator(polyglot.ast.Assign.Operator op)
    {
        Assign_c n = (Assign_c)copy();
        n.op = op;
        return n;
    }

    public Expr right()
    {
        return right;
    }

    public Assign right(Expr right)
    {
        Assign_c n = (Assign_c)copy();
        n.right = right;
        return n;
    }

    protected Assign_c reconstruct(Expr left, Expr right)
    {
        if(left != this.left || right != this.right)
        {
            Assign_c n = (Assign_c)copy();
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

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        Type t = left.type();
        Type s = right.type();
        TypeSystem ts = tc.typeSystem();
        if(!(left instanceof Variable))
            throw new SemanticException("Target of assignment must be a variable.", position());
        if(op == Assign.ASSIGN)
            if(!ts.isImplicitCastValid(s, t) && !ts.equals(s, t) && !ts.numericConversionValid(t, right.constantValue()))
                throw new SemanticException("Cannot assign " + s + " to " + t + ".", position());
            else
                return type(t);
        if(op == Assign.ADD_ASSIGN)
        {
            if(ts.equals(t, ts.String()) && ts.canCoerceToString(s, tc.context()))
                return type(ts.String());
            if(t.isNumeric() && s.isNumeric())
                return type(ts.promote(t, s));
            else
                throw new SemanticException("The " + op + " operator must have " + "numeric or String operands.", position());
        }
        if(op == Assign.SUB_ASSIGN || op == Assign.MUL_ASSIGN || op == Assign.DIV_ASSIGN || op == Assign.MOD_ASSIGN)
            if(t.isNumeric() && s.isNumeric())
                return type(ts.promote(t, s));
            else
                throw new SemanticException("The " + op + " operator must have " + "numeric operands.", position());
        if(op == Assign.BIT_AND_ASSIGN || op == Assign.BIT_OR_ASSIGN || op == Assign.BIT_XOR_ASSIGN)
        {
            if(t.isBoolean() && s.isBoolean())
                return type(ts.Boolean());
            if(ts.isImplicitCastValid(t, ts.Long()) && ts.isImplicitCastValid(s, ts.Long()))
                return type(ts.promote(t, s));
            else
                throw new SemanticException("The " + op + " operator must have " + "integral or boolean operands.", position());
        }
        if(op == Assign.SHL_ASSIGN || op == Assign.SHR_ASSIGN || op == Assign.USHR_ASSIGN)
        {
            if(ts.isImplicitCastValid(t, ts.Long()) && ts.isImplicitCastValid(s, ts.Long()))
                return type(ts.promote(t));
            else
                throw new SemanticException("The " + op + " operator must have " + "integral operands.", position());
        } else
        {
            throw new InternalCompilerError("Unrecognized assignment operator " + op + ".");
        }
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == right)
        {
            TypeSystem ts = av.typeSystem();
            if(ts.numericConversionValid(left.type(), child.constantValue()))
                return child.type();
            else
                return left.type();
        } else
        {
            return child.type();
        }
    }

    public boolean throwsArithmeticException()
    {
        return op == Assign.DIV_ASSIGN || op == Assign.MOD_ASSIGN;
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
        w.allowBreak(2, " ");
        printSubExpr(right, false, w, tr);
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(operator " + op + ")");
        w.end();
    }

    public abstract Term entry();

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(operator() == Assign.ASSIGN)
            acceptCFGAssign(v);
        else
            acceptCFGOpAssign(v);
        return succs;
    }

    protected abstract void acceptCFGAssign(CFGBuilder cfgbuilder);

    protected abstract void acceptCFGOpAssign(CFGBuilder cfgbuilder);

    public List throwTypes(TypeSystem ts)
    {
        List l = new LinkedList();
        if(throwsArithmeticException())
            l.add(ts.ArithmeticException());
        return l;
    }

    protected Expr left;
    protected polyglot.ast.Assign.Operator op;
    protected Expr right;
}
