// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceType.java

package polyglot.types;

import java.util.List;

// Referenced classes of package polyglot.types:
//            Type, FieldInstance, MethodInstance

public interface ReferenceType
    extends Type
{

    public abstract Type superType();

    public abstract List interfaces();

    public abstract List fields();

    public abstract List methods();

    public abstract FieldInstance fieldNamed(String s);

    public abstract List methodsNamed(String s);

    public abstract List methods(String s, List list);

    public abstract boolean hasMethod(MethodInstance methodinstance);

    public abstract boolean hasMethodImpl(MethodInstance methodinstance);
}
