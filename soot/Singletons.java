// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Singletons.java

package soot;

import soot.baf.Baf;
import soot.baf.DoubleWordType;
import soot.baf.WordType;
import soot.baf.toolkits.base.LoadStoreOptimizer;
import soot.baf.toolkits.base.PeepholeOptimizer;
import soot.baf.toolkits.base.StoreChainOptimizer;
import soot.coffi.CONSTANT_Utf8_collector;
import soot.coffi.Double2ndHalfType;
import soot.coffi.Long2ndHalfType;
import soot.coffi.UnusuableType;
import soot.coffi.Util;
import soot.dava.Dava;
import soot.dava.DavaPrinter;
import soot.dava.DavaStaticBlockCleaner;
import soot.dava.toolkits.base.AST.ASTWalker;
import soot.dava.toolkits.base.AST.TryContentsFinder;
import soot.dava.toolkits.base.AST.UselessTryRemover;
import soot.dava.toolkits.base.AST.transformations.UselessLabelFinder;
import soot.dava.toolkits.base.AST.traversals.ClosestAbruptTargetFinder;
import soot.dava.toolkits.base.finders.AbruptEdgeFinder;
import soot.dava.toolkits.base.finders.CycleFinder;
import soot.dava.toolkits.base.finders.ExceptionFinder;
import soot.dava.toolkits.base.finders.IfFinder;
import soot.dava.toolkits.base.finders.LabeledBlockFinder;
import soot.dava.toolkits.base.finders.SequenceFinder;
import soot.dava.toolkits.base.finders.SwitchFinder;
import soot.dava.toolkits.base.finders.SynchronizedBlockFinder;
import soot.dava.toolkits.base.misc.MonitorConverter;
import soot.dava.toolkits.base.misc.PackageNamer;
import soot.dava.toolkits.base.misc.ThrowFinder;
import soot.dava.toolkits.base.misc.ThrowNullConverter;
import soot.dexpler.DalvikThrowAnalysis;
import soot.dexpler.DexFileProvider;
import soot.dexpler.DexResolver;
import soot.dexpler.TrapMinimizer;
import soot.dotnet.exceptiontoolkits.DotnetThrowAnalysis;
import soot.grimp.Grimp;
import soot.grimp.toolkits.base.ConstructorFolder;
import soot.javaToJimple.InitialResolver;
import soot.javaToJimple.toolkits.CondTransformer;
import soot.jbco.jimpleTransformations.ClassRenamer;
import soot.jbco.jimpleTransformations.FieldRenamer;
import soot.jbco.jimpleTransformations.MethodRenamer;
import soot.jimple.Jimple;
import soot.jimple.NullConstant;
import soot.jimple.paddle.PaddleHook;
import soot.jimple.spark.SparkTransformer;
import soot.jimple.spark.fieldrw.FieldReadTagAggregator;
import soot.jimple.spark.fieldrw.FieldTagAggregator;
import soot.jimple.spark.fieldrw.FieldTagger;
import soot.jimple.spark.fieldrw.FieldWriteTagAggregator;
import soot.jimple.spark.internal.CompleteAccessibility;
import soot.jimple.spark.internal.PublicAndProtectedAccessibility;
import soot.jimple.spark.pag.ArrayElement;
import soot.jimple.spark.sets.AllSharedHybridNodes;
import soot.jimple.spark.sets.AllSharedListNodes;
import soot.jimple.spark.sets.EmptyPointsToSet;
import soot.jimple.toolkits.annotation.AvailExprTagger;
import soot.jimple.toolkits.annotation.DominatorsTagger;
import soot.jimple.toolkits.annotation.LineNumberAdder;
import soot.jimple.toolkits.annotation.arraycheck.ArrayBoundsChecker;
import soot.jimple.toolkits.annotation.arraycheck.ClassFieldAnalysis;
import soot.jimple.toolkits.annotation.arraycheck.RectangularArrayFinder;
import soot.jimple.toolkits.annotation.callgraph.CallGraphGrapher;
import soot.jimple.toolkits.annotation.callgraph.CallGraphTagger;
import soot.jimple.toolkits.annotation.defs.ReachingDefsTagger;
import soot.jimple.toolkits.annotation.fields.UnreachableFieldsTagger;
import soot.jimple.toolkits.annotation.j5anno.AnnotationGenerator;
import soot.jimple.toolkits.annotation.liveness.LiveVarsTagger;
import soot.jimple.toolkits.annotation.logic.LoopInvariantFinder;
import soot.jimple.toolkits.annotation.methods.UnreachableMethodsTagger;
import soot.jimple.toolkits.annotation.nullcheck.NullPointerChecker;
import soot.jimple.toolkits.annotation.nullcheck.NullPointerColorer;
import soot.jimple.toolkits.annotation.parity.ParityTagger;
import soot.jimple.toolkits.annotation.profiling.ProfilingGenerator;
import soot.jimple.toolkits.annotation.purity.PurityAnalysis;
import soot.jimple.toolkits.annotation.qualifiers.TightestQualifiersTagger;
import soot.jimple.toolkits.annotation.tags.ArrayNullTagAggregator;
import soot.jimple.toolkits.base.Aggregator;
import soot.jimple.toolkits.base.RenameDuplicatedClasses;
import soot.jimple.toolkits.callgraph.CHATransformer;
import soot.jimple.toolkits.callgraph.VirtualCalls;
import soot.jimple.toolkits.graph.CriticalEdgeRemover;
import soot.jimple.toolkits.invoke.StaticInliner;
import soot.jimple.toolkits.invoke.StaticMethodBinder;
import soot.jimple.toolkits.invoke.SynchronizerManager;
import soot.jimple.toolkits.pointer.CastCheckEliminatorDumper;
import soot.jimple.toolkits.pointer.DependenceTagAggregator;
import soot.jimple.toolkits.pointer.DumbPointerAnalysis;
import soot.jimple.toolkits.pointer.FieldRWTagger;
import soot.jimple.toolkits.pointer.FullObjectSet;
import soot.jimple.toolkits.pointer.ParameterAliasTagger;
import soot.jimple.toolkits.pointer.SideEffectTagger;
import soot.jimple.toolkits.pointer.representations.Environment;
import soot.jimple.toolkits.pointer.representations.TypeConstants;
import soot.jimple.toolkits.reflection.ConstantInvokeMethodBaseTransformer;
import soot.jimple.toolkits.scalar.CommonSubexpressionEliminator;
import soot.jimple.toolkits.scalar.ConditionalBranchFolder;
import soot.jimple.toolkits.scalar.ConstantCastEliminator;
import soot.jimple.toolkits.scalar.ConstantPropagatorAndFolder;
import soot.jimple.toolkits.scalar.CopyPropagator;
import soot.jimple.toolkits.scalar.DeadAssignmentEliminator;
import soot.jimple.toolkits.scalar.EmptySwitchEliminator;
import soot.jimple.toolkits.scalar.FieldStaticnessCorrector;
import soot.jimple.toolkits.scalar.IdentityCastEliminator;
import soot.jimple.toolkits.scalar.IdentityOperationEliminator;
import soot.jimple.toolkits.scalar.LocalNameStandardizer;
import soot.jimple.toolkits.scalar.MethodStaticnessCorrector;
import soot.jimple.toolkits.scalar.NopEliminator;
import soot.jimple.toolkits.scalar.UnconditionalBranchFolder;
import soot.jimple.toolkits.scalar.UnreachableCodeEliminator;
import soot.jimple.toolkits.scalar.pre.BusyCodeMotion;
import soot.jimple.toolkits.scalar.pre.LazyCodeMotion;
import soot.jimple.toolkits.thread.mhp.MhpTransformer;
import soot.jimple.toolkits.thread.synchronization.LockAllocator;
import soot.jimple.toolkits.typing.TypeAssigner;
import soot.jimple.toolkits.typing.fast.BottomType;
import soot.jimple.toolkits.typing.fast.Integer127Type;
import soot.jimple.toolkits.typing.fast.Integer1Type;
import soot.jimple.toolkits.typing.fast.Integer32767Type;
import soot.jimple.toolkits.typing.integer.ClassHierarchy;
import soot.options.Options;
import soot.shimple.Shimple;
import soot.shimple.ShimpleTransformer;
import soot.shimple.toolkits.scalar.SConstantPropagatorAndFolder;
import soot.sootify.TemplatePrinter;
import soot.tagkit.InnerClassTagAggregator;
import soot.tagkit.LineNumberTagAggregator;
import soot.tagkit.TagManager;
import soot.toDex.FastDexTrapTightener;
import soot.toDex.SynchronizedMethodTransformer;
import soot.toDex.TrapSplitter;
import soot.toolkits.exceptions.DuplicateCatchAllTrapRemover;
import soot.toolkits.exceptions.PedanticThrowAnalysis;
import soot.toolkits.exceptions.ThrowableSet;
import soot.toolkits.exceptions.TrapTightener;
import soot.toolkits.exceptions.UnitThrowAnalysis;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.SlowPseudoTopologicalOrderer;
import soot.toolkits.graph.interaction.InteractionHandler;
import soot.toolkits.scalar.FlowSensitiveConstantPropagator;
import soot.toolkits.scalar.LocalDefsFactory;
import soot.toolkits.scalar.LocalPacker;
import soot.toolkits.scalar.LocalSplitter;
import soot.toolkits.scalar.SharedInitializationLocalSplitter;
import soot.toolkits.scalar.SmartLocalDefsPool;
import soot.toolkits.scalar.UnusedLocalEliminator;
import soot.util.PhaseDumper;
import soot.util.SharedBitSetCache;
import soot.util.cfgcmd.AltClassLoader;
import soot.xml.XMLPrinter;

// Referenced classes of package soot:
//            PhaseOptions, Main, SourceLocator, ModulePathSourceLocator, 
//            BooleanType, ByteType, CharType, Printer, 
//            DoubleType, ErroneousType, FloatType, IntType, 
//            LongType, NullType, PackManager, RefType, 
//            ModuleRefType, Scene, ModuleScene, ModuleUtil, 
//            ShortType, StmtAddressType, Timers, UnknownType, 
//            VoidType, EntryPoints, SootResolver, SootModuleResolver, 
//            JastAddInitialResolver, LambdaMetaFactory

public class Singletons
{
    public final class Global
    {

        final Singletons this$0;

        private Global()
        {
            this.this$0 = Singletons.this;
            super();
        }

    }


    public Singletons()
    {
        g = new Global();
    }

    public PhaseOptions soot_PhaseOptions()
    {
        if(instance_soot_PhaseOptions == null)
            synchronized(this)
            {
                if(instance_soot_PhaseOptions == null)
                    instance_soot_PhaseOptions = new PhaseOptions(g);
            }
        return instance_soot_PhaseOptions;
    }

    protected void release_soot_PhaseOptions()
    {
        instance_soot_PhaseOptions = null;
    }

