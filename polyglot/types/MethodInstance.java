// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodInstance.java

package polyglot.types;

import java.util.List;

// Referenced classes of package polyglot.types:
//            ProcedureInstance, SemanticException, Type, Flags, 
//            ReferenceType

public interface MethodInstance
    extends ProcedureInstance
{

    public abstract Type returnType();

    public abstract MethodInstance returnType(Type type);

    public abstract String name();

    public abstract MethodInstance name(String s);

    public abstract MethodInstance flags(Flags flags1);

    public abstract MethodInstance formalTypes(List list);

    public abstract MethodInstance throwTypes(List list);

    public abstract MethodInstance container(ReferenceType referencetype);

    public abstract List overrides();

    public abstract boolean canOverride(MethodInstance methodinstance);

    public abstract void checkOverride(MethodInstance methodinstance)
        throws SemanticException;

    public abstract List implemented();

    public abstract boolean isSameMethod(MethodInstance methodinstance);

    public abstract boolean methodCallValid(String s, List list);

    public abstract List overridesImpl();

    public abstract boolean canOverrideImpl(MethodInstance methodinstance, boolean flag)
        throws SemanticException;

    public abstract List implementedImpl(ReferenceType referencetype);

    public abstract boolean isSameMethodImpl(MethodInstance methodinstance);

    public abstract boolean methodCallValidImpl(String s, List list);
}
