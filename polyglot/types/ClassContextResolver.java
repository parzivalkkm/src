// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassContextResolver.java

package polyglot.types;

import java.util.Collection;
import polyglot.main.Report;
import polyglot.util.*;

// Referenced classes of package polyglot.types:
//            ClassResolver, NoClassException, SemanticException, TypeSystem, 
//            ClassType, Named

public class ClassContextResolver extends ClassResolver
{

    public ClassContextResolver(TypeSystem ts, ClassType type)
    {
        this.ts = ts;
        this.type = type;
    }

    public String toString()
    {
        return "(class-context " + type + ")";
    }

    public Named find(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 2))
            Report.report(2, "Looking for " + name + " in " + this);
        if(!StringUtil.isNameShort(name))
            throw new InternalCompilerError("Cannot lookup qualified name " + name);
        ClassType inner = ts.findMemberClass(type, name);
        if(inner != null)
        {
            if(Report.should_report(TOPICS, 2))
                Report.report(2, "Found member class " + inner);
            return inner;
        } else
        {
            throw new NoClassException(name, type);
        }
    }

    public ClassType classType()
    {
        return type;
    }

    TypeSystem ts;
    ClassType type;
    private static final Collection TOPICS = CollectionUtil.list("types", "resolver");

}
