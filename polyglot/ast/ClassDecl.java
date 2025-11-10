// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDecl.java

package polyglot.ast;

import java.util.List;
import polyglot.types.Flags;
import polyglot.types.ParsedClassType;

// Referenced classes of package polyglot.ast:
//            Term, TopLevelDecl, ClassMember, TypeNode, 
//            ClassBody

public interface ClassDecl
    extends Term, TopLevelDecl, ClassMember
{

    public abstract ParsedClassType type();

    public abstract ClassDecl type(ParsedClassType parsedclasstype);

    public abstract Flags flags();

    public abstract ClassDecl flags(Flags flags1);

    public abstract String name();

    public abstract ClassDecl name(String s);

    public abstract TypeNode superClass();

    public abstract ClassDecl superClass(TypeNode typenode);

    public abstract List interfaces();

    public abstract ClassDecl interfaces(List list);

    public abstract ClassBody body();

    public abstract ClassDecl body(ClassBody classbody);
}
