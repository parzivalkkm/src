// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayInit.java

package polyglot.ast;

import java.util.List;
import polyglot.types.SemanticException;
import polyglot.types.Type;

// Referenced classes of package polyglot.ast:
//            Expr

public interface ArrayInit
    extends Expr
{

    public abstract List elements();

    public abstract ArrayInit elements(List list);

    public abstract void typeCheckElements(Type type)
        throws SemanticException;
}
