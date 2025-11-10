// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantValueToInitializerTransformer.java

package soot.toolkits.scalar;

import java.lang.reflect.Modifier;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.tagkit.*;
import soot.util.Chain;

public class ConstantValueToInitializerTransformer extends SceneTransformer
{

    public ConstantValueToInitializerTransformer()
    {
    }

    public static ConstantValueToInitializerTransformer v()
    {
        return new ConstantValueToInitializerTransformer();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        SootClass sc;
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext(); transformClass(sc))
            sc = (SootClass)iterator.next();

    }

    public void transformClass(SootClass sc)
    {
        Jimple jimp;
        SootMethod smInit;
        Set alreadyInitialized;
        Iterator iterator;
        jimp = Jimple.v();
        smInit = null;
        alreadyInitialized = new HashSet();
        iterator = sc.getFields().iterator();
_L4:
        SootField sf;
        Iterator iterator1;
        do
        {
            if(!iterator.hasNext())
                break MISSING_BLOCK_LABEL_499;
            sf = (SootField)iterator.next();
        } while(alreadyInitialized.contains(sf));
        iterator1 = sf.getTags().iterator();
_L2:
        Constant constant;
        while(iterator1.hasNext()) 
        {
            Tag t = (Tag)iterator1.next();
            constant = null;
            if(t instanceof DoubleConstantValueTag)
            {
                double value = ((DoubleConstantValueTag)t).getDoubleValue();
                constant = DoubleConstant.v(value);
            } else
            if(t instanceof FloatConstantValueTag)
            {
                float value = ((FloatConstantValueTag)t).getFloatValue();
                constant = FloatConstant.v(value);
            } else
            if(t instanceof IntegerConstantValueTag)
            {
                int value = ((IntegerConstantValueTag)t).getIntValue();
                constant = IntConstant.v(value);
            } else
            if(t instanceof LongConstantValueTag)
            {
                long value = ((LongConstantValueTag)t).getLongValue();
                constant = LongConstant.v(value);
            } else
            if(t instanceof StringConstantValueTag)
            {
                String value = ((StringConstantValueTag)t).getStringValue();
                constant = StringConstant.v(value);
            }
            if(constant != null)
            {
label0:
                {
                    if(!sf.isStatic())
                        break label0;
                    Stmt initStmt = jimp.newAssignStmt(jimp.newStaticFieldRef(sf.makeRef()), constant);
                    if(smInit == null)
                        smInit = getOrCreateInitializer(sc, alreadyInitialized);
                    if(smInit != null)
                        smInit.getActiveBody().getUnits().addFirst(initStmt);
                }
            }
        }
        continue; /* Loop/switch isn't completed */
label1:
        while(true) 
        {
            Iterator iterator2;
            for(iterator2 = sc.getMethods().iterator(); !iterator2.hasNext();)
                break label1;

            SootMethod m = (SootMethod)iterator2.next();
            if(!m.isConstructor())
                continue;
            Body body = m.retrieveActiveBody();
            UnitPatchingChain units = body.getUnits();
            Local thisLocal = null;
            Iterator iterator3 = units.iterator();
            Stmt s;
            InvokeExpr expr;
            do
            {
                do
                {
                    Unit u;
                    do
                    {
                        if(!iterator3.hasNext())
                            continue label1;
                        u = (Unit)iterator3.next();
                    } while(!(u instanceof Stmt));
                    s = (Stmt)u;
                } while(!s.containsInvokeExpr());
                expr = s.getInvokeExpr();
            } while(!(expr instanceof SpecialInvokeExpr));
            if(expr.getMethod().getDeclaringClass() != sc)
            {
                if(thisLocal == null)
                    thisLocal = body.getThisLocal();
                Stmt initStmt = jimp.newAssignStmt(jimp.newInstanceFieldRef(thisLocal, sf.makeRef()), constant);
                units.insertAfter(initStmt, s);
            }
        }
        if(true) goto _L2; else goto _L1
_L1:
        if(true) goto _L4; else goto _L3
_L3:
        if(smInit != null)
        {
            Chain units = smInit.getActiveBody().getUnits();
            if(units.isEmpty() || !(units.getLast() instanceof ReturnVoidStmt))
                units.add(jimp.newReturnVoidStmt());
        }
        return;
    }

    private SootMethod getOrCreateInitializer(SootClass sc, Set alreadyInitialized)
    {
        SootMethod smInit = sc.getMethodByNameUnsafe("<clinit>");
        if(smInit == null)
        {
            smInit = Scene.v().makeSootMethod("<clinit>", Collections.emptyList(), VoidType.v());
            smInit.setActiveBody(Jimple.v().newBody(smInit));
            sc.addMethod(smInit);
            smInit.setModifiers(9);
        } else
        {
            if(smInit.isPhantom())
                return null;
            for(Iterator iterator = smInit.retrieveActiveBody().getUnits().iterator(); iterator.hasNext();)
            {
                Unit u = (Unit)iterator.next();
                Stmt s = (Stmt)u;
                Iterator iterator1 = s.getDefBoxes().iterator();
                while(iterator1.hasNext()) 
                {
                    ValueBox vb = (ValueBox)iterator1.next();
                    soot.Value value = vb.getValue();
                    if(value instanceof FieldRef)
                        alreadyInitialized.add(((FieldRef)value).getField());
                }
            }

        }
        return smInit;
    }
}
