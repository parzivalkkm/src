// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GLBTypeFactory.java

package soot.JastAddJ;

import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            TypeDecl, InterfaceDecl, TypeVariable, LUBType, 
//            GLBType, ClassDecl, ParInterfaceDecl, Access, 
//            Constraints

public class GLBTypeFactory
{

    public GLBTypeFactory()
    {
    }

    public static TypeDecl glb(ArrayList typeList)
    {
        TypeDecl retType = ((TypeDecl)typeList.get(0)).unknownType();
        TypeDecl cls = mostSpecificSuperClass(typeList);
        if(cls != null)
        {
            ArrayList intersectInterfaceList = new ArrayList();
            ArrayList allInterfaceList = new ArrayList();
            TypeDecl typeDecl;
            for(Iterator itera = typeList.iterator(); itera.hasNext(); addInterfaces(intersectInterfaceList, allInterfaceList, typeDecl))
                typeDecl = (TypeDecl)itera.next();

            greatestLowerBounds(intersectInterfaceList);
            if(checkInterfaceCompatibility(allInterfaceList) && checkClassInterfaceCompatibility(cls, intersectInterfaceList))
            {
                greatestLowerBounds(typeList);
                if(typeList.size() == 1)
                    retType = (TypeDecl)typeList.iterator().next();
                else
                    retType = retType.lookupGLBType(typeList);
            }
        }
        return retType;
    }

    private static void addInterfaces(ArrayList intersectInterfaceList, ArrayList allInterfaceList, TypeDecl typeDecl)
    {
        if(typeDecl.isInterfaceDecl())
        {
            intersectInterfaceList.add((InterfaceDecl)typeDecl);
            allInterfaceList.add((InterfaceDecl)typeDecl);
        } else
        if(typeDecl instanceof TypeVariable)
        {
            TypeVariable varTD = (TypeVariable)typeDecl;
            intersectInterfaceList.add(varTD.toInterface());
            allInterfaceList.addAll(varTD.implementedInterfaces());
        } else
        if(typeDecl instanceof LUBType)
            allInterfaceList.addAll(typeDecl.implementedInterfaces());
        else
        if(typeDecl instanceof GLBType)
            allInterfaceList.addAll(typeDecl.implementedInterfaces());
    }

    public static final TypeDecl mostSpecificSuperClass(ArrayList types)
    {
        ArrayList csList = new ArrayList();
        for(Iterator iter = types.iterator(); iter.hasNext(); csList.add(mostSpecificSuperClass((TypeDecl)iter.next())));
        greatestLowerBounds(csList);
        if(csList.size() == 1)
            return (TypeDecl)csList.get(0);
        else
            return null;
    }

    private static final TypeDecl mostSpecificSuperClass(TypeDecl t)
    {
        HashSet superTypes = new HashSet();
        addSuperClasses(t, superTypes);
        if(superTypes.isEmpty())
            return t.typeObject();
        ArrayList result = new ArrayList(superTypes.size());
        result.addAll(superTypes);
        greatestLowerBounds(result);
        if(result.size() == 1)
            return (TypeDecl)result.get(0);
        else
            return t.typeObject();
    }

    private static final void addSuperClasses(TypeDecl t, HashSet result)
    {
        if(t == null)
            return;
        if(t.isClassDecl() && !result.contains(t))
            result.add((ClassDecl)t);
        else
        if(t.isTypeVariable())
        {
            TypeVariable var = (TypeVariable)t;
            for(int i = 0; i < var.getNumTypeBound(); i++)
                addSuperClasses(var.getTypeBound(i).type(), result);

        } else
        if((t instanceof LUBType) || (t instanceof GLBType))
            result.add(t);
        else
        if(t.isInterfaceDecl())
            result.add((ClassDecl)t.typeObject());
    }

    private static boolean checkInterfaceCompatibility(ArrayList ifaceList)
    {
        int i = 0;
        do
        {
            if(i >= ifaceList.size())
                break;
            HashSet superISet_i = Constraints.parameterizedSupertypes((TypeDecl)ifaceList.get(i));
            for(Iterator iter1 = superISet_i.iterator(); iter1.hasNext();)
            {
                InterfaceDecl superIface_i = (InterfaceDecl)iter1.next();
                if(superIface_i instanceof ParInterfaceDecl)
                {
                    ParInterfaceDecl pi = (ParInterfaceDecl)superIface_i;
                    int j = i + 1;
                    while(j < ifaceList.size()) 
                    {
                        HashSet superISet_j = Constraints.parameterizedSupertypes((TypeDecl)ifaceList.get(j));
                        for(Iterator iter2 = superISet_j.iterator(); iter2.hasNext();)
                        {
                            InterfaceDecl superIface_j = (InterfaceDecl)iter2.next();
                            if(superIface_j instanceof ParInterfaceDecl)
                            {
                                ParInterfaceDecl pj = (ParInterfaceDecl)superIface_j;
                                if(pi != pj && pi.genericDecl() == pj.genericDecl() && !pi.sameArgument(pj))
                                    return false;
                            }
                        }

                        j++;
                    }
                }
            }

            i++;
        } while(true);
        return true;
    }

    private static boolean checkClassInterfaceCompatibility(TypeDecl cls, ArrayList ifaceList)
    {
        Iterator iter1;
        HashSet implementedInterfaces = cls.implementedInterfaces();
        iter1 = implementedInterfaces.iterator();
_L2:
        ParInterfaceDecl impParIface;
        Iterator iter2;
        InterfaceDecl impInterface;
        do
        {
            if(!iter1.hasNext())
                break MISSING_BLOCK_LABEL_126;
            impInterface = (InterfaceDecl)iter1.next();
        } while(!(impInterface instanceof ParInterfaceDecl));
        impParIface = (ParInterfaceDecl)impInterface;
        iter2 = ifaceList.iterator();
_L4:
        if(!iter2.hasNext()) goto _L2; else goto _L1
_L1:
        InterfaceDecl iface = (InterfaceDecl)iter2.next();
        if(!(iface instanceof ParInterfaceDecl)) goto _L4; else goto _L3
_L3:
        ParInterfaceDecl parIface = (ParInterfaceDecl)iface;
        if(parIface == impParIface || parIface.genericDecl() != impParIface.genericDecl() || parIface.sameArgument(impParIface)) goto _L4; else goto _L5
_L5:
        return false;
        return true;
    }

    public static final void greatestLowerBounds(ArrayList types)
    {
        for(int i = 0; i < types.size(); i++)
        {
            TypeDecl U = (TypeDecl)types.get(i);
            for(int j = i + 1; j < types.size(); j++)
            {
                TypeDecl V = (TypeDecl)types.get(j);
                if(U == null || V == null)
                    continue;
                if(U.instanceOf(V))
                {
                    types.set(j, null);
                    continue;
                }
                if(V.instanceOf(U))
                    types.set(i, null);
            }

        }

        removeNullValues(types);
    }

    public static final void removeNullValues(ArrayList types)
    {
        ArrayList filter = new ArrayList(1);
        filter.add(null);
        types.removeAll(filter);
    }
}
