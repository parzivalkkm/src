// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaBody.java

package soot.dava;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.SET.SETTopNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.dava.internal.javaRep.DCmpExpr;
import soot.dava.internal.javaRep.DCmpgExpr;
import soot.dava.internal.javaRep.DCmplExpr;
import soot.dava.internal.javaRep.DInstanceFieldRef;
import soot.dava.internal.javaRep.DIntConstant;
import soot.dava.internal.javaRep.DInterfaceInvokeExpr;
import soot.dava.internal.javaRep.DLengthExpr;
import soot.dava.internal.javaRep.DNegExpr;
import soot.dava.internal.javaRep.DNewArrayExpr;
import soot.dava.internal.javaRep.DNewInvokeExpr;
import soot.dava.internal.javaRep.DNewMultiArrayExpr;
import soot.dava.internal.javaRep.DSpecialInvokeExpr;
import soot.dava.internal.javaRep.DStaticFieldRef;
import soot.dava.internal.javaRep.DStaticInvokeExpr;
import soot.dava.internal.javaRep.DThisRef;
import soot.dava.internal.javaRep.DVirtualInvokeExpr;
import soot.dava.toolkits.base.AST.UselessTryRemover;
import soot.dava.toolkits.base.AST.transformations.ASTCleaner;
import soot.dava.toolkits.base.AST.transformations.ASTCleanerTwo;
import soot.dava.toolkits.base.AST.transformations.AndAggregator;
import soot.dava.toolkits.base.AST.transformations.BooleanConditionSimplification;
import soot.dava.toolkits.base.AST.transformations.DeInliningFinalFields;
import soot.dava.toolkits.base.AST.transformations.DecrementIncrementStmtCreation;
import soot.dava.toolkits.base.AST.transformations.FinalFieldDefinition;
import soot.dava.toolkits.base.AST.transformations.ForLoopCreator;
import soot.dava.toolkits.base.AST.transformations.IfElseSplitter;
import soot.dava.toolkits.base.AST.transformations.LocalVariableCleaner;
import soot.dava.toolkits.base.AST.transformations.LoopStrengthener;
import soot.dava.toolkits.base.AST.transformations.NewStringBufferSimplification;
import soot.dava.toolkits.base.AST.transformations.OrAggregatorFour;
import soot.dava.toolkits.base.AST.transformations.OrAggregatorOne;
import soot.dava.toolkits.base.AST.transformations.OrAggregatorTwo;
import soot.dava.toolkits.base.AST.transformations.PushLabeledBlockIn;
import soot.dava.toolkits.base.AST.transformations.ShortcutArrayInit;
import soot.dava.toolkits.base.AST.transformations.ShortcutIfGenerator;
import soot.dava.toolkits.base.AST.transformations.SuperFirstStmtHandler;
import soot.dava.toolkits.base.AST.transformations.TypeCastingError;
import soot.dava.toolkits.base.AST.transformations.UselessAbruptStmtRemover;
import soot.dava.toolkits.base.AST.transformations.UselessLabeledBlockRemover;
import soot.dava.toolkits.base.AST.traversals.ClosestAbruptTargetFinder;
import soot.dava.toolkits.base.AST.traversals.CopyPropagation;
import soot.dava.toolkits.base.finders.AbruptEdgeFinder;
import soot.dava.toolkits.base.finders.CycleFinder;
import soot.dava.toolkits.base.finders.ExceptionFinder;
import soot.dava.toolkits.base.finders.IfFinder;
import soot.dava.toolkits.base.finders.LabeledBlockFinder;
import soot.dava.toolkits.base.finders.SequenceFinder;
import soot.dava.toolkits.base.finders.SwitchFinder;
import soot.dava.toolkits.base.finders.SynchronizedBlockFinder;
import soot.dava.toolkits.base.misc.MonitorConverter;
import soot.dava.toolkits.base.misc.ThrowNullConverter;
import soot.grimp.GrimpBody;
import soot.grimp.NewInvokeExpr;
import soot.jimple.*;
import soot.jimple.internal.JGotoStmt;
import soot.jimple.internal.JimpleLocal;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.TrapUnitGraph;
import soot.util.Chain;
import soot.util.IterableSet;

// Referenced classes of package soot.dava:
//            RetriggerAnalysisException, DecompilationException, Dava

public class DavaBody extends Body
{

