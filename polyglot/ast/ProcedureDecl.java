// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcedureDecl.java

package polyglot.ast;

import java.util.List;
import polyglot.types.Flags;
import polyglot.types.ProcedureInstance;

// Referenced classes of package polyglot.ast:
//            CodeDecl

public interface ProcedureDecl
    extends CodeDecl
{

    public abstract Flags flags();

    public abstract String name();

    public abstract List formals();

    public abstract List throwTypes();

    public abstract ProcedureInstance procedureInstance();
}
