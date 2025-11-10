// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBody.java

package soot.dexpler;

import com.google.common.collect.ArrayListMultimap;
import java.io.File;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.analysis.*;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.debug.DebugItem;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.immutable.debug.*;
import org.jf.dexlib2.util.MethodUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dexpler.instructions.DanglingInstruction;
import soot.dexpler.instructions.DeferableInstruction;
import soot.dexpler.instructions.DexlibAbstractInstruction;
import soot.dexpler.instructions.InstructionFactory;
import soot.dexpler.instructions.MoveExceptionInstruction;
import soot.dexpler.instructions.OdexInstruction;
import soot.dexpler.instructions.PseudoInstruction;
import soot.dexpler.instructions.RetypeableInstruction;
import soot.jimple.*;
import soot.jimple.internal.JIdentityStmt;
import soot.jimple.toolkits.base.Aggregator;
import soot.jimple.toolkits.scalar.*;
import soot.jimple.toolkits.typing.TypeAssigner;
import soot.options.JBOptions;
import soot.options.Options;
import soot.tagkit.LineNumberTag;
import soot.tagkit.SourceLineNumberTag;
import soot.toolkits.exceptions.TrapTightener;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.dexpler:
//            IDalvikTyper, InvalidDalvikBytecodeException, DexNullIfTransformer, DexType, 
//            DexTrapStackFixer, DexJumpChainShortener, DexReturnInliner, DexArrayInitReducer, 
//            DexNumTransformer, DexReturnValuePropagator, DexNullThrowTransformer, DexNullTransformer, 
//            DexIfTransformer, DexNullArrayRefTransformer, DexNullInstanceofTransformer, TrapMinimizer, 
//            DexReturnPacker, DalvikThrowAnalysis

public class DexBody
{
    protected class RegDbgEntry
    {

        public int startAddress;
        public int endAddress;
        public int register;
        public String name;
        public Type type;
        public String signature;
        final DexBody this$0;

        public RegDbgEntry(int sa, int ea, int reg, String nam, String ty, String sig)
        {
            this.this$0 = DexBody.this;
            super();
            startAddress = sa;
            endAddress = ea;
            register = reg;
            name = nam;
            type = DexType.toSoot(ty);
            signature = sig;
        }
    }


    PseudoInstruction isAddressInData(int a)
    {
        for(Iterator iterator = pseudoInstructionData.iterator(); iterator.hasNext();)
        {
            PseudoInstruction pi = (PseudoInstruction)iterator.next();
            int fb = pi.getDataFirstByte();
            int lb = pi.getDataLastByte();
            if(fb <= a && a <= lb)
                return pi;
        }

        return null;
    }

    protected String freshLocalName(String hint)
    {
        if(hint == null || hint.equals(""))
            hint = "$local";
        String fresh;
        if(!takenLocalNames.contains(hint))
        {
            fresh = hint;
        } else
        {
            int i = 1;
            do
            {
                fresh = (new StringBuilder()).append(hint).append(Integer.toString(i)).toString();
                if(!takenLocalNames.contains(fresh))
                    break;
                i++;
            } while(true);
        }
        takenLocalNames.add(fresh);
        return fresh;
    }

