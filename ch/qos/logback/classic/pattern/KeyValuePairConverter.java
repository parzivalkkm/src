// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyValuePairConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import org.slf4j.event.KeyValuePair;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ClassicConverter

public class KeyValuePairConverter extends ClassicConverter
{
    static final class ValueQuoteSpecification extends Enum
    {

        public static ValueQuoteSpecification[] values()
        {
            return (ValueQuoteSpecification[])$VALUES.clone();
        }

        public static ValueQuoteSpecification valueOf(String name)
        {
            return (ValueQuoteSpecification)Enum.valueOf(ch/qos/logback/classic/pattern/KeyValuePairConverter$ValueQuoteSpecification, name);
        }

        Character asChar()
        {
            static class _cls1
            {

                static final int $SwitchMap$ch$qos$logback$classic$pattern$KeyValuePairConverter$ValueQuoteSpecification[];

                static 
                {
                    $SwitchMap$ch$qos$logback$classic$pattern$KeyValuePairConverter$ValueQuoteSpecification = new int[ValueQuoteSpecification.values().length];
                    try
                    {
                        $SwitchMap$ch$qos$logback$classic$pattern$KeyValuePairConverter$ValueQuoteSpecification[ValueQuoteSpecification.NONE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$ch$qos$logback$classic$pattern$KeyValuePairConverter$ValueQuoteSpecification[ValueQuoteSpecification.DOUBLE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$ch$qos$logback$classic$pattern$KeyValuePairConverter$ValueQuoteSpecification[ValueQuoteSpecification.SINGLE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                }
            }

            switch(_cls1..SwitchMap.ch.qos.logback.classic.pattern.KeyValuePairConverter.ValueQuoteSpecification[ordinal()])
            {
            case 1: // '\001'
                return null;

            case 2: // '\002'
                return Character.valueOf('"');

            case 3: // '\003'
                return Character.valueOf('\'');
            }
            throw new IllegalStateException();
        }

        private static ValueQuoteSpecification[] $values()
        {
            return (new ValueQuoteSpecification[] {
                NONE, SINGLE, DOUBLE
            });
        }

        public static final ValueQuoteSpecification NONE = new ValueQuoteSpecification("NONE", 0);
        public static final ValueQuoteSpecification SINGLE = new ValueQuoteSpecification("SINGLE", 1);
        public static final ValueQuoteSpecification DOUBLE = new ValueQuoteSpecification("DOUBLE", 2);
        private static final ValueQuoteSpecification $VALUES[] = $values();


        private ValueQuoteSpecification(String s, int i)
        {
            super(s, i);
        }
    }


    public KeyValuePairConverter()
    {
        valueQuoteSpec = ValueQuoteSpecification.DOUBLE;
    }

    public void start()
    {
        String optStr = getFirstOption();
        valueQuoteSpec = optionStrToSpec(optStr);
        super.start();
    }

    private ValueQuoteSpecification optionStrToSpec(String optStr)
    {
        if(optStr == null)
            return ValueQuoteSpecification.DOUBLE;
        if("DOUBLE".equalsIgnoreCase(optStr))
            return ValueQuoteSpecification.DOUBLE;
        if("SINGLE".equalsIgnoreCase(optStr))
            return ValueQuoteSpecification.SINGLE;
        if("NONE".equalsIgnoreCase(optStr))
            return ValueQuoteSpecification.NONE;
        else
            return ValueQuoteSpecification.DOUBLE;
    }

    public String convert(ILoggingEvent event)
    {
        List kvpList = event.getKeyValuePairs();
        if(kvpList == null || kvpList.isEmpty())
            return "";
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < kvpList.size(); i++)
        {
            KeyValuePair kvp = (KeyValuePair)kvpList.get(i);
            if(i != 0)
                sb.append(' ');
            sb.append(String.valueOf(kvp.key));
            sb.append('=');
            Character quoteChar = valueQuoteSpec.asChar();
            if(quoteChar != null)
                sb.append(quoteChar);
            sb.append(String.valueOf(kvp.value));
            if(quoteChar != null)
                sb.append(quoteChar);
        }

        return sb.toString();
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }

    static final String DOUBLE_OPTION_STR = "DOUBLE";
    static final String SINGLE_OPTION_STR = "SINGLE";
    static final String NONE_OPTION_STR = "NONE";
    ValueQuoteSpecification valueQuoteSpec;
}
