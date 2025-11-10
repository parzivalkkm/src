// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceJob.java

package polyglot.frontend;

import java.util.*;
import polyglot.ast.Node;

// Referenced classes of package polyglot.frontend:
//            Job, ExtensionInfo, Source, JobExt

public class SourceJob extends Job
{

    public SourceJob(ExtensionInfo lang, JobExt ext, Source source, Node ast)
    {
        super(lang, ext, ast);
        this.source = source;
        dependencies = new HashSet();
        dependents = new HashSet();
    }

    public Set dependencies()
    {
        return dependencies;
    }

    public Set dependents()
    {
        return dependents;
    }

    public void addDependent(Source s)
    {
        if(s != source())
            dependents.add(s);
    }

    public void addDependency(Source s)
    {
        if(s != source())
            dependencies.add(s);
    }

    public List getPasses()
    {
        return lang.passes(this);
    }

    public Source source()
    {
        return source;
    }

    public SourceJob sourceJob()
    {
        return this;
    }

    public String toString()
    {
        return source.toString() + " (" + (completed() ? "done" : (isRunning() ? "running " : "before ") + nextPass()) + ")";
    }

    protected Source source;
    protected Set dependencies;
    protected Set dependents;
}
