// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SaveASTVisitor.java

package soot.javaToJimple;

import java.util.HashMap;
import polyglot.frontend.AbstractPass;
import polyglot.frontend.Job;
import polyglot.frontend.Pass;
import soot.javaToJimple.jj.ExtensionInfo;

public class SaveASTVisitor extends AbstractPass
{

    public SaveASTVisitor(polyglot.frontend.Pass.ID id, Job job, polyglot.frontend.ExtensionInfo extInfo)
    {
        super(id);
        this.job = job;
        this.extInfo = extInfo;
    }

    public boolean run()
    {
        if(extInfo instanceof ExtensionInfo)
        {
            ExtensionInfo jjInfo = (ExtensionInfo)extInfo;
            if(jjInfo.sourceJobMap() == null)
                jjInfo.sourceJobMap(new HashMap());
            jjInfo.sourceJobMap().put(job.source(), job);
            return true;
        } else
        {
            return false;
        }
    }

    private Job job;
    private polyglot.frontend.ExtensionInfo extInfo;
}
