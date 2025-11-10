// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BarrierPass.java

package polyglot.frontend;

import polyglot.main.Report;

// Referenced classes of package polyglot.frontend:
//            AbstractPass, Job, SourceJob, Pass

public class BarrierPass extends AbstractPass
{

    public BarrierPass(Pass.ID id, Job job)
    {
        super(id);
        this.job = job;
    }

    public boolean run()
    {
        if(Report.should_report("frontend", 1))
            Report.report(1, job + " at barrier " + id);
        if(Report.should_report("frontend", 2))
            Report.report(2, "dependencies of " + job.sourceJob() + " = " + job.sourceJob().dependencies());
        return true;
    }

    Job job;
}