    DavaBody(SootMethod m)
    {
        super(m);
        DEBUG = false;
        pMap = new HashMap();
        consumedConditions = new HashSet();
        thisLocals = new HashSet();
        synchronizedBlockFacts = new IterableSet();
        exceptionFacts = new IterableSet();
        monitorFacts = new IterableSet();
        importList = new IterableSet();
        caughtrefs = new LinkedList();
        controlLocal = null;
        constructorExpr = null;
    }

    public Unit get_ConstructorUnit()
    {
        return constructorUnit;
    }

    public List get_CaughtRefs()
    {
        return caughtrefs;
    }

    public InstanceInvokeExpr get_ConstructorExpr()
    {
        return constructorExpr;
    }

    public void set_ConstructorExpr(InstanceInvokeExpr expr)
    {
        constructorExpr = expr;
    }

    public void set_ConstructorUnit(Unit s)
    {
        constructorUnit = s;
    }

    public Map get_ParamMap()
    {
        return pMap;
    }

    public void set_ParamMap(Map map)
    {
        pMap = map;
    }

    public HashSet get_ThisLocals()
    {
        return thisLocals;
    }

    public Local get_ControlLocal()
    {
        if(controlLocal == null)
        {
            controlLocal = new JimpleLocal("controlLocal", IntType.v());
            getLocals().add(controlLocal);
        }
        return controlLocal;
    }

    public Set get_ConsumedConditions()
    {
        return consumedConditions;
    }

    public void consume_Condition(AugmentedStmt as)
    {
        consumedConditions.add(as);
    }

    public Object clone()
    {
        Body b = Dava.v().newBody(getMethodUnsafe());
        b.importBodyContentsFrom(this);
        return b;
    }

    public Object clone(boolean noLocalsClone)
    {
        return null;
    }

    public IterableSet get_SynchronizedBlockFacts()
    {
        return synchronizedBlockFacts;
    }

    public IterableSet get_ExceptionFacts()
    {
        return exceptionFacts;
    }

    public IterableSet get_MonitorFacts()
    {
        return monitorFacts;
    }

    public IterableSet getImportList()
    {
        return importList;
    }

    DavaBody(Body body)
    {
        this(body.getMethod());
        debug("DavaBody", (new StringBuilder()).append("creating DavaBody for").append(body.getMethod().toString()).toString());
        Dava.v().log((new StringBuilder()).append("\nstart method ").append(body.getMethod().toString()).toString());
        if(DEBUG && !body.getMethod().getExceptions().isEmpty())
            debug("DavaBody", (new StringBuilder()).append("printing NON EMPTY exception list for ").append(body.getMethod().toString()).append(" ").append(body.getMethod().getExceptions().toString()).toString());
        copy_Body(body);
        AugmentedStmtGraph asg = new AugmentedStmtGraph(new BriefUnitGraph(this), new TrapUnitGraph(this));
        ExceptionFinder.v().preprocess(this, asg);
        SETNode SET = new SETTopNode(asg.get_ChainView());
        do
            try
            {
                CycleFinder.v().find(this, asg, SET);
                IfFinder.v().find(this, asg, SET);
                SwitchFinder.v().find(this, asg, SET);
                SynchronizedBlockFinder.v().find(this, asg, SET);
                ExceptionFinder.v().find(this, asg, SET);
                SequenceFinder.v().find(this, asg, SET);
                LabeledBlockFinder.v().find(this, asg, SET);
                AbruptEdgeFinder.v().find(this, asg, SET);
                break;
            }
            catch(RetriggerAnalysisException rae)
            {
                SET = new SETTopNode(asg.get_ChainView());
                consumedConditions = new HashSet();
            }
        while(true);
        MonitorConverter.v().convert(this);
        ThrowNullConverter.v().convert(this);
        ASTNode AST = SET.emit_AST();
        getTraps().clear();
        getUnits().clear();
        getUnits().addLast(AST);
        do
        {
            G.v().ASTAnalysis_modified = false;
            AST.perform_Analysis(UselessTryRemover.v());
        } while(G.v().ASTAnalysis_modified);
        if(AST instanceof ASTMethodNode)
        {
            ((ASTMethodNode)AST).storeLocals(this);
            Map options = PhaseOptions.v().getPhaseOptions("db.force-recompile");
            boolean force = PhaseOptions.getBoolean(options, "enabled");
            if(force)
                AST.apply(new SuperFirstStmtHandler((ASTMethodNode)AST));
            debug("DavaBody", (new StringBuilder()).append("PreInit booleans is").append(G.v().SootMethodAddedByDava).toString());
        }
        Dava.v().log((new StringBuilder()).append("end method ").append(body.getMethod().toString()).toString());
    }

