// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassBody_c.java

package polyglot.ext.jl.ast;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.frontend.Pass;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public class ClassBody_c extends Term_c
    implements ClassBody
{

    public ClassBody_c(Position pos, List members)
    {
        super(pos);
        this.members = TypedList.copyAndCheck(members, polyglot.ast.ClassMember.class, true);
    }

    public List members()
    {
        return members;
    }

    public ClassBody members(List members)
    {
        ClassBody_c n = (ClassBody_c)copy();
        n.members = TypedList.copyAndCheck(members, polyglot.ast.ClassMember.class, true);
        return n;
    }

    public ClassBody addMember(ClassMember member)
    {
        ClassBody_c n = (ClassBody_c)copy();
        List l = new ArrayList(members.size() + 1);
        l.addAll(members);
        l.add(member);
        n.members = TypedList.copyAndCheck(l, polyglot.ast.ClassMember.class, true);
        return n;
    }

    protected ClassBody_c reconstruct(List members)
    {
        if(!CollectionUtil.equals(members, this.members))
        {
            ClassBody_c n = (ClassBody_c)copy();
            n.members = TypedList.copyAndCheck(members, polyglot.ast.ClassMember.class, true);
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        List members = visitList(this.members, v);
        return reconstruct(members);
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SUPER || ar.kind() == AmbiguityRemover.SIGNATURES)
            return ar.bypassChildren(this);
        else
            return ar;
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SIGNATURES)
        {
            List l = new ArrayList(members.size());
            Job j = ar.job();
            for(Iterator i = members.iterator(); i.hasNext();)
            {
                ClassMember n = (ClassMember)i.next();
                if(n instanceof ClassDecl)
                {
                    Job sj = j.spawn(ar.context(), n, Pass.CLEAN_SUPER, Pass.CLEAN_SUPER_ALL);
                    if(!sj.status())
                        if(!sj.reportedErrors())
                            throw new SemanticException("Could not disambiguate class member.", n.position());
                        else
                            throw new SemanticException();
                    ClassDecl m = (ClassDecl)sj.ast();
                    l.add(m.visit(ar.visitChildren()));
                } else
                {
                    l.add(n.visit(ar.visitChildren()));
                }
            }

            return members(l);
        } else
        {
            return this;
        }
    }

    public String toString()
    {
        return "{ ... }";
    }

    protected void duplicateFieldCheck(TypeChecker tc)
        throws SemanticException
    {
        ClassType type = tc.context().currentClass();
        ArrayList l = new ArrayList(type.fields());
        for(int i = 0; i < l.size(); i++)
        {
            FieldInstance fi = (FieldInstance)l.get(i);
            for(int j = i + 1; j < l.size(); j++)
            {
                FieldInstance fj = (FieldInstance)l.get(j);
                if(fi.name().equals(fj.name()))
                    throw new SemanticException("Duplicate field \"" + fj + "\".", fj.position());
            }

        }

    }

    protected void duplicateConstructorCheck(TypeChecker tc)
        throws SemanticException
    {
        ClassType type = tc.context().currentClass();
        ArrayList l = new ArrayList(type.constructors());
        for(int i = 0; i < l.size(); i++)
        {
            ConstructorInstance ci = (ConstructorInstance)l.get(i);
            for(int j = i + 1; j < l.size(); j++)
            {
                ConstructorInstance cj = (ConstructorInstance)l.get(j);
                if(ci.hasFormals(cj.formalTypes()))
                    throw new SemanticException("Duplicate constructor \"" + cj + "\".", cj.position());
            }

        }

    }

    protected void duplicateMethodCheck(TypeChecker tc)
        throws SemanticException
    {
        ClassType type = tc.context().currentClass();
        TypeSystem ts = tc.typeSystem();
        ArrayList l = new ArrayList(type.methods());
        for(int i = 0; i < l.size(); i++)
        {
            MethodInstance mi = (MethodInstance)l.get(i);
            for(int j = i + 1; j < l.size(); j++)
            {
                MethodInstance mj = (MethodInstance)l.get(j);
                if(isSameMethod(ts, mi, mj))
                    throw new SemanticException("Duplicate method \"" + mj + "\".", mj.position());
            }

        }

    }

    protected void duplicateMemberClassCheck(TypeChecker tc)
        throws SemanticException
    {
        ClassType type = tc.context().currentClass();
        TypeSystem ts = tc.typeSystem();
        ArrayList l = new ArrayList(type.memberClasses());
        for(int i = 0; i < l.size(); i++)
        {
            ClassType mi = (ClassType)l.get(i);
            for(int j = i + 1; j < l.size(); j++)
            {
                ClassType mj = (ClassType)l.get(j);
                if(mi.name().equals(mj.name()))
                    throw new SemanticException("Duplicate member type \"" + mj + "\".", mj.position());
            }

        }

    }

    protected boolean isSameMethod(TypeSystem ts, MethodInstance mi, MethodInstance mj)
    {
        return mi.isSameMethod(mj);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        duplicateFieldCheck(tc);
        duplicateConstructorCheck(tc);
        duplicateMethodCheck(tc);
        duplicateMemberClassCheck(tc);
        return this;
    }

    public NodeVisitor exceptionCheckEnter(ExceptionChecker ec)
        throws SemanticException
    {
        return ec.pushNew();
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(!members.isEmpty())
        {
            w.newline(4);
            w.begin(0);
            Iterator i = members.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                ClassMember member = (ClassMember)i.next();
                printBlock(member, w, tr);
                if(i.hasNext())
                {
                    w.newline(0);
                    w.newline(0);
                }
            } while(true);
            w.end();
            w.newline(0);
        }
    }

    public Term entry()
    {
        return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        return succs;
    }

    protected List members;
    private static final Collection TOPICS = CollectionUtil.list("types", "context");

}
