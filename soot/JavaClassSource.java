// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaClassSource.java

package soot;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import polyglot.ast.Node;
import soot.javaToJimple.IInitialResolver;
import soot.javaToJimple.InitialResolver;
import soot.options.Options;
import soot.toolkits.astmetrics.ComputeASTMetrics;

// Referenced classes of package soot:
//            ClassSource, JastAddInitialResolver, SourceLocator, SootClass

public class JavaClassSource extends ClassSource
{

    public JavaClassSource(String className, File fullPath)
    {
        super(className);
        this.fullPath = fullPath;
    }

    public JavaClassSource(String className)
    {
        this(className, null);
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sc)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("resolving [from .java]: ").append(className).toString());
        IInitialResolver resolver = ((IInitialResolver) (Options.v().polyglot() ? ((IInitialResolver) (InitialResolver.v())) : ((IInitialResolver) (JastAddInitialResolver.v()))));
        if(fullPath != null)
            resolver.formAst(fullPath.getPath(), SourceLocator.v().sourcePath(), className);
        soot.javaToJimple.IInitialResolver.Dependencies references = resolver.resolveFromJavaFile(sc);
        if(Options.v().ast_metrics())
        {
            Node ast = InitialResolver.v().getAst();
            if(ast == null)
            {
                logger.debug("No compatible AST available for AST metrics. Skipping. Try -polyglot option.");
            } else
            {
                ComputeASTMetrics metrics = new ComputeASTMetrics(ast);
                metrics.apply();
            }
        }
        return references;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/JavaClassSource);
    private final File fullPath;

}
