package io.swagger.v3.core.converting;


import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.core.converter.ResolvedSchema;
import io.swagger.v3.core.matchers.SerializationMatchers;
import org.testng.annotations.Test;

import java.net.URI;

import static org.testng.Assert.assertEquals;

/**
 * test documenting how ModelConverter handles different formats on URI fields
 */
public class Issue5185Test {

    private class UriTypeModel{
        @io.swagger.v3.oas.annotations.media.Schema
        public URI uriValue;

        @io.swagger.v3.oas.annotations.media.Schema(format = "uri")
        public URI explicitUriValue;

        @io.swagger.v3.oas.annotations.media.Schema(format = "uri-reference")
        public URI uriReferenceValue;
    }


    @Test
    public void uriReferenceReadCorrectly(){
        final ResolvedSchema model = ModelConverters.getInstance().readAllAsResolvedSchema(UriTypeModel.class);
        assertEquals(model.schema.getProperties().size(), 3);
        final String json =
                "{" +
                        "   \"type\":\"object\"," +
                        "   \"properties\":{" +
                        "      \"uriValue\":{" +
                        "         \"type\":\"string\"," +
                        "         \"format\":\"uri\"" +
                        "      }," +
                        "      \"explicitUriValue\":{" +
                        "         \"type\":\"string\"," +
                        "         \"format\":\"uri\"" +
                        "      }," +
                        "      \"uriReferenceValue\":{" +
                        "         \"type\":\"string\"," +
                        "         \"format\":\"uri-reference\"" +
                        "      }" +
                        "   }" +
                        "}";
        SerializationMatchers.assertEqualsToJson(model.schema, json);
    }
}
