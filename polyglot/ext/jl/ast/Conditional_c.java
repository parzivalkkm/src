// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Conditional_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Conditional_c extends Expr_c
    implements Conditional
{

    public Conditional_c(Position pos, Expr cond, Expr consequent, Expr alternative)
    {
        super(pos);
        this.cond = cond;
        this.consequent = consequent;
        this.alternative = alternative;
    }

    public Precedence precedence()
    {
        return Precedence.CONDITIONAL;
    }

    public Expr cond()
    {
        return cond;
    }

    public Conditional cond(Expr cond)
    {
        Conditional_c n = (Conditional_c)copy();
        n.cond = cond;
        return n;
    }

    public Expr consequent()
    {
        return consequent;
    }

    public Conditional consequent(Expr consequent)
    {
        Conditional_c n = (Conditional_c)copy();
        n.consequent = consequent;
        return n;
    }

    public Expr alternative()
    {
        return alternative;
    }

    public Conditional alternative(Expr alternative)
    {
        Conditional_c n = (Conditional_c)copy();
        n.alternative = alternative;
        return n;
    }

    protected Conditional_c reconstruct(Expr cond, Expr consequent, Expr alternative)
    {
        if(cond != this.cond || consequent != this.consequent || alternative != this.alternative)
        {
            Conditional_c n = (Conditional_c)copy();
            n.cond = cond;
            n.consequent = consequent;
            n.alternative = alternative;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr cond = (Expr)visitChild(this.cond, v);
        Expr consequent = (Expr)visitChild(this.consequent, v);
        Expr alternative = (Expr)visitChild(this.alternative, v);
        return reconstruct(cond, consequent, alternative);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.equals(cond.type(), ts.Boolean()))
            throw new SemanticException("Condition of ternary expression must be of type boolean.", cond.position());
        Expr e1 = consequent;
        Expr e2 = alternative;
        Type t1 = e1.type();
        Type t2 = e2.type();
        if(ts.equals(t1, t2))
            return type(t1);
        if(t1.isNumeric() && t2.isNumeric())
        {
            if(t1.isByte() && t2.isShort() || t1.isShort() && t2.isByte())
                return type(ts.Short());
            if(t1.isIntOrLess() && t2.isInt() && ts.numericConversionValid(t1, e2.constantValue()))
                return type(t1);
            if(t2.isIntOrLess() && t1.isInt() && ts.numericConversionValid(t2, e1.constantValue()))
                return type(t2);
            else
                return type(ts.promote(t1, t2));
        }
        if(t1.isNull() && t2.isReference())
            return type(t2);
        if(t2.isNull() && t1.isReference())
            return type(t1);
        if(t1.isReference() && t2.isReference())
        {
            if(ts.isImplicitCastValid(t1, t2))
                return type(t2);
            if(ts.isImplicitCastValid(t2, t1))
                return type(t1);
        }
        throw new SemanticException("Could not find a type for ternary conditional expression.", position());
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == cond)
            return ts.Boolean();
        if(child == consequent || child == alternative)
            return type();
        else
            return child.type();
    }

    public String toString()
    {
        return cond + " ? " + consequent + " : " + alternative;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        printSubExpr(cond, false, w, tr);
        w.write(" ? ");
        printSubExpr(consequent, false, w, tr);
        w.write(" : ");
        printSubExpr(alternative, false, w, tr);
    }

    public Term entry()
    {
        return cond.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(cond, FlowGraph.EDGE_KEY_TRUE, consequent.entry(), FlowGraph.EDGE_KEY_FALSE, alternative.entry());
        v.visitCFG(consequent, this);
        v.visitCFG(alternative, this);
        return succs;
    }

    public boolean isConstant()
    {
        return cond.isConstant() && consequent.isConstant() && alternative.isConstant();
    }

    public Object constantValue()
    {
        Object cond_ = cond.constantValue();
        Object then_ = consequent.constantValue();
        Object else_ = alternative.constantValue();
        if((cond_ instanceof Boolean) && then_ != null && else_ != null)
        {
            boolean c = ((Boolean)cond_).booleanValue();
            if(c)
                return then_;
            else
                return else_;
        } else
        {
            return null;
        }
    }

    protected Expr cond;
    protected Expr consequent;
    protected Expr alternative;
}
