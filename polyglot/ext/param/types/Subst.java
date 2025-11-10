// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Subst.java

package polyglot.ext.param.types;

import java.io.Serializable;
import java.util.*;
import polyglot.types.*;

// Referenced classes of package polyglot.ext.param.types:
//            ParamTypeSystem, PClass

public interface Subst
    extends Serializable
{

    public abstract Iterator entries();

    public abstract ParamTypeSystem typeSystem();

    public abstract Map substitutions();

    public abstract Type substType(Type type);

    public abstract PClass substPClass(PClass pclass);

    public abstract FieldInstance substField(FieldInstance fieldinstance);

    public abstract MethodInstance substMethod(MethodInstance methodinstance);

    public abstract ConstructorInstance substConstructor(ConstructorInstance constructorinstance);

    public abstract List substTypeList(List list);

    public abstract List substMethodList(List list);

    public abstract List substConstructorList(List list);

    public abstract List substFieldList(List list);
}
