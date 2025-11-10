// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaToJimple.java

package soot.javaToJimple;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import polyglot.ast.Node;
import polyglot.frontend.Compiler;
import polyglot.frontend.FileSource;
import polyglot.frontend.Job;
import polyglot.frontend.Pass;
import polyglot.frontend.SourceJob;
import polyglot.frontend.SourceLoader;
import polyglot.frontend.VisitorPass;
import polyglot.main.Options;
import soot.CompilationDeathException;
import soot.javaToJimple.jj.ExtensionInfo;

// Referenced classes of package soot.javaToJimple:
//            CastInsertionVisitor, StrictFPPropagator, AnonConstructorFinder, SaveASTVisitor

public class JavaToJimple
{

    public JavaToJimple()
    {
    }

    public polyglot.frontend.ExtensionInfo initExtInfo(String fileName, List sourceLocations)
    {
        Set source = new HashSet();
        polyglot.frontend.ExtensionInfo extInfo = new ExtensionInfo() {

            public List passes(Job job)
            {
                List passes = super.passes(job);
                beforePass(passes, Pass.EXIT_CHECK, new VisitorPass(JavaToJimple.CAST_INSERTION, job, new CastInsertionVisitor(job, ts, nf)));
                beforePass(passes, Pass.EXIT_CHECK, new VisitorPass(JavaToJimple.STRICTFP_PROP, job, new StrictFPPropagator(false)));
                beforePass(passes, Pass.EXIT_CHECK, new VisitorPass(JavaToJimple.ANON_CONSTR_FINDER, job, new AnonConstructorFinder(job, ts, nf)));
                afterPass(passes, Pass.PRE_OUTPUT_ALL, new SaveASTVisitor(JavaToJimple.SAVE_AST, job, this));
                removePass(passes, Pass.OUTPUT);
                return passes;
            }

            final JavaToJimple this$0;

            
            {
                this.this$0 = JavaToJimple.this;
                super();
            }
        }
;
        Options options = extInfo.getOptions();
        options.assertions = true;
        options.source_path = new LinkedList();
        Object next;
        for(Iterator it = sourceLocations.iterator(); it.hasNext(); options.source_path.add(new File(next.toString())))
            next = it.next();

        options.source_ext = (new String[] {
            "java"
        });
        options.serialize_type_info = false;
        source.add(fileName);
        options.source_path.add((new File(fileName)).getParentFile());
        Options.global = options;
        return extInfo;
    }

    public Node compile(Compiler compiler, String fileName, polyglot.frontend.ExtensionInfo extInfo)
    {
        SourceLoader source_loader = compiler.sourceExtension().sourceLoader();
        try
        {
            FileSource source = new FileSource(new File(fileName));
            SourceJob job = null;
            if(compiler.sourceExtension() instanceof ExtensionInfo)
            {
                ExtensionInfo jjInfo = (ExtensionInfo)compiler.sourceExtension();
                if(jjInfo.sourceJobMap() != null)
                    job = (SourceJob)jjInfo.sourceJobMap().get(source);
            }
            if(job == null)
                job = compiler.sourceExtension().addJob(source);
            boolean result = false;
            result = compiler.sourceExtension().runToCompletion();
            if(!result)
            {
                throw new CompilationDeathException(0, "Could not compile");
            } else
            {
                Node node = job.ast();
                return node;
            }
        }
        catch(IOException e)
        {
            return null;
        }
    }

    public static final polyglot.frontend.Pass.ID CAST_INSERTION = new polyglot.frontend.Pass.ID("cast-insertion");
    public static final polyglot.frontend.Pass.ID STRICTFP_PROP = new polyglot.frontend.Pass.ID("strictfp-prop");
    public static final polyglot.frontend.Pass.ID ANON_CONSTR_FINDER = new polyglot.frontend.Pass.ID("anon-constr-finder");
    public static final polyglot.frontend.Pass.ID SAVE_AST = new polyglot.frontend.Pass.ID("save-ast");

}
