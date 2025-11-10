// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaBaseClassFactory.java

package org.jfree.xml.factory.objects;


// Referenced classes of package org.jfree.xml.factory.objects:
//            ClassFactoryImpl, DimensionObjectDescription, Dimension2DObjectDescription, BeanObjectDescription, 
//            DateObjectDescription, BooleanObjectDescription, ByteObjectDescription, DoubleObjectDescription, 
//            FloatObjectDescription, IntegerObjectDescription, LongObjectDescription, ShortObjectDescription, 
//            CharacterObjectDescription, Line2DObjectDescription, Point2DObjectDescription, Rectangle2DObjectDescription, 
//            StringObjectDescription, ColorObjectDescription, BasicStrokeObjectDescription, ClassLoaderObjectDescription, 
//            DecimalFormatObjectDescription, SimpleDateFormatObjectDescription, CollectionObjectDescription, ObjectDescription

public class JavaBaseClassFactory extends ClassFactoryImpl
{

    public JavaBaseClassFactory()
    {
        registerClass(java.awt.Dimension.class, new DimensionObjectDescription());
        registerClass(java.awt.geom.Dimension2D.class, new Dimension2DObjectDescription());
        registerClass(org.jfree.ui.FloatDimension.class, new BeanObjectDescription(org.jfree.ui.FloatDimension.class));
        registerClass(java.util.Date.class, new DateObjectDescription());
        registerClass(Boolean.TYPE, new BooleanObjectDescription());
        registerClass(Byte.TYPE, new ByteObjectDescription());
        registerClass(Double.TYPE, new DoubleObjectDescription());
        registerClass(Float.TYPE, new FloatObjectDescription());
        registerClass(Integer.TYPE, new IntegerObjectDescription());
        registerClass(Long.TYPE, new LongObjectDescription());
        registerClass(Short.TYPE, new ShortObjectDescription());
        registerClass(Character.TYPE, new CharacterObjectDescription());
        registerClass(java.lang.Character.class, new CharacterObjectDescription());
        registerClass(java.lang.Boolean.class, new BooleanObjectDescription());
        registerClass(java.lang.Byte.class, new ByteObjectDescription());
        registerClass(java.lang.Double.class, new DoubleObjectDescription());
        registerClass(java.lang.Float.class, new FloatObjectDescription());
        registerClass(java.lang.Integer.class, new IntegerObjectDescription());
        registerClass(java.lang.Long.class, new LongObjectDescription());
        registerClass(java.lang.Short.class, new ShortObjectDescription());
        registerClass(java.awt.geom.Line2D.class, new Line2DObjectDescription());
        registerClass(java.awt.geom.Point2D.class, new Point2DObjectDescription());
        registerClass(java.awt.geom.Rectangle2D.class, new Rectangle2DObjectDescription());
        registerClass(java.lang.String.class, new StringObjectDescription());
        registerClass(java.awt.Color.class, new ColorObjectDescription());
        registerClass(java.awt.BasicStroke.class, new BasicStrokeObjectDescription());
        registerClass(java.lang.Object.class, new ClassLoaderObjectDescription());
        registerClass(java.text.Format.class, new ClassLoaderObjectDescription());
        registerClass(java.text.NumberFormat.class, createNumberFormatDescription());
        registerClass(java.text.DecimalFormat.class, new DecimalFormatObjectDescription());
        registerClass(java.text.DecimalFormatSymbols.class, createDecimalFormatSymbols());
        registerClass(java.text.DateFormat.class, new ClassLoaderObjectDescription());
        registerClass(java.text.SimpleDateFormat.class, new SimpleDateFormatObjectDescription());
        registerClass(java.text.DateFormatSymbols.class, new ClassLoaderObjectDescription());
        registerClass(java.util.ArrayList.class, new CollectionObjectDescription(java.util.ArrayList.class));
        registerClass(java.util.Vector.class, new CollectionObjectDescription(java.util.Vector.class));
        registerClass(java.util.HashSet.class, new CollectionObjectDescription(java.util.HashSet.class));
        registerClass(java.util.TreeSet.class, new CollectionObjectDescription(java.util.TreeSet.class));
        registerClass(java.util.Set.class, new CollectionObjectDescription(java.util.HashSet.class));
        registerClass(java.util.List.class, new CollectionObjectDescription(java.util.ArrayList.class));
        registerClass(java.util.Collection.class, new CollectionObjectDescription(java.util.ArrayList.class));
    }

    private ObjectDescription createNumberFormatDescription()
    {
        BeanObjectDescription nfDesc = new BeanObjectDescription(java.text.NumberFormat.class, false);
        nfDesc.setParameterDefinition("groupingUsed", Boolean.TYPE);
        nfDesc.setParameterDefinition("maximumFractionDigits", Integer.TYPE);
        nfDesc.setParameterDefinition("minimumFractionDigits", Integer.TYPE);
        nfDesc.setParameterDefinition("maximumIntegerDigits", Integer.TYPE);
        nfDesc.setParameterDefinition("minimumIntegerDigits", Integer.TYPE);
        nfDesc.setParameterDefinition("parseIntegerOnly", Boolean.TYPE);
        return nfDesc;
    }

    private ObjectDescription createDecimalFormatSymbols()
    {
        BeanObjectDescription dfsDesc = new BeanObjectDescription(java.text.DecimalFormatSymbols.class, false);
        dfsDesc.setParameterDefinition("currencySymbol", java.lang.String.class);
        dfsDesc.setParameterDefinition("decimalSeparator", Character.TYPE);
        dfsDesc.setParameterDefinition("digit", Character.TYPE);
        dfsDesc.setParameterDefinition("groupingSeparator", Character.TYPE);
        dfsDesc.setParameterDefinition("infinity", java.lang.String.class);
        dfsDesc.setParameterDefinition("internationalCurrencySymbol", java.lang.String.class);
        dfsDesc.setParameterDefinition("minusSign", Character.TYPE);
        dfsDesc.setParameterDefinition("monetaryDecimalSeparator", Character.TYPE);
        dfsDesc.setParameterDefinition("naN", java.lang.String.class);
        dfsDesc.setParameterDefinition("patternSeparator", Character.TYPE);
        dfsDesc.setParameterDefinition("perMill", Character.TYPE);
        dfsDesc.setParameterDefinition("percent", Character.TYPE);
        dfsDesc.setParameterDefinition("zeroDigit", Character.TYPE);
        return dfsDesc;
    }
}
