// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   G.java

package soot;

import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import soot.coffi.Utf8_Enumeration;
import soot.dexpler.DalvikThrowAnalysis;
import soot.jimple.spark.sets.P2SetFactory;
import soot.jimple.toolkits.pointer.UnionFactory;
import soot.jimple.toolkits.pointer.util.NativeHelper;

// Referenced classes of package soot:
//            Singletons, Timer

public class G extends Singletons
{
    public class Global
    {

        final G this$0;

        public Global()
        {
            this.this$0 = G.this;
            super();
        }
    }

    public static interface GlobalObjectGetter
    {

        public abstract G getG();

        public abstract void reset();
    }


    public G()
    {
        out = System.out;
        coffi_BasicBlock_ids = 0L;
        coffi_CONSTANT_Utf8_info_e1 = new Utf8_Enumeration();
        coffi_CONSTANT_Utf8_info_e2 = new Utf8_Enumeration();
        SETNodeLabel_uniqueId = 0;
        SETBasicBlock_binding = new HashMap();
        NativeHelper_helper = null;
        Parm_pairToElement = new HashMap();
        SparkNativeHelper_tempVar = 0;
        PaddleNativeHelper_tempVar = 0;
        PointsToSetInternal_warnedAlready = false;
        MethodPAG_methodToPag = new HashMap();
        MethodRWSet_allGlobals = new HashSet();
        MethodRWSet_allFields = new HashSet();
        GeneralConstObject_counter = 0;
        Union_factory = null;
        Array2ndDimensionSymbol_pool = new HashMap();
        Timer_outstandingTimers = new ArrayList();
        Timer_forcedGarbageCollectionTimer = new Timer("gc");
        interproceduralDalvikThrowAnalysis = null;
        SootClassNeedsDavaSuperHandlerClass = new ArrayList();
        SootMethodsAdded = new ArrayList();
        ASTMetricsData = new ArrayList();
    }

    public static G v()
    {
        return objectGetter.getG();
    }

    public static void reset()
    {
        objectGetter.reset();
    }

    public static void setGlobalObjectGetter(GlobalObjectGetter newGetter)
    {
        objectGetter = newGetter;
    }

    public DalvikThrowAnalysis interproceduralDalvikThrowAnalysis()
    {
        if(interproceduralDalvikThrowAnalysis == null)
            interproceduralDalvikThrowAnalysis = new DalvikThrowAnalysis(g, true);
        return interproceduralDalvikThrowAnalysis;
    }

    public void resetSpark()
    {
        Method amethod[] = getClass().getSuperclass().getDeclaredMethods();
        int i = amethod.length;
        for(int j = 0; j < i; j++)
        {
            Method m = amethod[j];
            if(!m.getName().startsWith("release_soot_jimple_spark_"))
                continue;
            try
            {
                m.invoke(this, new Object[0]);
            }
            catch(IllegalAccessException e)
            {
                throw new RuntimeException(e);
            }
            catch(IllegalArgumentException e)
            {
                throw new RuntimeException(e);
            }
            catch(InvocationTargetException e)
            {
                throw new RuntimeException(e);
            }
        }

        MethodPAG_methodToPag.clear();
        MethodRWSet_allFields.clear();
        MethodRWSet_allGlobals.clear();
        newSetFactory = null;
        oldSetFactory = null;
        Parm_pairToElement.clear();
        release_soot_jimple_toolkits_callgraph_VirtualCalls();
    }

    private static GlobalObjectGetter objectGetter = new GlobalObjectGetter() {

        public G getG()
        {
            return instance;
        }

        public void reset()
        {
            instance = new G();
        }

        private G instance;

            
            {
                instance = new G();
            }
    }
;
    /**
     * @deprecated Field out is deprecated
     */
    public PrintStream out;
    public long coffi_BasicBlock_ids;
    public Utf8_Enumeration coffi_CONSTANT_Utf8_info_e1;
    public Utf8_Enumeration coffi_CONSTANT_Utf8_info_e2;
    public int SETNodeLabel_uniqueId;
    public HashMap SETBasicBlock_binding;
    public boolean ASTAnalysis_modified;
    public NativeHelper NativeHelper_helper;
    public P2SetFactory newSetFactory;
    public P2SetFactory oldSetFactory;
    public Map Parm_pairToElement;
    public int SparkNativeHelper_tempVar;
    public int PaddleNativeHelper_tempVar;
    public boolean PointsToSetInternal_warnedAlready;
    public HashMap MethodPAG_methodToPag;
    public Set MethodRWSet_allGlobals;
    public Set MethodRWSet_allFields;
    public int GeneralConstObject_counter;
    public UnionFactory Union_factory;
    public HashMap Array2ndDimensionSymbol_pool;
    public List Timer_outstandingTimers;
    public boolean Timer_isGarbageCollecting;
    public Timer Timer_forcedGarbageCollectionTimer;
    public int Timer_count;
    public final Map ClassHierarchy_classHierarchyMap = new HashMap();
    public final Map MethodContext_map = new HashMap();
    public DalvikThrowAnalysis interproceduralDalvikThrowAnalysis;
    public boolean ASTTransformations_modified;
    public boolean ASTIfElseFlipped;
    public boolean SootMethodAddedByDava;
    public ArrayList SootClassNeedsDavaSuperHandlerClass;
    public ArrayList SootMethodsAdded;
    public ArrayList ASTMetricsData;

}
