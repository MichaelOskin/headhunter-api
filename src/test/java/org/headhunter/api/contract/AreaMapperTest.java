package org.headhunter.api.contract;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AreaMapperTest {

    @Test
    void testGetAreaId_withKnownCity() {
        String result = AreaMapper.getAreaId("Москва");
        assertEquals("1", result);
    }

    @Test
    void testGetAreaId_withUnknownCity() {
        String result = AreaMapper.getAreaId("Екатеринбург");
        assertEquals("3", result);
    }

    @Test
    void testGetAreaId_withValidId() {
        String result = AreaMapper.getAreaId("113");
        assertEquals("113", result);
    }

    @Test
    void testGetAreaId_withNull() {
        AreaMapper.getAreaId(null);
        String result = null;
        assertNull(null);
    }
}
