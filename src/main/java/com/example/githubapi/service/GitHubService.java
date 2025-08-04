package com.example.githubapi.service;

import com.example.githubapi.exception.UserNotFoundException;
import com.example.githubapi.model.BranchDto;
import com.example.githubapi.model.RepositoryDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GitHubService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://api.github.com/users/";

    public List<RepositoryDto> getRepositories(String username) {
        try {
            GitHubRepo[] repos = restTemplate.getForObject(BASE_URL + username + "/repos", GitHubRepo[].class);
            return Arrays.stream(repos)
                    .filter(repo -> !repo.fork)
                    .map(repo -> new RepositoryDto(
                            repo.name,
                            repo.owner.login,
                            getBranches(repo.owner.login, repo.name)
                    ))
                    .collect(Collectors.toList());
        } catch (HttpClientErrorException.NotFound e) {
            throw new UserNotFoundException("User not found");
        }
    }

    private List<BranchDto> getBranches(String owner, String repo) {
        GitHubBranch[] branches = restTemplate.getForObject(
                "https://api.github.com/repos/" + owner + "/" + repo + "/branches",
                GitHubBranch[].class
        );
        return Arrays.stream(branches)
                .map(branch -> new BranchDto(branch.name, branch.commit.sha))
                .collect(Collectors.toList());
    }

    private static class GitHubRepo {
        public String name;
        public boolean fork;
        public Owner owner;

        static class Owner {
            public String login;
        }
    }

    private static class GitHubBranch {
        public String name;
        public Commit commit;

        static class Commit {
            public String sha;
        }
    }
}
