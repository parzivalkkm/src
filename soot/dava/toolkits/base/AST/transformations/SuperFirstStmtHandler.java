// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SuperFirstStmtHandler.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.*;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.traversals.*;
import soot.grimp.internal.*;
import soot.jimple.*;
import soot.jimple.internal.JimpleLocal;

public class SuperFirstStmtHandler extends DepthFirstAdapter
{

    public SuperFirstStmtHandler(ASTMethodNode AST)
    {
        argsOneTypes = null;
        argsOneValues = null;
        argsTwoValues = null;
        argsTwoTypes = null;
        newSootPreInitMethod = null;
        newPreInitDavaBody = null;
        newASTPreInitMethod = null;
        newConstructor = null;
        newConstructorDavaBody = null;
        newASTConstructorMethod = null;
        mustInitializeIndex = 0;
        originalASTMethod = AST;
        initialize();
    }

    public SuperFirstStmtHandler(boolean verbose, ASTMethodNode AST)
    {
        super(verbose);
        argsOneTypes = null;
        argsOneValues = null;
        argsTwoValues = null;
        argsTwoTypes = null;
        newSootPreInitMethod = null;
        newPreInitDavaBody = null;
        newASTPreInitMethod = null;
        newConstructor = null;
        newConstructorDavaBody = null;
        newASTConstructorMethod = null;
        mustInitializeIndex = 0;
        originalASTMethod = AST;
        initialize();
    }

