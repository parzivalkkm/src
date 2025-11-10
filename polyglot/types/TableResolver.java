// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableResolver.java

package polyglot.types;

import java.util.*;
import polyglot.main.Report;
import polyglot.util.CollectionUtil;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.types:
//            ClassResolver, Named, Importable, NoClassException, 
//            TopLevelResolver, SemanticException, Package

public class TableResolver extends ClassResolver
    implements TopLevelResolver
{

    public TableResolver()
    {
        table = new HashMap();
    }

    public void addNamed(Named type)
    {
        addNamed(type.name(), type);
    }

    public void addNamed(String name, Named type)
    {
        if(name == null || type == null)
            throw new InternalCompilerError("Bad insertion into TableResolver");
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "TableCR.addNamed(" + name + ", " + type + ")");
        table.put(name, type);
    }

    public boolean packageExists(String name)
    {
        for(Iterator i = table.entrySet().iterator(); i.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)i.next();
            Named type = (Named)e.getValue();
            if(type instanceof Importable)
            {
                Importable im = (Importable)type;
                if(im.package_() != null && im.package_().fullName().startsWith(name))
                    return true;
            }
        }

        return false;
    }

    public Named find(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "TableCR.find(" + name + ")");
        Named n = (Named)table.get(name);
        if(n != null)
            return n;
        else
            throw new NoClassException(name);
    }

    public String toString()
    {
        return "(table " + table + ")";
    }

    protected Map table;
    private static final Collection TOPICS = CollectionUtil.list("types", "resolver");

}
