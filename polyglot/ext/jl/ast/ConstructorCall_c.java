// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorCall_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class ConstructorCall_c extends Stmt_c
    implements ConstructorCall
{

    public ConstructorCall_c(Position pos, polyglot.ast.ConstructorCall.Kind kind, Expr qualifier, List arguments)
    {
        super(pos);
        this.kind = kind;
        this.qualifier = qualifier;
        this.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
    }

    public Expr qualifier()
    {
        return qualifier;
    }

    public ConstructorCall qualifier(Expr qualifier)
    {
        ConstructorCall_c n = (ConstructorCall_c)copy();
        n.qualifier = qualifier;
        return n;
    }

    public polyglot.ast.ConstructorCall.Kind kind()
    {
        return kind;
    }

    public ConstructorCall kind(polyglot.ast.ConstructorCall.Kind kind)
    {
        ConstructorCall_c n = (ConstructorCall_c)copy();
        n.kind = kind;
        return n;
    }

    public List arguments()
    {
        return Collections.unmodifiableList(arguments);
    }

    public ProcedureCall arguments(List arguments)
    {
        ConstructorCall_c n = (ConstructorCall_c)copy();
        n.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
        return n;
    }

    public ProcedureInstance procedureInstance()
    {
        return constructorInstance();
    }

    public ConstructorInstance constructorInstance()
    {
        return ci;
    }

    public ConstructorCall constructorInstance(ConstructorInstance ci)
    {
        ConstructorCall_c n = (ConstructorCall_c)copy();
        n.ci = ci;
        return n;
    }

    public Context enterScope(Context c)
    {
        return c.pushStatic();
    }

    protected ConstructorCall_c reconstruct(Expr qualifier, List arguments)
    {
        if(qualifier != this.qualifier || !CollectionUtil.equals(arguments, this.arguments))
        {
            ConstructorCall_c n = (ConstructorCall_c)copy();
            n.qualifier = qualifier;
            n.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr qualifier = (Expr)visitChild(this.qualifier, v);
        List arguments = visitList(this.arguments, v);
        return reconstruct(qualifier, arguments);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        TypeSystem ts = tb.typeSystem();
        if(kind == ConstructorCall.SUPER && tb.currentClass() == ts.Object())
            return tb.nodeFactory().Empty(position());
        ConstructorCall_c n = (ConstructorCall_c)super.buildTypes(tb);
        List l = new ArrayList(arguments.size());
        for(int i = 0; i < arguments.size(); i++)
            l.add(ts.unknownType(position()));

        ConstructorInstance ci = ts.constructorInstance(position(), ts.Object(), Flags.NONE, l, Collections.EMPTY_LIST);
        return n.constructorInstance(ci);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        Context c = tc.context();
        ClassType ct = c.currentClass();
        Type superType = ct.superType();
        if(qualifier != null)
        {
            if(kind != ConstructorCall.SUPER)
                throw new SemanticException("Can only qualify a \"super\"constructor invocation.", position());
            if(!superType.isClass() || !superType.toClass().isInnerClass() || superType.toClass().inStaticContext())
                throw new SemanticException("The class \"" + superType + "\"" + " is not an inner class, or was declared in a static " + "context; a qualified constructor invocation cannot " + "be used.", position());
            Type qt = qualifier.type();
            if(!qt.isClass() || !qt.isSubtype(superType.toClass().outer()))
                throw new SemanticException("The type of the qualifier \"" + qt + "\" does not match the immediately enclosing " + "class  of the super class \"" + superType.toClass().outer() + "\".", qualifier.position());
        }
        if(kind == ConstructorCall.SUPER)
        {
            if(!superType.isClass())
                throw new SemanticException("Super type of " + ct + " is not a class.", position());
            if(qualifier == null && superType.isClass() && superType.toClass().isInnerClass())
            {
                ClassType superContainer = superType.toClass().outer();
                ClassType e;
                for(e = ct; e != null && (!e.isSubtype(superContainer) || !ct.hasEnclosingInstance(e)); e = e.outer());
                if(e == null)
                    throw new SemanticException(ct + " must have an enclosing instance" + " that is a subtype of " + superContainer, position());
                if(e == ct)
                    throw new SemanticException(ct + " is a subtype of " + superContainer + "; an enclosing instance that is a subtype of " + superContainer + " must be specified in the super constructor call.", position());
            }
            ct = ct.superType().toClass();
        }
        List argTypes = new LinkedList();
        Expr e;
        for(Iterator iter = arguments.iterator(); iter.hasNext(); argTypes.add(e.type()))
            e = (Expr)iter.next();

        ConstructorInstance ci = ts.findConstructor(ct, argTypes, c.currentClass());
        return constructorInstance(ci);
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == qualifier)
            return ts.Object();
        Iterator i = arguments.iterator();
        for(Iterator j = ci.formalTypes().iterator(); i.hasNext() && j.hasNext();)
        {
            Expr e = (Expr)i.next();
            Type t = (Type)j.next();
            if(e == child)
                return t;
        }

        return child.type();
    }

    public String toString()
    {
        return (qualifier == null ? "" : qualifier + ".") + kind + "(...)";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(qualifier != null)
        {
            print(qualifier, w, tr);
            w.write(".");
        }
        w.write(kind + "(");
        w.begin(0);
        Iterator i = arguments.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Expr e = (Expr)i.next();
            print(e, w, tr);
            if(i.hasNext())
            {
                w.write(",");
                w.allowBreak(0);
            }
        } while(true);
        w.end();
        w.write(");");
    }

    public Term entry()
    {
        if(qualifier != null)
            return qualifier.entry();
        else
            return listEntry(arguments, this);
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(qualifier != null)
            v.visitCFG(qualifier, listEntry(arguments, this));
        v.visitCFGList(arguments, this);
        return succs;
    }

    public List throwTypes(TypeSystem ts)
    {
        List l = new LinkedList();
        l.addAll(ci.throwTypes());
        l.addAll(ts.uncheckedExceptions());
        return l;
    }

    protected polyglot.ast.ConstructorCall.Kind kind;
    protected Expr qualifier;
    protected List arguments;
    protected ConstructorInstance ci;
}
