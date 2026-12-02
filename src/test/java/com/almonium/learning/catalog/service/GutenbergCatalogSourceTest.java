package com.almonium.learning.catalog.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.almonium.learning.catalog.service.GutenbergCatalogSource.Author;
import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class GutenbergCatalogSourceTest {
    @Test
    void parsesTextsWithQuotedMultilineTitlesAndSkipsAudio() throws Exception {
        String csv = """
                Text#,Type,Issued,Title,Language,Authors,Subjects,LoCC,Bookshelves
                84,Text,1993-10-01,"Frankenstein; or, the modern prometheus",en,"Shelley, Mary Wollstonecraft, 1797-1851",Horror,PR,Gothic
                4,Text,1973-11-01,"Lincoln's Gettysburg Address
                Given November 19, 1863",en,"Lincoln, Abraham, 1809-1865",,E456,
                9999,Sound,2005-01-01,An audio book,en,"Reader, A.",,,
                """;

        var texts = GutenbergCatalogSource.parse(new StringReader(csv));

        assertThat(texts).hasSize(2);
        assertThat(texts.getFirst().id()).isEqualTo(84);
        assertThat(texts.getFirst().authors())
                .containsExactly(new Author("Mary Wollstonecraft Shelley", "Shelley", 1797, 1851));
        assertThat(texts.get(1).title()).startsWith("Lincoln's Gettysburg Address\n");
    }

    @Test
    void keepsPrimaryAuthorsOnlyAndReadsTheirYears() {
        assertThat(GutenbergCatalogSource.authors(
                        "Tolstoy, Leo, graf, 1828-1910; Maude, Aylmer, 1858-1938 [Translator]"))
                .containsExactly(new Author("Leo Tolstoy", "Tolstoy", 1828, 1910));
        assertThat(GutenbergCatalogSource.authors("Homer, 751? BCE-651? BCE"))
                .containsExactly(new Author("Homer", "Homer", -751, -651));
        assertThat(GutenbergCatalogSource.authors("Kennedy, John F. (John Fitzgerald), 1917-1963"))
                .containsExactly(new Author("John F. Kennedy", "Kennedy", 1917, 1963));
        assertThat(GutenbergCatalogSource.translators(
                        "Tolstoy, Leo, graf, 1828-1910; Maude, Aylmer, 1858-1938 [Translator]; Doe, J. [Editor]"))
                .containsExactly(new Author("Aylmer Maude", "Maude", 1858, 1938));
        assertThat(GutenbergCatalogSource.authors("Anonymous")).isEmpty();
        assertThat(GutenbergCatalogSource.authors("Doe, Jane"))
                .containsExactly(new Author("Jane Doe", "Doe", null, null));
    }

    static final String CATALOGUE = """
            Text#,Type,Issued,Title,Language,Authors,Subjects,LoCC,Bookshelves
            84,Text,1993-10-01,Frankenstein,en,"Shelley, Mary Wollstonecraft, 1797-1851",,,
            """;

    /** A stand-in for gutenberg.org and its mirror: each path answers with a status and a body. */
    static HttpServer server(String mainBody, int mainStatus) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/main", exchange -> answer(exchange, mainStatus, mainBody));
        server.createContext("/mirror", exchange -> answer(exchange, 200, CATALOGUE));
        server.createContext("/down", exchange -> answer(exchange, 503, "<h1>Down for maintenance</h1>"));
        server.start();
        return server;
    }

    static void answer(com.sun.net.httpserver.HttpExchange exchange, int status, String body)
            throws java.io.IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    static String url(HttpServer server, String path) {
        return "http://127.0.0.1:" + server.getAddress().getPort() + path;
    }

    @Test
    void readsTheMainSiteWhenItAnswers() throws Exception {
        HttpServer server = server(CATALOGUE.replace("Frankenstein", "Frankenstein (main)"), 200);
        try {
            var texts = new GutenbergCatalogSource(List.of(url(server, "/main"), url(server, "/mirror"))).fetch();
            assertThat(texts).extracting(GutenbergCatalogSource.Text::title).containsExactly("Frankenstein (main)");
        } finally {
            server.stop(0);
        }
    }

    @Test
    void fallsBackToTheMirrorWhenTheMainSiteIsDown() throws Exception {
        HttpServer server = server("<h1>Down for maintenance</h1>", 503);
        try {
            var texts = new GutenbergCatalogSource(List.of(url(server, "/main"), url(server, "/mirror"))).fetch();
            assertThat(texts).extracting(GutenbergCatalogSource.Text::id).containsExactly(84);
        } finally {
            server.stop(0);
        }
    }

    @Test
    void aMaintenancePageAnsweredWithOkIsNotAnEmptyCatalogue() throws Exception {
        HttpServer server = server("<html>Temporarily Down for Maintenance</html>", 200);
        try {
            var texts = new GutenbergCatalogSource(List.of(url(server, "/main"), url(server, "/mirror"))).fetch();
            assertThat(texts).hasSize(1);
        } finally {
            server.stop(0);
        }
    }

    @Test
    void failsNamingEveryAddressWhenNoneServesTheCatalogue() throws Exception {
        HttpServer server = server("<html>Temporarily Down for Maintenance</html>", 200);
        try {
            String main = url(server, "/main");
            String down = url(server, "/down");
            assertThatThrownBy(() -> new GutenbergCatalogSource(List.of(main, down)).fetch())
                    .hasMessageContaining(main + ": answered something other than the catalogue")
                    .hasMessageContaining(down + ": answered 503");
        } finally {
            server.stop(0);
        }
    }
}
