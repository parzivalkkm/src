// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewArray.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            Expr, TypeNode, ArrayInit

public interface NewArray
    extends Expr
{

    public abstract TypeNode baseType();

    public abstract NewArray baseType(TypeNode typenode);

    public abstract int numDims();

    public abstract List dims();

    public abstract NewArray dims(List list);

    public abstract int additionalDims();

    public abstract NewArray additionalDims(int i);

    public abstract ArrayInit init();

    public abstract NewArray init(ArrayInit arrayinit);
}
