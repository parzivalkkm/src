// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassSerializer.java

package polyglot.visit;

import java.io.IOException;
import java.util.Date;
import polyglot.ast.*;
import polyglot.main.Version;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.visit:
//            NodeVisitor

public class ClassSerializer extends NodeVisitor
{

    public ClassSerializer(TypeSystem ts, NodeFactory nf, Date date, ErrorQueue eq, Version ver)
    {
        this.ts = ts;
        this.nf = nf;
        te = new TypeEncoder(ts);
        this.eq = eq;
        this.date = date;
        this.ver = ver;
    }

    public Node override(Node n)
    {
        if((n instanceof ClassMember) && !(n instanceof ClassDecl))
            return n;
        else
            return null;
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        if(!(n instanceof ClassDecl))
            return n;
        ClassDecl cn;
        ClassBody body;
        ParsedClassType ct;
        cn = (ClassDecl)n;
        body = cn.body();
        ct = cn.type();
        ct.superType();
        ct.interfaces();
        ct.memberClasses();
        ct.constructors();
        ct.methods();
        ct.fields();
        if(!ct.isTopLevel() && !ct.isMember())
            return n;
        String suffix;
        suffix = ver.name();
        if(ct.fieldNamed("jlc$CompilerVersion$" + suffix) == null && ct.fieldNamed("jlc$SourceLastModified$" + suffix) == null && ct.fieldNamed("jlc$ClassType$" + suffix) == null)
            break MISSING_BLOCK_LABEL_216;
        eq.enqueue(5, "Cannot encode Polyglot type information more than once.");
        return n;
        Flags flags = Flags.PUBLIC.set(Flags.STATIC).set(Flags.FINAL);
        String version = ver.major() + "." + ver.minor() + "." + ver.patch_level();
        Position pos = Position.COMPILER_GENERATED;
        FieldInstance fi = ts.fieldInstance(pos, ct, flags, ts.String(), "jlc$CompilerVersion$" + suffix);
        polyglot.types.InitializerInstance ii = ts.initializerInstance(pos, ct, Flags.STATIC);
        FieldDecl f = nf.FieldDecl(fi.position(), fi.flags(), nf.CanonicalTypeNode(fi.position(), fi.type()), fi.name(), nf.StringLit(pos, version).type(ts.String()));
        f = f.fieldInstance(fi);
        f = f.initializerInstance(ii);
        body = body.addMember(f);
        long time = date.getTime();
        fi = ts.fieldInstance(pos, ct, flags, ts.Long(), "jlc$SourceLastModified$" + suffix);
        ii = ts.initializerInstance(pos, ct, Flags.STATIC);
        f = nf.FieldDecl(fi.position(), fi.flags(), nf.CanonicalTypeNode(fi.position(), fi.type()), fi.name(), nf.IntLit(pos, IntLit.LONG, time).type(ts.Long()));
        f = f.fieldInstance(fi);
        f = f.initializerInstance(ii);
        body = body.addMember(f);
        fi = ts.fieldInstance(pos, ct, flags, ts.String(), "jlc$ClassType$" + suffix);
        ii = ts.initializerInstance(pos, ct, Flags.STATIC);
        f = nf.FieldDecl(fi.position(), fi.flags(), nf.CanonicalTypeNode(fi.position(), fi.type()), fi.name(), nf.StringLit(pos, te.encode(ct)).type(ts.String()));
        f = f.fieldInstance(fi);
        f = f.initializerInstance(ii);
        body = body.addMember(f);
        return cn.body(body);
        IOException e;
        e;
        eq.enqueue(2, "Unable to encode Polyglot type information.");
        return n;
    }

    protected TypeEncoder te;
    protected ErrorQueue eq;
    protected Date date;
    protected TypeSystem ts;
    protected NodeFactory nf;
    protected Version ver;
}
