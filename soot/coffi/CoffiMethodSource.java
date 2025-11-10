// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CoffiMethodSource.java

package soot.coffi;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jbco.Main;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.options.Options;

// Referenced classes of package soot.coffi:
//            CFG, Util, method_info, ClassFile

public class CoffiMethodSource
    implements MethodSource
{

    CoffiMethodSource(ClassFile coffiClass, method_info coffiMethod)
    {
        this.coffiClass = coffiClass;
        this.coffiMethod = coffiMethod;
    }

    public Body getBody(SootMethod m, String phaseName)
    {
        JimpleBody jb = Jimple.v().newBody(m);
        Map options = PhaseOptions.v().getPhaseOptions(phaseName);
        boolean useOriginalNames = PhaseOptions.getBoolean(options, "use-original-names");
        if(useOriginalNames)
            Util.v().setFaithfulNaming(true);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(m.getName()).append("] Constructing JimpleBody from coffi...").toString());
        if(m.isAbstract() || m.isNative() || m.isPhantom())
            return jb;
        if(Options.v().time())
            Timers.v().conversionTimer.start();
        if(coffiMethod.instructions == null)
        {
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("[").append(m.getName()).append("]     Parsing Coffi instructions...").toString());
            coffiClass.parseMethod(coffiMethod);
        }
        if(coffiMethod.cfg == null)
        {
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("[").append(m.getName()).append("]     Building Coffi CFG...").toString());
            new CFG(coffiMethod);
            if(Main.metrics)
                return null;
        }
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(m.getName()).append("]     Producing naive Jimple...").toString());
        boolean oldPhantomValue = Scene.v().getPhantomRefs();
        Scene.v().setPhantomRefs(true);
        coffiMethod.cfg.jimplify(coffiClass.constant_pool, coffiClass.this_class, coffiClass.bootstrap_methods_attribute, jb);
        Scene.v().setPhantomRefs(oldPhantomValue);
        if(Options.v().time())
            Timers.v().conversionTimer.end();
        coffiMethod.instructions = null;
        coffiMethod.cfg = null;
        coffiMethod.attributes = null;
        coffiMethod.code_attr = null;
        coffiMethod.jmethod = null;
        coffiMethod.instructionList = null;
        coffiMethod = null;
        coffiClass = null;
        PackManager.v().getPack("jb").apply(jb);
        return jb;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/CoffiMethodSource);
    public ClassFile coffiClass;
    public method_info coffiMethod;

}