    protected DexBody(org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexFile, Method method, RefType declaringClassType)
    {
        pseudoInstructionData = new ArrayList();
        localSplitter = null;
        unreachableCodeEliminator = null;
        copyPropagator = null;
        MethodImplementation code = method.getImplementation();
        if(code == null)
            throw new RuntimeException((new StringBuilder()).append("error: no code for method ").append(method.getName()).toString());
        this.declaringClassType = declaringClassType;
        tries = code.getTryBlocks();
        List parameters = method.getParameters();
        if(parameters != null)
        {
            parameterNames = new ArrayList();
            parameterTypes = new ArrayList();
            MethodParameter param;
            for(Iterator iterator = method.getParameters().iterator(); iterator.hasNext(); parameterTypes.add(DexType.toSoot(param.getType())))
            {
                param = (MethodParameter)iterator.next();
                parameterNames.add(param.getName());
            }

        } else
        {
            parameterNames = Collections.emptyList();
            parameterTypes = Collections.emptyList();
        }
        isStatic = Modifier.isStatic(method.getAccessFlags());
        numRegisters = code.getRegisterCount();
        numParameterRegisters = MethodUtil.getParameterRegisterCount(method);
        if(!isStatic)
            numParameterRegisters--;
        instructions = new ArrayList();
        instructionAtAddress = new HashMap();
        takenLocalNames = new HashSet();
        registerLocals = new Local[numRegisters];
        extractDexInstructions(code);
        if(numParameterRegisters > numRegisters)
            throw new RuntimeException((new StringBuilder()).append("Malformed dex file: insSize (").append(numParameterRegisters).append(") > registersSize (").append(numRegisters).append(")").toString());
        Iterator iterator1 = code.getDebugItems().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            DebugItem di = (DebugItem)iterator1.next();
            if(di instanceof ImmutableLineNumber)
            {
                ImmutableLineNumber ln = (ImmutableLineNumber)di;
                DexlibAbstractInstruction ins = instructionAtAddress(ln.getCodeAddress());
                if(ins != null)
                    ins.setLineNumber(ln.getLineNumber());
            } else
            if((di instanceof ImmutableStartLocal) || (di instanceof ImmutableRestartLocal))
            {
                int reg;
                int codeAddr;
                String type;
                String signature;
                String name;
                if(di instanceof ImmutableStartLocal)
                {
                    ImmutableStartLocal sl = (ImmutableStartLocal)di;
                    reg = sl.getRegister();
                    codeAddr = sl.getCodeAddress();
                    name = sl.getName();
                    type = sl.getType();
                    signature = sl.getSignature();
                } else
                {
                    ImmutableRestartLocal sl = (ImmutableRestartLocal)di;
                    reg = sl.getRegister();
                    codeAddr = sl.getCodeAddress();
                    name = sl.getName();
                    type = sl.getType();
                    signature = sl.getSignature();
                }
                if(name != null && type != null)
                    localDebugs.put(Integer.valueOf(reg), new RegDbgEntry(codeAddr, -1, reg, name, type, signature));
            } else
            if(di instanceof ImmutableEndLocal)
            {
                ImmutableEndLocal el = (ImmutableEndLocal)di;
                List lds = localDebugs.get(Integer.valueOf(el.getRegister()));
                if(lds != null && !lds.isEmpty())
                    ((RegDbgEntry)lds.get(lds.size() - 1)).endAddress = el.getCodeAddress();
            }
        } while(true);
        dexEntry = dexFile;
        this.method = method;
    }

    protected void extractDexInstructions(MethodImplementation code)
    {
        int address = 0;
        for(Iterator iterator = code.getInstructions().iterator(); iterator.hasNext();)
        {
            Instruction instruction = (Instruction)iterator.next();
            DexlibAbstractInstruction dexInstruction = InstructionFactory.fromInstruction(instruction, address);
            instructions.add(dexInstruction);
            instructionAtAddress.put(Integer.valueOf(address), dexInstruction);
            address += instruction.getCodeUnits();
        }

    }

    public Set usedTypes()
    {
        Set types = new HashSet();
        DexlibAbstractInstruction i;
        for(Iterator iterator = instructions.iterator(); iterator.hasNext(); types.addAll(i.introducedTypes()))
            i = (DexlibAbstractInstruction)iterator.next();

        if(tries != null)
        {
            for(Iterator iterator1 = tries.iterator(); iterator1.hasNext();)
            {
                TryBlock tryItem = (TryBlock)iterator1.next();
                List hList = tryItem.getExceptionHandlers();
                Iterator iterator2 = hList.iterator();
                while(iterator2.hasNext()) 
                {
                    ExceptionHandler handler = (ExceptionHandler)iterator2.next();
                    String exType = handler.getExceptionType();
                    if(exType != null)
                        types.add(DexType.toSoot(exType));
                }
            }

        }
        return types;
    }

    public void add(Unit u)
    {
        getBody().getUnits().add(u);
    }

    public void addDeferredJimplification(DeferableInstruction i)
    {
        deferredInstructions.add(i);
    }

    public void addRetype(RetypeableInstruction i)
    {
        instructionsToRetype.add(i);
    }

    public Body getBody()
    {
        if(jBody == null)
            throw new RuntimeException("No jimplification happened yet, no body available.");
        else
            return jBody;
    }

    public Local[] getRegisterLocals()
    {
        return registerLocals;
    }

    public Local getRegisterLocal(int num)
        throws InvalidDalvikBytecodeException
    {
        int totalRegisters = registerLocals.length;
        if(num > totalRegisters)
            throw new InvalidDalvikBytecodeException((new StringBuilder()).append("Trying to access register ").append(num).append(" but only ").append(totalRegisters).append(" is/are available.").toString());
        else
            return registerLocals[num];
    }

    public Local getStoreResultLocal()
    {
        return storeResultLocal;
    }

    public DexlibAbstractInstruction instructionAtAddress(int address)
    {
        DexlibAbstractInstruction i;
        for(i = null; i == null && address >= 0; address--)
            i = (DexlibAbstractInstruction)instructionAtAddress.get(Integer.valueOf(address));

        return i;
    }

    public Body jimplify(Body b, SootMethod m)
    {
        Jimple jimple = Jimple.v();
        UnknownType unknownType = UnknownType.v();
        NullConstant nullConstant = NullConstant.v();
        Options options = Options.v();
        JBOptions jbOptions = new JBOptions(PhaseOptions.v().getPhaseOptions("jb"));
        jBody = (JimpleBody)b;
        deferredInstructions = new ArrayList();
        instructionsToRetype = new HashSet();
        if(jbOptions.use_original_names())
            PhaseOptions.v().setPhaseOptionIfUnset("jb.lns", "only-stack-locals");
        if(jbOptions.stabilize_local_names())
            PhaseOptions.v().setPhaseOption("jb.lns", "sort-locals:true");
        List paramLocals = new LinkedList();
        if(!isStatic)
        {
            int thisRegister = numRegisters - numParameterRegisters - 1;
            Local thisLocal = jimple.newLocal(freshLocalName("this"), unknownType);
            jBody.getLocals().add(thisLocal);
            registerLocals[thisRegister] = thisLocal;
            JIdentityStmt idStmt = (JIdentityStmt)jimple.newIdentityStmt(thisLocal, jimple.newThisRef(declaringClassType));
            add(idStmt);
            paramLocals.add(thisLocal);
        }
        int i = 0;
        int argIdx = 0;
        int parameterRegister = numRegisters - numParameterRegisters;
        for(Iterator iterator = parameterTypes.iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            String localName = null;
            Type localType = null;
            if(jbOptions.use_original_names())
                try
                {
                    localName = (String)parameterNames.get(argIdx);
                    localType = (Type)parameterTypes.get(argIdx);
                }
                catch(Exception ex)
                {
                    logger.error("Exception while reading original parameter names.", ex);
                }
            if(localName == null && localDebugs.containsKey(Integer.valueOf(parameterRegister)))
                localName = ((RegDbgEntry)localDebugs.get(Integer.valueOf(parameterRegister)).get(0)).name;
            else
                localName = (new StringBuilder()).append("$u").append(parameterRegister).toString();
            if(localType == null)
                localType = unknownType;
            Local gen = jimple.newLocal(freshLocalName(localName), localType);
            jBody.getLocals().add(gen);
            registerLocals[parameterRegister] = gen;
            JIdentityStmt idStmt = (JIdentityStmt)jimple.newIdentityStmt(gen, jimple.newParameterRef(t, i++));
            add(idStmt);
            paramLocals.add(gen);
            if((t instanceof LongType) || (t instanceof DoubleType))
            {
                parameterRegister++;
                String name;
                if(localDebugs.containsKey(Integer.valueOf(parameterRegister)))
                    name = ((RegDbgEntry)localDebugs.get(Integer.valueOf(parameterRegister)).get(0)).name;
                else
                    name = (new StringBuilder()).append("$u").append(parameterRegister).toString();
                Local g = jimple.newLocal(freshLocalName(name), unknownType);
                jBody.getLocals().add(g);
                registerLocals[parameterRegister] = g;
            }
            parameterRegister++;
            argIdx++;
        }

        for(i = 0; i < numRegisters - numParameterRegisters - (isStatic ? 0 : 1); i++)
        {
            String name;
            if(localDebugs.containsKey(Integer.valueOf(i)))
                name = ((RegDbgEntry)localDebugs.get(Integer.valueOf(i)).get(0)).name;
            else
                name = (new StringBuilder()).append("$u").append(i).toString();
            registerLocals[i] = jimple.newLocal(freshLocalName(name), unknownType);
            jBody.getLocals().add(registerLocals[i]);
        }

        storeResultLocal = jimple.newLocal(freshLocalName("$u-1"), unknownType);
        jBody.getLocals().add(storeResultLocal);
        DexFile dexFile = dexEntry.getDexFile();
        boolean isOdex = (dexFile instanceof DexBackedDexFile) ? ((DexBackedDexFile)dexFile).supportsOptimizedOpcodes() : false;
        ClassPath cp = null;
        if(isOdex)
        {
            String sootClasspath[] = options.soot_classpath().split(File.pathSeparator);
            List classpathList = new ArrayList();
            String as[] = sootClasspath;
            int j = as.length;
            for(int k = 0; k < j; k++)
            {
                String str = as[k];
                classpathList.add(str);
            }

            try
            {
                ClassPathResolver resolver = new ClassPathResolver(classpathList, classpathList, classpathList, dexEntry);
                cp = new ClassPath((ClassProvider[])resolver.getResolvedClassProviders().toArray(new ClassProvider[0]));
            }
            catch(IOException e)
            {
                throw new RuntimeException(e);
            }
        }
        int prevLineNumber = -1;
        DexlibAbstractInstruction instruction;
        for(Iterator iterator1 = instructions.iterator(); iterator1.hasNext(); instruction.jimplify(this))
        {
            instruction = (DexlibAbstractInstruction)iterator1.next();
            if(isOdex && (instruction instanceof OdexInstruction))
                ((OdexInstruction)instruction).deOdex(dexFile, method, cp);
            if(dangling != null)
            {
                dangling.finalize(this, instruction);
                dangling = null;
            }
            if(instruction.getLineNumber() > 0)
                prevLineNumber = instruction.getLineNumber();
            else
                instruction.setLineNumber(prevLineNumber);
        }

        if(dangling != null)
            dangling.finalize(this, null);
        DeferableInstruction instruction;
        for(Iterator iterator2 = deferredInstructions.iterator(); iterator2.hasNext(); instruction.deferredJimplify(this))
            instruction = (DeferableInstruction)iterator2.next();

        if(tries != null)
            addTraps();
        if(options.keep_line_number())
            fixLineNumbers();
        instructions = null;
        instructionAtAddress.clear();
        deferredInstructions = null;
        dangling = null;
        tries = null;
        parameterNames.clear();
        DexTrapStackFixer.v().transform(jBody);
        DexJumpChainShortener.v().transform(jBody);
        DexReturnInliner.v().transform(jBody);
        DexArrayInitReducer.v().transform(jBody);
        getLocalSplitter().transform(jBody);
        getUnreachableCodeEliminator().transform(jBody);
        DeadAssignmentEliminator.v().transform(jBody);
        UnusedLocalEliminator.v().transform(jBody);
        RetypeableInstruction i;
        for(Iterator iterator3 = instructionsToRetype.iterator(); iterator3.hasNext(); i.retype(jBody))
            i = (RetypeableInstruction)iterator3.next();

        DexNumTransformer.v().transform(jBody);
        DexReturnValuePropagator.v().transform(jBody);
        getCopyPopagator().transform(jBody);
        DexNullThrowTransformer.v().transform(jBody);
        DexNullTransformer.v().transform(jBody);
        DexIfTransformer.v().transform(jBody);
        DeadAssignmentEliminator.v().transform(jBody);
        UnusedLocalEliminator.v().transform(jBody);
        DexNullArrayRefTransformer.v().transform(jBody);
        DexNullInstanceofTransformer.v().transform(jBody);
        DexNullIfTransformer ni = DexNullIfTransformer.v();
        ni.transform(jBody);
        if(ni.hasModifiedBody())
        {
            ConditionalBranchFolder.v().transform(jBody);
            UnreachableCodeEliminator.v().transform(jBody);
            DeadAssignmentEliminator.v().transform(jBody);
            UnconditionalBranchFolder.v().transform(jBody);
        }
        TypeAssigner.v().transform(jBody);
        RefType objectType = RefType.v("java.lang.Object");
        LocalPacker.v().transform(jBody);
        UnusedLocalEliminator.v().transform(jBody);
        PackManager.v().getTransform("jb.lns").apply(jBody);
        if(Options.v().wrong_staticness() == 3 || Options.v().wrong_staticness() == 4)
        {
            FieldStaticnessCorrector.v().transform(jBody);
            MethodStaticnessCorrector.v().transform(jBody);
        }
        TrapTightener.v().transform(jBody);
        TrapMinimizer.v().transform(jBody);
        Aggregator.v().transform(jBody);
        ConditionalBranchFolder.v().transform(jBody);
        ConstantCastEliminator.v().transform(jBody);
        IdentityCastEliminator.v().transform(jBody);
        IdentityOperationEliminator.v().transform(jBody);
        UnreachableCodeEliminator.v().transform(jBody);
        DeadAssignmentEliminator.v().transform(jBody);
        UnusedLocalEliminator.v().transform(jBody);
        NopEliminator.v().transform(jBody);
        DexReturnPacker.v().transform(jBody);
        Iterator iterator4 = jBody.getUnits().iterator();
        do
        {
            if(!iterator4.hasNext())
                break;
            Unit u = (Unit)iterator4.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt ass = (AssignStmt)u;
                if(ass.getRightOp() instanceof CastExpr)
                {
                    CastExpr c = (CastExpr)ass.getRightOp();
                    if(c.getType() instanceof NullType)
                        ass.setRightOp(nullConstant);
                }
            }
            if(u instanceof DefinitionStmt)
            {
                DefinitionStmt def = (DefinitionStmt)u;
                if((def.getLeftOp() instanceof Local) && (def.getRightOp() instanceof CaughtExceptionRef))
                {
                    Type t = def.getLeftOp().getType();
                    if(t instanceof RefType)
                    {
                        RefType rt = (RefType)t;
                        if(rt.getSootClass().isPhantom() && !rt.getSootClass().hasSuperclass() && !rt.getSootClass().getName().equals("java.lang.Throwable"))
                            rt.getSootClass().setSuperclass(Scene.v().getSootClass("java.lang.Throwable"));
                    }
                }
            }
        } while(true);
        iterator4 = jBody.getLocals().iterator();
        do
        {
            if(!iterator4.hasNext())
                break;
            Local l = (Local)iterator4.next();
            Type t = l.getType();
            if(t instanceof NullType)
                l.setType(objectType);
        } while(true);
        PackManager.v().getTransform("jb.lns").apply(jBody);
        return jBody;
    }

    protected void fixLineNumbers()
    {
        int prevLn = -1;
        Iterator iterator = instructions.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            DexlibAbstractInstruction instruction = (DexlibAbstractInstruction)iterator.next();
            Unit unit = instruction.getUnit();
            int lineNumber = unit.getJavaSourceStartLineNumber();
            if(lineNumber < 0)
            {
                if(prevLn >= 0)
                {
                    unit.addTag(new LineNumberTag(prevLn));
                    unit.addTag(new SourceLineNumberTag(prevLn));
                }
            } else
            {
                prevLn = lineNumber;
            }
        } while(true);
    }

    protected LocalSplitter getLocalSplitter()
    {
        if(localSplitter == null)
            localSplitter = new LocalSplitter(DalvikThrowAnalysis.v());
        return localSplitter;
    }

    protected UnreachableCodeEliminator getUnreachableCodeEliminator()
    {
        if(unreachableCodeEliminator == null)
            unreachableCodeEliminator = new UnreachableCodeEliminator(DalvikThrowAnalysis.v());
        return unreachableCodeEliminator;
    }

    protected CopyPropagator getCopyPopagator()
    {
        if(copyPropagator == null)
            copyPropagator = new CopyPropagator(DalvikThrowAnalysis.v(), false);
        return copyPropagator;
    }

    public void setDanglingInstruction(DanglingInstruction i)
    {
        dangling = i;
    }

    public List instructionsAfter(DexlibAbstractInstruction instruction)
    {
        int i = instructions.indexOf(instruction);
        if(i == -1)
            throw new IllegalArgumentException((new StringBuilder()).append("Instruction").append(instruction).append("not part of this body.").toString());
        else
            return instructions.subList(i + 1, instructions.size());
    }

    public List instructionsBefore(DexlibAbstractInstruction instruction)
    {
        int i = instructions.indexOf(instruction);
        if(i == -1)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Instruction ").append(instruction).append(" not part of this body.").toString());
        } else
        {
            List l = new ArrayList();
            l.addAll(instructions.subList(0, i));
            Collections.reverse(l);
            return l;
        }
    }

    private void addTraps()
    {
        Jimple jimple = Jimple.v();
        for(Iterator iterator = tries.iterator(); iterator.hasNext();)
        {
            TryBlock tryItem = (TryBlock)iterator.next();
            int startAddress = tryItem.getStartCodeAddress();
            int length = tryItem.getCodeUnitCount();
            int endAddress = startAddress + length;
            Unit beginStmt = instructionAtAddress(startAddress).getUnit();
            Unit endStmt = instructionAtAddress(endAddress).getUnit();
            if(jBody.getUnits().getLast() == endStmt && instructionAtAddress(endAddress - 1).getUnit() == endStmt)
            {
                Unit nop = jimple.newNopStmt();
                jBody.getUnits().insertAfter(nop, endStmt);
                endStmt = nop;
            }
            List hList = tryItem.getExceptionHandlers();
            Iterator iterator1 = hList.iterator();
            while(iterator1.hasNext()) 
            {
                ExceptionHandler handler = (ExceptionHandler)iterator1.next();
                String exceptionType = handler.getExceptionType();
                if(exceptionType == null)
                    exceptionType = "Ljava/lang/Throwable;";
                Type t = DexType.toSoot(exceptionType);
                if(t instanceof RefType)
                {
                    SootClass exception = ((RefType)t).getSootClass();
                    DexlibAbstractInstruction instruction = instructionAtAddress(handler.getHandlerCodeAddress());
                    if(!(instruction instanceof MoveExceptionInstruction))
                        logger.debug((new StringBuilder()).append("").append(String.format("First instruction of trap handler unit not MoveException but %s", new Object[] {
                            instruction.getClass().getName()
                        })).toString());
                    else
                        ((MoveExceptionInstruction)instruction).setRealType(this, exception.getType());
                    soot.Trap trap = jimple.newTrap(exception, beginStmt, endStmt, instruction.getUnit());
                    jBody.getTraps().add(trap);
                }
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dexpler/DexBody);
    protected List instructions;
    protected Local registerLocals[];
    protected Local storeResultLocal;
    protected Map instructionAtAddress;
    protected List deferredInstructions;
    protected Set instructionsToRetype;
    protected DanglingInstruction dangling;
    protected int numRegisters;
    protected int numParameterRegisters;
    protected final List parameterTypes;
    protected final List parameterNames;
    protected boolean isStatic;
    protected JimpleBody jBody;
    protected List tries;
    protected RefType declaringClassType;
    protected final org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry;
    protected final Method method;
    private final ArrayListMultimap localDebugs = ArrayListMultimap.create();
    protected List pseudoInstructionData;
    protected Set takenLocalNames;
    private LocalSplitter localSplitter;
    private UnreachableCodeEliminator unreachableCodeEliminator;
    private CopyPropagator copyPropagator;

}
