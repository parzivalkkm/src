// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoClassException.java

package polyglot.types;

import polyglot.util.Position;

// Referenced classes of package polyglot.types:
//            SemanticException, Named

public class NoClassException extends SemanticException
{

    public NoClassException(String className)
    {
        super("Class \"" + className + "\" not found.");
        this.className = className;
    }

    public NoClassException(String className, Named scope)
    {
        super("Class \"" + className + "\" not found" + (scope == null ? "." : " in scope of " + scope.toString()));
        this.className = className;
    }

    public NoClassException(String className, Position position)
    {
        super("Class \"" + className + "\" not found.", position);
        this.className = className;
    }

    public String getClassName()
    {
        return className;
    }

    private String className;
}
