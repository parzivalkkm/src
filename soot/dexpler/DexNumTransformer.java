// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexNumTransformer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.dexpler.tags.DoubleOpTag;
import soot.dexpler.tags.FloatOpTag;
import soot.jimple.*;

// Referenced classes of package soot.dexpler:
//            DexTransformer, DexDefUseAnalysis

public class DexNumTransformer extends DexTransformer
{

    public DexNumTransformer()
    {
        doBreak = false;
    }

    public static DexNumTransformer v()
    {
        return new DexNumTransformer();
    }

    protected void internalTransform(final Body body, String phaseName, Map options)
    {
        final DexDefUseAnalysis localDefs = new DexDefUseAnalysis(body);
        Iterator iterator = getNumCandidates(body).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local loc = (Local)iterator.next();
            usedAsFloatingPoint = false;
            Set defs = localDefs.collectDefinitionsWithAliases(loc);
            doBreak = false;
            Iterator iterator1 = defs.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Unit u = (Unit)iterator1.next();
                final Local l = (u instanceof DefinitionStmt) ? (Local)((DefinitionStmt)u).getLeftOp() : null;
                u.apply(new AbstractStmtSwitch() {

                    public void caseAssignStmt(AssignStmt stmt)
                    {
                        Value r = stmt.getRightOp();
                        if((r instanceof BinopExpr) && !(r instanceof CmpExpr))
                        {
                            usedAsFloatingPoint = examineBinopExpr(stmt);
                            doBreak = true;
                        } else
                        if(r instanceof FieldRef)
                        {
                            usedAsFloatingPoint = isFloatingPointLike(((FieldRef)r).getFieldRef().type());
                            doBreak = true;
                        } else
                        if(r instanceof NewArrayExpr)
                        {
                            NewArrayExpr nae = (NewArrayExpr)r;
                            Type t = nae.getType();
                            usedAsFloatingPoint = isFloatingPointLike(t);
                            doBreak = true;
                        } else
                        if(r instanceof ArrayRef)
                        {
                            ArrayRef ar = (ArrayRef)r;
                            Type arType = ar.getType();
                            if(arType instanceof UnknownType)
                            {
                                Type t = findArrayType(localDefs, stmt, 0, Collections.emptySet());
                                usedAsFloatingPoint = isFloatingPointLike(t);
                            } else
                            {
                                usedAsFloatingPoint = isFloatingPointLike(ar.getType());
                            }
                            doBreak = true;
                        } else
                        if(r instanceof CastExpr)
                        {
                            usedAsFloatingPoint = isFloatingPointLike(((CastExpr)r).getCastType());
                            doBreak = true;
                        } else
                        if(r instanceof InvokeExpr)
                        {
                            usedAsFloatingPoint = isFloatingPointLike(((InvokeExpr)r).getType());
                            doBreak = true;
                        } else
                        if(r instanceof LengthExpr)
                        {
                            usedAsFloatingPoint = false;
                            doBreak = true;
                        }
                    }

                    public void caseIdentityStmt(IdentityStmt stmt)
                    {
                        if(stmt.getLeftOp() == l)
                        {
                            usedAsFloatingPoint = isFloatingPointLike(stmt.getRightOp().getType());
                            doBreak = true;
                        }
                    }

                    final DexDefUseAnalysis val$localDefs;
                    final Local val$l;
                    final DexNumTransformer this$0;

            
            {
                this.this$0 = DexNumTransformer.this;
                localDefs = dexdefuseanalysis;
                l = local;
                super();
            }
                }
);
                if(doBreak)
                    break;
                Iterator iterator3 = localDefs.getUsesOf(l).iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    Unit use = (Unit)iterator3.next();
                    use.apply(new AbstractStmtSwitch() {

                        private boolean examineInvokeExpr(InvokeExpr e)
                        {
                            List args = e.getArgs();
                            List argTypes = e.getMethodRef().parameterTypes();
                            if(!$assertionsDisabled && args.size() != argTypes.size())
                                throw new AssertionError();
                            for(int i = 0; i < args.size(); i++)
                                if(args.get(i) == l && isFloatingPointLike((Type)argTypes.get(i)))
                                    return true;

                            return false;
                        }

                        public void caseInvokeStmt(InvokeStmt stmt)
                        {
                            InvokeExpr e = stmt.getInvokeExpr();
                            usedAsFloatingPoint = examineInvokeExpr(e);
                        }

                        public void caseAssignStmt(AssignStmt stmt)
                        {
                            Value left = stmt.getLeftOp();
                            if(left instanceof ArrayRef)
                            {
                                ArrayRef ar = (ArrayRef)left;
                                if(ar.getIndex() == l)
                                {
                                    doBreak = true;
                                    return;
                                }
                            }
                            Value r = stmt.getRightOp();
                            if(r instanceof ArrayRef)
                            {
                                if(((ArrayRef)r).getIndex() == l)
                                {
                                    doBreak = true;
                                    return;
                                }
                            } else
                            {
                                if(r instanceof InvokeExpr)
                                {
                                    usedAsFloatingPoint = examineInvokeExpr((InvokeExpr)r);
                                    doBreak = true;
                                    return;
                                }
                                if(r instanceof BinopExpr)
                                {
                                    usedAsFloatingPoint = examineBinopExpr(stmt);
                                    doBreak = true;
                                    return;
                                }
                                if(r instanceof CastExpr)
                                {
                                    usedAsFloatingPoint = stmt.hasTag("FloatOpTag") || stmt.hasTag("DoubleOpTag");
                                    doBreak = true;
                                    return;
                                }
                                if((r instanceof Local) && r == l)
                                {
                                    if(left instanceof FieldRef)
                                    {
                                        FieldRef fr = (FieldRef)left;
                                        if(isFloatingPointLike(fr.getType()))
                                            usedAsFloatingPoint = true;
                                        doBreak = true;
                                        return;
                                    }
                                    if(left instanceof ArrayRef)
                                    {
                                        ArrayRef ar = (ArrayRef)left;
                                        Type arType = ar.getType();
                                        if(arType instanceof UnknownType)
                                            arType = findArrayType(localDefs, stmt, 0, Collections.emptySet());
                                        usedAsFloatingPoint = isFloatingPointLike(arType);
                                        doBreak = true;
                                        return;
                                    }
                                }
                            }
                        }

                        public void caseReturnStmt(ReturnStmt stmt)
                        {
                            usedAsFloatingPoint = stmt.getOp() == l && isFloatingPointLike(body.getMethod().getReturnType());
                            doBreak = true;
                        }

                        static final boolean $assertionsDisabled = !soot/dexpler/DexNumTransformer.desiredAssertionStatus();
                        final Local val$l;
                        final DexDefUseAnalysis val$localDefs;
                        final Body val$body;
                        final DexNumTransformer this$0;


            
            {
                this.this$0 = DexNumTransformer.this;
                l = local;
                localDefs = dexdefuseanalysis;
                body = body1;
                super();
            }
                    }
);
                } while(!doBreak);
            } while(!doBreak);
            if(usedAsFloatingPoint)
            {
                Iterator iterator2 = defs.iterator();
                while(iterator2.hasNext()) 
                {
                    Unit u = (Unit)iterator2.next();
                    replaceWithFloatingPoint(u);
                }
            }
        } while(true);
    }

    protected boolean examineBinopExpr(Unit u)
    {
        return u.hasTag("FloatOpTag") || u.hasTag("DoubleOpTag");
    }

    private boolean isFloatingPointLike(Type t)
    {
        return (t instanceof FloatType) || (t instanceof DoubleType);
    }

    private Set getNumCandidates(Body body)
    {
        Set candidates = new HashSet();
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt a = (AssignStmt)u;
                if(a.getLeftOp() instanceof Local)
                {
                    Local l = (Local)a.getLeftOp();
                    Value r = a.getRightOp();
                    if((r instanceof IntConstant) || (r instanceof LongConstant))
                        candidates.add(l);
                }
            }
        } while(true);
        return candidates;
    }

    private void replaceWithFloatingPoint(Unit u)
    {
        if(u instanceof AssignStmt)
        {
            AssignStmt s = (AssignStmt)u;
            Value v = s.getRightOp();
            if(v instanceof IntConstant)
            {
                int vVal = ((IntConstant)v).value;
                s.setRightOp(FloatConstant.v(Float.intBitsToFloat(vVal)));
            } else
            if(v instanceof LongConstant)
            {
                long vVal = ((LongConstant)v).value;
                s.setRightOp(DoubleConstant.v(Double.longBitsToDouble(vVal)));
            }
        }
    }

    private boolean usedAsFloatingPoint;
    boolean doBreak;


}
