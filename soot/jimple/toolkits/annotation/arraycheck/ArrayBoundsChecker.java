// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBoundsChecker.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.annotation.tags.ArrayCheckTag;
import soot.options.ABCOptions;
import soot.options.Options;
import soot.tagkit.ColorTag;
import soot.tagkit.KeyTag;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.arraycheck:
//            ArrayBoundsCheckerAnalysis, IntContainer, WeightedDirectedSparseGraph, MethodLocal, 
//            RectangularArrayFinder

public class ArrayBoundsChecker extends BodyTransformer
{

    public ArrayBoundsChecker(soot.Singletons.Global g)
    {
        takeClassField = false;
        takeFieldRef = false;
        takeArrayRef = false;
        takeCSE = false;
        takeRectArray = false;
        addColorTags = false;
    }

    public static ArrayBoundsChecker v()
    {
        return G.v().soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker();
    }

    protected void internalTransform(Body body, String phaseName, Map opts)
    {
        ABCOptions options = new ABCOptions(opts);
        if(options.with_all())
        {
            takeClassField = true;
            takeFieldRef = true;
            takeArrayRef = true;
            takeCSE = true;
            takeRectArray = true;
        } else
        {
            takeClassField = options.with_classfield();
            takeFieldRef = options.with_fieldref();
            takeArrayRef = options.with_arrayref();
            takeCSE = options.with_cse();
            takeRectArray = options.with_rectarray();
        }
        addColorTags = options.add_color_tags();
        SootMethod m = body.getMethod();
        Date start = new Date();
        if(Options.v().verbose())
        {
            logger.debug((new StringBuilder()).append("[abc] Analyzing array bounds information for ").append(m.getName()).toString());
            logger.debug((new StringBuilder()).append("[abc] Started on ").append(start).toString());
        }
        ArrayBoundsCheckerAnalysis analysis = null;
        if(hasArrayLocals(body))
            analysis = new ArrayBoundsCheckerAnalysis(body, takeClassField, takeFieldRef, takeArrayRef, takeCSE, takeRectArray);
        SootClass counterClass = null;
        SootMethod increase = null;
        if(options.profiling())
        {
            counterClass = Scene.v().loadClassAndSupport("MultiCounter");
            increase = counterClass.getMethod("void increase(int)");
        }
        Chain units = body.getUnits();
        IntContainer zero = new IntContainer(0);
        Iterator unitIt = units.snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Stmt stmt = (Stmt)unitIt.next();
            if(stmt.containsArrayRef())
            {
                ArrayRef aref = stmt.getArrayRef();
                WeightedDirectedSparseGraph vgraph = (WeightedDirectedSparseGraph)analysis.getFlowBefore(stmt);
                int res = interpretGraph(vgraph, aref, stmt, zero);
                boolean lowercheck = true;
                boolean uppercheck = true;
                if(res == 0)
                {
                    lowercheck = true;
                    uppercheck = true;
                } else
                if(res == 1)
                {
                    lowercheck = true;
                    uppercheck = false;
                } else
                if(res == 2)
                {
                    lowercheck = false;
                    uppercheck = true;
                } else
                if(res == 3)
                {
                    lowercheck = false;
                    uppercheck = false;
                }
                if(addColorTags)
                {
                    if(res == 0)
                        aref.getIndexBox().addTag(new ColorTag(255, 0, 0, false, "ArrayCheckTag"));
                    else
                    if(res == 1)
                        aref.getIndexBox().addTag(new ColorTag(255, 248, 35, false, "ArrayCheckTag"));
                    else
                    if(res == 2)
                        aref.getIndexBox().addTag(new ColorTag(255, 163, 0, false, "ArrayCheckTag"));
                    else
                    if(res == 3)
                        aref.getIndexBox().addTag(new ColorTag(45, 255, 84, false, "ArrayCheckTag"));
                    SootClass bodyClass = body.getMethod().getDeclaringClass();
                    Iterator keysIt = bodyClass.getTags().iterator();
                    boolean keysAdded = false;
                    do
                    {
                        if(!keysIt.hasNext())
                            break;
                        Object next = keysIt.next();
                        if((next instanceof KeyTag) && ((KeyTag)next).analysisType().equals("ArrayCheckTag"))
                            keysAdded = true;
                    } while(true);
                    if(!keysAdded)
                    {
                        bodyClass.addTag(new KeyTag(255, 0, 0, "ArrayBounds: Unsafe Lower and Unsafe Upper", "ArrayCheckTag"));
                        bodyClass.addTag(new KeyTag(255, 248, 35, "ArrayBounds: Unsafe Lower and Safe Upper", "ArrayCheckTag"));
                        bodyClass.addTag(new KeyTag(255, 163, 0, "ArrayBounds: Safe Lower and Unsafe Upper", "ArrayCheckTag"));
                        bodyClass.addTag(new KeyTag(45, 255, 84, "ArrayBounds: Safe Lower and Safe Upper", "ArrayCheckTag"));
                    }
                }
                if(options.profiling())
                {
                    int lowercounter = 0;
                    if(!lowercheck)
                        lowercounter = 1;
                    units.insertBefore(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(increase.makeRef(), IntConstant.v(lowercounter))), stmt);
                    int uppercounter = 2;
                    if(!uppercheck)
                        uppercounter = 3;
                    units.insertBefore(Jimple.v().newInvokeStmt(Jimple.v().newStaticInvokeExpr(increase.makeRef(), IntConstant.v(uppercounter))), stmt);
                } else
                {
                    soot.tagkit.Tag checkTag = new ArrayCheckTag(lowercheck, uppercheck);
                    stmt.addTag(checkTag);
                }
            }
        } while(true);
        if(addColorTags && takeRectArray)
        {
            RectangularArrayFinder raf = RectangularArrayFinder.v();
            Iterator vbIt = body.getUseAndDefBoxes().iterator();
            do
            {
                if(!vbIt.hasNext())
                    break;
                ValueBox vb = (ValueBox)vbIt.next();
                Value v = vb.getValue();
                if(v instanceof Local)
                {
                    Type t = v.getType();
                    if(t instanceof ArrayType)
                    {
                        ArrayType at = (ArrayType)t;
                        if(at.numDimensions > 1)
                            vb.addTag(new ColorTag(raf.isRectangular(new MethodLocal(m, (Local)v)) ? 1 : 0));
                    }
                }
            } while(true);
        }
        Date finish = new Date();
        if(Options.v().verbose())
        {
            long runtime = finish.getTime() - start.getTime();
            logger.debug((new StringBuilder()).append("[abc] ended on ").append(finish).append(". It took ").append(runtime / 60000L).append(" min. ").append((runtime % 60000L) / 1000L).append(" sec.").toString());
        }
    }

    private boolean hasArrayLocals(Body body)
    {
        for(Iterator localIt = body.getLocals().iterator(); localIt.hasNext();)
        {
            Local local = (Local)localIt.next();
            if(local.getType() instanceof ArrayType)
                return true;
        }

        return false;
    }

    protected int interpretGraph(WeightedDirectedSparseGraph vgraph, ArrayRef aref, Stmt stmt, IntContainer zero)
    {
        boolean lowercheck = true;
        boolean uppercheck = true;
        if(Options.v().debug() && !vgraph.makeShortestPathGraph())
        {
            logger.debug((new StringBuilder()).append("").append(stmt).append(" :").toString());
            logger.debug((new StringBuilder()).append("").append(vgraph).toString());
        }
        Value base = aref.getBase();
        Value index = aref.getIndex();
        if(index instanceof IntConstant)
        {
            int indexv = ((IntConstant)index).value;
            if(vgraph.hasEdge(base, zero))
            {
                int alength = vgraph.edgeWeight(base, zero);
                if(-alength > indexv)
                    uppercheck = false;
            }
            if(indexv >= 0)
                lowercheck = false;
        } else
        {
            if(vgraph.hasEdge(base, index))
            {
                int upperdistance = vgraph.edgeWeight(base, index);
                if(upperdistance < 0)
                    uppercheck = false;
            }
            if(vgraph.hasEdge(index, zero))
            {
                int lowerdistance = vgraph.edgeWeight(index, zero);
                if(lowerdistance <= 0)
                    lowercheck = false;
            }
        }
        if(lowercheck && uppercheck)
            return 0;
        if(lowercheck && !uppercheck)
            return 1;
        return lowercheck || !uppercheck ? 3 : 2;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/arraycheck/ArrayBoundsChecker);
    protected boolean takeClassField;
    protected boolean takeFieldRef;
    protected boolean takeArrayRef;
    protected boolean takeCSE;
    protected boolean takeRectArray;
    protected boolean addColorTags;

}
