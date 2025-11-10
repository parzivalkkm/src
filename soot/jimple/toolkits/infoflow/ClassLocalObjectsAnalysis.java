// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLocalObjectsAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.*;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.Pair;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            CallLocalityContext, SmartMethodLocalObjectsAnalysis, InfoFlowAnalysis, SmartMethodInfoFlowAnalysis, 
//            ClassInfoFlowAnalysis, UseFinder, LocalObjectsAnalysis

public class ClassLocalObjectsAnalysis
{

    public ClassLocalObjectsAnalysis(LocalObjectsAnalysis loa, InfoFlowAnalysis dfa, UseFinder uf, SootClass sootClass)
    {
        this(loa, dfa, null, uf, sootClass, null);
    }

    public ClassLocalObjectsAnalysis(LocalObjectsAnalysis loa, InfoFlowAnalysis dfa, InfoFlowAnalysis primitiveDfa, UseFinder uf, SootClass sootClass, List entryMethods)
    {
        printdfgs = dfa.printDebug();
        this.loa = loa;
        this.dfa = dfa;
        this.primitiveDfa = primitiveDfa;
        this.uf = uf;
        this.sootClass = sootClass;
        methodToMethodLocalObjectsAnalysis = new HashMap();
        methodToContext = null;
        allMethods = null;
        externalMethods = null;
        internalMethods = null;
        this.entryMethods = entryMethods;
        allFields = null;
        externalFields = null;
        internalFields = null;
        localFields = null;
        sharedFields = null;
        localInnerFields = null;
        sharedInnerFields = null;
        logger.debug((new StringBuilder()).append("[local-objects] Analyzing local objects for ").append(sootClass).toString());
        logger.debug((new StringBuilder()).append("[local-objects]   preparing class             ").append(new Date()).toString());
        prepare();
        logger.debug((new StringBuilder()).append("[local-objects]   analyzing class             ").append(new Date()).toString());
        doAnalysis();
        logger.debug((new StringBuilder()).append("[local-objects]   propagating over call graph ").append(new Date()).toString());
        propagate();
        logger.debug((new StringBuilder()).append("[local-objects]   finished at                 ").append(new Date()).toString());
        logger.debug((new StringBuilder()).append("[local-objects]   (#analyzed/#encountered): ").append(SmartMethodInfoFlowAnalysis.counter).append("/").append(ClassInfoFlowAnalysis.methodCount).toString());
    }

    private void prepare()
    {
        allMethods = getAllReachableMethods(sootClass);
        externalMethods = uf.getExtMethods(sootClass);
        SootClass superclass = sootClass;
        if(superclass.hasSuperclass())
            superclass = superclass.getSuperclass();
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
            if(superclass.isApplicationClass())
                externalMethods.addAll(uf.getExtMethods(superclass));

        internalMethods = new ArrayList();
        Iterator iterator = allMethods.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod method = (SootMethod)iterator.next();
            if(!externalMethods.contains(method))
                internalMethods.add(method);
        } while(true);
        allFields = getAllFields(sootClass);
        externalFields = uf.getExtFields(sootClass);
        superclass = sootClass;
        if(superclass.hasSuperclass())
            superclass = superclass.getSuperclass();
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
            if(superclass.isApplicationClass())
                externalFields.addAll(uf.getExtFields(superclass));

