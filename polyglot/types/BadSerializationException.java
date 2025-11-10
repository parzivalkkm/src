// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BadSerializationException.java

package polyglot.types;

import polyglot.util.Position;

// Referenced classes of package polyglot.types:
//            SemanticException

public class BadSerializationException extends SemanticException
{

    private static String message(String className)
    {
        className = className.replace('/', '.');
        return "Could not decode Polyglot type information for \"" + className + "\". The most likely cause is " + "that the compiler has " + "been modified since the class file was created.  " + "Please delete " + "the class file for \"" + className + "\", and recompile from source.";
    }

    public BadSerializationException(String className)
    {
        super(message(className));
        this.className = className;
    }

    public BadSerializationException(String className, Position position)
    {
        super(message(className), position);
        this.className = className;
    }

    public String getClassName()
    {
        return className;
    }

    private String className;
}
