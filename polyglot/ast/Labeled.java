// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Labeled.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            CompoundStmt, Stmt

public interface Labeled
    extends CompoundStmt
{

    public abstract String label();

    public abstract Labeled label(String s);

    public abstract Stmt statement();

    public abstract Labeled statement(Stmt stmt);
}
