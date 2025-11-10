// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Variable.java

package soot.JastAddJ;

import java.util.Collection;

// Referenced classes of package soot.JastAddJ:
//            TypeDecl, Expr, Constant, Modifiers

public interface Variable
{

    public abstract String name();

    public abstract TypeDecl type();

    public abstract Collection throwTypes();

    public abstract boolean isParameter();

    public abstract boolean isClassVariable();

    public abstract boolean isInstanceVariable();

    public abstract boolean isMethodParameter();

    public abstract boolean isConstructorParameter();

    public abstract boolean isExceptionHandlerParameter();

    public abstract boolean isLocalVariable();

    public abstract boolean isFinal();

    public abstract boolean isVolatile();

    public abstract boolean isBlank();

    public abstract boolean isStatic();

    public abstract boolean isSynthetic();

    public abstract TypeDecl hostType();

    public abstract Expr getInit();

    public abstract boolean hasInit();

    public abstract Constant constant();

    public abstract Modifiers getModifiers();

    public abstract Variable sourceVariableDecl();
}
