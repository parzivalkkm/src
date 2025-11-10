// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerJob.java

package polyglot.frontend;

import java.util.List;
import polyglot.ast.Node;
import polyglot.types.Context;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.frontend:
//            Job, Pass, ExtensionInfo, JobExt, 
//            SourceJob

public class InnerJob extends Job
{

    public InnerJob(ExtensionInfo lang, JobExt ext, Node ast, Context context, Job outer, Pass.ID begin, Pass.ID end)
    {
        super(lang, ext, ast);
        this.context = context;
        this.outer = outer;
        this.begin = begin;
        this.end = end;
        if(ast == null)
            throw new InternalCompilerError("Null ast");
        if(outer == null)
            throw new InternalCompilerError("Null outer job");
        else
            return;
    }

    public String toString()
    {
        String name = "inner-job[" + begin + ".." + end + "](code=" + context.currentCode() + " class=" + context.currentClass() + ") [" + status() + "]";
        return name + " (" + (isRunning() ? "running " : "before ") + nextPass() + ")" + " <<< passes = " + passes + " >>>";
    }

    public List getPasses()
    {
        List l = lang.passes(this, begin, end);
        for(int i = 0; i < l.size(); i++)
        {
            Pass pass = (Pass)l.get(i);
            if(pass.id() == begin)
                nextPass = i;
            if(i == l.size() - 1 && pass.id() != end)
                throw new InternalCompilerError("ExtensionInfo.passes returned incorrect list: " + l);
        }

        return l;
    }

    public Context context()
    {
        return context;
    }

    public SourceJob sourceJob()
    {
        return outer.sourceJob();
    }

    protected Job outer;
    protected Context context;
    protected Pass.ID begin;
    protected Pass.ID end;
}
