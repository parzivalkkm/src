// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorInstance.java

package polyglot.types;

import java.util.List;

// Referenced classes of package polyglot.types:
//            ProcedureInstance, Flags, ClassType

public interface ConstructorInstance
    extends ProcedureInstance
{

    public abstract ConstructorInstance flags(Flags flags1);

    public abstract ConstructorInstance formalTypes(List list);

    public abstract ConstructorInstance throwTypes(List list);

    public abstract ConstructorInstance container(ClassType classtype);
}