    public void applyBugFixes()
    {
        ASTNode AST = (ASTNode)getUnits().getFirst();
        debug("applyBugFixes", (new StringBuilder()).append("Applying AST analyzes for method").append(getMethod().toString()).toString());
        AST.apply(new ShortcutIfGenerator());
        debug("applyBugFixes", (new StringBuilder()).append("after ShortcutIfGenerator").append(G.v().ASTTransformations_modified).toString());
        AST.apply(new TypeCastingError());
        debug("applyBugFixes", (new StringBuilder()).append("after TypeCastingError").append(G.v().ASTTransformations_modified).toString());
    }

    public void analyzeAST()
    {
        ASTNode AST = (ASTNode)getUnits().getFirst();
        debug("analyzeAST", (new StringBuilder()).append("Applying AST analyzes for method").append(getMethod().toString()).toString());
        applyASTAnalyses(AST);
        debug("analyzeAST", (new StringBuilder()).append("Applying structure analysis").append(getMethod().toString()).toString());
        applyStructuralAnalyses(AST);
        debug("analyzeAST", (new StringBuilder()).append("Applying structure analysis DONE").append(getMethod().toString()).toString());
    }

    private void applyASTAnalyses(ASTNode AST)
    {
        debug("applyASTAnalyses", "initial one time analyses started");
        AST.apply(new BooleanConditionSimplification());
        AST.apply(new DecrementIncrementStmtCreation());
        debug("applyASTAnalyses", "initial one time analyses completed");
        boolean flag = true;
        G.v().ASTTransformations_modified = false;
        G.v().ASTIfElseFlipped = false;
        int countFlipping = 0;
        if(flag)
            do
            {
                debug("applyASTAnalyses", "ITERATION");
                G.v().ASTTransformations_modified = false;
                AST.apply(new AndAggregator());
                debug("applyASTAnalyses", (new StringBuilder()).append("after AndAggregator").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new OrAggregatorOne());
                debug("applyASTAnalyses", (new StringBuilder()).append("after OraggregatorOne").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new OrAggregatorTwo());
                debug("applyASTAnalyses", (new StringBuilder()).append("after OraggregatorTwo").append(G.v().ASTTransformations_modified).toString());
                debug("applyASTAnalyses", (new StringBuilder()).append("after OraggregatorTwo ifElseFlipped is").append(G.v().ASTIfElseFlipped).toString());
                AST.apply(new OrAggregatorFour());
                debug("applyASTAnalyses", (new StringBuilder()).append("after OraggregatorFour").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new ASTCleaner());
                debug("applyASTAnalyses", (new StringBuilder()).append("after ASTCleaner").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new PushLabeledBlockIn());
                debug("applyASTAnalyses", (new StringBuilder()).append("after PushLabeledBlockIn").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new LoopStrengthener());
                debug("applyASTAnalyses", (new StringBuilder()).append("after LoopStrengthener").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new ASTCleanerTwo());
                debug("applyASTAnalyses", (new StringBuilder()).append("after ASTCleanerTwo").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new ForLoopCreator());
                debug("applyASTAnalyses", (new StringBuilder()).append("after ForLoopCreator").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new NewStringBufferSimplification());
                debug("applyASTAnalyses", (new StringBuilder()).append("after NewStringBufferSimplification").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new ShortcutArrayInit());
                debug("applyASTAnalyses", (new StringBuilder()).append("after ShortcutArrayInit").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new UselessLabeledBlockRemover());
                debug("applyASTAnalyses", (new StringBuilder()).append("after UselessLabeledBlockRemover").append(G.v().ASTTransformations_modified).toString());
                if(!G.v().ASTTransformations_modified)
                {
                    AST.apply(new IfElseSplitter());
                    debug("applyASTAnalyses", (new StringBuilder()).append("after IfElseSplitter").append(G.v().ASTTransformations_modified).toString());
                }
                if(!G.v().ASTTransformations_modified)
                {
                    AST.apply(new UselessAbruptStmtRemover());
                    debug("applyASTAnalyses", (new StringBuilder()).append("after UselessAbruptStmtRemover").append(G.v().ASTTransformations_modified).toString());
                }
                AST.apply(new ShortcutIfGenerator());
                debug("applyASTAnalyses", (new StringBuilder()).append("after ShortcutIfGenerator").append(G.v().ASTTransformations_modified).toString());
                AST.apply(new TypeCastingError());
                debug("applyASTAnalyses", (new StringBuilder()).append("after TypeCastingError").append(G.v().ASTTransformations_modified).toString());
                if(G.v().ASTTransformations_modified)
                {
                    G.v().ASTIfElseFlipped = false;
                    countFlipping = 0;
                    debug("applyASTanalyses", "Transformation modified was true hence will reiterate. set flipped to false");
                } else
                if(G.v().ASTIfElseFlipped)
                {
                    debug("", "ifelseflipped and transformations NOT modified");
                    if(countFlipping == 0)
                    {
                        debug("", "ifelseflipped and transformations NOT modified count is 0");
                        G.v().ASTIfElseFlipped = false;
                        countFlipping++;
                        G.v().ASTTransformations_modified = true;
                    } else
                    {
                        debug("", "ifelseflipped and transformations NOT modified count is not 0 TERMINATE");
                    }
                }
            } while(G.v().ASTTransformations_modified);
        AST.apply(ClosestAbruptTargetFinder.v());
        debug("applyASTAnalyses", (new StringBuilder()).append("after ClosestAbruptTargetFinder").append(G.v().ASTTransformations_modified).toString());
        Map options = PhaseOptions.v().getPhaseOptions("db.force-recompile");
        boolean force = PhaseOptions.getBoolean(options, "enabled");
        if(force)
        {
            debug("applyASTAnalyses", (new StringBuilder()).append("before FinalFieldDefinition").append(G.v().ASTTransformations_modified).toString());
            new FinalFieldDefinition((ASTMethodNode)AST);
            debug("applyASTAnalyses", (new StringBuilder()).append("after FinalFieldDefinition").append(G.v().ASTTransformations_modified).toString());
        }
        AST.apply(new DeInliningFinalFields());
        debug("applyASTAnalyses", (new StringBuilder()).append("end applyASTAnlayses").append(G.v().ASTTransformations_modified).toString());
    }

