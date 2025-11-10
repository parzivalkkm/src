// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InternalTypingException.java

package soot.jimple.toolkits.typing.integer;

import soot.Type;

class InternalTypingException extends RuntimeException
{

    public InternalTypingException()
    {
        unexpectedType = null;
    }

    public InternalTypingException(Type unexpectedType)
    {
        this.unexpectedType = unexpectedType;
    }

    public Type getUnexpectedType()
    {
        return unexpectedType;
    }

    public String getMessage()
    {
        return String.format("Unexpected type %s (%s)", new Object[] {
            unexpectedType, unexpectedType != null ? unexpectedType.getClass().getSimpleName() : "-"
        });
    }

    private static final long serialVersionUID = 0x1a0551a7f214aba2L;
    private final Type unexpectedType;
}
