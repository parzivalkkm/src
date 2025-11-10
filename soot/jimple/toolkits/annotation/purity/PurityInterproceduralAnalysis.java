// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityInterproceduralAnalysis.java

package soot.jimple.toolkits.annotation.purity;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.options.PurityOptions;
import soot.tagkit.GenericAttribute;
import soot.tagkit.StringTag;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.dot.DotGraph;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            AbstractInterproceduralAnalysis, PurityIntraproceduralAnalysis, PurityGraphBox, PurityGraph, 
//            SootMethodFilter

public class PurityInterproceduralAnalysis extends AbstractInterproceduralAnalysis
{
    private static class Filter
        implements SootMethodFilter
    {

        public boolean want(SootMethod method)
        {
            String c = method.getDeclaringClass().toString();
            String m = method.getName();
            String as[][] = PurityInterproceduralAnalysis.pureMethods;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String element[] = as[j];
                if(m.equals(element[1]) && c.startsWith(element[0]))
                    return false;
            }

            as = PurityInterproceduralAnalysis.impureMethods;
            i = as.length;
            for(int k = 0; k < i; k++)
            {
                String element[] = as[k];
                if(m.equals(element[1]) && c.startsWith(element[0]))
                    return false;
            }

            as = PurityInterproceduralAnalysis.alterMethods;
            i = as.length;
            for(int l = 0; l < i; l++)
            {
                String element[] = as[l];
                if(m.equals(element[1]) && c.startsWith(element[0]))
                    return false;
            }

            return true;
        }