    public VirtualCalls soot_jimple_toolkits_callgraph_VirtualCalls()
    {
        if(instance_soot_jimple_toolkits_callgraph_VirtualCalls == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_callgraph_VirtualCalls == null)
                    instance_soot_jimple_toolkits_callgraph_VirtualCalls = new VirtualCalls(g);
            }
        return instance_soot_jimple_toolkits_callgraph_VirtualCalls;
    }

    protected void release_soot_jimple_toolkits_callgraph_VirtualCalls()
    {
        instance_soot_jimple_toolkits_callgraph_VirtualCalls = null;
    }

    public FieldTagger soot_jimple_spark_fieldrw_FieldTagger()
    {
        if(instance_soot_jimple_spark_fieldrw_FieldTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_fieldrw_FieldTagger == null)
                    instance_soot_jimple_spark_fieldrw_FieldTagger = new FieldTagger(g);
            }
        return instance_soot_jimple_spark_fieldrw_FieldTagger;
    }

    protected void release_soot_jimple_spark_fieldrw_FieldTagger()
    {
        instance_soot_jimple_spark_fieldrw_FieldTagger = null;
    }

    public SharedBitSetCache soot_util_SharedBitSetCache()
    {
        if(instance_soot_util_SharedBitSetCache == null)
            synchronized(this)
            {
                if(instance_soot_util_SharedBitSetCache == null)
                    instance_soot_util_SharedBitSetCache = new SharedBitSetCache(g);
            }
        return instance_soot_util_SharedBitSetCache;
    }

    protected void release_soot_util_SharedBitSetCache()
    {
        instance_soot_util_SharedBitSetCache = null;
    }

    public Options soot_options_Options()
    {
        if(instance_soot_options_Options == null)
            synchronized(this)
            {
                if(instance_soot_options_Options == null)
                    instance_soot_options_Options = new Options(g);
            }
        return instance_soot_options_Options;
    }

    protected void release_soot_options_Options()
    {
        instance_soot_options_Options = null;
    }

    public CHATransformer soot_jimple_toolkits_callgraph_CHATransformer()
    {
        if(instance_soot_jimple_toolkits_callgraph_CHATransformer == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_callgraph_CHATransformer == null)
                    instance_soot_jimple_toolkits_callgraph_CHATransformer = new CHATransformer(g);
            }
        return instance_soot_jimple_toolkits_callgraph_CHATransformer;
    }

    protected void release_soot_jimple_toolkits_callgraph_CHATransformer()
    {
        instance_soot_jimple_toolkits_callgraph_CHATransformer = null;
    }

    public SlowPseudoTopologicalOrderer soot_toolkits_graph_SlowPseudoTopologicalOrderer()
    {
        if(instance_soot_toolkits_graph_SlowPseudoTopologicalOrderer == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_graph_SlowPseudoTopologicalOrderer == null)
                    instance_soot_toolkits_graph_SlowPseudoTopologicalOrderer = new SlowPseudoTopologicalOrderer(g);
            }
        return instance_soot_toolkits_graph_SlowPseudoTopologicalOrderer;
    }

    protected void release_soot_toolkits_graph_SlowPseudoTopologicalOrderer()
    {
        instance_soot_toolkits_graph_SlowPseudoTopologicalOrderer = null;
    }

    public SynchronizerManager soot_jimple_toolkits_invoke_SynchronizerManager()
    {
        if(instance_soot_jimple_toolkits_invoke_SynchronizerManager == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_invoke_SynchronizerManager == null)
                    instance_soot_jimple_toolkits_invoke_SynchronizerManager = new SynchronizerManager(g);
            }
        return instance_soot_jimple_toolkits_invoke_SynchronizerManager;
    }

    protected void release_soot_jimple_toolkits_invoke_SynchronizerManager()
    {
        instance_soot_jimple_toolkits_invoke_SynchronizerManager = null;
    }

    public ClassHierarchy soot_jimple_toolkits_typing_integer_ClassHierarchy()
    {
        if(instance_soot_jimple_toolkits_typing_integer_ClassHierarchy == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_typing_integer_ClassHierarchy == null)
                    instance_soot_jimple_toolkits_typing_integer_ClassHierarchy = new ClassHierarchy(g);
            }
        return instance_soot_jimple_toolkits_typing_integer_ClassHierarchy;
    }

    protected void release_soot_jimple_toolkits_typing_integer_ClassHierarchy()
    {
        instance_soot_jimple_toolkits_typing_integer_ClassHierarchy = null;
    }

    public Main soot_Main()
    {
        if(instance_soot_Main == null)
            synchronized(this)
            {
                if(instance_soot_Main == null)
                    instance_soot_Main = new Main(g);
            }
        return instance_soot_Main;
    }

    protected void release_soot_Main()
    {
        instance_soot_Main = null;
    }

    public ExceptionalUnitGraphFactory soot_toolkits_graph_ExceptionalUnitGraphFactory()
    {
        if(instance_soot_toolkits_graph_ExceptionalUnitGraphFactory == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_graph_ExceptionalUnitGraphFactory == null)
                    instance_soot_toolkits_graph_ExceptionalUnitGraphFactory = new ExceptionalUnitGraphFactory(g);
            }
        return instance_soot_toolkits_graph_ExceptionalUnitGraphFactory;
    }

    protected void release_soot_toolkits_graph_ExceptionalUnitGraphFactory()
    {
        instance_soot_toolkits_graph_ExceptionalUnitGraphFactory = null;
    }

    public TagManager soot_tagkit_TagManager()
    {
        if(instance_soot_tagkit_TagManager == null)
            synchronized(this)
            {
                if(instance_soot_tagkit_TagManager == null)
                    instance_soot_tagkit_TagManager = new TagManager(g);
            }
        return instance_soot_tagkit_TagManager;
    }

    protected void release_soot_tagkit_TagManager()
    {
        instance_soot_tagkit_TagManager = null;
    }

    public Environment soot_jimple_toolkits_pointer_representations_Environment()
    {
        if(instance_soot_jimple_toolkits_pointer_representations_Environment == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_representations_Environment == null)
                    instance_soot_jimple_toolkits_pointer_representations_Environment = new Environment(g);
            }
        return instance_soot_jimple_toolkits_pointer_representations_Environment;
    }

    protected void release_soot_jimple_toolkits_pointer_representations_Environment()
    {
        instance_soot_jimple_toolkits_pointer_representations_Environment = null;
    }

    public TypeConstants soot_jimple_toolkits_pointer_representations_TypeConstants()
    {
        if(instance_soot_jimple_toolkits_pointer_representations_TypeConstants == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_representations_TypeConstants == null)
                    instance_soot_jimple_toolkits_pointer_representations_TypeConstants = new TypeConstants(g);
            }
        return instance_soot_jimple_toolkits_pointer_representations_TypeConstants;
    }

    protected void release_soot_jimple_toolkits_pointer_representations_TypeConstants()
    {
        instance_soot_jimple_toolkits_pointer_representations_TypeConstants = null;
    }

    public Util soot_coffi_Util()
    {
        if(instance_soot_coffi_Util == null)
            synchronized(this)
            {
                if(instance_soot_coffi_Util == null)
                    instance_soot_coffi_Util = new Util(g);
            }
        return instance_soot_coffi_Util;
    }

    protected void release_soot_coffi_Util()
    {
        instance_soot_coffi_Util = null;
    }

    public SourceLocator soot_SourceLocator()
    {
        if(instance_soot_SourceLocator == null)
            synchronized(this)
            {
                if(instance_soot_SourceLocator == null)
                    instance_soot_SourceLocator = new SourceLocator(g);
            }
        return instance_soot_SourceLocator;
    }

    protected void release_soot_SourceLocator()
    {
        instance_soot_SourceLocator = null;
    }

    public ModulePathSourceLocator soot_ModulePathSourceLocator()
    {
        if(instance_soot_ModulePathSourceLocator == null)
            synchronized(this)
            {
                if(instance_soot_ModulePathSourceLocator == null)
                    instance_soot_ModulePathSourceLocator = new ModulePathSourceLocator(g);
            }
        return instance_soot_ModulePathSourceLocator;
    }

    protected void release_soot_ModulePathSourceLocator()
    {
        instance_soot_ModulePathSourceLocator = null;
    }

    public CONSTANT_Utf8_collector soot_coffi_CONSTANT_Utf8_collector()
    {
        if(instance_soot_coffi_CONSTANT_Utf8_collector == null)
            synchronized(this)
            {
                if(instance_soot_coffi_CONSTANT_Utf8_collector == null)
                    instance_soot_coffi_CONSTANT_Utf8_collector = new CONSTANT_Utf8_collector(g);
            }
        return instance_soot_coffi_CONSTANT_Utf8_collector;
    }

    protected void release_soot_coffi_CONSTANT_Utf8_collector()
    {
        instance_soot_coffi_CONSTANT_Utf8_collector = null;
    }

    public AbruptEdgeFinder soot_dava_toolkits_base_finders_AbruptEdgeFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_AbruptEdgeFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_AbruptEdgeFinder == null)
                    instance_soot_dava_toolkits_base_finders_AbruptEdgeFinder = new AbruptEdgeFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_AbruptEdgeFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_AbruptEdgeFinder()
    {
        instance_soot_dava_toolkits_base_finders_AbruptEdgeFinder = null;
    }

    public Aggregator soot_jimple_toolkits_base_Aggregator()
    {
        if(instance_soot_jimple_toolkits_base_Aggregator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_base_Aggregator == null)
                    instance_soot_jimple_toolkits_base_Aggregator = new Aggregator(g);
            }
        return instance_soot_jimple_toolkits_base_Aggregator;
    }

    protected void release_soot_jimple_toolkits_base_Aggregator()
    {
        instance_soot_jimple_toolkits_base_Aggregator = null;
    }

    public ArrayBoundsChecker soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker()
    {
        if(instance_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker == null)
                    instance_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker = new ArrayBoundsChecker(g);
            }
        return instance_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker;
    }

    protected void release_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker()
    {
        instance_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker = null;
    }

    public ArrayElement soot_jimple_spark_pag_ArrayElement()
    {
        if(instance_soot_jimple_spark_pag_ArrayElement == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_pag_ArrayElement == null)
                    instance_soot_jimple_spark_pag_ArrayElement = new ArrayElement(g);
            }
        return instance_soot_jimple_spark_pag_ArrayElement;
    }

    protected void release_soot_jimple_spark_pag_ArrayElement()
    {
        instance_soot_jimple_spark_pag_ArrayElement = null;
    }

    public ArrayNullTagAggregator soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator()
    {
        if(instance_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator == null)
                    instance_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator = new ArrayNullTagAggregator(g);
            }
        return instance_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator;
    }

    protected void release_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator()
    {
        instance_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator = null;
    }

    public ASTWalker soot_dava_toolkits_base_AST_ASTWalker()
    {
        if(instance_soot_dava_toolkits_base_AST_ASTWalker == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_AST_ASTWalker == null)
                    instance_soot_dava_toolkits_base_AST_ASTWalker = new ASTWalker(g);
            }
        return instance_soot_dava_toolkits_base_AST_ASTWalker;
    }

    protected void release_soot_dava_toolkits_base_AST_ASTWalker()
    {
        instance_soot_dava_toolkits_base_AST_ASTWalker = null;
    }

    public Baf soot_baf_Baf()
    {
        if(instance_soot_baf_Baf == null)
            synchronized(this)
            {
                if(instance_soot_baf_Baf == null)
                    instance_soot_baf_Baf = new Baf(g);
            }
        return instance_soot_baf_Baf;
    }

    protected void release_soot_baf_Baf()
    {
        instance_soot_baf_Baf = null;
    }

    public BooleanType soot_BooleanType()
    {
        if(instance_soot_BooleanType == null)
            synchronized(this)
            {
                if(instance_soot_BooleanType == null)
                    instance_soot_BooleanType = new BooleanType(g);
            }
        return instance_soot_BooleanType;
    }

    protected void release_soot_BooleanType()
    {
        instance_soot_BooleanType = null;
    }

    public BusyCodeMotion soot_jimple_toolkits_scalar_pre_BusyCodeMotion()
    {
        if(instance_soot_jimple_toolkits_scalar_pre_BusyCodeMotion == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_pre_BusyCodeMotion == null)
                    instance_soot_jimple_toolkits_scalar_pre_BusyCodeMotion = new BusyCodeMotion(g);
            }
        return instance_soot_jimple_toolkits_scalar_pre_BusyCodeMotion;
    }

    protected void release_soot_jimple_toolkits_scalar_pre_BusyCodeMotion()
    {
        instance_soot_jimple_toolkits_scalar_pre_BusyCodeMotion = null;
    }

    public ByteType soot_ByteType()
    {
        if(instance_soot_ByteType == null)
            synchronized(this)
            {
                if(instance_soot_ByteType == null)
                    instance_soot_ByteType = new ByteType(g);
            }
        return instance_soot_ByteType;
    }

    protected void release_soot_ByteType()
    {
        instance_soot_ByteType = null;
    }

    public CastCheckEliminatorDumper soot_jimple_toolkits_pointer_CastCheckEliminatorDumper()
    {
        if(instance_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper == null)
                    instance_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper = new CastCheckEliminatorDumper(g);
            }
        return instance_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper;
    }

    protected void release_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper()
    {
        instance_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper = null;
    }

    public CharType soot_CharType()
    {
        if(instance_soot_CharType == null)
            synchronized(this)
            {
                if(instance_soot_CharType == null)
                    instance_soot_CharType = new CharType(g);
            }
        return instance_soot_CharType;
    }

    protected void release_soot_CharType()
    {
        instance_soot_CharType = null;
    }

    public ClassFieldAnalysis soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis()
    {
        if(instance_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis == null)
                    instance_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis = new ClassFieldAnalysis(g);
            }
        return instance_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis;
    }

    protected void release_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis()
    {
        instance_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis = null;
    }

    public CommonSubexpressionEliminator soot_jimple_toolkits_scalar_CommonSubexpressionEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator == null)
                    instance_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator = new CommonSubexpressionEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator()
    {
        instance_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator = null;
    }

    public ConditionalBranchFolder soot_jimple_toolkits_scalar_ConditionalBranchFolder()
    {
        if(instance_soot_jimple_toolkits_scalar_ConditionalBranchFolder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_ConditionalBranchFolder == null)
                    instance_soot_jimple_toolkits_scalar_ConditionalBranchFolder = new ConditionalBranchFolder(g);
            }
        return instance_soot_jimple_toolkits_scalar_ConditionalBranchFolder;
    }

    protected void release_soot_jimple_toolkits_scalar_ConditionalBranchFolder()
    {
        instance_soot_jimple_toolkits_scalar_ConditionalBranchFolder = null;
    }

    public ConstantPropagatorAndFolder soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder()
    {
        if(instance_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder == null)
                    instance_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder = new ConstantPropagatorAndFolder(g);
            }
        return instance_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder;
    }

    protected void release_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder()
    {
        instance_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder = null;
    }

    public ConstructorFolder soot_grimp_toolkits_base_ConstructorFolder()
    {
        if(instance_soot_grimp_toolkits_base_ConstructorFolder == null)
            synchronized(this)
            {
                if(instance_soot_grimp_toolkits_base_ConstructorFolder == null)
                    instance_soot_grimp_toolkits_base_ConstructorFolder = new ConstructorFolder(g);
            }
        return instance_soot_grimp_toolkits_base_ConstructorFolder;
    }

    protected void release_soot_grimp_toolkits_base_ConstructorFolder()
    {
        instance_soot_grimp_toolkits_base_ConstructorFolder = null;
    }

    public CopyPropagator soot_jimple_toolkits_scalar_CopyPropagator()
    {
        if(instance_soot_jimple_toolkits_scalar_CopyPropagator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_CopyPropagator == null)
                    instance_soot_jimple_toolkits_scalar_CopyPropagator = new CopyPropagator(g);
            }
        return instance_soot_jimple_toolkits_scalar_CopyPropagator;
    }

    protected void release_soot_jimple_toolkits_scalar_CopyPropagator()
    {
        instance_soot_jimple_toolkits_scalar_CopyPropagator = null;
    }

    public CriticalEdgeRemover soot_jimple_toolkits_graph_CriticalEdgeRemover()
    {
        if(instance_soot_jimple_toolkits_graph_CriticalEdgeRemover == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_graph_CriticalEdgeRemover == null)
                    instance_soot_jimple_toolkits_graph_CriticalEdgeRemover = new CriticalEdgeRemover(g);
            }
        return instance_soot_jimple_toolkits_graph_CriticalEdgeRemover;
    }

    protected void release_soot_jimple_toolkits_graph_CriticalEdgeRemover()
    {
        instance_soot_jimple_toolkits_graph_CriticalEdgeRemover = null;
    }

    public CycleFinder soot_dava_toolkits_base_finders_CycleFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_CycleFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_CycleFinder == null)
                    instance_soot_dava_toolkits_base_finders_CycleFinder = new CycleFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_CycleFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_CycleFinder()
    {
        instance_soot_dava_toolkits_base_finders_CycleFinder = null;
    }

    public Dava soot_dava_Dava()
    {
        if(instance_soot_dava_Dava == null)
            synchronized(this)
            {
                if(instance_soot_dava_Dava == null)
                    instance_soot_dava_Dava = new Dava(g);
            }
        return instance_soot_dava_Dava;
    }

    protected void release_soot_dava_Dava()
    {
        instance_soot_dava_Dava = null;
    }

    public DavaPrinter soot_dava_DavaPrinter()
    {
        if(instance_soot_dava_DavaPrinter == null)
            synchronized(this)
            {
                if(instance_soot_dava_DavaPrinter == null)
                    instance_soot_dava_DavaPrinter = new DavaPrinter(g);
            }
        return instance_soot_dava_DavaPrinter;
    }

    protected void release_soot_dava_DavaPrinter()
    {
        instance_soot_dava_DavaPrinter = null;
    }

    public XMLPrinter soot_xml_XMLPrinter()
    {
        if(instance_soot_xml_XMLPrinter == null)
            synchronized(this)
            {
                if(instance_soot_xml_XMLPrinter == null)
                    instance_soot_xml_XMLPrinter = new XMLPrinter(g);
            }
        return instance_soot_xml_XMLPrinter;
    }

    protected void release_soot_xml_XMLPrinter()
    {
        instance_soot_xml_XMLPrinter = null;
    }

    public Printer soot_Printer()
    {
        if(instance_soot_Printer == null)
            synchronized(this)
            {
                if(instance_soot_Printer == null)
                    instance_soot_Printer = new Printer(g);
            }
        return instance_soot_Printer;
    }

    protected void release_soot_Printer()
    {
        instance_soot_Printer = null;
    }

    public DeadAssignmentEliminator soot_jimple_toolkits_scalar_DeadAssignmentEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_DeadAssignmentEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_DeadAssignmentEliminator == null)
                    instance_soot_jimple_toolkits_scalar_DeadAssignmentEliminator = new DeadAssignmentEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_DeadAssignmentEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_DeadAssignmentEliminator()
    {
        instance_soot_jimple_toolkits_scalar_DeadAssignmentEliminator = null;
    }

    public DependenceTagAggregator soot_jimple_toolkits_pointer_DependenceTagAggregator()
    {
        if(instance_soot_jimple_toolkits_pointer_DependenceTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_DependenceTagAggregator == null)
                    instance_soot_jimple_toolkits_pointer_DependenceTagAggregator = new DependenceTagAggregator(g);
            }
        return instance_soot_jimple_toolkits_pointer_DependenceTagAggregator;
    }

    protected void release_soot_jimple_toolkits_pointer_DependenceTagAggregator()
    {
        instance_soot_jimple_toolkits_pointer_DependenceTagAggregator = null;
    }

    public Double2ndHalfType soot_coffi_Double2ndHalfType()
    {
        if(instance_soot_coffi_Double2ndHalfType == null)
            synchronized(this)
            {
                if(instance_soot_coffi_Double2ndHalfType == null)
                    instance_soot_coffi_Double2ndHalfType = new Double2ndHalfType(g);
            }
        return instance_soot_coffi_Double2ndHalfType;
    }

    protected void release_soot_coffi_Double2ndHalfType()
    {
        instance_soot_coffi_Double2ndHalfType = null;
    }

    public DoubleType soot_DoubleType()
    {
        if(instance_soot_DoubleType == null)
            synchronized(this)
            {
                if(instance_soot_DoubleType == null)
                    instance_soot_DoubleType = new DoubleType(g);
            }
        return instance_soot_DoubleType;
    }

    protected void release_soot_DoubleType()
    {
        instance_soot_DoubleType = null;
    }

    public DoubleWordType soot_baf_DoubleWordType()
    {
        if(instance_soot_baf_DoubleWordType == null)
            synchronized(this)
            {
                if(instance_soot_baf_DoubleWordType == null)
                    instance_soot_baf_DoubleWordType = new DoubleWordType(g);
            }
        return instance_soot_baf_DoubleWordType;
    }

    protected void release_soot_baf_DoubleWordType()
    {
        instance_soot_baf_DoubleWordType = null;
    }

    public DumbPointerAnalysis soot_jimple_toolkits_pointer_DumbPointerAnalysis()
    {
        if(instance_soot_jimple_toolkits_pointer_DumbPointerAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_DumbPointerAnalysis == null)
                    instance_soot_jimple_toolkits_pointer_DumbPointerAnalysis = new DumbPointerAnalysis(g);
            }
        return instance_soot_jimple_toolkits_pointer_DumbPointerAnalysis;
    }

    protected void release_soot_jimple_toolkits_pointer_DumbPointerAnalysis()
    {
        instance_soot_jimple_toolkits_pointer_DumbPointerAnalysis = null;
    }

    public EmptyPointsToSet soot_jimple_spark_sets_EmptyPointsToSet()
    {
        if(instance_soot_jimple_spark_sets_EmptyPointsToSet == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_sets_EmptyPointsToSet == null)
                    instance_soot_jimple_spark_sets_EmptyPointsToSet = new EmptyPointsToSet(g);
            }
        return instance_soot_jimple_spark_sets_EmptyPointsToSet;
    }

    protected void release_soot_jimple_spark_sets_EmptyPointsToSet()
    {
        instance_soot_jimple_spark_sets_EmptyPointsToSet = null;
    }

    public ErroneousType soot_ErroneousType()
    {
        if(instance_soot_ErroneousType == null)
            synchronized(this)
            {
                if(instance_soot_ErroneousType == null)
                    instance_soot_ErroneousType = new ErroneousType(g);
            }
        return instance_soot_ErroneousType;
    }

    protected void release_soot_ErroneousType()
    {
        instance_soot_ErroneousType = null;
    }

    public ExceptionFinder soot_dava_toolkits_base_finders_ExceptionFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_ExceptionFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_ExceptionFinder == null)
                    instance_soot_dava_toolkits_base_finders_ExceptionFinder = new ExceptionFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_ExceptionFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_ExceptionFinder()
    {
        instance_soot_dava_toolkits_base_finders_ExceptionFinder = null;
    }

    public FieldRWTagger soot_jimple_toolkits_pointer_FieldRWTagger()
    {
        if(instance_soot_jimple_toolkits_pointer_FieldRWTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_FieldRWTagger == null)
                    instance_soot_jimple_toolkits_pointer_FieldRWTagger = new FieldRWTagger(g);
            }
        return instance_soot_jimple_toolkits_pointer_FieldRWTagger;
    }

    protected void release_soot_jimple_toolkits_pointer_FieldRWTagger()
    {
        instance_soot_jimple_toolkits_pointer_FieldRWTagger = null;
    }

    public FloatType soot_FloatType()
    {
        if(instance_soot_FloatType == null)
            synchronized(this)
            {
                if(instance_soot_FloatType == null)
                    instance_soot_FloatType = new FloatType(g);
            }
        return instance_soot_FloatType;
    }

    protected void release_soot_FloatType()
    {
        instance_soot_FloatType = null;
    }

    public FullObjectSet soot_jimple_toolkits_pointer_FullObjectSet()
    {
        if(instance_soot_jimple_toolkits_pointer_FullObjectSet == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_FullObjectSet == null)
                    instance_soot_jimple_toolkits_pointer_FullObjectSet = new FullObjectSet(g);
            }
        return instance_soot_jimple_toolkits_pointer_FullObjectSet;
    }

    protected void release_soot_jimple_toolkits_pointer_FullObjectSet()
    {
        instance_soot_jimple_toolkits_pointer_FullObjectSet = null;
    }

    public Grimp soot_grimp_Grimp()
    {
        if(instance_soot_grimp_Grimp == null)
            synchronized(this)
            {
                if(instance_soot_grimp_Grimp == null)
                    instance_soot_grimp_Grimp = new Grimp(g);
            }
        return instance_soot_grimp_Grimp;
    }

    protected void release_soot_grimp_Grimp()
    {
        instance_soot_grimp_Grimp = null;
    }

    public IfFinder soot_dava_toolkits_base_finders_IfFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_IfFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_IfFinder == null)
                    instance_soot_dava_toolkits_base_finders_IfFinder = new IfFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_IfFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_IfFinder()
    {
        instance_soot_dava_toolkits_base_finders_IfFinder = null;
    }

    public IntType soot_IntType()
    {
        if(instance_soot_IntType == null)
            synchronized(this)
            {
                if(instance_soot_IntType == null)
                    instance_soot_IntType = new IntType(g);
            }
        return instance_soot_IntType;
    }

    protected void release_soot_IntType()
    {
        instance_soot_IntType = null;
    }

    public Jimple soot_jimple_Jimple()
    {
        if(instance_soot_jimple_Jimple == null)
            synchronized(this)
            {
                if(instance_soot_jimple_Jimple == null)
                    instance_soot_jimple_Jimple = new Jimple(g);
            }
        return instance_soot_jimple_Jimple;
    }

    protected void release_soot_jimple_Jimple()
    {
        instance_soot_jimple_Jimple = null;
    }

    public LabeledBlockFinder soot_dava_toolkits_base_finders_LabeledBlockFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_LabeledBlockFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_LabeledBlockFinder == null)
                    instance_soot_dava_toolkits_base_finders_LabeledBlockFinder = new LabeledBlockFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_LabeledBlockFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_LabeledBlockFinder()
    {
        instance_soot_dava_toolkits_base_finders_LabeledBlockFinder = null;
    }

    public LazyCodeMotion soot_jimple_toolkits_scalar_pre_LazyCodeMotion()
    {
        if(instance_soot_jimple_toolkits_scalar_pre_LazyCodeMotion == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_pre_LazyCodeMotion == null)
                    instance_soot_jimple_toolkits_scalar_pre_LazyCodeMotion = new LazyCodeMotion(g);
            }
        return instance_soot_jimple_toolkits_scalar_pre_LazyCodeMotion;
    }

    protected void release_soot_jimple_toolkits_scalar_pre_LazyCodeMotion()
    {
        instance_soot_jimple_toolkits_scalar_pre_LazyCodeMotion = null;
    }

    public LineNumberTagAggregator soot_tagkit_LineNumberTagAggregator()
    {
        if(instance_soot_tagkit_LineNumberTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_tagkit_LineNumberTagAggregator == null)
                    instance_soot_tagkit_LineNumberTagAggregator = new LineNumberTagAggregator(g);
            }
        return instance_soot_tagkit_LineNumberTagAggregator;
    }

    protected void release_soot_tagkit_LineNumberTagAggregator()
    {
        instance_soot_tagkit_LineNumberTagAggregator = null;
    }

    public InnerClassTagAggregator soot_tagkit_InnerClassTagAggregator()
    {
        if(instance_soot_tagkit_InnerClassTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_tagkit_InnerClassTagAggregator == null)
                    instance_soot_tagkit_InnerClassTagAggregator = new InnerClassTagAggregator(g);
            }
        return instance_soot_tagkit_InnerClassTagAggregator;
    }

    protected void release_soot_tagkit_InnerClassTagAggregator()
    {
        instance_soot_tagkit_InnerClassTagAggregator = null;
    }

    public LineNumberAdder soot_jimple_toolkits_annotation_LineNumberAdder()
    {
        if(instance_soot_jimple_toolkits_annotation_LineNumberAdder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_LineNumberAdder == null)
                    instance_soot_jimple_toolkits_annotation_LineNumberAdder = new LineNumberAdder(g);
            }
        return instance_soot_jimple_toolkits_annotation_LineNumberAdder;
    }

    protected void release_soot_jimple_toolkits_annotation_LineNumberAdder()
    {
        instance_soot_jimple_toolkits_annotation_LineNumberAdder = null;
    }

    public LoadStoreOptimizer soot_baf_toolkits_base_LoadStoreOptimizer()
    {
        if(instance_soot_baf_toolkits_base_LoadStoreOptimizer == null)
            synchronized(this)
            {
                if(instance_soot_baf_toolkits_base_LoadStoreOptimizer == null)
                    instance_soot_baf_toolkits_base_LoadStoreOptimizer = new LoadStoreOptimizer(g);
            }
        return instance_soot_baf_toolkits_base_LoadStoreOptimizer;
    }

    protected void release_soot_baf_toolkits_base_LoadStoreOptimizer()
    {
        instance_soot_baf_toolkits_base_LoadStoreOptimizer = null;
    }

    public StoreChainOptimizer soot_baf_toolkits_base_StoreChainOptimizer()
    {
        if(instance_soot_baf_toolkits_base_StoreChainOptimizer == null)
            synchronized(this)
            {
                if(instance_soot_baf_toolkits_base_StoreChainOptimizer == null)
                    instance_soot_baf_toolkits_base_StoreChainOptimizer = new StoreChainOptimizer(g);
            }
        return instance_soot_baf_toolkits_base_StoreChainOptimizer;
    }

    protected void release_soot_baf_toolkits_base_StoreChainOptimizer()
    {
        instance_soot_baf_toolkits_base_StoreChainOptimizer = null;
    }

    public LocalNameStandardizer soot_jimple_toolkits_scalar_LocalNameStandardizer()
    {
        if(instance_soot_jimple_toolkits_scalar_LocalNameStandardizer == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_LocalNameStandardizer == null)
                    instance_soot_jimple_toolkits_scalar_LocalNameStandardizer = new LocalNameStandardizer(g);
            }
        return instance_soot_jimple_toolkits_scalar_LocalNameStandardizer;
    }

    protected void release_soot_jimple_toolkits_scalar_LocalNameStandardizer()
    {
        instance_soot_jimple_toolkits_scalar_LocalNameStandardizer = null;
    }

    public LocalPacker soot_toolkits_scalar_LocalPacker()
    {
        if(instance_soot_toolkits_scalar_LocalPacker == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_LocalPacker == null)
                    instance_soot_toolkits_scalar_LocalPacker = new LocalPacker(g);
            }
        return instance_soot_toolkits_scalar_LocalPacker;
    }

    protected void release_soot_toolkits_scalar_LocalPacker()
    {
        instance_soot_toolkits_scalar_LocalPacker = null;
    }

    public LocalSplitter soot_toolkits_scalar_LocalSplitter()
    {
        if(instance_soot_toolkits_scalar_LocalSplitter == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_LocalSplitter == null)
                    instance_soot_toolkits_scalar_LocalSplitter = new LocalSplitter(g);
            }
        return instance_soot_toolkits_scalar_LocalSplitter;
    }

    protected void release_soot_toolkits_scalar_LocalSplitter()
    {
        instance_soot_toolkits_scalar_LocalSplitter = null;
    }

    public SharedInitializationLocalSplitter soot_toolkits_scalar_SharedInitializationLocalSplitter()
    {
        if(instance_soot_toolkits_scalar_SharedInitializationLocalSplitter == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_SharedInitializationLocalSplitter == null)
                    instance_soot_toolkits_scalar_SharedInitializationLocalSplitter = new SharedInitializationLocalSplitter(g);
            }
        return instance_soot_toolkits_scalar_SharedInitializationLocalSplitter;
    }

    protected void release_soot_toolkits_scalar_SharedInitializationLocalSplitter()
    {
        instance_soot_toolkits_scalar_SharedInitializationLocalSplitter = null;
    }

    public FlowSensitiveConstantPropagator soot_toolkits_scalar_FlowSensitiveConstantPropagator()
    {
        if(instance_soot_toolkits_scalar_FlowSensitiveConstantPropagator == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_FlowSensitiveConstantPropagator == null)
                    instance_soot_toolkits_scalar_FlowSensitiveConstantPropagator = new FlowSensitiveConstantPropagator(g);
            }
        return instance_soot_toolkits_scalar_FlowSensitiveConstantPropagator;
    }

    protected void release_soot_toolkits_scalar_FlowSensitiveConstantPropagator()
    {
        instance_soot_toolkits_scalar_FlowSensitiveConstantPropagator = null;
    }

    public Long2ndHalfType soot_coffi_Long2ndHalfType()
    {
        if(instance_soot_coffi_Long2ndHalfType == null)
            synchronized(this)
            {
                if(instance_soot_coffi_Long2ndHalfType == null)
                    instance_soot_coffi_Long2ndHalfType = new Long2ndHalfType(g);
            }
        return instance_soot_coffi_Long2ndHalfType;
    }

    protected void release_soot_coffi_Long2ndHalfType()
    {
        instance_soot_coffi_Long2ndHalfType = null;
    }

    public LongType soot_LongType()
    {
        if(instance_soot_LongType == null)
            synchronized(this)
            {
                if(instance_soot_LongType == null)
                    instance_soot_LongType = new LongType(g);
            }
        return instance_soot_LongType;
    }

    protected void release_soot_LongType()
    {
        instance_soot_LongType = null;
    }

    public MonitorConverter soot_dava_toolkits_base_misc_MonitorConverter()
    {
        if(instance_soot_dava_toolkits_base_misc_MonitorConverter == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_misc_MonitorConverter == null)
                    instance_soot_dava_toolkits_base_misc_MonitorConverter = new MonitorConverter(g);
            }
        return instance_soot_dava_toolkits_base_misc_MonitorConverter;
    }

    protected void release_soot_dava_toolkits_base_misc_MonitorConverter()
    {
        instance_soot_dava_toolkits_base_misc_MonitorConverter = null;
    }

    public NopEliminator soot_jimple_toolkits_scalar_NopEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_NopEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_NopEliminator == null)
                    instance_soot_jimple_toolkits_scalar_NopEliminator = new NopEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_NopEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_NopEliminator()
    {
        instance_soot_jimple_toolkits_scalar_NopEliminator = null;
    }

    public NullConstant soot_jimple_NullConstant()
    {
        if(instance_soot_jimple_NullConstant == null)
            synchronized(this)
            {
                if(instance_soot_jimple_NullConstant == null)
                    instance_soot_jimple_NullConstant = new NullConstant(g);
            }
        return instance_soot_jimple_NullConstant;
    }

    protected void release_soot_jimple_NullConstant()
    {
        instance_soot_jimple_NullConstant = null;
    }

    public NullPointerChecker soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker()
    {
        if(instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker == null)
                    instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker = new NullPointerChecker(g);
            }
        return instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker;
    }

    protected void release_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker()
    {
        instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker = null;
    }

    public NullType soot_NullType()
    {
        if(instance_soot_NullType == null)
            synchronized(this)
            {
                if(instance_soot_NullType == null)
                    instance_soot_NullType = new NullType(g);
            }
        return instance_soot_NullType;
    }

    protected void release_soot_NullType()
    {
        instance_soot_NullType = null;
    }

    public PackageNamer soot_dava_toolkits_base_misc_PackageNamer()
    {
        if(instance_soot_dava_toolkits_base_misc_PackageNamer == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_misc_PackageNamer == null)
                    instance_soot_dava_toolkits_base_misc_PackageNamer = new PackageNamer(g);
            }
        return instance_soot_dava_toolkits_base_misc_PackageNamer;
    }

    protected void release_soot_dava_toolkits_base_misc_PackageNamer()
    {
        instance_soot_dava_toolkits_base_misc_PackageNamer = null;
    }

    public PackManager soot_PackManager()
    {
        if(instance_soot_PackManager == null)
            synchronized(this)
            {
                if(instance_soot_PackManager == null)
                    instance_soot_PackManager = new PackManager(g);
            }
        return instance_soot_PackManager;
    }

    protected void release_soot_PackManager()
    {
        instance_soot_PackManager = null;
    }

    public PeepholeOptimizer soot_baf_toolkits_base_PeepholeOptimizer()
    {
        if(instance_soot_baf_toolkits_base_PeepholeOptimizer == null)
            synchronized(this)
            {
                if(instance_soot_baf_toolkits_base_PeepholeOptimizer == null)
                    instance_soot_baf_toolkits_base_PeepholeOptimizer = new PeepholeOptimizer(g);
            }
        return instance_soot_baf_toolkits_base_PeepholeOptimizer;
    }

    protected void release_soot_baf_toolkits_base_PeepholeOptimizer()
    {
        instance_soot_baf_toolkits_base_PeepholeOptimizer = null;
    }

    public ProfilingGenerator soot_jimple_toolkits_annotation_profiling_ProfilingGenerator()
    {
        if(instance_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator == null)
                    instance_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator = new ProfilingGenerator(g);
            }
        return instance_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator;
    }

    protected void release_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator()
    {
        instance_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator = null;
    }

    public RectangularArrayFinder soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder()
    {
        if(instance_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder == null)
                    instance_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder = new RectangularArrayFinder(g);
            }
        return instance_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder;
    }

    protected void release_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder()
    {
        instance_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder = null;
    }

    public RefType soot_RefType()
    {
        if(instance_soot_RefType == null)
            synchronized(this)
            {
                if(instance_soot_RefType == null)
                    instance_soot_RefType = new RefType(g);
            }
        return instance_soot_RefType;
    }

    protected void release_soot_RefType()
    {
        instance_soot_RefType = null;
    }

    public ModuleRefType soot_ModuleRefType()
    {
        if(instance_soot_ModuleRefType == null)
            synchronized(this)
            {
                if(instance_soot_ModuleRefType == null)
                    instance_soot_ModuleRefType = new ModuleRefType(g);
            }
        return instance_soot_ModuleRefType;
    }

    protected void release_soot_ModuleRefType()
    {
        instance_soot_ModuleRefType = null;
    }

    public Scene soot_Scene()
    {
        if(instance_soot_Scene == null)
            synchronized(this)
            {
                if(instance_soot_Scene == null)
                    instance_soot_Scene = new Scene(g);
            }
        return instance_soot_Scene;
    }

    protected void release_soot_Scene()
    {
        instance_soot_Scene = null;
    }

    public ModuleScene soot_ModuleScene()
    {
        if(instance_soot_ModuleScene == null)
            synchronized(this)
            {
                if(instance_soot_ModuleScene == null)
                    instance_soot_ModuleScene = new ModuleScene(g);
            }
        return instance_soot_ModuleScene;
    }

    protected void release_soot_ModuleScene()
    {
        instance_soot_ModuleScene = null;
    }

    public ModuleUtil soot_ModuleUtil()
    {
        if(instance_soot_ModuleUtil == null)
            synchronized(this)
            {
                if(instance_soot_ModuleUtil == null)
                    instance_soot_ModuleUtil = new ModuleUtil(g);
            }
        return instance_soot_ModuleUtil;
    }

    protected void release_soot_ModuleUtil()
    {
        instance_soot_ModuleUtil = null;
    }

    public SequenceFinder soot_dava_toolkits_base_finders_SequenceFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_SequenceFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_SequenceFinder == null)
                    instance_soot_dava_toolkits_base_finders_SequenceFinder = new SequenceFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_SequenceFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_SequenceFinder()
    {
        instance_soot_dava_toolkits_base_finders_SequenceFinder = null;
    }

    public Shimple soot_shimple_Shimple()
    {
        if(instance_soot_shimple_Shimple == null)
            synchronized(this)
            {
                if(instance_soot_shimple_Shimple == null)
                    instance_soot_shimple_Shimple = new Shimple(g);
            }
        return instance_soot_shimple_Shimple;
    }

    protected void release_soot_shimple_Shimple()
    {
        instance_soot_shimple_Shimple = null;
    }

    public ShimpleTransformer soot_shimple_ShimpleTransformer()
    {
        if(instance_soot_shimple_ShimpleTransformer == null)
            synchronized(this)
            {
                if(instance_soot_shimple_ShimpleTransformer == null)
                    instance_soot_shimple_ShimpleTransformer = new ShimpleTransformer(g);
            }
        return instance_soot_shimple_ShimpleTransformer;
    }

    protected void release_soot_shimple_ShimpleTransformer()
    {
        instance_soot_shimple_ShimpleTransformer = null;
    }

    public SConstantPropagatorAndFolder soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder()
    {
        if(instance_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder == null)
            synchronized(this)
            {
                if(instance_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder == null)
                    instance_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder = new SConstantPropagatorAndFolder(g);
            }
        return instance_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder;
    }

    protected void release_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder()
    {
        instance_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder = null;
    }

    public ShortType soot_ShortType()
    {
        if(instance_soot_ShortType == null)
            synchronized(this)
            {
                if(instance_soot_ShortType == null)
                    instance_soot_ShortType = new ShortType(g);
            }
        return instance_soot_ShortType;
    }

    protected void release_soot_ShortType()
    {
        instance_soot_ShortType = null;
    }

    public SideEffectTagger soot_jimple_toolkits_pointer_SideEffectTagger()
    {
        if(instance_soot_jimple_toolkits_pointer_SideEffectTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_SideEffectTagger == null)
                    instance_soot_jimple_toolkits_pointer_SideEffectTagger = new SideEffectTagger(g);
            }
        return instance_soot_jimple_toolkits_pointer_SideEffectTagger;
    }

    protected void release_soot_jimple_toolkits_pointer_SideEffectTagger()
    {
        instance_soot_jimple_toolkits_pointer_SideEffectTagger = null;
    }

    public SparkTransformer soot_jimple_spark_SparkTransformer()
    {
        if(instance_soot_jimple_spark_SparkTransformer == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_SparkTransformer == null)
                    instance_soot_jimple_spark_SparkTransformer = new SparkTransformer(g);
            }
        return instance_soot_jimple_spark_SparkTransformer;
    }

    protected void release_soot_jimple_spark_SparkTransformer()
    {
        instance_soot_jimple_spark_SparkTransformer = null;
    }

    public StaticInliner soot_jimple_toolkits_invoke_StaticInliner()
    {
        if(instance_soot_jimple_toolkits_invoke_StaticInliner == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_invoke_StaticInliner == null)
                    instance_soot_jimple_toolkits_invoke_StaticInliner = new StaticInliner(g);
            }
        return instance_soot_jimple_toolkits_invoke_StaticInliner;
    }

    protected void release_soot_jimple_toolkits_invoke_StaticInliner()
    {
        instance_soot_jimple_toolkits_invoke_StaticInliner = null;
    }

    public StaticMethodBinder soot_jimple_toolkits_invoke_StaticMethodBinder()
    {
        if(instance_soot_jimple_toolkits_invoke_StaticMethodBinder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_invoke_StaticMethodBinder == null)
                    instance_soot_jimple_toolkits_invoke_StaticMethodBinder = new StaticMethodBinder(g);
            }
        return instance_soot_jimple_toolkits_invoke_StaticMethodBinder;
    }

    protected void release_soot_jimple_toolkits_invoke_StaticMethodBinder()
    {
        instance_soot_jimple_toolkits_invoke_StaticMethodBinder = null;
    }

    public StmtAddressType soot_StmtAddressType()
    {
        if(instance_soot_StmtAddressType == null)
            synchronized(this)
            {
                if(instance_soot_StmtAddressType == null)
                    instance_soot_StmtAddressType = new StmtAddressType(g);
            }
        return instance_soot_StmtAddressType;
    }

    protected void release_soot_StmtAddressType()
    {
        instance_soot_StmtAddressType = null;
    }

    public SwitchFinder soot_dava_toolkits_base_finders_SwitchFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_SwitchFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_SwitchFinder == null)
                    instance_soot_dava_toolkits_base_finders_SwitchFinder = new SwitchFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_SwitchFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_SwitchFinder()
    {
        instance_soot_dava_toolkits_base_finders_SwitchFinder = null;
    }

    public SynchronizedBlockFinder soot_dava_toolkits_base_finders_SynchronizedBlockFinder()
    {
        if(instance_soot_dava_toolkits_base_finders_SynchronizedBlockFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_finders_SynchronizedBlockFinder == null)
                    instance_soot_dava_toolkits_base_finders_SynchronizedBlockFinder = new SynchronizedBlockFinder(g);
            }
        return instance_soot_dava_toolkits_base_finders_SynchronizedBlockFinder;
    }

    protected void release_soot_dava_toolkits_base_finders_SynchronizedBlockFinder()
    {
        instance_soot_dava_toolkits_base_finders_SynchronizedBlockFinder = null;
    }

    public ThrowFinder soot_dava_toolkits_base_misc_ThrowFinder()
    {
        if(instance_soot_dava_toolkits_base_misc_ThrowFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_misc_ThrowFinder == null)
                    instance_soot_dava_toolkits_base_misc_ThrowFinder = new ThrowFinder(g);
            }
        return instance_soot_dava_toolkits_base_misc_ThrowFinder;
    }

    protected void release_soot_dava_toolkits_base_misc_ThrowFinder()
    {
        instance_soot_dava_toolkits_base_misc_ThrowFinder = null;
    }

    public ThrowNullConverter soot_dava_toolkits_base_misc_ThrowNullConverter()
    {
        if(instance_soot_dava_toolkits_base_misc_ThrowNullConverter == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_misc_ThrowNullConverter == null)
                    instance_soot_dava_toolkits_base_misc_ThrowNullConverter = new ThrowNullConverter(g);
            }
        return instance_soot_dava_toolkits_base_misc_ThrowNullConverter;
    }

    protected void release_soot_dava_toolkits_base_misc_ThrowNullConverter()
    {
        instance_soot_dava_toolkits_base_misc_ThrowNullConverter = null;
    }

    public Timers soot_Timers()
    {
        if(instance_soot_Timers == null)
            synchronized(this)
            {
                if(instance_soot_Timers == null)
                    instance_soot_Timers = new Timers(g);
            }
        return instance_soot_Timers;
    }

    protected void release_soot_Timers()
    {
        instance_soot_Timers = null;
    }

    public TryContentsFinder soot_dava_toolkits_base_AST_TryContentsFinder()
    {
        if(instance_soot_dava_toolkits_base_AST_TryContentsFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_AST_TryContentsFinder == null)
                    instance_soot_dava_toolkits_base_AST_TryContentsFinder = new TryContentsFinder(g);
            }
        return instance_soot_dava_toolkits_base_AST_TryContentsFinder;
    }

    protected void release_soot_dava_toolkits_base_AST_TryContentsFinder()
    {
        instance_soot_dava_toolkits_base_AST_TryContentsFinder = null;
    }

    public TypeAssigner soot_jimple_toolkits_typing_TypeAssigner()
    {
        if(instance_soot_jimple_toolkits_typing_TypeAssigner == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_typing_TypeAssigner == null)
                    instance_soot_jimple_toolkits_typing_TypeAssigner = new TypeAssigner(g);
            }
        return instance_soot_jimple_toolkits_typing_TypeAssigner;
    }

    protected void release_soot_jimple_toolkits_typing_TypeAssigner()
    {
        instance_soot_jimple_toolkits_typing_TypeAssigner = null;
    }

    public UnconditionalBranchFolder soot_jimple_toolkits_scalar_UnconditionalBranchFolder()
    {
        if(instance_soot_jimple_toolkits_scalar_UnconditionalBranchFolder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_UnconditionalBranchFolder == null)
                    instance_soot_jimple_toolkits_scalar_UnconditionalBranchFolder = new UnconditionalBranchFolder(g);
            }
        return instance_soot_jimple_toolkits_scalar_UnconditionalBranchFolder;
    }

    protected void release_soot_jimple_toolkits_scalar_UnconditionalBranchFolder()
    {
        instance_soot_jimple_toolkits_scalar_UnconditionalBranchFolder = null;
    }

    public ConstantCastEliminator soot_jimple_toolkits_scalar_ConstantCastEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_ConstantCastEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_ConstantCastEliminator == null)
                    instance_soot_jimple_toolkits_scalar_ConstantCastEliminator = new ConstantCastEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_ConstantCastEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_ConstantCastEliminator()
    {
        instance_soot_jimple_toolkits_scalar_ConstantCastEliminator = null;
    }

    public IdentityCastEliminator soot_jimple_toolkits_scalar_IdentityCastEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_IdentityCastEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_IdentityCastEliminator == null)
                    instance_soot_jimple_toolkits_scalar_IdentityCastEliminator = new IdentityCastEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_IdentityCastEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_IdentityCastEliminator()
    {
        instance_soot_jimple_toolkits_scalar_IdentityCastEliminator = null;
    }

    public FieldStaticnessCorrector soot_jimple_toolkits_scalar_FieldStaticnessCorrector()
    {
        if(instance_soot_jimple_toolkits_scalar_FieldStaticnessCorrector == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_FieldStaticnessCorrector == null)
                    instance_soot_jimple_toolkits_scalar_FieldStaticnessCorrector = new FieldStaticnessCorrector(g);
            }
        return instance_soot_jimple_toolkits_scalar_FieldStaticnessCorrector;
    }

    protected void release_soot_jimple_toolkits_scalar_FieldStaticnessCorrector()
    {
        instance_soot_jimple_toolkits_scalar_FieldStaticnessCorrector = null;
    }

    public MethodStaticnessCorrector soot_jimple_toolkits_scalar_MethodStaticnessCorrector()
    {
        if(instance_soot_jimple_toolkits_scalar_MethodStaticnessCorrector == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_MethodStaticnessCorrector == null)
                    instance_soot_jimple_toolkits_scalar_MethodStaticnessCorrector = new MethodStaticnessCorrector(g);
            }
        return instance_soot_jimple_toolkits_scalar_MethodStaticnessCorrector;
    }

    protected void release_soot_jimple_toolkits_scalar_MethodStaticnessCorrector()
    {
        instance_soot_jimple_toolkits_scalar_MethodStaticnessCorrector = null;
    }

    public IdentityOperationEliminator soot_jimple_toolkits_scalar_IdentityOperationEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_IdentityOperationEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_IdentityOperationEliminator == null)
                    instance_soot_jimple_toolkits_scalar_IdentityOperationEliminator = new IdentityOperationEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_IdentityOperationEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_IdentityOperationEliminator()
    {
        instance_soot_jimple_toolkits_scalar_IdentityOperationEliminator = null;
    }

    public UnknownType soot_UnknownType()
    {
        if(instance_soot_UnknownType == null)
            synchronized(this)
            {
                if(instance_soot_UnknownType == null)
                    instance_soot_UnknownType = new UnknownType(g);
            }
        return instance_soot_UnknownType;
    }

    protected void release_soot_UnknownType()
    {
        instance_soot_UnknownType = null;
    }

    public UnreachableCodeEliminator soot_jimple_toolkits_scalar_UnreachableCodeEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_UnreachableCodeEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_UnreachableCodeEliminator == null)
                    instance_soot_jimple_toolkits_scalar_UnreachableCodeEliminator = new UnreachableCodeEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_UnreachableCodeEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_UnreachableCodeEliminator()
    {
        instance_soot_jimple_toolkits_scalar_UnreachableCodeEliminator = null;
    }

    public UnusedLocalEliminator soot_toolkits_scalar_UnusedLocalEliminator()
    {
        if(instance_soot_toolkits_scalar_UnusedLocalEliminator == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_UnusedLocalEliminator == null)
                    instance_soot_toolkits_scalar_UnusedLocalEliminator = new UnusedLocalEliminator(g);
            }
        return instance_soot_toolkits_scalar_UnusedLocalEliminator;
    }

    protected void release_soot_toolkits_scalar_UnusedLocalEliminator()
    {
        instance_soot_toolkits_scalar_UnusedLocalEliminator = null;
    }

    public UnusuableType soot_coffi_UnusuableType()
    {
        if(instance_soot_coffi_UnusuableType == null)
            synchronized(this)
            {
                if(instance_soot_coffi_UnusuableType == null)
                    instance_soot_coffi_UnusuableType = new UnusuableType(g);
            }
        return instance_soot_coffi_UnusuableType;
    }

    protected void release_soot_coffi_UnusuableType()
    {
        instance_soot_coffi_UnusuableType = null;
    }

    public UselessTryRemover soot_dava_toolkits_base_AST_UselessTryRemover()
    {
        if(instance_soot_dava_toolkits_base_AST_UselessTryRemover == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_AST_UselessTryRemover == null)
                    instance_soot_dava_toolkits_base_AST_UselessTryRemover = new UselessTryRemover(g);
            }
        return instance_soot_dava_toolkits_base_AST_UselessTryRemover;
    }

    protected void release_soot_dava_toolkits_base_AST_UselessTryRemover()
    {
        instance_soot_dava_toolkits_base_AST_UselessTryRemover = null;
    }

    public VoidType soot_VoidType()
    {
        if(instance_soot_VoidType == null)
            synchronized(this)
            {
                if(instance_soot_VoidType == null)
                    instance_soot_VoidType = new VoidType(g);
            }
        return instance_soot_VoidType;
    }

    protected void release_soot_VoidType()
    {
        instance_soot_VoidType = null;
    }

    public WordType soot_baf_WordType()
    {
        if(instance_soot_baf_WordType == null)
            synchronized(this)
            {
                if(instance_soot_baf_WordType == null)
                    instance_soot_baf_WordType = new WordType(g);
            }
        return instance_soot_baf_WordType;
    }

    protected void release_soot_baf_WordType()
    {
        instance_soot_baf_WordType = null;
    }

    public FieldReadTagAggregator soot_jimple_spark_fieldrw_FieldReadTagAggregator()
    {
        if(instance_soot_jimple_spark_fieldrw_FieldReadTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_fieldrw_FieldReadTagAggregator == null)
                    instance_soot_jimple_spark_fieldrw_FieldReadTagAggregator = new FieldReadTagAggregator(g);
            }
        return instance_soot_jimple_spark_fieldrw_FieldReadTagAggregator;
    }

    protected void release_soot_jimple_spark_fieldrw_FieldReadTagAggregator()
    {
        instance_soot_jimple_spark_fieldrw_FieldReadTagAggregator = null;
    }

    public FieldWriteTagAggregator soot_jimple_spark_fieldrw_FieldWriteTagAggregator()
    {
        if(instance_soot_jimple_spark_fieldrw_FieldWriteTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_fieldrw_FieldWriteTagAggregator == null)
                    instance_soot_jimple_spark_fieldrw_FieldWriteTagAggregator = new FieldWriteTagAggregator(g);
            }
        return instance_soot_jimple_spark_fieldrw_FieldWriteTagAggregator;
    }

    protected void release_soot_jimple_spark_fieldrw_FieldWriteTagAggregator()
    {
        instance_soot_jimple_spark_fieldrw_FieldWriteTagAggregator = null;
    }

    public FieldTagAggregator soot_jimple_spark_fieldrw_FieldTagAggregator()
    {
        if(instance_soot_jimple_spark_fieldrw_FieldTagAggregator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_fieldrw_FieldTagAggregator == null)
                    instance_soot_jimple_spark_fieldrw_FieldTagAggregator = new FieldTagAggregator(g);
            }
        return instance_soot_jimple_spark_fieldrw_FieldTagAggregator;
    }

    protected void release_soot_jimple_spark_fieldrw_FieldTagAggregator()
    {
        instance_soot_jimple_spark_fieldrw_FieldTagAggregator = null;
    }

    public EntryPoints soot_EntryPoints()
    {
        if(instance_soot_EntryPoints == null)
            synchronized(this)
            {
                if(instance_soot_EntryPoints == null)
                    instance_soot_EntryPoints = new EntryPoints(g);
            }
        return instance_soot_EntryPoints;
    }

    protected void release_soot_EntryPoints()
    {
        instance_soot_EntryPoints = null;
    }

    public CallGraphTagger soot_jimple_toolkits_annotation_callgraph_CallGraphTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger == null)
                    instance_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger = new CallGraphTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger()
    {
        instance_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger = null;
    }

    public NullPointerColorer soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer()
    {
        if(instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer == null)
                    instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer = new NullPointerColorer(g);
            }
        return instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer;
    }

    protected void release_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer()
    {
        instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer = null;
    }

    public ParityTagger soot_jimple_toolkits_annotation_parity_ParityTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_parity_ParityTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_parity_ParityTagger == null)
                    instance_soot_jimple_toolkits_annotation_parity_ParityTagger = new ParityTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_parity_ParityTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_parity_ParityTagger()
    {
        instance_soot_jimple_toolkits_annotation_parity_ParityTagger = null;
    }

    public UnreachableMethodsTagger soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger == null)
                    instance_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger = new UnreachableMethodsTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger()
    {
        instance_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger = null;
    }

    public UnreachableFieldsTagger soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger == null)
                    instance_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger = new UnreachableFieldsTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger()
    {
        instance_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger = null;
    }

    public TightestQualifiersTagger soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger == null)
                    instance_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger = new TightestQualifiersTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger()
    {
        instance_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger = null;
    }

    public ParameterAliasTagger soot_jimple_toolkits_pointer_ParameterAliasTagger()
    {
        if(instance_soot_jimple_toolkits_pointer_ParameterAliasTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_pointer_ParameterAliasTagger == null)
                    instance_soot_jimple_toolkits_pointer_ParameterAliasTagger = new ParameterAliasTagger(g);
            }
        return instance_soot_jimple_toolkits_pointer_ParameterAliasTagger;
    }

    protected void release_soot_jimple_toolkits_pointer_ParameterAliasTagger()
    {
        instance_soot_jimple_toolkits_pointer_ParameterAliasTagger = null;
    }

    public ReachingDefsTagger soot_jimple_toolkits_annotation_defs_ReachingDefsTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger == null)
                    instance_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger = new ReachingDefsTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger()
    {
        instance_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger = null;
    }

    public LiveVarsTagger soot_jimple_toolkits_annotation_liveness_LiveVarsTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger == null)
                    instance_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger = new LiveVarsTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger()
    {
        instance_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger = null;
    }

    public InteractionHandler soot_toolkits_graph_interaction_InteractionHandler()
    {
        if(instance_soot_toolkits_graph_interaction_InteractionHandler == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_graph_interaction_InteractionHandler == null)
                    instance_soot_toolkits_graph_interaction_InteractionHandler = new InteractionHandler(g);
            }
        return instance_soot_toolkits_graph_interaction_InteractionHandler;
    }

    protected void release_soot_toolkits_graph_interaction_InteractionHandler()
    {
        instance_soot_toolkits_graph_interaction_InteractionHandler = null;
    }

    public LoopInvariantFinder soot_jimple_toolkits_annotation_logic_LoopInvariantFinder()
    {
        if(instance_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder == null)
                    instance_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder = new LoopInvariantFinder(g);
            }
        return instance_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder;
    }

    protected void release_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder()
    {
        instance_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder = null;
    }

    public AvailExprTagger soot_jimple_toolkits_annotation_AvailExprTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_AvailExprTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_AvailExprTagger == null)
                    instance_soot_jimple_toolkits_annotation_AvailExprTagger = new AvailExprTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_AvailExprTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_AvailExprTagger()
    {
        instance_soot_jimple_toolkits_annotation_AvailExprTagger = null;
    }

    public PhaseDumper soot_util_PhaseDumper()
    {
        if(instance_soot_util_PhaseDumper == null)
            synchronized(this)
            {
                if(instance_soot_util_PhaseDumper == null)
                    instance_soot_util_PhaseDumper = new PhaseDumper(g);
            }
        return instance_soot_util_PhaseDumper;
    }

    protected void release_soot_util_PhaseDumper()
    {
        instance_soot_util_PhaseDumper = null;
    }

    public AltClassLoader soot_util_cfgcmd_AltClassLoader()
    {
        if(instance_soot_util_cfgcmd_AltClassLoader == null)
            synchronized(this)
            {
                if(instance_soot_util_cfgcmd_AltClassLoader == null)
                    instance_soot_util_cfgcmd_AltClassLoader = new AltClassLoader(g);
            }
        return instance_soot_util_cfgcmd_AltClassLoader;
    }

    protected void release_soot_util_cfgcmd_AltClassLoader()
    {
        instance_soot_util_cfgcmd_AltClassLoader = null;
    }

    public soot.toolkits.exceptions.ThrowableSet.Manager soot_toolkits_exceptions_ThrowableSet_Manager()
    {
        if(instance_soot_toolkits_exceptions_ThrowableSet_Manager == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_exceptions_ThrowableSet_Manager == null)
                    instance_soot_toolkits_exceptions_ThrowableSet_Manager = new soot.toolkits.exceptions.ThrowableSet.Manager(g);
            }
        return instance_soot_toolkits_exceptions_ThrowableSet_Manager;
    }

    protected void release_soot_toolkits_exceptions_ThrowableSet_Manager()
    {
        instance_soot_toolkits_exceptions_ThrowableSet_Manager = null;
    }

    public UnitThrowAnalysis soot_toolkits_exceptions_UnitThrowAnalysis()
    {
        if(instance_soot_toolkits_exceptions_UnitThrowAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_exceptions_UnitThrowAnalysis == null)
                    instance_soot_toolkits_exceptions_UnitThrowAnalysis = new UnitThrowAnalysis(g);
            }
        return instance_soot_toolkits_exceptions_UnitThrowAnalysis;
    }

    protected void release_soot_toolkits_exceptions_UnitThrowAnalysis()
    {
        instance_soot_toolkits_exceptions_UnitThrowAnalysis = null;
    }

    public DalvikThrowAnalysis soot_dexpler_DalvikThrowAnalysis()
    {
        if(instance_soot_dexpler_DalvikThrowAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_dexpler_DalvikThrowAnalysis == null)
                    instance_soot_dexpler_DalvikThrowAnalysis = new DalvikThrowAnalysis(g);
            }
        return instance_soot_dexpler_DalvikThrowAnalysis;
    }

    protected void release_soot_dexpler_DalvikThrowAnalysis()
    {
        instance_soot_dexpler_DalvikThrowAnalysis = null;
    }

    public DexFileProvider soot_dexpler_DexFileProvider()
    {
        if(instance_soot_dexpler_DexFileProvider == null)
            synchronized(this)
            {
                if(instance_soot_dexpler_DexFileProvider == null)
                    instance_soot_dexpler_DexFileProvider = new DexFileProvider(g);
            }
        return instance_soot_dexpler_DexFileProvider;
    }

    protected void release_soot_dexpler_DexFileProvider()
    {
        instance_soot_dexpler_DexFileProvider = null;
    }

    public PedanticThrowAnalysis soot_toolkits_exceptions_PedanticThrowAnalysis()
    {
        if(instance_soot_toolkits_exceptions_PedanticThrowAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_exceptions_PedanticThrowAnalysis == null)
                    instance_soot_toolkits_exceptions_PedanticThrowAnalysis = new PedanticThrowAnalysis(g);
            }
        return instance_soot_toolkits_exceptions_PedanticThrowAnalysis;
    }

    protected void release_soot_toolkits_exceptions_PedanticThrowAnalysis()
    {
        instance_soot_toolkits_exceptions_PedanticThrowAnalysis = null;
    }

    public TrapTightener soot_toolkits_exceptions_TrapTightener()
    {
        if(instance_soot_toolkits_exceptions_TrapTightener == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_exceptions_TrapTightener == null)
                    instance_soot_toolkits_exceptions_TrapTightener = new TrapTightener(g);
            }
        return instance_soot_toolkits_exceptions_TrapTightener;
    }

    protected void release_soot_toolkits_exceptions_TrapTightener()
    {
        instance_soot_toolkits_exceptions_TrapTightener = null;
    }

    public DuplicateCatchAllTrapRemover soot_toolkits_exceptions_DuplicateCatchAllTrapRemover()
    {
        if(instance_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover == null)
                    instance_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover = new DuplicateCatchAllTrapRemover(g);
            }
        return instance_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover;
    }

    protected void release_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover()
    {
        instance_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover = null;
    }

    public DotnetThrowAnalysis soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis()
    {
        if(instance_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis == null)
                    instance_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis = new DotnetThrowAnalysis(g);
            }
        return instance_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis;
    }

    protected void release_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis()
    {
        instance_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis = null;
    }

    public CallGraphGrapher soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher()
    {
        if(instance_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher == null)
                    instance_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher = new CallGraphGrapher(g);
            }
        return instance_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher;
    }

    protected void release_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher()
    {
        instance_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher = null;
    }

    public SootResolver soot_SootResolver()
    {
        if(instance_soot_SootResolver == null)
            synchronized(this)
            {
                if(instance_soot_SootResolver == null)
                    instance_soot_SootResolver = new SootResolver(g);
            }
        return instance_soot_SootResolver;
    }

    protected void release_soot_SootResolver()
    {
        instance_soot_SootResolver = null;
    }

    public SootModuleResolver soot_SootModuleResolver()
    {
        if(instance_soot_SootModuleResolver == null)
            synchronized(this)
            {
                if(instance_soot_SootModuleResolver == null)
                    instance_soot_SootModuleResolver = new SootModuleResolver(g);
            }
        return instance_soot_SootModuleResolver;
    }

    protected void release_soot_SootModuleResolver()
    {
        instance_soot_SootModuleResolver = null;
    }

    public InitialResolver soot_javaToJimple_InitialResolver()
    {
        if(instance_soot_javaToJimple_InitialResolver == null)
            synchronized(this)
            {
                if(instance_soot_javaToJimple_InitialResolver == null)
                    instance_soot_javaToJimple_InitialResolver = new InitialResolver(g);
            }
        return instance_soot_javaToJimple_InitialResolver;
    }

    protected void release_soot_javaToJimple_InitialResolver()
    {
        instance_soot_javaToJimple_InitialResolver = null;
    }

    public PaddleHook soot_jimple_paddle_PaddleHook()
    {
        if(instance_soot_jimple_paddle_PaddleHook == null)
            synchronized(this)
            {
                if(instance_soot_jimple_paddle_PaddleHook == null)
                    instance_soot_jimple_paddle_PaddleHook = new PaddleHook(g);
            }
        return instance_soot_jimple_paddle_PaddleHook;
    }

    protected void release_soot_jimple_paddle_PaddleHook()
    {
        instance_soot_jimple_paddle_PaddleHook = null;
    }

    public DominatorsTagger soot_jimple_toolkits_annotation_DominatorsTagger()
    {
        if(instance_soot_jimple_toolkits_annotation_DominatorsTagger == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_DominatorsTagger == null)
                    instance_soot_jimple_toolkits_annotation_DominatorsTagger = new DominatorsTagger(g);
            }
        return instance_soot_jimple_toolkits_annotation_DominatorsTagger;
    }

    protected void release_soot_jimple_toolkits_annotation_DominatorsTagger()
    {
        instance_soot_jimple_toolkits_annotation_DominatorsTagger = null;
    }

    public PurityAnalysis soot_jimple_toolkits_annotation_purity_PurityAnalysis()
    {
        if(instance_soot_jimple_toolkits_annotation_purity_PurityAnalysis == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_purity_PurityAnalysis == null)
                    instance_soot_jimple_toolkits_annotation_purity_PurityAnalysis = new PurityAnalysis(g);
            }
        return instance_soot_jimple_toolkits_annotation_purity_PurityAnalysis;
    }

    protected void release_soot_jimple_toolkits_annotation_purity_PurityAnalysis()
    {
        instance_soot_jimple_toolkits_annotation_purity_PurityAnalysis = null;
    }

    public CondTransformer soot_javaToJimple_toolkits_CondTransformer()
    {
        if(instance_soot_javaToJimple_toolkits_CondTransformer == null)
            synchronized(this)
            {
                if(instance_soot_javaToJimple_toolkits_CondTransformer == null)
                    instance_soot_javaToJimple_toolkits_CondTransformer = new CondTransformer(g);
            }
        return instance_soot_javaToJimple_toolkits_CondTransformer;
    }

    protected void release_soot_javaToJimple_toolkits_CondTransformer()
    {
        instance_soot_javaToJimple_toolkits_CondTransformer = null;
    }

    public UselessLabelFinder soot_dava_toolkits_base_AST_transformations_UselessLabelFinder()
    {
        if(instance_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder == null)
                    instance_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder = new UselessLabelFinder(g);
            }
        return instance_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder;
    }

    protected void release_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder()
    {
        instance_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder = null;
    }

    public DavaStaticBlockCleaner soot_dava_DavaStaticBlockCleaner()
    {
        if(instance_soot_dava_DavaStaticBlockCleaner == null)
            synchronized(this)
            {
                if(instance_soot_dava_DavaStaticBlockCleaner == null)
                    instance_soot_dava_DavaStaticBlockCleaner = new DavaStaticBlockCleaner(g);
            }
        return instance_soot_dava_DavaStaticBlockCleaner;
    }

    protected void release_soot_dava_DavaStaticBlockCleaner()
    {
        instance_soot_dava_DavaStaticBlockCleaner = null;
    }

    public ClosestAbruptTargetFinder soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder()
    {
        if(instance_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder == null)
            synchronized(this)
            {
                if(instance_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder == null)
                    instance_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder = new ClosestAbruptTargetFinder(g);
            }
        return instance_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder;
    }

    protected void release_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder()
    {
        instance_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder = null;
    }

    public AllSharedListNodes soot_jimple_spark_sets_AllSharedListNodes()
    {
        if(instance_soot_jimple_spark_sets_AllSharedListNodes == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_sets_AllSharedListNodes == null)
                    instance_soot_jimple_spark_sets_AllSharedListNodes = new AllSharedListNodes(g);
            }
        return instance_soot_jimple_spark_sets_AllSharedListNodes;
    }

    protected void release_soot_jimple_spark_sets_AllSharedListNodes()
    {
        instance_soot_jimple_spark_sets_AllSharedListNodes = null;
    }

    public AllSharedHybridNodes soot_jimple_spark_sets_AllSharedHybridNodes()
    {
        if(instance_soot_jimple_spark_sets_AllSharedHybridNodes == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_sets_AllSharedHybridNodes == null)
                    instance_soot_jimple_spark_sets_AllSharedHybridNodes = new AllSharedHybridNodes(g);
            }
        return instance_soot_jimple_spark_sets_AllSharedHybridNodes;
    }

    protected void release_soot_jimple_spark_sets_AllSharedHybridNodes()
    {
        instance_soot_jimple_spark_sets_AllSharedHybridNodes = null;
    }

    public LockAllocator soot_jimple_toolkits_thread_synchronization_LockAllocator()
    {
        if(instance_soot_jimple_toolkits_thread_synchronization_LockAllocator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_thread_synchronization_LockAllocator == null)
                    instance_soot_jimple_toolkits_thread_synchronization_LockAllocator = new LockAllocator(g);
            }
        return instance_soot_jimple_toolkits_thread_synchronization_LockAllocator;
    }

    protected void release_soot_jimple_toolkits_thread_synchronization_LockAllocator()
    {
        instance_soot_jimple_toolkits_thread_synchronization_LockAllocator = null;
    }

    public MhpTransformer soot_jimple_toolkits_thread_mhp_MhpTransformer()
    {
        if(instance_soot_jimple_toolkits_thread_mhp_MhpTransformer == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_thread_mhp_MhpTransformer == null)
                    instance_soot_jimple_toolkits_thread_mhp_MhpTransformer = new MhpTransformer(g);
            }
        return instance_soot_jimple_toolkits_thread_mhp_MhpTransformer;
    }

    protected void release_soot_jimple_toolkits_thread_mhp_MhpTransformer()
    {
        instance_soot_jimple_toolkits_thread_mhp_MhpTransformer = null;
    }

    public JastAddInitialResolver soot_JastAddInitialResolver()
    {
        if(instance_soot_JastAddInitialResolver == null)
            synchronized(this)
            {
                if(instance_soot_JastAddInitialResolver == null)
                    instance_soot_JastAddInitialResolver = new JastAddInitialResolver(g);
            }
        return instance_soot_JastAddInitialResolver;
    }

    protected void release_soot_JastAddInitialResolver()
    {
        instance_soot_JastAddInitialResolver = null;
    }

    public AnnotationGenerator soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator()
    {
        if(instance_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator == null)
                    instance_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator = new AnnotationGenerator(g);
            }
        return instance_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator;
    }

    protected void release_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator()
    {
        instance_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator = null;
    }

    public TemplatePrinter soot_sootify_TemplatePrinter()
    {
        if(instance_soot_sootify_TemplatePrinter == null)
            synchronized(this)
            {
                if(instance_soot_sootify_TemplatePrinter == null)
                    instance_soot_sootify_TemplatePrinter = new TemplatePrinter(g);
            }
        return instance_soot_sootify_TemplatePrinter;
    }

    protected void release_soot_sootify_TemplatePrinter()
    {
        instance_soot_sootify_TemplatePrinter = null;
    }

    public DexResolver soot_dexpler_DexResolver()
    {
        if(instance_soot_dexpler_DexResolver == null)
            synchronized(this)
            {
                if(instance_soot_dexpler_DexResolver == null)
                    instance_soot_dexpler_DexResolver = new DexResolver(g);
            }
        return instance_soot_dexpler_DexResolver;
    }

    protected void release_soot_dexpler_DexResolver()
    {
        instance_soot_dexpler_DexResolver = null;
    }

    public EmptySwitchEliminator soot_jimple_toolkits_scalar_EmptySwitchEliminator()
    {
        if(instance_soot_jimple_toolkits_scalar_EmptySwitchEliminator == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_scalar_EmptySwitchEliminator == null)
                    instance_soot_jimple_toolkits_scalar_EmptySwitchEliminator = new EmptySwitchEliminator(g);
            }
        return instance_soot_jimple_toolkits_scalar_EmptySwitchEliminator;
    }

    protected void release_soot_jimple_toolkits_scalar_EmptySwitchEliminator()
    {
        instance_soot_jimple_toolkits_scalar_EmptySwitchEliminator = null;
    }

    public SynchronizedMethodTransformer soot_toDex_SynchronizedMethodTransformer()
    {
        if(instance_soot_toDex_SynchronizedMethodTransformer == null)
            synchronized(this)
            {
                if(instance_soot_toDex_SynchronizedMethodTransformer == null)
                    instance_soot_toDex_SynchronizedMethodTransformer = new SynchronizedMethodTransformer(g);
            }
        return instance_soot_toDex_SynchronizedMethodTransformer;
    }

    protected void release_soot_toDex_SynchronizedMethodTransformer()
    {
        instance_soot_toDex_SynchronizedMethodTransformer = null;
    }

    public TrapSplitter soot_toDex_TrapSplitter()
    {
        if(instance_soot_toDex_TrapSplitter == null)
            synchronized(this)
            {
                if(instance_soot_toDex_TrapSplitter == null)
                    instance_soot_toDex_TrapSplitter = new TrapSplitter(g);
            }
        return instance_soot_toDex_TrapSplitter;
    }

    protected void release_soot_toDex_TrapSplitter()
    {
        instance_soot_toDex_TrapSplitter = null;
    }

    public FastDexTrapTightener soot_toDex_FastDexTrapTightener()
    {
        if(instance_soot_toDex_FastDexTrapTightener == null)
            synchronized(this)
            {
                if(instance_soot_toDex_FastDexTrapTightener == null)
                    instance_soot_toDex_FastDexTrapTightener = new FastDexTrapTightener(g);
            }
        return instance_soot_toDex_FastDexTrapTightener;
    }

    protected void release_soot_toDex_FastDexTrapTightener()
    {
        instance_soot_toDex_FastDexTrapTightener = null;
    }

    public RenameDuplicatedClasses soot_jimple_toolkits_base_RenameDuplicatedClasses()
    {
        if(instance_soot_jimple_toolkits_base_RenameDuplicatedClasses == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_base_RenameDuplicatedClasses == null)
                    instance_soot_jimple_toolkits_base_RenameDuplicatedClasses = new RenameDuplicatedClasses(g);
            }
        return instance_soot_jimple_toolkits_base_RenameDuplicatedClasses;
    }

    protected void release_soot_jimple_toolkits_base_RenameDuplicatedClasses()
    {
        instance_soot_jimple_toolkits_base_RenameDuplicatedClasses = null;
    }

    public Integer127Type soot_jimple_toolkits_typing_fast_Integer127Type()
    {
        if(instance_soot_jimple_toolkits_typing_fast_Integer127Type == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_typing_fast_Integer127Type == null)
                    instance_soot_jimple_toolkits_typing_fast_Integer127Type = new Integer127Type(g);
            }
        return instance_soot_jimple_toolkits_typing_fast_Integer127Type;
    }

    protected void release_soot_jimple_toolkits_typing_fast_Integer127Type()
    {
        instance_soot_jimple_toolkits_typing_fast_Integer127Type = null;
    }

    public Integer1Type soot_jimple_toolkits_typing_fast_Integer1Type()
    {
        if(instance_soot_jimple_toolkits_typing_fast_Integer1Type == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_typing_fast_Integer1Type == null)
                    instance_soot_jimple_toolkits_typing_fast_Integer1Type = new Integer1Type(g);
            }
        return instance_soot_jimple_toolkits_typing_fast_Integer1Type;
    }

    protected void release_soot_jimple_toolkits_typing_fast_Integer1Type()
    {
        instance_soot_jimple_toolkits_typing_fast_Integer1Type = null;
    }

    public Integer32767Type soot_jimple_toolkits_typing_fast_Integer32767Type()
    {
        if(instance_soot_jimple_toolkits_typing_fast_Integer32767Type == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_typing_fast_Integer32767Type == null)
                    instance_soot_jimple_toolkits_typing_fast_Integer32767Type = new Integer32767Type(g);
            }
        return instance_soot_jimple_toolkits_typing_fast_Integer32767Type;
    }

    protected void release_soot_jimple_toolkits_typing_fast_Integer32767Type()
    {
        instance_soot_jimple_toolkits_typing_fast_Integer32767Type = null;
    }

    public BottomType soot_jimple_toolkits_typing_fast_BottomType()
    {
        if(instance_soot_jimple_toolkits_typing_fast_BottomType == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_typing_fast_BottomType == null)
                    instance_soot_jimple_toolkits_typing_fast_BottomType = new BottomType(g);
            }
        return instance_soot_jimple_toolkits_typing_fast_BottomType;
    }

    protected void release_soot_jimple_toolkits_typing_fast_BottomType()
    {
        instance_soot_jimple_toolkits_typing_fast_BottomType = null;
    }

    public TrapMinimizer soot_dexpler_TrapMinimizer()
    {
        if(instance_soot_dexpler_TrapMinimizer == null)
            synchronized(this)
            {
                if(instance_soot_dexpler_TrapMinimizer == null)
                    instance_soot_dexpler_TrapMinimizer = new TrapMinimizer(g);
            }
        return instance_soot_dexpler_TrapMinimizer;
    }

    protected void release_soot_dexpler_TrapMinimizer()
    {
        instance_soot_dexpler_TrapMinimizer = null;
    }

    public SmartLocalDefsPool soot_toolkits_scalar_SmartLocalDefsPool()
    {
        if(instance_soot_toolkits_scalar_SmartLocalDefsPool == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_SmartLocalDefsPool == null)
                    instance_soot_toolkits_scalar_SmartLocalDefsPool = new SmartLocalDefsPool(g);
            }
        return instance_soot_toolkits_scalar_SmartLocalDefsPool;
    }

    protected void release_soot_toolkits_scalar_SmartLocalDefsPool()
    {
        instance_soot_toolkits_scalar_SmartLocalDefsPool = null;
    }

    public PublicAndProtectedAccessibility soot_jimple_spark_internal_PublicAndProtectedAccessibility()
    {
        if(instance_soot_jimple_spark_internal_PublicAndProtectedAccessibility == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_internal_PublicAndProtectedAccessibility == null)
                    instance_soot_jimple_spark_internal_PublicAndProtectedAccessibility = new PublicAndProtectedAccessibility(g);
            }
        return instance_soot_jimple_spark_internal_PublicAndProtectedAccessibility;
    }

    protected void release_soot_jimple_spark_internal_PublicAndProtectedAccessibility()
    {
        instance_soot_jimple_spark_internal_PublicAndProtectedAccessibility = null;
    }

    public CompleteAccessibility soot_jimple_spark_internal_CompleteAccessibility()
    {
        if(instance_soot_jimple_spark_internal_CompleteAccessibility == null)
            synchronized(this)
            {
                if(instance_soot_jimple_spark_internal_CompleteAccessibility == null)
                    instance_soot_jimple_spark_internal_CompleteAccessibility = new CompleteAccessibility(g);
            }
        return instance_soot_jimple_spark_internal_CompleteAccessibility;
    }

    protected void release_soot_jimple_spark_internal_CompleteAccessibility()
    {
        instance_soot_jimple_spark_internal_CompleteAccessibility = null;
    }

    public ConstantInvokeMethodBaseTransformer soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer()
    {
        if(instance_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer == null)
            synchronized(this)
            {
                if(instance_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer == null)
                    instance_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer = new ConstantInvokeMethodBaseTransformer(g);
            }
        return instance_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer;
    }

    protected void release_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer()
    {
        instance_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer = null;
    }

    public ClassRenamer soot_jbco_jimpleTransformations_ClassRenamer()
    {
        if(instance_soot_jbco_jimpleTransformations_ClassRenamer == null)
            synchronized(this)
            {
                if(instance_soot_jbco_jimpleTransformations_ClassRenamer == null)
                    instance_soot_jbco_jimpleTransformations_ClassRenamer = new ClassRenamer(g);
            }
        return instance_soot_jbco_jimpleTransformations_ClassRenamer;
    }

    protected void release_soot_jbco_jimpleTransformations_ClassRenamer()
    {
        instance_soot_jbco_jimpleTransformations_ClassRenamer = null;
    }

    public MethodRenamer soot_jbco_jimpleTransformations_MethodRenamer()
    {
        if(instance_soot_jbco_jimpleTransformations_MethodRenamer == null)
            synchronized(this)
            {
                if(instance_soot_jbco_jimpleTransformations_MethodRenamer == null)
                    instance_soot_jbco_jimpleTransformations_MethodRenamer = new MethodRenamer(g);
            }
        return instance_soot_jbco_jimpleTransformations_MethodRenamer;
    }

    protected void release_soot_jbco_jimpleTransformations_MethodRenamer()
    {
        instance_soot_jbco_jimpleTransformations_MethodRenamer = null;
    }

    public LambdaMetaFactory soot_LambdaMetaFactory()
    {
        if(instance_soot_LambdaMetaFactory == null)
            synchronized(this)
            {
                if(instance_soot_LambdaMetaFactory == null)
                    instance_soot_LambdaMetaFactory = new LambdaMetaFactory(g);
            }
        return instance_soot_LambdaMetaFactory;
    }

    protected void release_soot_LambdaMetaFactory()
    {
        instance_soot_LambdaMetaFactory = null;
    }

    public FieldRenamer soot_jbco_jimpleTransformations_FieldRenamer()
    {
        if(instance_soot_jbco_jimpleTransformations_FieldRenamer == null)
            synchronized(this)
            {
                if(instance_soot_jbco_jimpleTransformations_FieldRenamer == null)
                    instance_soot_jbco_jimpleTransformations_FieldRenamer = new FieldRenamer(g);
            }
        return instance_soot_jbco_jimpleTransformations_FieldRenamer;
    }

    protected void release_soot_jbco_jimpleTransformations_FieldRenamer()
    {
        instance_soot_jbco_jimpleTransformations_FieldRenamer = null;
    }

    public LocalDefsFactory soot_toolkits_scalar_LocalDefsFactory()
    {
        if(instance_soot_toolkits_scalar_LocalDefsFactory == null)
            synchronized(this)
            {
                if(instance_soot_toolkits_scalar_LocalDefsFactory == null)
                    instance_soot_toolkits_scalar_LocalDefsFactory = new LocalDefsFactory(g);
            }
        return instance_soot_toolkits_scalar_LocalDefsFactory;
    }

    protected void release_soot_toolkits_scalar_LocalDefsFactory()
    {
        instance_soot_toolkits_scalar_LocalDefsFactory = null;
    }

    protected Global g;
    private PhaseOptions instance_soot_PhaseOptions;
    private VirtualCalls instance_soot_jimple_toolkits_callgraph_VirtualCalls;
    private FieldTagger instance_soot_jimple_spark_fieldrw_FieldTagger;
    private SharedBitSetCache instance_soot_util_SharedBitSetCache;
    private Options instance_soot_options_Options;
    private CHATransformer instance_soot_jimple_toolkits_callgraph_CHATransformer;
    private SlowPseudoTopologicalOrderer instance_soot_toolkits_graph_SlowPseudoTopologicalOrderer;
    private SynchronizerManager instance_soot_jimple_toolkits_invoke_SynchronizerManager;
    private ClassHierarchy instance_soot_jimple_toolkits_typing_integer_ClassHierarchy;
    private Main instance_soot_Main;
    private ExceptionalUnitGraphFactory instance_soot_toolkits_graph_ExceptionalUnitGraphFactory;
    private TagManager instance_soot_tagkit_TagManager;
    private Environment instance_soot_jimple_toolkits_pointer_representations_Environment;
    private TypeConstants instance_soot_jimple_toolkits_pointer_representations_TypeConstants;
    private Util instance_soot_coffi_Util;
    private SourceLocator instance_soot_SourceLocator;
    private ModulePathSourceLocator instance_soot_ModulePathSourceLocator;
    private CONSTANT_Utf8_collector instance_soot_coffi_CONSTANT_Utf8_collector;
    private AbruptEdgeFinder instance_soot_dava_toolkits_base_finders_AbruptEdgeFinder;
    private Aggregator instance_soot_jimple_toolkits_base_Aggregator;
    private ArrayBoundsChecker instance_soot_jimple_toolkits_annotation_arraycheck_ArrayBoundsChecker;
    private ArrayElement instance_soot_jimple_spark_pag_ArrayElement;
    private ArrayNullTagAggregator instance_soot_jimple_toolkits_annotation_tags_ArrayNullTagAggregator;
    private ASTWalker instance_soot_dava_toolkits_base_AST_ASTWalker;
    private Baf instance_soot_baf_Baf;
    private BooleanType instance_soot_BooleanType;
    private BusyCodeMotion instance_soot_jimple_toolkits_scalar_pre_BusyCodeMotion;
    private ByteType instance_soot_ByteType;
    private CastCheckEliminatorDumper instance_soot_jimple_toolkits_pointer_CastCheckEliminatorDumper;
    private CharType instance_soot_CharType;
    private ClassFieldAnalysis instance_soot_jimple_toolkits_annotation_arraycheck_ClassFieldAnalysis;
    private CommonSubexpressionEliminator instance_soot_jimple_toolkits_scalar_CommonSubexpressionEliminator;
    private ConditionalBranchFolder instance_soot_jimple_toolkits_scalar_ConditionalBranchFolder;
    private ConstantPropagatorAndFolder instance_soot_jimple_toolkits_scalar_ConstantPropagatorAndFolder;
    private ConstructorFolder instance_soot_grimp_toolkits_base_ConstructorFolder;
    private CopyPropagator instance_soot_jimple_toolkits_scalar_CopyPropagator;
    private CriticalEdgeRemover instance_soot_jimple_toolkits_graph_CriticalEdgeRemover;
    private CycleFinder instance_soot_dava_toolkits_base_finders_CycleFinder;
    private Dava instance_soot_dava_Dava;
    private DavaPrinter instance_soot_dava_DavaPrinter;
    private XMLPrinter instance_soot_xml_XMLPrinter;
    private Printer instance_soot_Printer;
    private DeadAssignmentEliminator instance_soot_jimple_toolkits_scalar_DeadAssignmentEliminator;
    private DependenceTagAggregator instance_soot_jimple_toolkits_pointer_DependenceTagAggregator;
    private Double2ndHalfType instance_soot_coffi_Double2ndHalfType;
    private DoubleType instance_soot_DoubleType;
    private DoubleWordType instance_soot_baf_DoubleWordType;
    private DumbPointerAnalysis instance_soot_jimple_toolkits_pointer_DumbPointerAnalysis;
    private EmptyPointsToSet instance_soot_jimple_spark_sets_EmptyPointsToSet;
    private ErroneousType instance_soot_ErroneousType;
    private ExceptionFinder instance_soot_dava_toolkits_base_finders_ExceptionFinder;
    private FieldRWTagger instance_soot_jimple_toolkits_pointer_FieldRWTagger;
    private FloatType instance_soot_FloatType;
    private FullObjectSet instance_soot_jimple_toolkits_pointer_FullObjectSet;
    private Grimp instance_soot_grimp_Grimp;
    private IfFinder instance_soot_dava_toolkits_base_finders_IfFinder;
    private IntType instance_soot_IntType;
    private Jimple instance_soot_jimple_Jimple;
    private LabeledBlockFinder instance_soot_dava_toolkits_base_finders_LabeledBlockFinder;
    private LazyCodeMotion instance_soot_jimple_toolkits_scalar_pre_LazyCodeMotion;
    private LineNumberTagAggregator instance_soot_tagkit_LineNumberTagAggregator;
    private InnerClassTagAggregator instance_soot_tagkit_InnerClassTagAggregator;
    private LineNumberAdder instance_soot_jimple_toolkits_annotation_LineNumberAdder;
    private LoadStoreOptimizer instance_soot_baf_toolkits_base_LoadStoreOptimizer;
    private StoreChainOptimizer instance_soot_baf_toolkits_base_StoreChainOptimizer;
    private LocalNameStandardizer instance_soot_jimple_toolkits_scalar_LocalNameStandardizer;
    private LocalPacker instance_soot_toolkits_scalar_LocalPacker;
    private LocalSplitter instance_soot_toolkits_scalar_LocalSplitter;
    private SharedInitializationLocalSplitter instance_soot_toolkits_scalar_SharedInitializationLocalSplitter;
    private FlowSensitiveConstantPropagator instance_soot_toolkits_scalar_FlowSensitiveConstantPropagator;
    private Long2ndHalfType instance_soot_coffi_Long2ndHalfType;
    private LongType instance_soot_LongType;
    private MonitorConverter instance_soot_dava_toolkits_base_misc_MonitorConverter;
    private NopEliminator instance_soot_jimple_toolkits_scalar_NopEliminator;
    private NullConstant instance_soot_jimple_NullConstant;
    private NullPointerChecker instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker;
    private NullType instance_soot_NullType;
    private PackageNamer instance_soot_dava_toolkits_base_misc_PackageNamer;
    private PackManager instance_soot_PackManager;
    private PeepholeOptimizer instance_soot_baf_toolkits_base_PeepholeOptimizer;
    private ProfilingGenerator instance_soot_jimple_toolkits_annotation_profiling_ProfilingGenerator;
    private RectangularArrayFinder instance_soot_jimple_toolkits_annotation_arraycheck_RectangularArrayFinder;
    private RefType instance_soot_RefType;
    private ModuleRefType instance_soot_ModuleRefType;
    private Scene instance_soot_Scene;
    private ModuleScene instance_soot_ModuleScene;
    private ModuleUtil instance_soot_ModuleUtil;
    private SequenceFinder instance_soot_dava_toolkits_base_finders_SequenceFinder;
    private Shimple instance_soot_shimple_Shimple;
    private ShimpleTransformer instance_soot_shimple_ShimpleTransformer;
    private SConstantPropagatorAndFolder instance_soot_shimple_toolkits_scalar_SConstantPropagatorAndFolder;
    private ShortType instance_soot_ShortType;
    private SideEffectTagger instance_soot_jimple_toolkits_pointer_SideEffectTagger;
    private SparkTransformer instance_soot_jimple_spark_SparkTransformer;
    private StaticInliner instance_soot_jimple_toolkits_invoke_StaticInliner;
    private StaticMethodBinder instance_soot_jimple_toolkits_invoke_StaticMethodBinder;
    private StmtAddressType instance_soot_StmtAddressType;
    private SwitchFinder instance_soot_dava_toolkits_base_finders_SwitchFinder;
    private SynchronizedBlockFinder instance_soot_dava_toolkits_base_finders_SynchronizedBlockFinder;
    private ThrowFinder instance_soot_dava_toolkits_base_misc_ThrowFinder;
    private ThrowNullConverter instance_soot_dava_toolkits_base_misc_ThrowNullConverter;
    private Timers instance_soot_Timers;
    private TryContentsFinder instance_soot_dava_toolkits_base_AST_TryContentsFinder;
    private TypeAssigner instance_soot_jimple_toolkits_typing_TypeAssigner;
    private UnconditionalBranchFolder instance_soot_jimple_toolkits_scalar_UnconditionalBranchFolder;
    private ConstantCastEliminator instance_soot_jimple_toolkits_scalar_ConstantCastEliminator;
    private IdentityCastEliminator instance_soot_jimple_toolkits_scalar_IdentityCastEliminator;
    private FieldStaticnessCorrector instance_soot_jimple_toolkits_scalar_FieldStaticnessCorrector;
    private MethodStaticnessCorrector instance_soot_jimple_toolkits_scalar_MethodStaticnessCorrector;
    private IdentityOperationEliminator instance_soot_jimple_toolkits_scalar_IdentityOperationEliminator;
    private UnknownType instance_soot_UnknownType;
    private UnreachableCodeEliminator instance_soot_jimple_toolkits_scalar_UnreachableCodeEliminator;
    private UnusedLocalEliminator instance_soot_toolkits_scalar_UnusedLocalEliminator;
    private UnusuableType instance_soot_coffi_UnusuableType;
    private UselessTryRemover instance_soot_dava_toolkits_base_AST_UselessTryRemover;
    private VoidType instance_soot_VoidType;
    private WordType instance_soot_baf_WordType;
    private FieldReadTagAggregator instance_soot_jimple_spark_fieldrw_FieldReadTagAggregator;
    private FieldWriteTagAggregator instance_soot_jimple_spark_fieldrw_FieldWriteTagAggregator;
    private FieldTagAggregator instance_soot_jimple_spark_fieldrw_FieldTagAggregator;
    private EntryPoints instance_soot_EntryPoints;
    private CallGraphTagger instance_soot_jimple_toolkits_annotation_callgraph_CallGraphTagger;
    private NullPointerColorer instance_soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer;
    private ParityTagger instance_soot_jimple_toolkits_annotation_parity_ParityTagger;
    private UnreachableMethodsTagger instance_soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger;
    private UnreachableFieldsTagger instance_soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger;
    private TightestQualifiersTagger instance_soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger;
    private ParameterAliasTagger instance_soot_jimple_toolkits_pointer_ParameterAliasTagger;
    private ReachingDefsTagger instance_soot_jimple_toolkits_annotation_defs_ReachingDefsTagger;
    private LiveVarsTagger instance_soot_jimple_toolkits_annotation_liveness_LiveVarsTagger;
    private InteractionHandler instance_soot_toolkits_graph_interaction_InteractionHandler;
    private LoopInvariantFinder instance_soot_jimple_toolkits_annotation_logic_LoopInvariantFinder;
    private AvailExprTagger instance_soot_jimple_toolkits_annotation_AvailExprTagger;
    private PhaseDumper instance_soot_util_PhaseDumper;
    private AltClassLoader instance_soot_util_cfgcmd_AltClassLoader;
    private soot.toolkits.exceptions.ThrowableSet.Manager instance_soot_toolkits_exceptions_ThrowableSet_Manager;
    private UnitThrowAnalysis instance_soot_toolkits_exceptions_UnitThrowAnalysis;
    private DalvikThrowAnalysis instance_soot_dexpler_DalvikThrowAnalysis;
    private DexFileProvider instance_soot_dexpler_DexFileProvider;
    private PedanticThrowAnalysis instance_soot_toolkits_exceptions_PedanticThrowAnalysis;
    private TrapTightener instance_soot_toolkits_exceptions_TrapTightener;
    private DuplicateCatchAllTrapRemover instance_soot_toolkits_exceptions_DuplicateCatchAllTrapRemover;
    private DotnetThrowAnalysis instance_soot_dotnet_exceptiontoolkits_DotnetThrowAnalysis;
    private CallGraphGrapher instance_soot_jimple_toolkits_annotation_callgraph_CallGraphGrapher;
    private SootResolver instance_soot_SootResolver;
    private SootModuleResolver instance_soot_SootModuleResolver;
    private InitialResolver instance_soot_javaToJimple_InitialResolver;
    private PaddleHook instance_soot_jimple_paddle_PaddleHook;
    private DominatorsTagger instance_soot_jimple_toolkits_annotation_DominatorsTagger;
    private PurityAnalysis instance_soot_jimple_toolkits_annotation_purity_PurityAnalysis;
    private CondTransformer instance_soot_javaToJimple_toolkits_CondTransformer;
    private UselessLabelFinder instance_soot_dava_toolkits_base_AST_transformations_UselessLabelFinder;
    private DavaStaticBlockCleaner instance_soot_dava_DavaStaticBlockCleaner;
    private ClosestAbruptTargetFinder instance_soot_dava_toolkits_base_AST_traversals_ClosestAbruptTargetFinder;
    private AllSharedListNodes instance_soot_jimple_spark_sets_AllSharedListNodes;
    private AllSharedHybridNodes instance_soot_jimple_spark_sets_AllSharedHybridNodes;
    private LockAllocator instance_soot_jimple_toolkits_thread_synchronization_LockAllocator;
    private MhpTransformer instance_soot_jimple_toolkits_thread_mhp_MhpTransformer;
    private JastAddInitialResolver instance_soot_JastAddInitialResolver;
    private AnnotationGenerator instance_soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator;
    private TemplatePrinter instance_soot_sootify_TemplatePrinter;
    private DexResolver instance_soot_dexpler_DexResolver;
    private EmptySwitchEliminator instance_soot_jimple_toolkits_scalar_EmptySwitchEliminator;
    private SynchronizedMethodTransformer instance_soot_toDex_SynchronizedMethodTransformer;
    private TrapSplitter instance_soot_toDex_TrapSplitter;
    private FastDexTrapTightener instance_soot_toDex_FastDexTrapTightener;
    private RenameDuplicatedClasses instance_soot_jimple_toolkits_base_RenameDuplicatedClasses;
    private Integer127Type instance_soot_jimple_toolkits_typing_fast_Integer127Type;
    private Integer1Type instance_soot_jimple_toolkits_typing_fast_Integer1Type;
    private Integer32767Type instance_soot_jimple_toolkits_typing_fast_Integer32767Type;
    private BottomType instance_soot_jimple_toolkits_typing_fast_BottomType;
    private TrapMinimizer instance_soot_dexpler_TrapMinimizer;
    private SmartLocalDefsPool instance_soot_toolkits_scalar_SmartLocalDefsPool;
    private PublicAndProtectedAccessibility instance_soot_jimple_spark_internal_PublicAndProtectedAccessibility;
    private CompleteAccessibility instance_soot_jimple_spark_internal_CompleteAccessibility;
    private ConstantInvokeMethodBaseTransformer instance_soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer;
    private ClassRenamer instance_soot_jbco_jimpleTransformations_ClassRenamer;
    private MethodRenamer instance_soot_jbco_jimpleTransformations_MethodRenamer;
    private LambdaMetaFactory instance_soot_LambdaMetaFactory;
    private FieldRenamer instance_soot_jbco_jimpleTransformations_FieldRenamer;
    private LocalDefsFactory instance_soot_toolkits_scalar_LocalDefsFactory;
}
