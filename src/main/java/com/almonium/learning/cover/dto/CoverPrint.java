package com.almonium.learning.cover.dto;

/** A cover's picture as the shelf gets it, and the version of the original it was made from. */
public record CoverPrint(String version, String contentType, byte[] bytes) {}
