// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamTypeSystem_c.java

package polyglot.ext.param.types;

import java.util.*;
import polyglot.ext.jl.types.TypeSystem_c;
import polyglot.types.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.param.types:
//            MuPClass_c, Subst_c, ParamTypeSystem, PClass, 
//            Subst, MuPClass

public abstract class ParamTypeSystem_c extends TypeSystem_c
    implements ParamTypeSystem
{

    public ParamTypeSystem_c()
    {
    }

    public MuPClass mutablePClass(Position pos)
    {
        return new MuPClass_c(this, pos);
    }

    public ClassType instantiate(Position pos, PClass base, List actuals)
        throws SemanticException
    {
        checkInstantiation(pos, base, actuals);
        return uncheckedInstantiate(pos, base, actuals);
    }

    protected void checkInstantiation(Position pos, PClass base, List actuals)
        throws SemanticException
    {
        if(base.formals().size() != actuals.size())
            throw new SemanticException("Wrong number of actual parameters for instantiation of \"" + base + "\".", pos);
        else
            return;
    }

    protected ClassType uncheckedInstantiate(Position pos, PClass base, List actuals)
    {
        Map substMap = new HashMap();
        Iterator i = base.formals().iterator();
        Iterator j;
        Object formal;
        Object actual;
        for(j = actuals.iterator(); i.hasNext() && j.hasNext(); substMap.put(formal, actual))
        {
            formal = i.next();
            actual = j.next();
        }

        if(i.hasNext() || j.hasNext())
            throw new InternalCompilerError("Wrong number of actual parameters for instantiation of \"" + base + "\".", pos);
        Type inst = subst(base.clazz(), substMap, new HashMap());
        if(!inst.isClass())
            throw new InternalCompilerError("Instantiating a PClass produced something other than a ClassType.", pos);
        else
            return inst.toClass();
    }

    public Type subst(Type t, Map substMap)
    {
        return subst(t, substMap, ((Map) (new HashMap())));
    }

    public Type subst(Type t, Map substMap, Map cache)
    {
        return subst(substMap, cache).substType(t);
    }

    public Subst subst(Map substMap, Map cache)
    {
        return new Subst_c(this, substMap, cache);
    }
}
