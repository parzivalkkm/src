// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodSourceSinkDefinition.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.*;
import soot.jimple.infoflow.data.SootMethodAndClass;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            AbstractSourceSinkDefinition, AccessPathTuple, IAccessPathBasedSourceSinkDefinition, ISourceSinkCategory, 
//            SourceSinkType, ISourceSinkDefinition

public class MethodSourceSinkDefinition extends AbstractSourceSinkDefinition
    implements IAccessPathBasedSourceSinkDefinition
{
    public static final class CallType extends Enum
    {

        public static CallType[] values()
        {
            return (CallType[])$VALUES.clone();
        }

        public static CallType valueOf(String name)
        {
            return (CallType)Enum.valueOf(soot/jimple/infoflow/sourcesSinks/definitions/MethodSourceSinkDefinition$CallType, name);
        }

        public static final CallType MethodCall;
        public static final CallType Callback;
        public static final CallType Return;
        private static final CallType $VALUES[];

        static 
        {
            MethodCall = new CallType("MethodCall", 0);
            Callback = new CallType("Callback", 1);
            Return = new CallType("Return", 2);
            $VALUES = (new CallType[] {
                MethodCall, Callback, Return
            });
        }

        private CallType(String s, int i)
        {
            super(s, i);
        }
    }


    public MethodSourceSinkDefinition(Set baseObjects, Set parameters[], Set returnValues, CallType callType)
    {
        this(null, baseObjects, parameters, returnValues, callType);
    }

    public MethodSourceSinkDefinition(SootMethodAndClass am)
    {
        this(am, null, null, null, CallType.MethodCall);
    }

    public MethodSourceSinkDefinition(SootMethodAndClass am, CallType callType)
    {
        this(am, null, null, null, callType);
    }

    public MethodSourceSinkDefinition(SootMethodAndClass am, Set baseObjects, Set parameters[], Set returnValues, CallType callType)
    {
        this(am, baseObjects, parameters, returnValues, callType, null);
    }

    public MethodSourceSinkDefinition(SootMethodAndClass am, Set baseObjects, Set parameters[], Set returnValues, CallType callType, ISourceSinkCategory category)
    {
        super(category);
        method = am;
        this.baseObjects = baseObjects != null && !baseObjects.isEmpty() ? baseObjects : null;
        this.parameters = parameters;
        this.returnValues = returnValues != null && !returnValues.isEmpty() ? returnValues : null;
        this.callType = callType;
    }

    public SootMethodAndClass getMethod()
    {
        return method;
    }

    public CallType getCallType()
    {
        return callType;
    }

    public Set getBaseObjects()
    {
        return baseObjects;
    }

    public int getBaseObjectCount()
    {
        return baseObjects != null ? baseObjects.size() : 0;
    }

    public Set[] getParameters()
    {
        return parameters;
    }

    public int getParameterCount()
    {
        if(parameters == null || parameters.length == 0)
            return 0;
        int cnt = 0;
        Set aset[] = parameters;
        int i = aset.length;
        for(int j = 0; j < i; j++)
        {
            Set apt = aset[j];
            cnt += apt.size();
        }

        return cnt;
    }

    public Set getReturnValues()
    {
        return returnValues;
    }

    public int getReturnValueCount()
    {
        return returnValues != null ? returnValues.size() : 0;
    }

    public boolean isEmpty()
    {
        boolean parametersEmpty = true;
        if(parameters != null)
        {
            Set aset[] = parameters;
            int i = aset.length;
            int j = 0;
            do
            {
                if(j >= i)
                    break;
                Set paramSet = aset[j];
                if(paramSet != null && !paramSet.isEmpty())
                {
                    parametersEmpty = false;
                    break;
                }
                j++;
            } while(true);
        }
        return (baseObjects == null || baseObjects.isEmpty()) && parametersEmpty && (returnValues == null || returnValues.isEmpty());
    }

    public String toString()
    {
        return method != null ? method.getSignature() : "<no method>";
    }

    public MethodSourceSinkDefinition getSourceOnlyDefinition()
    {
        Set baseSources = null;
        if(baseObjects != null)
        {
            baseSources = new HashSet(baseObjects.size());
            Iterator iterator = baseObjects.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                if(apt.getSourceSinkType().isSource())
                    baseSources.add(apt);
            } while(true);
        }
        Set paramSources[] = null;
        if(parameters != null && parameters.length > 0)
        {
            paramSources = new Set[parameters.length];
label0:
            for(int i = 0; i < parameters.length; i++)
            {
                Set aptSet = parameters[i];
                if(aptSet == null)
                    continue;
                Set thisParam = new HashSet(aptSet.size());
                paramSources[i] = thisParam;
                Iterator iterator2 = aptSet.iterator();
                do
                {
                    AccessPathTuple apt;
                    do
                    {
                        if(!iterator2.hasNext())
                            continue label0;
                        apt = (AccessPathTuple)iterator2.next();
                    } while(!apt.getSourceSinkType().isSource());
                    thisParam.add(apt);
                } while(true);
            }

        }
        Set returnSources = null;
        if(returnValues != null)
        {
            returnSources = new HashSet(returnValues.size());
            Iterator iterator1 = returnValues.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator1.next();
                if(apt.getSourceSinkType().isSource())
                    returnSources.add(apt);
            } while(true);
        }
        MethodSourceSinkDefinition mssd = buildNewDefinition(baseSources, paramSources, returnSources);
        return mssd;
    }

    public MethodSourceSinkDefinition getSinkOnlyDefinition()
    {
        Set baseSinks = null;
        if(baseObjects != null)
        {
            baseSinks = new HashSet(baseObjects.size());
            Iterator iterator = baseObjects.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator.next();
                if(apt.getSourceSinkType().isSink())
                    baseSinks.add(apt);
            } while(true);
        }
        Set paramSinks[] = null;
        if(parameters != null)
        {
            paramSinks = new Set[parameters.length];
label0:
            for(int i = 0; i < parameters.length; i++)
            {
                Set aptSet = parameters[i];
                if(aptSet == null)
                    continue;
                Set thisParam = new HashSet(aptSet.size());
                paramSinks[i] = thisParam;
                Iterator iterator2 = aptSet.iterator();
                do
                {
                    AccessPathTuple apt;
                    do
                    {
                        if(!iterator2.hasNext())
                            continue label0;
                        apt = (AccessPathTuple)iterator2.next();
                    } while(!apt.getSourceSinkType().isSink());
                    thisParam.add(apt);
                } while(true);
            }

        }
        Set returnSinks = null;
        if(returnValues != null)
        {
            returnSinks = new HashSet(returnValues.size());
            Iterator iterator1 = returnValues.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                AccessPathTuple apt = (AccessPathTuple)iterator1.next();
                if(apt.getSourceSinkType().isSink())
                    returnSinks.add(apt);
            } while(true);
        }
        MethodSourceSinkDefinition mssd = buildNewDefinition(baseSinks, paramSinks, returnSinks);
        return mssd;
    }

    protected MethodSourceSinkDefinition buildNewDefinition(Set baseAPTs, Set paramAPTs[], Set returnAPTs)
    {
        MethodSourceSinkDefinition def = buildNewDefinition(method, baseAPTs, paramAPTs, returnAPTs, callType);
        def.category = category;
        return def;
    }

    protected MethodSourceSinkDefinition buildNewDefinition(SootMethodAndClass methodAndclass, Set filteredBaseObjects, Set filteredParameters[], Set filteredReturnValues, CallType callType)
    {
        return new MethodSourceSinkDefinition(methodAndclass, filteredBaseObjects, filteredParameters, filteredReturnValues, callType);
    }

    public void merge(ISourceSinkDefinition other)
    {
        if(other instanceof MethodSourceSinkDefinition)
        {
            MethodSourceSinkDefinition otherMethod = (MethodSourceSinkDefinition)other;
            if(otherMethod.baseObjects != null && !otherMethod.baseObjects.isEmpty())
            {
                if(baseObjects == null)
                    baseObjects = new HashSet();
                AccessPathTuple apt;
                for(Iterator iterator = otherMethod.baseObjects.iterator(); iterator.hasNext(); baseObjects.add(apt))
                    apt = (AccessPathTuple)iterator.next();

            }
            if(otherMethod.parameters != null && otherMethod.parameters.length > 0)
            {
                if(parameters == null)
                    parameters = new Set[method.getParameters().size()];
                for(int i = 0; i < otherMethod.parameters.length; i++)
                    addParameterDefinition(i, otherMethod.parameters[i]);

            }
            if(otherMethod.returnValues != null && !otherMethod.returnValues.isEmpty())
            {
                if(returnValues == null)
                    returnValues = new HashSet();
                AccessPathTuple apt;
                for(Iterator iterator1 = otherMethod.returnValues.iterator(); iterator1.hasNext(); returnValues.add(apt))
                    apt = (AccessPathTuple)iterator1.next();

            }
        }
    }

    public void addParameterDefinition(int paramIdx, Set paramDefs)
    {
        if(paramDefs != null && !paramDefs.isEmpty())
        {
            Set oldSet[] = parameters;
            if(oldSet.length <= paramIdx)
            {
                Set newSet[] = (Set[])new Set[paramIdx + 1];
                System.arraycopy(oldSet, 0, newSet, 0, paramIdx);
                parameters = newSet;
            }
            Set aps = parameters[paramIdx];
            if(aps == null)
            {
                aps = new HashSet(paramDefs.size());
                parameters[paramIdx] = aps;
            }
            aps.addAll(paramDefs);
        }
    }

    public MethodSourceSinkDefinition getBaseObjectSource()
    {
        if(BASE_OBJ_SOURCE == null)
            BASE_OBJ_SOURCE = new MethodSourceSinkDefinition(Collections.singleton(AccessPathTuple.getBlankSourceTuple()), null, null, CallType.MethodCall);
        return BASE_OBJ_SOURCE;
    }

    public MethodSourceSinkDefinition getBaseObjectSink()
    {
        if(BASE_OBJ_SINK == null)
            BASE_OBJ_SINK = new MethodSourceSinkDefinition(Collections.singleton(AccessPathTuple.getBlankSinkTuple()), null, null, CallType.MethodCall);
        return BASE_OBJ_SINK;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (baseObjects != null ? baseObjects.hashCode() : 0);
        result = 31 * result + (callType != null ? callType.hashCode() : 0);
        result = 31 * result + (method != null ? method.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(parameters);
        result = 31 * result + (returnValues != null ? returnValues.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        MethodSourceSinkDefinition other = (MethodSourceSinkDefinition)obj;
        if(baseObjects == null)
        {
            if(other.baseObjects != null)
                return false;
        } else
        if(!baseObjects.equals(other.baseObjects))
            return false;
        if(callType != other.callType)
            return false;
        if(method == null)
        {
            if(other.method != null)
                return false;
        } else
        if(!method.equals(other.method))
            return false;
        if(!Arrays.equals(parameters, other.parameters))
            return false;
        if(returnValues == null)
        {
            if(other.returnValues != null)
                return false;
        } else
        if(!returnValues.equals(other.returnValues))
            return false;
        return true;
    }

    public static MethodSourceSinkDefinition createParameterSource(int index, CallType callType)
    {
        if(index < 5 && callType == CallType.MethodCall)
        {
            MethodSourceSinkDefinition def = PARAM_OBJ_SOURCE[index];
            if(def == null)
            {
                Set params[] = (Set[])new Set[index + 1];
                params[index] = Collections.singleton(AccessPathTuple.getBlankSourceTuple());
                def = new MethodSourceSinkDefinition(null, params, null, callType);
                PARAM_OBJ_SOURCE[index] = def;
            }
            return def;
        } else
        {
            return new MethodSourceSinkDefinition(null, (Set[])(new Set[] {
                Collections.singleton(AccessPathTuple.getBlankSourceTuple())
            }), null, callType);
        }
    }

    public static MethodSourceSinkDefinition createReturnSource(CallType callType)
    {
        return new MethodSourceSinkDefinition(null, null, Collections.singleton(AccessPathTuple.getBlankSourceTuple()), callType);
    }

    public MethodSourceSinkDefinition simplify()
    {
        MethodSourceSinkDefinition baseObjSource = getBaseObjectSource();
        MethodSourceSinkDefinition baseObjSink = getBaseObjectSink();
        if(equals(baseObjSource))
            return baseObjSource;
        if(equals(baseObjSink))
            return baseObjSink;
        for(int i = 0; i < PARAM_OBJ_SOURCE.length; i++)
        {
            MethodSourceSinkDefinition def = createParameterSource(i, getCallType());
            if(equals(def))
                return def;
        }

        return this;
    }

    public Set getAllAccessPaths()
    {
        Set aps = new HashSet();
        if(baseObjects != null && !baseObjects.isEmpty())
            aps.addAll(baseObjects);
        if(returnValues != null && !returnValues.isEmpty())
            aps.addAll(returnValues);
        if(parameters != null && parameters.length > 0)
        {
            Set aset[] = parameters;
            int i = aset.length;
            for(int j = 0; j < i; j++)
            {
                Set paramAPs = aset[j];
                if(paramAPs != null && !paramAPs.isEmpty())
                    aps.addAll(paramAPs);
            }

        }
        return aps;
    }

    public MethodSourceSinkDefinition filter(Collection accessPaths)
    {
        Set filteredBaseObjects = null;
        if(baseObjects != null && !baseObjects.isEmpty())
        {
            filteredBaseObjects = new HashSet(baseObjects.size());
            Iterator iterator = baseObjects.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AccessPathTuple ap = (AccessPathTuple)iterator.next();
                if(accessPaths.contains(ap))
                    filteredBaseObjects.add(ap);
            } while(true);
        }
        Set filteredReturnValues = null;
        if(returnValues != null && !returnValues.isEmpty())
        {
            filteredReturnValues = new HashSet(returnValues.size());
            Iterator iterator1 = returnValues.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                AccessPathTuple ap = (AccessPathTuple)iterator1.next();
                if(accessPaths.contains(ap))
                    filteredReturnValues.add(ap);
            } while(true);
        }
        Set filteredParameters[] = null;
        if(parameters != null && parameters.length > 0)
        {
            filteredParameters = new Set[parameters.length];
label0:
            for(int i = 0; i < parameters.length; i++)
            {
                if(parameters[i] == null || parameters[i].isEmpty())
                    continue;
                filteredParameters[i] = new HashSet();
                Iterator iterator2 = parameters[i].iterator();
                do
                {
                    AccessPathTuple ap;
                    do
                    {
                        if(!iterator2.hasNext())
                            continue label0;
                        ap = (AccessPathTuple)iterator2.next();
                    } while(!accessPaths.contains(ap));
                    filteredParameters[i].add(ap);
                } while(true);
            }

        }
        MethodSourceSinkDefinition def = buildNewDefinition(method, filteredBaseObjects, filteredParameters, filteredReturnValues, callType);
        def.setCategory(category);
        return def;
    }

    public volatile ISourceSinkDefinition getSinkOnlyDefinition()
    {
        return getSinkOnlyDefinition();
    }

    public volatile ISourceSinkDefinition getSourceOnlyDefinition()
    {
        return getSourceOnlyDefinition();
    }

    public volatile IAccessPathBasedSourceSinkDefinition getSinkOnlyDefinition()
    {
        return getSinkOnlyDefinition();
    }

    public volatile IAccessPathBasedSourceSinkDefinition getSourceOnlyDefinition()
    {
        return getSourceOnlyDefinition();
    }

    public volatile IAccessPathBasedSourceSinkDefinition filter(Collection collection)
    {
        return filter(collection);
    }

    private static MethodSourceSinkDefinition BASE_OBJ_SOURCE;
    private static MethodSourceSinkDefinition BASE_OBJ_SINK;
    private static MethodSourceSinkDefinition PARAM_OBJ_SOURCE[] = new MethodSourceSinkDefinition[5];
    protected final SootMethodAndClass method;
    protected final CallType callType;
    protected Set baseObjects;
    protected Set parameters[];
    protected Set returnValues;

}
