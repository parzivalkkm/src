// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeException.java

package soot.jimple.toolkits.typing;


// Referenced classes of package soot.jimple.toolkits.typing:
//            InternalTypingException

public class TypeException extends Exception
{

    public TypeException(String message)
    {
        super(message);
        if(message == null)
            throw new InternalTypingException();
        else
            return;
    }

    public TypeException(String message, Throwable cause)
    {
        super(message, cause);
        if(message == null)
            throw new InternalTypingException();
        else
            return;
    }

    private static final long serialVersionUID = 0xdd83b611690da7abL;
}
