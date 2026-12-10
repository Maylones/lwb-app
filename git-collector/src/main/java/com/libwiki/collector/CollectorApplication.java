package com.libwiki.collector;

import java.util.List;

public class CollectorApplication {

    public static void main(String[] args) throws Exception {

        GitCollector collector = new GitCollector();

        // Mantenha aqui o caminho local do seu repositório PetClinic.
        String repositoryPath = "C:\\Users\\Marcelo\\Desktop\\spring-petclinic-rest";

        List<GitCommitData> commits = collector.collect(repositoryPath);

        System.out.println("==================================");
        System.out.println("TOTAL DE COMMITS: " + commits.size());
        System.out.println("==================================");

        for (GitCommitData commit : commits) {

            System.out.println("\nHash: " + commit.hash());
            System.out.println("Repositório: " + commit.repository());
            System.out.println("Autor: " + commit.author());
            System.out.println("Data: " + commit.date());
            System.out.println("Mensagem: " + commit.message());

            System.out.println("Arquivos alterados:");

            for (GitFileData file : commit.files()) {

                System.out.println("  Arquivo: " + file.path());
                System.out.println("  Alteração: " + file.changeType());
                System.out.println("  Adições: " + file.additions());
                System.out.println("  Remoções: " + file.deletions());
                System.out.println("  --------------------------");
            }
        }
    }
}