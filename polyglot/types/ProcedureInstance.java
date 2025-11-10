// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcedureInstance.java

package polyglot.types;

import java.util.List;

// Referenced classes of package polyglot.types:
//            CodeInstance

public interface ProcedureInstance
    extends CodeInstance
{

    public abstract List formalTypes();

    public abstract List throwTypes();

    public abstract String signature();

    public abstract String designator();

    public abstract boolean moreSpecific(ProcedureInstance procedureinstance);

    public abstract boolean hasFormals(List list);

    public abstract boolean throwsSubset(ProcedureInstance procedureinstance);

    public abstract boolean callValid(List list);

    public abstract boolean moreSpecificImpl(ProcedureInstance procedureinstance);

    public abstract boolean hasFormalsImpl(List list);

    public abstract boolean throwsSubsetImpl(ProcedureInstance procedureinstance);

    public abstract boolean callValidImpl(List list);
}
