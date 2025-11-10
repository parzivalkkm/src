// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamTypeSystem.java

package polyglot.ext.param.types;

import java.util.List;
import java.util.Map;
import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.param.types:
//            MuPClass, PClass, Subst

public interface ParamTypeSystem
    extends TypeSystem
{

    public abstract MuPClass mutablePClass(Position position);

    public abstract ClassType instantiate(Position position, PClass pclass, List list)
        throws SemanticException;

    public abstract Type subst(Type type, Map map);

    public abstract Type subst(Type type, Map map, Map map1);

    public abstract Subst subst(Map map, Map map1);
}
