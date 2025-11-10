// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorDecl_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public class ConstructorDecl_c extends Term_c
    implements ConstructorDecl
{

    public ConstructorDecl_c(Position pos, Flags flags, String name, List formals, List throwTypes, Block body)
    {
        super(pos);
        this.flags = flags;
        this.name = name;
        this.formals = TypedList.copyAndCheck(formals, polyglot.ast.Formal.class, true);
        this.throwTypes = TypedList.copyAndCheck(throwTypes, polyglot.ast.TypeNode.class, true);
        this.body = body;
    }

    public Flags flags()
    {
        return flags;
    }

    public ConstructorDecl flags(Flags flags)
    {
        ConstructorDecl_c n = (ConstructorDecl_c)copy();
        n.flags = flags;
        return n;
    }

    public String name()
    {
        return name;
    }

    public ConstructorDecl name(String name)
    {
        ConstructorDecl_c n = (ConstructorDecl_c)copy();
        n.name = name;
        return n;
    }

    public List formals()
    {
        return Collections.unmodifiableList(formals);
    }

    public ConstructorDecl formals(List formals)
    {
        ConstructorDecl_c n = (ConstructorDecl_c)copy();
        n.formals = TypedList.copyAndCheck(formals, polyglot.ast.Formal.class, true);
        return n;
    }

    public List throwTypes()
    {
        return Collections.unmodifiableList(throwTypes);
    }

    public ConstructorDecl throwTypes(List throwTypes)
    {
        ConstructorDecl_c n = (ConstructorDecl_c)copy();
        n.throwTypes = TypedList.copyAndCheck(throwTypes, polyglot.ast.TypeNode.class, true);
        return n;
    }

    public Block body()
    {
        return body;
    }

    public CodeDecl body(Block body)
    {
        ConstructorDecl_c n = (ConstructorDecl_c)copy();
        n.body = body;
        return n;
    }

    public ConstructorInstance constructorInstance()
    {
        return ci;
    }

    public ProcedureInstance procedureInstance()
    {
        return ci;
    }

    public CodeInstance codeInstance()
    {
        return procedureInstance();
    }

    public ConstructorDecl constructorInstance(ConstructorInstance ci)
    {
        ConstructorDecl_c n = (ConstructorDecl_c)copy();
        n.ci = ci;
        return n;
    }

    protected ConstructorDecl_c reconstruct(List formals, List throwTypes, Block body)
    {
        if(!CollectionUtil.equals(formals, this.formals) || !CollectionUtil.equals(throwTypes, this.throwTypes) || body != this.body)
        {
            ConstructorDecl_c n = (ConstructorDecl_c)copy();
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
        List throwTypes = visitList(this.throwTypes, v);
        Block body = (Block)visitChild(this.body, v);
        return reconstruct(formals, throwTypes, body);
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

        ConstructorInstance ci = ts.constructorInstance(position(), ts.Object(), Flags.NONE, l, m);
        return constructorInstance(ci);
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
            ConstructorInstance ci = makeConstructorInstance(ct, ts);
            return constructorInstance(ci);
        } else
        {
            return this;
        }
    }

    public NodeVisitor addMembersEnter(AddMemberVisitor am)
    {
        ParsedClassType ct = am.context().currentClassScope();
        ct.addConstructor(ci);
        return am.bypassChildren(this);
    }

    public Context enterScope(Context c)
    {
        return c.pushCode(ci);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        Context c = tc.context();
        TypeSystem ts = tc.typeSystem();
        ClassType ct = c.currentClass();
        if(ct.flags().isInterface())
            throw new SemanticException("Cannot declare a constructor inside an interface.", position());
        if(ct.isAnonymous())
            throw new SemanticException("Cannot declare a constructor inside an anonymous class.", position());
        String ctName = ct.name();
        if(!ctName.equals(name))
            throw new SemanticException("Constructor name \"" + name + "\" does not match name of containing class \"" + ctName + "\".", position());
        try
        {
            ts.checkConstructorFlags(flags());
        }
        catch(SemanticException e)
        {
            throw new SemanticException(e.getMessage(), position());
        }
        if(body == null && !flags().isNative())
            throw new SemanticException("Missing constructor body.", position());
        if(body != null && flags().isNative())
            throw new SemanticException("A native constructor cannot have a body.", position());
        for(Iterator i = throwTypes().iterator(); i.hasNext();)
        {
            TypeNode tn = (TypeNode)i.next();
            Type t = tn.type();
            if(!t.isThrowable())
                throw new SemanticException("Type \"" + t + "\" is not a subclass of \"" + ts.Throwable() + "\".", tn.position());
        }

        return this;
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
        return flags.translate() + name + "(...)";
    }

    public void prettyPrintHeader(CodeWriter w, PrettyPrinter tr)
    {
        w.begin(0);
        w.write(flags().translate());
        w.write(name);
        w.write("(");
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
        prettyPrintHeader(w, tr);
        if(body != null)
            printSubStmt(body, w, tr);
        else
            w.write(";");
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(ci != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(instance " + ci + ")");
            w.end();
        }
    }

    protected ConstructorInstance makeConstructorInstance(ClassType ct, TypeSystem ts)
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

        return ts.constructorInstance(position(), ct, flags, argTypes, excTypes);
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
    protected String name;
    protected List formals;
    protected List throwTypes;
    protected Block body;
    protected ConstructorInstance ci;
}
