// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDecl_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public class ClassDecl_c extends Term_c
    implements ClassDecl
{

    public ClassDecl_c(Position pos, Flags flags, String name, TypeNode superClass, List interfaces, ClassBody body)
    {
        super(pos);
        this.flags = flags;
        this.name = name;
        this.superClass = superClass;
        this.interfaces = TypedList.copyAndCheck(interfaces, polyglot.ast.TypeNode.class, true);
        this.body = body;
    }

    public Named declaration()
    {
        return type();
    }

    public ParsedClassType type()
    {
        return type;
    }

    public ClassDecl type(ParsedClassType type)
    {
        ClassDecl_c n = (ClassDecl_c)copy();
        n.type = type;
        return n;
    }

    public Flags flags()
    {
        return flags;
    }

    public ClassDecl flags(Flags flags)
    {
        ClassDecl_c n = (ClassDecl_c)copy();
        n.flags = flags;
        return n;
    }

    public String name()
    {
        return name;
    }

    public ClassDecl name(String name)
    {
        ClassDecl_c n = (ClassDecl_c)copy();
        n.name = name;
        return n;
    }

    public TypeNode superClass()
    {
        return superClass;
    }

    public ClassDecl superClass(TypeNode superClass)
    {
        ClassDecl_c n = (ClassDecl_c)copy();
        n.superClass = superClass;
        return n;
    }

    public List interfaces()
    {
        return interfaces;
    }

    public ClassDecl interfaces(List interfaces)
    {
        ClassDecl_c n = (ClassDecl_c)copy();
        n.interfaces = TypedList.copyAndCheck(interfaces, polyglot.ast.TypeNode.class, true);
        return n;
    }

    public ClassBody body()
    {
        return body;
    }

    public ClassDecl body(ClassBody body)
    {
        ClassDecl_c n = (ClassDecl_c)copy();
        n.body = body;
        return n;
    }

    protected ClassDecl_c reconstruct(TypeNode superClass, List interfaces, ClassBody body)
    {
        if(superClass != this.superClass || !CollectionUtil.equals(interfaces, this.interfaces) || body != this.body)
        {
            ClassDecl_c n = (ClassDecl_c)copy();
            n.superClass = superClass;
            n.interfaces = TypedList.copyAndCheck(interfaces, polyglot.ast.TypeNode.class, true);
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Term entry()
    {
        return body().entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(body(), this);
        return succs;
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode superClass = (TypeNode)visitChild(this.superClass, v);
        List interfaces = visitList(this.interfaces, v);
        ClassBody body = (ClassBody)visitChild(this.body, v);
        return reconstruct(superClass, interfaces, body);
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        tb = tb.pushClass(position(), flags, name);
        ParsedClassType ct = tb.currentClass();
        if(ct.isMember() && ct.outer().flags().isInterface())
            ct.flags(ct.flags().Public().Static());
        if(ct.isMember() && ct.flags().isInterface())
            ct.flags(ct.flags().Static());
        if(ct.flags().isInterface())
            ct.flags(ct.flags().Abstract());
        return tb;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        ParsedClassType type = tb.currentClass();
        if(type != null)
            return type(type).flags(type.flags());
        else
            return this;
    }

    public Context enterScope(Node child, Context c)
    {
        if(child == body)
        {
            TypeSystem ts = c.typeSystem();
            c = c.pushClass(type, ts.staticTarget(type).toClass());
        }
        return super.enterScope(child, c);
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SUPER)
            return ar.bypass(body);
        else
            return ar;
    }

    protected void disambiguateSuperType(AmbiguityRemover ar)
        throws SemanticException
    {
        TypeSystem ts = ar.typeSystem();
        if(superClass != null)
        {
            Type t = superClass.type();
            if(!t.isCanonical())
                throw new SemanticException("Could not disambiguate super class of " + type + ".", superClass.position());
            if(!t.isClass() || t.toClass().flags().isInterface())
                throw new SemanticException("Super class " + t + " of " + type + " is not a class.", superClass.position());
            if(Report.should_report("types", 3))
                Report.report(3, "setting super type of " + type + " to " + t);
            type.superType(t);
            ts.checkCycles(t.toReference());
        } else
        if(ts.Object() != type && !ts.Object().fullName().equals(type.fullName()))
            type.superType(ts.Object());
        else
            type.superType(null);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SIGNATURES)
        {
            Context ctxt = ar.context();
            type().inStaticContext(ctxt.inStaticContext());
        }
        if(ar.kind() == AmbiguityRemover.SIGNATURES)
            ar.addSuperDependencies(type());
        if(ar.kind() != AmbiguityRemover.SUPER)
            return this;
        TypeSystem ts = ar.typeSystem();
        if(Report.should_report("types", 2))
            Report.report(2, "Cleaning " + type + ".");
        disambiguateSuperType(ar);
        Type t;
        for(Iterator i = interfaces.iterator(); i.hasNext(); ts.checkCycles(t.toReference()))
        {
            TypeNode tn = (TypeNode)i.next();
            t = tn.type();
            if(!t.isCanonical())
                throw new SemanticException("Could not disambiguate super class of " + type + ".", tn.position());
            if(!t.isClass() || !t.toClass().flags().isInterface())
                throw new SemanticException("Interface " + t + " of " + type + " is not an interface.", tn.position());
            if(Report.should_report("types", 3))
                Report.report(3, "adding interface of " + type + " to " + t);
            if(!type.interfaces().contains(t))
                type.addInterface(t);
        }

        return this;
    }

    public Node addMembers(AddMemberVisitor tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        NodeFactory nf = tc.nodeFactory();
        return addDefaultConstructorIfNeeded(ts, nf);
    }

    protected Node addDefaultConstructorIfNeeded(TypeSystem ts, NodeFactory nf)
    {
        if(defaultConstructorNeeded())
            return addDefaultConstructor(ts, nf);
        else
            return this;
    }

    protected boolean defaultConstructorNeeded()
    {
        if(flags().isInterface())
            return false;
        else
            return type().constructors().isEmpty();
    }

    protected Node addDefaultConstructor(TypeSystem ts, NodeFactory nf)
    {
        polyglot.types.ConstructorInstance ci = ts.defaultConstructor(position(), type);
        type.addConstructor(ci);
        polyglot.ast.Block block = null;
        if(type.superType() instanceof ClassType)
        {
            polyglot.types.ConstructorInstance sci = ts.defaultConstructor(position(), (ClassType)type.superType());
            ConstructorCall cc = nf.SuperCall(position(), Collections.EMPTY_LIST);
            cc = cc.constructorInstance(sci);
            block = nf.Block(position(), cc);
        } else
        {
            block = nf.Block(position());
        }
        ConstructorDecl cd = nf.ConstructorDecl(position(), Flags.PUBLIC, name, Collections.EMPTY_LIST, Collections.EMPTY_LIST, block);
        cd = cd.constructorInstance(ci);
        return body(body.addMember(cd));
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        if(type().isNested() && (type() instanceof Named))
        {
            ClassType container = type.outer();
            do
            {
                if(!(container instanceof Named))
                    break;
                if(!container.isAnonymous())
                {
                    String name = container.name();
                    if(name.equals(this.name))
                        throw new SemanticException("Cannot declare member class \"" + type + "\" inside class with the " + "same name.", position());
                }
                if(!container.isNested())
                    break;
                container = container.outer();
            } while(true);
            if(type().isLocal())
            {
                Context ctxt = tc.context();
                if(ctxt.isLocal(this.name))
                {
                    Named nm = ctxt.find(this.name);
                    if(nm instanceof Type)
                    {
                        Type another = (Type)nm;
                        if(another.isClass() && another.toClass().isLocal())
                            throw new SemanticException("Cannot declare local class \"" + type + "\" within the same " + "method, constructor or initializer as another " + "local class of the same name.", position());
                    }
                }
            }
        }
        if(type().isMember() && flags().isInterface() && type().outer().isInnerClass())
            throw new SemanticException("Inner classes cannot declare member interfaces.", position());
        if(type().isMember() && type().flags().isStatic() && type().outer().isInnerClass())
            throw new SemanticException("Inner classes cannot declare static member classes.", position());
        if(type.superType() != null)
        {
            if(!type.superType().isClass())
                throw new SemanticException("Cannot extend non-class \"" + type.superType() + "\".", position());
            if(type.superType().toClass().flags().isFinal())
                throw new SemanticException("Cannot extend final class \"" + type.superType() + "\".", position());
        }
        TypeSystem ts = tc.typeSystem();
        try
        {
            if(type.isTopLevel())
                ts.checkTopLevelClassFlags(type.flags());
            if(type.isMember())
                ts.checkMemberClassFlags(type.flags());
            if(type.isLocal())
                ts.checkLocalClassFlags(type.flags());
        }
        catch(SemanticException e)
        {
            throw new SemanticException(e.getMessage(), position());
        }
        ts.checkClassConformance(type);
        return this;
    }

    public String toString()
    {
        return flags.clearInterface().translate() + (flags.isInterface() ? "interface " : "class ") + name + " " + body;
    }

    public void prettyPrintHeader(CodeWriter w, PrettyPrinter tr)
    {
        if(flags.isInterface())
            w.write(flags.clearInterface().clearAbstract().translate());
        else
            w.write(flags.translate());
        if(flags.isInterface())
            w.write("interface ");
        else
            w.write("class ");
        w.write(name);
        if(superClass() != null)
        {
            w.write(" extends ");
            print(superClass(), w, tr);
        }
        if(!interfaces.isEmpty())
        {
            if(flags.isInterface())
                w.write(" extends ");
            else
                w.write(" implements ");
            Iterator i = interfaces().iterator();
            do
            {
                if(!i.hasNext())
                    break;
                TypeNode tn = (TypeNode)i.next();
                print(tn, w, tr);
                if(i.hasNext())
                    w.write(", ");
            } while(true);
        }
        w.write(" {");
    }

    public void prettyPrintFooter(CodeWriter w, PrettyPrinter tr)
    {
        w.write("}");
        w.newline(0);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        prettyPrintHeader(w, tr);
        print(body(), w, tr);
        prettyPrintFooter(w, tr);
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name " + name + ")");
        w.end();
        if(type != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(type " + type + ")");
            w.end();
        }
    }

    protected Flags flags;
    protected String name;
    protected TypeNode superClass;
    protected List interfaces;
    protected ClassBody body;
    protected ParsedClassType type;
}
