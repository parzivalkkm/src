// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timers.java

package soot;

import java.text.DecimalFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.options.Options;

// Referenced classes of package soot:
//            Timer, G, Singletons

public class Timers
{

    public Timers(Singletons.Global g)
    {
        copiesTimer = new Timer("copies");
        defsTimer = new Timer("defs");
        usesTimer = new Timer("uses");
        liveTimer = new Timer("live");
        splitTimer = new Timer("split");
        packTimer = new Timer("pack");
        cleanup1Timer = new Timer("cleanup1");
        cleanup2Timer = new Timer("cleanup2");
        conversionTimer = new Timer("conversion");
        cleanupAlgorithmTimer = new Timer("cleanupAlgorithm");
        graphTimer = new Timer("graphTimer");
        assignTimer = new Timer("assignTimer");
        resolveTimer = new Timer("resolveTimer");
        totalTimer = new Timer("totalTimer");
        splitPhase1Timer = new Timer("splitPhase1");
        splitPhase2Timer = new Timer("splitPhase2");
        usePhase1Timer = new Timer("usePhase1");
        usePhase2Timer = new Timer("usePhase2");
        usePhase3Timer = new Timer("usePhase3");
        defsSetupTimer = new Timer("defsSetup");
        defsAnalysisTimer = new Timer("defsAnalysis");
        defsPostTimer = new Timer("defsPost");
        liveSetupTimer = new Timer("liveSetup");
        liveAnalysisTimer = new Timer("liveAnalysis");
        livePostTimer = new Timer("livePost");
        aggregationTimer = new Timer("aggregation");
        grimpAggregationTimer = new Timer("grimpAggregation");
        deadCodeTimer = new Timer("deadCode");
        propagatorTimer = new Timer("propagator");
        buildJasminTimer = new Timer("buildjasmin");
        assembleJasminTimer = new Timer("assembling jasmin");
        resolverTimer = new Timer("resolver");
        fieldTimer = new Timer();
        methodTimer = new Timer();
        attributeTimer = new Timer();
        locatorTimer = new Timer();
        readTimer = new Timer();
        orderComputation = new Timer("orderComputation");
    }

    public static Timers v()
    {
        return G.v().soot_Timers();
    }

    public void printProfilingInformation()
    {
        long totalTime = totalTimer.getTime();
        logger.debug("Time measurements");
        logger.debug((new StringBuilder()).append("      Building graphs: ").append(toTimeString(graphTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("  Computing LocalDefs: ").append(toTimeString(defsTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("  Computing LocalUses: ").append(toTimeString(usesTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("     Cleaning up code: ").append(toTimeString(cleanupAlgorithmTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("Computing LocalCopies: ").append(toTimeString(copiesTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append(" Computing LiveLocals: ").append(toTimeString(liveTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("Coading coffi structs: ").append(toTimeString(resolveTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("       Resolving classfiles: ").append(toTimeString(resolverTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append(" Bytecode -> jimple (naive): ").append(toTimeString(conversionTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("        Splitting variables: ").append(toTimeString(splitTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("            Assigning types: ").append(toTimeString(assignTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("  Propagating copies & csts: ").append(toTimeString(propagatorTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("      Eliminating dead code: ").append(toTimeString(deadCodeTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("                Aggregation: ").append(toTimeString(aggregationTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("            Coloring locals: ").append(toTimeString(packTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("     Generating jasmin code: ").append(toTimeString(buildJasminTimer, totalTime)).toString());
        logger.debug((new StringBuilder()).append("          .jasmin -> .class: ").append(toTimeString(assembleJasminTimer, totalTime)).toString());
        float timeInSecs = (float)totalTime / 1000F;
        logger.debug((new StringBuilder()).append("totalTime:").append(toTimeString(totalTimer, totalTime)).toString());
        if(Options.v().subtract_gc())
        {
            logger.debug("Garbage collection was subtracted from these numbers.");
            logger.debug((new StringBuilder()).append("           forcedGC:").append(toTimeString(G.v().Timer_forcedGarbageCollectionTimer, totalTime)).toString());
        }
        logger.debug((new StringBuilder()).append("stmtCount: ").append(stmtCount).append("(").append(toFormattedString((float)stmtCount / timeInSecs)).append(" stmt/s)").toString());
        logger.debug((new StringBuilder()).append("totalFlowNodes: ").append(totalFlowNodes).append(" totalFlowComputations: ").append(totalFlowComputations).append(" avg: ").append(truncatedOf((double)totalFlowComputations / (double)totalFlowNodes, 2)).toString());
    }

    private String toTimeString(Timer timer, long totalTime)
    {
        DecimalFormat format = new DecimalFormat("00.0");
        DecimalFormat percFormat = new DecimalFormat("00.0");
        long time = timer.getTime();
        String timeString = format.format((double)time / 1000D);
        return (new StringBuilder()).append(timeString).append("s (").append(percFormat.format(((double)time * 100D) / (double)totalTime)).append("%)").toString();
    }

    private String toFormattedString(double value)
    {
        return paddedLeftOf((new Double(truncatedOf(value, 2))).toString(), 5);
    }

    public double truncatedOf(double d, int numDigits)
    {
        double multiplier = 1.0D;
        for(int i = 0; i < numDigits; i++)
            multiplier *= 10D;

        return (double)(long)(d * multiplier) / multiplier;
    }

    public String paddedLeftOf(String s, int length)
    {
        if(s.length() >= length)
            return s;
        int diff = length - s.length();
        char padding[] = new char[diff];
        for(int i = 0; i < diff; i++)
            padding[i] = ' ';

        return (new StringBuilder()).append(new String(padding)).append(s).toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/Timers);
    public int totalFlowNodes;
    public int totalFlowComputations;
    public Timer copiesTimer;
    public Timer defsTimer;
    public Timer usesTimer;
    public Timer liveTimer;
    public Timer splitTimer;
    public Timer packTimer;
    public Timer cleanup1Timer;
    public Timer cleanup2Timer;
    public Timer conversionTimer;
    public Timer cleanupAlgorithmTimer;
    public Timer graphTimer;
    public Timer assignTimer;
    public Timer resolveTimer;
    public Timer totalTimer;
    public Timer splitPhase1Timer;
    public Timer splitPhase2Timer;
    public Timer usePhase1Timer;
    public Timer usePhase2Timer;
    public Timer usePhase3Timer;
    public Timer defsSetupTimer;
    public Timer defsAnalysisTimer;
    public Timer defsPostTimer;
    public Timer liveSetupTimer;
    public Timer liveAnalysisTimer;
    public Timer livePostTimer;
    public Timer aggregationTimer;
    public Timer grimpAggregationTimer;
    public Timer deadCodeTimer;
    public Timer propagatorTimer;
    public Timer buildJasminTimer;
    public Timer assembleJasminTimer;
    public Timer resolverTimer;
    public int conversionLocalCount;
    public int cleanup1LocalCount;
    public int splitLocalCount;
    public int assignLocalCount;
    public int packLocalCount;
    public int cleanup2LocalCount;
    public int conversionStmtCount;
    public int cleanup1StmtCount;
    public int splitStmtCount;
    public int assignStmtCount;
    public int packStmtCount;
    public int cleanup2StmtCount;
    public long stmtCount;
    public Timer fieldTimer;
    public Timer methodTimer;
    public Timer attributeTimer;
    public Timer locatorTimer;
    public Timer readTimer;
    public Timer orderComputation;

}
