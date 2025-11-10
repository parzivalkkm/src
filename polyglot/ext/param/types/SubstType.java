// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstType.java

package polyglot.ext.param.types;

import java.util.Iterator;
import polyglot.types.Type;

// Referenced classes of package polyglot.ext.param.types:
//            Subst

public interface SubstType
    extends Type
{

    public abstract Type base();

    public abstract Subst subst();

    public abstract Iterator entries();
}
