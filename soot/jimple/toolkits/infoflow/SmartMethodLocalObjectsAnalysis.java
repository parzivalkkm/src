// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmartMethodLocalObjectsAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            CachedEquivalentValue, SmartMethodInfoFlowAnalysis, InfoFlowAnalysis, CallLocalityContext

public class SmartMethodLocalObjectsAnalysis
{

    public SmartMethodLocalObjectsAnalysis(SootMethod method, InfoFlowAnalysis dfa)
    {
        this.method = method;
        this.dfa = dfa;
        smdfa = dfa.getMethodInfoFlowAnalysis(method);
        printMessages = dfa.printDebug();
        counter++;
    }

    public SmartMethodLocalObjectsAnalysis(UnitGraph g, InfoFlowAnalysis dfa)
    {
        this(g.getBody().getMethod(), dfa);
    }

    public Value getThisLocal()
    {
        return smdfa.getThisLocal();
    }

    public boolean isObjectLocal(Value local, CallLocalityContext context)
    {
label0:
        {
            EquivalentValue localEqVal;
            if(local instanceof InstanceFieldRef)
                localEqVal = InfoFlowAnalysis.getNodeForFieldRef(method, ((FieldRef)local).getField());
            else
                localEqVal = new CachedEquivalentValue(local);
            List sources = smdfa.sourcesOf(localEqVal);
            Iterator sourcesIt = sources.iterator();
            EquivalentValue source;
label1:
            do
            {
                do
                {
                    if(!sourcesIt.hasNext())
                        break label0;
                    source = (EquivalentValue)sourcesIt.next();
                    if(!(source.getValue() instanceof Ref))
                        continue label1;
                } while(context.isFieldLocal(source));
                if(printMessages)
                    logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is SHARED in ").append(method).append(" ").toString());
                return false;
            } while(!(source.getValue() instanceof Constant));
            if(printMessages)
                logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is SHARED in ").append(method).append(" ").toString());
            return false;
        }
        if(printMessages)
            logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is LOCAL in ").append(method).append(" ").toString());
        return true;
    }

    public static boolean isObjectLocal(InfoFlowAnalysis dfa, SootMethod method, CallLocalityContext context, Value local)
    {
        SmartMethodInfoFlowAnalysis smdfa = dfa.getMethodInfoFlowAnalysis(method);
        EquivalentValue localEqVal;
        if(local instanceof InstanceFieldRef)
            localEqVal = InfoFlowAnalysis.getNodeForFieldRef(method, ((FieldRef)local).getField());
        else
            localEqVal = new CachedEquivalentValue(local);
        List sources = smdfa.sourcesOf(localEqVal);
        for(Iterator sourcesIt = sources.iterator(); sourcesIt.hasNext();)
        {
            EquivalentValue source = (EquivalentValue)sourcesIt.next();
            if((source.getValue() instanceof Ref) && !context.isFieldLocal(source))
            {
                if(printMessages)
                    logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is LOCAL in ").append(method).append(" ").toString());
                return false;
            }
        }

        if(printMessages)
            logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is SHARED in ").append(method).append(" ").toString());
        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/SmartMethodLocalObjectsAnalysis);
    public static int counter = 0;
    static boolean printMessages;
    SootMethod method;
    InfoFlowAnalysis dfa;
    SmartMethodInfoFlowAnalysis smdfa;

}
