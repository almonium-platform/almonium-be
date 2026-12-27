package com.almonium.learning.cover.service;

import com.almonium.learning.cover.dto.CoverCandidate;
import java.net.URI;
import java.util.Set;
import java.util.regex.Pattern;

/** Studio signs the museum's public-domain record. Only these image locations may be fetched. */
final class CoverSource {
    private static final Set<String> COMMONS = Set.of("upload.wikimedia.org", "thumb.wikimedia.org");
    private static final Pattern MET = Pattern.compile(
            "https://images[.]metmuseum[.]org/CRDImages/[A-Za-z0-9_/-]+/[A-Za-z0-9_.%()-]+[.](?i:jpe?g)");
    private static final String CHICAGO =
            "https://huggingface.co/datasets/bruel/aic-artworks/resolve/84b4ee9d510308afaed96db84e03ee10d66f9f43/images/";

    private CoverSource() {}

    static boolean allowed(CoverCandidate file) {
        if (file.imageUrl() == null || file.pageUrl() == null || file.pageUrl().isBlank()) return false;
        URI uri;
        try {
            uri = URI.create(file.imageUrl());
        } catch (IllegalArgumentException malformed) {
            return false;
        }
        if (!"https".equals(uri.getScheme())
                || uri.getHost() == null
                || uri.getUserInfo() != null
                || uri.getPort() != -1) return false;
        if (COMMONS.contains(uri.getHost())) {
            return file.pageUrl().startsWith("https://commons.wikimedia.org/wiki/")
                    && ("image/jpeg".equals(file.mime()) || "image/png".equals(file.mime()));
        }
        if (!"image/jpeg".equals(file.mime()) || !"CC0".equals(file.licence())) return false;
        if (file.pageUrl().matches("https://www[.]metmuseum[.]org/art/collection/search/[0-9]+")) {
            return "The Met Open Access".equals(file.licenceBasis())
                    && MET.matcher(file.imageUrl()).matches();
        }
        if (file.pageUrl().matches("https://www[.]artic[.]edu/artworks/[0-9]+")) {
            String id = file.pageUrl().substring(file.pageUrl().lastIndexOf('/') + 1);
            return "Art Institute of Chicago Open Access".equals(file.licenceBasis())
                    && file.imageUrl().equals(CHICAGO + id.charAt(id.length() - 1) + "/" + id + ".jpg");
        }
        return false;
    }
}