    public void initialize()
    {
        originalDavaBody = originalASTMethod.getDavaBody();
        originalConstructorUnit = originalDavaBody.get_ConstructorUnit();
        originalConstructorExpr = originalDavaBody.get_ConstructorExpr();
        if(originalConstructorExpr != null)
        {
            argsTwoValues = originalConstructorExpr.getArgs();
            argsTwoTypes = new ArrayList();
            Type type;
            for(Iterator valIt = argsTwoValues.iterator(); valIt.hasNext(); argsTwoTypes.add(type))
            {
                Value val = (Value)valIt.next();
                type = val.getType();
            }

        }
        originalSootMethod = originalDavaBody.getMethod();
        originalSootClass = originalSootMethod.getDeclaringClass();
        originalPMap = originalDavaBody.get_ParamMap();
        argsOneTypes = originalSootMethod.getParameterTypes();
        argsOneValues = new ArrayList();
        Iterator typeIt = argsOneTypes.iterator();
        for(int count = 0; typeIt.hasNext(); count++)
        {
            Type t = (Type)typeIt.next();
            argsOneValues.add(originalPMap.get(new Integer(count)));
        }

    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Unit u = as.get_Stmt();
            if(u == originalConstructorUnit)
            {
                ASTParentNodeFinder parentFinder = new ASTParentNodeFinder();
                originalASTMethod.apply(parentFinder);
                Object tempParent = parentFinder.getParentOf(node);
                if(tempParent != originalASTMethod)
                {
                    removeInit();
                    return;
                }
                createSootPreInitMethod();
                createNewASTPreInitMethod(node);
                if(newASTPreInitMethod == null || !finalizePreInitMethod())
                {
                    removeInit();
                    return;
                }
                createNewConstructor();
                createNewASTConstructor(node);
                if(!createCallToSuper())
                {
                    removeInit();
                    return;
                }
                finalizeConstructor();
                if(changeOriginalAST())
                {
                    debug("SuperFirstStmtHandler....inASTStatementSeuqneNode", "Added PreInit");
                    G.v().SootMethodAddedByDava = true;
                    G.v().SootMethodsAdded.add(newSootPreInitMethod);
                    G.v().SootMethodsAdded.add(newConstructor);
                    G.v().SootClassNeedsDavaSuperHandlerClass.add(originalSootClass);
                }
            }
        } while(true);
    }

    public void removeInit()
    {
        List newBody = new ArrayList();
        List subBody = originalASTMethod.get_SubBodies();
        if(subBody.size() != 1)
            return;
        List oldBody = (List)subBody.get(0);
        Iterator oldIt = oldBody.iterator();
        do
        {
            if(!oldIt.hasNext())
                break;
            ASTNode node = (ASTNode)oldIt.next();
            if(!(node instanceof ASTStatementSequenceNode))
            {
                newBody.add(node);
            } else
            {
                ASTStatementSequenceNode seqNode = (ASTStatementSequenceNode)node;
                List newStmtList = new ArrayList();
                Iterator iterator = seqNode.getStatements().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    AugmentedStmt augStmt = (AugmentedStmt)iterator.next();
                    Stmt stmtTemp = augStmt.get_Stmt();
                    if(stmtTemp != originalConstructorUnit)
                        newStmtList.add(augStmt);
                } while(true);
                if(newStmtList.size() != 0)
                    newBody.add(new ASTStatementSequenceNode(newStmtList));
            }
        } while(true);
        originalASTMethod.replaceBody(newBody);
    }

    public boolean changeOriginalAST()
    {
        if(originalConstructorExpr == null)
        {
            return false;
        } else
        {
            List thisArgList = new ArrayList();
            thisArgList.addAll(argsOneValues);
            DStaticInvokeExpr newInvokeExpr = new DStaticInvokeExpr(newSootPreInitMethod.makeRef(), argsOneValues);
            thisArgList.add(newInvokeExpr);
            InstanceInvokeExpr tempExpr = new DSpecialInvokeExpr(originalConstructorExpr.getBase(), newConstructor.makeRef(), thisArgList);
            originalDavaBody.set_ConstructorExpr(tempExpr);
            GInvokeStmt s = new GInvokeStmt(tempExpr);
            originalDavaBody.set_ConstructorUnit(s);
            originalASTMethod.setDeclarations(new ASTStatementSequenceNode(new ArrayList()));
            originalASTMethod.replaceBody(new ArrayList());
            return true;
        }
    }

    private SootMethodRef makeMethodRef(String methodName, ArrayList args)
    {
        SootMethod method = Scene.v().makeSootMethod(methodName, args, RefType.v("java.lang.Object"));
        method.setDeclaringClass(new SootClass("DavaSuperHandler"));
        return method.makeRef();
    }

    private boolean createCallToSuper()
    {
        if(originalConstructorExpr == null)
            return false;
        SootClass parentClass = originalSootClass.getSuperclass();
        if(!parentClass.declaresMethod("<init>", argsTwoTypes))
            return false;
        SootMethod superConstructor = parentClass.getMethod("<init>", argsTwoTypes);
        List argsForConstructor = new ArrayList();
        int count = 0;
        RefType type = (new SootClass("DavaSuperHandler")).getType();
        Local jimpleLocal = new JimpleLocal("handler", type);
        ArrayList tempList = new ArrayList();
        tempList.add(IntType.v());
        SootMethodRef getMethodRef = makeMethodRef("get", tempList);
        List tempArgList = null;
        Value toAddExpr;
        for(Iterator typeIt = argsTwoTypes.iterator(); typeIt.hasNext(); argsForConstructor.add(toAddExpr))
        {
            Type tempType = (Type)typeIt.next();
            DIntConstant arg = DIntConstant.v(count, IntType.v());
            count++;
            tempArgList = new ArrayList();
            tempArgList.add(arg);
            DVirtualInvokeExpr tempInvokeExpr = new DVirtualInvokeExpr(jimpleLocal, getMethodRef, tempArgList, new HashSet());
            toAddExpr = getProperCasting(tempType, tempInvokeExpr);
            if(toAddExpr == null)
                throw new DecompilationException((new StringBuilder()).append("UNABLE TO CREATE TOADDEXPR:").append(tempType).toString());
        }

        mustInitializeIndex = count;
        DVirtualInvokeExpr virtualInvoke = new DVirtualInvokeExpr(originalConstructorExpr.getBase(), superConstructor.makeRef(), argsForConstructor, new HashSet());
        newConstructorDavaBody.set_ConstructorExpr(virtualInvoke);
        GInvokeStmt s = new GInvokeStmt(virtualInvoke);
        newConstructorDavaBody.set_ConstructorUnit(s);
        return true;
    }

    public Value getProperCasting(Type tempType, DVirtualInvokeExpr tempInvokeExpr)
    {
        if(tempType instanceof RefType)
            return new GCastExpr(tempInvokeExpr, tempType);
        if(tempType instanceof PrimType)
        {
            PrimType t = (PrimType)tempType;
            if(t == BooleanType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Boolean"));
                SootMethod tempMethod = Scene.v().makeSootMethod("booleanValue", new ArrayList(), BooleanType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Boolean"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == ByteType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Byte"));
                SootMethod tempMethod = Scene.v().makeSootMethod("byteValue", new ArrayList(), ByteType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Byte"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == CharType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Character"));
                SootMethod tempMethod = Scene.v().makeSootMethod("charValue", new ArrayList(), CharType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Character"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == DoubleType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Double"));
                SootMethod tempMethod = Scene.v().makeSootMethod("doubleValue", new ArrayList(), DoubleType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Double"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == FloatType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Float"));
                SootMethod tempMethod = Scene.v().makeSootMethod("floatValue", new ArrayList(), FloatType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Float"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == IntType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Integer"));
                SootMethod tempMethod = Scene.v().makeSootMethod("intValue", new ArrayList(), IntType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Integer"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == LongType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Long"));
                SootMethod tempMethod = Scene.v().makeSootMethod("longValue", new ArrayList(), LongType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Long"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            }
            if(t == ShortType.v())
            {
                Value tempExpr = new GCastExpr(tempInvokeExpr, RefType.v("java.lang.Short"));
                SootMethod tempMethod = Scene.v().makeSootMethod("shortValue", new ArrayList(), ShortType.v());
                tempMethod.setDeclaringClass(new SootClass("java.lang.Short"));
                SootMethodRef tempMethodRef = tempMethod.makeRef();
                return new DVirtualInvokeExpr(tempExpr, tempMethodRef, new ArrayList(), new HashSet());
            } else
            {
                throw new DecompilationException((new StringBuilder()).append("Unhandle primType:").append(tempType).toString());
            }
        } else
        {
            throw new DecompilationException((new StringBuilder()).append("The type:").append(tempType).append(" was not a reftye or primtype. PLEASE REPORT.").toString());
        }
    }

    private void finalizeConstructor()
    {
        newASTConstructorMethod.setDavaBody(newConstructorDavaBody);
        newConstructorDavaBody.getUnits().clear();
        newConstructorDavaBody.getUnits().addLast(newASTConstructorMethod);
        System.out.println((new StringBuilder()).append("Setting declaring class of method").append(newConstructor.getSubSignature()).toString());
        newConstructor.setDeclaringClass(originalSootClass);
    }

    private boolean finalizePreInitMethod()
    {
        newASTPreInitMethod.setDavaBody(newPreInitDavaBody);
        newPreInitDavaBody.getUnits().clear();
        newPreInitDavaBody.getUnits().addLast(newASTPreInitMethod);
        List subBodies = newASTPreInitMethod.get_SubBodies();
        if(subBodies.size() != 1)
            return false;
        List body = (List)subBodies.get(0);
        Iterator it = body.iterator();
        boolean empty = true;
label0:
        do
        {
            if(!it.hasNext())
                break;
            ASTNode tempNode = (ASTNode)it.next();
            if(!(tempNode instanceof ASTStatementSequenceNode))
            {
                empty = false;
                break;
            }
            List stmts = ((ASTStatementSequenceNode)tempNode).getStatements();
            Iterator iterator = stmts.iterator();
            Stmt s;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                AugmentedStmt as = (AugmentedStmt)iterator.next();
                s = as.get_Stmt();
            } while(s instanceof DVariableDeclarationStmt);
            empty = false;
        } while(empty);
        if(empty)
        {
            return false;
        } else
        {
            createDavaStoreStmts();
            return true;
        }
    }

    public void createNewASTConstructor(ASTStatementSequenceNode initNode)
    {
        List newConstructorBody = new ArrayList();
        List newStmts = new ArrayList();
        RefType type = (new SootClass("DavaSuperHandler")).getType();
        Local jimpleLocal = new JimpleLocal("handler", type);
        ArrayList tempList = new ArrayList();
        tempList.add(IntType.v());
        SootMethodRef getMethodRef = makeMethodRef("get", tempList);
        if(mustInitialize != null)
        {
            GAssignStmt assign;
            for(Iterator initIt = mustInitialize.iterator(); initIt.hasNext(); newStmts.add(new AugmentedStmt(assign)))
            {
                Local initLocal = (Local)initIt.next();
                Type tempType = initLocal.getType();
                DIntConstant arg = DIntConstant.v(mustInitializeIndex, IntType.v());
                mustInitializeIndex++;
                ArrayList tempArgList = new ArrayList();
                tempArgList.add(arg);
                DVirtualInvokeExpr tempInvokeExpr = new DVirtualInvokeExpr(jimpleLocal, getMethodRef, tempArgList, new HashSet());
                Value toAddExpr = getProperCasting(tempType, tempInvokeExpr);
                if(toAddExpr == null)
                    throw new DecompilationException((new StringBuilder()).append("UNABLE TO CREATE TOADDEXPR:").append(tempType).toString());
                assign = new GAssignStmt(initLocal, toAddExpr);
            }

        }
        Iterator it = initNode.getStatements().iterator();
        Stmt stmtTemp;
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt augStmt = (AugmentedStmt)it.next();
            stmtTemp = augStmt.get_Stmt();
        } while(stmtTemp != originalConstructorUnit);
        for(; it.hasNext(); newStmts.add(it.next()));
        if(newStmts.size() > 0)
            newConstructorBody.add(new ASTStatementSequenceNode(newStmts));
        List originalASTMethodSubBodies = originalASTMethod.get_SubBodies();
        if(originalASTMethodSubBodies.size() != 1)
            throw new CorruptASTException("size of ASTMethodNode subBody not 1");
        List oldASTBody = (List)originalASTMethodSubBodies.get(0);
        Iterator itOld = oldASTBody.iterator();
        boolean sanity = false;
        do
        {
            if(!itOld.hasNext())
                break;
            ASTNode tempNode = (ASTNode)itOld.next();
            if(!(tempNode instanceof ASTStatementSequenceNode) || !((ASTStatementSequenceNode)tempNode).getStatements().equals(initNode.getStatements()))
                continue;
            sanity = true;
            break;
        } while(true);
        if(!sanity)
            throw new DecompilationException("never found the init node");
        for(; itOld.hasNext(); newConstructorBody.add(itOld.next()));
        List newConstructorDeclarations = new ArrayList();
        DVariableDeclarationStmt varDecStmt;
        for(Iterator iterator = originalASTMethod.getDeclarations().getStatements().iterator(); iterator.hasNext(); newConstructorDeclarations.add(new AugmentedStmt((DVariableDeclarationStmt)varDecStmt.clone())))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            varDecStmt = (DVariableDeclarationStmt)as.get_Stmt();
        }

        ASTStatementSequenceNode newDecs = new ASTStatementSequenceNode(new ArrayList());
        if(newConstructorDeclarations.size() > 0)
        {
            newDecs = new ASTStatementSequenceNode(newConstructorDeclarations);
            newConstructorBody.add(0, newDecs);
        }
        newASTConstructorMethod = new ASTMethodNode(newConstructorBody);
        newASTConstructorMethod.setDeclarations(newDecs);
    }

    private void createNewConstructor()
    {
        String uniqueName = "<init>";
        List args = new ArrayList();
        args.addAll(argsOneTypes);
        RefType type = (new SootClass("DavaSuperHandler")).getType();
        args.add(type);
        newConstructor = Scene.v().makeSootMethod(uniqueName, args, IntType.v());
        newConstructor.setDeclaringClass(originalSootClass);
        newConstructor.setModifiers(1);
        newConstructorDavaBody = Dava.v().newBody(newConstructor);
        Map tempMap = new HashMap();
        Iterator typeIt = argsOneTypes.iterator();
        for(int count = 0; typeIt.hasNext(); count++)
        {
            Type t = (Type)typeIt.next();
            tempMap.put(new Integer(count), originalPMap.get(new Integer(count)));
        }

        tempMap.put(new Integer(argsOneTypes.size()), "handler");
        newConstructorDavaBody.set_ParamMap(tempMap);
        newConstructor.setActiveBody(newConstructorDavaBody);
    }

    private void createNewASTPreInitMethod(ASTStatementSequenceNode initNode)
    {
        List newPreinitBody = new ArrayList();
        List originalASTMethodSubBodies = originalASTMethod.get_SubBodies();
        if(originalASTMethodSubBodies.size() != 1)
            throw new CorruptASTException("size of ASTMethodNode subBody not 1");
        List oldASTBody = (List)originalASTMethodSubBodies.get(0);
        Iterator it = oldASTBody.iterator();
        boolean sanity = false;
        do
        {
            if(!it.hasNext())
                break;
            ASTNode tempNode = (ASTNode)it.next();
            if(tempNode instanceof ASTStatementSequenceNode)
            {
                if(((ASTStatementSequenceNode)tempNode).getStatements().equals(initNode.getStatements()))
                {
                    sanity = true;
                    break;
                }
                newPreinitBody.add(tempNode);
            } else
            {
                newPreinitBody.add(tempNode);
            }
        } while(true);
        if(!sanity)
            throw new DecompilationException("never found the init node");
        List newStmts = new ArrayList();
        List newPreinitDeclarations = initNode.getStatements().iterator();
        do
        {
            if(!newPreinitDeclarations.hasNext())
                break;
            AugmentedStmt augStmt = (AugmentedStmt)newPreinitDeclarations.next();
            Stmt stmtTemp = augStmt.get_Stmt();
            if(stmtTemp == originalConstructorUnit)
                break;
            newStmts.add(augStmt);
        } while(true);
        if(newStmts.size() > 0)
            newPreinitBody.add(new ASTStatementSequenceNode(newStmts));
        newPreinitDeclarations = new ArrayList();
        DVariableDeclarationStmt varDecStmt;
        for(Iterator iterator = originalASTMethod.getDeclarations().getStatements().iterator(); iterator.hasNext(); newPreinitDeclarations.add(new AugmentedStmt((DVariableDeclarationStmt)varDecStmt.clone())))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            varDecStmt = (DVariableDeclarationStmt)as.get_Stmt();
        }

        ASTStatementSequenceNode newDecs = new ASTStatementSequenceNode(new ArrayList());
        if(newPreinitDeclarations.size() > 0)
        {
            newDecs = new ASTStatementSequenceNode(newPreinitDeclarations);
            newPreinitBody.remove(0);
            newPreinitBody.add(0, newDecs);
        }
        if(newPreinitBody.size() < 1)
        {
            newASTPreInitMethod = null;
            return;
        } else
        {
            newASTPreInitMethod = new ASTMethodNode(newPreinitBody);
            newASTPreInitMethod.setDeclarations(newDecs);
            return;
        }
    }

    private void createSootPreInitMethod()
    {
        String uniqueName = getUniqueName();
        newSootPreInitMethod = Scene.v().makeSootMethod(uniqueName, argsOneTypes, (new SootClass("DavaSuperHandler")).getType());
        newSootPreInitMethod.setDeclaringClass(originalSootClass);
        newSootPreInitMethod.setModifiers(10);
        newPreInitDavaBody = Dava.v().newBody(newSootPreInitMethod);
        newPreInitDavaBody.set_ParamMap(originalPMap);
        newSootPreInitMethod.setActiveBody(newPreInitDavaBody);
    }

    private String getUniqueName()
    {
        String toReturn;
        int counter;
        List methodList;
        boolean done;
        toReturn = "preInit";
        counter = 0;
        methodList = originalSootClass.getMethods();
        done = false;
_L2:
        if(done)
            break; /* Loop/switch isn't completed */
        done = true;
        Iterator it = methodList.iterator();
        do
        {
label0:
            {
                if(!it.hasNext())
                    break label0;
                Object temp = it.next();
                if(temp instanceof SootMethod)
                {
                    SootMethod method = (SootMethod)temp;
                    String name = method.getName();
                    if(toReturn.compareTo(name) == 0)
                    {
                        counter++;
                        toReturn = (new StringBuilder()).append("preInit").append(counter).toString();
                        done = false;
                        break label0;
                    }
                } else
                {
                    throw new DecompilationException("SootClass returned a non SootMethod method");
                }
            }
        } while(true);
        Iterator it = G.v().SootMethodsAdded.iterator();
        String name;
        do
        {
            if(!it.hasNext())
                continue; /* Loop/switch isn't completed */
            SootMethod method = (SootMethod)it.next();
            name = method.getName();
        } while(toReturn.compareTo(name) != 0);
        counter++;
        toReturn = (new StringBuilder()).append("preInit").append(counter).toString();
        done = false;
        if(true) goto _L2; else goto _L1
_L1:
        return toReturn;
    }

    private void createDavaStoreStmts()
    {
        List davaHandlerStmts = new ArrayList();
        SootClass sootClass = new SootClass("DavaSuperHandler");
        Type localType = sootClass.getType();
        Local newLocal = new JimpleLocal("handler", localType);
        DVariableDeclarationStmt varStmt = null;
        varStmt = new DVariableDeclarationStmt(localType, newPreInitDavaBody);
        varStmt.addLocal(newLocal);
        AugmentedStmt as = new AugmentedStmt(varStmt);
        davaHandlerStmts.add(as);
        DNewInvokeExpr invokeExpr = new DNewInvokeExpr(RefType.v(sootClass), makeMethodRef("DavaSuperHandler", new ArrayList()), new ArrayList());
        GAssignStmt initialization = new GAssignStmt(newLocal, invokeExpr);
        davaHandlerStmts.add(new AugmentedStmt(initialization));
        Iterator typeIt = argsTwoTypes.iterator();
        Iterator valIt = argsTwoValues.iterator();
        ArrayList tempList = new ArrayList();
        tempList.add(RefType.v("java.lang.Object"));
        SootMethod method = Scene.v().makeSootMethod("store", tempList, VoidType.v());
        method.setDeclaringClass(sootClass);
        SootMethodRef getMethodRef = method.makeRef();
        AugmentedStmt toAdd;
        for(; typeIt.hasNext() && valIt.hasNext(); davaHandlerStmts.add(toAdd))
        {
            Type tempType = (Type)typeIt.next();
            Value tempVal = (Value)valIt.next();
            toAdd = createStmtAccordingToType(tempType, tempVal, newLocal, getMethodRef);
        }

        if(typeIt.hasNext() || valIt.hasNext())
            throw new DecompilationException("Error creating DavaHandler stmts");
        List uniqueLocals = addDefsToLiveVariables();
        AugmentedStmt toAdd;
        for(Iterator localIt = uniqueLocals.iterator(); localIt.hasNext(); davaHandlerStmts.add(toAdd))
        {
            Local local = (Local)localIt.next();
            toAdd = createStmtAccordingToType(local.getType(), local, newLocal, getMethodRef);
        }

        mustInitialize = uniqueLocals;
        GReturnStmt returnStmt = new GReturnStmt(newLocal);
        davaHandlerStmts.add(new AugmentedStmt(returnStmt));
        ASTStatementSequenceNode addedNode = new ASTStatementSequenceNode(davaHandlerStmts);
        List subBodies = newASTPreInitMethod.get_SubBodies();
        if(subBodies.size() != 1)
        {
            throw new CorruptASTException("ASTMethodNode does not have one subBody");
        } else
        {
            List body = (List)subBodies.get(0);
            body.add(addedNode);
            newASTPreInitMethod.replaceBody(body);
            return;
        }
    }

    public AugmentedStmt createStmtAccordingToType(Type tempType, Value tempVal, Local newLocal, SootMethodRef getMethodRef)
    {
        if(tempType instanceof RefType)
            return createAugmentedStmtToAdd(newLocal, getMethodRef, tempVal);
        if(tempType instanceof PrimType)
        {
            PrimType t = (PrimType)tempType;
            ArrayList argList = new ArrayList();
            argList.add(tempVal);
            if(t == BooleanType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(IntType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Boolean"), makeMethodRef("Boolean", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == ByteType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(ByteType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Byte"), makeMethodRef("Byte", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == CharType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(CharType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Character"), makeMethodRef("Character", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == DoubleType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(DoubleType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Double"), makeMethodRef("Double", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == FloatType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(FloatType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Float"), makeMethodRef("Float", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == IntType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(IntType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Integer"), makeMethodRef("Integer", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == LongType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(LongType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Long"), makeMethodRef("Long", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            }
            if(t == ShortType.v())
            {
                ArrayList typeList = new ArrayList();
                typeList.add(ShortType.v());
                DNewInvokeExpr argForStore = new DNewInvokeExpr(RefType.v("java.lang.Short"), makeMethodRef("Short", typeList), argList);
                return createAugmentedStmtToAdd(newLocal, getMethodRef, argForStore);
            } else
            {
                throw new DecompilationException((new StringBuilder()).append("UNHANDLED PRIMTYPE:").append(tempType).toString());
            }
        } else
        {
            throw new DecompilationException((new StringBuilder()).append("The type:").append(tempType).append(" is neither a reftype or a primtype").toString());
        }
    }

    private List addDefsToLiveVariables()
    {
        AllDefinitionsFinder finder = new AllDefinitionsFinder();
        newASTPreInitMethod.apply(finder);
        List allDefs = finder.getAllDefs();
        List uniqueLocals = new ArrayList();
        List uniqueLocalDefs = new ArrayList();
        Iterator it = allDefs.iterator();
        do
        {
            if(!it.hasNext())
                break;
            DefinitionStmt s = (DefinitionStmt)it.next();
            Value left = s.getLeftOp();
            if(left instanceof Local)
                if(uniqueLocals.contains(left))
                {
                    int index = uniqueLocals.indexOf(left);
                    uniqueLocals.remove(index);
                    uniqueLocalDefs.remove(index);
                } else
                {
                    uniqueLocals.add((Local)left);
                    uniqueLocalDefs.add(s);
                }
        } while(true);
        ASTParentNodeFinder parentFinder = new ASTParentNodeFinder();
        newASTPreInitMethod.apply(parentFinder);
        List toRemoveDefs = new ArrayList();
        it = uniqueLocalDefs.iterator();
        do
        {
            if(!it.hasNext())
                break;
            DefinitionStmt s = (DefinitionStmt)it.next();
            Object parent = parentFinder.getParentOf(s);
            if(parent == null || !(parent instanceof ASTStatementSequenceNode))
                toRemoveDefs.add(s);
            Object grandParent = parentFinder.getParentOf(parent);
            if(grandParent == null || !(grandParent instanceof ASTMethodNode))
                toRemoveDefs.add(s);
        } while(true);
        int index;
        for(it = toRemoveDefs.iterator(); it.hasNext(); uniqueLocalDefs.remove(index))
        {
            DefinitionStmt s = (DefinitionStmt)it.next();
            index = uniqueLocalDefs.indexOf(s);
            uniqueLocals.remove(index);
        }

        toRemoveDefs = new ArrayList();
        ASTUsesAndDefs uDdU = new ASTUsesAndDefs(originalASTMethod);
        originalASTMethod.apply(uDdU);
        it = uniqueLocalDefs.iterator();
        do
        {
            if(!it.hasNext())
                break;
            DefinitionStmt s = (DefinitionStmt)it.next();
            Object temp = uDdU.getDUChain(s);
            if(temp == null)
            {
                toRemoveDefs.add(s);
            } else
            {
                ArrayList uses = (ArrayList)temp;
                if(uses.size() == 0)
                    toRemoveDefs.add(s);
                Iterator useIt = uses.iterator();
                boolean onlyInConstructorUnit = true;
                do
                {
                    if(!useIt.hasNext())
                        break;
                    Object tempUse = useIt.next();
                    if(tempUse != originalConstructorUnit)
                        onlyInConstructorUnit = false;
                } while(true);
                if(onlyInConstructorUnit)
                    toRemoveDefs.add(s);
            }
        } while(true);
        int index;
        for(it = toRemoveDefs.iterator(); it.hasNext(); uniqueLocalDefs.remove(index))
        {
            DefinitionStmt s = (DefinitionStmt)it.next();
            index = uniqueLocalDefs.indexOf(s);
            uniqueLocals.remove(index);
        }

        return uniqueLocals;
    }

    private AugmentedStmt createAugmentedStmtToAdd(Local newLocal, SootMethodRef getMethodRef, Value tempVal)
    {
        ArrayList tempArgList = new ArrayList();
        tempArgList.add(tempVal);
        DVirtualInvokeExpr tempInvokeExpr = new DVirtualInvokeExpr(newLocal, getMethodRef, tempArgList, new HashSet());
        GInvokeStmt s = new GInvokeStmt(tempInvokeExpr);
        return new AugmentedStmt(s);
    }

    public void debug(String s, String s1)
    {
    }

    public final boolean DEBUG = false;
    ASTMethodNode originalASTMethod;
    DavaBody originalDavaBody;
    Unit originalConstructorUnit;
    InstanceInvokeExpr originalConstructorExpr;
    SootMethod originalSootMethod;
    SootClass originalSootClass;
    Map originalPMap;
    List argsOneTypes;
    List argsOneValues;
    List argsTwoValues;
    List argsTwoTypes;
    SootMethod newSootPreInitMethod;
    DavaBody newPreInitDavaBody;
    ASTMethodNode newASTPreInitMethod;
    SootMethod newConstructor;
    DavaBody newConstructorDavaBody;
    ASTMethodNode newASTConstructorMethod;
    List mustInitialize;
    int mustInitializeIndex;
}
