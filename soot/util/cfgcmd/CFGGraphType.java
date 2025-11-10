// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGGraphType.java

package soot.util.cfgcmd;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Body;
import soot.toolkits.graph.*;
import soot.util.dot.DotGraph;

// Referenced classes of package soot.util.cfgcmd:
//            CFGOptionMatcher, AltClassLoader, CFGToDotGraph

public abstract class CFGGraphType extends CFGOptionMatcher.CFGOption
{

    public abstract DirectedGraph buildGraph(Body body);

    public abstract DotGraph drawGraph(CFGToDotGraph cfgtodotgraph, DirectedGraph directedgraph, Body body);

    private CFGGraphType(String name)
    {
        super(name);
    }

    public static CFGGraphType getGraphType(String option)
    {
        return (CFGGraphType)graphTypeOptions.match(option);
    }

    public static String help(int initialIndent, int rightMargin, int hangingIndent)
    {
        return graphTypeOptions.help(initialIndent, rightMargin, hangingIndent);
    }

    private static DirectedGraph loadAltGraph(String className, Body b)
    {
        try
        {
            Class graphClass = AltClassLoader.v().loadClass(className);
            Constructor constructor = graphClass.getConstructor(new Class[] {
                soot/Body
            });
            DirectedGraph result = (DirectedGraph)constructor.newInstance(new Object[] {
                b
            });
            return result;
        }
        catch(ClassNotFoundException e)
        {
            logger.error(e.getMessage(), e);
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to find ").append(className).append(" in alternate classpath: ").append(e.getMessage()).toString());
        }
        catch(NoSuchMethodException e)
        {
            logger.error(e.getMessage(), e);
            throw new IllegalArgumentException((new StringBuilder()).append("There is no ").append(className).append("(Body) constructor: ").append(e.getMessage()).toString());
        }
        catch(InstantiationException e)
        {
            logger.error(e.getMessage(), e);
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to instantiate ").append(className).append(" in alternate classpath: ").append(e.getMessage()).toString());
        }
        catch(IllegalAccessException e)
        {
            logger.error(e.getMessage(), e);
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to access ").append(className).append("(Body) in alternate classpath: ").append(e.getMessage()).toString());
        }
        catch(InvocationTargetException e)
        {
            logger.error(e.getMessage(), e);
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to invoke ").append(className).append("(Body) in alternate classpath: ").append(e.getMessage()).toString());
        }
    }


    private static final Logger logger = LoggerFactory.getLogger(soot/util/cfgcmd/CFGGraphType);
    private static final boolean DEBUG = true;
    public static final CFGGraphType BRIEF_UNIT_GRAPH;
    public static final CFGGraphType EXCEPTIONAL_UNIT_GRAPH;
    public static final CFGGraphType COMPLETE_UNIT_GRAPH;
    public static final CFGGraphType TRAP_UNIT_GRAPH;
    public static final CFGGraphType CLASSIC_COMPLETE_UNIT_GRAPH;
    public static final CFGGraphType BRIEF_BLOCK_GRAPH;
    public static final CFGGraphType EXCEPTIONAL_BLOCK_GRAPH;
    public static final CFGGraphType COMPLETE_BLOCK_GRAPH;
    public static final CFGGraphType CLASSIC_COMPLETE_BLOCK_GRAPH;
    public static final CFGGraphType ARRAY_REF_BLOCK_GRAPH;
    public static final CFGGraphType ZONED_BLOCK_GRAPH;
    public static final CFGGraphType ALT_BRIEF_UNIT_GRAPH;
    public static final CFGGraphType ALT_COMPLETE_UNIT_GRAPH;
    public static final CFGGraphType ALT_TRAP_UNIT_GRAPH;
    public static final CFGGraphType ALT_ARRAY_REF_BLOCK_GRAPH;
    public static final CFGGraphType ALT_BRIEF_BLOCK_GRAPH;
    public static final CFGGraphType ALT_COMPLETE_BLOCK_GRAPH;
    public static final CFGGraphType ALT_ZONED_BLOCK_GRAPH;
    private static final CFGOptionMatcher graphTypeOptions;