        private Filter()
        {
        }

    }


    PurityInterproceduralAnalysis(CallGraph cg, Iterator heads, PurityOptions opts)
    {
        super(cg, new Filter(), heads, opts.dump_cg());
        if(opts.dump_cg())
        {
            logger.debug("[AM] Dumping empty .dot call-graph");
            drawAsOneDot("EmptyCallGraph");
        }
        Date start = new Date();
        logger.debug("[AM] Analysis began");
        doAnalysis(opts.verbose());
        logger.debug("[AM] Analysis finished");
        Date finish = new Date();
        long runtime = finish.getTime() - start.getTime();
        logger.debug((new StringBuilder()).append("[AM] run time: ").append((double)runtime / 1000D).append(" s").toString());
        if(opts.dump_cg())
        {
            logger.debug("[AM] Dumping annotated .dot call-graph");
            drawAsOneDot("CallGraph");
        }
        if(opts.dump_summaries())
        {
            logger.debug("[AM] Dumping .dot summaries of analysed methods");
            drawAsManyDot("Summary_", false);
        }
        if(opts.dump_intra())
        {
            logger.debug("[AM] Dumping .dot full intra-procedural method analyses");
            PurityIntraproceduralAnalysis r;
            for(Iterator it = getAnalysedMethods(); it.hasNext(); r.copyResult(new PurityGraphBox()))
            {
                SootMethod method = (SootMethod)it.next();
                if(opts.verbose())
                    logger.debug((new StringBuilder()).append("  |- ").append(method).toString());
                soot.toolkits.graph.ExceptionalUnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(method.retrieveActiveBody());
                r = new PurityIntraproceduralAnalysis(graph, this);
                r.drawAsOneDot("Intra_", method.toString());
            }

        }
        logger.debug("[AM] Annotate methods. ");
        for(Iterator it = getAnalysedMethods(); it.hasNext();)
        {
            SootMethod m = (SootMethod)it.next();
            PurityGraphBox b = (PurityGraphBox)getSummaryFor(m);
            boolean isPure = m.toString().contains("<init>") ? b.g.isPureConstructor() : b.g.isPure();
            m.addTag(new StringTag((new StringBuilder()).append("purity: ").append(isPure ? "pure" : "impure").toString()));
            if(isPure && opts.annotate())
                m.addTag(new GenericAttribute("Pure", new byte[0]));
            if(opts.print())
                logger.debug((new StringBuilder()).append("  |- method ").append(m.toString()).append(" is ").append(isPure ? "pure" : "impure").toString());
            if(!m.isStatic())
            {
                String s;
                switch(b.g.thisStatus())
                {
                case 0: // '\0'
                    s = "read/write";
                    break;

                case 1: // '\001'
                    s = "read-only";
                    break;

                case 2: // '\002'
                    s = "Safe";
                    break;

                default:
                    s = "unknown";
                    break;
                }
                m.addTag(new StringTag((new StringBuilder()).append("this: ").append(s).toString()));
                if(opts.print())
                    logger.debug((new StringBuilder()).append("  |   |- this is ").append(s).toString());
            }
            int i = 0;
            Iterator iterator = m.getParameterTypes().iterator();
            while(iterator.hasNext()) 
            {
                Type t = (Type)iterator.next();
                if(t instanceof RefLikeType)
                {
                    String s;
                    switch(b.g.paramStatus(i))
                    {
                    case 0: // '\0'
                        s = "read/write";
                        break;

                    case 1: // '\001'
                        s = "read-only";
                        break;

                    case 2: // '\002'
                        s = "safe";
                        break;

                    default:
                        s = "unknown";
                        break;
                    }
                    m.addTag(new StringTag((new StringBuilder()).append("param").append(i).append(": ").append(s).toString()));
                    if(opts.print())
                        logger.debug((new StringBuilder()).append("  |   |- param ").append(i).append(" is ").append(s).toString());
                }
                i++;
            }
        }

    }

    protected PurityGraphBox newInitialSummary()
    {
        return new PurityGraphBox();
    }

    protected void merge(PurityGraphBox in1, PurityGraphBox in2, PurityGraphBox out)
    {
        if(out != in1)
            out.g = new PurityGraph(in1.g);
        out.g.union(in2.g);
    }

    protected void copy(PurityGraphBox source, PurityGraphBox dest)
    {
        dest.g = new PurityGraph(source.g);
    }

    protected void analyseMethod(SootMethod method, PurityGraphBox dst)
    {
        (new PurityIntraproceduralAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(method.retrieveActiveBody()), this)).copyResult(dst);
    }

    protected PurityGraphBox summaryOfUnanalysedMethod(SootMethod method)
    {
        PurityGraphBox b = new PurityGraphBox();
        String c = method.getDeclaringClass().toString();
        String m = method.getName();
        b.g = PurityGraph.conservativeGraph(method, true);
        String as[][] = pureMethods;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String element[] = as[j];
            if(m.equals(element[1]) && c.startsWith(element[0]))
                b.g = PurityGraph.freshGraph(method);
        }

        as = alterMethods;
        i = as.length;
        for(int k = 0; k < i; k++)
        {
            String element[] = as[k];
            if(m.equals(element[1]) && c.startsWith(element[0]))
                b.g = PurityGraph.conservativeGraph(method, false);
        }

        return b;
    }

    protected void applySummary(PurityGraphBox src, Stmt stmt, PurityGraphBox summary, PurityGraphBox dst)
    {
        Local ret = null;
        if(stmt instanceof AssignStmt)
        {
            Local v = (Local)((AssignStmt)stmt).getLeftOp();
            if(v.getType() instanceof RefLikeType)
                ret = v;
        }
        Local obj = null;
        InvokeExpr e = stmt.getInvokeExpr();
        if(!(e instanceof StaticInvokeExpr))
            obj = (Local)((InstanceInvokeExpr)e).getBase();
        PurityGraph g = new PurityGraph(src.g);
        g.methodCall(summary.g, obj, e.getArgs(), ret);
        dst.g = g;
    }

    protected void fillDotGraph(String prefix, PurityGraphBox o, DotGraph out)
    {
        o.g.fillDotGraph(prefix, out);
    }

    protected volatile void fillDotGraph(String s, Object obj, DotGraph dotgraph)
    {
        fillDotGraph(s, (PurityGraphBox)obj, dotgraph);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((PurityGraphBox)obj, (PurityGraphBox)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((PurityGraphBox)obj, (PurityGraphBox)obj1, (PurityGraphBox)obj2);
    }

    protected volatile void applySummary(Object obj, Stmt stmt, Object obj1, Object obj2)
    {
        applySummary((PurityGraphBox)obj, stmt, (PurityGraphBox)obj1, (PurityGraphBox)obj2);
    }

    protected volatile void analyseMethod(SootMethod sootmethod, Object obj)
    {
        analyseMethod(sootmethod, (PurityGraphBox)obj);
    }

    protected volatile Object summaryOfUnanalysedMethod(SootMethod sootmethod)
    {
        return summaryOfUnanalysedMethod(sootmethod);
    }

    protected volatile Object newInitialSummary()
    {
        return newInitialSummary();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/purity/PurityInterproceduralAnalysis);
    private static final String pureMethods[][] = {
        {
            "java.lang.", "valueOf"
        }, {
            "java.", "equals"
        }, {
            "javax.", "equals"
        }, {
            "sun.", "equals"
        }, {
            "java.", "compare"
        }, {
            "javax.", "compare"
        }, {
            "sun.", "compare"
        }, {
            "java.", "getClass"
        }, {
            "javax.", "getClass"
        }, {
            "sun.", "getClass"
        }, {
            "java.", "hashCode"
        }, {
            "javax.", "hashCode"
        }, {
            "sun.", "hashCode"
        }, {
            "java.", "toString"
        }, {
            "javax.", "toString"
        }, {
            "sun.", "toString"
        }, {
            "java.", "valueOf"
        }, {
            "javax.", "valueOf"
        }, {
            "sun.", "valueOf"
        }, {
            "java.", "compareTo"
        }, {
            "javax.", "compareTo"
        }, {
            "sun.", "compareTo"
        }, {
            "java.lang.System", "identityHashCode"
        }, {
            "java.", "<clinit>"
        }, {
            "javax.", "<clinit>"
        }, {
            "sun.", "<clinit>"
        }, {
            "java.lang.Math", "abs"
        }, {
            "java.lang.Math", "acos"
        }, {
            "java.lang.Math", "asin"
        }, {
            "java.lang.Math", "atan"
        }, {
            "java.lang.Math", "atan2"
        }, {
            "java.lang.Math", "ceil"
        }, {
            "java.lang.Math", "cos"
        }, {
            "java.lang.Math", "exp"
        }, {
            "java.lang.Math", "floor"
        }, {
            "java.lang.Math", "IEEEremainder"
        }, {
            "java.lang.Math", "log"
        }, {
            "java.lang.Math", "max"
        }, {
            "java.lang.Math", "min"
        }, {
            "java.lang.Math", "pow"
        }, {
            "java.lang.Math", "rint"
        }, {
            "java.lang.Math", "round"
        }, {
            "java.lang.Math", "sin"
        }, {
            "java.lang.Math", "sqrt"
        }, {
            "java.lang.Math", "tan"
        }, {
            "java.lang.Throwable", "<init>"
        }, {
            "java.lang.StringIndexOutOfBoundsException", "<init>"
        }
    };
    private static final String impureMethods[][] = {
        {
            "java.io.", "<init>"
        }, {
            "java.io.", "close"
        }, {
            "java.io.", "read"
        }, {
            "java.io.", "write"
        }, {
            "java.io.", "flush"
        }, {
            "java.io.", "flushBuffer"
        }, {
            "java.io.", "print"
        }, {
            "java.io.", "println"
        }, {
            "java.lang.Runtime", "exit"
        }
    };
    private static final String alterMethods[][] = {
        {
            "java.lang.System", "arraycopy"
        }, {
            "java.lang.FloatingDecimal", "dtoa"
        }, {
            "java.lang.FloatingDecimal", "developLongDigits"
        }, {
            "java.lang.FloatingDecimal", "big5pow"
        }, {
            "java.lang.FloatingDecimal", "getChars"
        }, {
            "java.lang.FloatingDecimal", "roundup"
        }
    };




}
