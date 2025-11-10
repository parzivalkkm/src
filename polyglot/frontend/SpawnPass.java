// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpawnPass.java

package polyglot.frontend;

import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.frontend:
//            AbstractPass, Job, Pass

public class SpawnPass extends AbstractPass
{

    public SpawnPass(Pass.ID id, Job job, Pass.ID begin, Pass.ID end)
    {
        super(id);
        this.job = job;
        this.begin = begin;
        this.end = end;
    }

    public boolean run()
    {
        if(job.ast() == null)
        {
            throw new InternalCompilerError("Null AST.");
        } else
        {
            Job j = job.spawn(job.context(), job.ast(), begin, end);
            return j.status();
        }
    }

    Job job;
    Pass.ID begin;
    Pass.ID end;
}
