// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PClass.java

package polyglot.ext.param.types;

import java.util.List;
import polyglot.types.*;
import polyglot.util.Position;

public interface PClass
    extends Importable
{

    public abstract List formals();

    public abstract ClassType clazz();

    public abstract ClassType instantiate(Position position, List list)
        throws SemanticException;
}
