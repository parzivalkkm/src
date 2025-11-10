// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexTransformer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.scalar.*;

public abstract class DexTransformer extends BodyTransformer
{

    public DexTransformer()
    {
    }

    protected List collectDefinitionsWithAliases(Local l, LocalDefs localDefs, LocalUses localUses, Body body)
    {
        Set seenLocals = new HashSet();
        List newLocals = new ArrayList();
        List defs = new ArrayList();
        newLocals.add(l);
        seenLocals.add(l);
        while(!newLocals.isEmpty()) 
        {
            Local local = (Local)newLocals.remove(0);
            Iterator iterator = collectDefinitions(local, localDefs).iterator();
            while(iterator.hasNext()) 
            {
                Unit u = (Unit)iterator.next();
                if(u instanceof AssignStmt)
                {
                    Value r = ((AssignStmt)u).getRightOp();
                    if((r instanceof Local) && seenLocals.add((Local)r))
                        newLocals.add((Local)r);
                }
                defs.add(u);
                List usesOf = localUses.getUsesOf(u);
                Iterator iterator1 = usesOf.iterator();
                while(iterator1.hasNext()) 
                {
                    UnitValueBoxPair pair = (UnitValueBoxPair)iterator1.next();
                    Unit unit = pair.getUnit();
                    if(unit instanceof AssignStmt)
                    {
                        AssignStmt assignStmt = (AssignStmt)unit;
                        Value right = assignStmt.getRightOp();
                        Value left = assignStmt.getLeftOp();
                        if(right == local && (left instanceof Local) && seenLocals.add((Local)left))
                            newLocals.add((Local)left);
                    }
                }
            }
        }
        return defs;
    }

    private List collectDefinitions(Local l, LocalDefs localDefs)
    {
        return localDefs.getDefsOf(l);
    }

    protected Type findArrayType(LocalDefs localDefs, Stmt arrayStmt, int depth, Set alreadyVisitedDefs)
    {
        ArrayRef aRef = null;
        if(arrayStmt.containsArrayRef())
            aRef = arrayStmt.getArrayRef();
        Local aBase = null;
        if(null == aRef)
        {
            if(arrayStmt instanceof AssignStmt)
            {
                AssignStmt stmt = (AssignStmt)arrayStmt;
                aBase = (Local)stmt.getRightOp();
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("ERROR: not an assign statement: ").append(arrayStmt).toString());
            }
        } else
        {
            aBase = (Local)aRef.getBase();
        }
        List defsOfaBaseList = localDefs.getDefsOfAt(aBase, arrayStmt);
        if(defsOfaBaseList == null || defsOfaBaseList.isEmpty())
            throw new RuntimeException((new StringBuilder()).append("ERROR: no def statement found for array base local ").append(arrayStmt).toString());
        Type aType = null;
        int nullDefCount = 0;
        Iterator iterator = defsOfaBaseList.iterator();
label0:
        do
        {
            Unit baseDef;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                baseDef = (Unit)iterator.next();
            } while(alreadyVisitedDefs.contains(baseDef));
            Set newVisitedDefs = new HashSet(alreadyVisitedDefs);
            newVisitedDefs.add(baseDef);
            if(baseDef instanceof AssignStmt)
            {
                AssignStmt stmt = (AssignStmt)baseDef;
                Value r = stmt.getRightOp();
                if(r instanceof FieldRef)
                {
                    Type t = ((FieldRef)r).getFieldRef().type();
                    if(t instanceof ArrayType)
                    {
                        ArrayType at = (ArrayType)t;
                        t = at.getArrayElementType();
                    }
                    if(depth == 0)
                        aType = t;
                    else
                        return t;
                    break;
                }
                if(r instanceof ArrayRef)
                {
                    ArrayRef ar = (ArrayRef)r;
                    if(ar.getType().toString().equals(".unknown") || ar.getType().toString().equals("unknown"))
                    {
                        Type t = findArrayType(localDefs, ((Stmt) (stmt)), ++depth, newVisitedDefs);
                        if(t instanceof ArrayType)
                        {
                            ArrayType at = (ArrayType)t;
                            t = at.getArrayElementType();
                        }
                        if(depth == 0)
                            aType = t;
                        else
                            return t;
                    } else
                    {
                        ArrayType at = (ArrayType)stmt.getRightOp().getType();
                        Type t = at.getArrayElementType();
                        if(depth == 0)
                            aType = t;
                        else
                            return t;
                    }
                    break;
                }
                if(r instanceof NewExpr)
                {
                    NewExpr expr = (NewExpr)r;
                    Type t = expr.getBaseType();
                    if(depth == 0)
                        aType = t;
                    else
                        return t;
                    break;
                }
                if(r instanceof NewArrayExpr)
                {
                    NewArrayExpr expr = (NewArrayExpr)r;
                    Type t = expr.getBaseType();
                    if(depth == 0)
                        aType = t;
                    else
                        return t;
                    break;
                }
                if(r instanceof CastExpr)
                {
                    Type t = ((CastExpr)r).getCastType();
                    if(t instanceof ArrayType)
                    {
                        ArrayType at = (ArrayType)t;
                        t = at.getArrayElementType();
                    }
                    if(depth == 0)
                        aType = t;
                    else
                        return t;
                    break;
                }
                if(r instanceof InvokeExpr)
                {
                    Type t = ((InvokeExpr)r).getMethodRef().returnType();
                    if(t instanceof ArrayType)
                    {
                        ArrayType at = (ArrayType)t;
                        t = at.getArrayElementType();
                    }
                    if(depth == 0)
                        aType = t;
                    else
                        return t;
                    break;
                }
                if(r instanceof Local)
                {
                    Type t = findArrayType(localDefs, ((Stmt) (stmt)), ++depth, newVisitedDefs);
                    if(depth == 0)
                        aType = t;
                    else
                        aType = t;
                } else
                if(r instanceof Constant)
                    nullDefCount++;
                else
                    throw new RuntimeException(String.format("ERROR: def statement not possible! Statement: %s, right side: %s", new Object[] {
                        stmt.toString(), r.getClass().getName()
                    }));
                continue;
            }
            if(baseDef instanceof IdentityStmt)
            {
                IdentityStmt stmt = (IdentityStmt)baseDef;
                Type t = stmt.getRightOp().getType();
                if(t instanceof ArrayType)
                {
                    ArrayType at = (ArrayType)t;
                    t = at.getArrayElementType();
                }
                if(depth == 0)
                    aType = t;
                else
                    return t;
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("ERROR: base local def must be AssignStmt or IdentityStmt! ").append(baseDef).toString());
            }
            break;
        } while(aType == null);
        if(depth == 0 && aType == null)
        {
            if(nullDefCount == defsOfaBaseList.size())
                return NullType.v();
            else
                throw new RuntimeException((new StringBuilder()).append("ERROR: could not find type of array from statement '").append(arrayStmt).append("'").toString());
        } else
        {
            return aType;
        }
    }
}