        internalFields = new ArrayList();
        iterator = allFields.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootField field = (SootField)iterator.next();
            if(!externalFields.contains(field))
                internalFields.add(field);
        } while(true);
    }

    public static List getAllReachableMethods(SootClass sc)
    {
        ReachableMethods rm = Scene.v().getReachableMethods();
        List allMethods = new ArrayList();
        Iterator methodsIt = sc.methodIterator();
        do
        {
            if(!methodsIt.hasNext())
                break;
            SootMethod method = (SootMethod)methodsIt.next();
            if(rm.contains(method))
                allMethods.add(method);
        } while(true);
        SootClass superclass = sc;
        if(superclass.hasSuperclass())
            superclass = superclass.getSuperclass();
label0:
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
        {
            Iterator scMethodsIt = superclass.methodIterator();
            do
            {
                if(!scMethodsIt.hasNext())
                    continue label0;
                SootMethod scMethod = (SootMethod)scMethodsIt.next();
                if(rm.contains(scMethod))
                    allMethods.add(scMethod);
            } while(true);
        }

        return allMethods;
    }

    public static List getAllFields(SootClass sc)
    {
        List allFields = new ArrayList();
        SootField field;
        for(Iterator iterator = sc.getFields().iterator(); iterator.hasNext(); allFields.add(field))
            field = (SootField)iterator.next();

        SootClass superclass = sc;
        if(superclass.hasSuperclass())
            superclass = superclass.getSuperclass();
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
        {
            SootField scField;
            for(Iterator iterator1 = superclass.getFields().iterator(); iterator1.hasNext(); allFields.add(scField))
                scField = (SootField)iterator1.next();

        }

        return allFields;
    }

    private void doAnalysis()
    {
        localFields = new ArrayList();
        sharedFields = new ArrayList();
        for(Iterator fieldsIt = allFields.iterator(); fieldsIt.hasNext();)
        {
            SootField field = (SootField)fieldsIt.next();
            if(fieldIsInitiallyLocal(field))
                localFields.add(field);
            else
                sharedFields.add(field);
        }

        localInnerFields = new ArrayList();
        sharedInnerFields = new ArrayList();
        for(Iterator methodsIt = allMethods.iterator(); methodsIt.hasNext();)
        {
            SootMethod method = (SootMethod)methodsIt.next();
            MutableDirectedGraph dataFlowSummary;
            if(primitiveDfa != null)
            {
                dataFlowSummary = primitiveDfa.getMethodInfoFlowSummary(method);
                if(printdfgs && method.getDeclaringClass().isApplicationClass())
                {
                    logger.debug("Attempting to print graphs (will succeed only if ./dfg/ is a valid path)");
                    soot.toolkits.graph.DirectedGraph primitiveGraph = primitiveDfa.getMethodInfoFlowAnalysis(method).getMethodAbbreviatedInfoFlowGraph();
                    InfoFlowAnalysis.printGraphToDotFile((new StringBuilder()).append("dfg/").append(method.getDeclaringClass().getShortName()).append("_").append(method.getName()).append("_primitive").toString(), primitiveGraph, (new StringBuilder()).append(method.getName()).append("_primitive").toString(), false);
                    soot.toolkits.graph.DirectedGraph nonPrimitiveGraph = dfa.getMethodInfoFlowAnalysis(method).getMethodAbbreviatedInfoFlowGraph();
                    InfoFlowAnalysis.printGraphToDotFile((new StringBuilder()).append("dfg/").append(method.getDeclaringClass().getShortName()).append("_").append(method.getName()).toString(), nonPrimitiveGraph, method.getName(), false);
                }
            } else
            {
                dataFlowSummary = dfa.getMethodInfoFlowSummary(method);
                if(printdfgs && method.getDeclaringClass().isApplicationClass())
                {
                    logger.debug("Attempting to print graph (will succeed only if ./dfg/ is a valid path)");
                    soot.toolkits.graph.DirectedGraph nonPrimitiveGraph = dfa.getMethodInfoFlowAnalysis(method).getMethodAbbreviatedInfoFlowGraph();
                    InfoFlowAnalysis.printGraphToDotFile((new StringBuilder()).append("dfg/").append(method.getDeclaringClass().getShortName()).append("_").append(method.getName()).toString(), nonPrimitiveGraph, method.getName(), false);
                }
            }
            Iterator nodesIt = dataFlowSummary.getNodes().iterator();
            while(nodesIt.hasNext()) 
            {
                EquivalentValue node = (EquivalentValue)nodesIt.next();
                if(node.getValue() instanceof InstanceFieldRef)
                {
                    InstanceFieldRef ifr = (InstanceFieldRef)node.getValue();
                    if(!localFields.contains(ifr.getField()) && !sharedFields.contains(ifr.getField()) && !localInnerFields.contains(ifr.getField()))
                        localInnerFields.add(ifr.getField());
                }
            }
        }

        boolean changed = true;
label0:
        do
        {
label1:
            {
                if(!changed)
                    break label1;
                changed = false;
                Iterator methodsIt = allMethods.iterator();
                do
                {
                    if(!methodsIt.hasNext())
                        continue label0;
                    SootMethod method = (SootMethod)methodsIt.next();
                    if(!method.isStatic() && method.isConcrete())
                    {
                        ListIterator localFieldsIt = localFields.listIterator();
label2:
                        do
                        {
                            if(!localFieldsIt.hasNext())
                                break;
                            SootField localField = (SootField)localFieldsIt.next();
                            List sourcesAndSinks = new ArrayList();
                            MutableDirectedGraph dataFlowSummary;
                            if(primitiveDfa != null)
                                dataFlowSummary = primitiveDfa.getMethodInfoFlowSummary(method);
                            else
                                dataFlowSummary = dfa.getMethodInfoFlowSummary(method);
                            EquivalentValue node = InfoFlowAnalysis.getNodeForFieldRef(method, localField);
                            if(dataFlowSummary.containsNode(node))
                            {
                                sourcesAndSinks.addAll(dataFlowSummary.getSuccsOf(node));
                                sourcesAndSinks.addAll(dataFlowSummary.getPredsOf(node));
                            }
                            Iterator sourcesAndSinksIt = sourcesAndSinks.iterator();
                            if(localField.getDeclaringClass().isApplicationClass())
                                if(!sourcesAndSinksIt.hasNext());
                            boolean fieldBecomesShared;
                            do
                            {
                                if(!sourcesAndSinksIt.hasNext())
                                    continue label2;
                                EquivalentValue sourceOrSink = (EquivalentValue)sourcesAndSinksIt.next();
                                Ref sourceOrSinkRef = (Ref)sourceOrSink.getValue();
                                fieldBecomesShared = false;
                                if(sourceOrSinkRef instanceof ParameterRef)
                                    fieldBecomesShared = !parameterIsLocal(method, sourceOrSink, true);
                                else
                                if(sourceOrSinkRef instanceof ThisRef)
                                    fieldBecomesShared = !thisIsLocal(method, sourceOrSink);
                                else
                                if(sourceOrSinkRef instanceof InstanceFieldRef)
                                    fieldBecomesShared = sharedFields.contains(((FieldRef)sourceOrSinkRef).getField()) || sharedInnerFields.contains(((FieldRef)sourceOrSinkRef).getField());
                                else
                                if(sourceOrSinkRef instanceof StaticFieldRef)
                                    fieldBecomesShared = true;
                                else
                                    throw new RuntimeException("Unknown type of Ref in Data Flow Graph:");
                            } while(!fieldBecomesShared);
                            localFieldsIt.remove();
                            sharedFields.add(localField);
                            changed = true;
                        } while(true);
                        ListIterator localInnerFieldsIt = localInnerFields.listIterator();
label3:
                        do
                        {
                            if(changed || !localInnerFieldsIt.hasNext())
                                break;
                            SootField localInnerField = (SootField)localInnerFieldsIt.next();
                            List sourcesAndSinks = new ArrayList();
                            MutableDirectedGraph dataFlowSummary;
                            if(primitiveDfa != null)
                                dataFlowSummary = primitiveDfa.getMethodInfoFlowSummary(method);
                            else
                                dataFlowSummary = dfa.getMethodInfoFlowSummary(method);
                            EquivalentValue node = InfoFlowAnalysis.getNodeForFieldRef(method, localInnerField);
                            if(dataFlowSummary.containsNode(node))
                            {
                                sourcesAndSinks.addAll(dataFlowSummary.getSuccsOf(node));
                                sourcesAndSinks.addAll(dataFlowSummary.getPredsOf(node));
                            }
                            Iterator sourcesAndSinksIt = sourcesAndSinks.iterator();
                            if(localInnerField.getDeclaringClass().isApplicationClass())
                                if(!sourcesAndSinksIt.hasNext());
                            boolean fieldBecomesShared;
                            do
                            {
                                if(!sourcesAndSinksIt.hasNext())
                                    continue label3;
                                EquivalentValue sourceOrSink = (EquivalentValue)sourcesAndSinksIt.next();
                                Ref sourceOrSinkRef = (Ref)sourceOrSink.getValue();
                                fieldBecomesShared = false;
                                if(sourceOrSinkRef instanceof ParameterRef)
                                    fieldBecomesShared = !parameterIsLocal(method, sourceOrSink, true);
                                else
                                if(sourceOrSinkRef instanceof ThisRef)
                                    fieldBecomesShared = !thisIsLocal(method, sourceOrSink);
                                else
                                if(sourceOrSinkRef instanceof InstanceFieldRef)
                                    fieldBecomesShared = sharedFields.contains(((FieldRef)sourceOrSinkRef).getField()) || sharedInnerFields.contains(((FieldRef)sourceOrSinkRef).getField());
                                else
                                if(sourceOrSinkRef instanceof StaticFieldRef)
                                    fieldBecomesShared = true;
                                else
                                    throw new RuntimeException("Unknown type of Ref in Data Flow Graph:");
                            } while(!fieldBecomesShared);
                            localInnerFieldsIt.remove();
                            sharedInnerFields.add(localInnerField);
                            changed = true;
                        } while(true);
                    }
                } while(true);
            }
        } while(true);
        if(dfa.printDebug())
        {
            logger.debug((new StringBuilder()).append("        Found local/shared fields for ").append(sootClass.toString()).toString());
            logger.debug("          Local fields: ");
            Iterator localsToPrintIt = localFields.iterator();
            do
            {
                if(!localsToPrintIt.hasNext())
                    break;
                SootField localToPrint = (SootField)localsToPrintIt.next();
                if(localToPrint.getDeclaringClass().isApplicationClass())
                    logger.debug((new StringBuilder()).append("                  ").append(localToPrint).toString());
            } while(true);
            logger.debug("          Shared fields: ");
            Iterator sharedsToPrintIt = sharedFields.iterator();
            do
            {
                if(!sharedsToPrintIt.hasNext())
                    break;
                SootField sharedToPrint = (SootField)sharedsToPrintIt.next();
                if(sharedToPrint.getDeclaringClass().isApplicationClass())
                    logger.debug((new StringBuilder()).append("                  ").append(sharedToPrint).toString());
            } while(true);
            logger.debug("          Local inner fields: ");
            localsToPrintIt = localInnerFields.iterator();
            do
            {
                if(!localsToPrintIt.hasNext())
                    break;
                SootField localToPrint = (SootField)localsToPrintIt.next();
                if(localToPrint.getDeclaringClass().isApplicationClass())
                    logger.debug((new StringBuilder()).append("                  ").append(localToPrint).toString());
            } while(true);
            logger.debug("          Shared inner fields: ");
            sharedsToPrintIt = sharedInnerFields.iterator();
            do
            {
                if(!sharedsToPrintIt.hasNext())
                    break;
                SootField sharedToPrint = (SootField)sharedsToPrintIt.next();
                if(sharedToPrint.getDeclaringClass().isApplicationClass())
                    logger.debug((new StringBuilder()).append("                  ").append(sharedToPrint).toString());
            } while(true);
        }
        return;
    }

    private void propagate()
    {
        ArrayList worklist = new ArrayList();
        worklist.addAll(entryMethods);
        methodToContext = new HashMap();
        SootMethod method;
        for(Iterator iterator = worklist.iterator(); iterator.hasNext(); methodToContext.put(method, getContextFor(method)))
            method = (SootMethod)iterator.next();

        Date start = new Date();
        if(dfa.printDebug())
            logger.debug((new StringBuilder()).append("CLOA: Starting Propagation at ").append(start).toString());
        do
        {
            if(worklist.size() <= 0)
                break;
            ArrayList newWorklist = new ArrayList();
            for(Iterator iterator1 = worklist.iterator(); iterator1.hasNext();)
            {
                SootMethod containingMethod = (SootMethod)iterator1.next();
                CallLocalityContext containingContext = (CallLocalityContext)methodToContext.get(containingMethod);
                if(dfa.printDebug())
                    logger.debug((new StringBuilder()).append("      ").append(containingMethod.getName()).append(" ").append(containingContext.toShortString()).toString());
                Map invokeToContext = new HashMap();
                Iterator edgesIt = Scene.v().getCallGraph().edgesOutOf(containingMethod);
                while(edgesIt.hasNext()) 
                {
                    Edge e = (Edge)edgesIt.next();
                    if(e.src().getDeclaringClass().isApplicationClass() && e.srcStmt() != null)
                    {
                        CallLocalityContext invokeContext;
                        if(!invokeToContext.containsKey(e.srcStmt()))
                        {
                            invokeContext = getContextFor(e, containingMethod, containingContext);
                            invokeToContext.put(e.srcStmt(), invokeContext);
                        } else
                        {
                            invokeContext = (CallLocalityContext)invokeToContext.get(e.srcStmt());
                        }
                        if(!methodToContext.containsKey(e.tgt()))
                        {
                            methodToContext.put(e.tgt(), invokeContext);
                            newWorklist.add(e.tgt());
                        } else
                        {
                            boolean causedChange = ((CallLocalityContext)methodToContext.get(e.tgt())).merge(invokeContext);
                            if(causedChange)
                                newWorklist.add(e.tgt());
                        }
                    }
                }
            }

            worklist = newWorklist;
        } while(true);
        long longTime = ((new Date()).getTime() - start.getTime()) / 100L;
        float time = (float)longTime / 10F;
        if(dfa.printDebug())
            logger.debug((new StringBuilder()).append("CLOA: Ending Propagation after ").append(time).append("s").toString());
    }

    public CallLocalityContext getMergedContext(SootMethod method)
    {
        if(methodToContext.containsKey(method))
            return (CallLocalityContext)methodToContext.get(method);
        else
            return null;
    }

    private CallLocalityContext getContextFor(Edge e, SootMethod containingMethod, CallLocalityContext containingContext)
    {
        InvokeExpr ie;
        if(e.srcStmt().containsInvokeExpr())
            ie = e.srcStmt().getInvokeExpr();
        else
            ie = null;
        SootMethod callingMethod = e.tgt();
        CallLocalityContext callingContext = new CallLocalityContext(dfa.getMethodInfoFlowSummary(callingMethod).getNodes());
        if(callingMethod.isConcrete())
        {
            Body b = containingMethod.retrieveActiveBody();
            if(ie != null && (ie instanceof InstanceInvokeExpr))
            {
                InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                if(!containingMethod.isStatic() && iie.getBase().equivTo(b.getThisLocal()))
                {
                    Iterator localRefsIt = containingContext.getLocalRefs().iterator();
                    do
                    {
                        if(!localRefsIt.hasNext())
                            break;
                        EquivalentValue rEqVal = (EquivalentValue)localRefsIt.next();
                        Ref r = (Ref)rEqVal.getValue();
                        if(r instanceof InstanceFieldRef)
                        {
                            EquivalentValue newRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(callingMethod, ((FieldRef)r).getFieldRef().resolve());
                            if(callingContext.containsField(newRefEqVal))
                                callingContext.setFieldLocal(newRefEqVal);
                        } else
                        if(r instanceof ThisRef)
                            callingContext.setThisLocal();
                    } while(true);
                } else
                if(SmartMethodLocalObjectsAnalysis.isObjectLocal(dfa, containingMethod, containingContext, iie.getBase()))
                {
                    callingContext.setAllFieldsLocal();
                    callingContext.setThisLocal();
                } else
                {
                    callingContext.setAllFieldsShared();
                    callingContext.setThisShared();
                }
            } else
            {
                callingContext.setAllFieldsShared();
                callingContext.setThisShared();
            }
            if(ie == null)
            {
                callingContext.setAllParamsShared();
            } else
            {
                for(int param = 0; param < ie.getArgCount(); param++)
                    if(SmartMethodLocalObjectsAnalysis.isObjectLocal(dfa, containingMethod, containingContext, ie.getArg(param)))
                        callingContext.setParamLocal(param);
                    else
                        callingContext.setParamShared(param);

            }
        } else
        {
            callingContext.setAllFieldsShared();
            callingContext.setThisShared();
            callingContext.setAllParamsShared();
        }
        return callingContext;
    }

    public CallLocalityContext getContextFor(SootMethod sm)
    {
        return getContextFor(sm, false);
    }

    private CallLocalityContext getContextFor(SootMethod sm, boolean includePrimitiveDataFlowIfAvailable)
    {
        CallLocalityContext context;
        if(includePrimitiveDataFlowIfAvailable)
            context = new CallLocalityContext(primitiveDfa.getMethodInfoFlowSummary(sm).getNodes());
        else
            context = new CallLocalityContext(dfa.getMethodInfoFlowSummary(sm).getNodes());
        for(int i = 0; i < sm.getParameterCount(); i++)
        {
            EquivalentValue paramEqVal = InfoFlowAnalysis.getNodeForParameterRef(sm, i);
            if(parameterIsLocal(sm, paramEqVal, includePrimitiveDataFlowIfAvailable))
                context.setParamLocal(i);
            else
                context.setParamShared(i);
        }

        EquivalentValue fieldRefEqVal;
        for(Iterator iterator = getLocalFields().iterator(); iterator.hasNext(); context.setFieldLocal(fieldRefEqVal))
        {
            SootField sf = (SootField)iterator.next();
            fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf);
        }

        EquivalentValue fieldRefEqVal;
        for(Iterator iterator1 = getSharedFields().iterator(); iterator1.hasNext(); context.setFieldShared(fieldRefEqVal))
        {
            SootField sf = (SootField)iterator1.next();
            fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf);
        }

        return context;
    }

    public boolean isObjectLocal(Value localOrRef, SootMethod sm)
    {
        return isObjectLocal(localOrRef, sm, false);
    }

    private boolean isObjectLocal(Value localOrRef, SootMethod sm, boolean includePrimitiveDataFlowIfAvailable)
    {
        if(localOrRef instanceof StaticFieldRef)
            return false;
        if(dfa.printDebug())
            logger.debug((new StringBuilder()).append("      CLOA testing if ").append(localOrRef).append(" is local in ").append(sm).toString());
        SmartMethodLocalObjectsAnalysis smloa = getMethodLocalObjectsAnalysis(sm, includePrimitiveDataFlowIfAvailable);
        boolean retval;
        if(localOrRef instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)localOrRef;
            if(ifr.getBase().equivTo(smloa.getThisLocal()))
                return isFieldLocal(ifr.getFieldRef().resolve());
            if(isObjectLocal(ifr.getBase(), sm, includePrimitiveDataFlowIfAvailable))
            {
                retval = loa.isFieldLocalToParent(ifr.getFieldRef().resolve());
                if(dfa.printDebug())
                    logger.debug((new StringBuilder()).append("      ").append(retval ? "local" : "shared").toString());
                return retval;
            }
            if(dfa.printDebug())
                logger.debug("      shared");
            return false;
        }
        CallLocalityContext context = getContextFor(sm);
        retval = smloa.isObjectLocal(localOrRef, context);
        if(dfa.printDebug())
            logger.debug((new StringBuilder()).append("      ").append(retval ? "local" : "shared").toString());
        return retval;
    }

    public SmartMethodLocalObjectsAnalysis getMethodLocalObjectsAnalysis(SootMethod sm)
    {
        return getMethodLocalObjectsAnalysis(sm, false);
    }

    private SmartMethodLocalObjectsAnalysis getMethodLocalObjectsAnalysis(SootMethod sm, boolean includePrimitiveDataFlowIfAvailable)
    {
        if(includePrimitiveDataFlowIfAvailable && primitiveDfa != null)
        {
            Body b = sm.retrieveActiveBody();
            soot.toolkits.graph.UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
            return new SmartMethodLocalObjectsAnalysis(g, primitiveDfa);
        }
        if(!methodToMethodLocalObjectsAnalysis.containsKey(sm))
        {
            Body b = sm.retrieveActiveBody();
            soot.toolkits.graph.UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
            SmartMethodLocalObjectsAnalysis smloa = new SmartMethodLocalObjectsAnalysis(g, dfa);
            methodToMethodLocalObjectsAnalysis.put(sm, smloa);
        }
        return (SmartMethodLocalObjectsAnalysis)methodToMethodLocalObjectsAnalysis.get(sm);
    }

    private boolean fieldIsInitiallyLocal(SootField field)
    {
        if(field.isStatic())
            return false;
        if(field.isPrivate())
            return true;
        else
            return !externalFields.contains(field);
    }

    protected List getSharedFields()
    {
        return (List)sharedFields.clone();
    }

    protected List getLocalFields()
    {
        return (List)localFields.clone();
    }

    public List getInnerSharedFields()
    {
        return sharedInnerFields;
    }

    protected boolean isFieldLocal(SootField field)
    {
        return localFields.contains(field);
    }

    protected boolean isFieldLocal(EquivalentValue fieldRef)
    {
        return localFields.contains(((SootFieldRef)fieldRef.getValue()).resolve());
    }

    public boolean parameterIsLocal(SootMethod method, EquivalentValue parameterRef)
    {
        return parameterIsLocal(method, parameterRef, false);
    }

    protected boolean parameterIsLocal(SootMethod method, EquivalentValue parameterRef, boolean includePrimitiveDataFlowIfAvailable)
    {
        if(dfa.printDebug() && method.getDeclaringClass().isApplicationClass())
            logger.debug((new StringBuilder()).append("        Checking PARAM ").append(parameterRef).append(" for ").append(method).toString());
        ParameterRef param = (ParameterRef)parameterRef.getValue();
        if(!(param.getType() instanceof RefLikeType) && (!dfa.includesPrimitiveInfoFlow() || method.getName().equals("<init>")))
        {
            if(dfa.printDebug() && method.getDeclaringClass().isApplicationClass())
                logger.debug("          PARAM is local (primitive)");
            return true;
        }
        List extClassCalls = uf.getExtCalls(sootClass);
        for(Iterator extClassCallsIt = extClassCalls.iterator(); extClassCallsIt.hasNext();)
        {
            Pair extCall = (Pair)extClassCallsIt.next();
            Stmt s = (Stmt)extCall.getO2();
            if(s.getInvokeExpr().getMethodRef().resolve() == method)
            {
                if(dfa.printDebug() && method.getDeclaringClass().isApplicationClass())
                    logger.debug("          PARAM is shared (external access)");
                return false;
            }
        }

        List intClassCalls = uf.getIntCalls(sootClass);
        Iterator intClassCallsIt = intClassCalls.iterator();
label0:
        do
        {
            SootMethod containingMethod;
            Stmt s;
            do
            {
                if(!intClassCallsIt.hasNext())
                    break label0;
                Pair intCall = (Pair)intClassCallsIt.next();
                containingMethod = (SootMethod)intCall.getO1();
                s = (Stmt)intCall.getO2();
                InvokeExpr ie = s.getInvokeExpr();
                if(ie.getMethodRef().resolve() == method)
                {
                    if(((ParameterRef)parameterRef.getValue()).getIndex() < 0)
                        continue;
                    if(!isObjectLocal(ie.getArg(((ParameterRef)parameterRef.getValue()).getIndex()), containingMethod, includePrimitiveDataFlowIfAvailable))
                    {
                        if(dfa.printDebug() && method.getDeclaringClass().isApplicationClass())
                            logger.debug("          PARAM is shared (internal propagation)");
                        return false;
                    }
                }
                continue label0;
            } while(!(s instanceof DefinitionStmt));
            Value obj = ((DefinitionStmt)s).getLeftOp();
            if(!isObjectLocal(obj, containingMethod, includePrimitiveDataFlowIfAvailable))
            {
                if(dfa.printDebug() && method.getDeclaringClass().isApplicationClass())
                    logger.debug("          PARAM is shared (internal propagation)");
                return false;
            }
        } while(true);
        if(dfa.printDebug() && method.getDeclaringClass().isApplicationClass())
            logger.debug("          PARAM is local SO FAR (internal propagation)");
        return true;
    }

    protected boolean thisIsLocal(SootMethod method, EquivalentValue thisRef)
    {
        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/ClassLocalObjectsAnalysis);
    boolean printdfgs;
    LocalObjectsAnalysis loa;
    InfoFlowAnalysis dfa;
    InfoFlowAnalysis primitiveDfa;
    UseFinder uf;
    SootClass sootClass;
    Map methodToMethodLocalObjectsAnalysis;
    Map methodToContext;
    List allMethods;
    List externalMethods;
    List internalMethods;
    List entryMethods;
    List allFields;
    List externalFields;
    List internalFields;
    ArrayList localFields;
    ArrayList sharedFields;
    ArrayList localInnerFields;
    ArrayList sharedInnerFields;

}
