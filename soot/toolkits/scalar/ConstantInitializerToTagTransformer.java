// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantInitializerToTagTransformer.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.tagkit.*;
import soot.util.Chain;

public class ConstantInitializerToTagTransformer extends SceneTransformer
{

    public ConstantInitializerToTagTransformer()
    {
    }

    public static ConstantInitializerToTagTransformer v()
    {
        return INSTANCE;
    }

    protected void internalTransform(String phaseName, Map options)
    {
        SootClass sc;
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext(); transformClass(sc, false))
            sc = (SootClass)iterator.next();

    }

    public void transformClass(SootClass sc, boolean removeAssignments)
    {
        SootMethod smInit;
        Set nonConstantFields;
        Map newTags;
        Set removeTagList;
        Iterator itU;
        smInit = sc.getMethodByNameUnsafe("<clinit>");
        if(smInit == null || !smInit.isConcrete())
            return;
        nonConstantFields = new HashSet();
        newTags = new HashMap();
        removeTagList = new HashSet();
        itU = smInit.getActiveBody().getUnits().snapshotIterator();
_L3:
        Value leftOp;
        Value rightOp;
        SootField field;
        if(!itU.hasNext())
            break; /* Loop/switch isn't completed */
        Unit u = (Unit)itU.next();
        if(!(u instanceof AssignStmt))
            continue; /* Loop/switch isn't completed */
        AssignStmt assign = (AssignStmt)u;
        leftOp = assign.getLeftOp();
        if(!(leftOp instanceof StaticFieldRef))
            continue; /* Loop/switch isn't completed */
        rightOp = assign.getRightOp();
        if(!(rightOp instanceof Constant))
            break MISSING_BLOCK_LABEL_439;
        field = null;
        field = ((StaticFieldRef)leftOp).getField();
          goto _L1
        ex;
        continue; /* Loop/switch isn't completed */
_L1:
        ConflictingFieldRefException ex;
        if(field == null || nonConstantFields.contains(field) || (!field.getDeclaringClass().equals(sc) || !field.isStatic() || !field.isFinal()))
            continue; /* Loop/switch isn't completed */
        boolean found = false;
        Iterator iterator1 = field.getTags().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Tag t = (Tag)iterator1.next();
            if(!(t instanceof ConstantValueTag))
                continue;
            if(checkConstantValue((ConstantValueTag)t, (Constant)rightOp))
            {
                if(removeAssignments)
                    itU.remove();
            } else
            {
                logger.debug((new StringBuilder()).append("WARNING: Constant value for field '").append(field).append("' mismatch between code (").append(rightOp).append(") and constant table (").append(t).append(")").toString());
                removeTagList.add(field);
            }
            found = true;
            break;
        } while(true);
        if(!found)
            if(!checkConstantValue((ConstantValueTag)newTags.get(field), (Constant)rightOp))
            {
                nonConstantFields.add(field);
                newTags.remove(field);
                removeTagList.add(field);
            } else
            {
                ConstantValueTag newTag = createConstantTagFromValue((Constant)rightOp);
                if(newTag != null)
                    newTags.put(field, newTag);
            }
        continue; /* Loop/switch isn't completed */
        try
        {
            SootField sf = ((StaticFieldRef)leftOp).getField();
            if(sf != null)
                removeTagList.add(sf);
        }
        catch(ConflictingFieldRefException conflictingfieldrefexception1) { }
        if(true) goto _L3; else goto _L2
_L2:
        itU = newTags.entrySet().iterator();
        do
        {
            if(!itU.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)itU.next();
            SootField field = (SootField)entry.getKey();
            if(!removeTagList.contains(field))
                field.addTag((Tag)entry.getValue());
        } while(true);
        if(removeAssignments && !newTags.isEmpty())
        {
            itU = smInit.getActiveBody().getUnits().snapshotIterator();
            do
            {
                if(!itU.hasNext())
                    break;
                Unit u = (Unit)itU.next();
                if(u instanceof AssignStmt)
                {
                    Value leftOp = ((AssignStmt)u).getLeftOp();
                    if(leftOp instanceof FieldRef)
                        try
                        {
                            SootField fld = ((FieldRef)leftOp).getField();
                            if(fld != null && newTags.containsKey(fld))
                                itU.remove();
                        }
                        catch(ConflictingFieldRefException conflictingfieldrefexception) { }
                }
            } while(true);
        }
        itU = removeTagList.iterator();
        do
        {
            if(!itU.hasNext())
                break;
            SootField sf = (SootField)itU.next();
            if(removeTagList.contains(sf))
            {
                List toRemoveTagList = new ArrayList();
                Iterator iterator = sf.getTags().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Tag t = (Tag)iterator.next();
                    if(t instanceof ConstantValueTag)
                        toRemoveTagList.add(t);
                } while(true);
                iterator = toRemoveTagList.iterator();
                while(iterator.hasNext()) 
                {
                    Tag t = (Tag)iterator.next();
                    sf.getTags().remove(t);
                }
            }
        } while(true);
        return;
    }

    private ConstantValueTag createConstantTagFromValue(Constant rightOp)
    {
        if(rightOp instanceof DoubleConstant)
            return new DoubleConstantValueTag(((DoubleConstant)rightOp).value);
        if(rightOp instanceof FloatConstant)
            return new FloatConstantValueTag(((FloatConstant)rightOp).value);
        if(rightOp instanceof IntConstant)
            return new IntegerConstantValueTag(((IntConstant)rightOp).value);
        if(rightOp instanceof LongConstant)
            return new LongConstantValueTag(((LongConstant)rightOp).value);
        if(rightOp instanceof StringConstant)
            return new StringConstantValueTag(((StringConstant)rightOp).value);
        else
            return null;
    }

    private boolean checkConstantValue(ConstantValueTag t, Constant rightOp)
    {
        if(t == null || rightOp == null)
            return true;
        if(t instanceof DoubleConstantValueTag)
            return (rightOp instanceof DoubleConstant) && ((DoubleConstantValueTag)t).getDoubleValue() == ((DoubleConstant)rightOp).value;
        if(t instanceof FloatConstantValueTag)
            return (rightOp instanceof FloatConstant) && ((FloatConstantValueTag)t).getFloatValue() == ((FloatConstant)rightOp).value;
        if(t instanceof IntegerConstantValueTag)
            return (rightOp instanceof IntConstant) && ((IntegerConstantValueTag)t).getIntValue() == ((IntConstant)rightOp).value;
        if(t instanceof LongConstantValueTag)
            return (rightOp instanceof LongConstant) && ((LongConstantValueTag)t).getLongValue() == ((LongConstant)rightOp).value;
        if(t instanceof StringConstantValueTag)
            return (rightOp instanceof StringConstant) && ((StringConstantValueTag)t).getStringValue().equals(((StringConstant)rightOp).value);
        else
            return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/ConstantInitializerToTagTransformer);
    private static final ConstantInitializerToTagTransformer INSTANCE = new ConstantInitializerToTagTransformer();

}
