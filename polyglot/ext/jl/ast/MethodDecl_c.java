// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodDecl_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public class MethodDecl_c extends Term_c
    implements MethodDecl
{

    public MethodDecl_c(Position pos, Flags flags, TypeNode returnType, String name, List formals, List throwTypes, Block body)
    {
        super(pos);
        this.flags = flags;
        this.returnType = returnType;
        this.name = name;
        this.formals = TypedList.copyAndCheck(formals, polyglot.ast.Formal.class, true);
        this.throwTypes = TypedList.copyAndCheck(throwTypes, polyglot.ast.TypeNode.class, true);
        this.body = body;
    }

    public Flags flags()
    {
        return flags;
    }

    public MethodDecl flags(Flags flags)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.flags = flags;
        return n;
    }

    public TypeNode returnType()
    {
        return returnType;
    }

    public MethodDecl returnType(TypeNode returnType)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.returnType = returnType;
        return n;
    }

    public String name()
    {
        return name;
    }

    public MethodDecl name(String name)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.name = name;
        return n;
    }

    public List formals()
    {
        return Collections.unmodifiableList(formals);
    }

    public MethodDecl formals(List formals)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.formals = TypedList.copyAndCheck(formals, polyglot.ast.Formal.class, true);
        return n;
    }

    public List throwTypes()
    {
        return Collections.unmodifiableList(throwTypes);
    }

    public MethodDecl throwTypes(List throwTypes)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.throwTypes = TypedList.copyAndCheck(throwTypes, polyglot.ast.TypeNode.class, true);
        return n;
    }

    public Block body()
    {
        return body;
    }

    public CodeDecl body(Block body)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.body = body;
        return n;
    }

    public MethodInstance methodInstance()
    {
        return mi;
    }

    public MethodDecl methodInstance(MethodInstance mi)
    {
        MethodDecl_c n = (MethodDecl_c)copy();
        n.mi = mi;
        return n;
    }

    public CodeInstance codeInstance()
    {
        return procedureInstance();
    }

    public ProcedureInstance procedureInstance()
    {
        return mi;
    }

    protected MethodDecl_c reconstruct(TypeNode returnType, List formals, List throwTypes, Block body)
    {
        if(returnType != this.returnType || !CollectionUtil.equals(formals, this.formals) || !CollectionUtil.equals(throwTypes, this.throwTypes) || body != this.body)
        {
            MethodDecl_c n = (MethodDecl_c)copy();
            n.returnType = returnType;
            n.formals = TypedList.copyAndCheck(formals, polyglot.ast.Formal.class, true);
            n.throwTypes = TypedList.copyAndCheck(throwTypes, polyglot.ast.TypeNode.class, true);
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        List formals = visitList(this.formals, v);
        TypeNode returnType = (TypeNode)visitChild(this.returnType, v);
        List throwTypes = visitList(this.throwTypes, v);
        Block body = (Block)visitChild(this.body, v);
        return reconstruct(returnType, formals, throwTypes, body);
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        return tb.pushCode();
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        TypeSystem ts = tb.typeSystem();
        List l = new ArrayList(formals.size());
        for(int i = 0; i < formals.size(); i++)
            l.add(ts.unknownType(position()));

        List m = new ArrayList(throwTypes().size());
        for(int i = 0; i < throwTypes().size(); i++)
            m.add(ts.unknownType(position()));

        MethodInstance mi = ts.methodInstance(position(), ts.Object(), Flags.NONE, ts.unknownType(position()), name, l, m);
        return methodInstance(mi);
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SUPER)
            return ar.bypassChildren(this);
        if(ar.kind() == AmbiguityRemover.SIGNATURES && body != null)
            return ar.bypass(body);
        else
            return ar;
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SIGNATURES)
        {
            Context c = ar.context();
            TypeSystem ts = ar.typeSystem();
            ParsedClassType ct = c.currentClassScope();
            MethodInstance mi = makeMethodInstance(ct, ts);
            return flags(mi.flags()).methodInstance(mi);
        } else
        {
            return this;
        }
    }

    public NodeVisitor addMembersEnter(AddMemberVisitor am)
    {
        ParsedClassType ct = am.context().currentClassScope();
        ct.addMethod(mi);
        return am.bypassChildren(this);
    }

    public Context enterScope(Context c)
    {
        if(Report.should_report(TOPICS, 5))
            Report.report(5, "enter scope of method " + name);
        c = c.pushCode(mi);
        return c;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(tc.context().currentClass().flags().isInterface() && (flags().isProtected() || flags().isPrivate()))
            throw new SemanticException("Interface methods must be public.", position());
        try
        {
            ts.checkMethodFlags(flags());
        }
        catch(SemanticException e)
        {
            throw new SemanticException(e.getMessage(), position());
        }
        if(body == null && !flags().isAbstract() && !flags().isNative())
            throw new SemanticException("Missing method body.", position());
        if(body != null && flags().isAbstract())
            throw new SemanticException("An abstract method cannot have a body.", position());
        if(body != null && flags().isNative())
            throw new SemanticException("A native method cannot have a body.", position());
        for(Iterator i = throwTypes().iterator(); i.hasNext();)
        {
            TypeNode tn = (TypeNode)i.next();
            Type t = tn.type();
            if(!t.isThrowable())
                throw new SemanticException("Type \"" + t + "\" is not a subclass of \"" + ts.Throwable() + "\".", tn.position());
        }

        if(flags().isStatic() && methodInstance().container().toClass().isInnerClass())
        {
            throw new SemanticException("Inner classes cannot declare static methods.", position());
        } else
        {
            overrideMethodCheck(tc);
            return this;
        }
    }

    protected void overrideMethodCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        Iterator j = mi.implemented().iterator();
        do
        {
            if(!j.hasNext())
                break;
            MethodInstance mj = (MethodInstance)j.next();
            if(ts.isAccessible(mj, tc.context()))
                ts.checkOverride(mi, mj);
        } while(true);
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
label0:
        {
            TypeSystem ts = ec.typeSystem();
            SubtypeSet s = ec.throwsSet();
            Iterator i = s.iterator();
            Type t;
            boolean throwDeclared;
label1:
            do
            {
                do
                {
                    if(!i.hasNext())
                        break label0;
                    t = (Type)i.next();
                    throwDeclared = false;
                } while(t.isUncheckedException());
                Iterator j = throwTypes().iterator();
                Type tj;
                do
                {
                    if(!j.hasNext())
                        continue label1;
                    TypeNode tn = (TypeNode)j.next();
                    tj = tn.type();
                } while(!ts.isSubtype(t, tj));
                throwDeclared = true;
            } while(throwDeclared);
            ec.throwsSet().clear();
            Position pos = ec.exceptionPosition(t);
            throw new SemanticException("The exception \"" + t + "\" must either be caught or declared to be thrown.", pos != null ? pos : position());
        }
        ec.throwsSet().clear();
        return super.exceptionCheck(ec);
    }

    public String toString()
    {
        return flags.translate() + returnType + " " + name + "(...)";
    }

    public void prettyPrintHeader(Flags flags, CodeWriter w, PrettyPrinter tr)
    {
        w.begin(0);
        w.write(flags.translate());
        print(returnType, w, tr);
        w.write(" " + name + "(");
        w.begin(0);
        Iterator i = formals.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Formal f = (Formal)i.next();
            print(f, w, tr);
            if(i.hasNext())
            {
                w.write(",");
                w.allowBreak(0, " ");
            }
        } while(true);
        w.end();
        w.write(")");
        if(!throwTypes().isEmpty())
        {
            w.allowBreak(6);
            w.write("throws ");
            i = throwTypes().iterator();
            do
            {
                if(!i.hasNext())
                    break;
                TypeNode tn = (TypeNode)i.next();
                print(tn, w, tr);
                if(i.hasNext())
                {
                    w.write(",");
                    w.allowBreak(4, " ");
                }
            } while(true);
        }
        w.end();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        prettyPrintHeader(flags(), w, tr);
        if(body != null)
            printSubStmt(body, w, tr);
        else
            w.write(";");
    }

    public void translate(CodeWriter w, Translator tr)
    {
        Context c = tr.context();
        Flags flags = flags();
        if(c.currentClass().flags().isInterface())
        {
            flags = flags.clearPublic();
            flags = flags.clearAbstract();
        }
        prettyPrintHeader(flags(), w, tr);
        if(body != null)
            printSubStmt(body, w, tr);
        else
            w.write(";");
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
    }

    protected MethodInstance makeMethodInstance(ClassType ct, TypeSystem ts)
        throws SemanticException
    {
        List argTypes = new LinkedList();
        List excTypes = new LinkedList();
        Formal f;
        for(Iterator i = formals.iterator(); i.hasNext(); argTypes.add(f.declType()))
            f = (Formal)i.next();

        TypeNode tn;
        for(Iterator i = throwTypes().iterator(); i.hasNext(); excTypes.add(tn.type()))
            tn = (TypeNode)i.next();

        Flags flags = this.flags;
        if(ct.flags().isInterface())
            flags = flags.Public().Abstract();
        return ts.methodInstance(position(), ct, flags, returnType.type(), name, argTypes, excTypes);
    }

    public Term entry()
    {
        return listEntry(formals(), ((Term) (body() != null ? body().entry() : ((Term) (this)))));
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(body() == null)
        {
            v.visitCFGList(formals(), this);
        } else
        {
            v.visitCFGList(formals(), body().entry());
            v.visitCFG(body(), this);
        }
        return succs;
    }

    protected Flags flags;
    protected TypeNode returnType;
    protected String name;
    protected List formals;
    protected List throwTypes;
    protected Block body;
    protected MethodInstance mi;
    private static final Collection TOPICS = CollectionUtil.list("types", "context");

}
