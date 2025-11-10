// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Call_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Call_c extends Expr_c
    implements Call
{

    public Call_c(Position pos, Receiver target, String name, List arguments)
    {
        super(pos);
        this.target = target;
        this.name = name;
        this.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
        targetImplicit = target == null;
    }

    public Precedence precedence()
    {
        return Precedence.LITERAL;
    }

    public Receiver target()
    {
        return target;
    }

    public Call target(Receiver target)
    {
        Call_c n = (Call_c)copy();
        n.target = target;
        return n;
    }

    public String name()
    {
        return name;
    }

    public Call name(String name)
    {
        Call_c n = (Call_c)copy();
        n.name = name;
        return n;
    }

    public ProcedureInstance procedureInstance()
    {
        return methodInstance();
    }

    public MethodInstance methodInstance()
    {
        return mi;
    }

    public Call methodInstance(MethodInstance mi)
    {
        Call_c n = (Call_c)copy();
        n.mi = mi;
        return n;
    }

    public boolean isTargetImplicit()
    {
        return targetImplicit;
    }

    public Call targetImplicit(boolean targetImplicit)
    {
        if(targetImplicit == this.targetImplicit)
        {
            return this;
        } else
        {
            Call_c n = (Call_c)copy();
            n.targetImplicit = targetImplicit;
            return n;
        }
    }

    public List arguments()
    {
        return arguments;
    }

    public ProcedureCall arguments(List arguments)
    {
        Call_c n = (Call_c)copy();
        n.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
        return n;
    }

    protected Call_c reconstruct(Receiver target, List arguments)
    {
        if(target != this.target || !CollectionUtil.equals(arguments, this.arguments))
        {
            Call_c n = (Call_c)copy();
            n.target = target;
            n.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Receiver target = (Receiver)visitChild(this.target, v);
        List arguments = visitList(this.arguments, v);
        return reconstruct(target, arguments);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        Call_c n = (Call_c)super.buildTypes(tb);
        TypeSystem ts = tb.typeSystem();
        List l = new ArrayList(arguments.size());
        for(int i = 0; i < arguments.size(); i++)
            l.add(ts.unknownType(position()));

        MethodInstance mi = ts.methodInstance(position(), ts.Object(), Flags.NONE, ts.unknownType(position()), name, l, Collections.EMPTY_LIST);
        return n.methodInstance(mi);
    }

    protected Node typeCheckNullTarget(TypeChecker tc, List argTypes)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        NodeFactory nf = tc.nodeFactory();
        Context c = tc.context();
        MethodInstance mi = c.findMethod(name, argTypes);
        Receiver r;
        if(mi.flags().isStatic())
        {
            r = nf.CanonicalTypeNode(position(), mi.container()).type(mi.container());
        } else
        {
            polyglot.types.ClassType scope = c.findMethodScope(name);
            if(!ts.equals(scope, c.currentClass()))
                r = nf.This(position(), nf.CanonicalTypeNode(position(), scope)).type(scope);
            else
                r = nf.This(position()).type(scope);
        }
        r = (Receiver)r.typeCheck(tc);
        return targetImplicit(true).target(r).del().typeCheck(tc);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        Context c = tc.context();
        List argTypes = new ArrayList(arguments.size());
        Expr e;
        for(Iterator i = arguments.iterator(); i.hasNext(); argTypes.add(e.type()))
            e = (Expr)i.next();

        if(target == null)
            return typeCheckNullTarget(tc, argTypes);
        ReferenceType targetType = findTargetType();
        MethodInstance mi = ts.findMethod(targetType, name, argTypes, c.currentClass());
        boolean staticContext = target instanceof TypeNode;
        if(staticContext && !mi.flags().isStatic())
            throw new SemanticException("Cannot call non-static method " + name + " of " + targetType + " in static " + "context.", position());
        if((target instanceof Special) && ((Special)target).kind() == Special.SUPER && mi.flags().isAbstract())
        {
            throw new SemanticException("Cannot call an abstract method of the super class", position());
        } else
        {
            Call_c call = (Call_c)methodInstance(mi).type(mi.returnType());
            call.checkConsistency(c);
            return call;
        }
    }

    public ReferenceType findTargetType()
        throws SemanticException
    {
        Type t = target.type();
        if(t.isReference())
            return t.toReference();
        if(target instanceof Expr)
            throw new SemanticException("Cannot invoke method \"" + name + "\" on " + "an expression of non-reference type " + t + ".", target.position());
        if(target instanceof TypeNode)
            throw new SemanticException("Cannot invoke static method \"" + name + "\" on non-reference type " + t + ".", target.position());
        else
            throw new SemanticException("Receiver of method invocation must be a reference type.", target.position());
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == target)
            return mi.container();
        Iterator i = arguments.iterator();
        for(Iterator j = mi.formalTypes().iterator(); i.hasNext() && j.hasNext();)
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
        StringBuffer sb = new StringBuffer();
        sb.append(targetImplicit ? "" : target.toString() + ".");
        sb.append(name);
        sb.append("(");
        int count = 0;
        Iterator i = arguments.iterator();
        do
        {
            if(!i.hasNext())
                break;
            if(count++ > 2)
            {
                sb.append("...");
                break;
            }
            Expr n = (Expr)i.next();
            sb.append(n.toString());
            if(i.hasNext())
                sb.append(", ");
        } while(true);
        sb.append(")");
        return sb.toString();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(!targetImplicit)
            if(target instanceof Expr)
            {
                printSubExpr((Expr)target, w, tr);
                w.write(".");
            } else
            if(target != null)
            {
                print(target, w, tr);
                w.write(".");
            }
        w.write(name + "(");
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
                w.allowBreak(0, " ");
            }
        } while(true);
        w.end();
        w.write(")");
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(mi != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(instance " + mi + ")");
            w.end();
        }
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name " + name + ")");
        w.end();
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(arguments " + arguments + ")");
        w.end();
    }

    public Term entry()
    {
        if(target instanceof Expr)
            return ((Expr)target).entry();
        else
            return listEntry(arguments, this);
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(target instanceof Expr)
        {
            Expr t = (Expr)target;
            v.visitCFG(t, listEntry(arguments, this));
        }
        v.visitCFGList(arguments, this);
        return succs;
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        if(mi == null)
            throw new InternalCompilerError(position(), "Null method instance after type check.");
        else
            return super.exceptionCheck(ec);
    }

    public List throwTypes(TypeSystem ts)
    {
        List l = new LinkedList();
        l.addAll(mi.throwTypes());
        l.addAll(ts.uncheckedExceptions());
        if((target instanceof Expr) && !(target instanceof Special))
            l.add(ts.NullPointerException());
        return l;
    }

    protected void checkConsistency(Context c)
        throws SemanticException
    {
        MethodInstance ctxtMI;
        if(targetImplicit)
            ctxtMI = c.findMethod(name, mi.formalTypes());
    }

    protected Receiver target;
    protected String name;
    protected List arguments;
    protected MethodInstance mi;
    protected boolean targetImplicit;
}
