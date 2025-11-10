// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlComplexValue.java

package soot.jimple.infoflow.android.axml;


public class AXmlComplexValue
{
    public static final class Unit extends Enum
    {

        public static Unit[] values()
        {
            return (Unit[])$VALUES.clone();
        }

        public static Unit valueOf(String name)
        {
            return (Unit)Enum.valueOf(soot/jimple/infoflow/android/axml/AXmlComplexValue$Unit, name);
        }

        public String toString()
        {
            static class _cls1
            {

                static final int $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[];

                static 
                {
                    $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit = new int[Unit.values().length];
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.DIP.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.Fraction.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.FractionParent.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.IN.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.MM.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.PT.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.PX.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$axml$AXmlComplexValue$Unit[Unit.SP.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                }
            }

            switch(_cls1..SwitchMap.soot.jimple.infoflow.android.axml.AXmlComplexValue.Unit[ordinal()])
            {
            case 1: // '\001'
                return "dip";

            case 2: // '\002'
            case 3: // '\003'
                return "%";

            case 4: // '\004'
                return "in";

            case 5: // '\005'
                return "mm";

            case 6: // '\006'
                return "pt";

            case 7: // '\007'
                return "px";

            case 8: // '\b'
                return "sp";
            }
            return "";
        }

        public static final Unit DIP;
        public static final Unit Fraction;
        public static final Unit FractionParent;
        public static final Unit IN;
        public static final Unit MM;
        public static final Unit PT;
        public static final Unit PX;
        public static final Unit SP;
        private static final Unit $VALUES[];

        static 
        {
            DIP = new Unit("DIP", 0);
            Fraction = new Unit("Fraction", 1);
            FractionParent = new Unit("FractionParent", 2);
            IN = new Unit("IN", 3);
            MM = new Unit("MM", 4);
            PT = new Unit("PT", 5);
            PX = new Unit("PX", 6);
            SP = new Unit("SP", 7);
            $VALUES = (new Unit[] {
                DIP, Fraction, FractionParent, IN, MM, PT, PX, SP
            });
        }

        private Unit(String s, int i)
        {
            super(s, i);
        }
    }


    public AXmlComplexValue(Unit unit, int mantissa, int radix)
    {
        this.unit = unit;
        this.mantissa = mantissa;
        this.radix = radix;
    }

    public Unit getUnit()
    {
        return unit;
    }

    public int getMantissa()
    {
        return mantissa;
    }

    public int getRadix()
    {
        return radix;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(mantissa));
        sb.append('.');
        sb.append(Integer.toString(radix));
        sb.append(unit.toString());
        return sb.toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + mantissa;
        result = 31 * result + radix;
        result = 31 * result + (unit != null ? unit.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AXmlComplexValue other = (AXmlComplexValue)obj;
        if(mantissa != other.mantissa)
            return false;
        if(radix != other.radix)
            return false;
        return unit == other.unit;
    }

    private final Unit unit;
    private final int mantissa;
    private final int radix;
}
