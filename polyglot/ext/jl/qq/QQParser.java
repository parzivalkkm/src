// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QQParser.java

package polyglot.ext.jl.qq;

import java_cup.runtime.Symbol;

public interface QQParser
{

    public abstract Symbol qq_expr()
        throws Exception;

    public abstract Symbol qq_stmt()
        throws Exception;

    public abstract Symbol qq_type()
        throws Exception;

    public abstract Symbol qq_decl()
        throws Exception;

    public abstract Symbol qq_file()
        throws Exception;

    public abstract Symbol qq_member()
        throws Exception;
}
