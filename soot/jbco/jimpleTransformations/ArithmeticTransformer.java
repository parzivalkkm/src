// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArithmeticTransformer.java

package soot.jbco.jimpleTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.jimple.*;
import soot.util.Chain;

public class ArithmeticTransformer extends BodyTransformer
    implements IJbcoTransform
{

    public ArithmeticTransformer()
    {
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        PatchingChain units = b.getUnits();
        int localCount = 0;
        Chain locals = b.getLocals();
        if(output)
            out.println((new StringBuilder()).append("*** Performing Arithmetic Transformation on ").append(b.getMethod().getSignature()).toString());
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt as = (AssignStmt)u;
                Value v = as.getRightOp();
                if(v instanceof MulExpr)
                {
                    total++;
                    MulExpr me = (MulExpr)v;
                    Value op1 = me.getOp1();
                    Value op = null;
                    Value op2 = me.getOp2();
                    NumericConstant nc = null;
                    if(op1 instanceof NumericConstant)
                    {
                        nc = (NumericConstant)op1;
                        op = op2;
                    } else
                    if(op2 instanceof NumericConstant)
                    {
                        nc = (NumericConstant)op2;
                        op = op1;
                    }
                    if(nc != null)
                    {
                        if(output)
                            out.println((new StringBuilder()).append("Considering: ").append(as).append("\r").toString());
                        Type opType = op.getType();
                        int max = (opType instanceof IntType) ? 32 : ((int) ((opType instanceof LongType) ? 64 : 0));
                        if(max != 0)
                        {
                            Object shft_rem[] = checkNumericValue(nc);
                            if(shft_rem[0] != null && ((Integer)shft_rem[0]).intValue() < max && Rand.getInt(10) <= weight)
                            {
                                List unitsBuilt = new ArrayList();
                                int rand = Rand.getInt(16);
                                int shift = ((Integer)shft_rem[0]).intValue();
                                boolean neg = ((Boolean)shft_rem[2]).booleanValue();
                                if(rand % 2 == 0)
                                    shift += rand * max;
                                else
                                    shift -= rand * max;
                                Expr e;
                                if(shft_rem[1] != null)
                                {
                                    Local tmp2 = null;
                                    Local tmp1 = Jimple.v().newLocal((new StringBuilder()).append("__tmp_shft_lcl").append(localCount++).toString(), opType);
                                    locals.add(tmp1);
                                    Unit newU = Jimple.v().newAssignStmt(tmp1, Jimple.v().newShlExpr(op, IntConstant.v(shift)));
                                    unitsBuilt.add(newU);
                                    units.insertBefore(newU, u);
                                    double rem = ((Double)shft_rem[1]).doubleValue();
                                    if(rem != 1.0D)
                                    {
                                        if(rem == (double)(int)rem && (opType instanceof IntType))
                                            nc = IntConstant.v((int)rem);
                                        else
                                        if(rem == (double)(long)rem && (opType instanceof LongType))
                                            nc = LongConstant.v((long)rem);
                                        else
                                            nc = DoubleConstant.v(rem);
                                        if(nc instanceof DoubleConstant)
                                        {
                                            tmp2 = Jimple.v().newLocal((new StringBuilder()).append("__tmp_shft_lcl").append(localCount++).toString(), DoubleType.v());
                                            locals.add(tmp2);
                                            newU = Jimple.v().newAssignStmt(tmp2, Jimple.v().newCastExpr(op, DoubleType.v()));
                                            unitsBuilt.add(newU);
                                            units.insertBefore(newU, u);
                                            newU = Jimple.v().newAssignStmt(tmp2, Jimple.v().newMulExpr(tmp2, nc));
                                        } else
                                        {
                                            tmp2 = Jimple.v().newLocal((new StringBuilder()).append("__tmp_shft_lcl").append(localCount++).toString(), nc.getType());
                                            locals.add(tmp2);
                                            newU = Jimple.v().newAssignStmt(tmp2, Jimple.v().newMulExpr(op, nc));
                                        }
                                        unitsBuilt.add(newU);
                                        units.insertBefore(newU, u);
                                    }
                                    if(tmp2 == null)
                                        e = Jimple.v().newAddExpr(tmp1, op);
                                    else
                                    if(tmp2.getType().getClass() != tmp1.getType().getClass())
                                    {
                                        Local tmp3 = Jimple.v().newLocal((new StringBuilder()).append("__tmp_shft_lcl").append(localCount++).toString(), tmp2.getType());
                                        locals.add(tmp3);
                                        newU = Jimple.v().newAssignStmt(tmp3, Jimple.v().newCastExpr(tmp1, tmp2.getType()));
                                        unitsBuilt.add(newU);
                                        units.insertBefore(newU, u);
                                        e = Jimple.v().newAddExpr(tmp3, tmp2);
                                    } else
                                    {
                                        e = Jimple.v().newAddExpr(tmp1, tmp2);
                                    }
                                } else
                                {
                                    e = Jimple.v().newShlExpr(op, IntConstant.v(shift));
                                }
                                if(e.getType().getClass() != as.getLeftOp().getType().getClass())
                                {
                                    Local tmp = Jimple.v().newLocal((new StringBuilder()).append("__tmp_shft_lcl").append(localCount++).toString(), e.getType());
                                    locals.add(tmp);
                                    Unit newU = Jimple.v().newAssignStmt(tmp, e);
                                    unitsBuilt.add(newU);
                                    units.insertAfter(newU, u);
                                    e = Jimple.v().newCastExpr(tmp, as.getLeftOp().getType());
                                }
                                as.setRightOp(e);
                                unitsBuilt.add(as);
                                if(neg)
                                {
                                    Unit newU = Jimple.v().newAssignStmt(as.getLeftOp(), Jimple.v().newNegExpr(as.getLeftOp()));
                                    unitsBuilt.add(newU);
                                    units.insertAfter(newU, u);
                                }
                                mulPerformed++;
                                printOutput(unitsBuilt);
                            }
                        }
                    }
                } else
                if(v instanceof DivExpr)
                {
                    total++;
                    DivExpr de = (DivExpr)v;
                    Value op2 = de.getOp2();
                    if(op2 instanceof NumericConstant)
                    {
                        NumericConstant nc = (NumericConstant)op2;
                        Type opType = de.getOp1().getType();
                        int max = (opType instanceof IntType) ? 32 : ((int) ((opType instanceof LongType) ? 64 : 0));
                        if(max != 0)
                        {
                            Object shft_rem[] = checkNumericValue(nc);
                            if(shft_rem[0] != null && (shft_rem[1] == null || ((Double)shft_rem[1]).doubleValue() == 0.0D) && ((Integer)shft_rem[0]).intValue() < max && Rand.getInt(10) <= weight)
                            {
                                List unitsBuilt = new ArrayList();
                                int rand = Rand.getInt(16);
                                int shift = ((Integer)shft_rem[0]).intValue();
                                boolean neg = ((Boolean)shft_rem[2]).booleanValue();
                                if(Rand.getInt() % 2 == 0)
                                    shift += rand * max;
                                else
                                    shift -= rand * max;
                                Expr e = Jimple.v().newShrExpr(de.getOp1(), IntConstant.v(shift));
                                if(e.getType().getClass() != as.getLeftOp().getType().getClass())
                                {
                                    Local tmp = Jimple.v().newLocal((new StringBuilder()).append("__tmp_shft_lcl").append(localCount++).toString(), e.getType());
                                    locals.add(tmp);
                                    Unit newU = Jimple.v().newAssignStmt(tmp, e);
                                    unitsBuilt.add(newU);
                                    units.insertAfter(newU, u);
                                    e = Jimple.v().newCastExpr(tmp, as.getLeftOp().getType());
                                }
                                as.setRightOp(e);
                                unitsBuilt.add(as);
                                if(neg)
                                {
                                    Unit newU = Jimple.v().newAssignStmt(as.getLeftOp(), Jimple.v().newNegExpr(as.getLeftOp()));
                                    unitsBuilt.add(newU);
                                    units.insertAfter(newU, u);
                                }
                                divPerformed++;
                                printOutput(unitsBuilt);
                            }
                        }
                    }
                }
            }
        } while(true);
    }

    private void printOutput(List unitsBuilt)
    {
        if(!output)
            return;
        out.println(" after as: ");
        Unit uu;
        for(Iterator iterator = unitsBuilt.iterator(); iterator.hasNext(); out.println((new StringBuilder()).append("\t").append(uu).append("\ttype : ").append((uu instanceof AssignStmt) ? ((AssignStmt)uu).getLeftOp().getType().toString() : "").toString()))
            uu = (Unit)iterator.next();

    }

    public void outputSummary()
    {
        if(!output)
        {
            return;
        } else
        {
            out.println((new StringBuilder()).append("Replaced mul/div expressions: ").append(divPerformed + mulPerformed).toString());
            out.println((new StringBuilder()).append("Total mul/div expressions: ").append(total).toString());
            return;
        }
    }

    private Object[] checkNumericValue(NumericConstant nc)
    {
        Double dnc = null;
        if(nc instanceof IntConstant)
            dnc = Double.valueOf(((IntConstant)nc).value);
        else
        if(nc instanceof DoubleConstant)
            dnc = Double.valueOf(((DoubleConstant)nc).value);
        else
        if(nc instanceof FloatConstant)
            dnc = Double.valueOf(((FloatConstant)nc).value);
        else
        if(nc instanceof LongConstant)
            dnc = Double.valueOf(((LongConstant)nc).value);
        Object shift[] = new Object[3];
        if(dnc != null)
        {
            shift[2] = Boolean.valueOf(dnc.doubleValue() < 0.0D);
            double tmp[] = checkShiftValue(dnc.doubleValue());
            if(tmp[0] != 0.0D)
            {
                shift[0] = Integer.valueOf((int)tmp[0]);
                if(tmp[1] != 0.0D)
                    shift[1] = Double.valueOf(tmp[1]);
                else
                    shift[1] = null;
            } else
            {
                dnc = null;
            }
        }
        if(dnc == null)
        {
            shift[0] = null;
            shift[1] = null;
        }
        return shift;
    }

    private double[] checkShiftValue(double val)
    {
        double shift[] = new double[2];
        if(val == 0.0D || val == 1.0D || val == -1D)
        {
            shift[0] = 0.0D;
            shift[1] = 0.0D;
        } else
        {
            double shift_dbl = Math.log(val) / Math.log(2D);
            double shift_int = Math.rint(shift_dbl);
            if(shift_dbl == shift_int)
            {
                shift[1] = 0.0D;
            } else
            {
                if(Math.pow(2D, shift_int) > val)
                    shift_int--;
                shift[1] = val - Math.pow(2D, shift_int);
            }
            shift[0] = shift_int;
        }
        return shift;
    }

    private static int mulPerformed = 0;
    private static int divPerformed = 0;
    private static int total = 0;
    public static String dependancies[] = {
        "jtp.jbco_cae2bo"
    };
    public static String name = "jtp.jbco_cae2bo";

}
