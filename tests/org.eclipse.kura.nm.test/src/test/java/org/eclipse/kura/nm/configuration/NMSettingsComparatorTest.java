/*******************************************************************************
 * Copyright (c) 2026 Eurotech and/or its affiliates and others
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *  Eurotech
 *******************************************************************************/
package org.eclipse.kura.nm.configuration;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.eclipse.kura.test.annotations.TestData;
import org.eclipse.kura.test.annotations.TestDescription;
import org.eclipse.kura.test.annotations.TestExpectedResults;
import org.eclipse.kura.test.annotations.TestLevel;
import org.eclipse.kura.test.annotations.TestLevel.Levels;
import org.eclipse.kura.test.annotations.TestTechnique;
import org.eclipse.kura.test.annotations.TestTechnique.Techniques;
import org.freedesktop.dbus.types.UInt32;
import org.freedesktop.dbus.types.Variant;
import org.junit.Test;

public class NMSettingsComparatorTest {

    private Map<String, Map<String, Variant<?>>> newSettings = new HashMap<>();
    private Map<String, Map<String, Variant<?>>> oldSettings = new HashMap<>();

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when the new settings are null")
    @TestData("New settings: `null`; old settings: empty map")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenNewSettingsAreNull() {
        NMSettingsComparator.areSettingsEqual(null, oldSettings);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when the old settings are null")
    @TestData("New settings: empty map; old settings: `null`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenOldSettingsAreNull() {
        NMSettingsComparator.areSettingsEqual(newSettings, null);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when both the new and the old settings are null")
    @TestData("New settings: `null`; old settings: `null`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenBothSettingsAreNull() {
        NMSettingsComparator.areSettingsEqual(null, null);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when a setting map of the new settings is null")
    @TestData("New settings: `connection` = `null`; "
            + "old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenNewNestedMapIsNull() {
        newSettings.put("connection", null);

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        NMSettingsComparator.areSettingsEqual(newSettings, oldSettings);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when a setting map of the old settings is null")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "old settings: `connection` = `null`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenOldNestedMapIsNull() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("connection", null);
        NMSettingsComparator.areSettingsEqual(newSettings, oldSettings);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription(
            "Settings comparator throws when the same setting map is null in both the new and the old settings")
    @TestData("New settings: `connection` = `null`; old settings: `connection` = `null`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenBothNestedMapAreNull() {
        newSettings.put("connection", null);
        oldSettings.put("connection", null);
        NMSettingsComparator.areSettingsEqual(newSettings, oldSettings);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when a property value of the new settings is null")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `null`; "
            + "old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenNewVariantIsNull() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", null);

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));
        NMSettingsComparator.areSettingsEqual(newSettings, oldSettings);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription("Settings comparator throws when a property value of the old settings is null")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `null`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenOldVariantIsNull() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", null);

        NMSettingsComparator.areSettingsEqual(newSettings, oldSettings);
    }

    @Test(expected = IllegalArgumentException.class)
    @TestDescription(
            "Settings comparator throws when the same property value is null in both the new and the old settings")
    @TestData("New and old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `null`")
    @TestExpectedResults("An `IllegalArgumentException` is thrown")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void throwsWhenBothVariantsAreNull() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", null);

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", null);
        NMSettingsComparator.areSettingsEqual(newSettings, oldSettings);
    }

