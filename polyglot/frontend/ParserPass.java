// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserPass.java

package polyglot.frontend;

import java.io.IOException;
import polyglot.main.Report;
import polyglot.util.ErrorQueue;

// Referenced classes of package polyglot.frontend:
//            AbstractPass, FileSource, Compiler, Job, 
//            ExtensionInfo, Parser, Pass

public class ParserPass extends AbstractPass
{

    public ParserPass(Pass.ID id, Compiler compiler, Job job)
    {
        super(id);
        this.compiler = compiler;
        this.job = job;
    }

    public boolean run()
    {
        ErrorQueue eq;
        FileSource source;
        eq = compiler.errorQueue();
        source = (FileSource)job.source();
        java.io.Reader reader = source.open();
        Parser p = compiler.sourceExtension().parser(reader, source, eq);
        if(Report.should_report("frontend", 2))
            Report.report(2, "Using parser " + p);
        polyglot.ast.Node ast = p.parse();
        source.close();
        if(ast == null)
            break MISSING_BLOCK_LABEL_103;
        job.ast(ast);
        return true;
        return false;
        IOException e;
        e;
        eq.enqueue(2, e.getMessage());
        return false;
    }

    public String toString()
    {
        return id + "(" + job.source() + ")";
    }

    Job job;
    Compiler compiler;
}
