// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MuPClass.java

package polyglot.ext.param.types;

import java.util.List;
import polyglot.types.ClassType;

// Referenced classes of package polyglot.ext.param.types:
//            PClass, Param

public interface MuPClass
    extends PClass
{

    public abstract void formals(List list);

    public abstract void addFormal(Param param);

    public abstract void clazz(ClassType classtype);
}
