package com.codivora.education.distributedcachepattern.dto;

/**
 * A snapshot of one simulated cache node: how many keys it currently owns. Useful for observing
 * that keys really do spread across partitions rather than piling onto one.
 */
public record PartitionStatus(String partitionId, int cachedKeyCount) {}
