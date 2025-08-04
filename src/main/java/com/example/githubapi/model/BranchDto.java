package com.example.githubapi.model;

public record BranchDto(
        String name,
        String lastCommitSha
) {}
