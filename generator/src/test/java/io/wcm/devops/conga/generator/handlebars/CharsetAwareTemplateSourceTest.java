/*
 * #%L
 * wcm.io
 * %%
 * Copyright (C) 2026 wcm.io
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package io.wcm.devops.conga.generator.handlebars;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.github.jknack.handlebars.io.TemplateSource;

import io.wcm.devops.conga.resource.Resource;

class CharsetAwareTemplateSourceTest {

  @Test
  void testEquals() {
    CharsetAwareTemplateSource source = newSource("templates/test.hbs", "UTF-8");
    CharsetAwareTemplateSource sameLocation = newSource("templates/test.hbs", "ISO-8859-1");
    CharsetAwareTemplateSource differentLocation = newSource("templates/other.hbs", "UTF-8");
    TemplateSource otherImplementation = mock(TemplateSource.class);
    when(otherImplementation.filename()).thenReturn("templates/test.hbs");

    assertEquals(source, source);
    assertEquals(sameLocation, source);
    assertTrue(source.equals(otherImplementation));
    assertNotEquals(source, differentLocation);
    assertNotEquals(source, null);
    assertNotEquals(source, "templates/test.hbs");
  }

  @Test
  void testHashCode() {
    CharsetAwareTemplateSource source = newSource("templates/test.hbs", "UTF-8");
    CharsetAwareTemplateSource sameLocation = newSource("templates/test.hbs", "ISO-8859-1");

    assertEquals("templates/test.hbs".hashCode(), source.hashCode());
    assertEquals(source.hashCode(), sameLocation.hashCode());
  }

  @Test
  void testToString() {
    CharsetAwareTemplateSource source = newSource("templates/test.hbs", "UTF-8");

    assertEquals("templates/test.hbs", source.toString());
  }

  private CharsetAwareTemplateSource newSource(String location, String charset) {
    return new CharsetAwareTemplateSource(mock(Resource.class), charset, location);
  }

}
