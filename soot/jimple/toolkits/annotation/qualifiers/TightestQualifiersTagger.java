// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TightestQualifiersTagger.java

package soot.jimple.toolkits.annotation.qualifiers;

import java.util.*;
import soot.*;
import soot.jimple.FieldRef;
import soot.jimple.toolkits.callgraph.*;
import soot.tagkit.ColorTag;
import soot.tagkit.StringTag;
import soot.util.Chain;

public class TightestQualifiersTagger extends SceneTransformer
{

    public TightestQualifiersTagger(soot.Singletons.Global g)
    {
    }

    public static TightestQualifiersTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_qualifiers_TightestQualifiersTagger();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        handleMethods();
        handleFields();
    }

    private void handleMethods()
    {
        for(Iterator classesIt = Scene.v().getApplicationClasses().iterator(); classesIt.hasNext();)
        {
            SootClass appClass = (SootClass)classesIt.next();
            Iterator methsIt = appClass.getMethods().iterator();
            while(methsIt.hasNext()) 
            {
                SootMethod sm = (SootMethod)methsIt.next();
                if(Scene.v().getReachableMethods().contains(sm))
                    analyzeMethod(sm);
            }
        }

        Iterator methStatIt = methodResultsMap.keySet().iterator();
        do
        {
            if(!methStatIt.hasNext())
                break;
            SootMethod meth = (SootMethod)methStatIt.next();
            int result = ((Integer)methodResultsMap.get(meth)).intValue();
            String sRes = "Public";
            if(result == 0)
                sRes = "Public";
            else
            if(result == 2)
                sRes = "Protected";
            else
            if(result == 1)
                sRes = "Package";
            else
            if(result == 3)
                sRes = "Private";
            String actual = null;
            if(Modifier.isPublic(meth.getModifiers()))
                actual = "Public";
            else
            if(Modifier.isProtected(meth.getModifiers()))
                actual = "Protected";
            else
            if(Modifier.isPrivate(meth.getModifiers()))
                actual = "Private";
            else
                actual = "Package";
            if(!sRes.equals(actual))
            {
                if(meth.getName().equals("<init>"))
                    meth.addTag(new StringTag((new StringBuilder()).append("Constructor: ").append(meth.getDeclaringClass().getName()).append(" has ").append(actual).append(" level access, can have: ").append(sRes).append(" level access.").toString(), "Tightest Qualifiers"));
                else
                    meth.addTag(new StringTag((new StringBuilder()).append("Method: ").append(meth.getName()).append(" has ").append(actual).append(" level access, can have: ").append(sRes).append(" level access.").toString(), "Tightest Qualifiers"));
                meth.addTag(new ColorTag(255, 10, 0, true, "Tightest Qualifiers"));
            }
        } while(true);
    }

    private void analyzeMethod(SootMethod sm)
    {
        CallGraph cg = Scene.v().getCallGraph();
        if(methodToContexts == null)
            methodToContexts = new MethodToContexts(Scene.v().getReachableMethods().listener());
        for(Iterator momcIt = methodToContexts.get(sm).iterator(); momcIt.hasNext();)
        {
            MethodOrMethodContext momc = (MethodOrMethodContext)momcIt.next();
            Iterator callerEdges = cg.edgesInto(momc);
            while(callerEdges.hasNext()) 
            {
                Edge callEdge = (Edge)callerEdges.next();
                if(callEdge.isExplicit())
                {
                    SootMethod methodCaller = callEdge.src();
                    SootClass callingClass = methodCaller.getDeclaringClass();
                    if(Modifier.isPublic(sm.getModifiers()))
                        analyzePublicMethod(sm, callingClass);
                    else
                    if(Modifier.isProtected(sm.getModifiers()))
                        analyzeProtectedMethod(sm, callingClass);
                    else
                    if(!Modifier.isPrivate(sm.getModifiers()))
                        analyzePackageMethod(sm, callingClass);
                }
            }
        }

    }

    private boolean analyzeProtectedMethod(SootMethod sm, SootClass callingClass)
    {
        SootClass methodClass = sm.getDeclaringClass();
        boolean insidePackageAccess = isCallSamePackage(callingClass, methodClass);
        boolean subClassAccess = isCallClassSubClass(callingClass, methodClass);
        boolean sameClassAccess = isCallClassMethodClass(callingClass, methodClass);
        if(!insidePackageAccess && subClassAccess)
        {
            methodResultsMap.put(sm, new Integer(2));
            return true;
        }
        if(insidePackageAccess && !sameClassAccess)
        {
            updateToPackage(sm);
            return false;
        } else
        {
            updateToPrivate(sm);
            return false;
        }
    }

    private boolean analyzePackageMethod(SootMethod sm, SootClass callingClass)
    {
        SootClass methodClass = sm.getDeclaringClass();
        boolean insidePackageAccess = isCallSamePackage(callingClass, methodClass);
        boolean subClassAccess = isCallClassSubClass(callingClass, methodClass);
        boolean sameClassAccess = isCallClassMethodClass(callingClass, methodClass);
        if(insidePackageAccess && !sameClassAccess)
        {
            updateToPackage(sm);
            return true;
        } else
        {
            updateToPrivate(sm);
            return false;
        }
    }

    private boolean analyzePublicMethod(SootMethod sm, SootClass callingClass)
    {
        SootClass methodClass = sm.getDeclaringClass();
        boolean insidePackageAccess = isCallSamePackage(callingClass, methodClass);
        boolean subClassAccess = isCallClassSubClass(callingClass, methodClass);
        boolean sameClassAccess = isCallClassMethodClass(callingClass, methodClass);
        if(!insidePackageAccess && !subClassAccess)
        {
            methodResultsMap.put(sm, new Integer(0));
            return true;
        }
        if(!insidePackageAccess && subClassAccess)
        {
            updateToProtected(sm);
            return false;
        }
        if(insidePackageAccess && !sameClassAccess)
        {
            updateToPackage(sm);
            return false;
        } else
        {
            updateToPrivate(sm);
            return false;
        }
    }

    private void updateToProtected(SootMethod sm)
    {
        if(!methodResultsMap.containsKey(sm))
            methodResultsMap.put(sm, new Integer(2));
        else
        if(((Integer)methodResultsMap.get(sm)).intValue() != 0)
            methodResultsMap.put(sm, new Integer(2));
    }

    private void updateToPackage(SootMethod sm)
    {
        if(!methodResultsMap.containsKey(sm))
            methodResultsMap.put(sm, new Integer(1));
        else
        if(((Integer)methodResultsMap.get(sm)).intValue() == 3)
            methodResultsMap.put(sm, new Integer(1));
    }

    private void updateToPrivate(SootMethod sm)
    {
        if(!methodResultsMap.containsKey(sm))
            methodResultsMap.put(sm, new Integer(3));
    }

    private boolean isCallClassMethodClass(SootClass call, SootClass check)
    {
        return call.equals(check);
    }

    private boolean isCallClassSubClass(SootClass call, SootClass check)
    {
        if(!call.hasSuperclass())
            return false;
        return call.getSuperclass().equals(check);
    }

    private boolean isCallSamePackage(SootClass call, SootClass check)
    {
        return call.getPackageName().equals(check.getPackageName());
    }

    private void handleFields()
    {
        for(Iterator classesIt = Scene.v().getApplicationClasses().iterator(); classesIt.hasNext();)
        {
            SootClass appClass = (SootClass)classesIt.next();
            Iterator fieldsIt = appClass.getFields().iterator();
            while(fieldsIt.hasNext()) 
            {
                SootField sf = (SootField)fieldsIt.next();
                analyzeField(sf);
            }
        }

        Iterator fieldStatIt = fieldResultsMap.keySet().iterator();
        do
        {
            if(!fieldStatIt.hasNext())
                break;
            SootField f = (SootField)fieldStatIt.next();
            int result = ((Integer)fieldResultsMap.get(f)).intValue();
            String sRes = "Public";
            if(result == 0)
                sRes = "Public";
            else
            if(result == 2)
                sRes = "Protected";
            else
            if(result == 1)
                sRes = "Package";
            else
            if(result == 3)
                sRes = "Private";
            String actual = null;
            if(Modifier.isPublic(f.getModifiers()))
                actual = "Public";
            else
            if(Modifier.isProtected(f.getModifiers()))
                actual = "Protected";
            else
            if(Modifier.isPrivate(f.getModifiers()))
                actual = "Private";
            else
                actual = "Package";
            if(!sRes.equals(actual))
            {
                f.addTag(new StringTag((new StringBuilder()).append("Field: ").append(f.getName()).append(" has ").append(actual).append(" level access, can have: ").append(sRes).append(" level access.").toString(), "Tightest Qualifiers"));
                f.addTag(new ColorTag(255, 10, 0, true, "Tightest Qualifiers"));
            }
        } while(true);
    }

    private void analyzeField(SootField sf)
    {
        for(Iterator classesIt = Scene.v().getApplicationClasses().iterator(); classesIt.hasNext();)
        {
            SootClass appClass = (SootClass)classesIt.next();
            Iterator mIt = appClass.getMethods().iterator();
            while(mIt.hasNext()) 
            {
                SootMethod sm = (SootMethod)mIt.next();
                if(sm.hasActiveBody() && Scene.v().getReachableMethods().contains(sm))
                {
                    Body b = sm.getActiveBody();
                    Iterator usesIt = b.getUseBoxes().iterator();
                    while(usesIt.hasNext()) 
                    {
                        ValueBox vBox = (ValueBox)usesIt.next();
                        Value v = vBox.getValue();
                        if(v instanceof FieldRef)
                        {
                            FieldRef fieldRef = (FieldRef)v;
                            SootField f = fieldRef.getField();
                            if(f.equals(sf))
                                if(Modifier.isPublic(sf.getModifiers()))
                                {
                                    if(analyzePublicField(sf, appClass))
                                        return;
                                } else
                                if(Modifier.isProtected(sf.getModifiers()))
                                    analyzeProtectedField(sf, appClass);
                                else
                                if(!Modifier.isPrivate(sf.getModifiers()))
                                    analyzePackageField(sf, appClass);
                        }
                    }
                }
            }
        }

    }

    private boolean analyzePublicField(SootField sf, SootClass callingClass)
    {
        SootClass fieldClass = sf.getDeclaringClass();
        boolean insidePackageAccess = isCallSamePackage(callingClass, fieldClass);
        boolean subClassAccess = isCallClassSubClass(callingClass, fieldClass);
        boolean sameClassAccess = isCallClassMethodClass(callingClass, fieldClass);
        if(!insidePackageAccess && !subClassAccess)
        {
            fieldResultsMap.put(sf, new Integer(0));
            return true;
        }
        if(!insidePackageAccess && subClassAccess)
        {
            updateToProtected(sf);
            return false;
        }
        if(insidePackageAccess && !sameClassAccess)
        {
            updateToPackage(sf);
            return false;
        } else
        {
            updateToPrivate(sf);
            return false;
        }
    }

    private boolean analyzeProtectedField(SootField sf, SootClass callingClass)
    {
        SootClass fieldClass = sf.getDeclaringClass();
        boolean insidePackageAccess = isCallSamePackage(callingClass, fieldClass);
        boolean subClassAccess = isCallClassSubClass(callingClass, fieldClass);
        boolean sameClassAccess = isCallClassMethodClass(callingClass, fieldClass);
        if(!insidePackageAccess && subClassAccess)
        {
            fieldResultsMap.put(sf, new Integer(2));
            return true;
        }
        if(insidePackageAccess && !sameClassAccess)
        {
            updateToPackage(sf);
            return false;
        } else
        {
            updateToPrivate(sf);
            return false;
        }
    }

    private boolean analyzePackageField(SootField sf, SootClass callingClass)
    {
        SootClass fieldClass = sf.getDeclaringClass();
        boolean insidePackageAccess = isCallSamePackage(callingClass, fieldClass);
        boolean subClassAccess = isCallClassSubClass(callingClass, fieldClass);
        boolean sameClassAccess = isCallClassMethodClass(callingClass, fieldClass);
        if(insidePackageAccess && !sameClassAccess)
        {
            updateToPackage(sf);
            return true;
        } else
        {
            updateToPrivate(sf);
            return false;
        }
    }

    private void updateToProtected(SootField sf)
    {
        if(!fieldResultsMap.containsKey(sf))
            fieldResultsMap.put(sf, new Integer(2));
        else
        if(((Integer)fieldResultsMap.get(sf)).intValue() != 0)
            fieldResultsMap.put(sf, new Integer(2));
    }

    private void updateToPackage(SootField sf)
    {
        if(!fieldResultsMap.containsKey(sf))
            fieldResultsMap.put(sf, new Integer(1));
        else
        if(((Integer)fieldResultsMap.get(sf)).intValue() == 3)
            fieldResultsMap.put(sf, new Integer(1));
    }

    private void updateToPrivate(SootField sf)
    {
        if(!fieldResultsMap.containsKey(sf))
            fieldResultsMap.put(sf, new Integer(3));
    }

    public static final int RESULT_PUBLIC = 0;
    public static final int RESULT_PACKAGE = 1;
    public static final int RESULT_PROTECTED = 2;
    public static final int RESULT_PRIVATE = 3;
    private final HashMap methodResultsMap = new HashMap();
    private final HashMap fieldResultsMap = new HashMap();
    private MethodToContexts methodToContexts;
}
