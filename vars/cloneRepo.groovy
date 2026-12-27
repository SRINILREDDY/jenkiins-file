def call(String repoUrl, String branchName) {
    echo "Cloning the repository"

    git url: repoUrl, branch: branchName

    echo "Cloning completed"
}
