// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   New_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.frontend.Pass;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class New_c extends Expr_c
    implements New
{

    public New_c(Position pos, Expr qualifier, TypeNode tn, List arguments, ClassBody body)
    {
        super(pos);
        this.qualifier = qualifier;
        this.tn = tn;
        this.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
        this.body = body;
    }

    public Expr qualifier()
    {
        return qualifier;
    }

    public New qualifier(Expr qualifier)
    {
        New_c n = (New_c)copy();
        n.qualifier = qualifier;
        return n;
    }

    public TypeNode objectType()
    {
        return tn;
    }

    public New objectType(TypeNode tn)
    {
        New_c n = (New_c)copy();
        n.tn = tn;
        return n;
    }

    public ParsedClassType anonType()
    {
        return anonType;
    }

    public New anonType(ParsedClassType anonType)
    {
        New_c n = (New_c)copy();
        n.anonType = anonType;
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

    public New constructorInstance(ConstructorInstance ci)
    {
        New_c n = (New_c)copy();
        n.ci = ci;
        return n;
    }

    public List arguments()
    {
        return arguments;
    }

    public ProcedureCall arguments(List arguments)
    {
        New_c n = (New_c)copy();
        n.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
        return n;
    }

    public ClassBody body()
    {
        return body;
    }

    public New body(ClassBody body)
    {
        New_c n = (New_c)copy();
        n.body = body;
        return n;
    }

    protected New_c reconstruct(Expr qualifier, TypeNode tn, List arguments, ClassBody body)
    {
        if(qualifier != this.qualifier || tn != this.tn || !CollectionUtil.equals(arguments, this.arguments) || body != this.body)
        {
            New_c n = (New_c)copy();
            n.tn = tn;
            n.qualifier = qualifier;
            n.arguments = TypedList.copyAndCheck(arguments, polyglot.ast.Expr.class, true);
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr qualifier = (Expr)visitChild(this.qualifier, v);
        TypeNode tn = (TypeNode)visitChild(this.tn, v);
        List arguments = visitList(this.arguments, v);
        ClassBody body = (ClassBody)visitChild(this.body, v);
        return reconstruct(qualifier, tn, arguments, body);
    }

    public Context enterScope(Node child, Context c)
    {
        if(child == body && anonType != null && body != null)
            c = c.pushClass(anonType, anonType);
        return super.enterScope(child, c);
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        if(body != null)
            return tb.bypass(body);
        else
            return tb;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        New_c n = this;
        if(n.body() != null)
        {
            TypeBuilder bodyTB = (TypeBuilder)tb.visitChildren();
            bodyTB = bodyTB.pushAnonClass(position());
            n = (New_c)n.body((ClassBody)n.body().visit(bodyTB));
            ParsedClassType type = bodyTB.currentClass();
            n = (New_c)n.anonType(type);
        }
        TypeSystem ts = tb.typeSystem();
        List l = new ArrayList(n.arguments.size());
        for(int i = 0; i < n.arguments.size(); i++)
            l.add(ts.unknownType(position()));

        ConstructorInstance ci = ts.constructorInstance(position(), ts.Object(), Flags.NONE, l, Collections.EMPTY_LIST);
        n = (New_c)n.constructorInstance(ci);
        return n.type(ts.unknownType(position()));
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        if(qualifier != null)
            ar = (AmbiguityRemover)ar.bypass(tn);
        if(body != null)
            ar = (AmbiguityRemover)ar.bypass(body);
        return ar;
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() != AmbiguityRemover.ALL)
            return this;
        if(qualifier == null)
        {
            ClassType ct = tn.type().toClass();
            if(!ct.isMember() || ct.flags().isStatic())
                return this;
            NodeFactory nf = ar.nodeFactory();
            TypeSystem ts = ar.typeSystem();
            Context c = ar.context();
            Type outer = null;
            String name = ct.name();
            ClassType t = c.currentClass();
            if(t == anonType)
                t = t.outer();
            while(t != null) 
                try
                {
                    t = ts.staticTarget(t).toClass();
                    ClassType mt = ts.findMemberClass(t, name, c.currentClass());
                    if(!ts.equals(mt, ct))
                        continue;
                    outer = t;
                    break;
                }
                catch(SemanticException e)
                {
                    t = t.outer();
                }
            if(outer == null)
                throw new SemanticException("Could not find non-static member class \"" + name + "\".", position());
            Expr q;
            if(outer.equals(c.currentClass()))
                q = nf.This(position());
            else
                q = nf.This(position(), nf.CanonicalTypeNode(position(), outer));
            return qualifier(q);
        } else
        {
            return this;
        }
    }

    public NodeVisitor typeCheckEnter(TypeChecker tc)
        throws SemanticException
    {
        if(qualifier != null)
            tc = (TypeChecker)tc.bypass(tn);
        if(body != null)
            tc = (TypeChecker)tc.bypass(body);
        return tc;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        New_c n = this;
        if(qualifier != null)
        {
            Type qt = qualifier.type();
            if(!qt.isClass())
                throw new SemanticException("Cannot instantiate member class of a non-class type.", qualifier.position());
            TypeNode tn = disambiguateTypeNode(tc, qt.toClass());
            ClassType ct = tn.type().toClass();
            if(!ct.isInnerClass())
                throw new SemanticException("Cannot provide a containing instance for non-inner class " + ct.fullName() + ".", qualifier.position());
            n = (New_c)n.objectType(tn);
        } else
        {
            ClassType ct = this.tn.type().toClass();
            if(ct.isMember())
            {
                for(ClassType t = ct; t.isMember(); t = t.outer())
                    if(!t.flags().isStatic())
                        throw new SemanticException("Cannot allocate non-static member class \"" + t + "\".", position());

            }
        }
        return n.typeCheckEpilogue(tc);
    }

    protected Node typeCheckEpilogue(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        List argTypes = new ArrayList(arguments.size());
        Expr e;
        for(Iterator i = arguments.iterator(); i.hasNext(); argTypes.add(e.type()))
            e = (Expr)i.next();

        ClassType ct = tn.type().toClass();
        if(this.body == null)
        {
            if(ct.flags().isInterface())
                throw new SemanticException("Cannot instantiate an interface.", position());
            if(ct.flags().isAbstract())
                throw new SemanticException("Cannot instantiate an abstract class.", position());
        } else
        {
            if(ct.flags().isFinal())
                throw new SemanticException("Cannot create an anonymous subclass of a final class.", position());
            if(ct.flags().isInterface() && !arguments.isEmpty())
                throw new SemanticException("Cannot pass arguments to an anonymous class that implements an interface.", ((Expr)arguments.get(0)).position());
        }
        if(!ct.flags().isInterface())
        {
            Context c = tc.context();
            if(this.body != null)
            {
                anonType.superType(ct);
                c = c.pushClass(anonType, anonType);
            }
            ci = ts.findConstructor(ct, argTypes, c.currentClass());
        } else
        {
            ci = ts.defaultConstructor(position(), ct);
        }
        New_c n = (New_c)constructorInstance(ci).type(ct);
        if(n.body == null)
            return n;
        if(!ct.flags().isInterface())
        {
            anonType.superType(ct);
        } else
        {
            anonType.superType(ts.Object());
            anonType.addInterface(ct);
        }
        anonType.inStaticContext(tc.context().inStaticContext());
        n = (New_c)n.type(anonType);
        ClassBody body = n.typeCheckBody(tc, ct);
        return n.body(body);
    }

    protected TypeNode partialDisambTypeNode(TypeNode tn, TypeChecker tc, ClassType outer)
        throws SemanticException
    {
        if(tn instanceof CanonicalTypeNode)
            return tn;
        String name = null;
        if((tn instanceof AmbTypeNode) && ((AmbTypeNode)tn).qual() == null)
            name = ((AmbTypeNode)tn).name();
        else
            throw new SemanticException("Cannot instantiate an member class.", tn.position());
        TypeSystem ts = tc.typeSystem();
        NodeFactory nf = tc.nodeFactory();
        Context c = tc.context();
        ClassType ct = ts.findMemberClass(outer, name, c.currentClass());
        return nf.CanonicalTypeNode(tn.position(), ct);
    }

    protected TypeNode disambiguateTypeNode(TypeChecker tc, ClassType ct)
        throws SemanticException
    {
        TypeNode tn = partialDisambTypeNode(this.tn, tc, ct);
        if(tn instanceof CanonicalTypeNode)
            return tn;
        Job sj = tc.job().spawn(tc.context(), tn, Pass.CLEAN_SUPER, Pass.DISAM_ALL);
        if(!sj.status())
        {
            if(!sj.reportedErrors())
                throw new SemanticException("Could not disambiguate type.", this.tn.position());
            else
                throw new SemanticException();
        } else
        {
            tn = (TypeNode)sj.ast();
            return (TypeNode)visitChild(tn, tc);
        }
    }

    protected ClassBody typeCheckBody(TypeChecker tc, ClassType superType)
        throws SemanticException
    {
        Context bodyCtxt = tc.context().pushClass(anonType, anonType);
        Job sj = tc.job().spawn(bodyCtxt, body, Pass.CLEAN_SUPER, Pass.DISAM_ALL);
        if(!sj.status())
        {
            if(!sj.reportedErrors())
                throw new SemanticException("Could not disambiguate body of anonymous " + (superType.flags().isInterface() ? "implementor" : "subclass") + " of \"" + superType + "\".");
            else
                throw new SemanticException();
        } else
        {
            ClassBody b = (ClassBody)sj.ast();
            TypeChecker bodyTC = (TypeChecker)tc.context(bodyCtxt);
            b = (ClassBody)visitChild(b, bodyTC.visitChildren());
            bodyTC.typeSystem().checkClassConformance(anonType());
            return b;
        }
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        if(child == qualifier)
        {
            ReferenceType t = ci.container();
            if(t.isClass() && t.toClass().isMember())
            {
                t = t.toClass().container();
                return t;
            } else
            {
                return child.type();
            }
        }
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

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        if(ci == null)
            throw new InternalCompilerError(position(), "Null constructor instance after type check.");
        Type t;
        for(Iterator i = ci.throwTypes().iterator(); i.hasNext(); ec.throwsException(t, position()))
            t = (Type)i.next();

        return super.exceptionCheck(ec);
    }

    public Precedence precedence()
    {
        return Precedence.LITERAL;
    }

    public String toString()
    {
        return (qualifier == null ? "" : qualifier.toString() + ".") + "new " + tn + "(...)" + (body == null ? "" : " " + body);
    }

    protected void printQualifier(CodeWriter w, PrettyPrinter tr)
    {
        if(qualifier != null)
        {
            print(qualifier, w, tr);
            w.write(".");
        }
    }

    protected void printArgs(CodeWriter w, PrettyPrinter tr)
    {
        w.write("(");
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
        w.write(")");
    }

    protected void printBody(CodeWriter w, PrettyPrinter tr)
    {
        if(body != null)
        {
            w.write(" {");
            print(body, w, tr);
            w.write("}");
        }
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        printQualifier(w, tr);
        w.write("new ");
        print(tn, w, tr);
        printArgs(w, tr);
        printBody(w, tr);
    }

    public void translate(CodeWriter w, Translator tr)
    {
        w.write("new ");
        if(qualifier != null)
        {
            ClassType ct = tn.type().toClass();
            if(!ct.isMember())
                throw new InternalCompilerError("Cannot qualify a non-member class.", position());
            tr.setOuterClass(ct.outer());
            print(tn, w, tr);
            tr.setOuterClass(null);
        } else
        {
            print(tn, w, tr);
        }
        printArgs(w, tr);
        printBody(w, tr);
    }

    public Term entry()
    {
        if(qualifier != null)
            return qualifier.entry();
        Term afterArgs = this;
        if(body() != null)
            afterArgs = body();
        return listEntry(arguments, afterArgs);
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        Term afterArgs = this;
        if(body() != null)
            afterArgs = body();
        if(qualifier != null)
            v.visitCFG(qualifier, listEntry(arguments, afterArgs));
        v.visitCFGList(arguments, afterArgs);
        if(body() != null)
            v.visitCFG(body(), this);
        return succs;
    }

    public List throwTypes(TypeSystem ts)
    {
        List l = new LinkedList();
        l.addAll(ci.throwTypes());
        l.addAll(ts.uncheckedExceptions());
        return l;
    }

    protected Expr qualifier;
    protected TypeNode tn;
    protected List arguments;
    protected ClassBody body;
    protected ConstructorInstance ci;
    protected ParsedClassType anonType;
}
