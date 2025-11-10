// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayInit_c.java

package polyglot.ext.jl.ast;

import java.util.Iterator;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class ArrayInit_c extends Expr_c
    implements ArrayInit
{

    public ArrayInit_c(Position pos, List elements)
    {
        super(pos);
        this.elements = TypedList.copyAndCheck(elements, polyglot.ast.Expr.class, true);
    }

    public List elements()
    {
        return elements;
    }

    public ArrayInit elements(List elements)
    {
        ArrayInit_c n = (ArrayInit_c)copy();
        n.elements = TypedList.copyAndCheck(elements, polyglot.ast.Expr.class, true);
        return n;
    }

    protected ArrayInit_c reconstruct(List elements)
    {
        if(!CollectionUtil.equals(elements, this.elements))
        {
            ArrayInit_c n = (ArrayInit_c)copy();
            n.elements = TypedList.copyAndCheck(elements, polyglot.ast.Expr.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        List elements = visitList(this.elements, v);
        return reconstruct(elements);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        Type type = null;
        for(Iterator i = elements.iterator(); i.hasNext();)
        {
            Expr e = (Expr)i.next();
            if(type == null)
                type = e.type();
            else
                type = ts.leastCommonAncestor(type, e.type());
        }

        if(type == null)
            return type(ts.Null());
        else
            return type(ts.arrayOf(type));
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(elements.isEmpty())
            return child.type();
        Type t = av.toType();
        if(!t.isArray())
            throw new InternalCompilerError("Type of array initializer must be an array.", position());
        t = t.toArray().base();
        TypeSystem ts = av.typeSystem();
        for(Iterator i = elements.iterator(); i.hasNext();)
        {
            Expr e = (Expr)i.next();
            if(e == child)
                if(ts.numericConversionValid(t, e.constantValue()))
                    return child.type();
                else
                    return t;
        }

        return child.type();
    }

    public void typeCheckElements(Type lhsType)
        throws SemanticException
    {
label0:
        {
            TypeSystem ts = lhsType.typeSystem();
            if(!lhsType.isArray())
                throw new SemanticException("Cannot initialize " + lhsType + " with " + type + ".", position());
            Type t = lhsType.toArray().base();
            Expr e;
            Type s;
label1:
            do
            {
                for(Iterator i = elements.iterator(); i.hasNext(); ((ArrayInit)e).typeCheckElements(t))
                {
                    e = (Expr)i.next();
                    s = e.type();
                    if(!(e instanceof ArrayInit))
                        continue label1;
                }

                break label0;
            } while(ts.isImplicitCastValid(s, t) || ts.equals(s, t) || ts.numericConversionValid(t, e.constantValue()));
            throw new SemanticException("Cannot assign " + s + " to " + t + ".", e.position());
        }
    }

    public String toString()
    {
        return "{ ... }";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("{ ");
        Iterator i = elements.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Expr e = (Expr)i.next();
            print(e, w, tr);
            if(i.hasNext())
                w.write(", ");
        } while(true);
        w.write(" }");
    }

    public Term entry()
    {
        return listEntry(elements, this);
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFGList(elements, this);
        return succs;
    }

    protected List elements;
}
