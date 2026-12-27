def call() {
  sh 'docker compose build'
  sh 'docker images'
}
