// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryDefinition.java

package soot.jimple.infoflow.android.data;

import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkCategory;

public class CategoryDefinition
    implements ISourceSinkCategory
{
    public static final class CATEGORY extends Enum
    {

        public static CATEGORY[] values()
        {
            return (CATEGORY[])$VALUES.clone();
        }

        public static CATEGORY valueOf(String name)
        {
            return (CATEGORY)Enum.valueOf(soot/jimple/infoflow/android/data/CategoryDefinition$CATEGORY, name);
        }

        public static final CATEGORY ALL;
        public static final CATEGORY NO_CATEGORY;
        public static final CATEGORY HARDWARE_INFO;
        public static final CATEGORY UNIQUE_IDENTIFIER;
        public static final CATEGORY LOCATION_INFORMATION;
        public static final CATEGORY NETWORK_INFORMATION;
        public static final CATEGORY ACCOUNT_INFORMATION;
        public static final CATEGORY EMAIL_INFORMATION;
        public static final CATEGORY FILE_INFORMATION;
        public static final CATEGORY BLUETOOTH_INFORMATION;
        public static final CATEGORY VOIP_INFORMATION;
        public static final CATEGORY DATABASE_INFORMATION;
        public static final CATEGORY PHONE_INFORMATION;
        public static final CATEGORY PHONE_CONNECTION;
        public static final CATEGORY INTER_APP_COMMUNICATION;
        public static final CATEGORY VOIP;
        public static final CATEGORY PHONE_STATE;
        public static final CATEGORY EMAIL;
        public static final CATEGORY BLUETOOTH;
        public static final CATEGORY ACCOUNT_SETTINGS;
        public static final CATEGORY VIDEO;
        public static final CATEGORY SYNCHRONIZATION_DATA;
        public static final CATEGORY NETWORK;
        public static final CATEGORY EMAIL_SETTINGS;
        public static final CATEGORY FILE;
        public static final CATEGORY LOG;
        public static final CATEGORY AUDIO;
        public static final CATEGORY SMS_MMS;
        public static final CATEGORY CONTACT_INFORMATION;
        public static final CATEGORY CALENDAR_INFORMATION;
        public static final CATEGORY SYSTEM_SETTINGS;
        public static final CATEGORY IMAGE;
        public static final CATEGORY BROWSER_INFORMATION;
        public static final CATEGORY NFC;
        private static final CATEGORY $VALUES[];

        static 
        {
            ALL = new CATEGORY("ALL", 0);
            NO_CATEGORY = new CATEGORY("NO_CATEGORY", 1);
            HARDWARE_INFO = new CATEGORY("HARDWARE_INFO", 2);
            UNIQUE_IDENTIFIER = new CATEGORY("UNIQUE_IDENTIFIER", 3);
            LOCATION_INFORMATION = new CATEGORY("LOCATION_INFORMATION", 4);
            NETWORK_INFORMATION = new CATEGORY("NETWORK_INFORMATION", 5);
            ACCOUNT_INFORMATION = new CATEGORY("ACCOUNT_INFORMATION", 6);
            EMAIL_INFORMATION = new CATEGORY("EMAIL_INFORMATION", 7);
            FILE_INFORMATION = new CATEGORY("FILE_INFORMATION", 8);
            BLUETOOTH_INFORMATION = new CATEGORY("BLUETOOTH_INFORMATION", 9);
            VOIP_INFORMATION = new CATEGORY("VOIP_INFORMATION", 10);
            DATABASE_INFORMATION = new CATEGORY("DATABASE_INFORMATION", 11);
            PHONE_INFORMATION = new CATEGORY("PHONE_INFORMATION", 12);
            PHONE_CONNECTION = new CATEGORY("PHONE_CONNECTION", 13);
            INTER_APP_COMMUNICATION = new CATEGORY("INTER_APP_COMMUNICATION", 14);
            VOIP = new CATEGORY("VOIP", 15);
            PHONE_STATE = new CATEGORY("PHONE_STATE", 16);
            EMAIL = new CATEGORY("EMAIL", 17);
            BLUETOOTH = new CATEGORY("BLUETOOTH", 18);
            ACCOUNT_SETTINGS = new CATEGORY("ACCOUNT_SETTINGS", 19);
            VIDEO = new CATEGORY("VIDEO", 20);
            SYNCHRONIZATION_DATA = new CATEGORY("SYNCHRONIZATION_DATA", 21);
            NETWORK = new CATEGORY("NETWORK", 22);
            EMAIL_SETTINGS = new CATEGORY("EMAIL_SETTINGS", 23);
            FILE = new CATEGORY("FILE", 24);
            LOG = new CATEGORY("LOG", 25);
            AUDIO = new CATEGORY("AUDIO", 26);
            SMS_MMS = new CATEGORY("SMS_MMS", 27);
            CONTACT_INFORMATION = new CATEGORY("CONTACT_INFORMATION", 28);
            CALENDAR_INFORMATION = new CATEGORY("CALENDAR_INFORMATION", 29);
            SYSTEM_SETTINGS = new CATEGORY("SYSTEM_SETTINGS", 30);
            IMAGE = new CATEGORY("IMAGE", 31);
            BROWSER_INFORMATION = new CATEGORY("BROWSER_INFORMATION", 32);
            NFC = new CATEGORY("NFC", 33);
            $VALUES = (new CATEGORY[] {
                ALL, NO_CATEGORY, HARDWARE_INFO, UNIQUE_IDENTIFIER, LOCATION_INFORMATION, NETWORK_INFORMATION, ACCOUNT_INFORMATION, EMAIL_INFORMATION, FILE_INFORMATION, BLUETOOTH_INFORMATION, 
                VOIP_INFORMATION, DATABASE_INFORMATION, PHONE_INFORMATION, PHONE_CONNECTION, INTER_APP_COMMUNICATION, VOIP, PHONE_STATE, EMAIL, BLUETOOTH, ACCOUNT_SETTINGS, 
                VIDEO, SYNCHRONIZATION_DATA, NETWORK, EMAIL_SETTINGS, FILE, LOG, AUDIO, SMS_MMS, CONTACT_INFORMATION, CALENDAR_INFORMATION, 
                SYSTEM_SETTINGS, IMAGE, BROWSER_INFORMATION, NFC
            });
        }

        private CATEGORY(String s, int i)
        {
            super(s, i);
        }
    }


    public CategoryDefinition(CATEGORY systemCategory)
    {
        this(systemCategory, null);
    }

    public CategoryDefinition(CATEGORY systemCategory, String customCategory)
    {
        this(systemCategory, customCategory, null);
    }

    public CategoryDefinition(CATEGORY systemCategory, String customCategory, String customDescription)
    {
        this.systemCategory = null;
        this.systemCategory = systemCategory;
        this.customCategory = customCategory;
        this.customDescription = customDescription;
    }

    public CATEGORY getSystemCategory()
    {
        return systemCategory;
    }

    public void setSystemCategory(CATEGORY systemCategory)
    {
        this.systemCategory = systemCategory;
    }

    public String getCustomCategory()
    {
        return customCategory;
    }

    public void setCustomCategory(String customCategory)
    {
        this.customCategory = customCategory;
    }

    public String getCustomDescription()
    {
        return customDescription;
    }

    public void setCustomDescription(String customDescription)
    {
        this.customDescription = customDescription;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (customCategory != null ? customCategory.hashCode() : 0);
        result = 31 * result + (customDescription != null ? customDescription.hashCode() : 0);
        result = 31 * result + (systemCategory != null ? systemCategory.hashCode() : 0);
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
        CategoryDefinition other = (CategoryDefinition)obj;
        if(customCategory == null)
        {
            if(other.customCategory != null)
                return false;
        } else
        if(!customCategory.equals(other.customCategory))
            return false;
        if(customDescription == null)
        {
            if(other.customDescription != null)
                return false;
        } else
        if(!customDescription.equals(other.customDescription))
            return false;
        return systemCategory == other.systemCategory;
    }

    public String toString()
    {
        if(customCategory == null || customCategory.isEmpty())
        {
            if(systemCategory != null)
                return systemCategory.toString();
            else
                return "<invalid>";
        } else
        {
            return customCategory;
        }
    }

    public String getHumanReadableDescription()
    {
        if(customCategory != null && !customCategory.isEmpty())
            if(customDescription != null && !customDescription.isEmpty())
                return customDescription;
            else
                return customCategory;
        if(systemCategory != null)
        {
            static class _cls1
            {

                static final int $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[];

                static 
                {
                    $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY = new int[CATEGORY.values().length];
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.ALL.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.NO_CATEGORY.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.HARDWARE_INFO.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.UNIQUE_IDENTIFIER.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.LOCATION_INFORMATION.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.NETWORK_INFORMATION.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.ACCOUNT_INFORMATION.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.EMAIL_INFORMATION.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.FILE_INFORMATION.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.BLUETOOTH_INFORMATION.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.VOIP_INFORMATION.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.DATABASE_INFORMATION.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.PHONE_INFORMATION.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError nosuchfielderror12) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.PHONE_CONNECTION.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError nosuchfielderror13) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.INTER_APP_COMMUNICATION.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError nosuchfielderror14) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.VOIP.ordinal()] = 16;
                    }
                    catch(NoSuchFieldError nosuchfielderror15) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.PHONE_STATE.ordinal()] = 17;
                    }
                    catch(NoSuchFieldError nosuchfielderror16) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.EMAIL.ordinal()] = 18;
                    }
                    catch(NoSuchFieldError nosuchfielderror17) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.BLUETOOTH.ordinal()] = 19;
                    }
                    catch(NoSuchFieldError nosuchfielderror18) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.ACCOUNT_SETTINGS.ordinal()] = 20;
                    }
                    catch(NoSuchFieldError nosuchfielderror19) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.VIDEO.ordinal()] = 21;
                    }
                    catch(NoSuchFieldError nosuchfielderror20) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.SYNCHRONIZATION_DATA.ordinal()] = 22;
                    }
                    catch(NoSuchFieldError nosuchfielderror21) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.NETWORK.ordinal()] = 23;
                    }
                    catch(NoSuchFieldError nosuchfielderror22) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.EMAIL_SETTINGS.ordinal()] = 24;
                    }
                    catch(NoSuchFieldError nosuchfielderror23) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.FILE.ordinal()] = 25;
                    }
                    catch(NoSuchFieldError nosuchfielderror24) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.LOG.ordinal()] = 26;
                    }
                    catch(NoSuchFieldError nosuchfielderror25) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.AUDIO.ordinal()] = 27;
                    }
                    catch(NoSuchFieldError nosuchfielderror26) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.SMS_MMS.ordinal()] = 28;
                    }
                    catch(NoSuchFieldError nosuchfielderror27) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.CONTACT_INFORMATION.ordinal()] = 29;
                    }
                    catch(NoSuchFieldError nosuchfielderror28) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.CALENDAR_INFORMATION.ordinal()] = 30;
                    }
                    catch(NoSuchFieldError nosuchfielderror29) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.SYSTEM_SETTINGS.ordinal()] = 31;
                    }
                    catch(NoSuchFieldError nosuchfielderror30) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.IMAGE.ordinal()] = 32;
                    }
                    catch(NoSuchFieldError nosuchfielderror31) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.BROWSER_INFORMATION.ordinal()] = 33;
                    }
                    catch(NoSuchFieldError nosuchfielderror32) { }
                    try
                    {
                        $SwitchMap$soot$jimple$infoflow$android$data$CategoryDefinition$CATEGORY[CATEGORY.NFC.ordinal()] = 34;
                    }
                    catch(NoSuchFieldError nosuchfielderror33) { }
                }
            }

            switch(_cls1..SwitchMap.soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY[systemCategory.ordinal()])
            {
            case 1: // '\001'
                return "All Categories";

            case 2: // '\002'
                return "No Category";

            case 3: // '\003'
                return "Hardware Information";

            case 4: // '\004'
                return "Unique Identifier";

            case 5: // '\005'
                return "Location Information";

            case 6: // '\006'
                return "Network Information";

            case 7: // '\007'
                return "Account Information";

            case 8: // '\b'
                return "E-Mail Information";

            case 9: // '\t'
                return "File Information";

            case 10: // '\n'
                return "Bluetooth Information";

            case 11: // '\013'
                return "Voice-over-IP Information";

            case 12: // '\f'
                return "Database Information";

            case 13: // '\r'
                return "Phone Information";

            case 14: // '\016'
                return "Phone (Line) Connection";

            case 15: // '\017'
                return "Inter-App Communication";

            case 16: // '\020'
                return "Voice-over-IP";

            case 17: // '\021'
                return "Phone State";

            case 18: // '\022'
                return "E-Mail";

            case 19: // '\023'
                return "Bluetooth";

            case 20: // '\024'
                return "Account Settings";

            case 21: // '\025'
                return "Video";

            case 22: // '\026'
                return "Synchronization Data";

            case 23: // '\027'
                return "Network";

            case 24: // '\030'
                return "E-Mail Settings";

            case 25: // '\031'
                return "File";

            case 26: // '\032'
                return "Log Files";

            case 27: // '\033'
                return "Audio";

            case 28: // '\034'
                return "SMS / MMS";

            case 29: // '\035'
                return "Contact Information";

            case 30: // '\036'
                return "Calendar Information";

            case 31: // '\037'
                return "System Settings";

            case 32: // ' '
                return "Image";

            case 33: // '!'
                return "Browser Information";

            case 34: // '"'
                return "NFC";
            }
            return "<invalid system category>";
        } else
        {
            return "<invalid>";
        }
    }

    public CategoryDefinition getIdOnlyDescription()
    {
        return new CategoryDefinition(systemCategory, customCategory);
    }

    public String getID()
    {
        if(systemCategory == null || systemCategory == CATEGORY.NO_CATEGORY)
            return customCategory;
        else
            return systemCategory.name();
    }

    private CATEGORY systemCategory;
    private String customCategory;
    private String customDescription;
    public static final CategoryDefinition NO_CATEGORY;

    static 
    {
        NO_CATEGORY = new CategoryDefinition(CATEGORY.NO_CATEGORY);
    }
}
