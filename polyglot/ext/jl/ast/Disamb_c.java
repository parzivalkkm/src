// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Disamb_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.Position;
import polyglot.visit.ContextVisitor;

public class Disamb_c
    implements Disamb
{

    public Disamb_c()
    {
    }

    public Node disambiguate(Ambiguous amb, ContextVisitor v, Position pos, Prefix prefix, String name)
        throws SemanticException
    {
        this.v = v;
        this.pos = pos;
        this.prefix = prefix;
        this.name = name;
        this.amb = amb;
        nf = v.nodeFactory();
        ts = v.typeSystem();
        c = v.context();
        if(prefix instanceof Ambiguous)
            throw new SemanticException("Cannot disambiguate node with ambiguous prefix.");
        if(prefix instanceof PackageNode)
        {
            PackageNode pn = (PackageNode)prefix;
            return disambiguatePackagePrefix(pn);
        }
        if(prefix instanceof TypeNode)
        {
            TypeNode tn = (TypeNode)prefix;
            return disambiguateTypeNodePrefix(tn);
        }
        if(prefix instanceof Expr)
        {
            Expr e = (Expr)prefix;
            return disambiguateExprPrefix(e);
        }
        if(prefix == null)
            return disambiguateNoPrefix();
        else
            return null;
    }

    protected Node disambiguatePackagePrefix(PackageNode pn)
        throws SemanticException
    {
        Resolver pc = ts.packageContextResolver(c.outerResolver(), pn.package_());
        polyglot.types.Named n = pc.find(name);
        Qualifier q = null;
        if(n instanceof Qualifier)
            q = (Qualifier)n;
        else
            return null;
        if(q.isPackage() && packageOK())
            return nf.PackageNode(pos, q.toPackage());
        if(q.isType() && typeOK())
            return nf.CanonicalTypeNode(pos, q.toType());
        else
            return null;
    }

    protected Node disambiguateTypeNodePrefix(TypeNode tn)
        throws SemanticException
    {
        Type t;
        t = tn.type();
        if(!t.isReference() || !exprOK())
            break MISSING_BLOCK_LABEL_85;
        FieldInstance fi = ts.findField(t.toReference(), name, c);
        return nf.Field(pos, tn, name).fieldInstance(fi);
        NoMemberException e;
        e;
        e;
        if(e.getKind() != 3)
            throw e;
        if(t.isClass() && typeOK())
        {
            Resolver tc = ts.classContextResolver(t.toClass());
            polyglot.types.Named n = tc.find(name);
            if(n instanceof Type)
            {
                Type type = (Type)n;
                return nf.CanonicalTypeNode(pos, type);
            }
        }
        return null;
    }

    protected Node disambiguateExprPrefix(Expr e)
        throws SemanticException
    {
        if(exprOK())
            return nf.Field(pos, e, name);
        else
            return null;
    }

    protected Node disambiguateNoPrefix()
        throws SemanticException
    {
        VarInstance vi = c.findVariableSilent(name);
        if(vi != null && exprOK())
        {
            Node n = disambiguateVarInstance(vi);
            if(n != null)
                return n;
        }
        if(!typeOK())
            break MISSING_BLOCK_LABEL_105;
        Type type;
        polyglot.types.Named n = c.find(name);
        if(!(n instanceof Type))
            break MISSING_BLOCK_LABEL_105;
        type = (Type)n;
        return nf.CanonicalTypeNode(pos, type);
        NoClassException e;
        e;
        if(!name.equals(e.getClassName()))
            throw e;
        if(packageOK())
            return nf.PackageNode(pos, ts.packageForName(name));
        else
            return null;
    }

    protected Node disambiguateVarInstance(VarInstance vi)
        throws SemanticException
    {
        if(vi instanceof FieldInstance)
        {
            FieldInstance fi = (FieldInstance)vi;
            Receiver r = makeMissingFieldTarget(fi);
            return nf.Field(pos, r, name).fieldInstance(fi).targetImplicit(true);
        }
        if(vi instanceof LocalInstance)
        {
            LocalInstance li = (LocalInstance)vi;
            return nf.Local(pos, name).localInstance(li);
        } else
        {
            return null;
        }
    }

    protected Receiver makeMissingFieldTarget(FieldInstance fi)
        throws SemanticException
    {
        Receiver r;
        if(fi.flags().isStatic())
        {
            r = nf.CanonicalTypeNode(pos, fi.container());
        } else
        {
            polyglot.types.ClassType scope = c.findFieldScope(name);
            if(!ts.equals(scope, c.currentClass()))
                r = nf.This(pos, nf.CanonicalTypeNode(pos, scope));
            else
                r = nf.This(pos);
        }
        return r;
    }

    protected boolean typeOK()
    {
        return !(amb instanceof Expr) && ((amb instanceof TypeNode) || (amb instanceof QualifierNode) || (amb instanceof Receiver) || (amb instanceof Prefix));
    }

    protected boolean packageOK()
    {
        return !(amb instanceof Receiver) && ((amb instanceof QualifierNode) || (amb instanceof Prefix));
    }

    protected boolean exprOK()
    {
        return !(amb instanceof QualifierNode) && ((amb instanceof Expr) || (amb instanceof Receiver) || (amb instanceof Prefix));
    }

    protected ContextVisitor v;
    protected Position pos;
    protected Prefix prefix;
    protected String name;
    protected NodeFactory nf;
    protected TypeSystem ts;
    protected Context c;
    protected Ambiguous amb;
}
