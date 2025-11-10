// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cast_c.java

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

public class Cast_c extends Expr_c
    implements Cast
{

    public Cast_c(Position pos, TypeNode castType, Expr expr)
    {
        super(pos);
        this.castType = castType;
        this.expr = expr;
    }

    public Precedence precedence()
    {
        return Precedence.CAST;
    }

    public TypeNode castType()
    {
        return castType;
    }

    public Cast castType(TypeNode castType)
    {
        Cast_c n = (Cast_c)copy();
        n.castType = castType;
        return n;
    }

    public Expr expr()
    {
        return expr;
    }

    public Cast expr(Expr expr)
    {
        Cast_c n = (Cast_c)copy();
        n.expr = expr;
        return n;
    }

    protected Cast_c reconstruct(TypeNode castType, Expr expr)
    {
        if(castType != this.castType || expr != this.expr)
        {
            Cast_c n = (Cast_c)copy();
            n.castType = castType;
            n.expr = expr;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode castType = (TypeNode)visitChild(this.castType, v);
        Expr expr = (Expr)visitChild(this.expr, v);
        return reconstruct(castType, expr);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.isCastValid(expr.type(), castType.type()))
            throw new SemanticException("Cannot cast the expression of type \"" + expr.type() + "\" to type \"" + castType.type() + "\".", position());
        else
            return type(castType.type());
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
        {
            if(castType.type().isReference())
                return ts.Object();
            if(castType.type().isNumeric())
                return ts.Double();
            if(castType.type().isBoolean())
                return ts.Boolean();
        }
        return child.type();
    }

    public String toString()
    {
        return "(" + castType + ") " + expr;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.begin(0);
        w.write("(");
        print(castType, w, tr);
        w.write(")");
        w.allowBreak(2, " ");
        printSubExpr(expr, w, tr);
        w.end();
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

    public List throwTypes(TypeSystem ts)
    {
        if(expr.type().isReference())
            return Collections.singletonList(ts.ClassCastException());
        else
            return Collections.EMPTY_LIST;
    }

    public boolean isConstant()
    {
        return expr.isConstant() && castType.type().isPrimitive();
    }

    public Object constantValue()
    {
        Object v = expr.constantValue();
        if(v == null)
            return null;
        if((v instanceof Boolean) && castType.type().isBoolean())
            return v;
        if(v instanceof String)
        {
            TypeSystem ts = castType.type().typeSystem();
            if(castType.type().equals(ts.String()))
                return v;
        }
        if(v instanceof Double)
        {
            double vv = ((Double)v).doubleValue();
            if(castType.type().isDouble())
                return new Double(vv);
            if(castType.type().isFloat())
                return new Float((float)vv);
            if(castType.type().isLong())
                return new Long((long)vv);
            if(castType.type().isInt())
                return new Integer((int)vv);
            if(castType.type().isChar())
                return new Character((char)(int)vv);
            if(castType.type().isShort())
                return new Short((short)(int)vv);
            if(castType.type().isByte())
                return new Byte((byte)(int)vv);
        }
        if(v instanceof Float)
        {
            float vv = ((Float)v).floatValue();
            if(castType.type().isDouble())
                return new Double(vv);
            if(castType.type().isFloat())
                return new Float(vv);
            if(castType.type().isLong())
                return new Long((long)vv);
            if(castType.type().isInt())
                return new Integer((int)vv);
            if(castType.type().isChar())
                return new Character((char)(int)vv);
            if(castType.type().isShort())
                return new Short((short)(int)vv);
            if(castType.type().isByte())
                return new Byte((byte)(int)vv);
        }
        if(v instanceof Number)
        {
            long vv = ((Number)v).longValue();
            if(castType.type().isDouble())
                return new Double(vv);
            if(castType.type().isFloat())
                return new Float(vv);
            if(castType.type().isLong())
                return new Long(vv);
            if(castType.type().isInt())
                return new Integer((int)vv);
            if(castType.type().isChar())
                return new Character((char)(int)vv);
            if(castType.type().isShort())
                return new Short((short)(int)vv);
            if(castType.type().isByte())
                return new Byte((byte)(int)vv);
        }
        if(v instanceof Character)
        {
            char vv = ((Character)v).charValue();
            if(castType.type().isDouble())
                return new Double(vv);
            if(castType.type().isFloat())
                return new Float(vv);
            if(castType.type().isLong())
                return new Long(vv);
            if(castType.type().isInt())
                return new Integer(vv);
            if(castType.type().isChar())
                return new Character(vv);
            if(castType.type().isShort())
                return new Short((short)vv);
            if(castType.type().isByte())
                return new Byte((byte)vv);
        }
        return null;
    }

    protected TypeNode castType;
    protected Expr expr;
}
