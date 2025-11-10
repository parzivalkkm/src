// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constraints.java

package soot.JastAddJ;

import java.io.PrintStream;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            TypeVariable, TypeDecl, ClassDecl, InterfaceDecl, 
//            ArrayDecl, ParTypeDecl, WildcardExtendsType, WildcardSuperType, 
//            GenericTypeDecl, Access, GLBTypeFactory, LUBType

public class Constraints
{
    static class ConstraintSet
    {

        public Collection supertypeConstraints;
        public Collection subtypeConstraints;
        public Collection equaltypeConstraints;
        public TypeDecl typeArgument;

        ConstraintSet()
        {
            supertypeConstraints = new HashSet(4);
            subtypeConstraints = new HashSet(4);
            equaltypeConstraints = new HashSet(4);
        }
    }


    public Constraints()
    {
        rawAccess = false;
        typeVariables = new ArrayList(4);
        constraintsMap = new HashMap();
    }

    public void addTypeVariable(TypeVariable T)
    {
        if(!typeVariables.contains(T))
        {
            typeVariables.add(T);
            constraintsMap.put(T, new ConstraintSet());
        }
    }

    public boolean unresolvedTypeArguments()
    {
        for(Iterator iter = typeVariables.iterator(); iter.hasNext();)
        {
            TypeVariable T = (TypeVariable)iter.next();
            ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
            if(set.typeArgument == null)
                return true;
        }

        return false;
    }

    public void printConstraints()
    {
        System.err.println("Current constraints:");
        for(Iterator iter = typeVariables.iterator(); iter.hasNext();)
        {
            TypeVariable T = (TypeVariable)iter.next();
            ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
            Iterator i2;
            TypeDecl U;
            for(i2 = set.supertypeConstraints.iterator(); i2.hasNext(); System.err.println((new StringBuilder()).append("  ").append(T.fullName()).append(" :> ").append(U.fullName()).toString()))
                U = (TypeDecl)i2.next();

            TypeDecl U;
            for(i2 = set.subtypeConstraints.iterator(); i2.hasNext(); System.err.println((new StringBuilder()).append("  ").append(T.fullName()).append(" <: ").append(U.fullName()).toString()))
                U = (TypeDecl)i2.next();

            i2 = set.equaltypeConstraints.iterator();
            while(i2.hasNext()) 
            {
                TypeDecl U = (TypeDecl)i2.next();
                System.err.println((new StringBuilder()).append("  ").append(T.fullName()).append(" = ").append(U.fullName()).toString());
            }
        }

    }