    @Test
    @TestDescription("Settings comparator reports settings with the same properties and values as equal")
    @TestData("New and old settings, built as distinct instances: "
            + "`connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`")
    @TestExpectedResults("`areSettingsEqual` returns `true`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsTrueWhenSettingsAreEqual() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        assertTrue(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator compares byte array values by content")
    @TestData("New and old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`, "
            + "`802-11-wireless.ssid` = UTF-8 bytes of `MyWiFiSSID`, held in two distinct `byte[]` instances")
    @TestExpectedResults("`areSettingsEqual` returns `true`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsTrueWhenSettingsAreEqualWithByteArray() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        newSettings.put("802-11-wireless", new HashMap<>());
        String newSSID = "MyWiFiSSID";
        newSettings.get("802-11-wireless").put("ssid", new Variant<>(newSSID.getBytes(StandardCharsets.UTF_8)));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("802-11-wireless", new HashMap<>());
        String oldSSID = "MyWiFiSSID";
        oldSettings.get("802-11-wireless").put("ssid", new Variant<>(oldSSID.getBytes(StandardCharsets.UTF_8)));

        assertTrue(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports new settings missing a setting of the old settings as different")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "old settings: the same `connection` and `ipv4.method` = `auto`")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreEqualButSubset() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("auto"));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator compares array of dictionaries values by content")
    @TestData("New and old settings, built as distinct instances: "
            + "`connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`, `ipv4.method` = `manual`, "
            + "`ipv4.address-data` (`aa{sv}`) = `[{address: 172.16.1.1, prefix: 24 (UInt32)}]`")
    @TestExpectedResults("`areSettingsEqual` returns `true`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsTrueWhenSettingsAreEqualAndMapVariant() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        newSettings.put("ipv4", new HashMap<>());
        newSettings.get("ipv4").put("method", new Variant<String>("manual"));

        Map<String, Variant<?>> newAddressEntry = new HashMap<>();
        newAddressEntry.put("address", new Variant<>("172.16.1.1"));
        newAddressEntry.put("prefix", new Variant<>(new UInt32(24)));
        List<Map<String, Variant<?>>> newAddressData = Arrays.asList(newAddressEntry);
        newSettings.get("ipv4").put("address-data", new Variant<>(newAddressData, "aa{sv}"));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("manual"));

        Map<String, Variant<?>> oldAddressEntry = new HashMap<>();
        oldAddressEntry.put("address", new Variant<>("172.16.1.1"));
        oldAddressEntry.put("prefix", new Variant<>(new UInt32(24)));
        List<Map<String, Variant<?>>> oldAddressData = Arrays.asList(oldAddressEntry);
        oldSettings.get("ipv4").put("address-data", new Variant<>(oldAddressData, "aa{sv}"));

        assertTrue(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports two empty settings as equal")
    @TestData("New settings: empty map; old settings: empty map")
    @TestExpectedResults("`areSettingsEqual` returns `true`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.BVA)
    public void returnsTrueWhenBothSettingsAreEmpty() {
        assertTrue(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports empty new settings as different from non-empty old settings")
    @TestData("New settings: empty map; "
            + "old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.BVA)
    public void returnsFalseWhenNewSettingsAreEmpty() {
        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports non-empty new settings as different from empty old settings")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "old settings: empty map")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.BVA)
    public void returnsFalseWhenOldSettingsAreEmpty() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports settings with the same properties but different values as different")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "old settings: `connection.id` = `My Ethernet`, `connection.autoconnect-retries` = `2`")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreNotEqual() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My Ethernet"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(2));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports different byte array values as different")
    @TestData("New and old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "`802-11-wireless.ssid` = UTF-8 bytes of `MyWiFiSSID` in the new settings "
            + "and of `MyOtherWiFiSSID` in the old settings")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreNotEqualWithByteArray() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        newSettings.put("802-11-wireless", new HashMap<>());
        String newSSID = "MyWiFiSSID";
        newSettings.get("802-11-wireless").put("ssid", new Variant<>(newSSID.getBytes(StandardCharsets.UTF_8)));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("802-11-wireless", new HashMap<>());
        String oldSSID = "MyOtherWiFiSSID";
        oldSettings.get("802-11-wireless").put("ssid", new Variant<>(oldSSID.getBytes(StandardCharsets.UTF_8)));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports different array of dictionaries values as different")
    @TestData("New and old settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`, "
            + "`ipv4.method` = `manual`; `ipv4.address-data` (`aa{sv}`) = "
            + "`[{address: 172.16.1.1, prefix: 24 (UInt32)}]` in the new settings "
            + "and `[{address: 172.16.1.2, prefix: 24 (UInt32)}]` in the old settings")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreNotEqualAndMapVariant() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        newSettings.put("ipv4", new HashMap<>());
        newSettings.get("ipv4").put("method", new Variant<String>("manual"));

        Map<String, Variant<?>> newAddressEntry = new HashMap<>();
        newAddressEntry.put("address", new Variant<>("172.16.1.1"));
        newAddressEntry.put("prefix", new Variant<>(new UInt32(24)));
        List<Map<String, Variant<?>>> newAddressData = Arrays.asList(newAddressEntry);
        newSettings.get("ipv4").put("address-data", new Variant<>(newAddressData, "aa{sv}"));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("manual"));

        Map<String, Variant<?>> oldAddressEntry = new HashMap<>();
        oldAddressEntry.put("address", new Variant<>("172.16.1.2"));
        oldAddressEntry.put("prefix", new Variant<>(new UInt32(24)));
        List<Map<String, Variant<?>>> oldAddressData = Arrays.asList(oldAddressEntry);
        oldSettings.get("ipv4").put("address-data", new Variant<>(oldAddressData, "aa{sv}"));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports new settings with different values and missing a setting "
            + "of the old settings as different")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`; "
            + "old settings: `connection.id` = `My Ethernet`, `connection.autoconnect-retries` = `2`, "
            + "`ipv4.method` = `auto`")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreNotEqualButSubset() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My Ethernet"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(2));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("auto"));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription(
            "Settings comparator reports new settings with a setting missing from the old settings as different")
    @TestData("New settings: `connection.id` = `My WiFi`, `connection.autoconnect-retries` = `1`, "
            + "`ipv4.method` = `auto`; "
            + "old settings: `connection.id` = `My Ethernet`, `connection.autoconnect-retries` = `2`")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreEqualButSuperset() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));
        newSettings.get("connection").put("autoconnect-retries", new Variant<>(1));

        newSettings.put("ipv4", new HashMap<>());
        newSettings.get("ipv4").put("method", new Variant<String>("auto"));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My Ethernet"));
        oldSettings.get("connection").put("autoconnect-retries", new Variant<>(2));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports the same setting with different properties as different")
    @TestData("New settings: `ipv4.method` = `auto`; "
            + "old settings: `ipv4.method` = `manual`, "
            + "`ipv4.address-data` (`aa{sv}`) = `[{address: 172.16.1.2, prefix: 24 (UInt32)}]`")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsIntersectionIsEmpty() {
        newSettings.put("ipv4", new HashMap<>());
        newSettings.get("ipv4").put("method", new Variant<String>("auto"));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("manual"));

        Map<String, Variant<?>> oldAddressEntry = new HashMap<>();
        oldAddressEntry.put("address", new Variant<>("172.16.1.2"));
        oldAddressEntry.put("prefix", new Variant<>(new UInt32(24)));
        List<Map<String, Variant<?>>> oldAddressData = Arrays.asList(oldAddressEntry);
        oldSettings.get("ipv4").put("address-data", new Variant<>(oldAddressData, "aa{sv}"));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator compares string array values by content")
    @TestData("New and old settings, built as distinct instances: `connection.id` = `My WiFi`, "
            + "`ipv4.method` = `manual`, `ipv4.dns` (`as`) = `[8.8.8.8, 8.8.4.4]`, `ipv4.ignore-auto-dns` = `true`")
    @TestExpectedResults("`areSettingsEqual` returns `true`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsTrueWhenSettingsAreEqualWithStringList() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));

        newSettings.put("ipv4", new HashMap<>());
        newSettings.get("ipv4").put("method", new Variant<String>("manual"));

        List<String> newDnsServers = Arrays.asList("8.8.8.8", "8.8.4.4");
        newSettings.get("ipv4").put("dns", new Variant<>(newDnsServers, "as"));
        newSettings.get("ipv4").put("ignore-auto-dns", new Variant<>(true));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("manual"));

        List<String> oldDnsServers = Arrays.asList("8.8.8.8", "8.8.4.4");
        oldSettings.get("ipv4").put("dns", new Variant<>(oldDnsServers, "as"));
        oldSettings.get("ipv4").put("ignore-auto-dns", new Variant<>(true));

        assertTrue(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }

    @Test
    @TestDescription("Settings comparator reports different string array values as different")
    @TestData("New and old settings: `connection.id` = `My WiFi`, `ipv4.method` = `manual`, "
            + "`ipv4.ignore-auto-dns` = `true`; `ipv4.dns` (`as`) = `[8.8.8.8, 8.8.4.4]` in the new settings "
            + "and `[1.1.1.1, 1.0.0.1]` in the old settings")
    @TestExpectedResults("`areSettingsEqual` returns `false`")
    @TestLevel(Levels.UNIT)
    @TestTechnique(Techniques.EC)
    public void returnsFalseWhenSettingsAreNotEqualWithStringList() {
        newSettings.put("connection", new HashMap<>());
        newSettings.get("connection").put("id", new Variant<String>("My WiFi"));

        newSettings.put("ipv4", new HashMap<>());
        newSettings.get("ipv4").put("method", new Variant<String>("manual"));

        List<String> newDnsServers = Arrays.asList("8.8.8.8", "8.8.4.4");
        newSettings.get("ipv4").put("dns", new Variant<>(newDnsServers, "as"));
        newSettings.get("ipv4").put("ignore-auto-dns", new Variant<>(true));

        oldSettings.put("connection", new HashMap<>());
        oldSettings.get("connection").put("id", new Variant<String>("My WiFi"));

        oldSettings.put("ipv4", new HashMap<>());
        oldSettings.get("ipv4").put("method", new Variant<String>("manual"));

        List<String> oldDnsServers = Arrays.asList("1.1.1.1", "1.0.0.1");
        oldSettings.get("ipv4").put("dns", new Variant<>(oldDnsServers, "as"));
        oldSettings.get("ipv4").put("ignore-auto-dns", new Variant<>(true));

        assertFalse(NMSettingsComparator.areSettingsEqual(newSettings, oldSettings));
    }
}
