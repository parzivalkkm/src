// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleClassSource.java

package soot;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.javaToJimple.IInitialResolver;
import soot.jimple.JimpleMethodSource;
import soot.jimple.parser.JimpleAST;
import soot.jimple.parser.lexer.LexerException;
import soot.jimple.parser.parser.ParserException;
import soot.options.Options;

// Referenced classes of package soot:
//            ClassSource, SootMethod, IFoundFile, SootClass, 
//            SootResolver, RefType

public class JimpleClassSource extends ClassSource
{

    public JimpleClassSource(String className, IFoundFile foundFile)
    {
        super(className);
        if(foundFile == null)
        {
            throw new IllegalStateException("Error: The FoundFile must not be null.");
        } else
        {
            this.foundFile = foundFile;
            return;
        }
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sc)
    {
        InputStream classFile;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("resolving [from .jimple]: ").append(this.className).toString());
        classFile = null;
        soot.javaToJimple.IInitialResolver.Dependencies dependencies;
        Exception exception;
        try
        {
            classFile = foundFile.inputStream();
            JimpleAST jimpAST = new JimpleAST(classFile);
            jimpAST.getSkeleton(sc);
            JimpleMethodSource mtdSrc = new JimpleMethodSource(jimpAST);
            SootMethod sm;
            for(Iterator mtdIt = sc.methodIterator(); mtdIt.hasNext(); sm.setSource(mtdSrc))
                sm = (SootMethod)mtdIt.next();

            String outerClassName = null;
            if(!sc.hasOuterClass())
            {
                String className = sc.getName();
                if(className.contains("$"))
                {
                    if(className.contains("$-"))
                        outerClassName = className.substring(0, className.indexOf("$-"));
                    else
                        outerClassName = className.substring(0, className.lastIndexOf('$'));
                    sc.setOuterClass(SootResolver.v().makeClassRef(outerClassName));
                }
            }
            soot.javaToJimple.IInitialResolver.Dependencies deps = new soot.javaToJimple.IInitialResolver.Dependencies();
            String t;
            for(Iterator iterator = jimpAST.getCstPool().iterator(); iterator.hasNext(); deps.typesToSignature.add(RefType.v(t)))
                t = (String)iterator.next();

            if(outerClassName != null)
                deps.typesToSignature.add(RefType.v(outerClassName));
            dependencies = deps;
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Error: Failed to create JimpleAST from source input stream for class ").append(this.className).append(".").toString(), e);
        }
        catch(ParserException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Error: Failed when parsing class ").append(this.className).append(".").toString(), e);
        }
        catch(LexerException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Error: Failed when lexing class ").append(this.className).append(".").toString(), e);
        }
        try
        {
            if(classFile != null)
            {
                classFile.close();
                classFile = null;
            }
        }
        catch(IOException e)
        {
            throw new RuntimeException("Error: Failed to close source input stream.", e);
        }
        close();
        break MISSING_BLOCK_LABEL_320;
        exception;
        close();
        throw exception;
        return dependencies;
        Exception exception1;
        exception1;
        try
        {
            if(classFile != null)
            {
                classFile.close();
                classFile = null;
            }
        }
        catch(IOException e)
        {
            throw new RuntimeException("Error: Failed to close source input stream.", e);
        }
        close();
        break MISSING_BLOCK_LABEL_476;
        Exception exception2;
        exception2;
        close();
        throw exception2;
        throw exception1;
    }

    public void close()
    {
        if(foundFile != null)
        {
            foundFile.close();
            foundFile = null;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/JimpleClassSource);
    private IFoundFile foundFile;

}