    static 
    {
        BRIEF_UNIT_GRAPH = new CFGGraphType("BriefUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new BriefUnitGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        EXCEPTIONAL_UNIT_GRAPH = new CFGGraphType("ExceptionalUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG((ExceptionalUnitGraph)g);
            }

        }
;
        COMPLETE_UNIT_GRAPH = new CFGGraphType("CompleteUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new CompleteUnitGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG((CompleteUnitGraph)g);
            }

        }
;
        TRAP_UNIT_GRAPH = new CFGGraphType("TrapUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new TrapUnitGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        CLASSIC_COMPLETE_UNIT_GRAPH = new CFGGraphType("ClassicCompleteUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new ClassicCompleteUnitGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        BRIEF_BLOCK_GRAPH = new CFGGraphType("BriefBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new BriefBlockGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        EXCEPTIONAL_BLOCK_GRAPH = new CFGGraphType("ExceptionalBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new ExceptionalBlockGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG((ExceptionalBlockGraph)g);
            }

        }
;
        COMPLETE_BLOCK_GRAPH = new CFGGraphType("CompleteBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new CompleteBlockGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        CLASSIC_COMPLETE_BLOCK_GRAPH = new CFGGraphType("ClassicCompleteBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new ClassicCompleteBlockGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ARRAY_REF_BLOCK_GRAPH = new CFGGraphType("ArrayRefBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new ArrayRefBlockGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ZONED_BLOCK_GRAPH = new CFGGraphType("ZonedBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return new ZonedBlockGraph(b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_BRIEF_UNIT_GRAPH = new CFGGraphType("AltBriefUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.BriefUnitGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_COMPLETE_UNIT_GRAPH = new CFGGraphType("AltCompleteUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.CompleteUnitGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_TRAP_UNIT_GRAPH = new CFGGraphType("AltTrapUnitGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.TrapUnitGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_ARRAY_REF_BLOCK_GRAPH = new CFGGraphType("AltArrayRefBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.ArrayRefBlockGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_BRIEF_BLOCK_GRAPH = new CFGGraphType("AltBriefBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.BriefBlockGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_COMPLETE_BLOCK_GRAPH = new CFGGraphType("AltCompleteBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.CompleteBlockGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        ALT_ZONED_BLOCK_GRAPH = new CFGGraphType("AltZonedBlockGraph") {

            public DirectedGraph buildGraph(Body b)
            {
                return CFGGraphType.loadAltGraph("soot.toolkits.graph.ZonedBlockGraph", b);
            }

            public DotGraph drawGraph(CFGToDotGraph drawer, DirectedGraph g, Body b)
            {
                return drawer.drawCFG(g, b);
            }

        }
;
        graphTypeOptions = new CFGOptionMatcher(new CFGGraphType[] {
            BRIEF_UNIT_GRAPH, EXCEPTIONAL_UNIT_GRAPH, COMPLETE_UNIT_GRAPH, TRAP_UNIT_GRAPH, CLASSIC_COMPLETE_UNIT_GRAPH, BRIEF_BLOCK_GRAPH, EXCEPTIONAL_BLOCK_GRAPH, COMPLETE_BLOCK_GRAPH, CLASSIC_COMPLETE_BLOCK_GRAPH, ARRAY_REF_BLOCK_GRAPH, 
            ZONED_BLOCK_GRAPH, ALT_ARRAY_REF_BLOCK_GRAPH, ALT_BRIEF_UNIT_GRAPH, ALT_COMPLETE_UNIT_GRAPH, ALT_TRAP_UNIT_GRAPH, ALT_BRIEF_BLOCK_GRAPH, ALT_COMPLETE_BLOCK_GRAPH, ALT_ZONED_BLOCK_GRAPH
        });
    }

}
