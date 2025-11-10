// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstType.java

package polyglot.ext.param.types;

import java.util.List;
import polyglot.types.Type;

// Referenced classes of package polyglot.ext.param.types:
//            PClass

public interface InstType
    extends Type
{

    public abstract PClass instantiatedFrom();

    public abstract List actuals();
}
