// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QQError.java

package polyglot.ext.jl.qq;

import polyglot.util.InternalCompilerError;
import polyglot.util.Position;

public class QQError extends InternalCompilerError
{

    public QQError(String msg, Position pos)
    {
        super(msg, pos);
    }
}