    private void applyStructuralAnalyses(ASTNode AST)
    {
        debug("applyStructureAnalyses", "invoking copy propagation");
        CopyPropagation prop = new CopyPropagation(AST);
        AST.apply(prop);
        debug("applyStructureAnalyses", "invoking copy propagation DONE");
        debug("applyStructureAnalyses", "Local Variable Cleaner started");
        AST.apply(new LocalVariableCleaner(AST));
        debug("applyStructureAnalyses", "Local Variable Cleaner DONE");
    }

    private void copy_Body(Body body)
    {
        if(!(body instanceof GrimpBody))
            throw new RuntimeException("You can only create a DavaBody from a GrimpBody!");
        GrimpBody grimpBody = (GrimpBody)body;
        HashMap bindings = new HashMap();
        HashMap reverse_binding = new HashMap();
        Unit original;
        Unit copy;
        for(Iterator iterator1 = grimpBody.getUnits().iterator(); iterator1.hasNext(); reverse_binding.put(copy, original))
        {
            original = (Unit)iterator1.next();
            copy = (Unit)original.clone();
            getUnits().addLast(copy);
            bindings.put(original, copy);
        }

        Iterator iterator2 = getUnits().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Unit u = (Unit)iterator2.next();
            Stmt s = (Stmt)u;
            if(s instanceof TableSwitchStmt)
            {
                TableSwitchStmt ts = (TableSwitchStmt)s;
                TableSwitchStmt original_switch = (TableSwitchStmt)reverse_binding.get(u);
                ts.setDefaultTarget((Unit)bindings.get(original_switch.getDefaultTarget()));
                LinkedList new_target_list = new LinkedList();
                int target_count = (ts.getHighIndex() - ts.getLowIndex()) + 1;
                for(int i = 0; i < target_count; i++)
                    new_target_list.add((Unit)bindings.get(original_switch.getTarget(i)));

                ts.setTargets(new_target_list);
            } else
            if(s instanceof LookupSwitchStmt)
            {
                LookupSwitchStmt ls = (LookupSwitchStmt)s;
                LookupSwitchStmt original_switch = (LookupSwitchStmt)reverse_binding.get(u);
                ls.setDefaultTarget((Unit)bindings.get(original_switch.getDefaultTarget()));
                Unit new_target_list[] = new Unit[original_switch.getTargetCount()];
                for(int i = 0; i < original_switch.getTargetCount(); i++)
                    new_target_list[i] = (Unit)bindings.get(original_switch.getTarget(i));

                ls.setTargets(new_target_list);
                ls.setLookupValues(original_switch.getLookupValues());
            }
        } while(true);
        Local original;
        Local copy;
        for(iterator2 = grimpBody.getLocals().iterator(); iterator2.hasNext(); bindings.put(original, copy))
        {
            original = (Local)iterator2.next();
            copy = Dava.v().newLocal(original.getName(), original.getType());
            getLocals().add(copy);
        }

