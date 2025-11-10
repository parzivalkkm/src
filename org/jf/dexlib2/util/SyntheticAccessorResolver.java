// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyntheticAccessorResolver.java

package org.jf.dexlib2.util;

import com.google.common.collect.*;
import java.util.*;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.reference.Reference;

// Referenced classes of package org.jf.dexlib2.util:
//            SyntheticAccessorFSM

public class SyntheticAccessorResolver
{
    public static class AccessedMember
    {

        public final int accessedMemberType;
        public final Reference accessedMember;

        public AccessedMember(int accessedMemberType, Reference accessedMember)
        {
            this.accessedMemberType = accessedMemberType;
            this.accessedMember = accessedMember;
        }
    }


    public SyntheticAccessorResolver(Opcodes opcodes, Iterable classDefs)
    {
        syntheticAccessorFSM = new SyntheticAccessorFSM(opcodes);
        com.google.common.collect.ImmutableMap.Builder builder = ImmutableMap.builder();
        ClassDef classDef;
        for(Iterator iterator = classDefs.iterator(); iterator.hasNext(); builder.put(classDef.getType(), classDef))
            classDef = (ClassDef)iterator.next();

        classDefMap = builder.build();
    }

    public static boolean looksLikeSyntheticAccessor(String methodName)
    {
        return methodName.startsWith("access$");
    }

    public AccessedMember getAccessedMember(MethodReference methodReference)
    {
        AccessedMember accessedMember = (AccessedMember)resolvedAccessors.get(methodReference);
        if(accessedMember != null)
            return accessedMember;
        String type = methodReference.getDefiningClass();
        ClassDef classDef = (ClassDef)classDefMap.get(type);
        if(classDef == null)
            return null;
        Method matchedMethod = null;
        MethodImplementation matchedMethodImpl = null;
        List instructions = classDef.getMethods().iterator();
        do
        {
            if(!instructions.hasNext())
                break;
            Method method = (Method)instructions.next();
            MethodImplementation methodImpl = method.getImplementation();
            if(methodImpl == null || !methodReferenceEquals(method, methodReference))
                continue;
            matchedMethod = method;
            matchedMethodImpl = methodImpl;
            break;
        } while(true);
        if(matchedMethod == null)
            return null;
        if(!AccessFlags.SYNTHETIC.isSet(matchedMethod.getAccessFlags()))
            return null;
        instructions = ImmutableList.copyOf(matchedMethodImpl.getInstructions());
        int accessType = syntheticAccessorFSM.test(instructions);
        if(accessType >= 0)
        {
            AccessedMember member = new AccessedMember(accessType, ((ReferenceInstruction)instructions.get(0)).getReference());
            resolvedAccessors.put(methodReference, member);
            return member;
        } else
        {
            return null;
        }
    }

    private static boolean methodReferenceEquals(MethodReference ref1, MethodReference ref2)
    {
        return ref1.getName().equals(ref2.getName()) && ref1.getReturnType().equals(ref2.getReturnType()) && ref1.getParameterTypes().equals(ref2.getParameterTypes());
    }

    public static final int METHOD = 0;
    public static final int GETTER = 1;
    public static final int SETTER = 2;
    public static final int POSTFIX_INCREMENT = 3;
    public static final int PREFIX_INCREMENT = 4;
    public static final int POSTFIX_DECREMENT = 5;
    public static final int PREFIX_DECREMENT = 6;
    public static final int ADD_ASSIGNMENT = 7;
    public static final int SUB_ASSIGNMENT = 8;
    public static final int MUL_ASSIGNMENT = 9;
    public static final int DIV_ASSIGNMENT = 10;
    public static final int REM_ASSIGNMENT = 11;
    public static final int AND_ASSIGNMENT = 12;
    public static final int OR_ASSIGNMENT = 13;
    public static final int XOR_ASSIGNMENT = 14;
    public static final int SHL_ASSIGNMENT = 15;
    public static final int SHR_ASSIGNMENT = 16;
    public static final int USHR_ASSIGNMENT = 17;
    private final SyntheticAccessorFSM syntheticAccessorFSM;
    private final Map classDefMap;
    private final Map resolvedAccessors = Maps.newConcurrentMap();
}
