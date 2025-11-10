// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Call.java

package polyglot.ast;

import java.util.List;
import polyglot.types.MethodInstance;

// Referenced classes of package polyglot.ast:
//            Expr, ProcedureCall, Receiver

public interface Call
    extends Expr, ProcedureCall
{

    public abstract Receiver target();

    public abstract Call target(Receiver receiver);

    public abstract String name();

    public abstract Call name(String s);

    public abstract boolean isTargetImplicit();

    public abstract Call targetImplicit(boolean flag);

    public abstract List arguments();

    public abstract ProcedureCall arguments(List list);

    public abstract MethodInstance methodInstance();

    public abstract Call methodInstance(MethodInstance methodinstance);
}
