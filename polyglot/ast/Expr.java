// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Expr.java

package polyglot.ast;

import polyglot.types.Type;
import polyglot.util.CodeWriter;
import polyglot.visit.PrettyPrinter;

// Referenced classes of package polyglot.ast:
//            Receiver, Term, Precedence

public interface Expr
    extends Receiver, Term
{

    public abstract Expr type(Type type1);

    public abstract Precedence precedence();

    public abstract boolean isConstant();

    public abstract Object constantValue();

    public abstract void printSubExpr(Expr expr, boolean flag, CodeWriter codewriter, PrettyPrinter prettyprinter);

    public abstract void printSubExpr(Expr expr, CodeWriter codewriter, PrettyPrinter prettyprinter);
}