    public void resolveBounds()
    {
        Iterator iter = typeVariables.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeVariable T = (TypeVariable)iter.next();
            ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
            if(set.typeArgument == null)
                set.typeArgument = T.getTypeBound(0).type();
        } while(true);
    }

    public void resolveEqualityConstraints()
    {
        Iterator iter = typeVariables.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeVariable T = (TypeVariable)iter.next();
            ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
            boolean done = false;
            Iterator i2 = set.equaltypeConstraints.iterator();
            do
            {
                if(done || !i2.hasNext())
                    break;
                TypeDecl U = (TypeDecl)i2.next();
                if(!typeVariables.contains(U))
                {
                    replaceEqualityConstraints(T, U);
                    set.equaltypeConstraints.clear();
                    set.equaltypeConstraints.add(U);
                    set.typeArgument = U;
                    done = true;
                } else
                if(T != U)
                {
                    replaceAllConstraints(T, U);
                    done = true;
                }
            } while(true);
            if(set.typeArgument == null && set.equaltypeConstraints.size() == 1 && set.equaltypeConstraints.contains(T))
                set.typeArgument = T;
        } while(true);
    }

    public void replaceEqualityConstraints(TypeDecl before, TypeDecl after)
    {
        ConstraintSet set;
        for(Iterator iter = typeVariables.iterator(); iter.hasNext(); replaceConstraints(set.equaltypeConstraints, before, after))
        {
            TypeVariable T = (TypeVariable)iter.next();
            set = (ConstraintSet)constraintsMap.get(T);
        }

    }

    public void replaceAllConstraints(TypeDecl before, TypeDecl after)
    {
        ConstraintSet set;
        for(Iterator iter = typeVariables.iterator(); iter.hasNext(); replaceConstraints(set.equaltypeConstraints, before, after))
        {
            TypeVariable T = (TypeVariable)iter.next();
            set = (ConstraintSet)constraintsMap.get(T);
            replaceConstraints(set.supertypeConstraints, before, after);
            replaceConstraints(set.subtypeConstraints, before, after);
        }

    }

    private void replaceConstraints(Collection constraints, TypeDecl before, TypeDecl after)
    {
        Collection newConstraints = new ArrayList();
        Iterator i2 = constraints.iterator();
        do
        {
            if(!i2.hasNext())
                break;
            TypeDecl U = (TypeDecl)i2.next();
            if(U == before)
            {
                i2.remove();
                newConstraints.add(after);
            }
        } while(true);
        constraints.addAll(newConstraints);
    }

    public void resolveSubtypeConstraints()
    {
        Iterator iter = typeVariables.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeVariable T = (TypeVariable)iter.next();
            ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
            if((!set.subtypeConstraints.isEmpty() || T.getNumTypeBound() > 0) && set.typeArgument == null)
            {
                ArrayList bounds = new ArrayList();
                for(Iterator i2 = set.subtypeConstraints.iterator(); i2.hasNext(); bounds.add(i2.next()));
                for(int i = 0; i < T.getNumTypeBound(); i++)
                    bounds.add(T.getTypeBound(i).type());

                set.typeArgument = GLBTypeFactory.glb(bounds);
            }
        } while(true);
    }

    public void resolveSupertypeConstraints()
    {
        Iterator iter = typeVariables.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeVariable T = (TypeVariable)iter.next();
            ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
            if(!set.supertypeConstraints.isEmpty() && set.typeArgument == null)
            {
                TypeDecl typeDecl = T.lookupLUBType(set.supertypeConstraints).lub();
                set.typeArgument = typeDecl;
            }
        } while(true);
    }

    public static HashSet directSupertypes(TypeDecl t)
    {
        if(t instanceof ClassDecl)
        {
            ClassDecl type = (ClassDecl)t;
            HashSet set = new HashSet();
            if(type.hasSuperclass())
                set.add(type.superclass());
            for(int i = 0; i < type.getNumImplements(); i++)
                set.add(type.getImplements(i).type());

            return set;
        }
        if(t instanceof InterfaceDecl)
        {
            InterfaceDecl type = (InterfaceDecl)t;
            HashSet set = new HashSet();
            for(int i = 0; i < type.getNumSuperInterfaceId(); i++)
                set.add(type.getSuperInterfaceId(i).type());

            return set;
        }
        if(t instanceof TypeVariable)
        {
            TypeVariable type = (TypeVariable)t;
            HashSet set = new HashSet();
            for(int i = 0; i < type.getNumTypeBound(); i++)
                set.add(type.getTypeBound(i).type());

            return set;
        } else
        {
            throw new Error((new StringBuilder()).append("Operation not supported for ").append(t.fullName()).append(", ").append(t.getClass().getName()).toString());
        }
    }

    public static HashSet parameterizedSupertypes(TypeDecl t)
    {
        HashSet result = new HashSet();
        addParameterizedSupertypes(t, new HashSet(), result);
        return result;
    }

    public static void addParameterizedSupertypes(TypeDecl t, HashSet processed, HashSet result)
    {
        if(!processed.contains(t))
        {
            processed.add(t);
            if(t.isParameterizedType())
                result.add(t);
            TypeDecl typeDecl;
            for(Iterator iter = directSupertypes(t).iterator(); iter.hasNext(); addParameterizedSupertypes(typeDecl, processed, result))
                typeDecl = (TypeDecl)iter.next();

        }
    }

    public Collection typeArguments()
    {
        ArrayList list = new ArrayList(typeVariables.size());
        ConstraintSet set;
        for(Iterator iter = typeVariables.iterator(); iter.hasNext(); list.add(set.typeArgument))
        {
            TypeVariable T = (TypeVariable)iter.next();
            set = (ConstraintSet)constraintsMap.get(T);
        }

        return list;
    }

    public void addSupertypeConstraint(TypeDecl T, TypeDecl A)
    {
        ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
        set.supertypeConstraints.add(A);
    }

    public void addSubtypeConstraint(TypeDecl T, TypeDecl A)
    {
        ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
        set.subtypeConstraints.add(A);
    }

    public void addEqualConstraint(TypeDecl T, TypeDecl A)
    {
        ConstraintSet set = (ConstraintSet)constraintsMap.get(T);
        set.equaltypeConstraints.add(A);
    }

    public void convertibleTo(TypeDecl A, TypeDecl F)
    {
        if(!F.involvesTypeParameters())
            return;
        if(A.isNull())
            return;
        if(A.isUnboxedPrimitive())
        {
            TypeDecl U = A.boxed();
            convertibleTo(U, F);
        } else
        if(F instanceof TypeVariable)
        {
            if(typeVariables.contains(F))
                addSupertypeConstraint(F, A);
        } else
        if(F.isArrayDecl())
        {
            TypeDecl U = ((ArrayDecl)F).componentType();
            if(!U.involvesTypeParameters())
                return;
            if(A.isArrayDecl())
            {
                TypeDecl V = ((ArrayDecl)A).componentType();
                if(V.isReferenceType())
                    convertibleTo(V, U);
            } else
            if(A.isTypeVariable())
            {
                TypeVariable t = (TypeVariable)A;
                for(int i = 0; i < t.getNumTypeBound(); i++)
                {
                    TypeDecl typeBound = t.getTypeBound(i).type();
                    if(typeBound.isArrayDecl() && ((ArrayDecl)typeBound).componentType().isReferenceType())
                    {
                        TypeDecl V = ((ArrayDecl)typeBound).componentType();
                        convertibleTo(V, U);
                    }
                }

            }
        } else
        if((F instanceof ParTypeDecl) && !F.isRawType())
        {
            Iterator iter = parameterizedSupertypes(A).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                ParTypeDecl PF = (ParTypeDecl)F;
                ParTypeDecl PA = (ParTypeDecl)iter.next();
                if(PF.genericDecl() == PA.genericDecl())
                    if(A.isRawType())
                    {
                        rawAccess = true;
                    } else
                    {
                        int i = 0;
                        while(i < PF.getNumArgument()) 
                        {
                            TypeDecl T = PF.getArgument(i).type();
                            if(T.involvesTypeParameters())
                                if(!T.isWildcard())
                                {
                                    TypeDecl U = T;
                                    TypeDecl V = PA.getArgument(i).type();
                                    constraintEqual(V, U);
                                } else
                                if(T instanceof WildcardExtendsType)
                                {
                                    TypeDecl U = ((WildcardExtendsType)T).getAccess().type();
                                    TypeDecl S = PA.getArgument(i).type();
                                    if(!S.isWildcard())
                                    {
                                        TypeDecl V = S;
                                        convertibleTo(V, U);
                                    } else
                                    if(S instanceof WildcardExtendsType)
                                    {
                                        TypeDecl V = ((WildcardExtendsType)S).getAccess().type();
                                        convertibleTo(V, U);
                                    }
                                } else
                                if(T instanceof WildcardSuperType)
                                {
                                    TypeDecl U = ((WildcardSuperType)T).getAccess().type();
                                    TypeDecl S = PA.getArgument(i).type();
                                    if(!S.isWildcard())
                                    {
                                        TypeDecl V = S;
                                        convertibleFrom(V, U);
                                    } else
                                    if(S instanceof WildcardSuperType)
                                    {
                                        TypeDecl V = ((WildcardSuperType)S).getAccess().type();
                                        convertibleFrom(V, U);
                                    }
                                }
                            i++;
                        }
                    }
            } while(true);
        }
    }

    public void convertibleFrom(TypeDecl A, TypeDecl F)
    {
        if(!F.involvesTypeParameters())
            return;
        if(A.isNull())
            return;
        if(F instanceof TypeVariable)
        {
            if(typeVariables.contains(F))
                addSubtypeConstraint(F, A);
        } else
        if(F.isArrayDecl())
        {
            TypeDecl U = ((ArrayDecl)F).componentType();
            if(A.isArrayDecl())
            {
                TypeDecl V = ((ArrayDecl)A).componentType();
                convertibleFrom(V, U);
            } else
            if(A.isTypeVariable())
            {
                TypeVariable t = (TypeVariable)A;
                for(int i = 0; i < t.getNumTypeBound(); i++)
                {
                    TypeDecl typeBound = t.getTypeBound(i).type();
                    if(typeBound.isArrayDecl() && ((ArrayDecl)typeBound).componentType().isReferenceType())
                    {
                        TypeDecl V = ((ArrayDecl)typeBound).componentType();
                        convertibleFrom(V, U);
                    }
                }

            }
        } else
        if((F instanceof ParTypeDecl) && !F.isRawType() && (A instanceof ParTypeDecl) && !A.isRawType())
        {
            ParTypeDecl PF = (ParTypeDecl)F;
            ParTypeDecl PA = (ParTypeDecl)A;
            TypeDecl G = PF.genericDecl();
            TypeDecl H = PA.genericDecl();
            for(int i = 0; i < PF.getNumArgument(); i++)
            {
                TypeDecl T = PF.getArgument(i).type();
                if(T.involvesTypeParameters())
                    if(!T.isWildcard())
                    {
                        TypeDecl U = T;
                        if(G.instanceOf(H))
                            if(H != G)
                            {
                                Iterator iter = parameterizedSupertypes(F).iterator();
                                do
                                {
                                    if(!iter.hasNext())
                                        break;
                                    TypeDecl V = (TypeDecl)iter.next();
                                    if(!V.isRawType() && ((ParTypeDecl)V).genericDecl() == H && F.instanceOf(V))
                                        convertibleFrom(A, V);
                                } while(true);
                            } else
                            if(PF.getNumArgument() == PA.getNumArgument())
                            {
                                TypeDecl X = PA.getArgument(i).type();
                                if(!X.isWildcard())
                                {
                                    TypeDecl W = X;
                                    constraintEqual(W, U);
                                } else
                                if(X instanceof WildcardExtendsType)
                                {
                                    TypeDecl W = ((WildcardExtendsType)X).getAccess().type();
                                    convertibleFrom(W, U);
                                } else
                                if(X instanceof WildcardSuperType)
                                {
                                    TypeDecl W = ((WildcardSuperType)X).getAccess().type();
                                    convertibleTo(W, U);
                                }
                            }
                    } else
                    if(T instanceof WildcardExtendsType)
                    {
                        TypeDecl U = ((WildcardExtendsType)T).getAccess().type();
                        if(G.instanceOf(H))
                            if(H != G)
                            {
                                Iterator iter = parameterizedSupertypes(F).iterator();
                                do
                                {
                                    if(!iter.hasNext())
                                        break;
                                    TypeDecl V = (TypeDecl)iter.next();
                                    if(!V.isRawType() && ((ParTypeDecl)V).genericDecl() == H)
                                    {
                                        ArrayList list = new ArrayList();
                                        for(int j = 0; j < ((ParTypeDecl)V).getNumArgument(); j++)
                                            list.add(((ParTypeDecl)V).getArgument(j).type().asWildcardExtends());

                                        V = ((GenericTypeDecl)H).lookupParTypeDecl(list);
                                        convertibleFrom(A, V);
                                    }
                                } while(true);
                            } else
                            if(PF.getNumArgument() == PA.getNumArgument())
                            {
                                TypeDecl X = PA.getArgument(i).type();
                                if(X instanceof WildcardExtendsType)
                                {
                                    TypeDecl W = ((WildcardExtendsType)X).getAccess().type();
                                    convertibleFrom(W, U);
                                }
                            }
                    } else
                    if(T instanceof WildcardSuperType)
                    {
                        TypeDecl U = ((WildcardSuperType)T).getAccess().type();
                        if(G.instanceOf(H))
                            if(H != G)
                            {
                                Iterator iter = parameterizedSupertypes(F).iterator();
                                do
                                {
                                    if(!iter.hasNext())
                                        break;
                                    TypeDecl V = (TypeDecl)iter.next();
                                    if(!V.isRawType() && ((ParTypeDecl)V).genericDecl() == H)
                                    {
                                        ArrayList list = new ArrayList();
                                        for(int j = 0; j < ((ParTypeDecl)V).getNumArgument(); j++)
                                            list.add(((ParTypeDecl)V).getArgument(j).type().asWildcardExtends());

                                        V = ((GenericTypeDecl)H).lookupParTypeDecl(list);
                                        convertibleFrom(A, V);
                                    }
                                } while(true);
                            } else
                            if(PF.getNumArgument() == PA.getNumArgument())
                            {
                                TypeDecl X = PA.getArgument(i).type();
                                if(X instanceof WildcardSuperType)
                                {
                                    TypeDecl W = ((WildcardSuperType)X).getAccess().type();
                                    convertibleTo(W, U);
                                }
                            }
                    }
            }

        } else
        if(F.isRawType())
            rawAccess = true;
    }

    public void constraintEqual(TypeDecl A, TypeDecl F)
    {
        if(!F.involvesTypeParameters())
            return;
        if(A.isNull())
            return;
        if(F instanceof TypeVariable)
        {
            if(typeVariables.contains(F))
                addEqualConstraint(F, A);
        } else
        if(F.isArrayDecl())
        {
            TypeDecl U = ((ArrayDecl)F).componentType();
            if(A.isArrayDecl())
            {
                TypeDecl V = ((ArrayDecl)A).componentType();
                constraintEqual(V, U);
            } else
            if(A.isTypeVariable())
            {
                TypeVariable t = (TypeVariable)A;
                for(int i = 0; i < t.getNumTypeBound(); i++)
                {
                    TypeDecl typeBound = t.getTypeBound(i).type();
                    if(typeBound.isArrayDecl() && ((ArrayDecl)typeBound).componentType().isReferenceType())
                    {
                        TypeDecl V = ((ArrayDecl)typeBound).componentType();
                        constraintEqual(V, U);
                    }
                }

            }
        } else
        if((F instanceof ParTypeDecl) && !F.isRawType() && (A instanceof ParTypeDecl))
        {
            ParTypeDecl PF = (ParTypeDecl)F;
            ParTypeDecl PA = (ParTypeDecl)A;
            if(PF.genericDecl() == PA.genericDecl())
                if(A.isRawType())
                {
                    rawAccess = true;
                } else
                {
                    for(int i = 0; i < PF.getNumArgument(); i++)
                    {
                        TypeDecl T = PF.getArgument(i).type();
                        if(!T.involvesTypeParameters())
                            continue;
                        TypeDecl U;
                        if(!T.isWildcard())
                        {
                            U = T;
                            TypeDecl V = PA.getArgument(i).type();
                            constraintEqual(V, U);
                            continue;
                        }
                        TypeDecl S;
                        if(T instanceof WildcardExtendsType)
                        {
                            U = ((WildcardExtendsType)T).getAccess().type();
                            S = PA.getArgument(i).type();
                            if(S instanceof WildcardExtendsType)
                            {
                                TypeDecl V = ((WildcardExtendsType)S).getAccess().type();
                                constraintEqual(V, U);
                            }
                            continue;
                        }
                        if(!(T instanceof WildcardSuperType))
                            continue;
                        U = ((WildcardSuperType)T).getAccess().type();
                        S = PA.getArgument(i).type();
                        if(S instanceof WildcardSuperType)
                        {
                            TypeDecl V = ((WildcardSuperType)S).getAccess().type();
                            constraintEqual(V, U);
                        }
                    }

                }
        }
    }

    private Collection typeVariables;
    private Map constraintsMap;
    public boolean rawAccess;
}
