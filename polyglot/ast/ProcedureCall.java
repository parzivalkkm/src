// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcedureCall.java

package polyglot.ast;

import java.util.List;
import polyglot.types.ProcedureInstance;

// Referenced classes of package polyglot.ast:
//            Term

public interface ProcedureCall
    extends Term
{

    public abstract List arguments();

    public abstract ProcedureCall arguments(List list);

    public abstract ProcedureInstance procedureInstance();
}
