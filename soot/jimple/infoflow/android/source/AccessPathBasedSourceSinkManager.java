// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPathBasedSourceSinkManager.java

package soot.jimple.infoflow.android.source;

import java.util.*;
import soot.SootField;
import soot.Value;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.sourcesSinks.definitions.*;
import soot.jimple.infoflow.sourcesSinks.manager.SinkInfo;
import soot.jimple.infoflow.sourcesSinks.manager.SourceInfo;
import soot.jimple.infoflow.util.SystemClassHandler;

// Referenced classes of package soot.jimple.infoflow.android.source:
//            AndroidSourceSinkManager

public class AccessPathBasedSourceSinkManager extends AndroidSourceSinkManager
{

    public AccessPathBasedSourceSinkManager(Collection sources, Collection sinks, InfoflowAndroidConfiguration config)
    {
        super(sources, sinks, config);
    }

    public AccessPathBasedSourceSinkManager(Collection sources, Collection sinks, Set callbackMethods, InfoflowAndroidConfiguration config, Map layoutControls)
    {
        super(sources, sinks, callbackMethods, config, layoutControls);
    }

    protected SourceInfo createSourceInfo(Stmt sCallSite, InfoflowManager manager, ISourceSinkDefinition def)
    {
        if(null == def)
            return null;
        if(!(def instanceof IAccessPathBasedSourceSinkDefinition))
            return super.createSourceInfo(sCallSite, manager, def);
        IAccessPathBasedSourceSinkDefinition apDef = (IAccessPathBasedSourceSinkDefinition)def;
        if(apDef.isEmpty())
            return super.createSourceInfo(sCallSite, manager, def);
        Set aps = new HashSet();
        Set apTuples = new HashSet();
        if(def instanceof MethodSourceSinkDefinition)
        {
            MethodSourceSinkDefinition methodDef = (MethodSourceSinkDefinition)def;
            static class _cls1
            {

                static final int $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$MethodSourceSinkDefinition$CallType[];

                static 
                {
                    $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$MethodSourceSinkDefinition$CallType = new int[soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.values().length];
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$MethodSourceSinkDefinition$CallType[soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.Callback.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$sourcesSinks$definitions$MethodSourceSinkDefinition$CallType[soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                }
            }

            switch(_cls1..SwitchMap.soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType[methodDef.getCallType().ordinal()])
            {
            case 1: // '\001'
                if(sCallSite instanceof IdentityStmt)
                {
                    IdentityStmt is = (IdentityStmt)sCallSite;
                    if(is.getRightOp() instanceof ParameterRef)
                    {
                        ParameterRef paramRef = (ParameterRef)is.getRightOp();
                        if(methodDef.getParameters() != null && methodDef.getParameters().length > paramRef.getIndex())
                        {
                            AccessPathTuple apt;
                            for(Iterator iterator5 = methodDef.getParameters()[paramRef.getIndex()].iterator(); iterator5.hasNext(); apTuples.add(apt))
                            {
                                apt = (AccessPathTuple)iterator5.next();
                                aps.add(apt.toAccessPath(is.getLeftOp(), manager, false));
                            }

                        }
                    }
                }
                break;

            case 2: // '\002'
                if((sCallSite instanceof InvokeStmt) && (sCallSite.getInvokeExpr() instanceof InstanceInvokeExpr) && methodDef.getBaseObjects() != null)
                {
                    Value baseVal = ((InstanceInvokeExpr)sCallSite.getInvokeExpr()).getBase();
                    Iterator iterator1 = methodDef.getBaseObjects().iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        AccessPathTuple apt = (AccessPathTuple)iterator1.next();
                        if(apt.getSourceSinkType().isSource())
                        {
                            aps.add(apt.toAccessPath(baseVal, manager, true));
                            apTuples.add(apt);
                        }
                    } while(true);
                }
                if((sCallSite instanceof DefinitionStmt) && methodDef.getReturnValues() != null)
                {
                    Value returnVal = ((DefinitionStmt)sCallSite).getLeftOp();
                    Iterator iterator2 = methodDef.getReturnValues().iterator();
                    do
                    {
                        if(!iterator2.hasNext())
                            break;
                        AccessPathTuple apt = (AccessPathTuple)iterator2.next();
                        if(apt.getSourceSinkType().isSource())
                        {
                            aps.add(apt.toAccessPath(returnVal, manager, false));
                            apTuples.add(apt);
                        }
                    } while(true);
                }
                if(sCallSite.containsInvokeExpr() && methodDef.getParameters() != null && methodDef.getParameters().length > 0)
                {
                    for(int i = 0; i < sCallSite.getInvokeExpr().getArgCount(); i++)
                        if(methodDef.getParameters().length > i)
                        {
                            Iterator iterator3 = methodDef.getParameters()[i].iterator();
                            do
                            {
                                if(!iterator3.hasNext())
                                    break;
                                AccessPathTuple apt = (AccessPathTuple)iterator3.next();
                                if(apt.getSourceSinkType().isSource())
                                {
                                    aps.add(apt.toAccessPath(sCallSite.getInvokeExpr().getArg(i), manager, true));
                                    apTuples.add(apt);
                                }
                            } while(true);
                        }

                }
                break;

            default:
                return null;
            }
        } else
        if(def instanceof FieldSourceSinkDefinition)
        {
            FieldSourceSinkDefinition fieldDef = (FieldSourceSinkDefinition)def;
            if((sCallSite instanceof AssignStmt) && fieldDef.getAccessPaths() != null)
            {
                AssignStmt assignStmt = (AssignStmt)sCallSite;
                Iterator iterator4 = fieldDef.getAccessPaths().iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    AccessPathTuple apt = (AccessPathTuple)iterator4.next();
                    if(apt.getSourceSinkType().isSource())
                    {
                        aps.add(apt.toAccessPath(assignStmt.getLeftOp(), manager, false));
                        apTuples.add(apt);
                    }
                } while(true);
            }
        } else
        if(def instanceof StatementSourceSinkDefinition)
        {
            StatementSourceSinkDefinition ssdef = (StatementSourceSinkDefinition)def;
            Iterator iterator = ssdef.getAccessPaths().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                if(apt.getSourceSinkType().isSource())
                {
                    aps.add(apt.toAccessPath(ssdef.getLocal(), manager, true));
                    apTuples.add(apt);
                }
            } while(true);
        }
        if(aps.isEmpty())
            return null;
        else
            return new SourceInfo(apDef.filter(apTuples), aps);
    }

    public SinkInfo getSinkInfo(Stmt sCallSite, InfoflowManager manager, AccessPath sourceAccessPath)
    {
label0:
        {
            ISourceSinkDefinition def;
            IAccessPathBasedSourceSinkDefinition apDef;
label1:
            {
                MethodSourceSinkDefinition methodDef;
label2:
                {
                    def = getSinkDefinition(sCallSite, manager, sourceAccessPath);
                    if(def == null)
                        return null;
                    if(!(def instanceof IAccessPathBasedSourceSinkDefinition))
                        return super.getSinkInfo(sCallSite, manager, sourceAccessPath);
                    apDef = (IAccessPathBasedSourceSinkDefinition)def;
                    if(apDef.isEmpty() && sCallSite.containsInvokeExpr())
                        if(SystemClassHandler.v().isTaintVisible(sourceAccessPath, sCallSite.getInvokeExpr().getMethod()))
                            return new SinkInfo(def);
                        else
                            return null;
                    if(sourceAccessPath == null)
                        return new SinkInfo(def);
                    if(!(def instanceof MethodSourceSinkDefinition))
                        break label1;
                    methodDef = (MethodSourceSinkDefinition)def;
                    if(methodDef.getCallType() == soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.Return)
                        return new SinkInfo(def);
                    InvokeExpr iexpr = sCallSite.getInvokeExpr();
                    if(!(iexpr instanceof InstanceInvokeExpr) || methodDef.getBaseObjects() == null)
                        break label2;
                    InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)iexpr;
                    if(iiexpr.getBase() != sourceAccessPath.getPlainValue())
                        break label2;
                    Iterator iterator2 = methodDef.getBaseObjects().iterator();
                    AccessPathTuple apt;
                    do
                    {
                        if(!iterator2.hasNext())
                            break label2;
                        apt = (AccessPathTuple)iterator2.next();
                    } while(!apt.getSourceSinkType().isSink() || !accessPathMatches(sourceAccessPath, apt));
                    return new SinkInfo(apDef.filter(Collections.singleton(apt)));
                }
                if(methodDef.getParameters() != null && methodDef.getParameters().length > 0)
                {
                    int i = 0;
label3:
                    do
                    {
label4:
                        {
                            if(i >= sCallSite.getInvokeExpr().getArgCount())
                                break label3;
                            if(sCallSite.getInvokeExpr().getArg(i) != sourceAccessPath.getPlainValue() || methodDef.getParameters().length <= i)
                                break label4;
                            Iterator iterator3 = methodDef.getParameters()[i].iterator();
                            AccessPathTuple apt;
                            do
                            {
                                if(!iterator3.hasNext())
                                    break label4;
                                apt = (AccessPathTuple)iterator3.next();
                            } while(!apt.getSourceSinkType().isSink() || !accessPathMatches(sourceAccessPath, apt));
                            return new SinkInfo(apDef.filter(Collections.singleton(apt)));
                        }
                        i++;
                    } while(true);
                }
                break label0;
            }
            AccessPathTuple apt;
            if(def instanceof FieldSourceSinkDefinition)
            {
                FieldSourceSinkDefinition fieldDef = (FieldSourceSinkDefinition)def;
                if(!(sCallSite instanceof AssignStmt) || fieldDef.getAccessPaths() == null)
                    break label0;
                Iterator iterator = fieldDef.getAccessPaths().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    apt = (AccessPathTuple)iterator.next();
                } while(!apt.getSourceSinkType().isSink() || !accessPathMatches(sourceAccessPath, apt));
                return new SinkInfo(apDef.filter(Collections.singleton(apt)));
            }
            if(!(def instanceof StatementSourceSinkDefinition))
                break label0;
            StatementSourceSinkDefinition ssdef = (StatementSourceSinkDefinition)def;
            Iterator iterator1 = ssdef.getAccessPaths().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                apt = (AccessPathTuple)iterator1.next();
            } while(!apt.getSourceSinkType().isSink() || !accessPathMatches(sourceAccessPath, apt));
            return new SinkInfo(apDef.filter(Collections.singleton(apt)));
        }
        return null;
    }

    private boolean accessPathMatches(AccessPath sourceAccessPath, AccessPathTuple apt)
    {
        if(apt.getFields() == null || apt.getFields().length == 0 || sourceAccessPath == null)
            return true;
        for(int i = 0; i < apt.getFields().length; i++)
        {
            if(i >= sourceAccessPath.getFieldCount())
                return sourceAccessPath.getTaintSubFields();
            if(!sourceAccessPath.getFields()[i].getName().equals(apt.getFields()[i]))
                return false;
        }

        return true;
    }
}
