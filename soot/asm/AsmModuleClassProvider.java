// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsmModuleClassProvider.java

package soot.asm;

import java.io.IOException;
import java.io.InputStream;
import org.objectweb.asm.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

// Referenced classes of package soot.asm:
//            AsmClassSource

public class AsmModuleClassProvider
    implements ClassProvider
{

    public AsmModuleClassProvider()
    {
    }

    public ClassSource find(String cls)
    {
        int idx = cls.lastIndexOf(':') + 1;
        String clsFile = (new StringBuilder()).append(cls.substring(0, idx)).append(cls.substring(idx).replace('.', '/')).append(".class").toString();
        IFoundFile file = ModulePathSourceLocator.v().lookUpInModulePath(clsFile);
        return file != null ? new AsmClassSource(cls, file) : null;
    }

    public String getModuleName(FoundFile file)
    {
        String moduleName[];
        ClassVisitor visitor;
        moduleName = (new String[] {
            null
        });
        visitor = new ClassVisitor(moduleName) {

            public ModuleVisitor visitModule(String name, int access, String version)
            {
                moduleName[0] = name;
                return null;
            }

            final String val$moduleName[];
            final AsmModuleClassProvider this$0;

            
            {
                this.this$0 = AsmModuleClassProvider.this;
                moduleName = as;
                super(x0);
            }
        }
;
        InputStream d;
        Throwable throwable;
        d = file.inputStream();
        throwable = null;
        String s;
        try
        {
            (new ClassReader(d)).accept(visitor, 4);
            s = moduleName[0];
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(d != null)
            if(throwable != null)
                try
                {
                    d.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                d.close();
        file.close();
        return s;
        Exception exception;
        exception;
        if(d != null)
            if(throwable != null)
                try
                {
                    d.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                d.close();
        throw exception;
        IOException e;
        e;
        logger.debug(e.getMessage(), e);
        file.close();
        break MISSING_BLOCK_LABEL_173;
        Exception exception1;
        exception1;
        file.close();
        throw exception1;
        return null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/asm/AsmModuleClassProvider);

}