        iterator2 = getAllUnitBoxes().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            UnitBox box = (UnitBox)iterator2.next();
            Unit newObject = (Unit)bindings.get(box.getUnit());
            if(newObject != null)
                box.setUnit(newObject);
        } while(true);
        iterator2 = getUseAndDefBoxes().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator2.next();
            Value val = vb.getValue();
            if(val instanceof Local)
                vb.setValue((Value)bindings.get(val));
        } while(true);
        Trap cloneTrap;
        for(Iterator iterator3 = grimpBody.getTraps().iterator(); iterator3.hasNext(); getTraps().add(cloneTrap))
        {
            Trap originalTrap = (Trap)iterator3.next();
            cloneTrap = (Trap)originalTrap.clone();
            cloneTrap.setHandlerUnit((Unit)bindings.get(originalTrap.getHandlerUnit()));
            cloneTrap.setBeginUnit((Unit)bindings.get(originalTrap.getBeginUnit()));
            cloneTrap.setEndUnit((Unit)bindings.get(originalTrap.getEndUnit()));
        }

        PatchingChain units = getUnits();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof IfStmt)
            {
                IfStmt ifs = (IfStmt)u;
                JGotoStmt jgs = new JGotoStmt(units.getSuccOf(u));
                units.insertAfter(jgs, u);
                JGotoStmt jumper = new JGotoStmt(ifs.getTarget());
                units.insertAfter(jumper, jgs);
                ifs.setTarget(jumper);
            } else
            if(u instanceof TableSwitchStmt)
            {
                TableSwitchStmt tss = (TableSwitchStmt)u;
                int targetCount = (tss.getHighIndex() - tss.getLowIndex()) + 1;
                for(int i = 0; i < targetCount; i++)
                {
                    JGotoStmt jgs = new JGotoStmt(tss.getTarget(i));
                    units.insertAfter(jgs, tss);
                    tss.setTarget(i, jgs);
                }

                JGotoStmt jgs = new JGotoStmt(tss.getDefaultTarget());
                units.insertAfter(jgs, tss);
                tss.setDefaultTarget(jgs);
            } else
            if(u instanceof LookupSwitchStmt)
            {
                LookupSwitchStmt lss = (LookupSwitchStmt)u;
                for(int i = 0; i < lss.getTargetCount(); i++)
                {
                    JGotoStmt jgs = new JGotoStmt(lss.getTarget(i));
                    units.insertAfter(jgs, lss);
                    lss.setTarget(i, jgs);
                }

                JGotoStmt jgs = new JGotoStmt(lss.getDefaultTarget());
                units.insertAfter(jgs, lss);
                lss.setDefaultTarget(jgs);
            }
        } while(true);
        Trap t;
        JGotoStmt jgs;
        for(Iterator iterator = getTraps().iterator(); iterator.hasNext(); t.setHandlerUnit(jgs))
        {
            t = (Trap)iterator.next();
            jgs = new JGotoStmt(t.getHandlerUnit());
            units.addLast(jgs);
        }

        units = getLocals().iterator();
        do
        {
            if(!units.hasNext())
                break;
            Local l = (Local)units.next();
            Type t = l.getType();
            if(t instanceof RefType)
            {
                RefType rt = (RefType)t;
                String className = rt.getSootClass().toString();
                String packageName = rt.getSootClass().getJavaPackageName();
                String classPackageName = packageName;
                if(className.lastIndexOf('.') > 0)
                    classPackageName = className.substring(0, className.lastIndexOf('.'));
                if(!packageName.equals(classPackageName))
                    throw new DecompilationException("Unable to retrieve package name for identifier. Please report to developer.");
                addToImportList(className);
            }
        } while(true);
        units = getUnits().iterator();
        do
        {
            if(!units.hasNext())
                break;
            Unit u = (Unit)units.next();
            if(u instanceof IfStmt)
                javafy(((IfStmt)u).getConditionBox());
            else
            if(u instanceof ThrowStmt)
                javafy(((ThrowStmt)u).getOpBox());
            else
            if(u instanceof TableSwitchStmt)
                javafy(((TableSwitchStmt)u).getKeyBox());
            else
            if(u instanceof LookupSwitchStmt)
                javafy(((LookupSwitchStmt)u).getKeyBox());
            else
            if(u instanceof MonitorStmt)
                javafy(((MonitorStmt)u).getOpBox());
            else
            if(u instanceof DefinitionStmt)
            {
                DefinitionStmt ds = (DefinitionStmt)u;
                javafy(ds.getRightOpBox());
                javafy(ds.getLeftOpBox());
                Value rightOp = ds.getRightOp();
                if(rightOp instanceof IntConstant)
                    ds.getRightOpBox().setValue(DIntConstant.v(((IntConstant)rightOp).value, ds.getLeftOp().getType()));
            } else
            if(u instanceof ReturnStmt)
            {
                ReturnStmt rs = (ReturnStmt)u;
                Value op = rs.getOp();
                if(op instanceof IntConstant)
                    rs.getOpBox().setValue(DIntConstant.v(((IntConstant)op).value, body.getMethod().getReturnType()));
                else
                    javafy(rs.getOpBox());
            } else
            if(u instanceof InvokeStmt)
                javafy(((InvokeStmt)u).getInvokeExprBox());
        } while(true);
        units = getUnits().iterator();
        do
        {
            if(!units.hasNext())
                break;
            Unit u = (Unit)units.next();
            if(u instanceof IdentityStmt)
            {
                IdentityStmt ids = (IdentityStmt)u;
                Value ids_rightOp = ids.getRightOp();
                Value ids_leftOp = ids.getLeftOp();
                if((ids_leftOp instanceof Local) && (ids_rightOp instanceof ThisRef))
                {
                    Local thisLocal = (Local)ids_leftOp;
                    thisLocals.add(thisLocal);
                    thisLocal.setName("this");
                }
            }
            if(u instanceof DefinitionStmt)
            {
                DefinitionStmt ds = (DefinitionStmt)u;
                Value rightOp = ds.getRightOp();
                if(rightOp instanceof ParameterRef)
                    pMap.put(Integer.valueOf(((ParameterRef)rightOp).getIndex()), ds.getLeftOp());
                if(rightOp instanceof CaughtExceptionRef)
                    caughtrefs.add((CaughtExceptionRef)rightOp);
            }
        } while(true);
        units = getUnits().iterator();
        do
        {
            if(!units.hasNext())
                break;
            Unit u = (Unit)units.next();
            if(u instanceof InvokeStmt)
            {
                InvokeStmt ivs = (InvokeStmt)u;
                Value ie = ivs.getInvokeExpr();
                if(ie instanceof InstanceInvokeExpr)
                {
                    InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                    Value base = iie.getBase();
                    if((base instanceof Local) && "this".equals(((Local)base).getName()))
                    {
                        String name = iie.getMethodRef().name();
                        if("<init>".equals(name) || "<clinit>".equals(name))
                        {
                            if(constructorUnit != null)
                                throw new RuntimeException("More than one candidate for constructor found.");
                            constructorExpr = iie;
                            constructorUnit = u;
                        }
                    }
                }
            }
        } while(true);
    }

    private void javafy(ValueBox vb)
    {
        Value v = vb.getValue();
        if(v instanceof Expr)
            javafy_expr(vb);
        else
        if(v instanceof Ref)
            javafy_ref(vb);
        else
        if(v instanceof Local)
            javafy_local(vb);
        else
        if(v instanceof Constant)
            javafy_constant(vb);
    }

    private void javafy_expr(ValueBox vb)
    {
        Expr e = (Expr)vb.getValue();
        if(e instanceof BinopExpr)
            javafy_binop_expr(vb);
        else
        if(e instanceof UnopExpr)
            javafy_unop_expr(vb);
        else
        if(e instanceof CastExpr)
            javafy_cast_expr(vb);
        else
        if(e instanceof NewArrayExpr)
            javafy_newarray_expr(vb);
        else
        if(e instanceof NewMultiArrayExpr)
            javafy_newmultiarray_expr(vb);
        else
        if(e instanceof InstanceOfExpr)
            javafy_instanceof_expr(vb);
        else
        if(e instanceof InvokeExpr)
            javafy_invoke_expr(vb);
        else
        if(e instanceof NewExpr)
            javafy_new_expr(vb);
    }

    private void javafy_ref(ValueBox vb)
    {
        Ref r = (Ref)vb.getValue();
        if(r instanceof StaticFieldRef)
        {
            SootFieldRef fieldRef = ((StaticFieldRef)r).getFieldRef();
            String className = fieldRef.declaringClass().toString();
            String packageName = fieldRef.declaringClass().getJavaPackageName();
            String classPackageName = packageName;
            if(className.lastIndexOf('.') > 0)
                classPackageName = className.substring(0, className.lastIndexOf('.'));
            if(!packageName.equals(classPackageName))
                throw new DecompilationException("Unable to retrieve package name for identifier. Please report to developer.");
            addToImportList(className);
            vb.setValue(new DStaticFieldRef(fieldRef, getMethod().getDeclaringClass().getName()));
        } else
        if(r instanceof ArrayRef)
        {
            ArrayRef ar = (ArrayRef)r;
            javafy(ar.getBaseBox());
            javafy(ar.getIndexBox());
        } else
        if(r instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)r;
            javafy(ifr.getBaseBox());
            vb.setValue(new DInstanceFieldRef(ifr.getBase(), ifr.getFieldRef(), thisLocals));
        } else
        if(r instanceof ThisRef)
        {
            ThisRef tr = (ThisRef)r;
            vb.setValue(new DThisRef((RefType)tr.getType()));
        }
    }

    private void javafy_local(ValueBox valuebox)
    {
    }

    private void javafy_constant(ValueBox valuebox)
    {
    }

    private void javafy_binop_expr(ValueBox vb)
    {
        BinopExpr boe = (BinopExpr)vb.getValue();
        ValueBox leftOpBox = boe.getOp1Box();
        ValueBox rightOpBox = boe.getOp2Box();
        Value leftOp = leftOpBox.getValue();
        Value rightOp = rightOpBox.getValue();
        if(rightOp instanceof IntConstant)
        {
            if(!(leftOp instanceof IntConstant))
            {
                javafy(leftOpBox);
                leftOp = leftOpBox.getValue();
                if(boe instanceof ConditionExpr)
                    rightOpBox.setValue(DIntConstant.v(((IntConstant)rightOp).value, leftOp.getType()));
                else
                    rightOpBox.setValue(DIntConstant.v(((IntConstant)rightOp).value, null));
            }
        } else
        if(leftOp instanceof IntConstant)
        {
            javafy(rightOpBox);
            rightOp = rightOpBox.getValue();
            if(boe instanceof ConditionExpr)
                leftOpBox.setValue(DIntConstant.v(((IntConstant)leftOp).value, rightOp.getType()));
            else
                leftOpBox.setValue(DIntConstant.v(((IntConstant)leftOp).value, null));
        } else
        {
            javafy(rightOpBox);
            rightOp = rightOpBox.getValue();
            javafy(leftOpBox);
            leftOp = leftOpBox.getValue();
        }
        if(boe instanceof CmpExpr)
            vb.setValue(new DCmpExpr(leftOp, rightOp));
        else
        if(boe instanceof CmplExpr)
            vb.setValue(new DCmplExpr(leftOp, rightOp));
        else
        if(boe instanceof CmpgExpr)
            vb.setValue(new DCmpgExpr(leftOp, rightOp));
    }

    private void javafy_unop_expr(ValueBox vb)
    {
        UnopExpr uoe = (UnopExpr)vb.getValue();
        javafy(uoe.getOpBox());
        if(uoe instanceof LengthExpr)
            vb.setValue(new DLengthExpr(((LengthExpr)uoe).getOp()));
        else
        if(uoe instanceof NegExpr)
            vb.setValue(new DNegExpr(((NegExpr)uoe).getOp()));
    }

    private void javafy_cast_expr(ValueBox vb)
    {
        CastExpr ce = (CastExpr)vb.getValue();
        javafy(ce.getOpBox());
    }

    private void javafy_newarray_expr(ValueBox vb)
    {
        NewArrayExpr nae = (NewArrayExpr)vb.getValue();
        javafy(nae.getSizeBox());
        vb.setValue(new DNewArrayExpr(nae.getBaseType(), nae.getSize()));
    }

    private void javafy_newmultiarray_expr(ValueBox vb)
    {
        NewMultiArrayExpr nmae = (NewMultiArrayExpr)vb.getValue();
        for(int i = 0; i < nmae.getSizeCount(); i++)
            javafy(nmae.getSizeBox(i));

        vb.setValue(new DNewMultiArrayExpr(nmae.getBaseType(), nmae.getSizes()));
    }

    private void javafy_instanceof_expr(ValueBox vb)
    {
        InstanceOfExpr ioe = (InstanceOfExpr)vb.getValue();
        javafy(ioe.getOpBox());
    }

    private void javafy_invoke_expr(ValueBox vb)
    {
        InvokeExpr ie = (InvokeExpr)vb.getValue();
        String className = ie.getMethodRef().declaringClass().toString();
        String packageName = ie.getMethodRef().declaringClass().getJavaPackageName();
        String classPackageName = packageName;
        if(className.lastIndexOf('.') > 0)
            classPackageName = className.substring(0, className.lastIndexOf('.'));
        if(!packageName.equals(classPackageName))
            throw new DecompilationException("Unable to retrieve package name for identifier. Please report to developer.");
        addToImportList(className);
        for(int i = 0; i < ie.getArgCount(); i++)
        {
            Value arg = ie.getArg(i);
            if(arg instanceof IntConstant)
                ie.getArgBox(i).setValue(DIntConstant.v(((IntConstant)arg).value, ie.getMethodRef().parameterType(i)));
            else
                javafy(ie.getArgBox(i));
        }

        if(ie instanceof InstanceInvokeExpr)
        {
            javafy(((InstanceInvokeExpr)ie).getBaseBox());
            if(ie instanceof VirtualInvokeExpr)
            {
                VirtualInvokeExpr vie = (VirtualInvokeExpr)ie;
                vb.setValue(new DVirtualInvokeExpr(vie.getBase(), vie.getMethodRef(), vie.getArgs(), thisLocals));
            } else
            if(ie instanceof SpecialInvokeExpr)
            {
                SpecialInvokeExpr sie = (SpecialInvokeExpr)ie;
                vb.setValue(new DSpecialInvokeExpr(sie.getBase(), sie.getMethodRef(), sie.getArgs()));
            } else
            if(ie instanceof InterfaceInvokeExpr)
            {
                InterfaceInvokeExpr iie = (InterfaceInvokeExpr)ie;
                vb.setValue(new DInterfaceInvokeExpr(iie.getBase(), iie.getMethodRef(), iie.getArgs()));
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("InstanceInvokeExpr ").append(ie).append(" not javafied correctly").toString());
            }
        } else
        if(ie instanceof StaticInvokeExpr)
        {
            StaticInvokeExpr sie = (StaticInvokeExpr)ie;
            if(sie instanceof NewInvokeExpr)
            {
                NewInvokeExpr nie = (NewInvokeExpr)sie;
                RefType rt = nie.getBaseType();
                className = rt.getSootClass().toString();
                packageName = rt.getSootClass().getJavaPackageName();
                classPackageName = packageName;
                if(className.lastIndexOf('.') > 0)
                    classPackageName = className.substring(0, className.lastIndexOf('.'));
                if(!packageName.equals(classPackageName))
                    throw new DecompilationException("Unable to retrieve package name for identifier. Please report to developer.");
                addToImportList(className);
                vb.setValue(new DNewInvokeExpr((RefType)nie.getType(), nie.getMethodRef(), nie.getArgs()));
            } else
            {
                SootMethodRef methodRef = sie.getMethodRef();
                className = methodRef.declaringClass().toString();
                packageName = methodRef.declaringClass().getJavaPackageName();
                classPackageName = packageName;
                if(className.lastIndexOf('.') > 0)
                    classPackageName = className.substring(0, className.lastIndexOf('.'));
                if(!packageName.equals(classPackageName))
                    throw new DecompilationException("Unable to retrieve package name for identifier. Please report to developer.");
                addToImportList(className);
                vb.setValue(new DStaticInvokeExpr(methodRef, sie.getArgs()));
            }
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("InvokeExpr ").append(ie).append(" not javafied correctly").toString());
        }
    }

    private void javafy_new_expr(ValueBox vb)
    {
        NewExpr ne = (NewExpr)vb.getValue();
        String className = ne.getBaseType().getSootClass().toString();
        String packageName = ne.getBaseType().getSootClass().getJavaPackageName();
        String classPackageName = packageName;
        if(className.lastIndexOf('.') > 0)
            classPackageName = className.substring(0, className.lastIndexOf('.'));
        if(!packageName.equals(classPackageName))
        {
            throw new DecompilationException("Unable to retrieve package name for identifier. Please report to developer.");
        } else
        {
            addToImportList(className);
            return;
        }
    }

    public void addToImportList(String className)
    {
        if(!className.isEmpty())
            importList.add(className);
    }

    public void debug(String methodName, String debug)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append(methodName).append("    DEBUG: ").append(debug).toString());
    }

    public boolean DEBUG;
    private Map pMap;
    private Set consumedConditions;
    private HashSet thisLocals;
    private IterableSet synchronizedBlockFacts;
    private IterableSet exceptionFacts;
    private IterableSet monitorFacts;
    private IterableSet importList;
    private Local controlLocal;
    private InstanceInvokeExpr constructorExpr;
    private Unit constructorUnit;
    private List caughtrefs;
}
