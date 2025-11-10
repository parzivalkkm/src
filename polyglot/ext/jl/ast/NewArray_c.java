// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewArray_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class NewArray_c extends Expr_c
    implements NewArray
{

    public NewArray_c(Position pos, TypeNode baseType, List dims, int addDims, ArrayInit init)
    {
        super(pos);
        this.baseType = baseType;
        this.dims = TypedList.copyAndCheck(dims, polyglot.ast.Expr.class, true);
        this.addDims = addDims;
        this.init = init;
    }

    public TypeNode baseType()
    {
        return baseType;
    }

    public NewArray baseType(TypeNode baseType)
    {
        NewArray_c n = (NewArray_c)copy();
        n.baseType = baseType;
        return n;
    }

    public List dims()
    {
        return Collections.unmodifiableList(dims);
    }

    public NewArray dims(List dims)
    {
        NewArray_c n = (NewArray_c)copy();
        n.dims = TypedList.copyAndCheck(dims, polyglot.ast.Expr.class, true);
        return n;
    }

    public int numDims()
    {
        return dims.size() + addDims;
    }

    public int additionalDims()
    {
        return addDims;
    }

    public NewArray additionalDims(int addDims)
    {
        NewArray_c n = (NewArray_c)copy();
        n.addDims = addDims;
        return n;
    }

    public ArrayInit init()
    {
        return init;
    }

    public NewArray init(ArrayInit init)
    {
        NewArray_c n = (NewArray_c)copy();
        n.init = init;
        return n;
    }

    protected NewArray_c reconstruct(TypeNode baseType, List dims, ArrayInit init)
    {
        if(baseType != this.baseType || !CollectionUtil.equals(dims, this.dims) || init != this.init)
        {
            NewArray_c n = (NewArray_c)copy();
            n.baseType = baseType;
            n.dims = TypedList.copyAndCheck(dims, polyglot.ast.Expr.class, true);
            n.init = init;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode baseType = (TypeNode)visitChild(this.baseType, v);
        List dims = visitList(this.dims, v);
        ArrayInit init = (ArrayInit)visitChild(this.init, v);
        return reconstruct(baseType, dims, init);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        for(Iterator i = dims.iterator(); i.hasNext();)
        {
            Expr expr = (Expr)i.next();
            if(!ts.isImplicitCastValid(expr.type(), ts.Int()))
                throw new SemanticException("Array dimension must be an integer.", expr.position());
        }

        polyglot.types.ArrayType type = ts.arrayOf(baseType.type(), dims.size() + addDims);
        if(init != null)
            init.typeCheckElements(type);
        return type(type);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == init)
            return type;
        else
            return child.type();
    }

    public String toString()
    {
        return "new " + baseType + "[...]";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("new ");
        print(baseType, w, tr);
        for(Iterator i = dims.iterator(); i.hasNext(); w.write("]"))
        {
            Expr e = (Expr)i.next();
            w.write("[");
            printBlock(e, w, tr);
        }

        for(int i = 0; i < addDims; i++)
            w.write("[]");

        if(init != null)
        {
            w.write(" ");
            print(init, w, tr);
        }
    }

    public Term entry()
    {
        return listEntry(dims, ((Term) (init == null ? ((Term) (this)) : init.entry())));
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFGList(dims, ((Term) (init == null ? ((Term) (this)) : init.entry())));
        if(init != null)
            v.visitCFG(init, this);
        return succs;
    }

    protected TypeNode baseType;
    protected List dims;
    protected int addDims;
    protected ArrayInit init;
}
